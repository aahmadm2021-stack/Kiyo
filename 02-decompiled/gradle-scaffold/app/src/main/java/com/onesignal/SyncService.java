package com.onesignal;

import android.app.Service;

// Source file: SourceFile
public class SyncService extends android.app.Service {
    public SyncService() {
        super();
    }

    public android.os.IBinder onBind(android.content.Intent p0) {
        return 0;
    }

    public int onStartCommand(android.content.Intent p0, int p1, int p2) {
        OSSyncService p0 = OSSyncService.getInstance();
        OSSyncService$LegacySyncRunnable p1 = new OSSyncService$LegacySyncRunnable(this);
        p0.doBackgroundSync(this, p1);
        return 1;
    }

}