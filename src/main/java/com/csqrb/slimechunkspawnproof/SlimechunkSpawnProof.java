package com.csqrb.slimechunkspawnproof;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(SlimechunkSpawnProof.MODID)
public class SlimechunkSpawnProof {
    public static final String MODID = "slimechunkspawnproof";
    public static final Logger LOGGER = LogUtils.getLogger();
    public SlimechunkSpawnProof(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
