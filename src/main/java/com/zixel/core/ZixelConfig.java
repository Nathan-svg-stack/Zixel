package com.zixel.core;


import io.github.cdimascio.dotenv.Dotenv;

public class ZixelConfig {
    private static final Dotenv ENV = Dotenv.load();
    public static String getDbUser() {
        return ENV.get("ZIXEL_DB_USER");
    }

    public static String getDbPassword() {
        return ENV.get("ZIXEL_DB_PASSWORD");
    }

    public static String getAiApiKey() {
        return ENV.get("ZIXEL_AI_API_KEY");
    }
}
