package com.hsmourait.valid_attack;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;

/**
 * Client-only config screen opened from the Forge Mods screen (Mods -> ValidAttack -> Config).
 * <p>
 * 1.18.2 has no built-in config UI, so this screen edits the same ForgeConfigSpec values as
 * {@code valid_attack-client.toml}: the four booleans are toggled by the buttons, and the
 * blacklist is edited as a comma-separated list in an {@link EditBox}. Pressing Done writes the
 * values back and saves the config file; Cancel closes without changes.
 */
public class ValidAttackConfigScreen extends Screen {
    private static final int ROW_W = 310;
    private static final int ROW_H = 24;
    private static final int COLOR_TEXT = 0xFFFFFF;
    private static final String[] TOGGLE_KEYS = {
            "valid_attack.configuration.interceptClick",
            "valid_attack.configuration.autoAttackHold",
            "valid_attack.configuration.requireTarget",
            "valid_attack.configuration.aimAssist"
    };

    private final Screen parent;
    /** 0: interceptClick, 1: autoAttackHold, 2: requireTarget, 3: aimAssist */
    private final boolean[] values = new boolean[TOGGLE_KEYS.length];
    private final Button[] toggleButtons = new Button[TOGGLE_KEYS.length];
    private boolean loaded;
    private String blacklistText = "";
    private EditBox blacklistBox;
    private int blacklistLabelY;

    public ValidAttackConfigScreen(Screen parent) {
        super(new TranslatableComponent("valid_attack.configuration.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        // init() also runs after a window resize; keep unsaved edits instead of reloading.
        if (!loaded) {
            values[0] = Config.INTERCEPT_CLICK.get();
            values[1] = Config.AUTO_ATTACK_HOLD.get();
            values[2] = Config.REQUIRE_TARGET.get();
            values[3] = Config.AIM_ASSIST.get();
            blacklistText = String.join(", ", Config.AIM_ASSIST_BLACKLIST.get());
            loaded = true;
        }

        int cx = this.width / 2;
        int y = Math.max(28, this.height / 6);

        for (int i = 0; i < toggleButtons.length; i++) {
            final int index = i;
            toggleButtons[i] = this.addRenderableWidget(new Button(
                    cx - ROW_W / 2, y, ROW_W, 20, new TextComponent(""),
                    button -> {
                        values[index] = !values[index];
                        refreshToggleLabel(index);
                    }));
            refreshToggleLabel(i);
            y += ROW_H;
        }

        // Blacklist: title drawn in render(), comma-separated input in an EditBox.
        blacklistLabelY = y + 2;
        int boxY = y + 14;
        blacklistBox = new EditBox(this.font, cx - ROW_W / 2, boxY, ROW_W, 20,
                new TranslatableComponent("valid_attack.configuration.aimAssistBlacklist"));
        blacklistBox.setMaxLength(1024);
        blacklistBox.setValue(blacklistText);
        blacklistBox.setResponder(value -> blacklistText = value);
        this.addRenderableWidget(blacklistBox);

        int buttonY = Math.min(boxY + 20 + 16, this.height - 28);
        int buttonW = 100;
        int gap = 8;
        this.addRenderableWidget(new Button(cx - buttonW - gap / 2, buttonY, buttonW, 20,
                CommonComponents.GUI_DONE, button -> saveAndClose()));
        this.addRenderableWidget(new Button(cx + gap / 2, buttonY, buttonW, 20,
                CommonComponents.GUI_CANCEL, button -> this.onClose()));
    }

    private void refreshToggleLabel(int index) {
        toggleButtons[index].setMessage(new TranslatableComponent(TOGGLE_KEYS[index])
                .append(": ")
                .append(new TranslatableComponent(values[index] ? "options.on" : "options.off")));
    }

    @Override
    public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(poseStack);
        this.font.drawShadow(poseStack, this.title,
                this.width / 2.0f - this.font.width(this.title) / 2.0f, 12.0f, COLOR_TEXT);
        this.font.drawShadow(poseStack,
                new TranslatableComponent("valid_attack.configuration.aimAssistBlacklist"),
                this.width / 2.0f - ROW_W / 2.0f, (float) blacklistLabelY, COLOR_TEXT);
        super.render(poseStack, mouseX, mouseY, partialTicks);

        // Hover tooltips reuse the .tooltip keys already present in the language files.
        for (int i = 0; i < toggleButtons.length; i++) {
            if (toggleButtons[i].isMouseOver(mouseX, mouseY)) {
                this.renderComponentTooltip(poseStack, tooltipLines(TOGGLE_KEYS[i] + ".tooltip"), mouseX, mouseY);
                break;
            }
        }
    }

    private static List<Component> tooltipLines(String translationKey) {
        List<Component> lines = new ArrayList<>();
        for (String line : new TranslatableComponent(translationKey).getString().split("\\n")) {
            lines.add(new TextComponent(line));
        }
        return lines;
    }

    private void saveAndClose() {
        Config.INTERCEPT_CLICK.set(values[0]);
        Config.AUTO_ATTACK_HOLD.set(values[1]);
        Config.REQUIRE_TARGET.set(values[2]);
        Config.AIM_ASSIST.set(values[3]);

        List<String> blacklist = new ArrayList<>();
        if (blacklistText != null) {
            for (String part : blacklistText.split(",")) {
                String id = part.trim();
                if (!id.isEmpty()) {
                    blacklist.add(id);
                }
            }
        }
        Config.AIM_ASSIST_BLACKLIST.set(blacklist);
        Config.SPEC.save();
        this.onClose();
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(this.parent);
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
