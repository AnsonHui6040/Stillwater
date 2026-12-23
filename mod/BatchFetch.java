package hk.anson.grind;

import java.util.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import static hk.anson.grind.BatchLibrary.*;
import static hk.anson.grind.BatchText.tr;

/** One explicit fetch per button press. The anvil is never activated here. */
public final class BatchFetch {
    enum Phase { TRAVEL, OPENING, TAKING, CLOSING }
    private static BatchFetch active;
    private final LocalPlayer player;
    private final Level world;
    private final BatchLibrary library;
    private final Vec3 start;
    private final BlockPos origin;
    private final float yaw,pitch;
    private final List<Source> wanted;
    private final List<Source> queue;
    private final int total;
    private int moved,age,waiting,stuck,pause,before,settling,replans;
    private float speed;
    private boolean cancelled,jumping;
    private BlockPos stepFrom;
    private int stepTicks;
    public static boolean jump() { return active!=null && active.jumping && !active.cancelled; }
    private Phase phase=Phase.TRAVEL;
    private Deque<BlockPos> route;
    private Box box;
    private AbstractContainerMenu opened;
    private Source taking;
    private double best=Double.MAX_VALUE;

    private BatchFetch(Minecraft mc,BatchLibrary lib,List<Source> books,List<Source> needs) {
        player=mc.player; world=mc.level; library=lib;
        start=player.position(); origin=player.blockPosition().immutable();
        yaw=player.getYRot(); pitch=player.getXRot();
        wanted=List.copyOf(books); queue=needs; total=needs.size();
    }
    static boolean manualClick() {
        if (active==null) return true;
        active.cancelled=true;
        return false;
    }
    static boolean busy() { return active!=null; }
    public static float forward(Input input) {
        var job=active;
        if (job==null) return 0;
        if (!Input.EMPTY.equals(input)) job.cancelled=true;
        if (job.cancelled || job.speed==0) return 0;
        var mc=Minecraft.getInstance();
        return mc.player==job.player && mc.level==job.world && mc.gui.screen()==null &&
            mc.isWindowActive() && !mc.isPaused() ? job.speed : 0;
    }
    static int free(Inventory inv) {
        int n=0;
        for (int i=0;i<36;i++) if (inv.getItem(i).isEmpty()) n++;
        return n;
    }
    static int count(Inventory inv,ItemStack book) {
        int n=0;
        for (int i=0;i<36;i++) if (ItemStack.matches(inv.getItem(i),book)) n++;
        return n;
    }
    // Allocate each carried book once, prioritising planned inventory sources over chest copies.
    static List<Source> needed(Inventory inv,List<Source> wanted) {
        boolean[] used=new boolean[36];
        var need=new ArrayList<Source>();
        var ordered=new ArrayList<>(wanted);
        ordered.sort(Comparator.comparing(s->s.box()!=null));
        for (var source:ordered) {
            int found=-1;
            for (int i=0;i<36;i++) if (!used[i] && ItemStack.matches(inv.getItem(i),source.stack())) {
                found=i; break;
            }
            if (found<0) need.add(source);
            else used[found]=true;
        }
        return need;
    }
    static String begin(Minecraft mc,BatchLibrary lib,List<Source> books) {
        if (busy() || mc.player==null || mc.level==null || mc.gameMode==null || lib==null ||
            !mc.player.isAlive() || mc.player.isSpectator() || mc.player.isPassenger() ||
            mc.player.isSleeping() || mc.player.isUsingItem() || BatchFishing.ownsRod() ||
            mc.player.containerMenu!=mc.player.inventoryMenu || !mc.player.containerMenu.getCarried().isEmpty())
            return "fetch.busy";
        var needs=needed(mc.player.getInventory(),books);
        if (needs.isEmpty()) return "pickup.ready";
        if (free(mc.player.getInventory())<needs.size()) return "fetch.full";
        for (var b:needs) {
            if (b.box()==null) return "fetch.hand";
            var box=lib.cached(b.box());
            if (box==null || !box.near(mc.player.position()) || !box.equals(locate(mc.level,box.first()))
                || !b.stack().is(Items.ENCHANTED_BOOK) || b.stack().getCount()!=1 || !BatchPlan.safe(b.stack()))
                return "fetch.changed";
        }
        active=new BatchFetch(mc,lib,books,needs);
        return null;
    }
    static void tick(Minecraft mc,boolean stop) {
        var job=active;
        if (job==null) return;
        job.speed=0; job.jumping=false;
        String end=stop || job.cancelled ? "stopped" : job.step(mc);
        if (end!=null) {
            active=null;
            if (mc.player==job.player && mc.level==job.world) {
                if (job.opened!=null && job.player.containerMenu==job.opened &&
                    job.library.matches(job.opened,job.box) && job.opened.getCarried().isEmpty())
                    job.player.closeContainer();
                job.player.sendOverlayMessage(Component.literal(tr(end)));
            }
        }
    }
    private String step(Minecraft mc) {
        if (mc.player!=player || mc.level!=world || mc.gameMode==null || !mc.isWindowActive() ||
            mc.isPaused() || mc.gui.overlay()!=null || !player.isAlive() || player.isPassenger() ||
            player.isSpectator() || player.isSleeping() || player.isUsingItem() || player.hurtTime>0 ||
            player.isInWater() || player.isInLava() || player.isShiftKeyDown() ||
            player.position().distanceToSqr(start)>144 ||
            mc.options.keyAttack.isDown() || mc.options.keyUse.isDown() || ++age>2400) return "stopped";
        if (stepFrom!=null) {
            if (mc.gui.screen()!=null || player.containerMenu!=player.inventoryMenu ||
                !player.containerMenu.getCarried().isEmpty()) return "stopped";
            if (!player.onGround() || !player.blockPosition().equals(route.getFirst())) return elevation();
            stepFrom=null;
        }
        // Stepping off a carpet can leave the player airborne for a tick. Never drive while airborne.
        if (!player.onGround()) {
            var feet=player.blockPosition();
            double offset=player.position().y-feet.getY();
            if (phase==Phase.TRAVEL && route!=null && offset>=0 && offset<=0.063 &&
                player.getDeltaMovement().y<=0 && ++settling<=2 && BatchRoute.safe(world,feet)) return null;
            return "stopped";
        }
        settling=0;
        if (age%12==1) player.sendOverlayMessage(Component.literal(queue.isEmpty() ?
            tr("fetch.return") : tr("fetch.progress",moved,total)));
        if (phase==Phase.OPENING || phase==Phase.TAKING) return transfer(mc);
        if (mc.gui.screen()!=null || player.containerMenu!=player.inventoryMenu ||
            !player.containerMenu.getCarried().isEmpty()) return "stopped";
        if (phase==Phase.CLOSING) {
            if (--pause>0) return null;
            phase=Phase.TRAVEL;
        }
        if (queue.isEmpty() && !needed(player.getInventory(),wanted).isEmpty()) return "fetch.changed";
        if (box==null && !queue.isEmpty()) {
            queue.sort(Comparator.comparingDouble(b->player.position().distanceToSqr(Vec3.atCenterOf(b.box()))));
            box=library.cached(queue.getFirst().box());
            if (box==null) return "fetch.changed";
        }
        if (box!=null && !box.equals(locate(world,box.first()))) return "fetch.changed";
        return travel(mc);
    }
    static double horizontal(Vec3 a,Vec3 b) {
        return Math.hypot(a.x-b.x,a.z-b.z);
    }
    // Advance only along a checked one-block edge. Let vanilla physics handle the jump and fall.
    private String elevation() {
        var to=route.getFirst();
        Vec3 pos=player.position(), goal=Vec3.atBottomCenterOf(to);
        var here=player.blockPosition();
        boolean up=to.getY()>stepFrom.getY();
        if (++stepTicks>25 || !BatchRoute.safe(world,stepFrom) || !BatchRoute.canStep(world,stepFrom,to)
            || pos.y<Math.min(stepFrom.getY(),to.getY())-0.01 || pos.y>Math.max(stepFrom.getY(),to.getY())+0.5
            || (!here.atY(stepFrom.getY()).equals(stepFrom) && !here.atY(to.getY()).equals(to)))
            return box==null?"fetch.noReturn":"fetch.path";
        double distance=horizontal(pos,goal);
        player.setSprinting(false);
        if (distance>0.01) player.setYRot((float)Math.toDegrees(Math.atan2(pos.x-goal.x,goal.z-pos.z)));
        if (up) {
            jumping=player.onGround() && here.equals(stepFrom) && stepTicks==1;
            if (distance>0.38) speed=0.67f;
        } else if (player.onGround()) speed=0.36f;
        return null;
    }
    private String travel(Minecraft mc) {
        BlockPos here=player.blockPosition();
        Vec3 pos=player.position();
        boolean moving=player.getDeltaMovement().horizontalDistanceSqr()>0.0009;
        if (box==null && here.getY()==origin.getY() && horizontal(pos,start)<0.24) {
            if (moving) return null;
            player.setYRot(yaw); player.setXRot(pitch);
            return "fetch.done";
        }
        if (box!=null) {
            var hit=BatchRoute.fromPlayer(world,player,box);
            if (hit!=null) {
                if (moving) return null;
                var delta=hit.getLocation().subtract(player.getEyePosition());
                player.setYRot((float)Math.toDegrees(Math.atan2(-delta.x,delta.z)));
                player.setXRot((float)-Math.toDegrees(Math.atan2(delta.y,delta.horizontalDistance())));
                phase=Phase.OPENING; waiting=0;
                library.expect(box);
                mc.gameMode.useItemOn(player,InteractionHand.MAIN_HAND,hit);
                return null;
            }
        }
        // Replan if the next landing or the space above a jump is obstructed.
        if (route!=null && !route.isEmpty() && !here.equals(route.getFirst()) &&
            !BatchRoute.canStep(world,here,route.getFirst())) {
            if (++replans>3) return box==null?"fetch.noReturn":"fetch.path";
            route=null;
        }
        if (route==null) {
            route=BatchRoute.find(world,origin,here,p->box==null ? p.equals(origin) :
                BatchRoute.visible(world,player,BatchRoute.eye(world,p,player.getEyeHeight()),box)!=null);
            if (route==null) return box==null?"fetch.noReturn":"fetch.path";
            best=Double.MAX_VALUE; stuck=0;
        }
        while (!route.isEmpty()) {
            var next=route.getFirst();
            if (!BatchRoute.safe(world,here) || (!here.equals(next) && !BatchRoute.canStep(world,here,next)))
                return box==null?"fetch.noReturn":"fetch.path";
            if (next.getY()!=here.getY()) {
                stepFrom=here; stepTicks=0;
                return elevation();
            }
            Vec3 goal=box==null && next.equals(origin) ? start : Vec3.atBottomCenterOf(next);
            double dist=horizontal(pos,goal);
            // A sight line from the cell centre may miss from its edge. Approach more closely.
            if (dist<(box!=null && route.size()==1 ? 0.035 : 0.13)) {
                if (moving) return null;
                route.removeFirst(); best=Double.MAX_VALUE; stuck=0; continue;
            }
            if (dist<best-0.015) { best=dist; stuck=0; }
            else if (++stuck>24) return box==null?"fetch.noReturn":"fetch.path";
            player.setYRot((float)Math.toDegrees(Math.atan2(pos.x-goal.x,goal.z-pos.z)));
            player.setXRot(8);
            player.setSprinting(false);
            speed=(float)Math.min(0.78,dist*1.6);
            return null;
        }
        return box==null?"fetch.noReturn":"fetch.path";
    }
    static boolean matchesSlot(AbstractContainerMenu menu,Box box,Source book) {
        return box.first().equals(book.box()) && menu.slots.size()==(box.second()==null?63:90)
            && book.slot()>=0 && book.slot()<menu.slots.size()-36 &&
            book.stack().is(Items.ENCHANTED_BOOK) && book.stack().getCount()==1 &&
            ItemStack.matches(menu.getSlot(book.slot()).getItem(),book.stack());
    }
    private String transfer(Minecraft mc) {
        var menu=player.containerMenu;
        if (++waiting>120) return "fetch.timeout";
        if (phase==Phase.OPENING) {
            if (menu==player.inventoryMenu && mc.gui.screen()==null) return null;
            if (!library.matches(menu,box) || mc.gui.screen()==null) return "stopped";
            opened=menu;
            if (menu.getStateId()==0) return null;
            phase=Phase.TAKING; pause=3;
        }
        if (menu!=opened || mc.gui.screen()==null || !library.matches(menu,box) ||
            !menu.getCarried().isEmpty() || !box.equals(locate(world,box.first()))) return "stopped";
        if (--pause>0) return null;
        Inventory inv=player.getInventory();
        if (taking!=null) {
            if (count(inv,taking.stack())!=before+1) return "fetch.changed";
            queue.remove(taking);
            taking=null; moved++;
        }
        Source next=null;
        for (var s:queue) if (box.first().equals(s.box())) {
            if (!matchesSlot(menu,box,s)) return "fetch.changed";
            if (next==null) next=s;
        }
        if (next==null) {
            player.closeContainer();
            opened=null; box=null; route=null; replans=0;
            phase=Phase.CLOSING; pause=5;
            return null;
        }
        if (free(inv)<queue.size()) return "fetch.full";
        // A pickup from the ground or a server correction can change the inventory en route.
        // Do not take extras or proceed with a now incomplete material list.
        var missing=needed(inv,wanted);
        if (missing.size()!=queue.size()) return "fetch.changed";
        for (var s:queue) {
            if (missing.stream().filter(m->ItemStack.matches(m.stack(),s.stack())).count()!=
                queue.stream().filter(m->ItemStack.matches(m.stack(),s.stack())).count()) return "fetch.changed";
        }
        if (!menu.getSlot(next.slot()).mayPickup(player)) return "fetch.changed";
        before=count(inv,next.stack());
        taking=next;
        mc.gameMode.handleContainerInput(menu.containerId,next.slot(),0,ContainerInput.QUICK_MOVE,player);
        pause=7; waiting=0;
        return null;
    }
}
