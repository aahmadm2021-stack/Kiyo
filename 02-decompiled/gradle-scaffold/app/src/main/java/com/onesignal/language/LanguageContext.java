package com.onesignal.language;

import com.onesignal.OSSharedPreferences;

// Source file: SourceFile
public class LanguageContext {
    private static com.onesignal.language.LanguageContext instance;
    private com.onesignal.language.LanguageProvider strategy;

    static {
        return;
    }

    public LanguageContext(com.onesignal.OSSharedPreferences p0) {
        super();
        LanguageContext.instance = this;
        String v0 = p0.getPreferencesName();
        String v0 = p0.getString(v0, "PREFS_OS_LANGUAGE", 0);
        if (v0 != 0) {
            LanguageProviderAppDefined v0 = new LanguageProviderAppDefined(p0);
            this.strategy = v0;
        } else {
            LanguageProviderDevice p0 = new LanguageProviderDevice();
            this.strategy = p0;
        }
    }

    public static com.onesignal.language.LanguageContext getInstance() {
        return LanguageContext.instance;
    }

    public String getLanguage() {
        String v0 = this.strategy.getLanguage();
        return v0;
    }

    public void setStrategy(com.onesignal.language.LanguageProvider p0) {
        this.strategy = p0;
    }

}