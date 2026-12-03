package com.onesignal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Source file: SourceFile
class LocationController {
    static final long BACKGROUND_UPDATE_TIME_MS;
    static final long FOREGROUND_UPDATE_TIME_MS;
    private static final long TIME_BACKGROUND_SEC;
    private static final long TIME_FOREGROUND_SEC;
    static android.content.Context classContext;
    static Thread fallbackFailThread;
    static android.location.Location lastLocation;
    private static boolean locationCoarse;
    private static com.onesignal.LocationController$LocationHandlerThread locationHandlerThread;
    private static java.util.concurrent.ConcurrentHashMap locationHandlers;
    private static final java.util.List promptHandlers;
    static String requestPermission;
    static final Object syncLock;

    static {
        ArrayList v0 = new ArrayList();
        LocationController.promptHandlers = v0;
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        LocationController.locationHandlers = v0;
        LocationController$1 v0 = new LocationController$1();
        LocationController.syncLock = v0;
    }

    LocationController() {
        super();
    }

    private static void addPromptHandlerIfAvailable(com.onesignal.LocationController$LocationHandler p0) {
        if ((p0 instanceof LocationController$LocationPromptCompletionHandler) != 0) {
            synchronized (LocationController.promptHandlers) {
                try {
                    LocationController.promptHandlers.add(((LocationController$LocationPromptCompletionHandler) p0));
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
    }

    private static void backgroundLocationPermissionLogic(android.content.Context p0, boolean p1, boolean p2) {
        try {
            PackageManager v1 = p0.getPackageManager();
            String p0 = p0.getPackageName();
            PackageInfo p0 = v1.getPackageInfo(p0, 4096);
            List p0 = Arrays.asList(p0.requestedPermissions);
            boolean p0 = p0.contains("android.permission.ACCESS_BACKGROUND_LOCATION");
            if (p0 != 0) {
                LocationController.requestPermission = "android.permission.ACCESS_BACKGROUND_LOCATION";
            }
            if (LocationController.requestPermission != 0) {
                if (p1 != 0) {
                    LocationPermissionController.INSTANCE.prompt(p2, LocationController.requestPermission);
                } else {
                    LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.PERMISSION_GRANTED);
                    LocationController.startGetLocation();
                }
                catch (PackageManager$NameNotFoundException e) {
                    LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.ERROR);
                    e.printStackTrace();
                }
            }
        }
    }

    private static void fireComplete(com.onesignal.LocationController$LocationPoint p0) {
        HashMap v0 = new HashMap();
        synchronized (LocationController.class) {
            try {
                v0.putAll(LocationController.locationHandlers);
                LocationController.locationHandlers.clear();
            }
        }
        Set v1 = v0.keySet();
        Iterator v1 = v1.iterator();
        boolean v3 = v1.hasNext();
        if (v3 != 0) {
            Object v3 = v1.next();
            Object v3 = v0.get(((LocationController$PermissionType) v3));
            ((LocationController$LocationHandler) v3).onComplete(p0);
            // loop back -> :goto_1d
        }
        if (LocationController.fallbackFailThread != 0) {
            Thread p0 = Thread.currentThread();
            boolean p0 = p0.equals(LocationController.fallbackFailThread);
            if (p0 == 0) {
                LocationController.fallbackFailThread.interrupt();
            }
        }
        if (LocationController.fallbackFailThread == LocationController.fallbackFailThread) {
            synchronized (LocationController.class) {
                try {
                    if (LocationController.fallbackFailThread == LocationController.fallbackFailThread) {
                        LocationController.fallbackFailThread = 0;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        OSTime p0 = OneSignal.getTime();
        long v0 = p0.getCurrentTimeMillis();
        LocationController.setLastLocationTime(v0, v1);
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    protected static void fireCompleteForLocation(android.location.Location p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("LocationController fireCompleteForLocation with location: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        LocationController$LocationPoint v0 = new LocationController$LocationPoint();
        float v1 = p0.getAccuracy();
        Float v1 = Float.valueOf(v1);
        v0.accuracy = v1;
        boolean v1 = OneSignal.isInForeground();
        Boolean v1 = Boolean.valueOf((v1 ^ 1));
        v0.bg = v1;
        Integer v1 = Integer.valueOf((LocationController.locationCoarse ^ 1));
        v0.type = v1;
        long v1 = p0.getTime();
        Long v1 = Long.valueOf(v1, "LocationController fireCompleteForLocation with location: ");
        v0.timeStamp = v1;
        if (LocationController.locationCoarse != 0) {
            double v2 = p0.getLatitude();
            BigDecimal v1 = new BigDecimal(v2, v3);
            BigDecimal v1 = v1.setScale(7, RoundingMode.HALF_UP);
            double v1 = v1.doubleValue();
            Double v1 = Double.valueOf(v1, RoundingMode.HALF_UP);
            v0.lat = v1;
            double v4 = p0.getLongitude();
            BigDecimal v1 = new BigDecimal(v4, v5);
            BigDecimal p0 = v1.setScale(7, RoundingMode.HALF_UP);
            double v1 = p0.doubleValue();
            Double p0 = Double.valueOf(v1, RoundingMode.HALF_UP);
            v0.log = p0;
        } else {
            double v1 = p0.getLatitude();
            Double v1 = Double.valueOf(v1, RoundingMode.HALF_UP);
            v0.lat = v1;
            double v1 = p0.getLongitude();
            Double p0 = Double.valueOf(v1, RoundingMode.HALF_UP);
            v0.log = p0;
        }
        LocationController.fireComplete(v0);
        LocationController.scheduleUpdate(LocationController.classContext);
    }

    static void fireFailedComplete() {
        synchronized (LocationController.syncLock) {
            try {
                boolean v1 = LocationController.isGooglePlayServicesAvailable();
                if (v1 != 0) {
                    GMSLocationController.fireFailedComplete();
                } else {
                    boolean v1 = LocationController.isHMSAvailable();
                    if (v1 != 0) {
                        HMSLocationController.fireFailedComplete();
                    }
                }
            }
        }
        LocationController.fireComplete(0);
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    private static long getLastLocationTime() {
        long v0 = OneSignalPrefs.getLong(OneSignalPrefs.PREFS_ONESIGNAL, "OS_LAST_LOCATION_TIME", -600000, v3);
        return v0;
    }

    static void getLocation(android.content.Context p0, boolean p1, boolean p2, com.onesignal.LocationController$LocationHandler p3) {
        LocationController.addPromptHandlerIfAvailable(p3);
        LocationController.classContext = p0;
        LocationController$PermissionType v1 = p3.getType();
        LocationController.locationHandlers.put(v1, p3);
        boolean p3 = OneSignal.isLocationShared();
        if (p3 == 0) {
            LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.ERROR);
            LocationController.fireFailedComplete();
            return;
        }
        int v0 = AndroidSupportV4Compat$ContextCompat.checkSelfPermission(OneSignal$PromptActionResult.ERROR, "android.permission.ACCESS_FINE_LOCATION");
        if (v0 == -1) {
            int v3 = AndroidSupportV4Compat$ContextCompat.checkSelfPermission(OneSignal$PromptActionResult.ERROR, "android.permission.ACCESS_COARSE_LOCATION");
            LocationController.locationCoarse = 1;
        } else {
        }
        if (Build$VERSION.SDK_INT >= 29) {
            int v2 = AndroidSupportV4Compat$ContextCompat.checkSelfPermission(OneSignal$PromptActionResult.ERROR, "android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        if (v0 != 0) {
            try {
                PackageManager v0 = OneSignal$PromptActionResult.ERROR.getPackageManager();
                String p0 = OneSignal$PromptActionResult.ERROR.getPackageName();
                PackageInfo p0 = v0.getPackageInfo(p0, 4096);
                List p0 = Arrays.asList(p0.requestedPermissions);
                boolean v2 = p0.contains("android.permission.ACCESS_FINE_LOCATION");
                if (v2 != 0) {
                    LocationController.requestPermission = "android.permission.ACCESS_FINE_LOCATION";
                } else {
                    boolean p3 = p0.contains("android.permission.ACCESS_COARSE_LOCATION");
                    if (p3 != 0) {
                        if (-1 != 0) {
                            LocationController.requestPermission = "android.permission.ACCESS_COARSE_LOCATION";
                        } else {
                            if (Build$VERSION.SDK_INT >= 29) {
                                boolean p0 = p0.contains("android.permission.ACCESS_BACKGROUND_LOCATION");
                                if (p0 != 0) {
                                LocationController.requestPermission = "android.permission.ACCESS_BACKGROUND_LOCATION";
                                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.INFO, "Location permissions not added on AndroidManifest file");
                                }
                            }
                        }
                        if (LocationController.requestPermission != 0) {
                            if (p1 != 0) {
                                LocationPermissionController.INSTANCE.prompt(p2, LocationController.requestPermission);
                            } else {
                                if (-1 == 0) {
                                LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.PERMISSION_GRANTED);
                                LocationController.startGetLocation();
                                } else {
                                LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.LOCATION_PERMISSIONS_MISSING_MANIFEST);
                                LocationController.fireFailedComplete();
                                }
                                catch (PackageManager$NameNotFoundException e) {
                                LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.ERROR);
                                e.printStackTrace();
                                if (Build$VERSION.SDK_INT >= 29) {
                                if (v2 == 0) { /* -> :cond_af */ }
                                LocationController.backgroundLocationPermissionLogic(e, p1, OneSignal$PromptActionResult.ERROR);
                                } else {
                                LocationController.sendAndClearPromptHandlers(p1, OneSignal$PromptActionResult.PERMISSION_GRANTED);
                                LocationController.startGetLocation();
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static com.onesignal.LocationController$LocationHandlerThread getLocationHandlerThread() {
        if (LocationController.locationHandlerThread == 0) {
            synchronized (LocationController.syncLock) {
                try {
                    if (LocationController.locationHandlerThread == 0) {
                        LocationController$LocationHandlerThread v1 = new LocationController$LocationHandlerThread();
                        LocationController.locationHandlerThread = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return LocationController.locationHandlerThread;
    }

    private static boolean hasLocationPermission(android.content.Context p0) {
        int v0 = AndroidSupportV4Compat$ContextCompat.checkSelfPermission(p0, "android.permission.ACCESS_FINE_LOCATION");
        if (v0 != 0) {
            int p0 = AndroidSupportV4Compat$ContextCompat.checkSelfPermission(p0, "android.permission.ACCESS_COARSE_LOCATION");
            if (p0 == 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    static boolean isGooglePlayServicesAvailable() {
        boolean v0 = OSUtils.isAndroidDeviceType();
        if (v0 != 0) {
            boolean v0 = OSUtils.hasGMSLocationLibrary();
            if (v0 != 0) {
            } else {
            }
            return 0;
        }
    }

    static boolean isHMSAvailable() {
        boolean v0 = OSUtils.isHuaweiDeviceType();
        if (v0 != 0) {
            boolean v0 = OSUtils.hasHMSLocationLibrary();
            if (v0 != 0) {
            } else {
            }
            return 0;
        }
    }

    static void onFocusChange() {
        synchronized (LocationController.syncLock) {
            try {
                boolean v1 = LocationController.isGooglePlayServicesAvailable();
                if (v1 != 0) {
                    GMSLocationController.onFocusChange();
                    return;
                }
                boolean v1 = LocationController.isHMSAvailable();
                if (v1 != 0) {
                    HMSLocationController.onFocusChange();
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    static boolean scheduleUpdate(android.content.Context p0) {
        boolean v0 = LocationController.hasLocationPermission(p0);
        if (v0 == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "LocationController scheduleUpdate not possible, location permission not enabled");
            return 0;
        }
        boolean v0 = OneSignal.isLocationShared();
        if (v0 == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "LocationController scheduleUpdate not possible, location shared not enabled");
            return 0;
        }
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        long v2 = LocationController.getLastLocationTime();
        boolean v2 = OneSignal.isInForeground();
        if (v2 != 0) {
        } else {
        }
        StringBuilder v5 = new StringBuilder();
        v5.append("LocationController scheduleUpdate lastTime: ");
        v5.append((v0 - v2), 0);
        v5.append(" minTime: ");
        v5.append((600 * 1000), v3);
        String v5 = v5.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v5);
        OSSyncService v0 = OSSyncService.getInstance();
        v0.scheduleLocationUpdateTask(OneSignal$LOG_LEVEL.DEBUG, ((600 * 1000) - (v0 - v2)), v3);
        return 1;
    }

    static void sendAndClearPromptHandlers(boolean p0, com.onesignal.OneSignal$PromptActionResult p1) {
        if (p0 == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "LocationController sendAndClearPromptHandlers from non prompt flow");
            return;
        }
        synchronized (LocationController.promptHandlers) {
            try {
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "LocationController calling prompt handlers");
                Iterator v0 = LocationController.promptHandlers.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    ((LocationController$LocationPromptCompletionHandler) v1).onAnswered("LocationController sendAndClearPromptHandlers from non prompt flow");
                    // loop back -> :goto_18
                }
                LocationController.promptHandlers.clear();
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private static void setLastLocationTime(long p0) {
        OneSignalPrefs.saveLong(OneSignalPrefs.PREFS_ONESIGNAL, "OS_LAST_LOCATION_TIME", p0, p1);
    }

    static void startGetLocation() {
        StringBuilder v1 = new StringBuilder();
        v1.append("LocationController startGetLocation with lastLocation: ");
        v1.append(LocationController.lastLocation);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        try {
            boolean v0 = LocationController.isGooglePlayServicesAvailable();
            if (v0 != 0) {
                GMSLocationController.startGetLocation();
            } else {
                boolean v0 = LocationController.isHMSAvailable();
                if (v0 != 0) {
                    HMSLocationController.startGetLocation();
                } else {
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "LocationController startGetLocation not possible, no location dependency found");
                    LocationController.fireFailedComplete();
                }
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "Location permission exists but there was an error initializing: ", e);
                    LocationController.fireFailedComplete();
                }
            }
        }
    }

    // === Inner / Anonymous Class: LocationController$1 ===
    // Source file: SourceFile
    class LocationController$1 {
        LocationController$1() {
            super();
        }

    }

    // === Inner / Anonymous Class: LocationController$LocationHandler ===
    // Source file: SourceFile
    abstract interface LocationController$LocationHandler {
        public abstract com.onesignal.LocationController$PermissionType getType();

        public abstract void onComplete(com.onesignal.LocationController$LocationPoint p0);

    }

    // === Inner / Anonymous Class: LocationController$LocationHandlerThread ===
    // Source file: SourceFile
    public class LocationController$LocationHandlerThread extends android.os.HandlerThread {
        android.os.Handler mHandler;

        LocationController$LocationHandlerThread() {
            super("OSH_LocationHandlerThread");
            this.start();
            Looper v1 = this.getLooper();
            Handler v0 = new Handler(v1);
            this.mHandler = v0;
        }

    }

    // === Inner / Anonymous Class: LocationController$LocationPoint ===
    // Source file: SourceFile
    class LocationController$LocationPoint {
        Float accuracy;
        Boolean bg;
        Double lat;
        Double log;
        Long timeStamp;
        Integer type;

        LocationController$LocationPoint() {
            super();
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            v0.append("LocationPoint{lat=");
            v0.append(this.lat);
            v0.append(", log=");
            v0.append(this.log);
            v0.append(", accuracy=");
            v0.append(this.accuracy);
            v0.append(", type=");
            v0.append(this.type);
            v0.append(", bg=");
            v0.append(this.bg);
            v0.append(", timeStamp=");
            v0.append(this.timeStamp);
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: LocationController$LocationPromptCompletionHandler ===
    // Source file: SourceFile
    abstract class LocationController$LocationPromptCompletionHandler implements com.onesignal.LocationController$LocationHandler {
        LocationController$LocationPromptCompletionHandler() {
            super();
        }

        void onAnswered(com.onesignal.OneSignal$PromptActionResult p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: LocationController$PermissionType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/LocationController$PermissionType;>;
    final enum LocationController$PermissionType {
        private static final com.onesignal.LocationController$PermissionType[] $VALUES;
        public static final com.onesignal.LocationController$PermissionType PROMPT_LOCATION;
        public static final com.onesignal.LocationController$PermissionType STARTUP;
        public static final com.onesignal.LocationController$PermissionType SYNC_SERVICE;

        static {
            LocationController$PermissionType v0 = new LocationController$PermissionType("STARTUP", 0);
            LocationController$PermissionType.STARTUP = v0;
            LocationController$PermissionType v1 = new LocationController$PermissionType("PROMPT_LOCATION", 1);
            LocationController$PermissionType.PROMPT_LOCATION = v1;
            LocationController$PermissionType v3 = new LocationController$PermissionType("SYNC_SERVICE", 2);
            LocationController$PermissionType.SYNC_SERVICE = v3;
            new LocationController$PermissionType[][3][0] = v0;
            new LocationController$PermissionType[][3][1] = v1;
            new LocationController$PermissionType[][3][2] = v3;
            LocationController$PermissionType.$VALUES = new LocationController$PermissionType[][3];
        }

        // Signature: ()V
        private LocationController$PermissionType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.LocationController$PermissionType valueOf(String p0) {
            Enum p0 = Enum.valueOf(LocationController$PermissionType.class, p0);
            return ((LocationController$PermissionType) p0);
        }

        public static com.onesignal.LocationController$PermissionType[] values() {
            Object v0 = LocationController$PermissionType.$VALUES.clone();
            return ((LocationController$PermissionType[]) v0);
        }

    }
}
