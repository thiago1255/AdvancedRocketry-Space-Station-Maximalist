package zmaster587.advancedRocketry.util;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import zmaster587.advancedRocketry.api.ARConfiguration;
import zmaster587.libVulpes.Configuration;
import zmaster587.libVulpes.api.IUniversalEnergy;
import zmaster587.libVulpes.cap.TeslaHandler;
import net.minecraftforge.fml.common.Loader;

public class EnergyGate {
	public static boolean blocks(TileEntity te, Capability<?> c) {
		return !ARConfiguration.getCurrentConfig().allowFE && (c == CapabilityEnergy.ENERGY || TeslaHandler.hasTeslaCapability(te, c));
	}
	public static double demand(IUniversalEnergy e) {
		return Math.min((e.getMaxEnergyStored() - e.getUniversalEnergyStored()) / Configuration.EUMult, 128);
	}
	public static double inject(IUniversalEnergy e, double amt) {
		int accepted = e.acceptEnergy((int)(amt * Configuration.EUMult), false);
		return amt - accepted / Configuration.EUMult;
	}
	public static void load(TileEntity te) {
		if(Loader.isModLoaded("ic2"))
			IC2Hook.load(te);
	}
	public static void unload(TileEntity te) {
		if(Loader.isModLoaded("ic2"))
			IC2Hook.unload(te);
	}
}