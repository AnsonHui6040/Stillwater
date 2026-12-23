package hk.anson.grind;

import java.util.*;
import java.util.function.Predicate;
import java.util.function.BiPredicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import hk.anson.grind.BatchLibrary.Box;

/** Find a bounded walkable route and a visible interaction point for the target container. */
final class BatchRoute {
    private static final List<Direction> SIDES=List.of(Direction.NORTH,Direction.SOUTH,Direction.WEST,Direction.EAST);

    // Check edges as well as standing positions. A blocked approach does not rule out another side.
    static Deque<BlockPos> find(Level world,BlockPos origin,BlockPos start,Predicate<BlockPos> goal) {
        if (!safe(world,start)) return null;
        return search(origin,start,(from,to)->canStep(world,from,to),goal);
    }
    static Deque<BlockPos> search(BlockPos origin,BlockPos start,BiPredicate<BlockPos,BlockPos> edge,
                                  Predicate<BlockPos> goal) {
        var queue=new ArrayDeque<BlockPos>();
        var prev=new HashMap<BlockPos,BlockPos>();
        var seen=new HashSet<BlockPos>();
        queue.add(start); seen.add(start);
        while (!queue.isEmpty()) {
            var now=queue.remove();
            if (goal.test(now)) {
                var path=new ArrayDeque<BlockPos>();
                for (var at=now;at!=null;at=prev.get(at)) path.addFirst(at);
                return path;
            }
            for (int dy:HEIGHTS) for (var dir:SIDES) {
                var next=now.relative(dir).offset(0,dy,0);
                if (next.distSqr(origin)>100 || seen.contains(next) || !edge.test(now,next)) continue;
                seen.add(next);
                prev.put(next,now);
                queue.add(next);
            }
        }
        return null;
    }
    private static final int[] HEIGHTS={0,1,-1};
    static boolean canStep(Level world,BlockPos from,BlockPos to) {
        int dy=to.getY()-from.getY();
        if (Math.abs(dy)>1 || Math.abs(from.getX()-to.getX())+Math.abs(from.getZ()-to.getZ())!=1 ||
            !safe(world,to)) return false;
        if (dy==0) return true;
        var low=dy>0?from:to;
        var high=dy>0?to:from;
        // Include the jump apex and reserve room for a return jump after stepping down.
        return clear(world.getBlockState(low.above(2))) && clear(world.getBlockState(low.above(3)))
            && clear(world.getBlockState(high.above(2)));
    }
    static boolean carpet(BlockState state) {
        return state.getBlock() instanceof CarpetBlock || state.is(Blocks.MOSS_CARPET);
    }
    private static boolean clear(BlockState state) {
        return state.isAir() || state.getBlock() instanceof BaseTorchBlock || state.is(Blocks.SHORT_GRASS);
    }
    static Vec3 eye(Level level,BlockPos feet,float height) {
        return Vec3.atBottomCenterOf(feet).add(0,height+(carpet(level.getBlockState(feet))?1.0/16:0),0);
    }
    static boolean safe(Level level,BlockPos feet) {
        if (!level.getWorldBorder().isWithinBounds(feet)) return false;
        var at=level.getBlockState(feet);
        if ((!clear(at) && !carpet(at)) || !clear(level.getBlockState(feet.above()))) return false;
        var p=feet.below();
        var floor=level.getBlockState(p);
        return floor.isFaceSturdy(level,p,Direction.UP) && floor.getFluidState().isEmpty()
            && !floor.is(Blocks.MAGMA_BLOCK) && !floor.is(Blocks.ICE) && !floor.is(Blocks.PACKED_ICE)
            && !floor.is(Blocks.BLUE_ICE) && !floor.is(Blocks.FROSTED_ICE) && !floor.is(Blocks.POWDER_SNOW)
            && !floor.is(Blocks.CACTUS) && !floor.is(Blocks.SLIME_BLOCK);
    }
    // Probe the exposed faces, including their edges. Only accept the first vanilla outline hit.
    private static final double[] SAMPLES={0.5,0.012,0.988,0.25,0.75,0.125,0.875};
    private static BlockHitResult trace(Level world,LocalPlayer player,Vec3 eye,Vec3 end,Box box,double reach) {
        var hit=world.clip(new ClipContext(eye,end,ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
        return hit.getType()==HitResult.Type.BLOCK && box.contains(hit.getBlockPos())
            && eye.distanceToSqr(hit.getLocation())<=reach*reach ? hit : null;
    }
    static BlockHitResult fromPlayer(Level world,LocalPlayer player,Box box) {
        var eye=player.getEyePosition();
        double reach=player.blockInteractionRange();
        // Keep a manually lined-up narrow opening even if it falls between the face samples.
        var look=Vec3.directionFromRotation(player.getXRot(),player.getYRot());
        var direct=trace(world,player,eye,eye.add(look.scale(reach)),box,reach);
        return direct!=null?direct:visible(world,player,eye,box);
    }
    static BlockHitResult visible(Level world,LocalPlayer player,Vec3 eye,Box box) {
        double reach=player.blockInteractionRange();
        for (BlockPos p:new BlockPos[]{box.first(),box.second()}) {
            if (p==null || eye.distanceToSqr(Vec3.atCenterOf(p))>(reach+0.87)*(reach+0.87)) continue;
            var shape=world.getBlockState(p).getShape(world,p);
            if (shape.isEmpty()) continue;
            var bounds=shape.bounds().move(p);
            if (bounds.distanceToSqr(eye)>reach*reach) continue;
            for (var side:Direction.values()) {
                var axis=side.getAxis();
                boolean positive=side.getAxisDirection()==Direction.AxisDirection.POSITIVE;
                double face=positive?bounds.max(axis):bounds.min(axis);
                if (positive?eye.get(axis)<=face:eye.get(axis)>=face) continue;
                for (double a:SAMPLES) for (double b:SAMPLES) {
                    double x=axis==Direction.Axis.X?face:bounds.minX+a*bounds.getXsize();
                    double y=axis==Direction.Axis.Y?face:bounds.minY+b*bounds.getYsize();
                    double z=axis==Direction.Axis.Z?face:bounds.minZ+(axis==Direction.Axis.X?a:b)*bounds.getZsize();
                    // Continue a fraction beyond the surface so an endpoint hit is not rounded away.
                    var end=eye.lerp(new Vec3(x,y,z),1.0001);
                    var hit=trace(world,player,eye,end,box,reach);
                    if (hit!=null) return hit;
                }
            }
        }
        return null;
    }
}
