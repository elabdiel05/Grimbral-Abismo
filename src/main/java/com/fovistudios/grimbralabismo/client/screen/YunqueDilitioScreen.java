package com.fovistudios.grimbralabismo.client.screen;

import com.fovistudios.grimbralabismo.network.YunqueDilitioRenamePayload;
import com.fovistudios.grimbralabismo.screen.YunqueDilitioScreenHandler;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class YunqueDilitioScreen extends HandledScreen<YunqueDilitioScreenHandler> {
    private TextFieldWidget nameField;

    public YunqueDilitioScreen(YunqueDilitioScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
        this.titleX = 8;
        this.titleY = 6;
        this.playerInventoryTitleX = 8;
        this.playerInventoryTitleY = 72;
    }

    @Override
    protected void init() {
        super.init();
        this.nameField = new TextFieldWidget(this.textRenderer, this.x + 12, this.y + 21, 152, 12, Text.literal("Nombre"));
        this.nameField.setFocusUnlocked(true);
        this.nameField.setEditableColor(0xD8FFB8);
        this.nameField.setUneditableColor(0x708070);
        this.nameField.setDrawsBackground(false);
        this.nameField.setMaxLength(50);
        this.nameField.setChangedListener(this::onRenamed);
        this.addDrawableChild(this.nameField);
    }

    private void onRenamed(String text) {
        this.handler.setNewItemName(text);
        ClientPlayNetworking.send(new YunqueDilitioRenamePayload(text));
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE && this.client != null && this.client.player != null) {
            this.client.player.closeHandledScreen();
            return true;
        }
        if (this.nameField != null && this.nameField.isFocused()) {
            return this.nameField.keyPressed(keyCode, scanCode, modifiers) || this.nameField.isActive();
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x0 = this.x;
        int y0 = this.y;
        // Obsidian panel with Apple Green dilithium border
        context.fill(x0, y0, x0 + this.backgroundWidth, y0 + this.backgroundHeight, 0xF2121514);
        context.drawBorder(x0, y0, this.backgroundWidth, this.backgroundHeight, 0xFF56C922);
        context.drawBorder(x0 + 1, y0 + 1, this.backgroundWidth - 2, this.backgroundHeight - 2, 0xFF1D4F0C);

        // Text field background
        context.fill(x0 + 8, y0 + 18, x0 + 168, y0 + 34, 0xFF0A0D0B);
        context.drawBorder(x0 + 8, y0 + 18, 160, 16, 0xFF3E8C1A);

        // Input slots (Base, Lingote, Plantilla) & Output slot
        drawSlotBox(context, x0 + 25, y0 + 47, 0xFF5A4050);
        drawSlotBox(context, x0 + 61, y0 + 47, 0xFF9E263A);
        drawSlotBox(context, x0 + 97, y0 + 47, 0xFFD99E2B);
        drawSlotBox(context, x0 + 143, y0 + 47, 0xFF66E82B);

        // Player inventory grid boxes
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                drawSlotBox(context, x0 + 7 + col * 18, y0 + 83 + row * 18, 0xFF2B3330);
            }
        }
        for (int col = 0; col < 9; col++) {
            drawSlotBox(context, x0 + 7 + col * 18, y0 + 141, 0xFF2B3330);
        }
    }

    private void drawSlotBox(DrawContext context, int sx, int sy, int border) {
        context.fill(sx, sy, sx + 18, sy + 18, 0xFF0E1110);
        context.drawBorder(sx, sy, 18, 18, border);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        context.drawText(this.textRenderer, this.title, this.titleX, this.titleY, 0x9DFF5C, false);
        context.drawText(this.textRenderer, this.playerInventoryTitle, this.playerInventoryTitleX, this.playerInventoryTitleY, 0xB8C2BC, false);

        // Compact labels for the 3 anvil slots
        context.drawText(this.textRenderer, Text.literal("Base"), 22, 37, 0xD0C8CE, false);
        context.drawText(this.textRenderer, Text.literal("Ling."), 59, 37, 0xFF8A9A, false);
        context.drawText(this.textRenderer, Text.literal("Plant."), 93, 37, 0xFFD878, false);
        context.drawText(this.textRenderer, Text.literal("+"), 49, 52, 0x9DFF5C, false);
        context.drawText(this.textRenderer, Text.literal("+"), 85, 52, 0x9DFF5C, false);
        context.drawText(this.textRenderer, Text.literal("→"), 124, 52, 0x9DFF5C, false);
    
        int cost = this.handler.getLevelCost();
        if (cost > 0 && this.client != null && this.client.player != null) {
            boolean ok = this.client.player.getAbilities().creativeMode || this.client.player.experienceLevel >= cost;
            context.drawText(this.textRenderer, Text.literal("Coste: " + cost), 116, 6, ok ? 0x9DFF5C : 0xFF6B6B, false);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
