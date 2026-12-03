package com.onesignal;

import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.location.FusedLocationProviderApi;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;

// Source file: SourceFile
class GMSLocationController extends com.onesignal.LocationController {
    static final int API_FALLBACK_TIME;
    private static com.onesignal.GoogleApiClientCompatProxy googleApiClient;
    static com.onesignal.GMSLocationController$LocationUpdateListener locationUpdateListener;

    GMSLocationController() {
        super();
    }

    static int access$100() {
        int v0 = GMSLocationController.getApiFallbackWait();
        return v0;
    }

    static com.onesignal.GoogleApiClientCompatProxy access$200() {
        return GMSLocationController.googleApiClient;
    }

    static void fireFailedComplete() {
        synchronized (LocationController.syncLock) {
            try {
                if (GMSLocationController.googleApiClient != 0) {
                    GMSLocationController.googleApiClient.disconnect();
                }
                GMSLocationController.googleApiClient = 0;
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private static int getApiFallbackWait() {
        return 30000;
    }

    private static void initGoogleLocation() {
        if (LocationController.fallbackFailThread != 0) {
            return;
        }
        synchronized (LocationController.syncLock) {
            try {
                GMSLocationController.startFallBackThread();
                if (GMSLocationController.googleApiClient != 0) {
                    if (LocationController.lastLocation == 0) {
                    } else {
                        LocationController.fireCompleteForLocation(LocationController.lastLocation);
                    } else {
                        GMSLocationController$GoogleApiClientListener v1 = new GMSLocationController$GoogleApiClientListener(0);
                        GoogleApiClient$Builder v2 = new GoogleApiClient$Builder(LocationController.classContext);
                        GoogleApiClient$Builder v2 = v2.addApi(LocationServices.API);
                        GoogleApiClient$Builder v2 = v2.addConnectionCallbacks(v1);
                        GoogleApiClient$Builder v1 = v2.addOnConnectionFailedListener(v1);
                        LocationController$LocationHandlerThread v2 = LocationController.getLocationHandlerThread();
                        GoogleApiClient$Builder v1 = v1.setHandler(v2.mHandler);
                        GoogleApiClient v1 = v1.build();
                        GoogleApiClientCompatProxy v2 = new GoogleApiClientCompatProxy(v1);
                        GMSLocationController.googleApiClient = v2;
                        v2.connect();
                    }
                    return;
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
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "GMSLocationController onFocusChange!");
                if (GMSLocationController.googleApiClient != 0) {
                    GoogleApiClient v1 = GMSLocationController.googleApiClient.realInstance();
                    boolean v1 = v1.isConnected();
                    if (v1 == 0) {
                    } else {
                        if (GMSLocationController.googleApiClient != 0) {
                            GoogleApiClient v1 = GMSLocationController.googleApiClient.realInstance();
                            if (GMSLocationController.locationUpdateListener != 0) {
                                LocationServices.FusedLocationApi.removeLocationUpdates(v1, GMSLocationController.locationUpdateListener);
                            }
                            GMSLocationController$LocationUpdateListener v2 = new GMSLocationController$LocationUpdateListener(v1);
                            GMSLocationController.locationUpdateListener = v2;
                        }
                        return;
                    }
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private static void startFallBackThread() {
        GMSLocationController$1 v1 = new GMSLocationController$1();
        Thread v0 = new Thread(v1, "OS_GMS_LOCATION_FALLBACK");
        LocationController.fallbackFailThread = v0;
        v0.start();
    }

    static void startGetLocation() {
        GMSLocationController.initGoogleLocation();
    }

    // === Inner / Anonymous Class: GMSLocationController$1 ===
    // Source file: SourceFile
    class GMSLocationController$1 implements Runnable {
        GMSLocationController$1() {
            super();
        }

        public void run() {
            try {
                int v0 = GMSLocationController.access$100();
                Thread.sleep(((long) v0), v1);
                OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions.");
                LocationController.fireFailedComplete();
                LocationController.scheduleUpdate(LocationController.classContext);
            }
            catch (InterruptedException e) {
            }
        }

    }

    // === Inner / Anonymous Class: GMSLocationController$FusedLocationApiWrapper ===
    // Source file: SourceFile
    class GMSLocationController$FusedLocationApiWrapper {
        GMSLocationController$FusedLocationApiWrapper() {
            super();
        }

        static android.location.Location getLastLocation(com.google.android.gms.common.api.GoogleApiClient p0) {
            synchronized (LocationController.syncLock) {
                try {
                    boolean v1 = p0.isConnected();
                    if (v1 != 0) {
                        Location p0 = LocationServices.FusedLocationApi.getLastLocation(p0);
                        return p0;
                    }
                }
                return 0;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        static void requestLocationUpdates(com.google.android.gms.common.api.GoogleApiClient p0, com.google.android.gms.location.LocationRequest p1, com.google.android.gms.location.LocationListener p2) {
            try {
                synchronized (LocationController.syncLock) {
                }
                try {
                    Looper v1 = Looper.myLooper();
                    if (v1 == 0) {
                        Looper.prepare();
                    }
                    boolean v1 = p0.isConnected();
                    if (v1 != 0) {
                        LocationServices.FusedLocationApi.requestLocationUpdates(p0, p1, p2);
                    }
                }
                catch (Throwable e) {
                }
            }
            try {
                throw e;
            }
            catch (Throwable e) {
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "FusedLocationApi.requestLocationUpdates failed!", e);
                }
            }
        }

    }

    // === Inner / Anonymous Class: GMSLocationController$GoogleApiClientListener ===
    // Source file: SourceFile
    class GMSLocationController$GoogleApiClientListener implements com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks, com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener {
        private GMSLocationController$GoogleApiClientListener() {
            super();
        }

        GMSLocationController$GoogleApiClientListener(com.onesignal.GMSLocationController$1 p0) {
            super();
        }

        public void onConnected(android.os.Bundle p0) {
            synchronized (LocationController.syncLock) {
                try {
                    GoogleApiClientCompatProxy v0 = GMSLocationController.access$200();
                    if (v0 != 0) {
                        GoogleApiClientCompatProxy v0 = GMSLocationController.access$200();
                        GoogleApiClient v0 = v0.realInstance();
                        if (v0 == 0) {
                        } else {
                            StringBuilder v1 = new StringBuilder();
                            v1.append("GMSLocationController GoogleApiClientListener onConnected lastLocation: ");
                            v1.append(LocationController.lastLocation);
                            String v1 = v1.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
                            if (LocationController.lastLocation == 0) {
                                GoogleApiClientCompatProxy v1 = GMSLocationController.access$200();
                                GoogleApiClient v1 = v1.realInstance();
                                Location v1 = GMSLocationController$FusedLocationApiWrapper.getLastLocation(v1);
                                LocationController.lastLocation = v1;
                                StringBuilder v1 = new StringBuilder();
                                v1.append("GMSLocationController GoogleApiClientListener lastLocation: ");
                                v1.append(LocationController.lastLocation);
                                String v1 = v1.toString();
                                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
                                if (LocationController.lastLocation != 0) {
                                    LocationController.fireCompleteForLocation(LocationController.lastLocation);
                                }
                            }
                            GoogleApiClientCompatProxy v1 = GMSLocationController.access$200();
                            GoogleApiClient v1 = v1.realInstance();
                            GMSLocationController$LocationUpdateListener v0 = new GMSLocationController$LocationUpdateListener(v1);
                            GMSLocationController.locationUpdateListener = v0;
                            return;
                        }
                    }
                    OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "GMSLocationController GoogleApiClientListener onConnected googleApiClient not available, returning");
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        public void onConnectionFailed(com.google.android.gms.common.ConnectionResult p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: ");
            v1.append(p0);
            String p0 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
            GMSLocationController.fireFailedComplete();
        }

        public void onConnectionSuspended(int p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("GMSLocationController GoogleApiClientListener onConnectionSuspended i: ");
            v1.append(p0);
            String p0 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
            GMSLocationController.fireFailedComplete();
        }

    }

    // === Inner / Anonymous Class: GMSLocationController$LocationUpdateListener ===
    // Source file: SourceFile
    class GMSLocationController$LocationUpdateListener implements com.google.android.gms.location.LocationListener {
        private com.google.android.gms.common.api.GoogleApiClient googleApiClient;

        GMSLocationController$LocationUpdateListener(com.google.android.gms.common.api.GoogleApiClient p0) {
            super();
            this.googleApiClient = p0;
            this.init();
        }

        private void init() {
            boolean v0 = OneSignal.isInForeground();
            if (v0 != 0) {
            } else {
            }
            if (this.googleApiClient != 0) {
                LocationRequest v2 = LocationRequest.create();
                LocationRequest v2 = v2.setFastestInterval(570000, v1);
                LocationRequest v2 = v2.setInterval(570000, v1);
                LocationRequest v0 = v2.setMaxWaitTime(((long) (((double) 570000) * 1073217536)), v1);
                LocationRequest v0 = v0.setPriority(102);
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "GMSLocationController GoogleApiClient requestLocationUpdates!");
                GMSLocationController$FusedLocationApiWrapper.requestLocationUpdates(this.googleApiClient, v0, this);
            }
        }

        public void onLocationChanged(android.location.Location p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("GMSLocationController onLocationChanged: ");
            v1.append(p0);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
            LocationController.lastLocation = p0;
        }

    }
}
