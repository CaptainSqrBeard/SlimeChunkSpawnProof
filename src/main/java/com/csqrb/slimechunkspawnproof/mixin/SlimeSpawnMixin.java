package com.csqrb.slimechunkspawnproof.mixin;

import com.csqrb.slimechunkspawnproof.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Slime.class)
public class SlimeSpawnMixin {
    @Inject(method = "checkSlimeSpawnRules", at = @At("HEAD"), cancellable = true, order = 500)
    private static void slimechunkspawnproof$checkSlimeSpawnRules(
            EntityType<Slime> slime,
            LevelAccessor level,
            MobSpawnType spawnType,
            BlockPos pos,
            RandomSource random,
            CallbackInfoReturnable<Boolean> cir)
    {
        if (Config.ENABLED.getAsBoolean() && level instanceof WorldGenLevel worldGenLevel && pos.getY() < 40 && !Monster.isDarkEnoughToSpawn(worldGenLevel, pos, random)) {
            cir.setReturnValue(false);
        }
    }
}
