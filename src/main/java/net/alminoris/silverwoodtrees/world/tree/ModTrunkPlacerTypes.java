package net.alminoris.silverwoodtrees.world.tree;

import net.alminoris.silverwoodtrees.SilverwoodTrees;
import net.alminoris.silverwoodtrees.world.tree.custom.StaghornSumacTrunkPlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModTrunkPlacerTypes
{
    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS =
            DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, SilverwoodTrees.MOD_ID);

    public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<StaghornSumacTrunkPlacer>> STAGHORN_SUMAC_TRUNK_PLACER =
            TRUNK_PLACERS.register("staghorn_sumac_trunk_placer",
                    () -> new TrunkPlacerType<>(StaghornSumacTrunkPlacer.CODEC));

    public static void register(IEventBus eventBus)
    {
        TRUNK_PLACERS.register(eventBus);
    }
}