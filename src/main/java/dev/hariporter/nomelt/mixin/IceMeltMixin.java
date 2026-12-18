package dev.hariporter.nomelt.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.hariporter.nomelt.NoMeltSnowyBuilds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IceBlock.class)
abstract class IceMeltMixin {
    @Inject(method="randomTick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V",
        at=@At("HEAD"),cancellable=true,require=1,allow=1)
    private void nms$enabled(BlockState state,ServerLevel level,BlockPos pos,RandomSource rng,CallbackInfo ci){
        if(state.is(Blocks.ICE)&&!NoMeltSnowyBuilds.shouldIceMelt())ci.cancel();
    }
    @ModifyExpressionValue(
        method="randomTick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V",
        at=@At(value="CONSTANT",args="intValue=11"),require=1,allow=1)
    private int nms$threshold(int original,@Local(argsOnly=true) BlockState state){
        return state.is(Blocks.ICE)?NoMeltSnowyBuilds.iceThreshold(original):original;
    }
}
