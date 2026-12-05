package zmaster587.advancedRocketry.tile;

import ic2.api.energy.tile.IEnergyAcceptor;
import ic2.api.energy.tile.IEnergySource;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.Optional;
import zmaster587.advancedRocketry.util.EnergyGate;
import zmaster587.libVulpes.Configuration;
import zmaster587.libVulpes.tile.energy.TilePlugBase;

@Optional.Interface(iface="ic2.api.energy.tile.IEnergySource", modid="ic2")
public class TilePlugOutputIC2 extends TilePlugBase implements IEnergySource{
	public TilePlugOutputIC2() {
		super(1);
	}

	@Override
	public String getModularInventoryName() {
		return "tile.IC2OutputPlug.name";
	}

	@Override
	public String getName() {
		return null;
	}

	@Override
	public boolean hasCapability(Capability<?> c, EnumFacing f) {
		return false;
	}

	@Override
	public <T> T getCapability(Capability<T> c, EnumFacing f) {
		return null;
	}

	@Override
	public void onLoad() {
		super.onLoad();
		EnergyGate.load(this);
	}

	@Override
	public void invalidate() {
		super.invalidate();
		EnergyGate.unload(this);
	}

	@Override
	public void onChunkUnload() {
		super.onChunkUnload();
		EnergyGate.unload(this);
	}

	@Optional.Method(modid="ic2")
	@Override
	public boolean emitsEnergyTo(IEnergyAcceptor e, EnumFacing s) {
		return true;
	}

	@Optional.Method(modid="ic2")
	@Override
	public double getOfferedEnergy() {
		return Math.min(getUniversalEnergyStored() / Configuration.EUMult, 128);
	}

	@Optional.Method(modid="ic2")
	@Override
	public void drawEnergy(double a) {
		extractEnergy((int)Math.round(a * Configuration.EUMult), false);
	}

	@Optional.Method(modid="ic2")
	@Override
	public int getSourceTier() {
		return 2;
	}

	@Override
	public boolean canReceive() {
		return false;
	}

	@Override
	public boolean canExtract() {
		return true;
	}
}
