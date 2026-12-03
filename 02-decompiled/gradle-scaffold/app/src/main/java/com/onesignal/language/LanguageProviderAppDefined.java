package com.onesignal.language;

import com.onesignal.OSSharedPreferences;

// Source file: SourceFile
public class LanguageProviderAppDefined implements com.onesignal.language.LanguageProvider {
    private static final String DEFAULT_LANGUAGE;
    public static final String PREFS_OS_LANGUAGE;
    private final com.onesignal.OSSharedPreferences preferences;

    public LanguageProviderAppDefined(com.onesignal.OSSharedPreferences p0) {
        super();
        this.preferences = p0;
    }

    public String getLanguage() {
        String v1 = this.preferences.getPreferencesName();
        String v0 = this.preferences.getString(v1, "PREFS_OS_LANGUAGE", "en");
        return v0;
    }

    public void setLanguage(String p0) {
        String v1 = this.preferences.getPreferencesName();
        this.preferences.saveString(v1, "PREFS_OS_LANGUAGE", p0);
    }

}