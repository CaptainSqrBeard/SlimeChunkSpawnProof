package com.csqrb.slimechunkspawnproof;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = SlimechunkSpawnProof.MODID, dist = Dist.CLIENT)
public class SlimechunkSpawnProofClient {
    public SlimechunkSpawnProofClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
