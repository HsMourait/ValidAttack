package com.hsmourait.valid_attack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;

import java.util.Arrays;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public final class ValidAttackConfigScreen extends Screen {
    private final Screen parent;
    private EditBox blacklistBox;

    public ValidAttackConfigScreen(Screen parent) {
        super(new TranslatableComponent("valid_attack.configuration.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 90;
        addToggle(x, y, "valid_attack.configuration.interceptClick", Config::interceptClick, Config::setInterceptClick);
        addToggle(x, y + 25, "valid_attack.configuration.autoAttackHold", Config::autoAttackHold, Config::setAutoAttackHold);
        addToggle(x, y + 50, "valid_attack.configuration.requireTarget", Config::requireTarget, Config::setRequireTarget);
        addToggle(x, y + 75, "valid_attack.configuration.aimAssist", Config::aimAssist, Config::setAimAssist);

        blacklistBox = this.addRenderableWidget(new EditBox(this.font, x, y + 105, 200, 20,
                new TranslatableComponent("valid_attack.configuration.aimAssistBlacklist")));
        blacklistBox.setMaxLength(512);
        blacklistBox.setValue(String.join(" ", Config.aimAssistBlacklist()));

        this.addRenderableWidget(new Button(x, y + 140, 200, 20, new TranslatableComponent("gui.done"), button -> saveAndClose()));
    }

    private void addToggle(int x, int y, String key, BooleanSupplier getter, Consumer<Boolean> setter) {
        this.addRenderableWidget(new Button(x, y, 200, 20, toggleLabel(key, getter.getAsBoolean()), button -> {
            boolean next = !getter.getAsBoolean();
            setter.accept(next);
            button.setMessage(toggleLabel(key, next));
        }));
    }

    private static Component toggleLabel(String key, boolean enabled) {
        return new TranslatableComponent(key).append(new TextComponent(enabled ? " [ON]" : " [OFF]"));
    }

    private void saveAndClose() {
        List<String> values = Arrays.stream(blacklistBox.getValue().trim().split("\\s+"))
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toList());
        Config.setAimAssistBlacklist(values);
        Config.save();
        Minecraft.getInstance().setScreen(parent);
    }

    @Override
    public void onClose() {
        saveAndClose();
    }
}


