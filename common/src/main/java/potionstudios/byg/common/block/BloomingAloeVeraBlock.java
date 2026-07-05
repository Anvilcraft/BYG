package potionstudios.byg.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import potionstudios.byg.common.BYGTags;
import potionstudios.byg.common.item.BYGItems;

public class BloomingAloeVeraBlock extends DoublePlantBlock {

    public BloomingAloeVeraBlock(Properties $$0) {
        super($$0);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, @NotNull BlockGetter $$1, @NotNull BlockPos $$2) {
        return state.is(BlockTags.SAND);
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(ItemStack stack, @NotNull BlockState blockState, @NotNull Level level, @NotNull BlockPos blockPos, @NotNull Player player, @NotNull InteractionHand interactionHand, @NotNull BlockHitResult blockHitResult) {
        RandomSource random = level.random;
        BlockPos blockPos2 = blockPos.below();
        BlockPos blockPos3 = blockPos.above();

        if (player.getItemInHand(interactionHand).is(BYGTags.SHEARS.all(BYGTags.RegistryType.ITEMS)) && level.getBlockState(blockPos2).is(BlockTags.DIRT) || level.getBlockState(blockPos2).is(BlockTags.SAND)) {
            level.playSound(null, blockPos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            double d = (double) blockPos.getX() + random.nextDouble();
            double e = (double) blockPos.getY() + 1.0D;
            double f = (double) blockPos.getZ() + random.nextDouble();
            int j = 1 + level.random.nextInt(2);
            popResource(level, blockPos, new ItemStack(BYGItems.ALOE_VERA.get(), j));
            level.setBlockAndUpdate(blockPos, BYGBlocks.ALOE_VERA.defaultBlockState());
            level.neighborChanged(level.getBlockState(blockPos), blockPos, BYGBlocks.ALOE_VERA.get(), blockPos, false);
            level.neighborChanged(level.getBlockState(blockPos), blockPos, Blocks.AIR, blockPos3, false);
            level.addParticle(ParticleTypes.HAPPY_VILLAGER, d, e, f, 0.0D, 0.0D, 0.0D);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);

    }

    @Override
    public @NotNull ItemStack getCloneItemStack(@NotNull LevelReader blockGetter, @NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return new ItemStack(BYGItems.ALOE_VERA.get());
    }


}
