package com.onesignal;

// Source file: SourceFile
class OSEmailSubscriptionChangedInternalObserver {
    OSEmailSubscriptionChangedInternalObserver() {
        super();
    }

    static void fireChangesToPublicObserver(com.onesignal.OSEmailSubscriptionState p0) {
        Object v2 = p0.clone();
        OSEmailSubscriptionStateChanges v0 = new OSEmailSubscriptionStateChanges(OneSignal.lastEmailSubscriptionState, ((OSEmailSubscriptionState) v2));
        OSObservable v1 = OneSignal.getEmailSubscriptionStateChangesObserver();
        boolean v0 = v1.notifyChange(v0);
        if (v0 != 0) {
            Object p0 = p0.clone();
            OneSignal.lastEmailSubscriptionState = ((OSEmailSubscriptionState) p0);
            ((OSEmailSubscriptionState) p0).persistAsFrom();
        }
    }

    void changed(com.onesignal.OSEmailSubscriptionState p0) {
        OSEmailSubscriptionChangedInternalObserver.fireChangesToPublicObserver(p0);
    }

}