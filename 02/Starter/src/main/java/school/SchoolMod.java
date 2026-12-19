package school;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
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

@Mod("codomod")
public class SchoolMod {
    private final DeferredRegister<Block> blocks =
        DeferredRegister.create(ForgeRegistries.BLOCKS, "codomod");
    private final DeferredRegister<Item> items =
        DeferredRegister.create(ForgeRegistries.ITEMS, "codomod");

    public SchoolMod() {
        RegistryObject<Block> rubyOre = blocks.register("ruby_ore", () -> {
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .strength(5.0F)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();

            return new Block(properties);
        });

        RegistryObject<Item> rubyOreItem = items.register("ruby_ore", () -> {
            Item.Properties properties = new Item.Properties()
                .stacksTo(16);

            return new BlockItem(rubyOre.get(), properties);
        });

        RegistryObject<Item> rawRuby = items.register("raw_ruby",
            () -> new Item(new Item.Properties()));

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        blocks.register(bus);
        items.register(bus);

        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
                event.accept(rubyOreItem.get());
            }
            if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                event.accept(rawRuby.get());
            }
        });
    }
}
