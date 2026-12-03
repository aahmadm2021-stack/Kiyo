package com.onesignal.language;

import java.util.Locale;

// Source file: SourceFile
public class LanguageProviderDevice implements com.onesignal.language.LanguageProvider {
    private static final String CHINESE;
    private static final String HEBREW_CORRECTED;
    private static final String HEBREW_INCORRECT;
    private static final String INDONESIAN_CORRECTED;
    private static final String INDONESIAN_INCORRECT;
    private static final String YIDDISH_CORRECTED;
    private static final String YIDDISH_INCORRECT;

    public LanguageProviderDevice() {
        super();
    }

    public String getLanguage() {
        Locale v0 = Locale.getDefault();
        String v0 = v0.getLanguage();
        v0.hashCode();
        int v1 = v0.hashCode();
        switch (v1) {
            case 3365: /* branch -> @0x35 */ break;
            case 3374: /* branch -> @0x2a */ break;
            case 3391: /* branch -> @0x1f */ break;
            case 3886: /* branch -> @0x14 */ break;
        }
        boolean v1 = v0.equals("zh");
        if (v1 == 0) {
        } else {
            boolean v1 = v0.equals("ji");
            if (v1 == 0) {
            } else {
                boolean v1 = v0.equals("iw");
                if (v1 == 0) {
                } else {
                    boolean v1 = v0.equals("in");
                    if (v1 == 0) {
                    } else {
                    }
                }
            }
        }
        switch (0) {
            case 0: /* branch -> @0x66 */ break;
            case 1: /* branch -> @0x63 */ break;
            case 2: /* branch -> @0x60 */ break;
            case 3: /* branch -> @0x43 */ break;
        }
        return v0;
        StringBuilder v1 = new StringBuilder();
        v1.append(v0);
        v1.append("-");
        Locale v0 = Locale.getDefault();
        String v0 = v0.getCountry();
        v1.append(v0);
        String v0 = v1.toString();
        return v0;
        return "yi";
        return "he";
        return "id";
    }

}