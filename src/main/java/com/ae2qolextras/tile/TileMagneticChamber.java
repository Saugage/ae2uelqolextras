package com.ae2qolextras.tile;

import appeng.api.config.Actionable;
import appeng.api.networking.IGridNode;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.energy.IEnergyGridProvider;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.me.GridAccessException;
import appeng.tile.grid.AENetworkTile;
import com.ae2qolextras.ModConfig;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Set;

/**
 * Passively generates power for its network. Like AE2's Crystal Resonance Generator, only one chamber per network
 * generates, and energy grids joined by Quartz Fiber count as the same network.
 */
public class TileMagneticChamber extends AENetworkTile implements IGridTickable {

    private static final int RECHECK_INTERVAL = 20;
    private static final Set<TileMagneticChamber> LOADED = Collections.newSetFromMap(new IdentityHashMap<>());

    private boolean active = false;
    private int ticksUntilRecheck = 0;

    public TileMagneticChamber() {
        this.getProxy().setIdlePowerUsage(0);
    }

    public static void clear() {
        LOADED.clear();
    }

    @Override
    public boolean canBeRotated() {
        return false;
    }

    @Override
    public void onReady() {
        super.onReady();
        if (!this.world.isRemote) {
            LOADED.add(this);
        }
    }

    @Override
    public void gridChanged() {
        super.gridChanged();
        this.ticksUntilRecheck = 0;
    }

    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(1, 1, false, false);
    }

    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        final IEnergyGrid energy = this.getEnergyGrid();
        if (energy == null) {
            return TickRateModulation.SAME;
        }

        this.ticksUntilRecheck -= ticksSinceLastCall;
        if (this.ticksUntilRecheck <= 0) {
            this.ticksUntilRecheck = RECHECK_INTERVAL;
            this.active = this.computeActive(energy);
        }

        if (this.active) {
            energy.injectPower(ModConfig.magneticChamberPower() * ticksSinceLastCall, Actionable.MODULATE);
        }
        return TickRateModulation.SAME;
    }

    public boolean isActive() {
        return this.active;
    }

    private IEnergyGrid getEnergyGrid() {
        try {
            return this.getProxy().getEnergy();
        } catch (final GridAccessException e) {
            return null;
        }
    }

    /**
     * Inactive if a chamber with a lower position key sits on an energy grid reachable from ours, possibly through
     * Quartz Fiber. The fixed ordering makes every chamber agree on the same winner.
     */
    private boolean computeActive(final IEnergyGrid energy) {
        final Set<IEnergyGridProvider> reachable = new HashSet<>();
        final Deque<IEnergyGridProvider> toVisit = new ArrayDeque<>();
        toVisit.add(energy);
        while (!toVisit.isEmpty()) {
            final IEnergyGridProvider next = toVisit.poll();
            if (reachable.add(next)) {
                toVisit.addAll(next.providers());
            }
        }

        for (final TileMagneticChamber other : LOADED) {
            if (other == this || other.isInvalid() || this.compareKey(other) <= 0) {
                continue;
            }
            final IEnergyGrid otherEnergy = other.getEnergyGrid();
            if (otherEnergy != null && reachable.contains(otherEnergy)) {
                return false;
            }
        }
        return true;
    }

    private int compareKey(final TileMagneticChamber other) {
        final int dim = Integer.compare(this.world.provider.getDimension(), other.world.provider.getDimension());
        return dim != 0 ? dim : Long.compare(this.pos.toLong(), other.pos.toLong());
    }

    private void detach() {
        if (this.world != null && !this.world.isRemote) {
            LOADED.remove(this);
        }
    }

    @Override
    public void invalidate() {
        this.detach();
        super.invalidate();
    }

    @Override
    public void onChunkUnload() {
        this.detach();
        super.onChunkUnload();
    }
}
