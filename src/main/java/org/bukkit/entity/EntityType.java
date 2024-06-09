package org.bukkit.entity;

import com.google.common.base.Preconditions;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Lists;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.MinecraftExperimental;
import org.bukkit.MinecraftExperimental.Requires;
import org.bukkit.NamespacedKey;
import org.bukkit.RegionAccessor;
import org.bukkit.Registry;
import org.bukkit.Translatable;
import org.bukkit.World;
import org.bukkit.entity.minecart.CommandMinecart;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.entity.minecart.HopperMinecart;
import org.bukkit.entity.minecart.PoweredMinecart;
import org.bukkit.entity.minecart.RideableMinecart;
import org.bukkit.entity.minecart.SpawnerMinecart;
import org.bukkit.entity.minecart.StorageMinecart;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.OldEnum;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class EntityType implements OldEnum<EntityType>, Keyed, Translatable {
    private static final BiMap<Short, EntityType> ID_MAP = HashBiMap.create();

    /**
     * Typed represents a subtype of {@link EntityType entit types} that have a data type.
     *
     * @param <E> the generic data type of the entity that represents the entity type.
     */
    public abstract static class Typed<E extends Entity> extends EntityType {

        /**
         * Gets the Entity class of this EntityType
         *
         * @return the Entity class of this EntityType
         */
        @NotNull
        @Override
        public abstract Class<E> getEntityClass();
    }

    // These strings MUST match the strings in nms.EntityTypes and are case sensitive.
    /**
     * An item resting on the ground.
     * <p>
     * Spawn with {@link World#dropItem(Location, ItemStack)} or {@link
     * World#dropItemNaturally(Location, ItemStack)}
     */
    public static final EntityType.Typed<Item> ITEM = getEntityType("item", 1);
    /**
     * An experience orb.
     */
    public static final EntityType.Typed<ExperienceOrb> EXPERIENCE_ORB = getEntityType("experience_orb", 2);
    /**
     * @see AreaEffectCloud
     */
    public static final EntityType.Typed<AreaEffectCloud> AREA_EFFECT_CLOUD = getEntityType("area_effect_cloud", 3);
    /**
     * @see ElderGuardian
     */
    public static final EntityType.Typed<ElderGuardian> ELDER_GUARDIAN = getEntityType("elder_guardian", 4);
    /**
     * @see WitherSkeleton
     */
    public static final EntityType.Typed<WitherSkeleton> WITHER_SKELETON = getEntityType("wither_skeleton", 5);
    /**
     * @see Stray
     */
    public static final EntityType.Typed<Stray> STRAY = getEntityType("stray", 6);
    /**
     * A flying chicken egg.
     */
    public static final EntityType.Typed<Egg> EGG = getEntityType("egg", 7);
    /**
     * A leash attached to a fencepost.
     */
    public static final EntityType.Typed<LeashHitch> LEASH_KNOT = getEntityType("leash_knot", 8);
    /**
     * A painting on a wall.
     */
    public static final EntityType.Typed<Painting> PAINTING = getEntityType("painting", 9);
    /**
     * An arrow projectile; may get stuck in the ground.
     */
    public static final EntityType.Typed<Arrow> ARROW = getEntityType("arrow", 10);
    /**
     * A flying snowball.
     */
    public static final EntityType.Typed<Snowball> SNOWBALL = getEntityType("snowball", 11);
    /**
     * A flying large fireball, as thrown by a Ghast for example.
     */
    public static final EntityType.Typed<LargeFireball> FIREBALL = getEntityType("fireball", 12);
    /**
     * A flying small fireball, such as thrown by a Blaze or player.
     */
    public static final EntityType.Typed<SmallFireball> SMALL_FIREBALL = getEntityType("small_fireball", 13);
    /**
     * A flying ender pearl.
     */
    public static final EntityType.Typed<EnderPearl> ENDER_PEARL = getEntityType("ender_pearl", 14);
    /**
     * An ender eye signal.
     */
    public static final EntityType.Typed<EnderSignal> EYE_OF_ENDER = getEntityType("eye_of_ender", 15);
    /**
     * A flying splash potion.
     */
    public static final EntityType.Typed<ThrownPotion> POTION = getEntityType("potion", 16);
    /**
     * A flying experience bottle.
     */
    public static final EntityType.Typed<ThrownExpBottle> EXPERIENCE_BOTTLE = getEntityType("experience_bottle", 17);
    /**
     * An item frame on a wall.
     */
    public static final EntityType.Typed<ItemFrame> ITEM_FRAME = getEntityType("item_frame", 18);
    /**
     * A flying wither skull projectile.
     */
    public static final EntityType.Typed<WitherSkull> WITHER_SKULL = getEntityType("wither_skull", 19);
    /**
     * Primed TNT that is about to explode.
     */
    public static final EntityType.Typed<TNTPrimed> TNT = getEntityType("tnt", 20);
    /**
     * A block that is going to or is about to fall.
     */
    public static final EntityType.Typed<FallingBlock> FALLING_BLOCK = getEntityType("falling_block", 21);
    /**
     * Internal representation of a Firework once it has been launched.
     */
    public static final EntityType.Typed<Firework> FIREWORK_ROCKET = getEntityType("firework_rocket", 22);
    /**
     * @see Husk
     */
    public static final EntityType.Typed<Husk> HUSK = getEntityType("husk", 23);
    /**
     * Like {@link #ARROW} but causes the {@link PotionEffectType#GLOWING} effect on all team members.
     */
    public static final EntityType.Typed<SpectralArrow> SPECTRAL_ARROW = getEntityType("spectral_arrow", 24);
    /**
     * Bullet fired by {@link #SHULKER}.
     */
    public static final EntityType.Typed<ShulkerBullet> SHULKER_BULLET = getEntityType("shulker_bullet", 25);
    /**
     * Like {@link #FIREBALL} but with added effects.
     */
    public static final EntityType.Typed<DragonFireball> DRAGON_FIREBALL = getEntityType("dragon_fireball", 26);
    /**
     * @see ZombieVillager
     */
    public static final EntityType.Typed<ZombieVillager> ZOMBIE_VILLAGER = getEntityType("zombie_villager", 27);
    /**
     * @see SkeletonHorse
     */
    public static final EntityType.Typed<SkeletonHorse> SKELETON_HORSE = getEntityType("skeleton_horse", 28);
    /**
     * @see ZombieHorse
     */
    public static final EntityType.Typed<ZombieHorse> ZOMBIE_HORSE = getEntityType("zombie_horse", 29);
    /**
     * Mechanical entity with an inventory for placing weapons / armor into.
     */
    public static final EntityType.Typed<ArmorStand> ARMOR_STAND = getEntityType("armor_stand", 30);
    /**
     * @see Donkey
     */
    public static final EntityType.Typed<Donkey> DONKEY = getEntityType("donkey", 31);
    /**
     * @see Mule
     */
    public static final EntityType.Typed<Mule> MULE = getEntityType("mule", 32);
    /**
     * @see EvokerFangs
     */
    public static final EntityType.Typed<EvokerFangs> EVOKER_FANGS = getEntityType("evoker_fangs", 33);
    /**
     * @see Evoker
     */
    public static final EntityType.Typed<Evoker> EVOKER = getEntityType("evoker", 34);
    /**
     * @see Vex
     */
    public static final EntityType.Typed<Vex> VEX = getEntityType("vex", 35);
    /**
     * @see Vindicator
     */
    public static final EntityType.Typed<Vindicator> VINDICATOR = getEntityType("vindicator", 36);
    /**
     * @see Illusioner
     */
    public static final EntityType.Typed<Illusioner> ILLUSIONER = getEntityType("illusioner", 37);
    /**
     * @see CommandMinecart
     */
    public static final EntityType.Typed<CommandMinecart> COMMAND_BLOCK_MINECART = getEntityType("command_block_minecart", 40);
    /**
     * A placed boat.
     */
    public static final EntityType.Typed<Boat> BOAT = getEntityType("boat", 41);
    /**
     * @see RideableMinecart
     */
    public static final EntityType.Typed<RideableMinecart> MINECART = getEntityType("minecart", 42);
    /**
     * @see StorageMinecart
     */
    public static final EntityType.Typed<StorageMinecart> CHEST_MINECART = getEntityType("chest_minecart", 43);
    /**
     * @see PoweredMinecart
     */
    public static final EntityType.Typed<PoweredMinecart> FURNACE_MINECART = getEntityType("furnace_minecart", 44);
    /**
     * @see ExplosiveMinecart
     */
    public static final EntityType.Typed<ExplosiveMinecart> TNT_MINECART = getEntityType("tnt_minecart", 45);
    /**
     * @see HopperMinecart
     */
    public static final EntityType.Typed<HopperMinecart> HOPPER_MINECART = getEntityType("hopper_minecart", 46);
    /**
     * @see SpawnerMinecart
     */
    public static final EntityType.Typed<SpawnerMinecart> SPAWNER_MINECART = getEntityType("spawner_minecart", 47);
    public static final EntityType.Typed<Creeper> CREEPER = getEntityType("creeper", 50);
    public static final EntityType.Typed<Skeleton> SKELETON = getEntityType("skeleton", 51);
    public static final EntityType.Typed<Spider> SPIDER = getEntityType("spider", 52);
    public static final EntityType.Typed<Giant> GIANT = getEntityType("giant", 53);
    public static final EntityType.Typed<Zombie> ZOMBIE = getEntityType("zombie", 54);
    public static final EntityType.Typed<Slime> SLIME = getEntityType("slime", 55);
    public static final EntityType.Typed<Ghast> GHAST = getEntityType("ghast", 56);
    public static final EntityType.Typed<PigZombie> ZOMBIFIED_PIGLIN = getEntityType("zombified_piglin", 57);
    public static final EntityType.Typed<Enderman> ENDERMAN = getEntityType("enderman", 58);
    public static final EntityType.Typed<CaveSpider> CAVE_SPIDER = getEntityType("cave_spider", 59);
    public static final EntityType.Typed<Silverfish> SILVERFISH = getEntityType("silverfish", 60);
    public static final EntityType.Typed<Blaze> BLAZE = getEntityType("blaze", 61);
    public static final EntityType.Typed<MagmaCube> MAGMA_CUBE = getEntityType("magma_cube", 62);
    public static final EntityType.Typed<EnderDragon> ENDER_DRAGON = getEntityType("ender_dragon", 63);
    public static final EntityType.Typed<Wither> WITHER = getEntityType("wither", 64);
    public static final EntityType.Typed<Bat> BAT = getEntityType("bat", 65);
    public static final EntityType.Typed<Witch> WITCH = getEntityType("witch", 66);
    public static final EntityType.Typed<Endermite> ENDERMITE = getEntityType("endermite", 67);
    public static final EntityType.Typed<Guardian> GUARDIAN = getEntityType("guardian", 68);
    public static final EntityType.Typed<Shulker> SHULKER = getEntityType("shulker", 69);
    public static final EntityType.Typed<Pig> PIG = getEntityType("pig", 90);
    public static final EntityType.Typed<Sheep> SHEEP = getEntityType("sheep", 91);
    public static final EntityType.Typed<Cow> COW = getEntityType("cow", 92);
    public static final EntityType.Typed<Chicken> CHICKEN = getEntityType("chicken", 93);
    public static final EntityType.Typed<Squid> SQUID = getEntityType("squid", 94);
    public static final EntityType.Typed<Wolf> WOLF = getEntityType("wolf", 95);
    public static final EntityType.Typed<MushroomCow> MOOSHROOM = getEntityType("mooshroom", 96);
    public static final EntityType.Typed<Snowman> SNOW_GOLEM = getEntityType("snow_golem", 97);
    public static final EntityType.Typed<Ocelot> OCELOT = getEntityType("ocelot", 98);
    public static final EntityType.Typed<IronGolem> IRON_GOLEM = getEntityType("iron_golem", 99);
    public static final EntityType.Typed<Horse> HORSE = getEntityType("horse", 100);
    public static final EntityType.Typed<Rabbit> RABBIT = getEntityType("rabbit", 101);
    public static final EntityType.Typed<PolarBear> POLAR_BEAR = getEntityType("polar_bear", 102);
    public static final EntityType.Typed<Llama> LLAMA = getEntityType("llama", 103);
    public static final EntityType.Typed<LlamaSpit> LLAMA_SPIT = getEntityType("llama_spit", 104);
    public static final EntityType.Typed<Parrot> PARROT = getEntityType("parrot", 105);
    public static final EntityType.Typed<Villager> VILLAGER = getEntityType("villager", 120);
    public static final EntityType.Typed<EnderCrystal> END_CRYSTAL = getEntityType("end_crystal", 200);
    public static final EntityType.Typed<Turtle> TURTLE = getEntityType("turtle");
    public static final EntityType.Typed<Phantom> PHANTOM = getEntityType("phantom");
    public static final EntityType.Typed<Trident> TRIDENT = getEntityType("trident");
    public static final EntityType.Typed<Cod> COD = getEntityType("cod");
    public static final EntityType.Typed<Salmon> SALMON = getEntityType("salmon");
    public static final EntityType.Typed<PufferFish> PUFFERFISH = getEntityType("pufferfish");
    public static final EntityType.Typed<TropicalFish> TROPICAL_FISH = getEntityType("tropical_fish");
    public static final EntityType.Typed<Drowned> DROWNED = getEntityType("drowned");
    public static final EntityType.Typed<Dolphin> DOLPHIN = getEntityType("dolphin");
    public static final EntityType.Typed<Cat> CAT = getEntityType("cat");
    public static final EntityType.Typed<Panda> PANDA = getEntityType("panda");
    public static final EntityType.Typed<Pillager> PILLAGER = getEntityType("pillager");
    public static final EntityType.Typed<Ravager> RAVAGER = getEntityType("ravager");
    public static final EntityType.Typed<TraderLlama> TRADER_LLAMA = getEntityType("trader_llama");
    public static final EntityType.Typed<WanderingTrader> WANDERING_TRADER = getEntityType("wandering_trader");
    public static final EntityType.Typed<Fox> FOX = getEntityType("fox");
    public static final EntityType.Typed<Bee> BEE = getEntityType("bee");
    public static final EntityType.Typed<Hoglin> HOGLIN = getEntityType("hoglin");
    public static final EntityType.Typed<Piglin> PIGLIN = getEntityType("piglin");
    public static final EntityType.Typed<Strider> STRIDER = getEntityType("strider");
    public static final EntityType.Typed<Zoglin> ZOGLIN = getEntityType("zoglin");
    public static final EntityType.Typed<PiglinBrute> PIGLIN_BRUTE = getEntityType("piglin_brute");
    public static final EntityType.Typed<Axolotl> AXOLOTL = getEntityType("axolotl");
    public static final EntityType.Typed<GlowItemFrame> GLOW_ITEM_FRAME = getEntityType("glow_item_frame");
    public static final EntityType.Typed<GlowSquid> GLOW_SQUID = getEntityType("glow_squid");
    public static final EntityType.Typed<Goat> GOAT = getEntityType("goat");
    public static final EntityType.Typed<Marker> MARKER = getEntityType("marker");
    public static final EntityType.Typed<Allay> ALLAY = getEntityType("allay");
    public static final EntityType.Typed<ChestBoat> CHEST_BOAT = getEntityType("chest_boat");
    public static final EntityType.Typed<Frog> FROG = getEntityType("frog");
    public static final EntityType.Typed<Tadpole> TADPOLE = getEntityType("tadpole");
    public static final EntityType.Typed<Warden> WARDEN = getEntityType("warden");
    public static final EntityType.Typed<Camel> CAMEL = getEntityType("camel");
    public static final EntityType.Typed<BlockDisplay> BLOCK_DISPLAY = getEntityType("block_display");
    public static final EntityType.Typed<Interaction> INTERACTION = getEntityType("interaction");
    public static final EntityType.Typed<ItemDisplay> ITEM_DISPLAY = getEntityType("item_display");
    public static final EntityType.Typed<Sniffer> SNIFFER = getEntityType("sniffer");
    public static final EntityType.Typed<TextDisplay> TEXT_DISPLAY = getEntityType("text_display");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    @ApiStatus.Experimental
    public static final EntityType.Typed<Breeze> BREEZE = getEntityType("breeze");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    @ApiStatus.Experimental
    public static final EntityType.Typed<WindCharge> WIND_CHARGE = getEntityType("wind_charge");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    @ApiStatus.Experimental
    public static final EntityType.Typed<BreezeWindCharge> BREEZE_WIND_CHARGE = getEntityType("breeze_wind_charge");
    public static final EntityType.Typed<Armadillo> ARMADILLO = getEntityType("armadillo");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    @ApiStatus.Experimental
    public static final EntityType.Typed<Bogged> BOGGED = getEntityType("bogged");
    @MinecraftExperimental(Requires.UPDATE_1_21)
    @ApiStatus.Experimental
    public static final EntityType.Typed<OminousItemSpawner> OMINOUS_ITEM_SPAWNER = getEntityType("ominous_item_spawner");
    /**
     * A fishing line and bobber.
     */
    public static final EntityType.Typed<FishHook> FISHING_BOBBER = getEntityType("fishing_bobber");
    /**
     * A bolt of lightning.
     * <p>
     * Spawn with {@link World#strikeLightning(Location)}.
     */
    public static final EntityType.Typed<LightningStrike> LIGHTNING_BOLT = getEntityType("lightning_bolt");
    public static final EntityType.Typed<Player> PLAYER = getEntityType("player");
    /**
     * An unknown entity without an Entity Class
     * @deprecated only for backwards compatibility, unknown is no longer returned.
     */
    @Deprecated
    public static final EntityType UNKNOWN = Bukkit.getUnsafe().getUnkownEntityType();

    @NotNull
    private static <E extends EntityType> E getEntityType(@NotNull String key) {
        return getEntityType(key, -1);
    }

    @NotNull
    private static <E extends EntityType> E getEntityType(@NotNull String key, int typeId) {
        NamespacedKey namespacedKey = NamespacedKey.minecraft(key);
        EntityType entityType = Registry.ENTITY_TYPE.get(namespacedKey);
        Preconditions.checkNotNull(entityType, "No EntityType found for %s. This is a bug.", namespacedKey);
        if (typeId > 0) {
            ID_MAP.put((short) typeId, entityType);
        }
        return (E) entityType;
    }

    /**
     * Yields this EntityType as a typed version of itself with a specific entity representing it.
     *
     * @param entityClass the class to type this {@link EntityType} with
     * @param <E> the generic type of the entity to type this particle with
     * @return the typed entity type
     * @throws IllegalArgumentException when the given class is not the same as {@link #getEntityClass()}
     * @throws UnsupportedOperationException when {@link #isTyped()} returns false
     * @see #isTyped()
     * @see #getEntityClass()
     */
    @NotNull
    public abstract <E extends Entity> EntityType.Typed<E> typed(@NotNull Class<E> entityClass);

    /**
     * Returns true if this EntityType is typed.
     *
     * @return true if this EntityType is typed
     * @see #getEntityClass()
     * @see #typed(Class)
     */
    public abstract boolean isTyped();

    /**
     * Some entities cannot be spawned using {@link
     * RegionAccessor#spawnEntity(Location, EntityType.Typed)} or {@link
     * World#spawn(Location, Class)}, usually because they require additional
     * information in order to spawn.
     *
     * @return False if the entity type cannot be spawned
     */
    public abstract boolean isSpawnable();

    public abstract boolean isAlive();

    /**
     * Gets the Entity class of this EntityType.
     *
     * @return the entity class
     * @throws UnsupportedOperationException when {@link #isTyped()} returns false
     * @see #isTyped()
     * @see #typed(Class)
     */
    @Nullable
    public abstract Class<? extends Entity> getEntityClass();

    /**
     * Gets if this EntityType is enabled by feature in a world.
     *
     * @param world the world to check
     * @return true if this EntityType can be used to spawn an Entity for this World.
     */
    public abstract boolean isEnabledByFeature(@NotNull World world);

    /**
     * Gets the entity type name.
     *
     * @return the entity type's name
     * @deprecated Magic value
     */
    @Deprecated
    @Nullable
    public abstract String getName();

    /**
     * Gets the entity type id.
     *
     * @return the raw type id
     * @deprecated Magic value
     */
    @Deprecated
    public short getTypeId() {
        return ID_MAP.inverse().getOrDefault(this, (short) -1);
    }

    /**
     * Gets an entity type from its name.
     *
     * @param name the entity type's name
     * @return the matching entity type or null
     * @deprecated Magic value
     */
    @Deprecated
    @Contract("null -> null")
    @Nullable
    public static EntityType fromName(@Nullable String name) {
        if (name == null) {
            return null;
        }
        return Registry.ENTITY_TYPE.get(NamespacedKey.fromString(name.toLowerCase(Locale.ROOT)));
    }

    /**
     * Gets an entity from its id.
     *
     * @param id the raw type id
     * @return the matching entity type or null
     * @deprecated Magic value
     */
    @Deprecated
    @Nullable
    public static EntityType fromId(int id) {
        if (id > Short.MAX_VALUE) {
            return null;
        }
        return ID_MAP.get((short) id);
    }

    /**
     * @param name of the entityType.
     * @return the entityType with the given name.
     * @deprecated only for backwards compatibility, use {@link Registry#get(NamespacedKey)} instead.
     */
    @NotNull
    @Deprecated
    public static EntityType valueOf(@NotNull String name) {
        EntityType entityType = Registry.ENTITY_TYPE.get(NamespacedKey.fromString(name.toLowerCase(Locale.ROOT)));
        Preconditions.checkArgument(entityType != null, "No EntityType found with the name %s", name);
        return entityType;
    }

    /**
     * @return an array of all known EntityTypes.
     * @deprecated use {@link Registry#iterator()}.
     */
    @NotNull
    @Deprecated
    public static EntityType[] values() {
        return Lists.newArrayList(Registry.ENTITY_TYPE).toArray(new EntityType[0]);
    }
}
