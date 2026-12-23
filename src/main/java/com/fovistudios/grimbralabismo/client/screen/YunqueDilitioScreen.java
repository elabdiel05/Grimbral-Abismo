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
    }

    @Override
    protected void init() {
        super.init();
        this.titleX = (this.backgroundWidth - this.textRenderer.getWidth(this.title)) / 2;
        this.titleY = 6;
        this.playerInventoryTitleX = 8;
        this.playerInventoryTitleY = this.backgroundHeight - 94;

        this.nameField = new TextFieldWidget(this.textRenderer, this.x + 26, this.y + 20, 124, 14, Text.literal("Nombre"));
        this.nameField.setMaxLength(50);
        this.nameField.setEditableColor(0x55FFFF);
        this.nameField.setDrawsBackground(true);
        this.nameField.setChangedListener(text -> ClientPlayNetworking.send(new YunqueDilitioRenamePayload(text)));
        this.addSelectableChild(this.nameField);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.nameField != null && this.nameField.isFocused() && keyCode != GLFW.GLFW_KEY_ESCAPE) {
            if (this.nameField.keyPressed(keyCode, scanCode, modifiers) || this.nameField.isActive()) {
                return true;
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = this.x;
        int y = this.y;

        // Panel oscuro tono Dilitio
        context.fill(x, y, x + this.backgroundWidth, y + this.backgroundHeight, 0xFF1A1624);
        context.drawBorder(x, y, this.backgroundWidth, this.backgroundHeight, 0xFF4CD3FF);
        context.fill(x + 2, y + 2, x + this.backgroundWidth - 2, y + 17, 0xFF282038);

        // Slots de entrada (0, 1, 2) y salida (3)
        drawSlotBox(context, x + 26, y + 46);
        drawSlotBox(context, x + 53, y + 46);
        drawSlotBox(context, x + 80, y + 46);
        drawSlotBox(context, x + 133, y + 46);

        context.drawText(this.textRenderer, "+", x + 46, y + 51, 0xFF9BEFFF, false);
        context.drawText(this.textRenderer, "+", x + 73, y + 51, 0xFF9BEFFF, false);
        context.drawText(this.textRenderer, "->", x + 109, y + 51, 0xFF4CD3FF, false);

        // Slots de inventario y hotbar
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                drawSlotBox(context, x + 7 + col * 18, y + 83 + row * 18);
            }
        }
        for (int col = 0; col < 9; col++) {
            drawSlotBox(context, x + 7 + col * 18, y + 141);
        }
    }

    private void drawSlotBox(DrawContext context, int sx, int sy) {
        context.fill(sx, sy, sx + 18, sy + 18, 0xFF110E18);
        context.drawBorder(sx, sy, 18, 18, 0xFF3E3552);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        context.drawText(this.textRenderer, this.title, this.titleX, this.titleY, 0xFF66E5FF, false);
        context.drawText(this.textRenderer, this.playerInventoryTitle, this.playerInventoryTitleX, this.playerInventoryTitleY, 0xFFC0C0D0, false);

        if (this.handler.getSlot(3).hasStack()) {
            if (this.handler.isSmithingMode()) {
                Text txt = Text.literal("Herrería");
                context.drawText(this.textRenderer, txt, 100, 68, 0xFF55FFFF, true);
            } else {
                int cost = this.handler.getLevelCost();
                if (cost > 0) {
                    boolean canAfford = this.client != null && this.client.player != null
                            && (this.client.player.getAbilities().creativeMode || this.client.player.experienceLevel >= cost);
                    int color = canAfford ? 0xFF55FF55 : 0xFFFF5555;
                    context.drawText(this.textRenderer, "XP: " + cost + " (-70%)", 92, 68, color, true);
                }
            }
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        if (this.nameField != null) {
            this.nameField.render(context, mouseX, mouseY, delta);
        }
        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }
}