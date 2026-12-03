package com.onesignal;

// Source file: SourceFile
public class OSNotificationController {
    private static final String EXTENSION_SERVICE_META_DATA_TAG_NAME;
    static final String GOOGLE_SENT_TIME_KEY;
    static final String GOOGLE_TTL_KEY;
    private boolean fromBackgroundLogic;
    private final com.onesignal.OSNotificationGenerationJob notificationJob;
    private boolean restoring;

    OSNotificationController(android.content.Context p0, com.onesignal.OSNotification p1, org.json.JSONObject p2, boolean p3, boolean p4, Long p5) {
        super();
        this.restoring = p3;
        this.fromBackgroundLogic = p4;
        OSNotificationGenerationJob p0 = this.createNotificationJobFromCurrent(p0, p1, p2, p5);
        this.notificationJob = p0;
    }

    OSNotificationController(com.onesignal.OSNotificationGenerationJob p0, boolean p1, boolean p2) {
        super();
        this.restoring = p1;
        this.fromBackgroundLogic = p2;
        this.notificationJob = p0;
    }

    private com.onesignal.OSNotificationGenerationJob createNotificationJobFromCurrent(android.content.Context p0, com.onesignal.OSNotification p1, org.json.JSONObject p2, Long p3) {
        OSNotificationGenerationJob v0 = new OSNotificationGenerationJob(p0);
        v0.setJsonPayload(p2);
        v0.setShownTimeStamp(p3);
        v0.setRestoring(this.restoring);
        v0.setNotification(p1);
        return v0;
    }

    private void notDisplayNotificationLogic(com.onesignal.OSNotification p0) {
        this.notificationJob.setNotification(p0);
        if (this.restoring != 0) {
            NotificationBundleProcessor.markNotificationAsDismissed(this.notificationJob);
        } else {
            this.notificationJob.setIsNotificationToDisplay(0);
            NotificationBundleProcessor.processNotification(this.notificationJob, 1, 0);
            OneSignal.handleNotificationReceived(this.notificationJob);
        }
    }

    static void setupNotificationServiceExtension(android.content.Context p0) {
        String p0 = OSUtils.getManifestMeta(p0, "com.onesignal.NotificationServiceExtension");
        if (p0 == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, "No class found, not setting up OSRemoteNotificationReceivedHandler");
            return;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("Found class: ");
        v1.append(OneSignal$LOG_LEVEL.VERBOSE);
        v1.append(", attempting to call constructor");
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, v1);
        try {
            Class p0 = Class.forName(OneSignal$LOG_LEVEL.VERBOSE);
            Object p0 = p0.newInstance();
            if ((p0 instanceof OneSignal$OSRemoteNotificationReceivedHandler) != 0) {
                if (OneSignal.remoteNotificationReceivedHandler == 0) {
                    OneSignal.setRemoteNotificationReceivedHandler(((OneSignal$OSRemoteNotificationReceivedHandler) p0));
                }
                catch (ClassNotFoundException e) {
                    e.printStackTrace();
                    catch (InstantiationException e) {
                        e.printStackTrace();
                        catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public com.onesignal.OSNotificationGenerationJob getNotificationJob() {
        return this.notificationJob;
    }

    public com.onesignal.OSNotificationReceivedEvent getNotificationReceivedEvent() {
        OSNotification v1 = this.notificationJob.getNotification();
        OSNotificationReceivedEvent v0 = new OSNotificationReceivedEvent(this, v1);
        return v0;
    }

    public boolean isFromBackgroundLogic() {
        return this.fromBackgroundLogic;
    }

    public boolean isNotificationWithinTTL() {
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        boolean v0 = v0.isRestoreTTLFilterActive();
        if (v0 == 0) {
            return 1;
        }
        OSTime v0 = OneSignal.getTime();
        long v2 = v0.getCurrentTimeMillis();
        OSNotification v0 = this.notificationJob.getNotification();
        long v4 = v0.getSentTime();
        OSNotification v0 = this.notificationJob.getNotification();
        int v0 = v0.getTtl();
        if (Double.compare((v4 + ((long) v0)), (v2 / 1000)) > 0) {
        } else {
        }
        return 0;
    }

    public boolean isRestoring() {
        return this.restoring;
    }

    void processNotification(com.onesignal.OSNotification p0, com.onesignal.OSNotification p1) {
        if (p1 != 0) {
            String v0 = p1.getBody();
            boolean v0 = OSUtils.isStringNotEmpty(v0);
            boolean v1 = this.isNotificationWithinTTL();
            if (v0 != 0) {
                if (v1 != 0) {
                    this.notificationJob.setNotification(p1);
                    NotificationBundleProcessor.processJobForDisplay(this, this.fromBackgroundLogic);
                } else {
                    this.notDisplayNotificationLogic(this.fromBackgroundLogic);
                }
                if (this.restoring != 0) {
                    OSUtils.sleep(100);
                    this.notDisplayNotificationLogic(100);
                }
            }
        }
    }

    public void setFromBackgroundLogic(boolean p0) {
        this.fromBackgroundLogic = p0;
    }

    public void setRestoring(boolean p0) {
        this.restoring = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSNotificationController{notificationJob=");
        v0.append(this.notificationJob);
        v0.append(", isRestoring=");
        v0.append(this.restoring);
        v0.append(", isBackgroundLogic=");
        v0.append(this.fromBackgroundLogic);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}