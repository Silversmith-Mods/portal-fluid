package com.ordana.dimensional_tears;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.client.events.ClientEventDispatcher;
import com.ordana.dimensional_tears.configs.ClientConfigs;
import com.ordana.dimensional_tears.reg.ModComponents;
import com.ordana.dimensional_tears.reg.ModFluids;
import com.ordana.dimensional_tears.reg.ModItems;
import com.ordana.dimensional_tears.reg.ModTags;
import com.ordana.dimensional_tears.tooltip.RhymingGaslightTooltipState;
import com.ordana.dimensional_tears.util.Translation;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.function.Consumer;

import static com.ordana.dimensional_tears.DimensionalTearsRoot.MOD_ID;

public class DimensionalTearsClient {
    public static ClientConfigs CONFIG = ClientConfigs.createToml(Platform.INSTANCE.configPath(), MOD_ID, "client", ClientConfigs.class);
    public static ClientEventDispatcher EVENTS = new ClientEventDispatcher(MOD_ID);

    public static void init() {
        EVENTS.modifyItemTooltip(tooltipAccess -> {
            var stack = tooltipAccess.stack();
            var list = new ArrayList<Component>();
            Consumer<Component> tooltip = list::add;
            //        if (stack.is(Items.FLINT_AND_STEEL) && !CommonConfigs.FlINT_AND_STEEL_PORTAL_LIGHTING.get())
            //           tooltip.add(Translation.FLINT_AND_STEEL.component());

            if (stack.is(Items.CRYING_OBSIDIAN) && DimensionalTearsRoot.CONFIG.obtaining.CRYING_OBSIDIAN_DIMENSIONAL_TEARS)
                tooltip.accept(Translation.CRYING_OBSIDIAN.component());

            if (stack.is(Items.RESPAWN_ANCHOR) && DimensionalTearsRoot.CONFIG.obtaining.RESPAWN_ANCHOR_DIMENSIONAL_TEARS)
                tooltip.accept(Translation.CRYING_OBSIDIAN.component());

            if (stack.is(ModTags.RHYMES_WITH_TEARS)) {
                tooltip.accept(RhymingGaslightTooltipState.getText());
            }

            if (stack.is(ModItems.DIMENSIONAL_TEARS_BOTTLE)) {
                GlobalPos anchorPos = stack.get(ModComponents.ANCHOR_POS);

                if (anchorPos != null && DimensionalTearsRoot.CONFIG.capabilities.DIMENSIONAL_TEARS_DRINKING) {
                    BlockPos blockPos = anchorPos.pos();
                    tooltip.accept(Component.translatable("tooltip.dimensional_tears.dimensional_tears_pos", blockPos.getX(), blockPos.getY(), blockPos.getZ()).setStyle(Style.EMPTY.applyFormat(ChatFormatting.LIGHT_PURPLE)));
                }
            }

            tooltipAccess.lines().addAll(1, list);
        });
    }

}