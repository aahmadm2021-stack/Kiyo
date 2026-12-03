package com.onesignal;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.app.k0;
import com.google.android.gms.location.LocationListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.location.LocationCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class OSUtils {
    private static final int HMS_AVAILABLE_SUCCESSFUL;
    private static final String HMS_CORE_SERVICES_PACKAGE;
    public static int MAX_NETWORK_REQUEST_ATTEMPT_COUNT;
    static final int[] NO_RETRY_NETWROK_REQUEST_STATUS_CODES;
    public static final int UNINITIALIZABLE_STATUS;

    static {
        int[] v0 = new int[]{401, 402, 403, 404, 410};
        OSUtils.NO_RETRY_NETWROK_REQUEST_STATUS_CODES = v0;
    }

    OSUtils() {
        super();
    }

    static boolean areNotificationsEnabled(android.content.Context p0) {
        try {
            k0 p0 = k0.d(OneSignal.appContext);
            boolean p0 = p0.a();
        }
        return p0;
        catch (Throwable e) {
            return 1;
        }
    }

    private Integer checkAndroidSupportLibrary(android.content.Context p0) {
        boolean v0 = OSUtils.hasWakefulBroadcastReceiver();
        boolean v1 = OSUtils.hasNotificationManagerCompat();
        if (v0 == 0) {
            if (v1 == 0) {
                OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "Could not find the Android Support Library. Please make sure it has been correctly added to your project.");
                Integer p0 = Integer.valueOf(-3);
                return p0;
            }
        }
        if ("Could not find the Android Support Library. Please make sure it has been correctly added to your project." != 0) {
            if (v1 == 0) {
            } else {
                if (Build$VERSION.SDK_INT >= 26) {
                    int p0 = OSUtils.getTargetSdkVersion(p0);
                    if (p0 >= 26) {
                        boolean p0 = OSUtils.hasJobIntentService();
                        if (p0 == 0) {
                            OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "The included Android Support Library is to old or incomplete. Please update to the 26.0.0 revision or newer.");
                            Integer p0 = Integer.valueOf(-5);
                            return p0;
                        }
                    }
                }
                return 0;
            }
        }
        OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "The included Android Support Library is to old or incomplete. Please update to the 26.0.0 revision or newer.");
        Integer p0 = Integer.valueOf(-5);
        return p0;
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/Object;>;)Ljava/util/Collection<Ljava/lang/String;>;
    static java.util.Collection extractStringsFromCollection(java.util.Collection p0) {
        ArrayList v0 = new ArrayList();
        if (p0 == 0) {
            return v0;
        }
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            if ((v1 instanceof String) == 0) { /* -> :cond_c */ }
            v0.add(((String) v1));
            // loop back -> :goto_c
        }
        return v0;
    }

    static String getManifestMeta(android.content.Context p0, String p1) {
        Bundle p0 = OSUtils.getManifestMetaBundle(p0);
        if (p0 != 0) {
            String p0 = p0.getString(p1);
            return p0;
        }
        return 0;
    }

    static boolean getManifestMetaBoolean(android.content.Context p0, String p1) {
        Bundle p0 = OSUtils.getManifestMetaBundle(p0);
        if (p0 != 0) {
            boolean p0 = p0.getBoolean(p1);
            return p0;
        }
        return 0;
    }

    static android.os.Bundle getManifestMetaBundle(android.content.Context p0) {
        try {
            PackageManager v0 = p0.getPackageManager();
            String p0 = p0.getPackageName();
            ApplicationInfo p0 = v0.getApplicationInfo(p0, 128);
        }
        return p0.metaData;
        catch (PackageManager$NameNotFoundException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Manifest application info not found", e);
            return 0;
        }
    }

    static int getRandomDelay(int p0, int p1) {
        Random v0 = new Random();
        int p1 = v0.nextInt(((p1 + 1) - p0));
        return (p1 + p0);
    }

    static String getResourceString(android.content.Context p0, String p1, String p2) {
        Resources v0 = p0.getResources();
        String p0 = p0.getPackageName();
        int p0 = v0.getIdentifier(p1, "string", p0);
        if (p0 != 0) {
            String p0 = v0.getString(p0);
            return p0;
        }
        return p2;
    }

    static String getRootCauseMessage(Throwable p0) {
        Throwable p0 = OSUtils.getRootCauseThrowable(p0);
        String p0 = p0.getMessage();
        return p0;
    }

    static Throwable getRootCauseThrowable(Throwable p0) {
        Throwable v0 = p0.getCause();
        if (v0 != 0) {
            Throwable v0 = p0.getCause();
            if (v0 != p0) {
                Throwable p0 = p0.getCause();
                // loop back -> :goto_0
            }
        }
        return p0;
    }

    static android.net.Uri getSoundUri(android.content.Context p0, String p1) {
        Resources v0 = p0.getResources();
        String p0 = p0.getPackageName();
        boolean v1 = OSUtils.isValidResourceName(p1);
        if (v1 != 0) {
            int p1 = v0.getIdentifier(p1, "raw", p0);
            if (p1 != 0) {
                StringBuilder v0 = new StringBuilder();
                v0.append("android.resource://");
                v0.append(p0);
                v0.append("/");
                v0.append(p1);
                String p0 = v0.toString();
                Uri p0 = Uri.parse(p0);
                return p0;
            }
        }
        int p1 = v0.getIdentifier("onesignal_default_sound", "raw", p0);
        if (p1 != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("android.resource://");
            v0.append(p0);
            v0.append("/");
            v0.append(p1);
            String p0 = v0.toString();
            Uri p0 = Uri.parse(p0);
            return p0;
        }
        return 0;
    }

    static int getTargetSdkVersion(android.content.Context p0) {
        String v0 = p0.getPackageName();
        PackageManager p0 = p0.getPackageManager();
        try {
            ApplicationInfo p0 = p0.getApplicationInfo(v0, 0);
        }
        return p0.targetSdkVersion;
        catch (PackageManager$NameNotFoundException e) {
            e.printStackTrace();
            return 15;
        }
    }

    static boolean hasAllHMSLibrariesForPushKit() {
        boolean v0 = OSUtils.hasHMSAGConnectLibrary();
        if (v0 != 0) {
            boolean v0 = OSUtils.hasHMSPushKitLibrary();
            if (v0 != 0) {
            } else {
            }
            return 0;
        }
    }

    static boolean hasConfigChangeFlag(android.app.Activity p0, int p1) {
        try {
            PackageManager v1 = p0.getPackageManager();
            ComponentName p0 = p0.getComponentName();
            ActivityInfo p0 = v1.getActivityInfo(p0, 0);
        }
        if ((p0.configChanges & p1) != 0) {
            catch (PackageManager$NameNotFoundException e) {
                e.printStackTrace();
                return 1;
            }
        }
    }

    static boolean hasFCMLibrary() {
        try {
            boolean v0 = OSUtils.opaqueHasClass(FirebaseMessaging.class);
        }
        return v0;
        catch (NoClassDefFoundError e) {
            return 0;
        }
    }

    static boolean hasGMSLocationLibrary() {
        try {
            boolean v0 = OSUtils.opaqueHasClass(LocationListener.class);
        }
        return v0;
        catch (NoClassDefFoundError e) {
            return 0;
        }
    }

    private static boolean hasHMSAGConnectLibrary() {
        try {
            boolean v0 = OSUtils.opaqueHasClass(AGConnectServicesConfig.class);
        }
        return v0;
        catch (NoClassDefFoundError e) {
            return 0;
        }
    }

    private static boolean hasHMSAvailabilityLibrary() {
        try {
            boolean v0 = OSUtils.opaqueHasClass(HuaweiApiAvailability.class);
        }
        return v0;
        catch (NoClassDefFoundError e) {
            return 0;
        }
    }

    static boolean hasHMSLocationLibrary() {
        try {
            boolean v0 = OSUtils.opaqueHasClass(LocationCallback.class);
        }
        return v0;
        catch (NoClassDefFoundError e) {
            return 0;
        }
    }

    private static boolean hasHMSPushKitLibrary() {
        try {
            boolean v0 = OSUtils.opaqueHasClass(HmsInstanceId.class);
        }
        return v0;
        catch (NoClassDefFoundError e) {
            return 0;
        }
    }

    private static boolean hasJobIntentService() {
        return 1;
    }

    private static boolean hasNotificationManagerCompat() {
        return 1;
    }

    private static boolean hasWakefulBroadcastReceiver() {
        return 1;
    }

    static boolean isAndroidDeviceType() {
        OSUtils v0 = new OSUtils();
        int v0 = v0.getDeviceType();
        if (v0 == 1) {
        } else {
        }
        return 0;
    }

    static boolean isFireOSDeviceType() {
        OSUtils v0 = new OSUtils();
        int v0 = v0.getDeviceType();
        if (v0 == 2) {
        } else {
        }
        return 0;
    }

    static boolean isGMSInstalledAndEnabled() {
        boolean v0 = OSUtils.packageInstalledAndEnabled("com.google.android.gms");
        return v0;
    }

    private static boolean isHMSCoreInstalledAndEnabled() {
        HuaweiApiAvailability v0 = HuaweiApiAvailability.getInstance();
        int v0 = v0.isHuaweiMobileServicesAvailable(OneSignal.appContext);
        if (v0 == 0) {
        } else {
        }
        return 0;
    }

    private static boolean isHMSCoreInstalledAndEnabledFallback() {
        boolean v0 = OSUtils.packageInstalledAndEnabled("com.huawei.hwid");
        return v0;
    }

    static boolean isHuaweiDeviceType() {
        OSUtils v0 = new OSUtils();
        int v0 = v0.getDeviceType();
        if (v0 == 13) {
        } else {
        }
        return 0;
    }

    static boolean isRunningOnMainThread() {
        Thread v0 = Thread.currentThread();
        Looper v1 = Looper.getMainLooper();
        Thread v1 = v1.getThread();
        boolean v0 = v0.equals(v1);
        return v0;
    }

    static boolean isStringNotEmpty(String p0) {
        boolean p0 = TextUtils.isEmpty(p0);
        return (p0 ^ 1);
    }

    static boolean isValidEmail(String p0) {
        if (p0 == 0) {
            return 0;
        }
        Pattern v0 = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
        Matcher p0 = v0.matcher(0);
        boolean p0 = p0.matches();
        return p0;
    }

    static boolean isValidResourceName(String p0) {
        if (p0 != 0) {
            boolean p0 = p0.matches("^[0-9]");
            if (p0 == 0) {
            } else {
            }
            return 0;
        }
    }

    static android.os.Bundle jsonStringToBundle(String p0) {
        try {
            JSONObject v0 = new JSONObject(p0);
            Bundle p0 = new Bundle();
            Iterator v1 = v0.keys();
            boolean v2 = v1.hasNext();
            if (v2 != 0) {
                Object v2 = v1.next();
                String v3 = v0.getString(((String) v2));
                p0.putString(((String) v2), v3);
            }
            // loop back -> :goto_e
        }
        return p0;
        catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // Signature: <T:Ljava/lang/Object;>()Ljava/util/Set<TT;>;
    static java.util.Set newConcurrentSet() {
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        Set v0 = Collections.newSetFromMap(v0);
        return v0;
    }

    // Signature: (Lorg/json/JSONArray;)Ljava/util/Set<Ljava/lang/String;>;
    static java.util.Set newStringSetFromJSONArray(org.json.JSONArray p0) {
        HashSet v0 = new HashSet();
        int v2 = p0.length();
        if (0 < v2) {
            String v2 = p0.getString(0);
            v0.add(v2);
            // loop back -> :goto_6
        }
        return v0;
    }

    // Signature: (Ljava/lang/Class<*>;)Z
    @Keep
    private static boolean opaqueHasClass(Class p0) {
        return 1;
    }

    private static void openURLInBrowser(android.net.Uri p0) {
        Intent p0 = OSUtils.openURLInBrowserIntent(p0);
        OneSignal.appContext.startActivity(p0);
    }

    static void openURLInBrowser(String p0) {
        String p0 = p0.trim();
        Uri p0 = Uri.parse(p0);
        OSUtils.openURLInBrowser(p0);
    }

    static android.content.Intent openURLInBrowserIntent(android.net.Uri p0) {
        String v0 = p0.getScheme();
        if (v0 != 0) {
            String v0 = p0.getScheme();
            OSUtils$SchemaType v0 = OSUtils$SchemaType.fromString(v0);
        } else {
        }
        if (0 == 0) {
            String v1 = p0.toString();
            boolean v1 = v1.contains("://");
            if (v1 == 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("http://");
                String p0 = p0.toString();
                v1.append(p0);
                String p0 = v1.toString();
                Uri p0 = Uri.parse(p0);
            }
        }
        int v0 = OSUtils$SchemaType.HTTP.ordinal();
        if (OSUtils$1.$SwitchMap$com$onesignal$OSUtils$SchemaType[v0] != 1) {
            Intent v0 = new Intent("android.intent.action.VIEW", p0);
        } else {
            Intent v0 = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            v0.setData(p0);
        }
        v0.addFlags(268435456);
        return v0;
    }

    private static boolean packageInstalledAndEnabled(String p0) {
        try {
            PackageManager v0 = OneSignal.appContext.getPackageManager();
            PackageInfo p0 = v0.getPackageInfo(p0, 128);
        }
        return p0.applicationInfo.enabled;
        catch (PackageManager$NameNotFoundException e) {
            return 0;
        }
    }

    static long[] parseVibrationPattern(org.json.JSONObject p0) {
        try {
            Object p0 = p0.opt("vib_pt");
            if ((p0 instanceof String) != 0) {
                JSONArray v0 = new JSONArray(((String) p0));
            } else {
            }
            int p0 = ((JSONArray) ((String) p0)).length();
            int v2 = ((JSONArray) ((String) p0)).length();
            if (0 < v2) {
                long v2 = ((JSONArray) ((String) p0)).optLong(0);
                new long[][p0][0] = v2;
            }
            // loop back -> :goto_1c
        }
        return new long[][p0];
        catch (JSONException e) {
            return 0;
        }
    }

    static void runOnMainThreadDelayed(Runnable p0, int p1) {
        Looper v1 = Looper.getMainLooper();
        Handler v0 = new Handler(v1);
        v0.postDelayed(p0, ((long) p1), v2);
    }

    static void runOnMainUIThread(Runnable p0) {
        Looper v0 = Looper.getMainLooper();
        Thread v0 = v0.getThread();
        Thread v1 = Thread.currentThread();
        if (v0 == v1) {
            p0.run();
        } else {
            Looper v1 = Looper.getMainLooper();
            Handler v0 = new Handler(v1);
            v0.post(p0);
        }
    }

    static boolean shouldLogMissingAppIdError(String p0) {
        if (p0 != 0) {
            return 0;
        }
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, "OneSignal was not initialized, ensure to always initialize OneSignal from the onCreate of your Application class.");
        return 1;
    }

    public static boolean shouldRetryNetworkRequest(int p0) {
        if (0 < OSUtils.NO_RETRY_NETWROK_REQUEST_STATUS_CODES.length) {
            if (p0 == OSUtils.NO_RETRY_NETWROK_REQUEST_STATUS_CODES[0]) {
                return 0;
            }
            // loop back -> :goto_5
        }
        return 1;
    }

    static void sleep(int p0) {
        try {
            Thread.sleep(((long) p0), v1);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private boolean supportsADM() {
        try {
            Class.forName("com.amazon.device.messaging.ADM");
        }
        return 1;
        catch (ClassNotFoundException e) {
            return 0;
        }
    }

    private boolean supportsGooglePush() {
        boolean v0 = OSUtils.hasFCMLibrary();
        if (v0 == 0) {
            return 0;
        }
        boolean v0 = OSUtils.isGMSInstalledAndEnabled();
        return v0;
    }

    private boolean supportsHMS() {
        boolean v0 = OSUtils.hasHMSAvailabilityLibrary();
        if (v0 != 0) {
            boolean v0 = OSUtils.hasAllHMSLibrariesForPushKit();
            if (v0 == 0) {
            } else {
                boolean v0 = OSUtils.isHMSCoreInstalledAndEnabled();
                return v0;
            }
        }
        return 0;
    }

    Integer checkForGooglePushLibrary() {
        boolean v0 = OSUtils.hasFCMLibrary();
        if (v0 == 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "The Firebase FCM library is missing! Please make sure to include it in your project.");
            Integer v0 = Integer.valueOf(-4);
            return v0;
        }
        return 0;
    }

    String getCarrierName() {
        try {
            Object v1 = OneSignal.appContext.getSystemService("phone");
            String v1 = ((TelephonyManager) v1).getNetworkOperatorName();
            boolean v2 = "".equals(v1);
        }
        if (v2 != 0) {
        } else {
        }
        return v1;
        catch (Throwable e) {
            e.printStackTrace();
            return v1;
        }
    }

    int getDeviceType() {
        boolean v0 = this.supportsADM();
        if (v0 != 0) {
            return 2;
        }
        boolean v0 = this.supportsGooglePush();
        if (v0 != 0) {
            return 1;
        }
        boolean v0 = this.supportsHMS();
        if (v0 != 0) {
            return 13;
        }
        boolean v0 = OSUtils.isGMSInstalledAndEnabled();
        if (v0 != 0) {
            return 1;
        }
        boolean v0 = OSUtils.isHMSCoreInstalledAndEnabledFallback();
        if (v0 != 0) {
            return 13;
        }
        return 1;
    }

    Integer getNetType() {
        Object v0 = OneSignal.appContext.getSystemService("connectivity");
        NetworkInfo v0 = ((ConnectivityManager) v0).getActiveNetworkInfo();
        if (v0 != 0) {
            int v0 = v0.getType();
            if (v0 != 1) {
                if (v0 == 9) {
                } else {
                    Integer v0 = Integer.valueOf(1);
                    return v0;
                }
            }
            Integer v0 = Integer.valueOf(0);
            return v0;
        }
        return 0;
    }

    int initializationChecker(android.content.Context p0, String p1) {
        int v0 = this.getDeviceType();
        try {
            UUID.fromString(p1);
        }
        boolean v1 = "b2f7f966-d8cc-11e4-bed1-df8f05be55ba".equals(p1);
        if (v1 == 0) {
            boolean p1 = "5eb5a37e-b458-11e3-ac11-000c2940e62c".equals(p1);
            if (p1 != 0) {
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "OneSignal Example AppID detected, please update to your app's id found on OneSignal.com");
            }
            if (v0 == 1) {
                Integer v0 = this.checkForGooglePushLibrary();
                if (v0 != 0) {
                    int p1 = v0.intValue();
                }
            }
            Integer p0 = this.checkAndroidSupportLibrary(p0);
            if (p0 != 0) {
                int p1 = p0.intValue();
            }
            return p1;
            catch (Throwable e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "OneSignal AppId format is invalid.\nExample: 'b2f7f966-d8cc-11e4-bed1-df8f05be55ba'\n", e);
                return -999;
            }
        }
    }

    // === Inner / Anonymous Class: OSUtils$1 ===
    // Source file: SourceFile
    class OSUtils$1 {
        static final int[] $SwitchMap$com$onesignal$OSUtils$SchemaType;

        static {
            OSUtils$SchemaType[] v0 = OSUtils$SchemaType.values();
            OSUtils$1.$SwitchMap$com$onesignal$OSUtils$SchemaType = new int[][v0.length];
            try {
                int v1 = OSUtils$SchemaType.DATA.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = OSUtils$SchemaType.HTTPS.ordinal();
                    OSUtils$1.$SwitchMap$com$onesignal$OSUtils$SchemaType[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = OSUtils$SchemaType.HTTP.ordinal();
                        OSUtils$1.$SwitchMap$com$onesignal$OSUtils$SchemaType[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: OSUtils$SchemaType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OSUtils$SchemaType;>;
    public final enum OSUtils$SchemaType {
        private static final com.onesignal.OSUtils$SchemaType[] $VALUES;
        public static final com.onesignal.OSUtils$SchemaType DATA;
        public static final com.onesignal.OSUtils$SchemaType HTTP;
        public static final com.onesignal.OSUtils$SchemaType HTTPS;
        private final String text;

        static {
            OSUtils$SchemaType v0 = new OSUtils$SchemaType("DATA", 0, "data");
            OSUtils$SchemaType.DATA = v0;
            OSUtils$SchemaType v1 = new OSUtils$SchemaType("HTTPS", 1, "https");
            OSUtils$SchemaType.HTTPS = v1;
            OSUtils$SchemaType v2 = new OSUtils$SchemaType("HTTP", 2, "http");
            OSUtils$SchemaType.HTTP = v2;
            new OSUtils$SchemaType[][3][0] = v0;
            new OSUtils$SchemaType[][3][1] = v1;
            new OSUtils$SchemaType[][3][2] = v2;
            OSUtils$SchemaType.$VALUES = new OSUtils$SchemaType[][3];
        }

        // Signature: (Ljava/lang/String;)V
        private OSUtils$SchemaType(String p0, int p1, String p2) {
            super(p0, p1);
            this.text = p2;
        }

        public static com.onesignal.OSUtils$SchemaType fromString(String p0) {
            OSUtils$SchemaType[] v0 = OSUtils$SchemaType.values();
            if (0 < v0.length) {
                boolean v4 = v0[0].text.equalsIgnoreCase(p0);
                if (v4 != 0) {
                    return v0[0];
                }
                // loop back -> :goto_6
            }
            return 0;
        }

        public static com.onesignal.OSUtils$SchemaType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OSUtils$SchemaType.class, p0);
            return ((OSUtils$SchemaType) p0);
        }

        public static com.onesignal.OSUtils$SchemaType[] values() {
            Object v0 = OSUtils$SchemaType.$VALUES.clone();
            return ((OSUtils$SchemaType[]) v0);
        }

    }
}
