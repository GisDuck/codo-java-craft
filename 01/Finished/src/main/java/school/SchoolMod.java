package school;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("schoolmod")
public class SchoolMod {
    private final DeferredRegister<Block> blocks =
        DeferredRegister.create(ForgeRegistries.BLOCKS, "schoolmod");
    private final DeferredRegister<Item> items =
        DeferredRegister.create(ForgeRegistries.ITEMS, "schoolmod");

    public SchoolMod() {
        RegistryObject<Block> rubyOre = blocks.register("ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0F)));

        items.register("ruby_ore",
            () -> new BlockItem(rubyOre.get(), new Item.Properties()));

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        blocks.register(bus);
        items.register(bus);
    }
}
