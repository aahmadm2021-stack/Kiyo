package com.onesignal;

// Source file: SourceFile
class OSInAppMessageControllerFactory {
    private static final Object LOCK;
    private com.onesignal.OSInAppMessageController controller;

    static {
        Object v0 = new Object();
        OSInAppMessageControllerFactory.LOCK = v0;
    }

    OSInAppMessageControllerFactory() {
        super();
    }

    public com.onesignal.OSInAppMessageController getController(com.onesignal.OneSignalDbHelper p0, com.onesignal.OSTaskController p1, com.onesignal.OSLogger p2, com.onesignal.OSSharedPreferences p3, com.onesignal.language.LanguageContext p4) {
        if (this.controller == 0) {
            synchronized (OSInAppMessageControllerFactory.LOCK) {
                try {
                    if (this.controller == 0) {
                        new OSInAppMessageController().<init>(p0, p1, p2, p3, p4);
                        this.controller = new OSInAppMessageController();
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return this.controller;
    }

}