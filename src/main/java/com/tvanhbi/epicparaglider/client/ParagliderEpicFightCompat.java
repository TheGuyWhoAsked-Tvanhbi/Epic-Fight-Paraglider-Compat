package com.tvanhbi.epicparaglider.client;

import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.ModList;
import tictim.paraglider.api.movement.Movement;
import yesman.epicfight.api.client.event.EpicFightClientEventHooks.Render;
import yesman.epicfight.api.client.event.types.render.ValidatePlayerModelEvent;
import yesman.epicfight.client.world.capabilites.entitypatch.player.AbstractClientPlayerPatch;

public final class ParagliderEpicFightCompat {
    private ParagliderEpicFightCompat() {}

    public static void register() {
        Render.VALIDATE_PLAYER_MODEL_TO_RENDER.registerEvent(ParagliderEpicFightCompat::onValidatePlayerModel);
    }

    private static void onValidatePlayerModel(ValidatePlayerModelEvent event) {
        AbstractClientPlayerPatch<?> playerPatch = event.getPlayerPatch();
        if (!(playerPatch.getOriginal() instanceof Player player)) {
            return;
        }

        if (isParagliding(player)) {
            event.setShouldRender(false);
        }
    }

    private static boolean isParagliding(Player player) {
        if (!ModList.get().isLoaded("paraglider")) {
            return false;
        }
        return Movement.get(player).state().paragliding();
    }
}