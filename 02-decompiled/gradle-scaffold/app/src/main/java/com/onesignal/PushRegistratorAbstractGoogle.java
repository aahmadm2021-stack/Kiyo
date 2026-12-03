package com.onesignal;

import java.io.IOException;

// Source file: SourceFile
abstract class PushRegistratorAbstractGoogle implements com.onesignal.PushRegistrator {
    private static int REGISTRATION_RETRY_BACKOFF_MS;
    private static int REGISTRATION_RETRY_COUNT;
    private boolean firedCallback;
    private Thread registerThread;
    private com.onesignal.PushRegistrator$RegisteredHandler registeredHandler;

    static {
        return;
    }

    PushRegistratorAbstractGoogle() {
        super();
    }

    static int access$000() {
        return PushRegistratorAbstractGoogle.REGISTRATION_RETRY_COUNT;
    }

    static boolean access$100(com.onesignal.PushRegistratorAbstractGoogle p0, String p1, int p2) {
        boolean p0 = p0.attemptRegistration(p1, p2);
        return p0;
    }

    static int access$200() {
        return PushRegistratorAbstractGoogle.REGISTRATION_RETRY_BACKOFF_MS;
    }

    private boolean attemptRegistration(String p0, int p1) {
        try {
            String p0 = this.getToken(p0);
            StringBuilder v4 = new StringBuilder();
            v4.append("Device registered, push token = ");
            v4.append(p0);
            String v4 = v4.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v4);
            this.registeredHandler.complete(p0, 1);
        }
        return 1;
        catch (Throwable e) {
            Exception p1 = new Exception(e);
            int p0 = PushRegistratorAbstractGoogle.pushStatusFromThrowable(e);
            StringBuilder v4 = new StringBuilder();
            v4.append("Unknown error getting ");
            String v5 = this.getProviderName();
            v4.append(v5);
            v4.append(" Token");
            String v0 = v4.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v0, p1);
            this.registeredHandler.complete(0, p0);
            return 1;
            catch (IOException e) {
                int v3 = PushRegistratorAbstractGoogle.pushStatusFromThrowable(e);
                String v4 = OSUtils.getRootCauseMessage(e);
                boolean v5 = "SERVICE_NOT_AVAILABLE".equals(v4);
                if (v5 == 0) {
                    boolean v5 = "AUTHENTICATION_FAILED".equals(v4);
                    if (v5 != 0) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                        Exception v0 = new Exception(e);
                        if (this.registeredHandler >= (PushRegistratorAbstractGoogle.REGISTRATION_RETRY_COUNT - 1)) {
                            StringBuilder p1 = new StringBuilder();
                            p1.append("Retry count of ");
                            p1.append(PushRegistratorAbstractGoogle.REGISTRATION_RETRY_COUNT);
                            p1.append(" exceed! Could not get a ");
                            String v1 = this.getProviderName();
                            p1.append(v1);
                            p1.append(" Token.");
                            String p1 = p1.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p1, v0);
                        } else {
                            StringBuilder v5 = new StringBuilder();
                            v5.append("'Google Play services' returned ");
                            v5.append(v4);
                            v5.append(" error. Current retry count: ");
                            v5.append(p1);
                            String v4 = v5.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v4, v0);
                            if (p1 == 2) {
                                this.registeredHandler.complete(" Token.", v3);
                                this.firedCallback = 1;
                                return 1;
                            }
                        }
                        return 0;
                    }
                    Exception p1 = new Exception(this.registeredHandler);
                    StringBuilder v4 = new StringBuilder();
                    v4.append("Error Getting ");
                    String v5 = this.getProviderName();
                    v4.append(v5);
                    v4.append(v0);
                    String v0 = v4.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v0, p1);
                    if (this.firedCallback == 0) {
                        this.registeredHandler.complete(" Token.", v3);
                    }
                    return 1;
                }
            }
        }
    }

    private void internalRegisterForPush(String p0) {
        try {
            boolean v1 = OSUtils.isGMSInstalledAndEnabled();
            if (v1 != 0) {
                this.registerInBackground(p0);
            } else {
                GooglePlayServicesUpgradePrompt.showUpdateGPSDialog();
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "'Google Play services' app not installed or disabled on the device.");
                this.registeredHandler.complete(0, -7);
            }
            catch (Throwable e) {
                StringBuilder v2 = new StringBuilder();
                v2.append("Could not register with ");
                String v3 = this.getProviderName();
                v2.append(v3);
                v2.append(" due to an issue with your AndroidManifest.xml or with 'Google Play services'.");
                String v2 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v2, e);
                this.registeredHandler.complete(0, -8);
            }
        }
    }

    private boolean isValidProjectNumber(String p0, com.onesignal.PushRegistrator$RegisteredHandler p1) {
        try {
            Float.parseFloat(p0);
        }
        catch (Throwable e) {
            if (0 == 0) {
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.");
                p1.complete(0, -6);
                return 0;
            }
            return -6;
        }
    }

    private static int pushStatusFromThrowable(Throwable p0) {
        String v0 = OSUtils.getRootCauseMessage(p0);
        if ((p0 instanceof IOException) != 0) {
            boolean p0 = "SERVICE_NOT_AVAILABLE".equals(v0);
            if (p0 != 0) {
                return -9;
            }
            boolean p0 = "AUTHENTICATION_FAILED".equals(v0);
            if (p0 != 0) {
                return -29;
            }
            return -11;
        }
        return -12;
    }

    private void registerInBackground(String p0) {
        synchronized (this) {
            try {
                if (this.registerThread != 0) {
                    boolean v0 = this.registerThread.isAlive();
                }
                if (v0 != 0) {
                    return;
                }
            }
            try {
                PushRegistratorAbstractGoogle$1 v1 = new PushRegistratorAbstractGoogle$1(this, p0);
                Thread v0 = new Thread(v1);
                this.registerThread = v0;
                v0.start();
            }
        }
        return;
        catch (Throwable e) {
            catch (Throwable e) {
            }
            throw e;
        }
    }

    abstract String getProviderName();

    abstract String getToken(String p0);

    public void registerForPush(android.content.Context p0, String p1, com.onesignal.PushRegistrator$RegisteredHandler p2) {
        this.registeredHandler = p2;
        boolean p0 = this.isValidProjectNumber(p1, p2);
        if (p0 != 0) {
            this.internalRegisterForPush(p1);
        }
    }

    // === Inner / Anonymous Class: PushRegistratorAbstractGoogle$1 ===
    // Source file: SourceFile
    class PushRegistratorAbstractGoogle$1 implements Runnable {
        final com.onesignal.PushRegistratorAbstractGoogle this$0;
        final String val$senderId;

        PushRegistratorAbstractGoogle$1(com.onesignal.PushRegistratorAbstractGoogle p0, String p1) {
            this.this$0 = p0;
            this.val$senderId = p1;
            super();
        }

        public void run() {
            int v1 = PushRegistratorAbstractGoogle.access$000();
            if (0 < v1) {
                boolean v1 = PushRegistratorAbstractGoogle.access$100(this.this$0, this.val$senderId, 0);
                if (v1 != 0) {
                    return;
                }
                int v1 = PushRegistratorAbstractGoogle.access$200();
                OSUtils.sleep((v1 * (0 + 1)));
                // loop back -> :goto_1
            }
        }

    }
}
