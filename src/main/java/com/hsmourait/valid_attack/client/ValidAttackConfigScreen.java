package com.hsmourait.valid_attack.client;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

import com.hsmourait.valid_attack.Config;
import com.hsmourait.valid_attack.ValidAttack;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/**
 * Client-only configuration screen for ValidAttack, opened from ESC -> Mods -> ValidAttack -> Config.
 * <p>
 * Forge 1.20.1 has no built-in config screen, so this is a small hand-written Screen that mirrors
 * the five options of {@code valid_attack-client.toml}: four clickable boolean toggles and a
 * comma-separated text box for the aim-assist entity blacklist. Edits are kept locally and only
 * written back to the ForgeConfigSpec (and saved to disk) when Done is pressed; Cancel or ESC
 * closes the screen without changing the config.
 */
public class ValidAttackConfigScreen extends Screen {
    private static final int ROW_W = 310;
    private static final int ROW_H = 26;
    private static final int BUTTON_H = 20;
    /** Height of the whole layout, from the title down to the bottom buttons. */
    private static final int CONTENT_H = 190;

    private final Screen parent;

    // Working copies: edited locally and only written back to the config when Done is pressed.
    private boolean interceptClick;
    private boolean autoAttackHold;
    private boolean requireTarget;
    private boolean aimAssist;
    private String blacklistText;

    public ValidAttackConfigScreen(Screen parent) {
        super(Component.translatable("valid_attack.configuration.title"));
        this.parent = parent;
        this.interceptClick = Config.INTERCEPT_CLICK.get();
        this.autoAttackHold = Config.AUTO_ATTACK_HOLD.get();
        this.requireTarget = Config.REQUIRE_TARGET.get();
        this.aimAssist = Config.AIM_ASSIST.get();
        this.blacklistText = String.join(", ", Config.AIM_ASSIST_BLACKLIST.get());
    }

    @Override
    protected void init() {
        int left = (this.width - ROW_W) / 2;
        // Leave room for the title above the first row.
        int y = Math.max(8, (this.height - CONTENT_H) / 2) + 22;

        addToggle(left, y, "valid_attack.configuration.interceptClick",
                "valid_attack.configuration.interceptClick.tooltip",
                () -> interceptClick, v -> interceptClick = v);
        y += ROW_H;

        addToggle(left, y, "valid_attack.configuration.autoAttackHold",
                "valid_attack.configuration.autoAttackHold.tooltip",
                () -> autoAttackHold, v -> autoAttackHold = v);
        y += ROW_H;

        addToggle(left, y, "valid_attack.configuration.requireTarget",
                "valid_attack.configuration.requireTarget.tooltip",
                () -> requireTarget, v -> requireTarget = v);
        y += ROW_H;

        addToggle(left, y, "valid_attack.configuration.aimAssist",
                "valid_attack.configuration.aimAssist.tooltip",
                () -> aimAssist, v -> aimAssist = v);
        y += ROW_H;

        // Blacklist: comma-separated entity registry IDs. Its label is drawn above the box in render().
        EditBox blacklistBox = new EditBox(this.font, left, y + 14, ROW_W, BUTTON_H,
                Component.translatable("valid_attack.configuration.aimAssistBlacklist"));
        blacklistBox.setMaxLength(1024);
        blacklistBox.setValue(blacklistText);
        blacklistBox.setResponder(text -> blacklistText = text);
        blacklistBox.setHint(Component.literal("minecraft:villager, minecraft:iron_golem"));
        blacklistBox.setTooltip(Tooltip.create(
                Component.translatable("valid_attack.configuration.aimAssistBlacklist.tooltip")));
        this.addRenderableWidget(blacklistBox);

        // Done applies and saves; Cancel discards the local edits.
        int buttonsY = y + 14 + BUTTON_H + 10;
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> {
            applyAndSave();
            this.onClose();
        }).bounds(left, buttonsY, 150, BUTTON_H).build());
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> this.onClose())
                .bounds(left + ROW_W - 150, buttonsY, 150, BUTTON_H).build());
    }

    private void addToggle(int x, int y, String labelKey, String tooltipKey,
                           BooleanSupplier getter, Consumer<Boolean> setter) {
        Button button = Button.builder(toggleLabel(labelKey, getter.getAsBoolean()), b -> {
            boolean next = !getter.getAsBoolean();
            setter.accept(next);
            b.setMessage(toggleLabel(labelKey, next));
        }).bounds(x, y, ROW_W, BUTTON_H)
          .tooltip(Tooltip.create(Component.translatable(tooltipKey)))
          .build();
        this.addRenderableWidget(button);
    }

    private static Component toggleLabel(String labelKey, boolean on) {
        return Component.translatable(labelKey)
                .append(Component.literal(": "))
                .append(Component.translatable(on ? "options.on" : "options.off"));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics);

        int cx = this.width / 2;
        int left = cx - ROW_W / 2;
        int top = Math.max(8, (this.height - CONTENT_H) / 2);
        guiGraphics.drawCenteredString(this.font, this.title, cx, top, 0xFFFFFF);

        int labelY = top + 22 + 4 * ROW_H;
        guiGraphics.drawString(this.font,
                Component.translatable("valid_attack.configuration.aimAssistBlacklist"),
                left, labelY, 0xA0A0A0, false);

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    /** Writes the edited values back into the ForgeConfigSpec and persists valid_attack-client.toml. */
    private void applyAndSave() {
        List<String> blacklist = parseBlacklist(blacklistText);
        Config.setInterceptClick(interceptClick);
        Config.setAutoAttackHold(autoAttackHold);
        Config.setRequireTarget(requireTarget);
        Config.setAimAssist(aimAssist);
        Config.setAimAssistBlacklist(blacklist);
        Config.save();
        ValidAttack.LOGGER.info(
                "Config updated from screen: interceptClick={}, autoAttackHold={}, requireTarget={}, aimAssist={}, aimAssistBlacklist={}",
                interceptClick, autoAttackHold, requireTarget, aimAssist, blacklist);
    }

    /** Splits on commas (or whitespace for convenience) and drops empty/duplicate entries. */
    static List<String> parseBlacklist(String raw) {
        Set<String> ids = new LinkedHashSet<>();
        if (raw != null) {
            for (String part : raw.split("[,，\\s]+")) {
                String id = part.trim();
                if (!id.isEmpty()) {
                    ids.add(id);
                }
            }
        }
        return new ArrayList<>(ids);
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
