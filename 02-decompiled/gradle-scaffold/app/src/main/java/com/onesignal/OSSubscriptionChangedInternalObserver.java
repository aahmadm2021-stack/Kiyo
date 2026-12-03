package com.onesignal;

// Source file: SourceFile
class OSSubscriptionChangedInternalObserver {
    OSSubscriptionChangedInternalObserver() {
        super();
    }

    static void fireChangesToPublicObserver(com.onesignal.OSSubscriptionState p0) {
        Object v2 = p0.clone();
        OSSubscriptionStateChanges v0 = new OSSubscriptionStateChanges(OneSignal.lastSubscriptionState, ((OSSubscriptionState) v2));
        OSObservable v1 = OneSignal.getSubscriptionStateChangesObserver();
        boolean v0 = v1.notifyChange(v0);
        if (v0 != 0) {
            Object p0 = p0.clone();
            OneSignal.lastSubscriptionState = ((OSSubscriptionState) p0);
            ((OSSubscriptionState) p0).persistAsFrom();
        }
    }

    public void changed(com.onesignal.OSSubscriptionState p0) {
        OSSubscriptionChangedInternalObserver.fireChangesToPublicObserver(p0);
    }

}