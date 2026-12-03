package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSNotificationAction {
    private final String actionId;
    private final com.onesignal.OSNotificationAction$ActionType type;

    public OSNotificationAction(com.onesignal.OSNotificationAction$ActionType p0, String p1) {
        super();
        this.type = p0;
        this.actionId = p1;
    }

    public String getActionId() {
        return this.actionId;
    }

    public com.onesignal.OSNotificationAction$ActionType getType() {
        return this.type;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            int v2 = this.type.ordinal();
            v0.put("type", v2);
            v0.put("actionId", this.actionId);
        }
        catch (Throwable e) {
            e.printStackTrace();
            return v0;
        }
    }

    // === Inner / Anonymous Class: OSNotificationAction$ActionType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OSNotificationAction$ActionType;>;
    public final enum OSNotificationAction$ActionType {
        private static final com.onesignal.OSNotificationAction$ActionType[] $VALUES;
        public static final com.onesignal.OSNotificationAction$ActionType ActionTaken;
        public static final com.onesignal.OSNotificationAction$ActionType Opened;

        static {
            OSNotificationAction$ActionType v0 = new OSNotificationAction$ActionType("Opened", 0);
            OSNotificationAction$ActionType.Opened = v0;
            OSNotificationAction$ActionType v1 = new OSNotificationAction$ActionType("ActionTaken", 1);
            OSNotificationAction$ActionType.ActionTaken = v1;
            new OSNotificationAction$ActionType[][2][0] = v0;
            new OSNotificationAction$ActionType[][2][1] = v1;
            OSNotificationAction$ActionType.$VALUES = new OSNotificationAction$ActionType[][2];
        }

        // Signature: ()V
        private OSNotificationAction$ActionType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OSNotificationAction$ActionType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OSNotificationAction$ActionType.class, p0);
            return ((OSNotificationAction$ActionType) p0);
        }

        public static com.onesignal.OSNotificationAction$ActionType[] values() {
            Object v0 = OSNotificationAction$ActionType.$VALUES.clone();
            return ((OSNotificationAction$ActionType[]) v0);
        }

    }
}
