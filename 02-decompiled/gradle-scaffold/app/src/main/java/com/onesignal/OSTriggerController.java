package com.onesignal;

import java.text.DecimalFormat;
import java.text.Format;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Source file: SourceFile
class OSTriggerController {
    com.onesignal.OSDynamicTriggerController dynamicTriggerController;
    private final java.util.concurrent.ConcurrentHashMap triggers;

    OSTriggerController(com.onesignal.OSDynamicTriggerController$OSDynamicTriggerControllerObserver p0) {
        super();
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        this.triggers = v0;
        OSDynamicTriggerController v0 = new OSDynamicTriggerController(p0);
        this.dynamicTriggerController = v0;
    }

    // Signature: (Ljava/util/ArrayList<Lcom/onesignal/OSTrigger;>;)Z
    private boolean evaluateAndTriggers(java.util.ArrayList p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            boolean v0 = this.evaluateTrigger(((OSTrigger) v0));
            if (v0 != 0) { /* -> :cond_4 */ }
            return 0;
        }
        return 1;
    }

    private boolean evaluateTrigger(com.onesignal.OSTrigger p0) {
        if (p0.kind == OSTrigger$OSTriggerKind.UNKNOWN) {
            return 0;
        }
        if (p0.kind != OSTrigger$OSTriggerKind.CUSTOM) {
            boolean p0 = this.dynamicTriggerController.dynamicTriggerShouldFire(p0);
            return p0;
        }
        Object v1 = this.triggers.get(p0.property);
        if (v1 == 0) {
            if (p0.operatorType == OSTrigger$OSTriggerOperator.NOT_EXISTS) {
                return 1;
            }
            if (p0.operatorType == OSTrigger$OSTriggerOperator.NOT_EQUAL_TO) {
                if (p0.value != 0) {
                }
            }
            return 1;
        }
        if (p0.operatorType == OSTrigger$OSTriggerOperator.EXISTS) {
            return 1;
        }
        if (p0.operatorType == OSTrigger$OSTriggerOperator.NOT_EXISTS) {
            return 1;
        }
        if (p0.operatorType == OSTrigger$OSTriggerOperator.CONTAINS) {
            if ((OSTrigger$OSTriggerOperator.NOT_EQUAL_TO instanceof Collection) != 0) {
                boolean p0 = ((Collection) OSTrigger$OSTriggerOperator.NOT_EQUAL_TO).contains(p0.value.value);
                if (p0 != 0) {
                }
            }
            return 1;
        }
        if ((((Collection) OSTrigger$OSTriggerOperator.NOT_EQUAL_TO) instanceof String) != 0) {
            if ((p0.value instanceof String) != 0) {
                boolean v4 = this.triggerMatchesStringValue(((String) p0.value), ((String) ((Collection) OSTrigger$OSTriggerOperator.NOT_EQUAL_TO)), (OSTrigger$OSTriggerOperator.NOT_EQUAL_TO instanceof Collection));
                if (v4 != 0) {
                    return 1;
                }
            }
        }
        if ((p0.value instanceof Number) != 0) {
            if ((((Collection) OSTrigger$OSTriggerOperator.NOT_EQUAL_TO) instanceof Number) != 0) {
                boolean v4 = this.triggerMatchesNumericValue(((Number) p0.value), ((Number) ((Collection) OSTrigger$OSTriggerOperator.NOT_EQUAL_TO)), (OSTrigger$OSTriggerOperator.NOT_EQUAL_TO instanceof Collection));
                if (v4 != 0) {
                    return 1;
                }
            }
        }
        boolean p0 = this.triggerMatchesFlex(p0.value, ((Collection) OSTrigger$OSTriggerOperator.NOT_EQUAL_TO), (OSTrigger$OSTriggerOperator.NOT_EQUAL_TO instanceof Collection));
        if (p0 != 0) {
            return 1;
        }
        return 1;
    }

    private boolean triggerMatchesFlex(Object p0, Object p1, com.onesignal.OSTrigger$OSTriggerOperator p2) {
        if (p0 == 0) {
            return 0;
        }
        boolean v1 = p2.checksEquality();
        if (v1 != 0) {
            String p0 = p0.toString();
            String v0 = p1.toString();
            if ((p1 instanceof Number) != 0) {
                DecimalFormat v0 = new DecimalFormat("0.#");
                String v0 = v0.format(p1);
            }
            boolean p0 = this.triggerMatchesStringValue(p0, v0, p2);
            return p0;
        }
        if ((p1 instanceof String) != 0) {
            if ((p0 instanceof Number) != 0) {
                boolean p0 = this.triggerMatchesNumericValueFlex(((Number) p0), ((String) p1), p2);
                return p0;
            }
        }
        return v0;
    }

    private boolean triggerMatchesNumericValue(Number p0, Number p1, com.onesignal.OSTrigger$OSTriggerOperator p2) {
        double v0 = p0.doubleValue();
        double p0 = p1.doubleValue();
        int v3 = p2.ordinal();
        switch (OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v3]) {
            case 1: /* branch -> @0x5a */ break;
            case 2: /* branch -> @0x53 */ break;
            case 3: /* branch -> @0x38 */ break;
            case 4: /* branch -> @0x38 */ break;
            case 5: /* branch -> @0x38 */ break;
            case 6: /* branch -> @0x31 */ break;
            case 7: /* branch -> @0x2a */ break;
            case 8: /* branch -> @0x1f */ break;
            case 9: /* branch -> @0x16 */ break;
        }
        return 0;
        if (Double.compare(p0, v0) <= 0) {
            if (Double.compare(p0, v0) == 0) {
            } else {
            }
        }
        return 0;
        if (Double.compare(Double.compare(p0, v0), v0) >= 0) {
            if (Double.compare(Double.compare(p0, v0), v0) == 0) {
            } else {
            }
        }
        return 0;
        if (Double.compare(Double.compare(Double.compare(p0, v0), v0), v0) > 0) {
        } else {
        }
        return 0;
        if (Double.compare(Double.compare(Double.compare(Double.compare(p0, v0), v0), v0), v0) < 0) {
        } else {
        }
        return 0;
        StringBuilder p1 = new StringBuilder();
        p1.append("Attempted to use an invalid operator with a numeric value: ");
        String p2 = Double.compare(Double.compare(p0, v0), v0).toString();
        p1.append(p2);
        String p1 = p1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p1);
        return 0;
        if (Double.compare(OneSignal$LOG_LEVEL.ERROR, "Attempted to use an invalid operator with a numeric value: ") != 0) {
        } else {
        }
        return 0;
        if (Double.compare(Double.compare(OneSignal$LOG_LEVEL.ERROR, "Attempted to use an invalid operator with a numeric value: "), "Attempted to use an invalid operator with a numeric value: ") == 0) {
        } else {
        }
        return 0;
    }

    private boolean triggerMatchesNumericValueFlex(Number p0, String p1, com.onesignal.OSTrigger$OSTriggerOperator p2) {
        try {
            double v0 = Double.parseDouble(p1);
        }
        double p0 = p0.doubleValue();
        Double p0 = Double.valueOf(p0, p1);
        Double p1 = Double.valueOf(v0, v1);
        boolean p0 = this.triggerMatchesNumericValue(p0, p1, p2);
        return p0;
        catch (NumberFormatException e) {
            return 0;
        }
    }

    private boolean triggerMatchesStringValue(String p0, String p1, com.onesignal.OSTrigger$OSTriggerOperator p2) {
        int v1 = p2.ordinal();
        if (OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] != 1) {
            if (OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] != 2) {
                StringBuilder p1 = new StringBuilder();
                p1.append("Attempted to use an invalid operator for a string trigger comparison: ");
                String p2 = p2.toString();
                p1.append(p2);
                String p1 = p1.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p1);
                return 0;
            }
            boolean p0 = 0.equals(p1);
            return (p0 ^ 1);
        }
        boolean p0 = (p0 ^ 1).equals(p1);
        return p0;
    }

    // Signature: (Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)V
    void addTriggers(java.util.Map p0) {
        synchronized (this.triggers) {
            try {
                Set v1 = p0.keySet();
                Iterator v1 = v1.iterator();
                boolean v2 = v1.hasNext();
                if (v2 != 0) {
                    Object v2 = v1.next();
                    Object v3 = p0.get(((String) v2));
                    this.triggers.put(((String) v2), v3);
                    // loop back -> :goto_b
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    boolean evaluateMessageTriggers(com.onesignal.OSInAppMessageInternal p0) {
        int v0 = p0.triggers.size();
        if (v0 == 0) {
            return 1;
        }
        Iterator p0 = p0.triggers.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            boolean v0 = this.evaluateAndTriggers(((ArrayList) v0));
            if (v0 == 0) { /* -> :cond_10 */ }
            return 1;
        }
        return 0;
    }

    Object getTriggerValue(String p0) {
        synchronized (this.triggers) {
            try {
                boolean v1 = this.triggers.containsKey(p0);
                if (v1 != 0) {
                    Object p0 = this.triggers.get(p0);
                    return p0;
                }
            }
            return 0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: ()Ljava/util/concurrent/ConcurrentHashMap<Ljava/lang/String;Ljava/lang/Object;>;
    public java.util.concurrent.ConcurrentHashMap getTriggers() {
        return this.triggers;
    }

    // Signature: (Lcom/onesignal/OSInAppMessageInternal;Ljava/util/Collection<Ljava/lang/String;>;)Z
    boolean isTriggerOnMessage(com.onesignal.OSInAppMessageInternal p0, java.util.Collection p1) {
        if (p0.triggers == 0) {
            return 0;
        }
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            Iterator v2 = p0.triggers.iterator();
            boolean v3 = v2.hasNext();
            if (v3 == 0) { /* -> :cond_a */ }
            Object v3 = v2.next();
            Iterator v3 = ((ArrayList) v3).iterator();
            boolean v4 = v3.hasNext();
            if (v4 == 0) { /* -> :cond_1c */ }
            Object v4 = v3.next();
            boolean v5 = ((String) v0).equals(((OSTrigger) v4).property);
            if (v5 == 0) {
                boolean v4 = ((String) v0).equals(((OSTrigger) v4).triggerId);
                if (v4 == 0) { /* -> :cond_2c */ }
            }
            return 1;
        }
        return 0;
    }

    boolean messageHasOnlyDynamicTriggers(com.onesignal.OSInAppMessageInternal p0) {
        if (p0.triggers != 0) {
            boolean v0 = p0.triggers.isEmpty();
            if (v0 != 0) {
            } else {
                Iterator p0 = p0.triggers.iterator();
                boolean v0 = p0.hasNext();
                if (v0 != 0) {
                    Object v0 = p0.next();
                    Iterator v0 = ((ArrayList) v0).iterator();
                    boolean v2 = v0.hasNext();
                    if (v2 == 0) { /* -> :cond_12 */ }
                    Object v2 = v0.next();
                    if (((OSTrigger) v2).kind != OSTrigger$OSTriggerKind.CUSTOM) {
                        if (((OSTrigger) v2).kind != OSTrigger$OSTriggerKind.UNKNOWN) { /* -> :cond_22 */ }
                    }
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    void removeTriggersForKeys(java.util.Collection p0) {
        synchronized (this.triggers) {
            try {
                Iterator p0 = p0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    this.triggers.remove(((String) v1));
                    // loop back -> :goto_7
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // === Inner / Anonymous Class: OSTriggerController$1 ===
    // Source file: SourceFile
    class OSTriggerController$1 {
        static final int[] $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator;

        static {
            OSTrigger$OSTriggerOperator[] v0 = OSTrigger$OSTriggerOperator.values();
            OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator = new int[][v0.length];
            try {
                int v1 = OSTrigger$OSTriggerOperator.EQUAL_TO.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = OSTrigger$OSTriggerOperator.NOT_EQUAL_TO.ordinal();
                    OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = OSTrigger$OSTriggerOperator.EXISTS.ordinal();
                        OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = OSTrigger$OSTriggerOperator.CONTAINS.ordinal();
                            OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v1 = OSTrigger$OSTriggerOperator.NOT_EXISTS.ordinal();
                                OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v1 = OSTrigger$OSTriggerOperator.LESS_THAN.ordinal();
                                    OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = OSTrigger$OSTriggerOperator.GREATER_THAN.ordinal();
                                    OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = OSTrigger$OSTriggerOperator.LESS_THAN_OR_EQUAL_TO.ordinal();
                                    OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = OSTrigger$OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO.ordinal();
                                    OSTriggerController$1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[v1] = 9;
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

    }
}
