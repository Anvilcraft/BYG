package potionstudios.byg.common.world.structure;

import potionstudios.byg.reg.RegistrationProvider;
import potionstudios.byg.reg.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import potionstudios.byg.BYG;
import potionstudios.byg.common.world.structure.arch.ArchPiece;
import potionstudios.byg.common.world.structure.volcano.VolcanoPiece;

import java.util.Locale;

public class BYGStructurePieceTypes {
    public static final RegistrationProvider<StructurePieceType> PROVIDER = RegistrationProvider.get(Registries.STRUCTURE_PIECE, BYG.MOD_ID);
    public static final RegistryObject<StructurePieceType, StructurePieceType> ARCH_PIECE = setFullContextPieceId(ArchPiece::new, "ArchPiece");
    public static final RegistryObject<StructurePieceType, StructurePieceType> VOLCANO_PIECE = setFullContextPieceId(VolcanoPiece::new, "VolcanoPiece");
    public static final RegistryObject<StructurePieceType, StructurePieceType> ANCIENT_TREE_PIECE = setFullContextPieceId(AncientTreePiece::new, "AncientTreePiece");

    private static RegistryObject<StructurePieceType, StructurePieceType> setFullContextPieceId(StructurePieceType type, String id) {
        return PROVIDER.register(id.toLowerCase(Locale.ROOT), () -> type);
    }

    public static void bootStrap() {
    }
}
