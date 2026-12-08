
package com.ordana.dimensional_tears.reg;

import com.ordana.dimensional_tears.DimensionalTearsRoot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

import java.util.List;

public interface ModCreativeTabs {

    static void registerItemsToTabs() {
        DimensionalTearsRoot.EVENTS.modifyCreativeTabs(CreativeModeTabs.TOOLS_AND_UTILITIES, event -> {
            event.addAfter(Items.MILK_BUCKET.getDefaultInstance(), List.of(ModItems.DIMENSIONAL_TEARS_BUCKET.getDefaultInstance(), ModItems.DIMENSIONAL_TEARS_BOTTLE.getDefaultInstance()));
        });
    }

}