package org.bukkit.attribute;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.Locale;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Translatable;
import org.bukkit.util.OldEnum;
import org.jetbrains.annotations.NotNull;

/**
 * Types of attributes which may be present on an {@link Attributable}.
 */
public abstract class Attribute extends OldEnum<Attribute> implements Keyed, Translatable {

    /**
     * Maximum health of an Entity.
     */
    public static final Attribute GENERIC_MAX_HEALTH = getAttribute("generic.max_health");
    /**
     * Range at which an Entity will follow others.
     */
    public static final Attribute GENERIC_FOLLOW_RANGE = getAttribute("generic.follow_range");
    /**
     * Resistance of an Entity to knockback.
     */
    public static final Attribute GENERIC_KNOCKBACK_RESISTANCE = getAttribute("generic.knockback_resistance");
    /**
     * Movement speed of an Entity.
     */
    public static final Attribute GENERIC_MOVEMENT_SPEED = getAttribute("generic.movement_speed");
    /**
     * Flying speed of an Entity.
     */
    public static final Attribute GENERIC_FLYING_SPEED = getAttribute("generic.flying_speed");
    /**
     * Attack damage of an Entity.
     */
    public static final Attribute GENERIC_ATTACK_DAMAGE = getAttribute("generic.attack_damage");
    /**
     * Attack knockback of an Entity.
     */
    public static final Attribute GENERIC_ATTACK_KNOCKBACK = getAttribute("generic.attack_knockback");
    /**
     * Attack speed of an Entity.
     */
    public static final Attribute GENERIC_ATTACK_SPEED = getAttribute("generic.attack_speed");
    /**
     * Armor bonus of an Entity.
     */
    public static final Attribute GENERIC_ARMOR = getAttribute("generic.armor");
    /**
     * Armor durability bonus of an Entity.
     */
    public static final Attribute GENERIC_ARMOR_TOUGHNESS = getAttribute("generic.armor_toughness");
    /**
     * The fall damage multiplier of an Entity.
     */
    public static final Attribute GENERIC_FALL_DAMAGE_MULTIPLIER = getAttribute("generic.fall_damage_multiplier");
    /**
     * Luck bonus of an Entity.
     */
    public static final Attribute GENERIC_LUCK = getAttribute("generic.luck");
    /**
     * Maximum absorption of an Entity.
     */
    public static final Attribute GENERIC_MAX_ABSORPTION = getAttribute("generic.max_absorption");
    /**
     * The distance which an Entity can fall without damage.
     */
    public static final Attribute GENERIC_SAFE_FALL_DISTANCE = getAttribute("generic.safe_fall_distance");
    /**
     * The relative scale of an Entity.
     */
    public static final Attribute GENERIC_SCALE = getAttribute("generic.scale");
    /**
     * The height which an Entity can walk over.
     */
    public static final Attribute GENERIC_STEP_HEIGHT = getAttribute("generic.step_height");
    /**
     * The gravity applied to an Entity.
     */
    public static final Attribute GENERIC_GRAVITY = getAttribute("generic.gravity");
    /**
     * Strength with which an Entity will jump.
     */
    public static final Attribute GENERIC_JUMP_STRENGTH = getAttribute("generic.jump_strength");
    /**
     * The block reach distance of a Player.
     */
    public static final Attribute PLAYER_BLOCK_INTERACTION_RANGE = getAttribute("player.block_interaction_range");
    /**
     * The entity reach distance of a Player.
     */
    public static final Attribute PLAYER_ENTITY_INTERACTION_RANGE = getAttribute("player.entity_interaction_range");
    /**
     * Block break speed of a Player.
     */
    public static final Attribute PLAYER_BLOCK_BREAK_SPEED = getAttribute("player.block_break_speed");
    /**
     * Chance of a zombie to spawn reinforcements.
     */
    public static final Attribute ZOMBIE_SPAWN_REINFORCEMENTS = getAttribute("zombie.spawn_reinforcements");

    @NotNull
    private static Attribute getAttribute(@NotNull String key) {
        NamespacedKey namespacedKey = NamespacedKey.minecraft(key);
        Attribute attribute = Registry.ATTRIBUTE.get(namespacedKey);
        Preconditions.checkNotNull(attribute, "No Attribute found for %s. This is a bug.", namespacedKey);
        return attribute;
    }

    /**
     * @param name of the attribute.
     * @return the attribute with the given name.
     * @deprecated only for backwards compatibility, use {@link Registry#get(NamespacedKey)} instead.
     */
    @NotNull
    @Deprecated
    public static Attribute valueOf(@NotNull String name) {
        Attribute attribute = Registry.ATTRIBUTE.get(NamespacedKey.fromString(name.toLowerCase(Locale.ROOT)));
        if (attribute != null) {
            return attribute;
        }

        // Attribute keys can have dots in them which where converted to _. Since converting
        // the _ back to a dot would be to complex (since not all _ need to be converted back) we use the field name.
        try {
            attribute = (Attribute) Attribute.class.getField(name).get(null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            attribute = null;
        }
        Preconditions.checkArgument(attribute != null, "No Attribute found with the name %s", name);
        return attribute;
    }

    /**
     * @return an array of all known Attributes.
     * @deprecated use {@link Registry#iterator()}.
     */
    @NotNull
    @Deprecated
    public static Attribute[] values() {
        return Lists.newArrayList(Registry.ATTRIBUTE).toArray(new Attribute[0]);
    }
}
