package org.bson.codecs;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.bson.a0;
import org.bson.b0;
import org.bson.h0;

// Source file: SourceFile
public class PatternCodec implements org.bson.codecs.l0 {
    public PatternCodec() {
        super();
    }

    private static int f(org.bson.b0 p0) {
        String p0 = p0.e();
        if (p0 != 0) {
            int v1 = p0.length();
            if (v1 == 0) {
            } else {
                String p0 = p0.toLowerCase();
                int v2 = p0.length();
                if (0 < v2) {
                    char v2 = p0.charAt(0);
                    PatternCodec$RegexFlag v2 = PatternCodec$RegexFlag.getByCharacter(v2);
                    if (v2 != 0) {
                        int v3 = PatternCodec$RegexFlag.access$000(v2);
                        PatternCodec$RegexFlag.access$200(v2);
                        // loop back -> :goto_13
                    }
                    StringBuilder v2 = new StringBuilder();
                    v2.append("unrecognized flag [");
                    char v3 = p0.charAt((0 + 1));
                    v2.append(v3);
                    v2.append("] ");
                    char p0 = p0.charAt((0 + 1));
                    v2.append(p0);
                    String p0 = v2.toString();
                    IllegalArgumentException v1 = new IllegalArgumentException(p0);
                    throw v1;
                }
                return v1;
            }
        }
        return (0 + 1);
    }

    private static String g(java.util.regex.Pattern p0) {
        int v0 = p0.flags();
        StringBuilder v1 = new StringBuilder();
        PatternCodec$RegexFlag[] v2 = PatternCodec$RegexFlag.values();
        if (0 < v2.length) {
            int v6 = p0.flags();
            int v7 = PatternCodec$RegexFlag.access$000(v2[0]);
            if ((v6 & v7) > 0) {
                char v6 = PatternCodec$RegexFlag.access$100(v2[0]);
                v1.append(v6);
                int v5 = PatternCodec$RegexFlag.access$000(v2[0]);
            }
            // loop back -> :goto_f
        }
        if ((v0 - v5) <= 0) {
            String p0 = v1.toString();
            return p0;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("some flags could not be recognized.");
        throw p0;
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Pattern) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Pattern p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Pattern.class;
    }

    public java.util.regex.Pattern d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        b0 p0 = p0.E0();
        String p1 = p0.g();
        int p0 = PatternCodec.f(p0);
        Pattern p0 = Pattern.compile(p1, p0);
        return p0;
    }

    public void e(org.bson.h0 p0, java.util.regex.Pattern p1, org.bson.codecs.u0 p2) {
        String v0 = p1.pattern();
        String p1 = PatternCodec.g(p1);
        b0 p2 = new b0(v0, p1);
        p0.p(p2);
    }

    // === Inner / Anonymous Class: PatternCodec$RegexFlag ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/codecs/PatternCodec$RegexFlag;>;
    final enum PatternCodec$RegexFlag {
        private static final org.bson.codecs.PatternCodec$RegexFlag[] $VALUES;
        private static final java.util.Map BY_CHARACTER;
        public static final org.bson.codecs.PatternCodec$RegexFlag CANON_EQ;
        public static final org.bson.codecs.PatternCodec$RegexFlag CASE_INSENSITIVE;
        public static final org.bson.codecs.PatternCodec$RegexFlag COMMENTS;
        public static final org.bson.codecs.PatternCodec$RegexFlag DOTALL;
        public static final org.bson.codecs.PatternCodec$RegexFlag GLOBAL;
        public static final org.bson.codecs.PatternCodec$RegexFlag LITERAL;
        public static final org.bson.codecs.PatternCodec$RegexFlag MULTILINE;
        public static final org.bson.codecs.PatternCodec$RegexFlag UNICODE_CASE;
        public static final org.bson.codecs.PatternCodec$RegexFlag UNIX_LINES;
        private final char flagChar;
        private final int javaFlag;
        private final String unsupported;

        static {
            new PatternCodec$RegexFlag().<init>("CANON_EQ", 0, 128, 99, "Pattern.CANON_EQ");
            PatternCodec$RegexFlag.CANON_EQ = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("UNIX_LINES", 1, 1, 100, "Pattern.UNIX_LINES");
            PatternCodec$RegexFlag.UNIX_LINES = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("GLOBAL", 2, 256, 103, 0);
            PatternCodec$RegexFlag.GLOBAL = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("CASE_INSENSITIVE", 3, 2, 105, 0);
            PatternCodec$RegexFlag.CASE_INSENSITIVE = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("MULTILINE", 4, 8, 109, 0);
            PatternCodec$RegexFlag.MULTILINE = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("DOTALL", 5, 32, 115, "Pattern.DOTALL");
            PatternCodec$RegexFlag.DOTALL = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("LITERAL", 6, 16, 116, "Pattern.LITERAL");
            PatternCodec$RegexFlag.LITERAL = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("UNICODE_CASE", 7, 64, 117, "Pattern.UNICODE_CASE");
            PatternCodec$RegexFlag.UNICODE_CASE = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag().<init>("COMMENTS", 8, 4, 120, 0);
            PatternCodec$RegexFlag.COMMENTS = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][0] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][1] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][2] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][3] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][4] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][5] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][6] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][7] = new PatternCodec$RegexFlag();
            new PatternCodec$RegexFlag[][9][8] = new PatternCodec$RegexFlag();
            PatternCodec$RegexFlag.$VALUES = new PatternCodec$RegexFlag[][9];
            HashMap v0 = new HashMap();
            PatternCodec$RegexFlag.BY_CHARACTER = v0;
            PatternCodec$RegexFlag[] v0 = PatternCodec$RegexFlag.values();
            if (0 < v0.length) {
                Character v4 = Character.valueOf(v0[0].flagChar);
                PatternCodec$RegexFlag.BY_CHARACTER.put(v4, v0[0]);
                // loop back -> :goto_c3
            }
        }

        // Signature: (ICLjava/lang/String;)V
        private PatternCodec$RegexFlag(String p0, int p1, int p2, char p3, String p4) {
            super(p0, p1);
            this.javaFlag = p2;
            this.flagChar = p3;
            this.unsupported = p4;
        }

        static int access$000(org.bson.codecs.PatternCodec$RegexFlag p0) {
            return p0.javaFlag;
        }

        static char access$100(org.bson.codecs.PatternCodec$RegexFlag p0) {
            return p0.flagChar;
        }

        static String access$200(org.bson.codecs.PatternCodec$RegexFlag p0) {
            return p0.unsupported;
        }

        public static org.bson.codecs.PatternCodec$RegexFlag getByCharacter(char p0) {
            Character p0 = Character.valueOf(p0);
            Object p0 = PatternCodec$RegexFlag.BY_CHARACTER.get(p0);
            return ((PatternCodec$RegexFlag) p0);
        }

        public static org.bson.codecs.PatternCodec$RegexFlag valueOf(String p0) {
            Enum p0 = Enum.valueOf(PatternCodec$RegexFlag.class, p0);
            return ((PatternCodec$RegexFlag) p0);
        }

        public static org.bson.codecs.PatternCodec$RegexFlag[] values() {
            Object v0 = PatternCodec$RegexFlag.$VALUES.clone();
            return ((PatternCodec$RegexFlag[]) v0);
        }

    }
}
