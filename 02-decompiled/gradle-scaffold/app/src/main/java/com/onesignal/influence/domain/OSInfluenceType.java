package com.onesignal.influence.domain;

import kotlin.text.k;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/onesignal/influence/domain/OSInfluenceType;>;
public final enum OSInfluenceType {
    private static final com.onesignal.influence.domain.OSInfluenceType[] $VALUES;
    public static final com.onesignal.influence.domain.OSInfluenceType$Companion Companion;
    public static final com.onesignal.influence.domain.OSInfluenceType DIRECT;
    public static final com.onesignal.influence.domain.OSInfluenceType DISABLED;
    public static final com.onesignal.influence.domain.OSInfluenceType INDIRECT;
    public static final com.onesignal.influence.domain.OSInfluenceType UNATTRIBUTED;

    static {
        OSInfluenceType v1 = new OSInfluenceType("DIRECT", 0);
        OSInfluenceType.DIRECT = v1;
        new OSInfluenceType[][4][0] = v1;
        OSInfluenceType v1 = new OSInfluenceType("INDIRECT", 1);
        OSInfluenceType.INDIRECT = v1;
        new OSInfluenceType[][4][1] = v1;
        OSInfluenceType v1 = new OSInfluenceType("UNATTRIBUTED", 2);
        OSInfluenceType.UNATTRIBUTED = v1;
        new OSInfluenceType[][4][2] = v1;
        OSInfluenceType v1 = new OSInfluenceType("DISABLED", 3);
        OSInfluenceType.DISABLED = v1;
        new OSInfluenceType[][4][3] = v1;
        OSInfluenceType.$VALUES = new OSInfluenceType[][4];
        OSInfluenceType$Companion v0 = new OSInfluenceType$Companion(0);
        OSInfluenceType.Companion = v0;
    }

    // Signature: ()V
    private OSInfluenceType(String p0, int p1) {
        super(p0, p1);
    }

    public static final com.onesignal.influence.domain.OSInfluenceType fromString(String p0) {
        OSInfluenceType p0 = OSInfluenceType.Companion.fromString(p0);
        return p0;
    }

    public static com.onesignal.influence.domain.OSInfluenceType valueOf(String p0) {
        Enum p0 = Enum.valueOf(OSInfluenceType.class, p0);
        return ((OSInfluenceType) p0);
    }

    public static com.onesignal.influence.domain.OSInfluenceType[] values() {
        Object v0 = OSInfluenceType.$VALUES.clone();
        return ((OSInfluenceType[]) v0);
    }

    public final boolean isAttributed() {
        boolean v0 = this.isDirect();
        if (v0 == 0) {
            boolean v0 = this.isIndirect();
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    public final boolean isDirect() {
        if (this == OSInfluenceType.DIRECT) {
        } else {
        }
        return 0;
    }

    public final boolean isDisabled() {
        if (this == OSInfluenceType.DISABLED) {
        } else {
        }
        return 0;
    }

    public final boolean isIndirect() {
        if (this == OSInfluenceType.INDIRECT) {
        } else {
        }
        return 0;
    }

    public final boolean isUnattributed() {
        if (this == OSInfluenceType.UNATTRIBUTED) {
        } else {
        }
        return 0;
    }

    // === Inner / Anonymous Class: OSInfluenceType$Companion ===
    // Source file: SourceFile
    public final class OSInfluenceType$Companion {
        private OSInfluenceType$Companion() {
            super();
        }

        public OSInfluenceType$Companion(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.onesignal.influence.domain.OSInfluenceType fromString(String p0) {
            if (p0 != 0) {
                OSInfluenceType[] v0 = OSInfluenceType.values();
                if ((v0.length + -1) >= 0) {
                    String v3 = v0[(v0.length + -1)].name();
                    boolean v3 = k.s(v3, p0, 1);
                    if (v3 == 0) { /* -> :cond_7 */ }
                } else {
                }
                if (0 != 0) {
                } else {
                }
                return OSInfluenceType.UNATTRIBUTED;
            }
        }

    }
}
