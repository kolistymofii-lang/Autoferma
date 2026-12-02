package com.farmguide;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.List;
import java.util.Map;

public class FarmData {
    public record BlockCount(Item item, int count) {}

    public record Layer(String title, String[] rows, Map<Character, Item> legend) {}

    public record Farm(String name, List<BlockCount> blocks, List<String> steps, List<Layer> layers) {}

    public static final List<Farm> FARMS = List.of(
            new Farm(
                    "Ферма пшеницы",
                    List.of(
                            new BlockCount(Items.FARMLAND, 80),
                            new BlockCount(Items.WATER_BUCKET, 1),
                            new BlockCount(Items.WHEAT_SEEDS, 80),
                            new BlockCount(Items.TORCH, 4)
                    ),
                    List.of(
                            "1. Выбери ровную площадку 9x9.",
                            "2. В центре поставь воду.",
                            "3. Остальное вспаши мотыгой.",
                            "4. Посади семена на все грядки.",
                            "5. Вокруг поставь факелы, чтобы росло ночью."
                    ),
                    List.of(
                            new Layer("Слой 1: земля",
                                    new String[]{
                                            "FFFFFFFFF",
                                            "FFFFFFFFF",
                                            "FFFFFFFFF",
                                            "FFFFFFFFF",
                                            "FFFFWFFFF",
                                            "FFFFFFFFF",
                                            "FFFFFFFFF",
                                            "FFFFFFFFF",
                                            "FFFFFFFFF"
                                    },
                                    Map.of('F', Items.FARMLAND, 'W', Items.WATER_BUCKET)),
                            new Layer("Слой 2: семена",
                                    new String[]{
                                            "SSSSSSSSS",
                                            "SSSSSSSSS",
                                            "SSSSSSSSS",
                                            "SSSSSSSSS",
                                            "SSSS.SSSS",
                                            "SSSSSSSSS",
                                            "SSSSSSSSS",
                                            "SSSSSSSSS",
                                            "SSSSSSSSS"
                                    },
                                    Map.of('S', Items.WHEAT_SEEDS))
                    )
            ),
            new Farm(
                    "Ферма тростника",
                    List.of(
                            new BlockCount(Items.SAND, 10),
                            new BlockCount(Items.WATER_BUCKET, 1),
                            new BlockCount(Items.SUGAR_CANE, 10)
                    ),
                    List.of(
                            "1. Выкопай полосу 5x3.",
                            "2. Ряды сверху и снизу: песок.",
                            "3. Средний ряд: вода.",
                            "4. Посади тростник на песок.",
                            "5. Ломай тростник, оставляя нижний блок."
                    ),
                    List.of(
                            new Layer("Слой 1: песок и вода",
                                    new String[]{
                                            "SSSSS",
                                            "WWWWW",
                                            "SSSSS"
                                    },
                                    Map.of('S', Items.SAND, 'W', Items.WATER_BUCKET)),
                            new Layer("Слой 2: тростник",
                                    new String[]{
                                            "CCCCC",
                                            ".....",
                                            "CCCCC"
                                    },
                                    Map.of('C', Items.SUGAR_CANE))
                    )
            ),
            new Farm(
                    "Ферма железа",
                    List.of(
                            new BlockCount(Items.WHITE_BED, 3),
                            new BlockCount(Items.BLAST_FURNACE, 3),
                            new BlockCount(Items.HOPPER, 1),
                            new BlockCount(Items.CHEST, 1),
                            new BlockCount(Items.LAVA_BUCKET, 1)
                    ),
                    List.of(
                            "1. Сделай 3 клетки 1x1 для жителей.",
                            "2. В каждой: кровать и рабочий блок.",
                            "3. Зомби за стеклом, чтобы жители его видели.",
                            "4. Рядом сделай большую платформу для спавна.",
                            "5. Над краем платформы лава или обрыв.",
                            "6. Внизу воронка и сундук собирают железо."
                    ),
                    List.of()
            )
    );
}
