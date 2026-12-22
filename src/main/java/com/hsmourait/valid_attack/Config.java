package com.hsmourait.valid_attack;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("valid_attack.json");
    private static Data data = new Data();

    private Config() {}

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                try (Reader reader = Files.newBufferedReader(FILE)) {
                    Data loaded = GSON.fromJson(reader, Data.class);
                    if (loaded != null) data = loaded;
                }
            }
            normalize();
            save();
        } catch (Exception ignored) {
            data = new Data();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                GSON.toJson(data, writer);
            }
        } catch (Exception ignored) {
            // The defaults remain active if the config cannot be written.
        }
    }

    private static void normalize() {
        if (data.aimAssistBlacklist == null) {
            data.aimAssistBlacklist = new ArrayList<>(List.of("minecraft:villager", "minecraft:iron_golem"));
        }
    }

    public static boolean interceptClick() { return data.interceptClick; }
    public static boolean autoAttackHold() { return data.autoAttackHold; }
    public static boolean requireTarget() { return data.requireTarget; }
    public static boolean aimAssist() { return data.aimAssist; }
    public static List<String> aimAssistBlacklist() { return data.aimAssistBlacklist; }

    public static void setInterceptClick(boolean value) { data.interceptClick = value; }
    public static void setAutoAttackHold(boolean value) { data.autoAttackHold = value; }
    public static void setRequireTarget(boolean value) { data.requireTarget = value; }
    public static void setAimAssist(boolean value) { data.aimAssist = value; }
    public static void setAimAssistBlacklist(List<String> value) {
        data.aimAssistBlacklist = new ArrayList<>(value);
    }

    private static final class Data {
        boolean interceptClick = true;
        boolean autoAttackHold = true;
        boolean requireTarget = false;
        boolean aimAssist = false;
        List<String> aimAssistBlacklist = new ArrayList<>(List.of("minecraft:villager", "minecraft:iron_golem"));
    }
}

