//? fabric {
package com.ordana.dimensional_tears.datagen;

import cc.cassian.asphodel.fabric.datagen.MultiversionedItemTagsProvider;
import com.ordana.dimensional_tears.reg.ModFluids;
import com.ordana.dimensional_tears.reg.ModItems;
import com.ordana.dimensional_tears.reg.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class TagProvider extends MultiversionedItemTagsProvider {
	public TagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		tagBuilder(ModTags.RHYMES_WITH_TEARS).addOptional(ModFluids.DIMENSIONAL_TEARS.builtInRegistryHolder().asphodel$identifier()).add(ModItems.DIMENSIONAL_TEARS_BOTTLE, ModItems.DIMENSIONAL_TEARS_BUCKET);
	}
}
//?}