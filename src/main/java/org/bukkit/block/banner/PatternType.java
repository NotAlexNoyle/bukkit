package org.bukkit.block.banner;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Keyed;
import org.bukkit.MinecraftExperimental;
import org.bukkit.MinecraftExperimental.Requires;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.util.OldEnum;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class PatternType extends OldEnum<PatternType> implements Keyed {
    public static final PatternType BASE = getPatternType("base");
    public static final PatternType SQUARE_BOTTOM_LEFT = getPatternType("square_bottom_left");
    public static final PatternType SQUARE_BOTTOM_RIGHT = getPatternType("square_bottom_right");
    public static final PatternType SQUARE_TOP_LEFT = getPatternType("square_top_left");
    public static final PatternType SQUARE_TOP_RIGHT = getPatternType("square_top_right");
    public static final PatternType STRIPE_BOTTOM = getPatternType("stripe_bottom");
    public static final PatternType STRIPE_TOP = getPatternType("stripe_top");
    public static final PatternType STRIPE_LEFT = getPatternType("stripe_left");
    public static final PatternType STRIPE_RIGHT = getPatternType("stripe_right");
    public static final PatternType STRIPE_CENTER = getPatternType("stripe_center");
    public static final PatternType STRIPE_MIDDLE = getPatternType("stripe_middle");
    public static final PatternType STRIPE_DOWNRIGHT = getPatternType("stripe_downright");
    public static final PatternType STRIPE_DOWNLEFT = getPatternType("stripe_downleft");
    public static final PatternType SMALL_STRIPES = getPatternType("small_stripes");
    public static final PatternType CROSS = getPatternType("cross");
    public static final PatternType STRAIGHT_CROSS = getPatternType("straight_cross");
    public static final PatternType TRIANGLE_BOTTOM = getPatternType("triangle_bottom");
    public static final PatternType TRIANGLE_TOP = getPatternType("triangle_top");
    public static final PatternType TRIANGLES_BOTTOM = getPatternType("triangles_bottom");
    public static final PatternType TRIANGLES_TOP = getPatternType("triangles_top");
    public static final PatternType DIAGONAL_LEFT = getPatternType("diagonal_left");
    public static final PatternType DIAGONAL_UP_RIGHT = getPatternType("diagonal_up_right");
    public static final PatternType DIAGONAL_UP_LEFT = getPatternType("diagonal_up_left");
    public static final PatternType DIAGONAL_RIGHT = getPatternType("diagonal_right");
    public static final PatternType CIRCLE = getPatternType("circle");
    public static final PatternType RHOMBUS = getPatternType("rhombus");
    public static final PatternType HALF_VERTICAL = getPatternType("half_vertical");
    public static final PatternType HALF_HORIZONTAL = getPatternType("half_horizontal");
    public static final PatternType HALF_VERTICAL_RIGHT = getPatternType("half_vertical_right");
    public static final PatternType HALF_HORIZONTAL_BOTTOM = getPatternType("half_horizontal_bottom");
    public static final PatternType BORDER = getPatternType("border");
    public static final PatternType CURLY_BORDER = getPatternType("curly_border");
    public static final PatternType CREEPER = getPatternType("creeper");
    public static final PatternType GRADIENT = getPatternType("gradient");
    public static final PatternType GRADIENT_UP = getPatternType("gradient_up");
    public static final PatternType BRICKS = getPatternType("bricks");
    public static final PatternType SKULL = getPatternType("skull");
    public static final PatternType FLOWER = getPatternType("flower");
    public static final PatternType MOJANG = getPatternType("mojang");
    public static final PatternType GLOBE = getPatternType("globe");
    public static final PatternType PIGLIN = getPatternType("piglin");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final PatternType FLOW = getPatternType("flow");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final PatternType GUSTER = getPatternType("guster");

    @NotNull
    private static PatternType getPatternType(@NotNull String key) {
        NamespacedKey namespacedKey = NamespacedKey.minecraft(key);
        PatternType patternType = Registry.BANNER_PATTERN.get(namespacedKey);
        Preconditions.checkNotNull(patternType, "No pattern type found for %s. This is a bug.", namespacedKey);
        return patternType;
    }

    private static final Map<String, PatternType> byString = new HashMap<String, PatternType>();

    /**
     * Returns the identifier used to represent
     * this pattern type
     *
     * @return the pattern's identifier
     * @see #getKey
     * @deprecated magic value
     */
    @NotNull
    @Deprecated(forRemoval = true)
    public abstract String getIdentifier();

    /**
     * Returns the pattern type which matches the passed
     * identifier or null if no matches are found
     *
     * @param identifier the identifier
     * @return the matched pattern type or null
     * @see Registry#BANNER_PATTERN
     * @deprecated magic value, use {@link Registry#get(NamespacedKey)} instead
     */
    @Contract("null -> null")
    @Nullable
    @Deprecated(forRemoval = true)
    public static PatternType getByIdentifier(@Nullable String identifier) {
        if (identifier == null) {
            return null;
        }

        PatternType patternType = byString.get(identifier);
        if (patternType != null) {
            return patternType;
        }

        for (PatternType type : Registry.BANNER_PATTERN) {
            if (identifier.equals(type.getIdentifier())) {
                byString.put(identifier, type);
                return type;
            }
        }

        return null;
    }

    /**
     * @param name of the patternType.
     * @return the patternType with the given name.
     * @deprecated only for backwards compatibility, use {@link Registry#get(NamespacedKey)} instead.
     */
    @NotNull
    @Deprecated
    public static PatternType valueOf(@NotNull String name) {
        PatternType patternType = Registry.BANNER_PATTERN.get(NamespacedKey.fromString(name.toLowerCase(Locale.ROOT)));
        Preconditions.checkArgument(patternType != null, "No PatternType found with the name %s", name);
        return patternType;
    }

    /**
     * @return an array of all known pattern types.
     * @deprecated use {@link Registry#iterator()}.
     */
    @NotNull
    @Deprecated
    public static PatternType[] values() {
        return Lists.newArrayList(Registry.BANNER_PATTERN).toArray(new PatternType[0]);
    }
}
