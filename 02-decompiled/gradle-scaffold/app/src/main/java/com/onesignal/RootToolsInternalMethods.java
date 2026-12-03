package com.onesignal;

import java.io.File;

// Source file: SourceFile
class RootToolsInternalMethods {
    RootToolsInternalMethods() {
        super();
    }

    static boolean isRooted() {
        String[] v0 = new String[]{"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        if (0 < 8) {
            try {
                StringBuilder v5 = new StringBuilder();
                v5.append(v0[0]);
                v5.append("su");
                String v3 = v5.toString();
                File v4 = new File(v3);
                boolean v3 = v4.exists();
            }
            if (v3 != 0) {
                return 1;
            }
            // loop back -> :goto_16
        }
        catch (Throwable e) {
            return 0;
        }
    }

}