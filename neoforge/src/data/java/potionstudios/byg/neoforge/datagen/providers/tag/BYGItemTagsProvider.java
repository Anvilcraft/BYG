package potionstudios.byg.neoforge.datagen.providers.tag;

import potionstudios.byg.reg.RegistryObject;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import potionstudios.byg.BYG;
import potionstudios.byg.common.BYGTags;
import potionstudios.byg.common.BYGTags.RegistryType;
import potionstudios.byg.common.block.BYGBlockTags;
import potionstudios.byg.common.block.BYGWoodTypes;
import potionstudios.byg.common.item.BYGItems;
import potionstudios.byg.common.item.GrowerItem;
import potionstudios.byg.neoforge.datagen.util.DatagenUtils;
import potionstudios.byg.neoforge.datagen.util.PredicatedTagProvider;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static net.minecraft.tags.ItemTags.create;
import static potionstudios.byg.BYG.createLocation;
import static potionstudios.byg.common.BYGTags.*;

public class BYGItemTagsProvider extends ItemTagsProvider {
    public BYGItemTagsProvider(DataGenerator p_126530_, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> future, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_126530_.getPackOutput(), pLookupProvider, future, BYG.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        for (BYGWoodTypes type : BYGWoodTypes.values()) {
            tag(type.logTag().item(), type.log(), type.strippedLog(), type.wood(), type.strippedWood());
        }

        final var saplingsTag = tag(SAPLINGS.byg(RegistryType.ITEMS));
        for(RegistryObject<Item, GrowerItem> growerItemRegistryObject :BYGItems.SAPLINGS) {
            saplingsTag.add(growerItemRegistryObject.get());
        }

        BYGBlockTagsProvider.EXTRA_WOOD_TYPES.forEach(type -> copy(BlockTags.create(type), create(type)));

        copy(BYGTags.LOGS);
        copy(BYGTags.LOGS_THAT_BURN);
        copy(BOOKSHELVES);
        copy(BlockTags.PLANKS, ItemTags.PLANKS);
        copy(BlockTags.TRAPDOORS, ItemTags.TRAPDOORS);
        copy(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS);
        copy(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS);
        copy(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES);
        copy(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES);
        copy(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS);
        copy(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS);
        copy(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS);
        copy(BYGBlockTags.WOODEN_FENCE_GATES, create(BYGBlockTags.WOODEN_FENCE_GATES.location()));

        copy(STAIRS);
        copy(SLABS);
        copy(BUTTONS);
        copy(SAND);
        copy(SCAFFOLDING);
        copy(CAMPFIRES);
        copy(ICE);
        copy(ORES);

        copy(BYGBlockTags.MUSHROOMS, bygTag("mushrooms"));

        new PredicatedTagProvider<>(BYGItems.PROVIDER)
                .add(isBlockType(LeavesBlock.class), LEAVES.byg(RegistryType.ITEMS)) // Can't copy this one due to slight differences
                .run(this::tag);

        tag(STICKS.byg(RegistryType.ITEMS)).add(Items.STICK);
        tag(SHEARS.byg(RegistryType.ITEMS)).add(Items.SHEARS);

        for (BYGTags tag : BYGTags.values()) {
            DatagenUtils.addBYGTag(this::tag, tag, Registries.ITEM);
        }

        DatagenUtils.sortTagsAlphabeticallyAndRemoveDuplicateTagEntries(this.builders);
    }

    private void copy(BYGTags tag) {
        copy(tag.byg(BYGTags.RegistryType.BLOCKS), tag.byg(BYGTags.RegistryType.ITEMS));
    }

    private static TagKey<Item> bygTag(String path) {
        return create(createLocation(path));
    }

    private static Predicate<ResourceKey<Item>> isBlockType(Class<? extends Block> clazz) {
        return itemKey -> {
            Item item = BuiltInRegistries.ITEM.get(itemKey);


            return item instanceof BlockItem bi && clazz.isInstance(bi.getBlock());
        };
    }

    @SafeVarargs
    @SuppressWarnings("ALL")
    private void tag(TagKey<Item> tag, Supplier<? extends ItemLike>... items) {
        this.tag(tag).add(Arrays.stream(items).filter(Objects::nonNull).map(Supplier::get).map(ItemLike::asItem).toArray(Item[]::new));
    }
}
