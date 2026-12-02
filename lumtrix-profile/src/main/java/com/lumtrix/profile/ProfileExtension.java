package com.lumtrix.profile;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Local profile extension storage for the LUMTRIX PROFILE Telegram-client fork.
 *
 * This module stores presentation preferences only. It does not authenticate with
 * Telegram, alter Telegram account data, or prove ownership of collectibles.
 */
public final class ProfileExtension {
    private static final String PREFS = "lumtrix_profile_extension";
    private static final String DISPLAY_NAME = "display_name";
    private static final String BIO = "bio";
    private static final String ACCENT = "accent";
    private static final String BADGE = "profile_badge";
    private static final String COLLECTION_NOTE = "collection_note";

    private final SharedPreferences preferences;

    public ProfileExtension(Context context) {
        if (context == null) throw new IllegalArgumentException("context is required");
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void setDisplayName(String value) {
        preferences.edit().putString(DISPLAY_NAME, safe(value, 64)).apply();
    }

    public String getDisplayName() {
        return preferences.getString(DISPLAY_NAME, "");
    }

    public void setBio(String value) {
        preferences.edit().putString(BIO, safe(value, 160)).apply();
    }

    public String getBio() {
        return preferences.getString(BIO, "");
    }

    public void setAccentColor(int argb) {
        preferences.edit().putInt(ACCENT, argb).apply();
    }

    public int getAccentColor(int fallbackArgb) {
        return preferences.getInt(ACCENT, fallbackArgb);
    }

    public void setProfileBadge(String value) {
        preferences.edit().putString(BADGE, safe(value, 32)).apply();
    }

    public String getProfileBadge() {
        return preferences.getString(BADGE, "");
    }

    /** User-authored local note; never display this as verified blockchain ownership. */
    public void setCollectionNote(String value) {
        preferences.edit().putString(COLLECTION_NOTE, safe(value, 1000)).apply();
    }

    public String getCollectionNote() {
        return preferences.getString(COLLECTION_NOTE, "");
    }

    public void clear() {
        preferences.edit().clear().apply();
    }

    private static String safe(String value, int maxLength) {
        if (value == null) return "";
        String trimmed = value.trim();
        return trimmed.length() <= maxLength ? trimmed : trimmed.substring(0, maxLength);
    }
}
