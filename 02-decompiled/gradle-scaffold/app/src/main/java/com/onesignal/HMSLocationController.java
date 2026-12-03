package com.onesignal;

import android.location.Location;
import android.os.HandlerThread;
import android.os.Looper;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.location.LocationResult;
import com.huawei.hms.location.LocationServices;

// Source file: SourceFile
class HMSLocationController extends com.onesignal.LocationController {
    private static com.huawei.hms.location.FusedLocationProviderClient hmsFusedLocationClient;
    static com.onesignal.HMSLocationController$LocationUpdateListener locationUpdateListener;

    HMSLocationController() {
        super();
    }

    static com.huawei.hms.location.FusedLocationProviderClient access$000() {
        return HMSLocationController.hmsFusedLocationClient;
    }

    static void fireFailedComplete() {
        synchronized (LocationController.syncLock) {
            try {
                HMSLocationController.hmsFusedLocationClient = 0;
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private static void initHuaweiLocation() {
        synchronized (LocationController.syncLock) {
            try {
            }
            if (HMSLocationController.hmsFusedLocationClient == 0) {
                try {
                    FusedLocationProviderClient v1 = LocationServices.getFusedLocationProviderClient(LocationController.classContext);
                    HMSLocationController.hmsFusedLocationClient = v1;
                }
                catch (Exception e) {
                    try {
                        StringBuilder v3 = new StringBuilder();
                        v3.append("Huawei LocationServices getFusedLocationProviderClient failed! ");
                        v3.append(e);
                        String v1 = v3.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v1);
                        HMSLocationController.fireFailedComplete();
                    }
                    return;
                }
                if (LocationController.lastLocation != 0) {
                    LocationController.fireCompleteForLocation(LocationController.lastLocation);
                } else {
                    Task v1 = HMSLocationController.hmsFusedLocationClient.getLastLocation();
                    HMSLocationController$2 v2 = new HMSLocationController$2();
                    Task v1 = v1.addOnSuccessListener(v2);
                    HMSLocationController$1 v2 = new HMSLocationController$1();
                    v1.addOnFailureListener(v2);
                }
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                    }
                }
                throw e;
            }
        }
    }

    static void onFocusChange() {
        synchronized (LocationController.syncLock) {
            try {
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "HMSLocationController onFocusChange!");
                boolean v1 = LocationController.isHMSAvailable();
                if (v1 != 0) {
                    if (HMSLocationController.hmsFusedLocationClient == 0) {
                        return;
                    }
                }
                if (HMSLocationController.hmsFusedLocationClient != 0) {
                    if (HMSLocationController.locationUpdateListener != 0) {
                        HMSLocationController.hmsFusedLocationClient.removeLocationUpdates(HMSLocationController.locationUpdateListener);
                    }
                    HMSLocationController$LocationUpdateListener v1 = new HMSLocationController$LocationUpdateListener(HMSLocationController.hmsFusedLocationClient);
                    HMSLocationController.locationUpdateListener = v1;
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    static void startGetLocation() {
        HMSLocationController.initHuaweiLocation();
    }

    // === Inner / Anonymous Class: HMSLocationController$1 ===
    // Source file: SourceFile
    class HMSLocationController$1 implements com.huawei.hmf.tasks.OnFailureListener {
        HMSLocationController$1() {
            super();
        }

        public void onFailure(Exception p0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Huawei LocationServices getLastLocation failed!", p0);
            HMSLocationController.fireFailedComplete();
        }

    }

    // === Inner / Anonymous Class: HMSLocationController$2 ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Object;Lcom/huawei/hmf/tasks/OnSuccessListener<Landroid/location/Location;>;
    class HMSLocationController$2 implements com.huawei.hmf.tasks.OnSuccessListener {
        HMSLocationController$2() {
            super();
        }

        public void onSuccess(android.location.Location p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Huawei LocationServices getLastLocation returned location: ");
            v1.append(p0);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v1);
            if (p0 == 0) {
                HMSLocationController.fireFailedComplete();
                return;
            }
            LocationController.lastLocation = p0;
            LocationController.fireCompleteForLocation(p0);
            FusedLocationProviderClient v0 = HMSLocationController.access$000();
            HMSLocationController$LocationUpdateListener p0 = new HMSLocationController$LocationUpdateListener(v0);
            HMSLocationController.locationUpdateListener = p0;
        }

        public void onSuccess(Object p0) {
            this.onSuccess(((Location) p0));
        }

    }

    // === Inner / Anonymous Class: HMSLocationController$LocationUpdateListener ===
    // Source file: SourceFile
    class HMSLocationController$LocationUpdateListener extends com.huawei.hms.location.LocationCallback {
        private com.huawei.hms.location.FusedLocationProviderClient huaweiFusedLocationProviderClient;

        HMSLocationController$LocationUpdateListener(com.huawei.hms.location.FusedLocationProviderClient p0) {
            super();
            this.huaweiFusedLocationProviderClient = p0;
            this.init();
        }

        private void init() {
            boolean v0 = OneSignal.isInForeground();
            if (v0 != 0) {
            } else {
            }
            LocationRequest v2 = LocationRequest.create();
            LocationRequest v2 = v2.setFastestInterval(570000, v1);
            LocationRequest v2 = v2.setInterval(570000, v1);
            LocationRequest v0 = v2.setMaxWaitTime(((long) (((double) 570000) * 1073217536)), v1);
            LocationRequest v0 = v0.setPriority(102);
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "HMSLocationController Huawei LocationServices requestLocationUpdates!");
            LocationController$LocationHandlerThread v2 = LocationController.getLocationHandlerThread();
            Looper v2 = v2.getLooper();
            this.huaweiFusedLocationProviderClient.requestLocationUpdates(v0, this, v2);
        }

        public void onLocationResult(com.huawei.hms.location.LocationResult p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("HMSLocationController onLocationResult: ");
            v1.append(p0);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
            if (p0 != 0) {
                Location p0 = p0.getLastLocation();
                LocationController.lastLocation = p0;
            }
        }

    }
}
