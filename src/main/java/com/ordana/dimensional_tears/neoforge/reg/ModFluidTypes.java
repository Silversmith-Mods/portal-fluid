//? neoforge {
/*package com.ordana.dimensional_tears.neoforge.reg;

import com.ordana.dimensional_tears.DimensionalTearsRoot;
import com.ordana.dimensional_tears.neoforge.fluid.DimensionalTearsFluidType;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public interface ModFluidTypes {

    FluidType DIMENSIONAL_TEARS_TYPE = registerFluidType("dimensional_tears", DimensionalTearsFluidType::new);

    private static FluidType registerFluidType(String path, Supplier<FluidType> fluidTypeSupplier) {
        Identifier res = DimensionalTearsRoot.res(path);
        return Registry.register(NeoForgeRegistries.FLUID_TYPES, res, fluidTypeSupplier.get());
    }

    static void init() {}

}
*///?}