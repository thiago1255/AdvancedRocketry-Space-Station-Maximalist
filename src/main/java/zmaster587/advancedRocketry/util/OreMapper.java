package zmaster587.advancedRocketry.util;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;

public class OreMapper extends SatelliteBase  {

	public static final int ZOOM_RADIUS = 7;

	public static ArrayList<Integer> oreList = new ArrayList<>();

	public boolean canBeginScan() {
		return true; //battery.extractEnergy(1000, true) == 1000;
	}

	public int[][] scanChunk(World world, int offsetX, int offsetZ, int radius, int blocksPerPixel, @Nonnull ItemStack block, int zoomLevel) {
		blocksPerPixel = Math.max(blocksPerPixel, 1);
		int[][] ret = new int[(radius*2)/blocksPerPixel][(radius*2)/blocksPerPixel];

		if (canBeginScan()) {//&& battery.extractEnergy(375 * zoomLevel, false) == 375 * zoomLevel) {
			//Base cost is 1000 per scan
			//battery.extractEnergy(1000, false);
			//Modified by 375 * zoom level for a filtered scan
			//battery.extractEnergy(375 * zoomLevel, true);
			//Now for the actual scanning
			for (int z = -radius; z < radius; z += blocksPerPixel) {
				for (int x = -radius; x < radius; x += blocksPerPixel) {
					int oreCount = 0, otherCount = 0;


					for (int y = world.getHeight(); y > 0; y--) {
						for (int deltaY = 0; deltaY < blocksPerPixel; deltaY++) {
							for (int deltaZ = 0; deltaZ < blocksPerPixel; deltaZ++) {

								BlockPos pos = new BlockPos(x + offsetX, y, z + offsetZ);
								if (world.isAirBlock(pos))
									continue;

								//Note:May not work with tileEntities (GT ores)
								boolean found = false;
								List<ItemStack> drops;
								IBlockState state = world.getBlockState(pos);
								drops = state.getBlock().getDrops(world, pos, state, 0);
								for (ItemStack stack : drops) {
									if (stack.getItem() == block.getItem() && stack.getItemDamage() == block.getItemDamage()) {
										oreCount++;
										found = true;
									}
								}

								if (!found)
									otherCount++;
							}
						}
					}
					oreCount /= Math.pow(blocksPerPixel, 2);
					otherCount /= Math.pow(blocksPerPixel, 2);

					if (Thread.interrupted())
						return null;


					ret[(x + radius) / blocksPerPixel][(z + radius) / blocksPerPixel] = (int) ((oreCount / (float) Math.max(otherCount, 1)) * 0xFFFF);
				}
			}
		}
		return ret;
	}
	/**
	 * Note: array returned will be [radius/blocksPerPixel][radius/blocksPerPixel]
	 * @param world
	 * @param offsetX
	 * @param offsetZ
	 * @param radius in blocks
	 * @param blocksPerPixel number of blocks squared (n*n) that take up one pixel
	 * @param zoomLevel
	 * @return array of ore vs other block values
	 */
	public int[][] scanChunk(World world, int offsetX, int offsetZ, int radius, int blocksPerPixel, int zoomLevel) {
		blocksPerPixel = Math.max(blocksPerPixel, 1);
		int[][] ret = new int[(radius*2)/blocksPerPixel][(radius*2)/blocksPerPixel];

		//Get all the ores we want to look for
		if(oreList.isEmpty()) {
			String[] strings = OreDictionary.getOreNames();
			for(String str : strings) {
				if(str.startsWith("ore") || str.startsWith("dust") || str.startsWith("gem"))
					oreList.add(OreDictionary.getOreID(str));
			}
		}
		if (canBeginScan()) {// && battery.extractEnergy(250 * zoomLevel, false) == 250 * zoomLevel) {
			//Base cost is 1000 per scan
			//battery.extractEnergy(1000, false);
			//Modified by 250 * zoom level for a basic, unfiltered scan
			//battery.extractEnergy(250 * zoomLevel, true);
			//Now for the actual scan
			for (int z = -radius; z < radius; z += blocksPerPixel) {
				for (int x = -radius; x < radius; x += blocksPerPixel) {
					int oreCount = 0, otherCount = 0;


					for (int y = world.getHeight(); y > 0; y--) {
						for (int deltaY = 0; deltaY < blocksPerPixel; deltaY++) {
							for (int deltaZ = 0; deltaZ < blocksPerPixel; deltaZ++) {

								BlockPos pos = new BlockPos(x + offsetX, y, z + offsetZ);
								if (world.isAirBlock(pos))
									continue;
								boolean exists = false;
								out:
								for (int i : oreList) {
									List<ItemStack> itemlist = OreDictionary.getOres(OreDictionary.getOreName(i));

									for (ItemStack item : itemlist) {
										if (item.getItem() == Item.getItemFromBlock(world.getBlockState(pos).getBlock())) {
											exists = true;
											break out;
										}
									}
								}
								if (exists)
									oreCount++;
								else
									otherCount++;
							}
						}
					}
					oreCount /= Math.pow(blocksPerPixel, 2);
					otherCount /= Math.pow(blocksPerPixel, 2);

					if (Thread.interrupted())
						return null;


					ret[(x + radius) / blocksPerPixel][(z + radius) / blocksPerPixel] = (int) ((oreCount / (float) Math.max(otherCount, 1)) * 0xFFFF);
				}
			}
		}

		return ret;
	}
}
