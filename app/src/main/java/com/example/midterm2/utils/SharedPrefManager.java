package com.example.midterm2.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {
    private static final String PREF = "app_settings";
    private static final String KEY_DARK = "dark_mode";
    private static final String KEY_FONT = "font_size_sp";

    public static void setDarkMode(Context ctx, boolean enabled) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_DARK, enabled).apply();
    }

    public static boolean isDarkMode(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_DARK, false);
    }

    public static void setFontSizeSp(Context ctx, int sp) {
        SharedPreferences spf = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        spf.edit().putInt(KEY_FONT, sp).apply();
    }

    public static int getFontSizeSp(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(KEY_FONT, 16);
    }
}