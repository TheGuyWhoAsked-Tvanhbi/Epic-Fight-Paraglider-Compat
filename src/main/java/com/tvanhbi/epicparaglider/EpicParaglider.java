package com.tvanhbi.epicparaglider;

import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import tictim.paraglider.api.movement.Movement;
import yesman.epicfight.api.client.event.EpicFightClientEventHooks.Render;
import yesman.epicfight.api.client.event.types.render.ValidatePlayerModelEvent;
import yesman.epicfight.client.world.capabilites.entitypatch.player.AbstractClientPlayerPatch;

@Mod(value = EpicParaglider.MODID, dist = Dist.CLIENT)
public class EpicParaglider {
    public static final String MODID = "epic_paraglider";

    public EpicParaglider(IEventBus modEventBus) {
        modEventBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(ClientCompat::register);
    }

    private static final class ClientCompat {
        private static void register() {
            if (!ModList.get().isLoaded("epicfight") || !ModList.get().isLoaded("paraglider")) {
                return;
            }
            Render.VALIDATE_PLAYER_MODEL_TO_RENDER.registerEvent(ClientCompat::onValidatePlayerModel);
        }

        private static void onValidatePlayerModel(ValidatePlayerModelEvent event) {
            AbstractClientPlayerPatch<?> playerPatch = event.getPlayerPatch();
            if (!(playerPatch.getOriginal() instanceof Player player)) {
                return;
            }

            if (Movement.get(player).state().paragliding()) {
                event.setShouldRender(false);
            }
        }
    }
}