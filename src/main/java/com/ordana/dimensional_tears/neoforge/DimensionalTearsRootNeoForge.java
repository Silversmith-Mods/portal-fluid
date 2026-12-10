//? neoforge {
/*package com.ordana.dimensional_tears.neoforge;

import com.ordana.dimensional_tears.ClientHelper;
import com.ordana.dimensional_tears.DimensionalTearsPlatform;
import com.ordana.dimensional_tears.DimensionalTearsRoot;
import com.ordana.dimensional_tears.blocks.DimensionalTearsCauldronBlock;
import com.ordana.dimensional_tears.neoforge.reg.ModFluidTypes;
import com.ordana.dimensional_tears.reg.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.RegisterCauldronFluidContentEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = DimensionalTearsRootNeoForge.MOD_ID)
@Mod(DimensionalTearsRoot.MOD_ID)
public class DimensionalTearsRootNeoForge {

    public static final String MOD_ID = DimensionalTearsRoot.MOD_ID;

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        InteractionResult interactionResult = ModInteractionEvents.onBlockClicked(event.getItemStack(), event.getEntity(), event.getLevel(), event.getHand(), event.getHitVec());

        if (interactionResult != InteractionResult.PASS) {
            event.setCanceled(true);
            event.setCancellationResult(interactionResult);
        }
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        ResourceKey<? extends Registry<?>> key = event.getRegistryKey();
        if (key.equals(Registries.BLOCK)) {
           DimensionalTearsRoot.setInitiated();;
            ModCreativeTabs.registerItemsToTabs();
            ModBlocks.init();
            ModEffects.init();
            ModComponents.init();
            ModParticles.init();
            ModSoundEvents.init();
            ModWorldgenFeatures.bootstrap();
        } else if (key.equals(Registries.FLUID)) {
            ModFluids.init();
            ModFluidTypes.init();
        } else if (key.equals(Registries.ITEM)) {
            ModItems.init();
        }
        //FIXME
//        ModLootOverrides.INSTANCE.register();
//        RegHelper.addLootTableInjects(ModLootInjects::onLootInject);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void registerCauldron(RegisterCauldronFluidContentEvent event) {
        event.register(ModBlocks.DIMENSIONAL_TEARS_CAULDRON, ModFluids.DIMENSIONAL_TEARS, FluidType.BUCKET_VOLUME, DimensionalTearsCauldronBlock.LEVEL);
    }

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        DimensionalTearsRoot.registerMessages(type -> {
            registrar.playToClient(type.type(), type.codec(), (payload, context)->{
                payload.handle(new ClientHelper.NetworkContext(context.player()));
            });
        });
    }

    @SubscribeEvent
    public static void registerPayloads(LootTableLoadEvent event) {
        if (event.getKey().equals(BuiltInLootTables.PIGLIN_BARTERING) && DimensionalTearsRoot.CONFIG.obtaining.PIGLINS_GIVE_CRYING_OBSIDIAN) {
			HolderLookup.RegistryLookup<Enchantment> enchantments = event.getRegistries().lookupOrThrow(Registries.ENCHANTMENT);
            event.setTable(LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                    .add(LootItem.lootTableItem(Items.BOOK).setWeight(5).apply((new EnchantRandomlyFunction.Builder()).withEnchantment(enchantments.getOrThrow(Enchantments.SOUL_SPEED))))
                    .add(LootItem.lootTableItem(Items.IRON_BOOTS).setWeight(8).apply((new EnchantRandomlyFunction.Builder()).withEnchantment(enchantments.getOrThrow(Enchantments.SOUL_SPEED))))
                    .add(LootItem.lootTableItem(Items.POTION).setWeight(8).apply(SetPotionFunction.setPotion(Potions.FIRE_RESISTANCE)))
                    .add(LootItem.lootTableItem(Items.SPLASH_POTION).setWeight(8).apply(SetPotionFunction.setPotion(Potions.FIRE_RESISTANCE)))
                    .add(LootItem.lootTableItem(Items.POTION).setWeight(10).apply(SetPotionFunction.setPotion(Potions.WATER)))
                    .add(LootItem.lootTableItem(Items.IRON_NUGGET).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(10.0F, 36.0F))))
                    .add(LootItem.lootTableItem(Items.ENDER_PEARL).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                    .add(LootItem.lootTableItem(Items.DRIED_GHAST).setWeight(10).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))))
                    .add(LootItem.lootTableItem(Items.STRING).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 9.0F))))
                    .add(LootItem.lootTableItem(Items.QUARTZ).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 12.0F))))
                    .add(LootItem.lootTableItem(Items.OBSIDIAN).setWeight(40))
                    .add(LootItem.lootTableItem(Items.FIRE_CHARGE).setWeight(40))
                    .add(LootItem.lootTableItem(Items.LEATHER).setWeight(40).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                    .add(LootItem.lootTableItem(Items.SOUL_SAND).setWeight(40).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 8.0F))))
                    .add(LootItem.lootTableItem(Items.NETHER_BRICK).setWeight(40).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 8.0F))))
                    .add(LootItem.lootTableItem(Items.SPECTRAL_ARROW).setWeight(40).apply(SetItemCountFunction.setCount(UniformGenerator.between(6.0F, 12.0F))))
                    .add(LootItem.lootTableItem(Items.GRAVEL).setWeight(40).apply(SetItemCountFunction.setCount(UniformGenerator.between(8.0F, 16.0F))))
                    .add(LootItem.lootTableItem(Items.BLACKSTONE).setWeight(40).apply(SetItemCountFunction.setCount(UniformGenerator.between(8.0F, 16.0F))))).build());
		}
    }

}

*///?}