/*
 * Copyright © 2021-2023 moehreag <moehreag@gmail.com> & Contributors
 *
 * This file is part of AxolotlClient.
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 *
 * For more information, see the LICENSE file.
 */

package io.github.axolotlclient.mixin;

import net.minecraft.world.biome.Biome;
import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public abstract class BiomeMixin {

	/**
	 * Highest biome id that exists in vanilla 1.8.9 (Mesa Plateau M).
	 * Raise this if you ever need to support mods that add biomes above it.
	 */
	@Unique
	private static final int axolotlclient$MAX_BIOME_ID = 167;

	@Unique
	private static boolean axolotlclient$warned;

	/**
	 * For ids that cannot belong to a vanilla biome, behave exactly like vanilla does for an
	 * empty biome slot: return the fallback that was passed in (null for {@code getBiome(int)},
	 * which {@code Chunk#getBiome} then turns into Plains) - quietly, and without ever
	 * touching the biome array.
	 */
	@Inject(method = "method_8587", at = @At("HEAD"), cancellable = true, remap = false)
	private static void axolotlclient$ignoreInvalidBiomeId(int id, @Coerce Object fallback,
															CallbackInfoReturnable<Object> cir) {
		if (id < 0 || id > axolotlclient$MAX_BIOME_ID) {
			if (!axolotlclient$warned) {
				axolotlclient$warned = true;
				LogManager.getLogger("AxolotlClient").warn(
						"Received invalid biome id {} (max. {}), ignoring it. Further invalid ids will not be logged.",
						id, axolotlclient$MAX_BIOME_ID);
			}
			cir.setReturnValue(fallback);
		}
	}
}
