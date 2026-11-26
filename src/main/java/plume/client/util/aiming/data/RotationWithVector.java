/*
 * This file is part of the Plume Client distribution.
 * Plume modifications copyright (c) 2026 pivosos2007.
 *
 * Portions of this file are based on LiquidBounce
 * (https://github.com/CCBlueX/LiquidBounce).
 * Copyright (c) 2015-2026 CCBlueX.
 *
 * LiquidBounce portions are licensed under GPLv3-or-later.
 * Plume modifications are licensed under GPLv3.
 * See THIRD_PARTY_NOTICES.md for details.
 */

package plume.client.util.aiming.data;

import net.minecraft.world.phys.Vec3;

/**
 * Rotation paired with the target vector.
 * <p>
 * Inspired by LiquidBounce (CCBlueX).
 */
public record RotationWithVector(Rotation rotation, Vec3 vec) {
}
