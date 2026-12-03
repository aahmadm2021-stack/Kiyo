package com.onesignal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Process;
import androidx.core.app.b;

// Source file: SourceFile
class AndroidSupportV4Compat {
    AndroidSupportV4Compat() {
        super();
    }

    // === Inner / Anonymous Class: AndroidSupportV4Compat$ActivityCompat ===
    // Source file: SourceFile
    class AndroidSupportV4Compat$ActivityCompat {
        AndroidSupportV4Compat$ActivityCompat() {
            super();
        }

        static void requestPermissions(android.app.Activity p0, String[] p1, int p2) {
            AndroidSupportV4Compat$ActivityCompatApi23.requestPermissions(p0, p1, p2);
        }

        static boolean shouldShowRequestPermissionRationale(android.app.Activity p0, String p1) {
            boolean p0 = AndroidSupportV4Compat$ActivityCompatApi23.shouldShowRequestPermissionRationale(p0, p1);
            return p0;
        }

    }

    // === Inner / Anonymous Class: AndroidSupportV4Compat$ActivityCompatApi23 ===
    // Source file: SourceFile
    @TargetApi(23)
    class AndroidSupportV4Compat$ActivityCompatApi23 {
        AndroidSupportV4Compat$ActivityCompatApi23() {
            super();
        }

        static void requestPermissions(android.app.Activity p0, String[] p1, int p2) {
            if ((p0 instanceof AndroidSupportV4Compat$RequestPermissionsRequestCodeValidator) != 0) {
                ((AndroidSupportV4Compat$RequestPermissionsRequestCodeValidator) p0).validateRequestPermissionsRequestCode(p2);
            }
            p0.requestPermissions(p1, p2);
        }

        static boolean shouldShowRequestPermissionRationale(android.app.Activity p0, String p1) {
            boolean p0 = b.k(p0, p1);
            return p0;
        }

    }

    // === Inner / Anonymous Class: AndroidSupportV4Compat$ContextCompat ===
    // Source file: SourceFile
    class AndroidSupportV4Compat$ContextCompat {
        AndroidSupportV4Compat$ContextCompat() {
            super();
        }

        static int checkSelfPermission(android.content.Context p0, String p1) {
            try {
                int v0 = Process.myPid();
                int v1 = Process.myUid();
                int p0 = p0.checkPermission(p1, v0, v1);
            }
            return p0;
            catch (Throwable e) {
                return -1;
            }
        }

        static int getColor(android.content.Context p0, int p1) {
            int p0 = p0.getColor(p1);
            return p0;
        }

    }

    // === Inner / Anonymous Class: AndroidSupportV4Compat$RequestPermissionsRequestCodeValidator ===
    // Source file: SourceFile
    abstract interface AndroidSupportV4Compat$RequestPermissionsRequestCodeValidator {
        public abstract void validateRequestPermissionsRequestCode(int p0);

    }
}
