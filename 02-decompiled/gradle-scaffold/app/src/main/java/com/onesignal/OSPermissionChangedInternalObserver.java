package com.onesignal;

// Source file: SourceFile
class OSPermissionChangedInternalObserver {
    OSPermissionChangedInternalObserver() {
        super();
    }

    static void fireChangesToPublicObserver(com.onesignal.OSPermissionState p0) {
        Object v2 = p0.clone();
        OSPermissionStateChanges v0 = new OSPermissionStateChanges(OneSignal.lastPermissionState, ((OSPermissionState) v2));
        OSObservable v1 = OneSignal.getPermissionStateChangesObserver();
        boolean v0 = v1.notifyChange(v0);
        if (v0 != 0) {
            Object p0 = p0.clone();
            OneSignal.lastPermissionState = ((OSPermissionState) p0);
            ((OSPermissionState) p0).persistAsFrom();
        }
    }

    static void handleInternalChanges(com.onesignal.OSPermissionState p0) {
        boolean p0 = p0.areNotificationsEnabled();
        if (p0 == 0) {
            BadgeCountUpdater.updateCount(0, OneSignal.appContext);
        }
        boolean p0 = OneSignal.areNotificationsEnabledForSubscribedState();
        OneSignalStateSynchronizer.setPermission(p0);
    }

    void changed(com.onesignal.OSPermissionState p0) {
        OSPermissionChangedInternalObserver.handleInternalChanges(p0);
        OSPermissionChangedInternalObserver.fireChangesToPublicObserver(p0);
    }

}