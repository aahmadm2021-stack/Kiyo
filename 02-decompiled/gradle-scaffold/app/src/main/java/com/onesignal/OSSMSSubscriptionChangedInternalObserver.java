package com.onesignal;

// Source file: SourceFile
class OSSMSSubscriptionChangedInternalObserver {
    OSSMSSubscriptionChangedInternalObserver() {
        super();
    }

    static void fireChangesToPublicObserver(com.onesignal.OSSMSSubscriptionState p0) {
        Object v2 = p0.clone();
        OSSMSSubscriptionStateChanges v0 = new OSSMSSubscriptionStateChanges(OneSignal.lastSMSSubscriptionState, ((OSSMSSubscriptionState) v2));
        OSObservable v1 = OneSignal.getSMSSubscriptionStateChangesObserver();
        boolean v0 = v1.notifyChange(v0);
        if (v0 != 0) {
            Object p0 = p0.clone();
            OneSignal.lastSMSSubscriptionState = ((OSSMSSubscriptionState) p0);
            ((OSSMSSubscriptionState) p0).persistAsFrom();
        }
    }

    void changed(com.onesignal.OSSMSSubscriptionState p0) {
        OSSMSSubscriptionChangedInternalObserver.fireChangesToPublicObserver(p0);
    }

}