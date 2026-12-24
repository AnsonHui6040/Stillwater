package hk.anson.grind;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.alchemy.*;
import static hk.anson.grind.BatchStorage.*;
import static org.mockito.Mockito.*;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;

/** Run the assertion suite with Minecraft registries and exercise grindstone and inventory operations. */
public class Smoke {
    @SuppressWarnings("unchecked")
    static Holder<Enchantment> ench(boolean curse) {
        Holder<Enchantment> h=mock(Holder.Reference.class);
        when(h.is(EnchantmentTags.CURSE)).thenReturn(curse);
        when(h.value()).thenReturn(mock(Enchantment.class));
        return h;
    }
    public static void main(String[] args) throws Exception {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        net.minecraft.core.registries.BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(net.minecraft.data.registries.VanillaRegistries.createWorldLookup()).forEach(c -> c.apply());
        Player player=mock(Player.class);
        Level world=mock(Level.class);
        when(world.enabledFeatures()).thenReturn(FeatureFlags.DEFAULT_FLAGS);
        when(player.level()).thenReturn(world);
        Inventory inv=new Inventory(player,new EntityEquipment());
        when(player.getInventory()).thenReturn(inv);
        var menu=new GrindstoneMenu(1,inv);
        var batch=new Batch(menu);
        var normal=ench(false);
        var curse=ench(true);
        for(int i=3;i<39;i++) menu.getSlot(i).set(new ItemStack(Items.DIRT,64));
        for(int i:new int[]{3,4,5,6,7,8,30,38}) {
            var stack=new ItemStack(switch(i){
                case 3,4,5 -> Items.FISHING_ROD;
                case 6 -> Items.DIAMOND_HELMET;
                case 7 -> Items.ENCHANTED_BOOK;
                case 8 -> Items.BOW;
                default -> Items.CROSSBOW;
            });
            if(i!=4) stack.enchant(normal,1);
            if(i==4 || i==3) stack.enchant(curse,1);
            if(i==5) stack.set(DataComponents.CUSTOM_NAME,Component.literal("保留"));
            if(i==3) stack.setDamageValue(13);
            menu.getSlot(i).set(stack);
        }
        batch.scan(false,false);
        System.out.println(batch.pending.keySet());
        assert batch.pending.keySet().equals(java.util.Set.of(3,8));
        batch.scan(true,true);
        assert batch.pending.keySet().equals(java.util.Set.of(3,5,8,30,38));
        menu.setCarried(new ItemStack(Items.APPLE));
        assert !batch.step((s,a)->{throw new AssertionError();});
        menu.setCarried(ItemStack.EMPTY);
        menu.getSlot(0).set(new ItemStack(Items.SHEARS));
        assert !batch.valid();
        menu.getSlot(0).set(ItemStack.EMPTY);
        batch.at(3).setDamageValue(14);
        assert !batch.step((s,a)->{throw new AssertionError();});
        batch.at(3).setDamageValue(13);
        batch.pending.remove(38);
        int[] clicks={0};
        while(!batch.pending.isEmpty()) {
            assert batch.step((slot,action)->{ clicks[0]++; menu.clicked(slot,0,action,player); });
        }
        assert clicks[0]==12 && batch.clear();
        assert batch.at(3).getDamageValue()==13 && batch.at(3).getEnchantments().keySet().equals(java.util.Set.of(curse));
        assert batch.at(5).getHoverName().getString().equals("保留");
        assert batch.at(8).is(Items.BOW) && batch.at(30).is(Items.CROSSBOW);
        assert Batch.removable(batch.at(38)) && !Batch.removable(batch.at(30));
        for(int i=3;i<39;i++) assert !batch.at(i).isEmpty();
        testStorage(player, normal, curse);
        LibrarySmoke.run(inv,world);
        FishingSmoke.run();
        LanguageSmoke.run();
        System.out.println("PASS: vanilla grindstone menu, full inventory, original slots, filtering, changed stack, cursor, exclusion, curse and durability");
    }
    static Result run(BatchStorage job,Player player) {
        Result result;
        do {
            result=job.step((index,action)->{
                assert index>=0 && index<job.menu.slots.size();
                assert action==ContainerInput.PICKUP || action==ContainerInput.QUICK_MOVE;
                job.menu.clicked(index,0,action,player);
            });
            assert job.menu.getCarried().isEmpty();
        } while(result==Result.MORE);
        assert result!=Result.CHANGED : job.steps;
        return result;
    }

    static void testStorage(Player player, Holder<Enchantment> normal, Holder<Enchantment> curse) {
        for (int variant=0;variant<3;variant++) {
            var inventory=new Inventory(player,new EntityEquipment());
            when(player.getInventory()).thenReturn(inventory);
            AbstractContainerMenu m=switch(variant) {
                case 0 -> ChestMenu.threeRows(2,inventory);
                case 1 -> ChestMenu.sixRows(3,inventory);
                default -> new ShulkerBoxMenu(4,inventory);
            };
            int n=m.slots.size()-36;
            ItemStack rod=new ItemStack(Items.FISHING_ROD);
            rod.setDamageValue(4); rod.enchant(normal,1);
            ItemStack bow=new ItemStack(Items.BOW);
            bow.set(DataComponents.CUSTOM_NAME,Component.literal("我的弓")); bow.enchant(curse,1);
            m.getSlot(n-1).set(bow.copy());
            m.getSlot(0).set(rod.copy());
            m.getSlot(1).set(new ItemStack(Items.ENCHANTED_BOOK));
            m.getSlot(2).set(new ItemStack(Items.BOW));
            var take=new BatchStorage(m,Mode.TAKE,Group.ALL);
            assert run(take,player)==Result.DONE && take.moved==2;
            assert ItemStack.matches(take.at(n),rod) && ItemStack.matches(take.at(n+1),bow);
            assert take.at(1).is(Items.ENCHANTED_BOOK) && take.at(2).is(Items.BOW);
            for (int i=n+2;i<n+35;i++) m.getSlot(i).set(new ItemStack(Items.STICK));
            m.getSlot(0).set(bow.copy()); m.getSlot(3).set(rod.copy());
            take=new BatchStorage(m,Mode.TAKE,Group.ALL);
            assert run(take,player)==Result.FULL && take.moved==1;
            assert ItemStack.matches(take.at(n+35),bow) && ItemStack.matches(take.at(3),rod);
            var changed=new BatchStorage(m,Mode.SORT,Group.ALL);
            m.getSlot(1).set(ItemStack.EMPTY);
            assert changed.step((i,a)->{throw new AssertionError();})==Result.CHANGED;
            m.setCarried(new ItemStack(Items.APPLE));
            assert new BatchStorage(m,Mode.TAKE,Group.ALL).step((i,a)->{throw new AssertionError();})==Result.CHANGED;
            m.setCarried(ItemStack.EMPTY);

            for (var s:m.slots) s.set(ItemStack.EMPTY);
            Batch.Click click=(i,a)->{
                assert i>=0 && i<m.slots.size() && a==ContainerInput.PICKUP;
                m.clicked(i,0,a,player);
            };
            m.getSlot(0).set(rod.copy());
            m.getSlot(1).set(bow.copy());
            var feed=new BatchStorage(m,Mode.TAKE,Group.ALL);
            assert feed.step(click)==Result.MORE;
            m.getSlot(0).set(new ItemStack(Items.COD,1)); // freshly vacated slot refilled
            assert feed.step(click)==Result.MORE : "hopper interrupted take";
            assert feed.moved==2 && ItemStack.matches(feed.at(n+1),bow);
            for(int k=0;k<260;k++) {
                if(k%4==0) m.getSlot(0).set(new ItemStack(Items.COD,1+(k/4)%64));
                assert feed.step((i,a)->{throw new AssertionError();})==Result.MORE;
            }
            m.getSlot(n-1).set(rod.copy());
            assert feed.step(click)==Result.MORE && feed.moved==3;
            assert ItemStack.matches(feed.at(n+2),rod) && feed.at(0).is(Items.COD);
            for(int k=0;k<9;k++) assert feed.step(click)==Result.MORE;
            assert feed.step(click)==Result.DONE;
            m.getSlot(2).set(rod.copy());
            var swapped=new BatchStorage(m,Mode.TAKE,Group.ALL);
            m.getSlot(2).set(new ItemStack(Items.BONE));
            assert swapped.step((i,a)->{throw new AssertionError();})==Result.MORE;
            m.getSlot(3).set(rod.copy());
            m.getSlot(n+6).set(new ItemStack(Items.DIRT));
            assert swapped.step((i,a)->{throw new AssertionError();})==Result.CHANGED;
            m.getSlot(n+6).set(ItemStack.EMPTY); // undo unrelated inventory edit, leaving 33 free slots
            var steady=new BatchStorage(m,Mode.TAKE,Group.ALL);
            for(int k=0;k<33;k++) {
                m.getSlot(3).set(rod.copy());
                assert steady.step(click)==Result.MORE && m.getCarried().isEmpty();
            }
            m.getSlot(3).set(rod.copy());
            assert steady.step(click)==Result.FULL && steady.moved==33 && ItemStack.matches(steady.at(3),rod);
            System.out.println("PASS: hopper refills, long stream, stale source, inventory protection, idle timeout and full bag "+n);
            for (var s:m.slots) s.set(ItemStack.EMPTY);
            for (int i=0;i<n;i++) m.getSlot(i).set(new ItemStack(Items.DIRT,64));
            m.getSlot(0).set(new ItemStack(Items.COD,60));
            m.getSlot(n).set(new ItemStack(Items.SALMON,2));
            m.getSlot(n+1).set(new ItemStack(Items.COD,11));
            m.getSlot(n+2).set(new ItemStack(Items.STICK,12));
            m.getSlot(n+3).set(bow.copy());
            m.getSlot(n+4).set(rod.copy());
            m.getSlot(n+27).set(new ItemStack(Items.COD,3));
            var store=new BatchStorage(m,Mode.STORE,Group.FISH);
            assert run(store,player)==Result.FULL && store.moved==4;
            assert store.at(0).getCount()==64 && store.at(n+1).getCount()==7;
            for (int i=1;i<n;i++) m.getSlot(i).set(ItemStack.EMPTY);
            store=new BatchStorage(m,Mode.STORE,Group.FISH);
            assert run(store,player)==Result.DONE && store.moved==9;
            assert store.at(n+2).getCount()==12 && store.at(n+27).getCount()==3;
            store=new BatchStorage(m,Mode.STORE,Group.ALL);
            assert run(store,player)==Result.DONE && store.moved==13;
            assert ItemStack.matches(store.at(n+3),bow) && store.at(n+27).getCount()==3;
            assert Group.JUNK.accepts(PotionContents.createItemStack(Items.POTION,Potions.WATER));
            assert !Group.JUNK.accepts(PotionContents.createItemStack(Items.POTION,Potions.HEALING));

            for (int i=0;i<n;i++) m.getSlot(i).set(ItemStack.EMPTY);
            m.getSlot(2).set(new ItemStack(Items.DIRT,40));
            m.getSlot(4).set(bow.copy());
            var named=new ItemStack(Items.DIRT,3);
            named.set(DataComponents.CUSTOM_NAME,Component.literal("Keep"));
            m.getSlot(6).set(named.copy());
            m.getSlot(n-2).set(new ItemStack(Items.DIRT,35));
            m.getSlot(n-1).set(new ItemStack(Items.COD,5));
            var mixed=new BatchStorage(m,Mode.SORT,Group.ALL);
            assert run(mixed,player)==Result.DONE;
            assert mixed.at(0).is(Items.COD) && ItemStack.matches(mixed.at(1),bow);
            int countNamed=0,full=0,rest=0;
            for(int i=2;i<5;i++) {
                var item=mixed.at(i);
                assert item.is(Items.DIRT);
                if(ItemStack.matches(item,named)) countNamed++;
                else if(item.getCount()==64) full++;
                else if(item.getCount()==11) rest++;
            }
            assert full==1 && rest==1 && countNamed==1;
            for(int i=5;i<n;i++) assert mixed.at(i).isEmpty();
            assert !Group.ALL.accepts(named) && !Group.ALL.accepts(new ItemStack(Items.DIRT));
            var rng=new java.util.Random(159);
            Item[] pool={Items.STRING,Items.COD,Items.BONE,Items.SALMON,Items.SADDLE,Items.BOW,
                Items.DIRT,Items.DIRT,Items.STONE,Items.DIAMOND,Items.ENCHANTED_BOOK,Items.FISHING_ROD,Items.COD,Items.AIR};
            for(int iteration=0;iteration<30;iteration++) {
                var totals=new java.util.HashMap<Item,Integer>();

                for(int i=0;i<n;i++) {
                    ItemStack s=new ItemStack(pool[rng.nextInt(pool.length)]);
                    if (!s.isEmpty()) s.setCount(1+rng.nextInt(s.getMaxStackSize()));
                    if (i==5) s=bow.copy();

                    if(!s.isEmpty()) totals.merge(s.getItem(),s.getCount(),Integer::sum);
                    m.getSlot(i).set(s);
                }
                var sort=new BatchStorage(m,Mode.SORT,Group.ALL);
                assert run(sort,player)==Result.DONE;
                int last=-1;
                for(int i=0;i<n;i++) {
                    ItemStack s=sort.at(i);
                    if (!s.isEmpty()) totals.merge(s.getItem(),-s.getCount(),Integer::sum);
                    int key=sortKey(s);
                    assert key>=last;
                    last=key;
                    if (!s.isEmpty() && s.getCount()<s.getMaxStackSize())
                        for(int j=i+1;j<n;j++) assert !ItemStack.isSameItemSameComponents(s,sort.at(j));
                }
                assert totals.values().stream().allMatch(x->x==0);
                assert new BatchStorage(m,Mode.SORT,Group.ALL).step((i,a)->{throw new AssertionError();})==Result.DONE;
            }
            System.out.println("PASS: "+m.getClass().getSimpleName()+" "+n+" slots, extraction, partial storage, 30 random sorts, unchanged totals");
        }
    }
}
