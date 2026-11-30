package de.niclasl.herobrines_world.datagen;

import com.google.common.collect.ImmutableMap;
import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.registries.blocks.ModBlocks;
import de.niclasl.herobrines_world.common.registries.blocks.custom.*;
import de.niclasl.herobrines_world.common.registries.blocks.properties.BossFragmentType;
import de.niclasl.herobrines_world.common.registries.blocks.properties.ColorProperty;
import de.niclasl.herobrines_world.common.registries.blocks.properties.FarmerMode;
import de.niclasl.herobrines_world.common.registries.blocks.properties.LogicMode;
import de.niclasl.herobrines_world.common.registries.items.ModArmorMaterials;
import de.niclasl.herobrines_world.common.registries.items.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.properties.numeric.CompassAngle;
import net.minecraft.client.renderer.item.properties.numeric.CompassAngleState;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplate;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {
    private final TextureSlot texture0 = TextureSlot.create("0");
    private final TextureSlot texture1 = TextureSlot.create("1");
    private final TextureSlot portal = TextureSlot.create("portal");
    private final TextureSlot slab = TextureSlot.create("slab");
    private final TextureSlot unlit = TextureSlot.create("unlit");
    private final TextureSlot lit = TextureSlot.create("lit");

    public static final Map<Block, TexturedModel> TEXTURED_MODELS = ImmutableMap.<Block, TexturedModel>builder()
            .put(ModBlocks.BLUE_SANDSTONE.get(), TexturedModel.TOP_BOTTOM_WITH_WALL.get(ModBlocks.BLUE_SANDSTONE.get()))
            .put(ModBlocks.BLUE_SMOOTH_SANDSTONE.get(), TexturedModel.createAllSame(TextureMapping.getBlockTexture(ModBlocks.BLUE_SANDSTONE.get(), "_top")))
            .put(
                    ModBlocks.BLUE_CUT_SANDSTONE.get(),
                    TexturedModel.COLUMN
                            .get(ModBlocks.BLUE_SANDSTONE.get())
                            .updateTextures(p_465393_ -> p_465393_.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.BLUE_CUT_SANDSTONE.get())))
            )
            .put(ModBlocks.BLUE_CHISELED_SANDSTONE.get(), TexturedModel.COLUMN.get(ModBlocks.BLUE_CHISELED_SANDSTONE.get()).updateTextures(p_465378_ -> {
                p_465378_.put(TextureSlot.END, TextureMapping.getBlockTexture(ModBlocks.BLUE_SANDSTONE.get(), "_top"));
                p_465378_.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.BLUE_CHISELED_SANDSTONE.get()));
            }))
            .build();

    public ModModelProvider(PackOutput output) {
        super(output, HerobrinesWorld.MOD_ID);
    }

    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        generateLumberjackTable(blockModels);
        generateSignal(blockModels);
        blockModels.createTrivialCube(ModBlocks.ASH_BLOCK.get());
        generateHerobrinesRealmPortalBlock(blockModels);
        generateUnderworldPortalBlock(blockModels);
        family(blockModels, ModBlocks.BLUE_SANDSTONE.get()).wall(ModBlocks.BLUE_SANDSTONE_WALL.get()).slab(ModBlocks.BLUE_SANDSTONE_SLAB.get()).stairs(ModBlocks.BLUE_SANDSTONE_STAIRS.get());
        family(blockModels, ModBlocks.BLUE_CHISELED_SANDSTONE.get());
        family(blockModels, ModBlocks.BLUE_SMOOTH_SANDSTONE.get()).stairs(ModBlocks.BLUE_SMOOTH_SANDSTONE_STAIRS.get()).slab(ModBlocks.BLUE_SMOOTH_SANDSTONE_SLAB.get());
        family(blockModels, ModBlocks.BLUE_CUT_SANDSTONE.get()).slab(ModBlocks.BLUE_CUT_SANDSTONE_SLAB.get());
        blockModels.createTrivialCube(ModBlocks.HEROBRINE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.CURSED_STONE.get());
        blockModels.createTrivialCube(ModBlocks.ABYSSAL_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.FROZEN_HEART_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_FROZEN_HEART_ORE.get());
        blockModels.createTrivialCube(ModBlocks.GREEN_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_GREEN_ORE.get());
        blockModels.createTrivialCube(ModBlocks.ASH_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_ASH_ORE.get());
        blockModels.createTrivialCube(ModBlocks.HEROBRINE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_HEROBRINE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.PLATINE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_PLATIN_ORE.get());
        generateDelayer(blockModels);
        generateLogicGate(blockModels);
        generateAutoFarmer(blockModels);
        generateBatteryCharger(blockModels);
        generateStorageController(blockModels);
        generateCardReader(blockModels);
        generateBossSpawner(blockModels);

        itemModels.generateFlatItem(ModItems.HEROBRINE_DIAMOND.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ASH_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ASH_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FROZEN_HEART.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_BOSS_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.NICLASL_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ENTITY_303_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GOOD_HEROBRINE_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BAD_HEROBRINE_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHRISTMAS_NICLASL_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);

        TextureMapping oreDetector = new TextureMapping()
                .put(texture0, TextureMapping.getBlockTexture(Blocks.REDSTONE_BLOCK))
                .put(texture1, TextureMapping.getBlockTexture(Blocks.POLISHED_BLACKSTONE_BRICKS))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(Blocks.POLISHED_BLACKSTONE_BRICKS));

        Identifier oreDetectorId = generateOreDetector().create(
                ModItems.ORE_DETECTOR.get(),
                oreDetector,
                itemModels.modelOutput
        );

        itemModels.itemModelOutput.accept(
                ModItems.ORE_DETECTOR.get(),
                ItemModelUtils.plainModel(oreDetectorId)
        );

        itemModels.generateFlatItem(ModItems.NATURE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.NATURE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.NATURE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.NATURE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.NATURE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FIRE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FIRE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FIRE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FIRE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FIRE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.PLATIN_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.PLATIN_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.PLATIN_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.PLATIN_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.PLATIN_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateTrimmableItem(ModItems.NATURE_HELMET.get(), ModArmorMaterials.NATURE, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.NATURE_CHESTPLATE.get(), ModArmorMaterials.NATURE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.NATURE_LEGGINGS.get(), ModArmorMaterials.NATURE, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.NATURE_BOOTS.get(), ModArmorMaterials.NATURE, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModels.generateTrimmableItem(ModItems.FIRE_HELMET.get(), ModArmorMaterials.FIRE, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.FIRE_CHESTPLATE.get(), ModArmorMaterials.FIRE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.FIRE_LEGGINGS.get(), ModArmorMaterials.FIRE, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.FIRE_BOOTS.get(), ModArmorMaterials.FIRE, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModels.generateTrimmableItem(ModItems.HEROBRINE_HELMET.get(), ModArmorMaterials.HEROBRINE, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.HEROBRINE_CHESTPLATE.get(), ModArmorMaterials.HEROBRINE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.HEROBRINE_LEGGINGS.get(), ModArmorMaterials.HEROBRINE, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.HEROBRINE_BOOTS.get(), ModArmorMaterials.HEROBRINE, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModels.generateTrimmableItem(ModItems.PLATIN_HELMET.get(), ModArmorMaterials.PLATIN, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.PLATIN_CHESTPLATE.get(), ModArmorMaterials.PLATIN, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.PLATIN_LEGGINGS.get(), ModArmorMaterials.PLATIN, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.PLATIN_BOOTS.get(), ModArmorMaterials.PLATIN, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModels.generateFlatItem(ModItems.HEROBRINES_REALM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.UNDERWORLD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_GEMSTONE.get(), ModelTemplates.FLAT_ITEM);
        generateStandardCompassItem(itemModels, ModItems.WAYPOINT_COMPASS.get());
        itemModels.generateFlatItem(ModItems.HEROBRINE_RELIC.get(), ModelTemplates.FLAT_ITEM);

        TextureMapping battery = new TextureMapping()
                .put(texture0, TextureMapping.getItemTexture(ModItems.BATTERY.get()))
                .put(texture1, new Material(Identifier.fromNamespaceAndPath(
                        HerobrinesWorld.MOD_ID, "item/iron_block"
                )))
                .put(TextureSlot.PARTICLE, TextureMapping.getItemTexture(ModItems.BATTERY.get()));

        Identifier batteryId = generateBattery().create(
                ModItems.BATTERY.get(),
                battery,
                itemModels.modelOutput
        );

        itemModels.itemModelOutput.accept(
                ModItems.BATTERY.get(),
                ItemModelUtils.plainModel(batteryId)
        );

        TextureMapping smartChip = new TextureMapping()
                .put(texture0, TextureMapping.getItemTexture(ModItems.SMART_CHIP.get()))
                .put(TextureSlot.PARTICLE, TextureMapping.getItemTexture(ModItems.SMART_CHIP.get()));

        Identifier smartChipId = generateSmartChip().create(
                ModItems.SMART_CHIP.get(),
                smartChip,
                itemModels.modelOutput
        );

        itemModels.itemModelOutput.accept(
                ModItems.SMART_CHIP.get(),
                ItemModelUtils.plainModel(smartChipId)
        );

        TextureMapping smartChipCase = new TextureMapping()
                .put(texture0, TextureMapping.getItemTexture(ModItems.SMART_CHIP_CASE.get()))
                .put(TextureSlot.PARTICLE, TextureMapping.getItemTexture(ModItems.SMART_CHIP_CASE.get()));

        Identifier smartChipCaseId = generateSmartChipCase().create(
                ModItems.SMART_CHIP_CASE.get(),
                smartChipCase,
                itemModels.modelOutput
        );

        itemModels.itemModelOutput.accept(
                ModItems.SMART_CHIP_CASE.get(),
                ItemModelUtils.plainModel(smartChipCaseId)
        );

        itemModels.generateFlatItem(ModItems.PLATIN_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.KEY_CARD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HEROBRINE_BOSS_FRAGMENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ENTITY_303_FRAGMENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateSpear(ModItems.NATURE_SPEAR.get());
        itemModels.generateSpear(ModItems.FIRE_SPEAR.get());
        itemModels.generateSpear(ModItems.HEROBRINE_SPEAR.get());
        itemModels.generateSpear(ModItems.PLATIN_SPEAR.get());
    }

    public BlockModelGenerators.BlockFamilyProvider family(BlockModelGenerators generators, Block block) {
        TexturedModel texturedmodel = TEXTURED_MODELS.getOrDefault(block, TexturedModel.CUBE.get(block));
        return generators.new BlockFamilyProvider(texturedmodel.getMapping()).fullBlock(block, texturedmodel.getTemplate());
    }

    @Override
    protected @NonNull Stream<? extends Holder<Block>> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream();
    }

    @Override
    protected @NonNull Stream<? extends Holder<Item>> getKnownItems() {
        return ModItems.ITEMS.getEntries().stream();
    }

    private void generateLumberjackTable(BlockModelGenerators bMG) {
        bMG.createTrivialBlock(
                ModBlocks.LUMBERJACK_TABLE.get(),
                TexturedModel.createDefault(
                        (block) -> new TextureMapping()
                                .put(TextureSlot.DOWN, TextureMapping.getBlockTexture(block, "_bottom"))
                                .put(TextureSlot.UP, TextureMapping.getBlockTexture(block, "_top"))
                                .put(TextureSlot.NORTH, TextureMapping.getBlockTexture(block, "_front"))
                                .put(TextureSlot.SOUTH, TextureMapping.getBlockTexture(block, "_side"))
                                .put(TextureSlot.EAST, TextureMapping.getBlockTexture(block, "_side"))
                                .put(TextureSlot.WEST, TextureMapping.getBlockTexture(block, "_front"))
                                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(block, "_front")),
                        ModelTemplates.CUBE
                )
        );
    }

    private void generateSignal(BlockModelGenerators bMG) {
        Map<ColorProperty, ItemModel.Unbaked> itemModels = new HashMap<>();
        Map<ColorProperty, Identifier> offModels = new HashMap<>();
        Map<ColorProperty, Identifier> onModels = new HashMap<>();

        for (ColorProperty color : ColorProperty.values()) {
            offModels.put(
                    color,
                    bMG.createSuffixedVariant(
                            ModBlocks.SIGNAL.get(),
                            "_" + color.getSerializedName(),
                            ModelTemplates.CUBE_ALL,
                            TextureMapping::cube
                    )
            );
            itemModels.put(
                    color,
                    ItemModelUtils.plainModel(offModels.get(color))
            );
            onModels.put(
                    color,
                    bMG.createSuffixedVariant(
                            ModBlocks.SIGNAL.get(),
                            "_" + color.getSerializedName() + "_on",
                            ModelTemplates.CUBE_ALL,
                            TextureMapping::cube
                    )
            );
        }

        bMG.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.SIGNAL.get())
                        .with(PropertyDispatch.initial(SignalBlock.COLOR, SignalBlock.LIT)
                                .generate((color, lit) -> {
                                    Identifier model = lit
                                            ? onModels.get(color)
                                            : offModels.get(color);
                                    return BlockModelGenerators.plainVariant(model);
                                })
                        )
        );

        bMG.itemModelOutput
                .accept(
                        ModBlocks.SIGNAL.asItem(),
                        ItemModelUtils.selectBlockItemProperty(
                                SignalBlock.COLOR,
                                ItemModelUtils.plainModel(offModels.get(ColorProperty.RED)),
                                itemModels
                        )
                );
    }

    private void generateHerobrinesRealmPortalBlock(BlockModelGenerators blockModels) {
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(ModBlocks.HEROBRINES_REALM_PORTAL.get())
                                .with(
                                        PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_AXIS)
                                                .select(Direction.Axis.X, BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.HEROBRINES_REALM_PORTAL.get(), "_ns")))
                                                .select(Direction.Axis.Z, BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.HEROBRINES_REALM_PORTAL.get(), "_ew")))
                                )
                );

        ExtendedModelTemplate template_ew = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(portal)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(6, 0, 0)
                        .to(10, 16, 16)
                        .face(Direction.EAST, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                )
                .build();

        ExtendedModelTemplate template_ns = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(portal)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(0, 0, 6)
                        .to(16, 16, 10)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                )
                .build();

        TextureMapping underworldPortal = new TextureMapping()
                .put(portal, TextureMapping.getBlockTexture(ModBlocks.HEROBRINES_REALM_PORTAL.get()))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.HEROBRINES_REALM_PORTAL.get()));

        template_ew.create(
                ModelLocationUtils.getModelLocation(ModBlocks.HEROBRINES_REALM_PORTAL.get(), "_ew"),
                underworldPortal,
                blockModels.modelOutput
        );

        template_ns.create(
                ModelLocationUtils.getModelLocation(ModBlocks.HEROBRINES_REALM_PORTAL.get(), "_ns"),
                underworldPortal,
                blockModels.modelOutput
        );
    }

    private void generateUnderworldPortalBlock(BlockModelGenerators blockModels) {
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(ModBlocks.UNDERWORLD_PORTAL.get())
                                .with(
                                        PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_AXIS)
                                                .select(Direction.Axis.X, BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.UNDERWORLD_PORTAL.get(), "_ns")))
                                                .select(Direction.Axis.Z, BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.UNDERWORLD_PORTAL.get(), "_ew")))
                                )
                );

        ExtendedModelTemplate template_ew = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(portal)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(6, 0, 0)
                        .to(10, 16, 16)
                        .face(Direction.EAST, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                )
                .build();

        ExtendedModelTemplate template_ns = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(portal)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(0, 0, 6)
                        .to(16, 16, 10)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 16, 16)
                                .texture(portal))
                )
                .build();

        TextureMapping underworldPortal = new TextureMapping()
                .put(portal, TextureMapping.getBlockTexture(ModBlocks.UNDERWORLD_PORTAL.get()))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.UNDERWORLD_PORTAL.get()));

        template_ew.create(
                ModelLocationUtils.getModelLocation(ModBlocks.UNDERWORLD_PORTAL.get(), "_ew"),
                underworldPortal,
                blockModels.modelOutput
        );

        template_ns.create(
                ModelLocationUtils.getModelLocation(ModBlocks.UNDERWORLD_PORTAL.get(), "_ns"),
                underworldPortal,
                blockModels.modelOutput
        );
    }

    private void generateDelayer(BlockModelGenerators blockModels) {
        ExtendedModelTemplate template = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(slab)
                .requiredTextureSlot(TextureSlot.TOP)
                .requiredTextureSlot(unlit)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .ambientOcclusion(false)
                .element(element -> element.from(0, 0, 0)
                        .to(16, 2, 16)
                        .face(Direction.NORTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.NORTH))
                        .face(Direction.EAST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.EAST))
                        .face(Direction.SOUTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.SOUTH))
                        .face(Direction.WEST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.WEST))
                        .face(Direction.UP, face -> face.uvs(0, 0, 16, 16)
                                .texture(TextureSlot.TOP).cullface(Direction.UP))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 16, 16)
                                .texture(slab).cullface(Direction.DOWN))
                )
                .element(element -> element.from(4, 2, 11)
                        .to(6, 7, 13)
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.UP, face -> face.uvs(7, 6, 9,  8)
                                .texture(unlit))
                )
                .element(element -> element.from(10, 2, 11)
                        .to(12, 7, 13)
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.UP, face -> face.uvs(7, 6, 9,  8)
                                .texture(unlit))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0f, 2.5f, 2.5f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0f, 2.5f, 2.5f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, 45, 0).translation(0f, 2.75f, 0f).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -135, 0).translation(0f, 2.75f, 0f).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 3, 0).scale(0.25f, 0.25f, 0.25f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(30, -135, 0).scale(0.625f, 0.625f, 0.625f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(-90, 0, 0).translation(0, 0, -3).scale(0.75f, 0.5f, 0.75f))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(0, -180, 0))
                .build();

        ExtendedModelTemplate template_on = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(slab)
                .requiredTextureSlot(TextureSlot.TOP)
                .requiredTextureSlot(lit)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .ambientOcclusion(false)
                .element(element -> element.from(0, 0, 0)
                        .to(16, 2, 16)
                        .face(Direction.NORTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.NORTH))
                        .face(Direction.EAST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.EAST))
                        .face(Direction.SOUTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.SOUTH))
                        .face(Direction.WEST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.WEST))
                        .face(Direction.UP, face -> face.uvs(0, 0, 16, 16)
                                .texture(TextureSlot.TOP).cullface(Direction.UP))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 16, 16)
                                .texture(slab).cullface(Direction.DOWN))
                )
                .element(element -> element.from(4, 2, 11)
                        .to(6, 7, 13)
                        .shade(false)
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.UP, face -> face.uvs(7, 6, 9,  8)
                                .texture(lit))
                )
                .element(element -> element.from(10, 2, 11)
                        .to(12, 7, 13)
                        .shade(false)
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.UP, face -> face.uvs(7, 6, 9,  8)
                                .texture(lit))
                )
                .element(element -> element.from(3.5f, 1.5f, 10.5f)
                        .to(6.5f, 4.5f, 13.5f)
                        .shade(false)
                        .face(Direction.UP, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(3.5f, 7.5f, 10.5f)
                        .to(6.5f, 10.5f, 13.5f)
                        .shade(false)
                        .face(Direction.DOWN, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(3.5f, 4.5f, 7.5f)
                        .to(6.5f, 7.5f, 10.5f)
                        .shade(false)
                        .face(Direction.SOUTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(3.5f, 4.5f, 13.5f)
                        .to(6.5f, 7.5f, 16.5f)
                        .shade(false)
                        .face(Direction.NORTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(0.5f, 4.5f, 10.5f)
                        .to(3.5f, 7.5f, 13.5f)
                        .shade(false)
                        .face(Direction.EAST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(6.5f, 4.5f, 10.5f)
                        .to(9.5f, 7.5f, 13.5f)
                        .shade(false)
                        .face(Direction.WEST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(9.5f, 1.5f, 10.5f)
                        .to(12.5f, 4.5f, 13.5f)
                        .shade(false)
                        .face(Direction.UP, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(9.5f, 7.5f, 10.5f)
                        .to(12.5f, 10.5f, 13.5f)
                        .shade(false)
                        .face(Direction.DOWN, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(9.5f, 4.5f, 7.5f)
                        .to(12.5f, 7.5f, 10.5f)
                        .shade(false)
                        .face(Direction.SOUTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(9.5f, 4.5f, 13.5f)
                        .to(12.5f, 7.5f, 16.5f)
                        .shade(false)
                        .face(Direction.NORTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(6.5f, 4.5f, 10.5f)
                        .to(9.5f, 7.5f, 13.5f)
                        .shade(false)
                        .face(Direction.EAST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(12.5f, 4.5f, 10.5f)
                        .to(15.5f, 7.5f, 13.5f)
                        .shade(false)
                        .face(Direction.WEST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .build();

        TextureMapping textures = new TextureMapping()
                .put(slab, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.DELAYER.get()))
                .put(unlit, TextureMapping.getBlockTexture(Blocks.REDSTONE_TORCH, "_off"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.DELAYER.get()));

        TextureMapping textures_on = new TextureMapping()
                .put(slab, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.DELAYER.get(), "_on"))
                .put(lit, TextureMapping.getBlockTexture(Blocks.REDSTONE_TORCH))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.DELAYER.get(), "_on"));

        Identifier offModel = template.create(
                ModelLocationUtils.getModelLocation(ModBlocks.DELAYER.get()),
                textures,
                blockModels.modelOutput
        );

        Identifier onModel = template_on.create(
                ModelLocationUtils.getModelLocation(ModBlocks.DELAYER.get(), "_on"),
                textures_on,
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.DELAYER.get())
                        .with(PropertyDispatch.initial(DelayerBlock.FACING, DelayerBlock.POWERED)
                                        .select(Direction.NORTH, false, BlockModelGenerators.plainVariant(offModel).with(BlockModelGenerators.Y_ROT_180))
                                        .select(Direction.EAST, false, BlockModelGenerators.plainVariant(offModel).with(BlockModelGenerators.Y_ROT_270))
                                        .select(Direction.SOUTH, false, BlockModelGenerators.plainVariant(offModel))
                                        .select(Direction.WEST, false, BlockModelGenerators.plainVariant(offModel).with(BlockModelGenerators.Y_ROT_90))
                                        .select(Direction.NORTH, true, BlockModelGenerators.plainVariant(onModel).with(BlockModelGenerators.Y_ROT_180))
                                        .select(Direction.EAST, true, BlockModelGenerators.plainVariant(onModel).with(BlockModelGenerators.Y_ROT_270))
                                        .select(Direction.SOUTH, true, BlockModelGenerators.plainVariant(onModel))
                                        .select(Direction.WEST, true, BlockModelGenerators.plainVariant(onModel).with(BlockModelGenerators.Y_ROT_90))
                        )
        );
    }

    private void generateLogicGate(BlockModelGenerators blockModels) {
        ExtendedModelTemplate offTemplate = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(slab)
                .requiredTextureSlot(TextureSlot.TOP)
                .requiredTextureSlot(unlit)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(0, 0, 0).to(16, 2, 16)
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 16, 16)
                                .texture(slab).cullface(Direction.DOWN))

                        .face(Direction.UP, face -> face.uvs(0, 0, 16, 16)
                                .texture(TextureSlot.TOP))
                        .face(Direction.NORTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.NORTH))
                        .face(Direction.SOUTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.SOUTH))
                        .face(Direction.WEST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.WEST))
                        .face(Direction.EAST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.EAST))
                )
                .element(element -> element.from(3, 2, 7).to(5, 7, 9)
                        .face(Direction.UP, face -> face.uvs(7, 6, 9, 8)
                                .texture(unlit))
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                )
                .element(element -> element.from(11, 2, 7).to(13, 7, 9)
                        .face(Direction.UP, face -> face.uvs(7, 6, 9, 8)
                                .texture(unlit))
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(unlit))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0, 2.5f, 2.5f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0, 2.5f, 2.5f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, 45, 0).translation(0, 2.75f, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -135, 0).translation(0, 2.75f, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 3, 0).scale(0.25f, 0.25f, 0.25f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(30, -135, 0).scale(0.625f, 0.625f, 0.625f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(-90, 0, 0).translation(0, 0, -3).scale(0.75f, 0.5f, 0.75f))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(0, -180, 0))
                .build();

        ExtendedModelTemplate onTemplate = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(slab)
                .requiredTextureSlot(TextureSlot.TOP)
                .requiredTextureSlot(lit)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(0, 0, 0).to(16, 2, 16)
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 16, 16)
                                .texture(slab).cullface(Direction.DOWN))
                        .face(Direction.UP, face -> face.uvs(0, 0, 16, 16)
                                .texture(TextureSlot.TOP))
                        .face(Direction.NORTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.NORTH))
                        .face(Direction.SOUTH, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.SOUTH))
                        .face(Direction.WEST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.WEST))
                        .face(Direction.EAST, face -> face.uvs(0, 14, 16, 16)
                                .texture(slab).cullface(Direction.EAST))
                )
                .element(element -> element.from(3, 2, 7).to(5, 7, 9)
                        .shade(false)
                        .face(Direction.UP, face -> face.uvs(7, 6, 9, 8)
                                .texture(lit))
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                )
                .element(element -> element.from(11, 2, 7).to(13, 7, 9)
                        .shade(false)
                        .face(Direction.UP, face -> face.uvs(7, 6, 9, 8)
                                .texture(lit))
                        .face(Direction.NORTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.SOUTH, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.WEST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                        .face(Direction.EAST, face -> face.uvs(7, 6, 9, 11)
                                .texture(lit))
                )
                .element(element -> element.from(2.5f, 1.5f, 6.5f).to(5.5f, 4.5f, 9.5f)
                        .shade(false)
                        .face(Direction.UP, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(2.5f, 7.5f, 6.5f).to(5.5f, 10.5f, 9.5f)
                        .shade(false)
                        .face(Direction.DOWN, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(2.5f, 4.5f, 3.5f).to(5.5f, 7.5f, 6.5f)
                        .shade(false)
                        .face(Direction.SOUTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(2.5f, 4.5f, 9.5f).to(5.5f, 7.5f, 12.5f)
                        .shade(false)
                        .face(Direction.NORTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(-0.5f, 4.5f, 6.5f).to(2.5f, 7.5f, 9.5f)
                        .shade(false)
                        .face(Direction.EAST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(5.5f, 4.5f, 6.5f).to(8.5f, 7.5f, 9.5f)
                        .shade(false)
                        .face(Direction.WEST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(10.5f, 1.5f, 6.5f).to(13.5f, 4.5f, 9.5f)
                        .shade(false)
                        .face(Direction.UP, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(10.5f, 7.5f, 6.5f).to(13.5f, 10.5f, 9.5f)
                        .shade(false)
                        .face(Direction.DOWN, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(10.5f, 4.5f, 3.5f).to(13.5f, 7.5f, 6.5f)
                        .shade(false)
                        .face(Direction.SOUTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(10.5f, 4.5f, 9.5f).to(13.5f, 7.5f, 12.5f)
                        .shade(false)
                        .face(Direction.NORTH, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(7.5f, 4.5f, 6.5f).to(10.5f, 7.5f, 9.5f)
                        .shade(false)
                        .face(Direction.EAST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .element(element -> element.from(13.5f, 4.5f, 6.5f).to(16.5f, 7.5f, 9.5f)
                        .shade(false)
                        .face(Direction.WEST, face -> face.uvs(6, 5, 7, 6)
                                .texture(lit))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0, 2.5f, 2.5f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0, 2.5f, 2.5f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, 45, 0).translation(0, 2.75f, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -135, 0).translation(0, 2.75f, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 3, 0).scale(0.25f, 0.25f, 0.25f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(30, -135, 0).scale(0.625f, 0.625f, 0.625f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(-90, 0, 0).translation(0, 0, -3).scale(0.75f, 0.5f, 0.75f))
                .build();

        TextureMapping offTextures = new TextureMapping()
                .put(slab, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.LOGIC_GATE_BLOCK.get()))
                .put(unlit, TextureMapping.getBlockTexture(Blocks.REDSTONE_TORCH, "_off"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.LOGIC_GATE_BLOCK.get()));

        TextureMapping onTextures = new TextureMapping()
                .put(slab, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.LOGIC_GATE_BLOCK.get(), "_on"))
                .put(lit, TextureMapping.getBlockTexture(Blocks.REDSTONE_TORCH))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.LOGIC_GATE_BLOCK.get(), "_on"));

        Identifier logicGateId = offTemplate.create(
                ModelLocationUtils.getModelLocation(ModBlocks.LOGIC_GATE_BLOCK.get()),
                offTextures,
                blockModels.modelOutput
        );

        Identifier logicGateOnId = onTemplate.create(
                ModelLocationUtils.getModelLocation(ModBlocks.LOGIC_GATE_BLOCK.get(), "_on"),
                onTextures,
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.LOGIC_GATE_BLOCK.get())
                        .with(PropertyDispatch.initial(LogicGateBlock.FACING, LogicGateBlock.MODE, LogicGateBlock.POWERED)
                                .select(Direction.NORTH, LogicMode.AND, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.NORTH, LogicMode.AND, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.EAST, LogicMode.AND, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.EAST, LogicMode.AND, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.SOUTH, LogicMode.AND, false, BlockModelGenerators.plainVariant(logicGateId))
                                .select(Direction.SOUTH, LogicMode.AND, true, BlockModelGenerators.plainVariant(logicGateOnId))
                                .select(Direction.WEST, LogicMode.AND, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.WEST, LogicMode.AND, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.NORTH, LogicMode.OR, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.NORTH, LogicMode.OR, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.EAST, LogicMode.OR, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.EAST, LogicMode.OR, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.SOUTH, LogicMode.OR, false, BlockModelGenerators.plainVariant(logicGateId))
                                .select(Direction.SOUTH, LogicMode.OR, true, BlockModelGenerators.plainVariant(logicGateOnId))
                                .select(Direction.WEST, LogicMode.OR, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.WEST, LogicMode.OR, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.NORTH, LogicMode.NOT, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.NORTH, LogicMode.NOT, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.EAST, LogicMode.NOT, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.EAST, LogicMode.NOT, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.SOUTH, LogicMode.NOT, false, BlockModelGenerators.plainVariant(logicGateId))
                                .select(Direction.SOUTH, LogicMode.NOT, true, BlockModelGenerators.plainVariant(logicGateOnId))
                                .select(Direction.WEST, LogicMode.NOT, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.WEST, LogicMode.NOT, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.NORTH, LogicMode.XOR, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.NORTH, LogicMode.XOR, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.EAST, LogicMode.XOR, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.EAST, LogicMode.XOR, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.SOUTH, LogicMode.XOR, false, BlockModelGenerators.plainVariant(logicGateId))
                                .select(Direction.SOUTH, LogicMode.XOR, true, BlockModelGenerators.plainVariant(logicGateOnId))
                                .select(Direction.WEST, LogicMode.XOR, false, BlockModelGenerators.plainVariant(logicGateId).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.WEST, LogicMode.XOR, true, BlockModelGenerators.plainVariant(logicGateOnId).with(BlockModelGenerators.Y_ROT_90))
                        )
        );
    }

    private void generateAutoFarmer(BlockModelGenerators blockModels) {
        Block block = ModBlocks.AUTO_FARMER.get();
        Map<FarmerMode, Identifier> offModels = new HashMap<>();
        Map<FarmerMode, Identifier> onModels = new HashMap<>();
        Map<FarmerMode, ItemModel.Unbaked> itemModels = new HashMap<>();

        for (FarmerMode mode : FarmerMode.values()) {

            String name = mode.getSerializedName();

            String suffix = "_" + mode.getSerializedName() + "_side";
            String suffix_on = "_" + mode.getSerializedName() + "_side" + "_on";

            TextureMapping textureMapping = new TextureMapping()
                    .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                    .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_bottom"))
                    .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, suffix));
            TextureMapping textureMapping1 = new TextureMapping()
                    .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                    .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_bottom"))
                    .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, suffix_on));

            Identifier off = blockModels.createSuffixedVariant(
                    block,
                    "_" + name,
                    ModelTemplates.CUBE_BOTTOM_TOP,
                    (_) -> textureMapping
            );

            Identifier on = blockModels.createSuffixedVariant(
                    block,
                    "_" + name + "_on",
                    ModelTemplates.CUBE_BOTTOM_TOP,
                    (_) -> textureMapping1
            );

            offModels.put(mode, off);
            onModels.put(mode, on);

            itemModels.put(
                    mode,
                    ItemModelUtils.plainModel(off)
            );
        }

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.AUTO_FARMER.get())
                        .with(PropertyDispatch.initial(AutoFarmerBlock.FARMER_MODE, AutoFarmerBlock.POWERED)
                                .generate((color, powered) -> {
                                    Identifier model = powered
                                            ? onModels.get(color)
                                            : offModels.get(color);
                                    return BlockModelGenerators.plainVariant(model);
                                })
                        )
        );

        blockModels.itemModelOutput
                .accept(
                        ModBlocks.AUTO_FARMER.asItem(),
                        ItemModelUtils.selectBlockItemProperty(
                                AutoFarmerBlock.FARMER_MODE,
                                ItemModelUtils.plainModel(offModels.get(FarmerMode.BREAKER)),
                                itemModels
                        )
                );
    }

    private void generateBatteryCharger(BlockModelGenerators blockModels) {
        ExtendedModelTemplate template = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(texture0)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(4, 6, 0).to(12, 7, 3)
                        .face(Direction.NORTH, face -> face.uvs(2f, 5f, 6f, 5.5f)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0.5f, 7.5f, 2f, 8f)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(2f, 5.5f, 6f, 6f)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(7.5f, 6.5f, 9f, 7f)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(8f, 1.5f, 4f, 0f)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(8f, 1.5f, 4f, 3f)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 12, 0).to(12, 13, 2)
                        .face(Direction.NORTH, face -> face.uvs(2f, 6f, 6f, 6.5f)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(7.5f, 7f, 8.5f, 7.5f)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6f, 5f, 10f, 5.5f)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(7.5f, 7.5f, 8.5f, 8f)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(8, 4, 4, 3)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(8, 4, 4, 5)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 7, 0).to(12, 12, 1)
                        .face(Direction.NORTH, face -> face.uvs(0f, 0f, 4f, 2.5f)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(2f, 6.5f, 2.5f, 9f)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0f, 2.5f, 4f, 5f)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(2.5f, 6.5f, 3f, 9f)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(10f, 6f, 6f, 5.5f)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(10f, 6f, 6f, 6.5f)
                                .texture(texture0))
                )
                .element(element -> element.from(11, 7, 1).to(12, 12, 2)
                        .face(Direction.NORTH, face -> face.uvs(3f, 6.5f, 3.5f, 9f)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(3.5f, 6.5f, 4f, 9f)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(4f, 6.5f, 4.5f, 9f)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(4.5f, 6.5f, 5f, 9f)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(8.5f, 1f, 8f, 0.5f)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(8.5f, 1f, 8f, 1.5f)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 7, 1).to(5, 12, 2)
                        .face(Direction.NORTH, face -> face.uvs(5f, 6.5f, 5.5f, 9f)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(5.5f, 6.5f, 6f, 9f)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6f, 6.5f, 6.5f, 9f)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6.5f, 6.5f, 7f, 9f)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(2f, 8.5f, 1.5f, 8f)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(8.5f, 1.5f, 8f, 2f)
                                .texture(texture0))
                )
                .element(element -> element.from(7, 7, 1).to(9, 12, 2)
                        .face(Direction.NORTH, face -> face.uvs(0f, 5f, 1f, 7.5f)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(7f, 6.5f, 7.5f, 9f)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(1f, 5f, 2f, 7.5f)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0f, 7.5f, 0.5f, 10f)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(9f, 0.5f, 8f, 0f)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(1.5f, 8f, 0.5f, 8.5f)
                                .texture(texture0))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0f, 0.25f, 0f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0f, 0.25f, 0f).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, 45, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, 45, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 3, 0).scale(0.25f, 0.25f, 0.25f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(30, 0, 0).translation(0f, -2.75f, 0f).scale(0.625f, 0.625f, 0.625f))
                .transform(ItemDisplayContext.HEAD, transform -> transform
                        .translation(0f, 6.75f, 1.75f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(0, 180, 0).translation(0, 0, -3).scale(0.5f, 0.5f, 0.5f))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(180, 180, 180).translation(0f, 0f, 3.75f))
                .build();

        TextureMapping textures = new TextureMapping()
                .put(texture0, TextureMapping.getBlockTexture(ModBlocks.BATTERY_CHARGER.get()))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.BATTERY_CHARGER.get()));

        TextureMapping textures_on = new TextureMapping()
                .put(texture0, TextureMapping.getBlockTexture(ModBlocks.BATTERY_CHARGER.get(), "_on"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.BATTERY_CHARGER.get(), "_on"));

        Identifier batteryCharger = template.create(
                ModBlocks.BATTERY_CHARGER.get(),
                textures,
                blockModels.modelOutput
        );

        Identifier batteryChargerOn = template.create(
                ModelLocationUtils.getModelLocation(ModBlocks.BATTERY_CHARGER.get(), "_on"),
                textures_on,
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.BATTERY_CHARGER.get())
                        .with(PropertyDispatch.initial(BatteryChargerBlock.FACING, BatteryChargerBlock.POWERED)
                                .select(Direction.NORTH, false, BlockModelGenerators.plainVariant(batteryCharger).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.NORTH, true, BlockModelGenerators.plainVariant(batteryChargerOn).with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.EAST, false, BlockModelGenerators.plainVariant(batteryCharger).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.EAST, true, BlockModelGenerators.plainVariant(batteryChargerOn).with(BlockModelGenerators.Y_ROT_270))
                                .select(Direction.SOUTH, false, BlockModelGenerators.plainVariant(batteryCharger))
                                .select(Direction.SOUTH, true, BlockModelGenerators.plainVariant(batteryChargerOn))
                                .select(Direction.WEST, false, BlockModelGenerators.plainVariant(batteryCharger).with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.WEST, true, BlockModelGenerators.plainVariant(batteryChargerOn).with(BlockModelGenerators.Y_ROT_90))
                        )
        );
    }

    private void generateStorageController(BlockModelGenerators blockModels) {
        Block block = ModBlocks.STORAGE_CONTROLLER.get();
        TextureMapping textureMapping = new TextureMapping()
                .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(block, "_front"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side"))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_bottom"));
        TextureMapping textureMapping1 = new TextureMapping()
                .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(block, "_front_on"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side_on"))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_bottom"));
        Identifier identifier = ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.create(block, textureMapping, blockModels.modelOutput);
        MultiVariant multiVariant = BlockModelGenerators.plainVariant(identifier);
        MultiVariant multiVariant1 = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.createWithSuffix(block, "_on", textureMapping1, blockModels.modelOutput));
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(block).with(BlockModelGenerators.createBooleanModelDispatch(StorageControllerBlock.POWERED, multiVariant1, multiVariant)).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT)
                );
    }

    private void generateCardReader(BlockModelGenerators blockModels) {
        Block block = ModBlocks.CARD_READER.get();
        TextureMapping textureMapping = new TextureMapping()
                .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(block, "_front"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block));
        TextureMapping textureMapping1 = new TextureMapping()
                .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(block, "_front_on"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block));
        Identifier identifier = ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.create(block, textureMapping, blockModels.modelOutput);
        MultiVariant multivariant = BlockModelGenerators.plainVariant(identifier);
        MultiVariant multivariant1 = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.createWithSuffix(block, "_on", textureMapping1, blockModels.modelOutput));
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(block).with(BlockModelGenerators.createBooleanModelDispatch(CardReaderBlock.POWERED, multivariant1, multivariant)).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT)
                );
    }

    private void generateBossSpawner(BlockModelGenerators blockModels) {
        ExtendedModelTemplate template = ExtendedModelTemplateBuilder.builder()
                .requiredTextureSlot(texture0)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(2, 0, 2).to(14, 1, 14)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 12, 12)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 12, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 1, 3).to(13, 2, 13)
                        .face(Direction.NORTH, face -> face.uvs(2, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(2, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face
                                .uvs(0, 0, 10, 10).texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 2, 10, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 2, 4).to(12, 3, 12)
                        .face(Direction.NORTH, face -> face.uvs(4, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(4, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 8, 8)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 4, 8, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(5, 3, 5).to(11, 10, 11)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 6, 7)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 6, 7)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 6, 7)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 6, 7)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 6, 6)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 6, 6)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 10, 4).to(12, 11, 12)
                        .face(Direction.NORTH, face -> face.uvs(4, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(4, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 8, 8)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 4, 8, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 11, 3).to(13, 12, 13)
                        .face(Direction.NORTH, face -> face.uvs(2, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(2, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 10, 10)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 2, 10, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(2, 12, 2).to(4, 13, 14)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(1, 13, 2).to(3, 14, 14)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(12, 12, 2).to(14, 13, 14)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face
                                .uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(13, 13, 2).to(15, 14, 14)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 12, 2).to(12, 13, 4)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(10, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 8, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 10, 8, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 13, 1).to(13, 14, 3)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(10, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 10, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 10, 10, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 12, 12).to(12, 13, 14)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(10, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 8, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 8, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 10, 8, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 13, 13).to(13, 14, 15)
                        .face(Direction.NORTH, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(10, 1, 12, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 10, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 10, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 10, 10, 12)
                                .texture(texture0))
                )
                .element(element -> element.from(2, 13, 1).to(3, 14, 2)
                        .face(Direction.NORTH, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 1, 1)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(13, 13, 1).to(14, 14, 2)
                        .face(Direction.NORTH, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 1, 1)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(13, 13, 14).to(14, 14, 15)
                        .face(Direction.NORTH, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 1, 1)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(2, 13, 14).to(3, 14, 15)
                        .face(Direction.NORTH, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(1, 1, 2, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 1, 1)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 1, 1, 2)
                                .texture(texture0))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0, 2.5f, 0).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .rotation(75, 45, 0).translation(0, 2.5f, 0).scale(0.375f, 0.375f, 0.375f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, 45, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -135, 0).scale(0.4f, 0.4f, 0.4f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 3, 0).scale(0.25f, 0.25f, 0.25f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(30, -135, 0).scale(0.625f, 0.625f, 0.625f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .scale(0.5f, 0.5f, 0.5f))
                .build();

        TextureMapping textures = new TextureMapping()
                .put(texture0, TextureMapping.getBlockTexture(Blocks.POLISHED_ANDESITE))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(Blocks.POLISHED_ANDESITE));

        Identifier bossSpawnerId = template.create(
                ModBlocks.BOSS_SPAWNER.get(),
                textures,
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.BOSS_SPAWNER.get())
                        .with(PropertyDispatch.initial(BossSpawnBlock.FRAGMENT_TYPE)
                                .select(BossFragmentType.HEROBRINE, BlockModelGenerators.plainVariant(bossSpawnerId))
                                .select(BossFragmentType.ENTITY_303, BlockModelGenerators.plainVariant(bossSpawnerId)))
        );
    }

    private ExtendedModelTemplate generateOreDetector() {
        return ExtendedModelTemplateBuilder.builder()
                .parent(Identifier.withDefaultNamespace("item/generated"))
                .requiredTextureSlot(texture0)
                .requiredTextureSlot(texture1)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(3, 0, 2).to(13, 1, 12)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 10, 10)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 10, 10)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 1, 2).to(13, 2, 12)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 10, 1)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 10, 10)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 10, 10)
                                .texture(texture1))
                )
                .element(element -> element.from(7, 2, 6).to(9, 6, 8)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(7, 5, 7).to(9, 9, 9)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(7, 8, 8).to(9, 12, 10)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(7, 11, 9).to(9, 15, 11)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(7, 14, 10).to(9, 18, 12)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(7, 17, 11).to(9, 21, 13)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 4)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(5, 19, 11).to(11, 21, 13)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(5, 19, 15).to(11, 21, 17)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 6, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(3, 19, 13).to(5, 21, 15)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .element(element -> element.from(11, 19, 13).to(13, 21, 15)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 2, 2)
                                .texture(texture1))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .translation(0f, -7.25f, -2.5f).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .translation(0f, -7.25f, -2.5f).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .translation(-4.5f, -1.75f, 1.13f).scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .translation(-4.5f, -1.75f, 1.13f).scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0f, 1.75f, 0f).scale(0.5f, 0.5f, 0.5f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .translation(0f, -1.75f, 0f).scale(0.7f, 0.7f, 0.7f))
                .transform(ItemDisplayContext.HEAD, transform -> transform
                        .rotation(0, -180, 0).translation(0, 13, 7))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(0, -90, 0).translation(0f, -2.25f, 0f).scale(0.9f, 0.9f, 0.9f))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(0, -180, 0))
                .build();
    }

    private void generateStandardCompassItem(ItemModelGenerators iMG, Item item) {
        List<RangeSelectItemModel.Entry> list = iMG.createCompassModels(item);
        iMG.itemModelOutput
                .accept(
                        item,
                        ItemModelUtils.conditional(
                                ItemModelUtils.hasComponent(DataComponents.LODESTONE_TRACKER),
                                ItemModelUtils.rangeSelect(new CompassAngle(true, CompassAngleState.CompassTarget.LODESTONE), 32.0F, list),
                                ItemModelUtils.rangeSelect(new CompassAngle(true, CompassAngleState.CompassTarget.SPAWN), 32.0F, list)
                        )
                );
    }

    private ExtendedModelTemplate generateBattery() {
        return ExtendedModelTemplateBuilder.builder()
                .parent(Identifier.withDefaultNamespace("item/generated"))
                .requiredTextureSlot(texture0)
                .requiredTextureSlot(texture1)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(7, 0, 7).to(9, 6, 9)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 2, 6)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 2, 6)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 2, 6)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 2, 6)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(4, 2, 2, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(4, 0, 2, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(7.5f, 5.5f, 7.5f).to(8.5f, 6.5f, 8.5f)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 0, 0)
                                .texture(texture1))
                        .face(Direction.EAST, face -> face.uvs(0, 0,0, 0)
                                .texture(texture1))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 0, 0)
                                .texture(texture1))
                        .face(Direction.WEST, face -> face.uvs(0, 0,0, 0)
                                .texture(texture1))
                        .face(Direction.UP, face -> face.uvs(0, 0, 0, 0)
                                .texture(texture1))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 0, 0)
                                .texture(texture1))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .translation(0, 3, 1).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .translation(0, 3, 1).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, -90, 25).translation(1.13f, 3.2f, 1.13f)
                        .scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -90, 25).translation(1.13f, 3.2f, 1.13f)
                        .scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 2, 0)
                        .scale(0.5f, 0.5f, 0.5f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .translation(0f, 4.75f, 0f))
                .transform(ItemDisplayContext.HEAD, transform -> transform
                        .rotation(0, -180, 0).translation(0, 13, 7))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(0, -180, 0))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(0, -180, 0))
                .build();
    }

    private ExtendedModelTemplate generateSmartChip() {
        return ExtendedModelTemplateBuilder.builder()
                .parent(Identifier.withDefaultNamespace("item/generated"))
                .requiredTextureSlot(texture0)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(5, 0, 5).to(11, 1, 11)
                        .face(Direction.NORTH, face -> face.uvs(0, 0, 5, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 0, 5, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 0, 5, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 0, 5, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 6, 6)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 0, 6, 6)
                                .texture(texture0))
                )
                .element(element -> element.from(6, 0, 3).to(7, 1, 5)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(9, 0, 3).to(10, 1, 5)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 2, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(6, 0, 11).to(7, 1, 13)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 0, 9).to(5, 1, 10)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(3, 0, 6).to(5, 1, 7)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(11, 0, 6).to(13, 1, 7)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(11, 0, 9).to(13, 1, 10)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(9, 0, 11).to(10, 1, 13)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 2, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(6, 1, 6).to(10, 2, 10)
                        .face(Direction.NORTH, face -> face.uvs(0, 6, 4, 7)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 6, 4, 7)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 6, 4, 7)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 6, 4, 7)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 6, 4, 10)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 6, 4, 10)
                                .texture(texture0))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .translation(0f, 4.75f, 1f).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .translation(0f, 4.75f, 1f).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, -90, 25).translation(1.13f, 7.45f, 1.13f).scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -90, 25).translation(1.13f, 7.45f, 1.13f).scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 2, 0).scale(0.5f, 0.5f, 0.5f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(90, 0, 0).translation(0f, 0.25f, 0f))
                .transform(ItemDisplayContext.HEAD, transform -> transform
                        .rotation(0, -180, 0).translation(0f, 15f, 1.25f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(-90, -180, 0).translation(0, 0, -7))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(0, -180, 0))
                .build();
    }

    private ExtendedModelTemplate generateSmartChipCase() {
        return ExtendedModelTemplateBuilder.builder()
                .parent(Identifier.withDefaultNamespace("item/generated"))
                .requiredTextureSlot(texture0)
                .requiredTextureSlot(TextureSlot.PARTICLE)
                .element(element -> element.from(5, 0, 5).to(11, 1, 11)
                        .face(Direction.NORTH, face -> face.uvs(0, 6, 6, 7)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(0, 6, 6, 7)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(0, 6, 6, 7)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(0, 6, 6, 7)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(0, 0, 6, 6)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(0, 5, 6, 11)
                                .texture(texture0))
                )
                .element(element -> element.from(6, 0, 4).to(7, 1, 5)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 1, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 1)
                                .texture(texture0))
                )
                .element(element -> element.from(9, 0, 3).to(10, 1, 5)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 2, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 2)
                                .texture(texture0))
                )
                .element(element -> element.from(6, 0, 11).to(7, 1, 12)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 1, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 1)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 0, 9).to(5, 1, 10)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 1, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 1)
                                .texture(texture0))
                )
                .element(element -> element.from(4, 0, 6).to(5, 1, 7)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 1, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 1)
                                .texture(texture0))
                )
                .element(element -> element.from(11, 0, 6).to(12, 1, 7)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 1, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 1)
                                .texture(texture0))
                )
                .element(element -> element.from(11, 0, 9).to(12, 1, 10)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 1, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 1)
                                .texture(texture0))
                )
                .element(element -> element.from(9, 0, 11).to(10, 1, 13)
                        .face(Direction.NORTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.EAST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.SOUTH, face -> face.uvs(6, 0, 7, 1)
                                .texture(texture0))
                        .face(Direction.WEST, face -> face.uvs(6, 0, 7, 2)
                                .texture(texture0))
                        .face(Direction.UP, face -> face.uvs(7, 2, 6, 0)
                                .texture(texture0))
                        .face(Direction.DOWN, face -> face.uvs(7, 0, 6, 2)
                                .texture(texture0))
                )
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform
                        .translation(0f, 4.75f, 1f).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform
                        .translation(0f, 4.75f, 1f).scale(0.55f, 0.55f, 0.55f))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform
                        .rotation(0, -90, 25).translation(1.13f, 7.45f, 1.13f).scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform
                        .rotation(0, -90, 25).translation(1.13f, 7.45f, 1.13f).scale(0.68f, 0.68f, 0.68f))
                .transform(ItemDisplayContext.GROUND, transform -> transform
                        .translation(0, 2, 0).scale(0.5f, 0.5f, 0.5f))
                .transform(ItemDisplayContext.GUI, transform -> transform
                        .rotation(90, 0, 0).translation(0f, 0.25f, 0f))
                .transform(ItemDisplayContext.HEAD, transform -> transform
                        .rotation(0, -180, 0).translation(0f, 15f, 1.25f))
                .transform(ItemDisplayContext.FIXED, transform -> transform
                        .rotation(-90, -180, 0).translation(0, 0, -7))
                .transform(ItemDisplayContext.ON_SHELF, transform -> transform
                        .rotation(0, -180, 0))
                .build();
    }
}