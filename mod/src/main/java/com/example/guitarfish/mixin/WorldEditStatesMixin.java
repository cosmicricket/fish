package com.example.guitarfish.mixin;

import com.example.guitarfish.WorldEditStates;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// WorldEdit takes minutes to list the states of the tank glass. This hands it the list the quick way.
// Does nothing when WorldEdit is not installed.
@Pseudo
@Mixin(targets = "com.sk89q.worldedit.world.block.BlockState", remap = false)
public class WorldEditStatesMixin {
    @Inject(method = "generateStateMap", at = @At("HEAD"), cancellable = true, remap = false)
    private static void guitarfish$quickStates(@Coerce Object type, CallbackInfoReturnable<Map<?, ?>> info) {
        Map<?, ?> states = WorldEditStates.build(type);
        if (states != null) info.setReturnValue(states);
    }
}
