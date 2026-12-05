package zmaster587.advancedRocketry.tile;

import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.energy.tile.IEnergySink;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.Optional;
import zmaster587.advancedRocketry.util.EnergyGate;
import zmaster587.libVulpes.tile.TileInventoriedRFConsumerTank;

@Optional.Interface(iface="ic2.api.energy.tile.IEnergySink", modid="ic2")
public abstract class TileARInventoriedConsumerTank extends TTileInventoriedRFConsumerTank implements IEnergySink {
	protected TileARInventoriedConsumerTank(int energy, int invSize, int tankSize) {
		super(energy, invSize, tankSize);
	}

	@Override
	public boolean hasCapability(Capability<?> c, EnumFacing f) {
		if(EnergyGate.blocks(this, c)) return false;
		return super.hasCapability(c, f);
	}

	@Override
	public <T> T getCapability(Capability<T> c, EnumFacing f) {
		if(EnergyGate.blocks(this, c)) return null;
		return super.getCapability(c, f);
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
	public boolean acceptsEnergyFrom(IEnergyEmitter e, EnumFacing s) {
		return true;
	}

	@Optional.Method(modid="ic2")
	@Override
	public double getDemandedEnergy() {
		return EnergyGate.demand(this);
	}

	@Optional.Method(modid="ic2")
	@Override
	public int getSinkTier() {
		return 2;
	}

	@Optional.Method(modid="ic2")
	@Override
	public double injectEnergy(EnumFacing f, double a, double v) {
		return EnergyGate.inject(this, a);
	}
}
