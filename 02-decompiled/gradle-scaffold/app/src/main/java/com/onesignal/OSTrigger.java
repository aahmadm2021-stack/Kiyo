package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
class OSTrigger {
    public com.onesignal.OSTrigger$OSTriggerKind kind;
    public com.onesignal.OSTrigger$OSTriggerOperator operatorType;
    public String property;
    String triggerId;
    public Object value;

    OSTrigger(org.json.JSONObject p0) {
        super();
        String v0 = p0.getString("id");
        this.triggerId = v0;
        String v0 = p0.getString("kind");
        OSTrigger$OSTriggerKind v0 = OSTrigger$OSTriggerKind.fromString(v0);
        this.kind = v0;
        String v0 = p0.optString("property", 0);
        this.property = v0;
        String v0 = p0.getString("operator");
        OSTrigger$OSTriggerOperator v0 = OSTrigger$OSTriggerOperator.fromString(v0);
        this.operatorType = v0;
        Object p0 = p0.opt("value");
        this.value = p0;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("id", this.triggerId);
            v0.put("kind", this.kind);
            v0.put("property", this.property);
            String v2 = this.operatorType.toString();
            v0.put("operator", v2);
            v0.put("value", this.value);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSTrigger{triggerId='");
        v0.append(this.triggerId);
        v0.append(39);
        v0.append(", kind=");
        v0.append(this.kind);
        v0.append(", property='");
        v0.append(this.property);
        v0.append(39);
        v0.append(", operatorType=");
        v0.append(this.operatorType);
        v0.append(", value=");
        v0.append(this.value);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: OSTrigger$OSTriggerKind ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OSTrigger$OSTriggerKind;>;
    public final enum OSTrigger$OSTriggerKind {
        private static final com.onesignal.OSTrigger$OSTriggerKind[] $VALUES;
        public static final com.onesignal.OSTrigger$OSTriggerKind CUSTOM;
        public static final com.onesignal.OSTrigger$OSTriggerKind SESSION_TIME;
        public static final com.onesignal.OSTrigger$OSTriggerKind TIME_SINCE_LAST_IN_APP;
        public static final com.onesignal.OSTrigger$OSTriggerKind UNKNOWN;
        private String value;

        static {
            OSTrigger$OSTriggerKind v0 = new OSTrigger$OSTriggerKind("TIME_SINCE_LAST_IN_APP", 0, "min_time_since");
            OSTrigger$OSTriggerKind.TIME_SINCE_LAST_IN_APP = v0;
            OSTrigger$OSTriggerKind v1 = new OSTrigger$OSTriggerKind("SESSION_TIME", 1, "session_time");
            OSTrigger$OSTriggerKind.SESSION_TIME = v1;
            OSTrigger$OSTriggerKind v2 = new OSTrigger$OSTriggerKind("CUSTOM", 2, "custom");
            OSTrigger$OSTriggerKind.CUSTOM = v2;
            OSTrigger$OSTriggerKind v4 = new OSTrigger$OSTriggerKind("UNKNOWN", 3, "unknown");
            OSTrigger$OSTriggerKind.UNKNOWN = v4;
            new OSTrigger$OSTriggerKind[][4][0] = v0;
            new OSTrigger$OSTriggerKind[][4][1] = v1;
            new OSTrigger$OSTriggerKind[][4][2] = v2;
            new OSTrigger$OSTriggerKind[][4][3] = v4;
            OSTrigger$OSTriggerKind.$VALUES = new OSTrigger$OSTriggerKind[][4];
        }

        // Signature: (Ljava/lang/String;)V
        private OSTrigger$OSTriggerKind(String p0, int p1, String p2) {
            super(p0, p1);
            this.value = p2;
        }

        public static com.onesignal.OSTrigger$OSTriggerKind fromString(String p0) {
            OSTrigger$OSTriggerKind[] v0 = OSTrigger$OSTriggerKind.values();
            if (0 < v0.length) {
                boolean v4 = v0[0].value.equalsIgnoreCase(p0);
                if (v4 != 0) {
                    return v0[0];
                }
                // loop back -> :goto_6
            }
            return OSTrigger$OSTriggerKind.UNKNOWN;
        }

        public static com.onesignal.OSTrigger$OSTriggerKind valueOf(String p0) {
            Enum p0 = Enum.valueOf(OSTrigger$OSTriggerKind.class, p0);
            return ((OSTrigger$OSTriggerKind) p0);
        }

        public static com.onesignal.OSTrigger$OSTriggerKind[] values() {
            Object v0 = OSTrigger$OSTriggerKind.$VALUES.clone();
            return ((OSTrigger$OSTriggerKind[]) v0);
        }

        public String toString() {
            return this.value;
        }

    }

    // === Inner / Anonymous Class: OSTrigger$OSTriggerOperator ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OSTrigger$OSTriggerOperator;>;
    public final enum OSTrigger$OSTriggerOperator {
        private static final com.onesignal.OSTrigger$OSTriggerOperator[] $VALUES;
        public static final com.onesignal.OSTrigger$OSTriggerOperator CONTAINS;
        public static final com.onesignal.OSTrigger$OSTriggerOperator EQUAL_TO;
        public static final com.onesignal.OSTrigger$OSTriggerOperator EXISTS;
        public static final com.onesignal.OSTrigger$OSTriggerOperator GREATER_THAN;
        public static final com.onesignal.OSTrigger$OSTriggerOperator GREATER_THAN_OR_EQUAL_TO;
        public static final com.onesignal.OSTrigger$OSTriggerOperator LESS_THAN;
        public static final com.onesignal.OSTrigger$OSTriggerOperator LESS_THAN_OR_EQUAL_TO;
        public static final com.onesignal.OSTrigger$OSTriggerOperator NOT_EQUAL_TO;
        public static final com.onesignal.OSTrigger$OSTriggerOperator NOT_EXISTS;
        private String text;

        static {
            OSTrigger$OSTriggerOperator v0 = new OSTrigger$OSTriggerOperator("GREATER_THAN", 0, "greater");
            OSTrigger$OSTriggerOperator.GREATER_THAN = v0;
            OSTrigger$OSTriggerOperator v1 = new OSTrigger$OSTriggerOperator("LESS_THAN", 1, "less");
            OSTrigger$OSTriggerOperator.LESS_THAN = v1;
            OSTrigger$OSTriggerOperator v2 = new OSTrigger$OSTriggerOperator("EQUAL_TO", 2, "equal");
            OSTrigger$OSTriggerOperator.EQUAL_TO = v2;
            OSTrigger$OSTriggerOperator v4 = new OSTrigger$OSTriggerOperator("NOT_EQUAL_TO", 3, "not_equal");
            OSTrigger$OSTriggerOperator.NOT_EQUAL_TO = v4;
            OSTrigger$OSTriggerOperator v6 = new OSTrigger$OSTriggerOperator("LESS_THAN_OR_EQUAL_TO", 4, "less_or_equal");
            OSTrigger$OSTriggerOperator.LESS_THAN_OR_EQUAL_TO = v6;
            OSTrigger$OSTriggerOperator v8 = new OSTrigger$OSTriggerOperator("GREATER_THAN_OR_EQUAL_TO", 5, "greater_or_equal");
            OSTrigger$OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO = v8;
            OSTrigger$OSTriggerOperator v10 = new OSTrigger$OSTriggerOperator("EXISTS", 6, "exists");
            OSTrigger$OSTriggerOperator.EXISTS = v10;
            OSTrigger$OSTriggerOperator v12 = new OSTrigger$OSTriggerOperator("NOT_EXISTS", 7, "not_exists");
            OSTrigger$OSTriggerOperator.NOT_EXISTS = v12;
            OSTrigger$OSTriggerOperator v14 = new OSTrigger$OSTriggerOperator("CONTAINS", 8, "in");
            OSTrigger$OSTriggerOperator.CONTAINS = v14;
            new OSTrigger$OSTriggerOperator[][9][0] = v0;
            new OSTrigger$OSTriggerOperator[][9][1] = v1;
            new OSTrigger$OSTriggerOperator[][9][2] = v2;
            new OSTrigger$OSTriggerOperator[][9][3] = v4;
            new OSTrigger$OSTriggerOperator[][9][4] = v6;
            new OSTrigger$OSTriggerOperator[][9][5] = v8;
            new OSTrigger$OSTriggerOperator[][9][6] = v10;
            new OSTrigger$OSTriggerOperator[][9][7] = v12;
            new OSTrigger$OSTriggerOperator[][9][8] = v14;
            OSTrigger$OSTriggerOperator.$VALUES = new OSTrigger$OSTriggerOperator[][9];
        }

        // Signature: (Ljava/lang/String;)V
        private OSTrigger$OSTriggerOperator(String p0, int p1, String p2) {
            super(p0, p1);
            this.text = p2;
        }

        public static com.onesignal.OSTrigger$OSTriggerOperator fromString(String p0) {
            OSTrigger$OSTriggerOperator[] v0 = OSTrigger$OSTriggerOperator.values();
            if (0 < v0.length) {
                boolean v4 = v0[0].text.equalsIgnoreCase(p0);
                if (v4 != 0) {
                    return v0[0];
                }
                // loop back -> :goto_6
            }
            return OSTrigger$OSTriggerOperator.EQUAL_TO;
        }

        public static com.onesignal.OSTrigger$OSTriggerOperator valueOf(String p0) {
            Enum p0 = Enum.valueOf(OSTrigger$OSTriggerOperator.class, p0);
            return ((OSTrigger$OSTriggerOperator) p0);
        }

        public static com.onesignal.OSTrigger$OSTriggerOperator[] values() {
            Object v0 = OSTrigger$OSTriggerOperator.$VALUES.clone();
            return ((OSTrigger$OSTriggerOperator[]) v0);
        }

        public boolean checksEquality() {
            if (this != OSTrigger$OSTriggerOperator.EQUAL_TO) {
                if (this == OSTrigger$OSTriggerOperator.NOT_EQUAL_TO) {
                } else {
                } else {
                }
                return 1;
            }
        }

        public String toString() {
            return this.text;
        }

    }
}
