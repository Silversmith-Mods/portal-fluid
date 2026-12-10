
//? fabric {
package com.ordana.dimensional_tears.fabric;

import com.ordana.dimensional_tears.DimensionalTearsPlatform;
import com.ordana.dimensional_tears.DimensionalTearsRoot;
import com.ordana.dimensional_tears.blocks.DimensionalTearsCauldronBlock;
import com.ordana.dimensional_tears.reg.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.registry.fluid.EntityFluidInteractionRegistry;
import net.fabricmc.fabric.api.registry.fluid.FluidBehavior;
import net.fabricmc.fabric.api.transfer.v1.fluid.CauldronFluidContent;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.phys.BlockHitResult;

public class DimensionalTearsRootFabric implements ModInitializer {

    public static MinecraftServer currentServer;

    @Override
    public void onInitialize() {
        if (DimensionalTearsRoot.isInitiated())
            return;

        DimensionalTearsRoot.setInitiated();;
        ModBlocks.init();
        ModFluids.init();
        ModItems.init();
        ModEffects.init();
        ModComponents.init();
        ModParticles.init();
        ModSoundEvents.init();
        ModWorldgenFeatures.bootstrap();
        ModCreativeTabs.registerItemsToTabs();

        ServerLifecycleEvents.SERVER_STARTING.register(s -> currentServer = s);


        UseBlockCallback.EVENT.register(DimensionalTearsRootFabric::onRightClickBlock);
        CauldronFluidContent.registerCauldron(ModBlocks.DIMENSIONAL_TEARS_CAULDRON, ModFluids.DIMENSIONAL_TEARS, FluidConstants.BOTTLE, DimensionalTearsCauldronBlock.LEVEL);
        DimensionalTearsRoot.registerMessages(type -> PayloadTypeRegistry.clientboundPlay().register(type.type(), type.codec()));
        EntityFluidInteractionRegistry.register(ModTags.DIMENSIONAL_TEARS, DimensionalTearsBehavior.DIMENSIONAL_TEARS);
        LootTableEvents.MODIFY_DROPS.register((holder, context, drops) -> {
            if (holder.is(BuiltInLootTables.PIGLIN_BARTERING) && !DimensionalTearsRoot.CONFIG.obtaining.PIGLINS_GIVE_CRYING_OBSIDIAN) {
                drops.removeIf(c->c.is(Items.CRYING_OBSIDIAN));
            }
        });
    }

    public static InteractionResult onRightClickBlock(Player player, Level level, InteractionHand hand, BlockHitResult hitResult) {
        return ModInteractionEvents.onBlockClicked(player.getItemInHand(hand), player, level, hand, hitResult);
    }

}
//?}