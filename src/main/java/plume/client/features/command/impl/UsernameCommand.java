/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.command.impl;

import plume.client.features.command.ClientCommand;
import plume.client.features.command.CommandContext;
import plume.client.features.command.CommandInfo;
import plume.client.features.command.CommandOutput;

@CommandInfo(
        id = "username",
        aliases = {"name", "ign", "whoami"},
        usage = "@username",
        descriptionKey = "command.username.description"
)
public final class UsernameCommand implements ClientCommand {
    @Override
    public boolean execute(CommandContext ctx) {
        if (ctx.mc() == null || ctx.mc().player == null) {
            CommandOutput.error("Player is unavailable.");
            return true;
        }
        var profile = ctx.mc().player.getGameProfile();
        CommandOutput.send("Username: " + profile.name() + " | UUID: " + profile.id());
        return true;
    }
}
