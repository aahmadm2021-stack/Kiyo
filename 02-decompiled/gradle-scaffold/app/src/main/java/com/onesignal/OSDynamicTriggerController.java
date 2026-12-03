package com.onesignal;

import java.util.ArrayList;
import java.util.Date;
import java.util.TimerTask;

// Source file: SourceFile
class OSDynamicTriggerController {
    private static final long DEFAULT_LAST_IN_APP_TIME_AGO;
    private static final double REQUIRED_ACCURACY;
    private static java.util.Date sessionLaunchTime;
    private final com.onesignal.OSDynamicTriggerController$OSDynamicTriggerControllerObserver observer;
    private final java.util.ArrayList scheduledMessages;

    static {
        Date v0 = new Date();
        OSDynamicTriggerController.sessionLaunchTime = v0;
    }

    OSDynamicTriggerController(com.onesignal.OSDynamicTriggerController$OSDynamicTriggerControllerObserver p0) {
        super();
        ArrayList v0 = new ArrayList();
        this.scheduledMessages = v0;
        this.observer = p0;
    }

    static java.util.ArrayList access$000(com.onesignal.OSDynamicTriggerController p0) {
        return p0.scheduledMessages;
    }

    static com.onesignal.OSDynamicTriggerController$OSDynamicTriggerControllerObserver access$100(com.onesignal.OSDynamicTriggerController p0) {
        return p0.observer;
    }

    private static boolean evaluateTimeIntervalWithOperator(double p0, double p1, com.onesignal.OSTrigger$OSTriggerOperator p2) {
        int v1 = p4.ordinal();
        switch (OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1]) {
            case 1: /* branch -> @0x54 */ break;
            case 2: /* branch -> @0x47 */ break;
            case 3: /* branch -> @0x40 */ break;
            case 4: /* branch -> @0x33 */ break;
            case 5: /* branch -> @0x2e */ break;
            case 6: /* branch -> @0x28 */ break;
        }
        StringBuilder p1 = new StringBuilder();
        p1.append("Attempted to apply an invalid operator on a time-based in-app-message trigger: ");
        String p2 = p4.toString();
        p1.append(p2);
        String p1 = p1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p1);
        return 0;
        boolean p0 = OSDynamicTriggerController.roughlyEqual(OneSignal$LOG_LEVEL.ERROR, p1, p2, p3);
        return (p0 ^ 1);
        boolean p0 = OSDynamicTriggerController.roughlyEqual((p0 ^ 1), p1, p2, p3);
        return p0;
        if (Double.compare(p2, p0) < 0) {
            boolean p0 = OSDynamicTriggerController.roughlyEqual(p0, p1, p2, p3);
            if (p0 != 0) {
            } else {
            }
        }
        return 0;
        if (Double.compare(p2, p0) >= 0) {
        } else {
        }
        return 0;
        if (Double.compare(p2, Double.compare(p2, p0)) > 0) {
            boolean p0 = OSDynamicTriggerController.roughlyEqual(Double.compare(p2, p0), p1, p2, p3);
            if (p0 != 0) {
            } else {
            }
        }
        return 0;
        if (Double.compare(p2, p0) < 0) {
        } else {
        }
        return 0;
    }

    static void resetSessionLaunchTime() {
        Date v0 = new Date();
        OSDynamicTriggerController.sessionLaunchTime = v0;
    }

    private static boolean roughlyEqual(double p0, double p1) {
        double p0 = Math.abs((p0 - p2), p1);
        if (Double.compare(p0, 0x3fd3333333333333L) < 0) {
        } else {
        }
        return 0;
    }

    boolean dynamicTriggerShouldFire(com.onesignal.OSTrigger p0) {
        if (p0.value == 0) {
            return 0;
        }
        synchronized (this.scheduledMessages) {
            try {
                if ((p0.value instanceof Number) == 0) {
                    return 0;
                }
                int v3 = p0.kind.ordinal();
                if (OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerKind[v3] != 1) {
                    if (OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerKind[v3] != 2) {
                    } else {
                        OSInAppMessageController v2 = OneSignal.getInAppMessageController();
                        boolean v2 = v2.isInAppMessageShowing();
                        if (v2 != 0) {
                            return 0;
                        }
                        OSInAppMessageController v2 = OneSignal.getInAppMessageController();
                        if (v2.lastTimeInAppDismissed == 0) {
                        } else {
                            Date v6 = new Date();
                            long v6 = v6.getTime();
                            long v8 = v2.lastTimeInAppDismissed.getTime();
                            Date v2 = new Date();
                            long v6 = v2.getTime();
                            long v8 = OSDynamicTriggerController.sessionLaunchTime.getTime();
                        }
                    }
                    double v8 = ((Number) p0.value).doubleValue();
                    boolean p0 = OSDynamicTriggerController.evaluateTimeIntervalWithOperator(((double) ((long) (v8 * 0x408f400000000000L))), v11, ((double) (v6 - v8)), v13, p0.operatorType);
                    if (p0 != 0) {
                        this.observer.messageDynamicTriggerCompleted(p0.triggerId);
                        return 1;
                    }
                    if (Double.compare((((long) (v8 * 0x408f400000000000L)) - (v6 - v8)), 0) <= 0) {
                        return 0;
                    }
                    boolean p0 = this.scheduledMessages.contains(p0.triggerId);
                    if (p0 != 0) {
                        return 0;
                    }
                    OSDynamicTriggerController$1 p0 = new OSDynamicTriggerController$1(this, p0.triggerId);
                    OSDynamicTriggerTimer.scheduleTrigger(p0, p0.triggerId, (((long) (v8 * 0x408f400000000000L)) - (v6 - v8)), v9);
                    this.scheduledMessages.add(p0.triggerId);
                    return 0;
                    catch (Throwable e) {
                    }
                }
                throw e;
            }
        }
    }

    // === Inner / Anonymous Class: OSDynamicTriggerController$1 ===
    // Source file: SourceFile
    class OSDynamicTriggerController$1 extends java.util.TimerTask {
        final com.onesignal.OSDynamicTriggerController this$0;
        final String val$triggerId;

        OSDynamicTriggerController$1(com.onesignal.OSDynamicTriggerController p0, String p1) {
            this.this$0 = p0;
            this.val$triggerId = p1;
            super();
        }

        public void run() {
            ArrayList v0 = OSDynamicTriggerController.access$000(this.this$0);
            v0.remove(this.val$triggerId);
            OSDynamicTriggerController$OSDynamicTriggerControllerObserver v0 = OSDynamicTriggerController.access$100(this.this$0);
            v0.messageTriggerConditionChanged();
        }

    }

    // === Inner / Anonymous Class: OSDynamicTriggerController$2 ===
    // Source file: SourceFile
    class OSDynamicTriggerController$2 {
        static final int[] $SwitchMap$com$onesignal$OSTrigger$OSTriggerKind;
        static final int[] $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator;

        static {
            OSTrigger$OSTriggerOperator[] v0 = OSTrigger$OSTriggerOperator.values();
            OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator = new int[][v0.length];
            try {
                int v2 = OSTrigger$OSTriggerOperator.LESS_THAN.ordinal();
                new int[][v0.length][v2] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v3 = OSTrigger$OSTriggerOperator.LESS_THAN_OR_EQUAL_TO.ordinal();
                    OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v3] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v3 = OSTrigger$OSTriggerOperator.GREATER_THAN.ordinal();
                        OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v3] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v3 = OSTrigger$OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO.ordinal();
                            OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v3] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v3 = OSTrigger$OSTriggerOperator.EQUAL_TO.ordinal();
                                OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v3] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v3 = OSTrigger$OSTriggerOperator.NOT_EQUAL_TO.ordinal();
                                    OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v3] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    OSTrigger$OSTriggerKind[] v2 = OSTrigger$OSTriggerKind.values();
                                    OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerKind = new int[][v2.length];
                                    try {
                                    int v3 = OSTrigger$OSTriggerKind.SESSION_TIME.ordinal();
                                    new int[][v2.length][v3] = 1;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v2 = OSTrigger$OSTriggerKind.TIME_SINCE_LAST_IN_APP.ordinal();
                                    OSDynamicTriggerController$2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerKind[v2] = 2;
                                    }
                                    catch (NoSuchFieldError e) {
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: OSDynamicTriggerController$OSDynamicTriggerControllerObserver ===
    // Source file: SourceFile
    abstract interface OSDynamicTriggerController$OSDynamicTriggerControllerObserver {
        public abstract void messageDynamicTriggerCompleted(String p0);

        public abstract void messageTriggerConditionChanged();

    }
}
