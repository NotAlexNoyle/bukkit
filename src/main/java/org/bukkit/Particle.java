package org.bukkit;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.Locale;
import org.bukkit.MinecraftExperimental.Requires;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.OldEnum;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public abstract class Particle extends OldEnum<Particle> implements Keyed {

    /**
     * Typed represents a subtype of {@link Particle particles} that have a data type.
     *
     * @param <D> the generic data type of the particle.
     */
    public abstract static class Typed<D> extends Particle {

        /**
         * Returns the required data type for the particle
         *
         * @return the required data type
         */
        @NotNull
        @Override
        public abstract Class<D> getDataType();
    }

    public static final Particle POOF = getParticle("poof");
    public static final Particle EXPLOSION = getParticle("explosion");
    public static final Particle EXPLOSION_EMITTER = getParticle("explosion_emitter");
    public static final Particle FIREWORK = getParticle("firework");
    public static final Particle BUBBLE = getParticle("bubble");
    public static final Particle SPLASH = getParticle("splash");
    public static final Particle FISHING = getParticle("fishing");
    public static final Particle UNDERWATER = getParticle("underwater");
    public static final Particle CRIT = getParticle("crit");
    public static final Particle ENCHANTED_HIT = getParticle("enchanted_hit");
    public static final Particle SMOKE = getParticle("smoke");
    public static final Particle LARGE_SMOKE = getParticle("large_smoke");
    public static final Particle EFFECT = getParticle("effect");
    public static final Particle INSTANT_EFFECT = getParticle("instant_effect");
    /**
     * Uses {@link Color} as DataType
     */
    public static final Particle.Typed<Color> ENTITY_EFFECT = getParticle("entity_effect");
    public static final Particle AMBIENT_ENTITY_EFFECT = getParticle("ambient_entity_effect");
    public static final Particle WITCH = getParticle("witch");
    public static final Particle DRIPPING_WATER = getParticle("dripping_water");
    public static final Particle DRIPPING_LAVA = getParticle("dripping_lava");
    public static final Particle ANGRY_VILLAGER = getParticle("angry_villager");
    public static final Particle HAPPY_VILLAGER = getParticle("happy_villager");
    public static final Particle MYCELIUM = getParticle("mycelium");
    public static final Particle NOTE = getParticle("note");
    public static final Particle PORTAL = getParticle("portal");
    public static final Particle ENCHANT = getParticle("enchant");
    public static final Particle FLAME = getParticle("flame");
    public static final Particle LAVA = getParticle("lava");
    public static final Particle CLOUD = getParticle("cloud");
    /**
     * Uses {@link Particle.DustOptions} as DataType
     */
    public static final Particle.Typed<DustOptions> DUST = getParticle("dust");
    public static final Particle ITEM_SNOWBALL = getParticle("item_snowball");
    public static final Particle ITEM_SLIME = getParticle("item_slime");
    public static final Particle HEART = getParticle("heart");
    /**
     * Uses {@link ItemStack} as DataType
     */
    public static final Particle.Typed<ItemStack> ITEM = getParticle("item");
    /**
     * Uses {@link BlockData} as DataType
     */
    public static final Particle.Typed<BlockData> BLOCK = getParticle("block");
    public static final Particle RAIN = getParticle("rain");
    public static final Particle ELDER_GUARDIAN = getParticle("elder_guardian");
    public static final Particle DRAGON_BREATH = getParticle("dragon_breath");
    public static final Particle END_ROD = getParticle("end_rod");
    public static final Particle DAMAGE_INDICATOR = getParticle("damage_indicator");
    public static final Particle SWEEP_ATTACK = getParticle("sweep_attack");
    /**
     * Uses {@link BlockData} as DataType
     */
    public static final Particle.Typed<BlockData> FALLING_DUST = getParticle("falling_dust");
    public static final Particle TOTEM_OF_UNDYING = getParticle("totem_of_undying");
    public static final Particle SPIT = getParticle("spit");
    public static final Particle SQUID_INK = getParticle("squid_ink");
    public static final Particle BUBBLE_POP = getParticle("bubble_pop");
    public static final Particle CURRENT_DOWN = getParticle("current_down");
    public static final Particle BUBBLE_COLUMN_UP = getParticle("bubble_column_up");
    public static final Particle NAUTILUS = getParticle("nautilus");
    public static final Particle DOLPHIN = getParticle("dolphin");
    public static final Particle SNEEZE = getParticle("sneeze");
    public static final Particle CAMPFIRE_COSY_SMOKE = getParticle("campfire_cosy_smoke");
    public static final Particle CAMPFIRE_SIGNAL_SMOKE = getParticle("campfire_signal_smoke");
    public static final Particle COMPOSTER = getParticle("composter");
    public static final Particle FLASH = getParticle("flash");
    public static final Particle FALLING_LAVA = getParticle("falling_lava");
    public static final Particle LANDING_LAVA = getParticle("landing_lava");
    public static final Particle FALLING_WATER = getParticle("falling_water");
    public static final Particle DRIPPING_HONEY = getParticle("dripping_honey");
    public static final Particle FALLING_HONEY = getParticle("falling_honey");
    public static final Particle LANDING_HONEY = getParticle("landing_honey");
    public static final Particle FALLING_NECTAR = getParticle("falling_nectar");
    public static final Particle SOUL_FIRE_FLAME = getParticle("soul_fire_flame");
    public static final Particle ASH = getParticle("ash");
    public static final Particle CRIMSON_SPORE = getParticle("crimson_spore");
    public static final Particle WARPED_SPORE = getParticle("warped_spore");
    public static final Particle SOUL = getParticle("soul");
    public static final Particle DRIPPING_OBSIDIAN_TEAR = getParticle("dripping_obsidian_tear");
    public static final Particle FALLING_OBSIDIAN_TEAR = getParticle("falling_obsidian_tear");
    public static final Particle LANDING_OBSIDIAN_TEAR = getParticle("landing_obsidian_tear");
    public static final Particle REVERSE_PORTAL = getParticle("reverse_portal");
    public static final Particle WHITE_ASH = getParticle("white_ash");
    /**
     * Uses {@link DustTransition} as DataType
     */
    public static final Particle.Typed<DustTransition> DUST_COLOR_TRANSITION = getParticle("dust_color_transition");
    /**
     * Uses {@link Vibration} as DataType
     */
    public static final Particle.Typed<Vibration> VIBRATION = getParticle("vibration");
    public static final Particle FALLING_SPORE_BLOSSOM = getParticle("falling_spore_blossom");
    public static final Particle SPORE_BLOSSOM_AIR = getParticle("spore_blossom_air");
    public static final Particle SMALL_FLAME = getParticle("small_flame");
    public static final Particle SNOWFLAKE = getParticle("snowflake");
    public static final Particle DRIPPING_DRIPSTONE_LAVA = getParticle("dripping_dripstone_lava");
    public static final Particle FALLING_DRIPSTONE_LAVA = getParticle("falling_dripstone_lava");
    public static final Particle DRIPPING_DRIPSTONE_WATER = getParticle("dripping_dripstone_water");
    public static final Particle FALLING_DRIPSTONE_WATER = getParticle("falling_dripstone_water");
    public static final Particle GLOW_SQUID_INK = getParticle("glow_squid_ink");
    public static final Particle GLOW = getParticle("glow");
    public static final Particle WAX_ON = getParticle("wax_on");
    public static final Particle WAX_OFF = getParticle("wax_off");
    public static final Particle ELECTRIC_SPARK = getParticle("electric_spark");
    public static final Particle SCRAPE = getParticle("scrape");
    public static final Particle SONIC_BOOM = getParticle("sonic_boom");
    public static final Particle SCULK_SOUL = getParticle("sculk_soul");
    /**
     * Use {@link Float} as DataType
     */
    public static final Particle.Typed<Float> SCULK_CHARGE = getParticle("sculk_charge");
    public static final Particle SCULK_CHARGE_POP = getParticle("sculk_charge_pop");
    /**
     * Use {@link Integer} as DataType
     */
    public static final Particle.Typed<Integer> SHRIEK = getParticle("shriek");
    public static final Particle CHERRY_LEAVES = getParticle("cherry_leaves");
    public static final Particle EGG_CRACK = getParticle("egg_crack");
    public static final Particle DUST_PLUME = getParticle("dust_plume");
    public static final Particle WHITE_SMOKE = getParticle("white_smoke");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle GUST = getParticle("gust");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle SMALL_GUST = getParticle("small_gust");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle GUST_EMITTER_LARGE = getParticle("gust_emitter_large");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle GUST_EMITTER_SMALL = getParticle("gust_emitter_small");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle TRIAL_SPAWNER_DETECTION = getParticle("trial_spawner_detection");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle TRIAL_SPAWNER_DETECTION_OMINOUS = getParticle("trial_spawner_detection_ominous");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle VAULT_CONNECTION = getParticle("vault_connection");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle INFESTED = getParticle("infested");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle ITEM_COBWEB = getParticle("item_cobweb");
    /**
     * Uses {@link BlockData} as DataType
     */
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle.Typed<BlockData> DUST_PILLAR = getParticle("dust_pillar");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle OMINOUS_SPAWNING = getParticle("ominous_spawning");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle RAID_OMEN = getParticle("raid_omen");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    public static final Particle TRIAL_OMEN = getParticle("trial_omen");
    /**
     * Uses {@link BlockData} as DataType
     */
    public static final Particle.Typed<BlockData> BLOCK_MARKER = getParticle("block_marker");

    @NotNull
    private static <P extends Particle> P getParticle(@NotNull String key) {
        NamespacedKey namespacedKey = NamespacedKey.minecraft(key);
        Particle particle = Registry.PARTICLE_TYPE.get(namespacedKey);
        Preconditions.checkNotNull(particle, "No particle found for %s. This is a bug.", namespacedKey);
        // Cast instead of using Particle#typed, since particle can be a mock during testing and would return null
        return (P) particle;
    }

    /**
     * Yields this Particle as a typed version of itself with a specific data representing it.
     *
     * @param dataType the class type to type this {@link Particle} with
     * @param <D> the generic type of the data to type this particle with
     * @return the typed particle
     * @throws IllegalArgumentException when the given class is not the same as {@link #getDataType()}
     * @throws UnsupportedOperationException when {@link #isTyped()} returns false
     * @see #isTyped()
     * @see #getDataType()
     */
    @NotNull
    public abstract <D> Particle.Typed<D> typed(@NotNull Class<D> dataType);

    /**
     * Returns true if this Particle is typed and requires extra data when spawning it.
     *
     * @return true if this Particle is typed
     * @see #getDataType()
     * @see #typed(Class)
     */
    public abstract boolean isTyped();

    /**
     * Returns the required data type for the particle
     *
     * @return the required data type
     * @throws UnsupportedOperationException when {@link #isTyped()} returns false
     * @see #isTyped()
     * @see #typed(Class)
     */
    @NotNull
    public abstract Class<?> getDataType();

    /**
     * Options which can be applied to redstone dust particles - a particle
     * color and size.
     */
    public static class DustOptions {

        private final Color color;
        private final float size;

        public DustOptions(@NotNull Color color, float size) {
            Preconditions.checkArgument(color != null, "color");
            this.color = color;
            this.size = size;
        }

        /**
         * The color of the particles to be displayed.
         *
         * @return particle color
         */
        @NotNull
        public Color getColor() {
            return color;
        }

        /**
         * Relative size of the particle.
         *
         * @return relative particle size
         */
        public float getSize() {
            return size;
        }
    }

    /**
     * Options which can be applied to a color transitioning dust particles.
     */
    public static class DustTransition extends DustOptions {

        private final Color toColor;

        public DustTransition(@NotNull Color fromColor, @NotNull Color toColor, float size) {
            super(fromColor, size);

            Preconditions.checkArgument(toColor != null, "toColor");
            this.toColor = toColor;
        }

        /**
         * The final of the particles to be displayed.
         *
         * @return final particle color
         */
        @NotNull
        public Color getToColor() {
            return toColor;
        }
    }

    /**
     * @param name of the particle.
     * @return the particle with the given name.
     * @deprecated only for backwards compatibility, use {@link Registry#get(NamespacedKey)} instead.
     */
    @NotNull
    @Deprecated
    public static Particle valueOf(@NotNull String name) {
        Particle particle = Registry.PARTICLE_TYPE.get(NamespacedKey.fromString(name.toLowerCase(Locale.ROOT)));
        Preconditions.checkArgument(particle != null, "No particle found with the name %s", name);
        return particle;
    }

    /**
     * @return an array of all known particles.
     * @deprecated use {@link Registry#iterator()}.
     */
    @NotNull
    @Deprecated
    public static Particle[] values() {
        return Lists.newArrayList(Registry.PARTICLE_TYPE).toArray(new Particle[0]);
    }
}
