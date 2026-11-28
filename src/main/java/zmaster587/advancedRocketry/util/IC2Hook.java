package zmaster587.advancedRocketry.util;

import ic2.api.energy.event.EnergyTileLoadEvent;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import ic2.api.energy.tile.IEnergyTile;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.MinecraftForge;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public class IC2Hook {

	private static final Set<TileEntity> registered = Collections.newSetFromMap(new WeakHashMap<>());

	public static void load(TileEntity te) {
		if(te.getWorld().isRemote) return;
		if(!registered.add(te)) return;
		MinecraftForge.EVENT_BUS.post(new EnergyTileLoadEvent((IEnergyTile) te));
	}

	public static void unload(TileEntity te) {
		if(te.getWorld().isRemote) return;
		if(!registered.remove(te)) return;
		MinecraftForge.EVENT_BUS.post(new EnergyTileUnloadEvent((IEnergyTile) te));
	}
}