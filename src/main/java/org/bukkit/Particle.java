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

public interface Particle extends OldEnum<Particle>, Keyed {

    /**
     * Typed represents a subtype of {@link Particle particles} that have a data type.
     *
     * @param <D> the generic data type of the particle.
     */
    interface Typed<D> extends Particle {

        /**
         * Returns the required data type for the particle
         *
         * @return the required data type
         */
        @NotNull
        @Override
        Class<D> getDataType();
    }

    Particle POOF = getParticle("poof");
    Particle EXPLOSION = getParticle("explosion");
    Particle EXPLOSION_EMITTER = getParticle("explosion_emitter");
    Particle FIREWORK = getParticle("firework");
    Particle BUBBLE = getParticle("bubble");
    Particle SPLASH = getParticle("splash");
    Particle FISHING = getParticle("fishing");
    Particle UNDERWATER = getParticle("underwater");
    Particle CRIT = getParticle("crit");
    Particle ENCHANTED_HIT = getParticle("enchanted_hit");
    Particle SMOKE = getParticle("smoke");
    Particle LARGE_SMOKE = getParticle("large_smoke");
    Particle EFFECT = getParticle("effect");
    Particle INSTANT_EFFECT = getParticle("instant_effect");
    /**
     * Uses {@link Color} as DataType
     */
    Particle.Typed<Color> ENTITY_EFFECT = getParticle("entity_effect");
    Particle AMBIENT_ENTITY_EFFECT = getParticle("ambient_entity_effect");
    Particle WITCH = getParticle("witch");
    Particle DRIPPING_WATER = getParticle("dripping_water");
    Particle DRIPPING_LAVA = getParticle("dripping_lava");
    Particle ANGRY_VILLAGER = getParticle("angry_villager");
    Particle HAPPY_VILLAGER = getParticle("happy_villager");
    Particle MYCELIUM = getParticle("mycelium");
    Particle NOTE = getParticle("note");
    Particle PORTAL = getParticle("portal");
    Particle ENCHANT = getParticle("enchant");
    Particle FLAME = getParticle("flame");
    Particle LAVA = getParticle("lava");
    Particle CLOUD = getParticle("cloud");
    /**
     * Uses {@link Particle.DustOptions} as DataType
     */
    Particle.Typed<DustOptions> DUST = getParticle("dust");
    Particle ITEM_SNOWBALL = getParticle("item_snowball");
    Particle ITEM_SLIME = getParticle("item_slime");
    Particle HEART = getParticle("heart");
    /**
     * Uses {@link ItemStack} as DataType
     */
    Particle.Typed<ItemStack> ITEM = getParticle("item");
    /**
     * Uses {@link BlockData} as DataType
     */
    Particle.Typed<BlockData> BLOCK = getParticle("block");
    Particle RAIN = getParticle("rain");
    Particle ELDER_GUARDIAN = getParticle("elder_guardian");
    Particle DRAGON_BREATH = getParticle("dragon_breath");
    Particle END_ROD = getParticle("end_rod");
    Particle DAMAGE_INDICATOR = getParticle("damage_indicator");
    Particle SWEEP_ATTACK = getParticle("sweep_attack");
    /**
     * Uses {@link BlockData} as DataType
     */
    Particle.Typed<BlockData> FALLING_DUST = getParticle("falling_dust");
    Particle TOTEM_OF_UNDYING = getParticle("totem_of_undying");
    Particle SPIT = getParticle("spit");
    Particle SQUID_INK = getParticle("squid_ink");
    Particle BUBBLE_POP = getParticle("bubble_pop");
    Particle CURRENT_DOWN = getParticle("current_down");
    Particle BUBBLE_COLUMN_UP = getParticle("bubble_column_up");
    Particle NAUTILUS = getParticle("nautilus");
    Particle DOLPHIN = getParticle("dolphin");
    Particle SNEEZE = getParticle("sneeze");
    Particle CAMPFIRE_COSY_SMOKE = getParticle("campfire_cosy_smoke");
    Particle CAMPFIRE_SIGNAL_SMOKE = getParticle("campfire_signal_smoke");
    Particle COMPOSTER = getParticle("composter");
    Particle FLASH = getParticle("flash");
    Particle FALLING_LAVA = getParticle("falling_lava");
    Particle LANDING_LAVA = getParticle("landing_lava");
    Particle FALLING_WATER = getParticle("falling_water");
    Particle DRIPPING_HONEY = getParticle("dripping_honey");
    Particle FALLING_HONEY = getParticle("falling_honey");
    Particle LANDING_HONEY = getParticle("landing_honey");
    Particle FALLING_NECTAR = getParticle("falling_nectar");
    Particle SOUL_FIRE_FLAME = getParticle("soul_fire_flame");
    Particle ASH = getParticle("ash");
    Particle CRIMSON_SPORE = getParticle("crimson_spore");
    Particle WARPED_SPORE = getParticle("warped_spore");
    Particle SOUL = getParticle("soul");
    Particle DRIPPING_OBSIDIAN_TEAR = getParticle("dripping_obsidian_tear");
    Particle FALLING_OBSIDIAN_TEAR = getParticle("falling_obsidian_tear");
    Particle LANDING_OBSIDIAN_TEAR = getParticle("landing_obsidian_tear");
    Particle REVERSE_PORTAL = getParticle("reverse_portal");
    Particle WHITE_ASH = getParticle("white_ash");
    /**
     * Uses {@link DustTransition} as DataType
     */
    Particle.Typed<DustTransition> DUST_COLOR_TRANSITION = getParticle("dust_color_transition");
    /**
     * Uses {@link Vibration} as DataType
     */
    Particle.Typed<Vibration> VIBRATION = getParticle("vibration");
    Particle FALLING_SPORE_BLOSSOM = getParticle("falling_spore_blossom");
    Particle SPORE_BLOSSOM_AIR = getParticle("spore_blossom_air");
    Particle SMALL_FLAME = getParticle("small_flame");
    Particle SNOWFLAKE = getParticle("snowflake");
    Particle DRIPPING_DRIPSTONE_LAVA = getParticle("dripping_dripstone_lava");
    Particle FALLING_DRIPSTONE_LAVA = getParticle("falling_dripstone_lava");
    Particle DRIPPING_DRIPSTONE_WATER = getParticle("dripping_dripstone_water");
    Particle FALLING_DRIPSTONE_WATER = getParticle("falling_dripstone_water");
    Particle GLOW_SQUID_INK = getParticle("glow_squid_ink");
    Particle GLOW = getParticle("glow");
    Particle WAX_ON = getParticle("wax_on");
    Particle WAX_OFF = getParticle("wax_off");
    Particle ELECTRIC_SPARK = getParticle("electric_spark");
    Particle SCRAPE = getParticle("scrape");
    Particle SONIC_BOOM = getParticle("sonic_boom");
    Particle SCULK_SOUL = getParticle("sculk_soul");
    /**
     * Use {@link Float} as DataType
     */
    Particle.Typed<Float> SCULK_CHARGE = getParticle("sculk_charge");
    Particle SCULK_CHARGE_POP = getParticle("sculk_charge_pop");
    /**
     * Use {@link Integer} as DataType
     */
    Particle.Typed<Integer> SHRIEK = getParticle("shriek");
    Particle CHERRY_LEAVES = getParticle("cherry_leaves");
    Particle EGG_CRACK = getParticle("egg_crack");
    Particle DUST_PLUME = getParticle("dust_plume");
    Particle WHITE_SMOKE = getParticle("white_smoke");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle GUST = getParticle("gust");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle SMALL_GUST = getParticle("small_gust");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle GUST_EMITTER_LARGE = getParticle("gust_emitter_large");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle GUST_EMITTER_SMALL = getParticle("gust_emitter_small");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle TRIAL_SPAWNER_DETECTION = getParticle("trial_spawner_detection");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle TRIAL_SPAWNER_DETECTION_OMINOUS = getParticle("trial_spawner_detection_ominous");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle VAULT_CONNECTION = getParticle("vault_connection");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle INFESTED = getParticle("infested");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle ITEM_COBWEB = getParticle("item_cobweb");
    /**
     * Uses {@link BlockData} as DataType
     */
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle.Typed<BlockData> DUST_PILLAR = getParticle("dust_pillar");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle OMINOUS_SPAWNING = getParticle("ominous_spawning");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle RAID_OMEN = getParticle("raid_omen");
    @ApiStatus.Experimental
    @MinecraftExperimental(Requires.UPDATE_1_21)
    Particle TRIAL_OMEN = getParticle("trial_omen");
    /**
     * Uses {@link BlockData} as DataType
     */
    Particle.Typed<BlockData> BLOCK_MARKER = getParticle("block_marker");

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
    <D> Particle.Typed<D> typed(@NotNull Class<D> dataType);

    /**
     * Returns true if this Particle is typed and requires extra data when spawning it.
     *
     * @return true if this Particle is typed
     * @see #getDataType()
     * @see #typed(Class)
     */
    boolean isTyped();

    /**
     * Returns the required data type for the particle
     *
     * @return the required data type
     * @throws UnsupportedOperationException when {@link #isTyped()} returns false
     * @see #isTyped()
     * @see #typed(Class)
     */
    @NotNull
    Class<?> getDataType();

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
    static Particle valueOf(@NotNull String name) {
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
    static Particle[] values() {
        return Lists.newArrayList(Registry.PARTICLE_TYPE).toArray(new Particle[0]);
    }
}
