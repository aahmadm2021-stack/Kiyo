package com.onesignal.influence.domain;

import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/onesignal/influence/domain/OSInfluenceChannel;>;
public final enum OSInfluenceChannel {
    private static final com.onesignal.influence.domain.OSInfluenceChannel[] $VALUES;
    public static final com.onesignal.influence.domain.OSInfluenceChannel$Companion Companion;
    public static final com.onesignal.influence.domain.OSInfluenceChannel IAM;
    public static final com.onesignal.influence.domain.OSInfluenceChannel NOTIFICATION;
    private final String nameValue;

    static {
        OSInfluenceChannel v1 = new OSInfluenceChannel("IAM", 0, "iam");
        OSInfluenceChannel.IAM = v1;
        new OSInfluenceChannel[][2][0] = v1;
        OSInfluenceChannel v1 = new OSInfluenceChannel("NOTIFICATION", 1, "notification");
        OSInfluenceChannel.NOTIFICATION = v1;
        new OSInfluenceChannel[][2][1] = v1;
        OSInfluenceChannel.$VALUES = new OSInfluenceChannel[][2];
        OSInfluenceChannel$Companion v0 = new OSInfluenceChannel$Companion(0);
        OSInfluenceChannel.Companion = v0;
    }

    // Signature: (Ljava/lang/String;)V
    private OSInfluenceChannel(String p0, int p1, String p2) {
        super(p0, p1);
        this.nameValue = p2;
    }

    public static final com.onesignal.influence.domain.OSInfluenceChannel fromString(String p0) {
        OSInfluenceChannel p0 = OSInfluenceChannel.Companion.fromString(p0);
        return p0;
    }

    public static com.onesignal.influence.domain.OSInfluenceChannel valueOf(String p0) {
        Enum p0 = Enum.valueOf(OSInfluenceChannel.class, p0);
        return ((OSInfluenceChannel) p0);
    }

    public static com.onesignal.influence.domain.OSInfluenceChannel[] values() {
        Object v0 = OSInfluenceChannel.$VALUES.clone();
        return ((OSInfluenceChannel[]) v0);
    }

    public final boolean equalsName(String p0) {
        t.f(p0, "otherName");
        boolean p0 = t.a(this.nameValue, p0);
        return p0;
    }

    public String toString() {
        return this.nameValue;
    }

    // === Inner / Anonymous Class: OSInfluenceChannel$Companion ===
    // Source file: SourceFile
    public final class OSInfluenceChannel$Companion {
        private OSInfluenceChannel$Companion() {
            super();
        }

        public OSInfluenceChannel$Companion(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.onesignal.influence.domain.OSInfluenceChannel fromString(String p0) {
            if (p0 != 0) {
                OSInfluenceChannel[] v0 = OSInfluenceChannel.values();
                if ((v0.length + -1) >= 0) {
                    boolean v3 = v0[(v0.length + -1)].equalsName(p0);
                    if (v3 == 0) { /* -> :cond_7 */ }
                } else {
                }
                if (0 != 0) {
                } else {
                }
                return OSInfluenceChannel.NOTIFICATION;
            }
        }

    }
}
