package net.mystic;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("chaoticstaff")
public class ChaoticStaffMod {
    // Регистраторы для предметов и блоков
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "chaoticstaff");
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, "chaoticstaff");
    
    // 1. Рубиновая руда (Обычная)
    public static final RegistryObject<Block> RUBY_ORE = BLOCKS.register("ruby_ore",
        () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIAMOND_ORE).requiresCorrectToolForDrops()));

    // 2. Глубинная рубиновая руда (В сланце)
    public static final RegistryObject<Block> DEEPSLATE_RUBY_ORE = BLOCKS.register("deepslate_ruby_ore",
        () -> new Block(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE_DIAMOND_ORE).requiresCorrectToolForDrops()));

    // 3. Рубин (Сам камень)
    public static final RegistryObject<Item> RUBY = ITEMS.register("ruby",
        () -> new Item(new Item.Properties()));

    // Блок-предметы, чтобы руду можно было держать в руке и ставить
    public static final RegistryObject<Item> RUBY_ORE_ITEM = ITEMS.register("ruby_ore",
        () -> new BlockItem(RUBY_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> DEEPSLATE_RUBY_ORE_ITEM = ITEMS.register("deepslate_ruby_ore",
        () -> new BlockItem(DEEPSLATE_RUBY_ORE.get(), new Item.Properties()));

    // 4. Твой магический посох
    public static final RegistryObject<Item> MAGIC_STAFF = ITEMS.register("magic_staff", 
        () -> new MagicStaffItem(new Item.Properties().stacksTo(1).durability(500)));

    public ChaoticStaffMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        // Добавляем оружие во вкладку «Борьба»
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(MAGIC_STAFF);
        }
        // Добавляем руду и рубины во вкладку «Природные блоки» и «Ингредиенты»
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(RUBY_ORE_ITEM);
            event.accept(DEEPSLATE_RUBY_ORE_ITEM);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(RUBY);
        }
    }
}