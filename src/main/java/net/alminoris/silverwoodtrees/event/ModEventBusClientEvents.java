package net.alminoris.silverwoodtrees.event;

import net.alminoris.silverwoodtrees.SilverwoodTrees;
import net.alminoris.silverwoodtrees.block.entity.ModBlockEntities;
import net.alminoris.silverwoodtrees.entity.client.ModModelLayers;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import static net.alminoris.silverwoodtrees.util.helper.ModBlockSetsHelper.WOOD_NAMES;

@EventBusSubscriber(modid = SilverwoodTrees.MOD_ID, value = Dist.CLIENT)
public class ModEventBusClientEvents
{
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        for(String name : WOOD_NAMES)
        {
            event.registerLayerDefinition(ModModelLayers.BOAT_LAYERS.get(name), BoatModel::createBodyModel);
            event.registerLayerDefinition(ModModelLayers.CHEST_BOAT_LAYERS.get(name), ChestBoatModel::createBodyModel);
        }
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_SIGN.get(), SignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_HANGING_SIGN.get(), HangingSignRenderer::new);
    }
}