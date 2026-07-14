package potionstudios.byg.neoforge.registration;

import com.google.auto.service.AutoService;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import potionstudios.byg.common.block.BYGBlockFactory;
import potionstudios.byg.common.block.BYGScaffoldingBlock;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
@AutoService(BYGBlockFactory.class)
public class NeoForgeBlockFactory implements BYGBlockFactory {

    private static Map<Supplier<? extends Block>, FlowerPotBlock> flowerPots = new HashMap<>();
    @Override
    public FlowerPotBlock createPottedBlock(Supplier<? extends Block> block, BlockBehaviour.Properties behaviour) {
        var pot = new FlowerPotBlock(() -> (FlowerPotBlock)Blocks.FLOWER_POT, block, behaviour);
        flowerPots.put(block, pot);
        return pot;
    }

    @Override
    public BYGScaffoldingBlock createScaffolding(BlockBehaviour.Properties behaviour) {
        return new BYGNeoForgeScaffoldingBlock(behaviour);
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            for (Map.Entry<Supplier<? extends Block>, FlowerPotBlock> entry : flowerPots.entrySet()) {
                ((FlowerPotBlock)Blocks.FLOWER_POT).addPlant(BuiltInRegistries.BLOCK.getKey(entry.getKey().get()), entry::getValue);
            }
        });
    }
}
