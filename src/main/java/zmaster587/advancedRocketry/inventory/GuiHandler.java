package zmaster587.advancedRocketry.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import zmaster587.libVulpes.inventory.modules.IModularInventory;

public class GuiHandler implements IGuiHandler {

	public enum guiId {
		RocketBuilder,
		BlastFurnace,
		OreScanner,
		StationChip
	}

	//X coord is entity ID num if entity
	@Override
	public Object getServerGuiElement(int ID, EntityPlayer player, World world,
			int x, int y, int z) {

		Object tile;

		if(ID == guiId.OreScanner.ordinal())
			return new ContainerOreScanner(player.inventory);

		if(x == -1 && y < -1) {
			ItemStack stack = player.getHeldItem(EnumHand.MAIN_HAND);
			
			//If there is latency or some desync odd things can happen so check for that
			if(stack.isEmpty() || !(stack.getItem() instanceof IModularInventory)) {
				return null;
			}
		}

		return null;
	}

	@Override
	public Object getClientGuiElement(int ID, EntityPlayer player, World world,
			int x, int y, int z) {

		if(ID == guiId.OreScanner.ordinal())
			return new GuiOreScanner(player);

		if(x == -1 && y < -1) {
			ItemStack stack = player.getHeldItem(EnumHand.MAIN_HAND);
			
			//If there is latency or some desync odd things can happen so check for that
			if(stack.isEmpty() || !(stack.getItem() instanceof IModularInventory)) {
				return null;
			}
		}

		return null;
	}
}