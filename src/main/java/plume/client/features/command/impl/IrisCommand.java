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
import plume.client.render.iris.IrisCompatibilityFeature;
import plume.client.render.iris.IrisCompatibilityProfile;
import plume.client.render.iris.IrisRuntime;
import plume.client.render.iris.IrisRuntimeSnapshot;
import plume.client.render.iris.patch.ShaderPatchEngine;
import plume.client.runtime.RuntimeGate;

import java.util.List;
import java.util.stream.Collectors;

@CommandInfo(
        id = "iris",
        aliases = "shaderpack",
        usage = "@iris",
        descriptionKey = "command.iris.description"
)
public final class IrisCommand implements ClientCommand {
    private static String formatFeature(IrisCompatibilityFeature feature) {
        return feature.name().toLowerCase(java.util.Locale.ROOT);
    }

    @Override
    public boolean isAvailable() {
        return !RuntimeGate.isPanic();
    }

    @Override
    public boolean execute(CommandContext ctx) {
        IrisRuntimeSnapshot snapshot = IrisRuntime.snapshot();
        CommandOutput.send(snapshot.shortLine());

        if (!snapshot.modLoaded()) {
            return true;
        }
        CommandOutput.send("Iris API: " + (snapshot.apiAvailable() ? "available" : "unavailable")
                + ", status: " + snapshot.status()
                + ", shadow pass: " + snapshot.renderingShadowPass());

        IrisCompatibilityProfile profile = snapshot.profile();
        String features = profile.features().isEmpty()
                ? "none"
                : profile.features().stream()
                .map(IrisCommand::formatFeature)
                .collect(Collectors.joining(", "));
        CommandOutput.send("Iris profile: " + profile.getId()
                + " (" + profile.displayName() + "), features: " + features);
        List<String> patchDiagnostics = ShaderPatchEngine.diagnostics();
        CommandOutput.send("Iris patch compiler: " + (patchDiagnostics.isEmpty() ? "no session data" : "session data follows"));
        for (String diagnostic : patchDiagnostics) {
            CommandOutput.send("patch " + diagnostic);
        }
        return true;
    }
}
