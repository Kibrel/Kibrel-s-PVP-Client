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

package io.github.axolotlclient.modules.hypixel.bedwars;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum BedwarsLevelHeadMode {
	FINAL_KILLS(stats -> "\u00A77Final Kills (Total): \u00A7f" + stats.getFinalKills()),
	FINAL_DEATHS(stats -> "\u00A77Final Deaths (Total): \u00A7f" + stats.getFinalDeaths()),
	BEDS_BROKEN(stats -> "\u00A77Beds Broken (Total): \u00A7f" + stats.getBedsBroken()),
	GAME_KILLS_GAME_DEATHS(stats -> "\u00A77Kills (Game): \u00A7f" + stats.getGameKills() + " \u00A77Deaths (Game): \u00A7f" + stats.getGameDeaths()),
	KILLS(stats -> "\u00A77Kills (Total): \u00A7f" + stats.getKills()),
	DEATHS(stats -> "\u00A77Deaths (Total): \u00A7f" + stats.getDeaths()),
	GAME_FINAL_KILLS(stats -> "\u00A77Final Kills (Game): \u00A7f" + stats.getGameFinalKills()),
	GAME_BEDS_BROKEN(stats -> "\u00A77Beds Broken (Game): \u00A7f" + stats.getGameBedsBroken()),
	GAME_DEATHS(stats -> "\u00A77Deaths (Game): \u00A7f" + stats.getGameDeaths()),
	GAME_KILLS(stats -> "\u00A77Kills (Game): \u00A7f" + stats.getGameKills()),
	LOSSES(stats -> "\u00A77Losses: \u00A7f" + stats.getLosses()),
	WINS(stats -> "\u00A77Wins: \u00A7f" + stats.getWins()),
	WINSTREAK(stats -> "\u00A77Winstreak: \u00A7f" + stats.getWinstreak()),
	STARS(stats -> "\u00A77Stars: \u00A7f" + stats.getStars()),
	FKDR(stats -> "\u00A77FKDR: \u00A7f" + stats.getFKDR()),
	BBLR(stats -> "\u00A77BBLR: \u00A7f" + stats.getFKDR());

	private final Function<BedwarsPlayerStats, String> titleSupplier;

	BedwarsLevelHeadMode(Function<BedwarsPlayerStats, String> titleSupplier) {
		this.titleSupplier = titleSupplier;
	}

	public String apply(BedwarsPlayerStats stats) {
		return titleSupplier.apply(stats);
	}

	private static final Map<String, BedwarsLevelHeadMode> modes;

	static {
		modes = Arrays.stream(values()).collect(Collectors.toMap(Enum::name, value -> value));
	}

	public static BedwarsLevelHeadMode get(String mode) {
		return modes.get(mode);
	}
}
