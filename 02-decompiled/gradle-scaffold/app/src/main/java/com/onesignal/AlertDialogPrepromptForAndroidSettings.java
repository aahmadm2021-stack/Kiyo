package com.onesignal;

import android.app.AlertDialog;
import android.content.Context;
import java.util.Arrays;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class AlertDialogPrepromptForAndroidSettings {
    public static final com.onesignal.AlertDialogPrepromptForAndroidSettings INSTANCE;

    static {
        AlertDialogPrepromptForAndroidSettings v0 = new AlertDialogPrepromptForAndroidSettings();
        AlertDialogPrepromptForAndroidSettings.INSTANCE = v0;
    }

    private AlertDialogPrepromptForAndroidSettings() {
        super();
    }

    public final void show(android.app.Activity p0, String p1, String p2, com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback p3) {
        t.f(p0, "activity");
        t.f(p1, "titlePrefix");
        t.f(p2, "previouslyDeniedPostfix");
        t.f(p3, "callback");
        String v0 = p0.getString(R$string.permission_not_available_title);
        t.e(v0, "activity.getString(R.str…sion_not_available_title)");
        new Object[][1][0] = p1;
        Object[] p1 = Arrays.copyOf(new Object[][1], 1);
        String p1 = String.format(v0, p1);
        t.e(p1, "java.lang.String.format(this, *args)");
        String v2 = p0.getString(R$string.permission_not_available_message);
        t.e(v2, "activity.getString(R.str…on_not_available_message)");
        new Object[][1][0] = p2;
        Object[] p2 = Arrays.copyOf(new Object[][1], 1);
        String p2 = String.format(v2, p2);
        t.e(p2, "java.lang.String.format(this, *args)");
        AlertDialog$Builder v0 = new AlertDialog$Builder(p0);
        AlertDialog$Builder p0 = v0.setTitle(p1);
        AlertDialog$Builder p0 = p0.setMessage(p2);
        AlertDialogPrepromptForAndroidSettings$show$1 p2 = new AlertDialogPrepromptForAndroidSettings$show$1(p3);
        AlertDialog$Builder p0 = p0.setPositiveButton(R$string.permission_not_available_open_settings_option, p2);
        AlertDialogPrepromptForAndroidSettings$show$2 p1 = new AlertDialogPrepromptForAndroidSettings$show$2(p3);
        AlertDialog$Builder p0 = p0.setNegativeButton(17039369, p1);
        p0.show();
    }

    // === Inner / Anonymous Class: AlertDialogPrepromptForAndroidSettings$Callback ===
    // Source file: SourceFile
    public abstract interface AlertDialogPrepromptForAndroidSettings$Callback {
        public abstract void onAccept();

        public abstract void onDecline();

    }

    // === Inner / Anonymous Class: AlertDialogPrepromptForAndroidSettings$show$1 ===
    // Source file: SourceFile
    final class AlertDialogPrepromptForAndroidSettings$show$1 implements android.content.DialogInterface$OnClickListener {
        final com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback $callback;

        AlertDialogPrepromptForAndroidSettings$show$1(com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback p0) {
            this.$callback = p0;
            super();
        }

        public final void onClick(android.content.DialogInterface p0, int p1) {
            this.$callback.onAccept();
        }

    }

    // === Inner / Anonymous Class: AlertDialogPrepromptForAndroidSettings$show$2 ===
    // Source file: SourceFile
    final class AlertDialogPrepromptForAndroidSettings$show$2 implements android.content.DialogInterface$OnClickListener {
        final com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback $callback;

        AlertDialogPrepromptForAndroidSettings$show$2(com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback p0) {
            this.$callback = p0;
            super();
        }

        public final void onClick(android.content.DialogInterface p0, int p1) {
            this.$callback.onDecline();
        }

    }
}
