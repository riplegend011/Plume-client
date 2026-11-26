/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.accessors;

import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.renderer.Rect2i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(CommandSuggestions.SuggestionsList.class)
public interface SuggestionWindowAccessor {
    @Accessor("rect")
    Rect2i getPlume$area();

    @Accessor("suggestionList")
    List<?> getPlume$suggestions();

    @Accessor("current")
    int getPlume$selection();

    @Accessor("current")
    void setPlume$selection(int selection);

    @Accessor("offset")
    int getPlume$inWindowIndex();

    @Accessor("offset")
    void setPlume$inWindowIndex(int index);
}


