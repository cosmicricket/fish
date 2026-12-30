package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;

// a normal sign, with text colour that suits its board
public class ExhibitSignBlockEntity extends SignBlockEntity {

    public ExhibitSignBlockEntity(BlockPos pos, BlockState state) { super(ExhibitSigns.ENTITY.get(), pos, state); }

    @Override
    public BlockEntityType<?> getType() { return ExhibitSigns.ENTITY.get(); }

    @Override
    public boolean setText(SignText text, boolean front) {
        int ink = 0x26292E;
        if (getBlockState().getBlock() instanceof ExhibitSignBlock sign) ink = sign.ink;
        else if (getBlockState().getBlock() instanceof ExhibitWallSignBlock sign) ink = sign.ink;
        // an undyed sign uses the ink that suits its board, a dyed one keeps the dye
        TextColor color = text.getColor() == DyeColor.BLACK ? TextColor.fromRgb(ink) : null;
        for (int i = 0; i < 4; i++) {
            text = text.setMessage(i, text.getMessage(i, false).copy()
                    .withStyle(style -> style.withColor(color)));
        }
        return super.setText(text, front);
    }
}
