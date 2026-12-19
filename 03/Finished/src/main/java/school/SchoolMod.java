package school;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

@Mod("codomod")
public class SchoolMod {
    private final DeferredRegister<Block> blocks =
        DeferredRegister.create(ForgeRegistries.BLOCKS, "codomod");
    private final DeferredRegister<Item> items =
        DeferredRegister.create(ForgeRegistries.ITEMS, "codomod");

    private static final DeferredRegister<EntityType<?>> entities =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "codomod");

    public static final RegistryObject<EntityType<CodoZombie>> CODO_ZOMBIE =
        entities.register("codo_zombie", () ->
            EntityType.Builder.<CodoZombie>of(
                CodoZombie::new, MobCategory.MONSTER)
                .sized(0.6F, 1.95F)
                .clientTrackingRange(8)
                .build("codomod:codo_zombie"));

    public SchoolMod() {
        RegistryObject<Block> rubyOre = blocks.register("ruby_ore", () -> {
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .strength(5.0F)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();
            return new Block(properties);
        });
        RegistryObject<Item> rubyOreItem = items.register("ruby_ore", () -> {
            Item.Properties properties = new Item.Properties().stacksTo(16);
            return new BlockItem(rubyOre.get(), properties);
        });
        RegistryObject<Item> rawRuby = items.register("raw_ruby",
            () -> new Item(new Item.Properties()));

        RegistryObject<Item> rubySword = items.register("ruby_sword", () -> {
            Item.Properties properties = new Item.Properties();
            return new SwordItem(Tiers.IRON, 5, -2.4F, properties);
        });

        RegistryObject<Item> rubyPickaxe = items.register("ruby_pickaxe", () -> {
            Item.Properties properties = new Item.Properties();
            return new PickaxeItem(Tiers.DIAMOND, 1, -2.8F, properties);
        });

        RegistryObject<Item> rubyApple = items.register("ruby_apple", () -> {
            FoodProperties food = new FoodProperties.Builder()
                .nutrition(6)
                .saturationMod(0.8F)
                .alwaysEat()
                .effect(() -> new MobEffectInstance(
                    MobEffects.MOVEMENT_SPEED, 200, 1), 1.0F)
                .build();

            Item.Properties properties = new Item.Properties().food(food);
            return new Item(properties);
        });

        RegistryObject<Item> codoZombieSpawnEgg = items.register(
            "codo_zombie_spawn_egg", () -> new ForgeSpawnEggItem(
                CODO_ZOMBIE, 0x244B50, 0xD7A4FF, new Item.Properties()));

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        blocks.register(bus);
        items.register(bus);
        entities.register(bus);
        bus.addListener(this::registerAttributes);

        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
                event.accept(rubyOreItem.get());
            }
            if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                event.accept(rawRuby.get());
            }
            if (event.getTabKey() == CreativeModeTabs.COMBAT) {
                event.accept(rubySword.get());
            }
            if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                event.accept(rubyPickaxe.get());
            }
            if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
                event.accept(rubyApple.get());
            }
            if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                event.accept(codoZombieSpawnEgg.get());
            }
        });
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CODO_ZOMBIE.get(),
            CodoZombie.createCodoAttributes().build());
    }
}
