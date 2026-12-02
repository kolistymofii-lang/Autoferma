package com.farmguide;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;

import java.util.List;

public class FarmGuideScreen extends Screen {
    private static final int CELL = 16;
    private static final int LIST_X = 10;
    private static final int CONTENT_X = 130;

    private static int selectedFarm = 0;
    private static int selectedLayer = 0;

    public FarmGuideScreen() {
        super(Text.literal("Гайд по фермам"));
    }

    private FarmData.Farm farm() {
        return FarmData.FARMS.get(selectedFarm);
    }

    private int gridCols(FarmData.Layer layer) {
        return layer.rows()[0].length();
    }

    @Override
    protected void init() {
        List<FarmData.Farm> farms = FarmData.FARMS;
        int y = 30;
        for (int i = 0; i < farms.size(); i++) {
            final int index = i;
            String prefix = (i == selectedFarm) ? "> " : "";
            addDrawableChild(ButtonWidget.builder(Text.literal(prefix + farms.get(i).name()), b -> {
                selectedFarm = index;
                selectedLayer = 0;
                clearAndInit();
            }).dimensions(LIST_X, y, 110, 20).build());
            y += 24;
        }

        FarmData.Farm farm = farm();
        if (farm.layers().size() > 1) {
            FarmData.Layer layer = farm.layers().get(selectedLayer);
            int cols = gridCols(layer);
            int gx = width - 10 - cols * CELL;
            int count = farm.layers().size();
            addDrawableChild(ButtonWidget.builder(Text.literal("<"), b -> {
                selectedLayer = (selectedLayer - 1 + count) % count;
                clearAndInit();
            }).dimensions(gx, 26, 20, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal(">"), b -> {
                selectedLayer = (selectedLayer + 1) % count;
                clearAndInit();
            }).dimensions(gx + cols * CELL - 20, 26, 20, 20).build());
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);

        FarmData.Farm farm = farm();
        ctx.drawTextWithShadow(textRenderer, Text.literal("Гайд по фермам (H)"), LIST_X, 10, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal(farm.name()), CONTENT_X, 10, 0xFFFFD700);

        int y = 26;
        for (FarmData.BlockCount bc : farm.blocks()) {
            if (bc.count() <= 0) continue;
            ItemStack stack = new ItemStack(bc.item());
            ctx.drawItem(stack, CONTENT_X, y);
            Text line = stack.getName().copy().append(" x" + bc.count());
            ctx.drawTextWithShadow(textRenderer, line, CONTENT_X + 20, y + 4, 0xFFFFFFFF);
            y += 18;
        }

        y += 6;
        ctx.drawTextWithShadow(textRenderer, Text.literal("Как строить:"), CONTENT_X, y, 0xFF55FF55);
        y += 12;

        int gridWidth = 0;
        if (!farm.layers().isEmpty()) {
            gridWidth = gridCols(farm.layers().get(selectedLayer)) * CELL;
        }
        int textWidth = Math.max(80, width - 10 - gridWidth - 10 - CONTENT_X);

        for (String step : farm.steps()) {
            List<OrderedText> lines = textRenderer.wrapLines(Text.literal(step), textWidth);
            for (OrderedText l : lines) {
                ctx.drawTextWithShadow(textRenderer, l, CONTENT_X, y, 0xFFDDDDDD);
                y += 10;
            }
            y += 2;
        }

        if (farm.layers().isEmpty()) {
            return;
        }
        FarmData.Layer layer = farm.layers().get(selectedLayer);
        int cols = gridCols(layer);
        int gx = width - 10 - cols * CELL;

        String title = layer.title() + " (" + (selectedLayer + 1) + "/" + farm.layers().size() + ")";
        ctx.drawTextWithShadow(textRenderer, Text.literal(title), gx, 52, 0xFFFFFF55);

        int gy = 66;
        String[] rows = layer.rows();
        for (int r = 0; r < rows.length; r++) {
            for (int c = 0; c < rows[r].length(); c++) {
                int cx = gx + c * CELL;
                int cy = gy + r * CELL;
                ctx.fill(cx, cy, cx + CELL - 1, cy + CELL - 1, 0x40FFFFFF);
                Item item = layer.legend().get(rows[r].charAt(c));
                if (item != null) {
                    ctx.drawItem(new ItemStack(item), cx, cy);
                }
            }
        }
    }
}
