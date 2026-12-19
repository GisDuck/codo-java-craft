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
        // Шаг 1. Блок в мире.

        // Шаг 2. Предмет для инвентаря.

        // Шаг 4а. Необработанный рубин.

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        blocks.register(bus);
        items.register(bus);

        // Шаг 3. Вкладка творческого инвентаря.
        // Шаг 4б. В этот же обработчик добавьте вкладку для рубина.
    }
}
