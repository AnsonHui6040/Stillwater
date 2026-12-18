package hk.anson.grind;

import java.util.*;
import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;
import hk.anson.grind.BatchLibrary.Box;

/** Find a bounded walkable route and a visible interaction point for the target container. */
final class BatchRoute {
    private static final List<Direction> SIDES=List.of(Direction.NORTH,Direction.SOUTH,Direction.WEST,Direction.EAST);

    // Breadth-first search, no diagonal corner cuts, jumping, dropping, doors or block breaking.
    static Deque<BlockPos> find(BlockPos origin,BlockPos start,Predicate<BlockPos> safe,Predicate<BlockPos> goal) {
        if (!safe.test(start)) return null;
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
            for (var dir:SIDES) {
                var next=now.relative(dir);
                if (next.distSqr(origin)>100 || !seen.add(next) || !safe.test(next)) continue;
                prev.put(next,now);
                queue.add(next);
            }
        }
        return null;
    }
    static boolean safe(Level level,BlockPos feet) {
        if (!level.getWorldBorder().isWithinBounds(feet) ||
            !level.getBlockState(feet).isAir() || !level.getBlockState(feet.above()).isAir()) return false;
        var p=feet.below();
        var floor=level.getBlockState(p);
        return floor.isFaceSturdy(level,p,Direction.UP) && floor.getFluidState().isEmpty()
            && !floor.is(Blocks.MAGMA_BLOCK) && !floor.is(Blocks.ICE) && !floor.is(Blocks.PACKED_ICE)
            && !floor.is(Blocks.BLUE_ICE) && !floor.is(Blocks.FROSTED_ICE) && !floor.is(Blocks.POWDER_SNOW)
            && !floor.is(Blocks.CACTUS) && !floor.is(Blocks.SLIME_BLOCK);
    }
    static BlockHitResult visible(Level world,LocalPlayer player,Vec3 eye,Box box) {
        double reach=player.blockInteractionRange()-0.08;
        for (BlockPos p:new BlockPos[]{box.first(),box.second()}) {
            if (p==null) continue;
            Vec3 center=Vec3.atCenterOf(p);
            if (eye.distanceToSqr(center)>(reach+1)*(reach+1)) continue;
            for (double offset:new double[]{0,0.29,-0.29}) {
                var hit=world.clip(new ClipContext(eye,center.add(0,offset,0),
                    ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
                if (hit.getType()==HitResult.Type.BLOCK && box.contains(hit.getBlockPos())
                    && eye.distanceToSqr(hit.getLocation())<=reach*reach) return hit;
            }
        }
        return null;
    }
}
