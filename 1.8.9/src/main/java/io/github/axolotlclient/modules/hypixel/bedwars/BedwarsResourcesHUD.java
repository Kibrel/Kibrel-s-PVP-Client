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
 * You should have received a copy of the GNU Lesser General Public
 * License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package io.github.axolotlclient.modules.hypixel.bedwars;

import java.util.Arrays;

import com.mojang.blaze3d.platform.GlStateManager;
import io.github.axolotlclient.modules.hud.gui.entry.TextHudEntry;
import io.github.axolotlclient.modules.hud.util.DrawPosition;
import io.github.axolotlclient.modules.hud.util.ItemUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

/**
 * Displays the player's Bedwars resources.
 */
public class BedwarsResourcesHUD extends TextHudEntry {

	public static final Identifier ID = new Identifier("axolotlclient", "bedwars_resourceshud");

	private static final int SLOT_WIDTH = 40;
	private static final int[] PLACEHOLDER_COUNTS = {8, 4, 2, 1};
	private static final ItemStack[] RESOURCES = {
		new ItemStack(Items.IRON_INGOT),
		new ItemStack(Items.GOLD_INGOT),
		new ItemStack(Items.DIAMOND),
		new ItemStack(Items.EMERALD)
	};

	private final BedwarsMod mod;
	private final int[] resourceCounts = new int[RESOURCES.length];

	public BedwarsResourcesHUD(BedwarsMod mod) {
		super(SLOT_WIDTH * RESOURCES.length, 20, true);
		this.mod = mod;
	}

	@Override
	public void render(float delta) {
		if (mod.inGame()) {
			super.render(delta);
		}
	}

	@Override
	public void renderComponent(float delta) {
		if (client.player == null) {
			return;
		}

		DrawPosition position = getPos();
		GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
		for (int i = 0; i < RESOURCES.length; i++) {
			drawResource(RESOURCES[i], resourceCounts[i], position.x() + 2 + i * SLOT_WIDTH,
				position.y() + 2);
		}
	}

	@Override
	public void renderPlaceholderComponent(float delta) {
		DrawPosition position = getPos();
		GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
		for (int i = 0; i < RESOURCES.length; i++) {
			drawResource(RESOURCES[i], PLACEHOLDER_COUNTS[i], position.x() + 2 + i * SLOT_WIDTH,
				position.y() + 2);
		}
	}

	private void drawResource(ItemStack item, int count, int x, int y) {
		ItemUtil.renderGuiItemModel(item, x, y);
		String countLabel = String.valueOf(count);
		// ItemUtil right-aligns the count inside a 16px item icon. Keep wider
		// values inside this HUD slot instead of letting them overlap adjacent slots.
		if (client.textRenderer.getStringWidth(countLabel) > SLOT_WIDTH - 3) {
			countLabel = "...";
		}
		ItemUtil.renderGuiItemOverlay(client.textRenderer, item, x, y, countLabel,
			textColor.get().getAsInt(), shadow.get());
	}

	@Override
	public boolean tickable() {
		return true;
	}

	@Override
	public void tick() {
		Arrays.fill(resourceCounts, 0);
		if (client.player == null || client.player.inventory == null) {
			return;
		}

		for (ItemStack stack : client.player.inventory.main) {
			if (stack == null) {
				continue;
			}

			Item item = stack.getItem();
			if (item == Items.IRON_INGOT) {
				resourceCounts[0] += stack.count;
			} else if (item == Items.GOLD_INGOT) {
				resourceCounts[1] += stack.count;
			} else if (item == Items.DIAMOND) {
				resourceCounts[2] += stack.count;
			} else if (item == Items.EMERALD) {
				resourceCounts[3] += stack.count;
			}
		}
	}

	@Override
	public Identifier getId() {
		return ID;
	}
}
