package com.ae2qolextras.block;

import com.ae2qolextras.tile.TileMagneticChamber;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import javax.annotation.Nullable;

public class BlockMagneticChamber extends Block {

    public BlockMagneticChamber() {
        super(Material.IRON);
        this.setHardness(2.2F);
        this.setResistance(10.0F);
        this.setHarvestLevel("pickaxe", 0);
    }

    @Override
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }

    @Nullable
    @Override
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileMagneticChamber();
    }

    @Override
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity te = world.getTileEntity(pos);
        if (te instanceof TileMagneticChamber && placer instanceof EntityPlayer) {
            ((TileMagneticChamber) te).getProxy().setOwner((EntityPlayer) placer);
        }
    }
}
