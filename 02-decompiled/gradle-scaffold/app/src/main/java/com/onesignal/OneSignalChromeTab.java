package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.f;
import androidx.browser.customtabs.g;

// Source file: SourceFile
class OneSignalChromeTab {
    OneSignalChromeTab() {
        super();
    }

    private static boolean hasChromeTabLibrary() {
        return 1;
    }

    protected static boolean open(String p0, boolean p1) {
        boolean v0 = OneSignalChromeTab.hasChromeTabLibrary();
        if (v0 == 0) {
            return 0;
        }
        OneSignalChromeTab$OneSignalCustomTabsServiceConnection v0 = new OneSignalChromeTab$OneSignalCustomTabsServiceConnection(0, p1);
        boolean p0 = c.a(OneSignal.appContext, "com.android.chrome", v0);
        return p0;
    }

    // === Inner / Anonymous Class: OneSignalChromeTab$OneSignalCustomTabsServiceConnection ===
    // Source file: SourceFile
    class OneSignalChromeTab$OneSignalCustomTabsServiceConnection extends androidx.browser.customtabs.f {
        private boolean openActivity;
        private String url;

        OneSignalChromeTab$OneSignalCustomTabsServiceConnection(String p0, boolean p1) {
            super();
            this.url = p0;
            this.openActivity = p1;
        }

        public void onCustomTabsServiceConnected(android.content.ComponentName p0, androidx.browser.customtabs.c p1) {
            p1.f(0, v1);
            g p1 = p1.d(0);
            if (p1 == 0) {
                return;
            }
            Uri v0 = Uri.parse(this.url);
            p1.f(v0, 0, 0);
            if (this.openActivity != 0) {
                d$a p0 = new d$a(p1);
                d p0 = p0.a();
                p0.a.setData(v0);
                p0.a.addFlags(268435456);
                OneSignal.appContext.startActivity(p0.a, p0.b);
            }
        }

        public void onServiceDisconnected(android.content.ComponentName p0) {
            return;
        }

    }
}
