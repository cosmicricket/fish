package com.example.guitarfish;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

class Sides {
    // which side of the cell a new flat piece sticks to: against a wall you click,
    // on your near edge when you click a floor, flat on the floor or ceiling if sneaking
    static Direction pick(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        Player player = context.getPlayer();
        if (face.getAxis().isHorizontal() || player == null || player.isShiftKeyDown()) return face.getOpposite();
        return context.getHorizontalDirection().getOpposite();
    }

    static VoxelShape slab(Direction d) {
        double t = 1.0D / 16.0D;
        int x = d.getStepX(), y = d.getStepY(), z = d.getStepZ();
        return Shapes.box(x > 0 ? 1 - t : 0, y > 0 ? 1 - t : 0, z > 0 ? 1 - t : 0,
                x < 0 ? t : 1, y < 0 ? t : 1, z < 0 ? t : 1);
    }
}
