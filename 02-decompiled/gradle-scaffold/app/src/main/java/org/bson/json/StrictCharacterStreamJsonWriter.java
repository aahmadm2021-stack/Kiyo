package org.bson.json;

import gc.a;
import java.io.Writer;
import org.bson.BSONException;
import org.bson.BsonInvalidOperationException;

// Source file: SourceFile
public final class StrictCharacterStreamJsonWriter implements org.bson.json.s0 {
    private final java.io.Writer a;
    private final org.bson.json.r0 b;
    private org.bson.json.StrictCharacterStreamJsonWriter$a c;
    private org.bson.json.StrictCharacterStreamJsonWriter$State d;
    private int e;
    private boolean f;

    public StrictCharacterStreamJsonWriter(java.io.Writer p0, org.bson.json.r0 p1) {
        super();
        StrictCharacterStreamJsonWriter$a v0 = new StrictCharacterStreamJsonWriter$a(0, StrictCharacterStreamJsonWriter$JsonContextType.TOP_LEVEL, "");
        this.c = v0;
        this.d = StrictCharacterStreamJsonWriter$State.INITIAL;
        this.a = p0;
        this.b = p1;
    }

    private void l(org.bson.json.StrictCharacterStreamJsonWriter$State p0) {
        if (this.d == p0) {
            return;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("Invalid state ");
        v0.append(this.d);
        String v0 = v0.toString();
        BsonInvalidOperationException p0 = new BsonInvalidOperationException(v0);
        throw p0;
    }

    private void o() {
        StrictCharacterStreamJsonWriter$JsonContextType v0 = StrictCharacterStreamJsonWriter$a.e(this.c);
        if (v0 == StrictCharacterStreamJsonWriter$JsonContextType.ARRAY) {
            boolean v0 = StrictCharacterStreamJsonWriter$a.a(this.c);
            if (v0 != 0) {
                this.s(",");
            }
            boolean v0 = this.b.e();
            if (v0 != 0) {
                String v0 = this.b.d();
                this.s(v0);
                String v0 = StrictCharacterStreamJsonWriter$a.c(this.c);
                this.s(v0);
            } else {
                boolean v0 = StrictCharacterStreamJsonWriter$a.a(this.c);
                if (v0 != 0) {
                    this.s(" ");
                }
            }
        }
        StrictCharacterStreamJsonWriter$a.b(this.c, 1);
    }

    private void p() {
        StrictCharacterStreamJsonWriter$JsonContextType v0 = StrictCharacterStreamJsonWriter$a.e(this.c);
        if (v0 == StrictCharacterStreamJsonWriter$JsonContextType.ARRAY) {
            this.d = StrictCharacterStreamJsonWriter$State.VALUE;
        } else {
            this.d = StrictCharacterStreamJsonWriter$State.NAME;
        }
    }

    private void q(java.io.IOException p0) {
        BSONException v0 = new BSONException("Wrapping IOException", p0);
        throw v0;
    }

    private void r(char p0) {
        try {
            int v0 = this.b.c();
            if (v0 != 0) {
                int v2 = this.b.c();
                if (this.e < v2) {
                } else {
                    this.f = 1;
                } else {
                    this.a.write(p0);
                    this.e = (this.e + 1);
                }
                catch (IOException e) {
                    this.q(e);
                }
            }
        }
    }

    private void s(String p0) {
        try {
            int v0 = this.b.c();
            if (v0 != 0) {
                int v0 = p0.length();
                int v1 = this.b.c();
                if ((v0 + this.e) < v1) {
                } else {
                    int v1 = this.b.c();
                    String p0 = p0.substring(0, (v1 - this.e));
                    this.a.write(p0);
                    int p0 = this.b.c();
                    this.e = p0;
                    this.f = 1;
                } else {
                    this.a.write(1);
                    int p0 = 1.length();
                    this.e = (this.e + p0);
                }
                catch (IOException e) {
                    this.q(e);
                }
            }
        }
    }

    private void v(String p0) {
        this.r(34);
        int v2 = p0.length();
        if (0 < v2) {
            char v2 = p0.charAt(0);
            if (v2 != 12) {
                if (v2 != 13) {
                    if (v2 != 34) {
                        if (v2 != 92) {
                            switch (v2) {
                                case 8: /* branch -> @0x79 */ break;
                                case 9: /* branch -> @0x73 */ break;
                                case 10: /* branch -> @0x6d */ break;
                            }
                            int v4 = Character.getType(v2);
                            if (v4 != 1) {
                                if (v4 != 2) {
                                if (v4 != 3) {
                                if (v4 == 5) { /* -> :cond_69 */ }
                                switch (v4) {
                                    case 9: /* branch -> @0x69 */ break;
                                    case 10: /* branch -> @0x69 */ break;
                                    case 11: /* branch -> @0x69 */ break;
                                    case 12: /* branch -> @0x69 */ break;
                                }
                                switch (v4) {
                                    case 20: /* branch -> @0x69 */ break;
                                    case 21: /* branch -> @0x69 */ break;
                                    case 22: /* branch -> @0x69 */ break;
                                    case 23: /* branch -> @0x69 */ break;
                                    case 24: /* branch -> @0x69 */ break;
                                    case 25: /* branch -> @0x69 */ break;
                                    case 26: /* branch -> @0x69 */ break;
                                    case 27: /* branch -> @0x69 */ break;
                                    case 28: /* branch -> @0x69 */ break;
                                    case 29: /* branch -> @0x69 */ break;
                                    case 30: /* branch -> @0x69 */ break;
                                }
                                this.s("\\u");
                                String v3 = Integer.toHexString(((61440 & v2) >> 12));
                                this.s(v3);
                                String v3 = Integer.toHexString(((v2 & 3840) >> 8));
                                this.s(v3);
                                String v3 = Integer.toHexString(((v2 & 240) >> 4));
                                this.s(v3);
                                String v2 = Integer.toHexString((v2 & 15));
                                this.s(v2);
                                } else {
                                this.r(v2);
                                this.s("\\n");
                                this.s("\\t");
                                this.s("\\b");
                                this.s("\\\\");
                                this.s("\\\"");
                                this.s("\\r");
                                this.s("\\f");
                                }
                                // loop back -> :goto_6
                                this.r(34);
                                return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void a(String p0, String p1) {
        a.d("name", p0);
        a.d("value", p1);
        this.b(p0);
        this.writeString(p1);
    }

    public void b(String p0) {
        a.d("name", p0);
        this.l(StrictCharacterStreamJsonWriter$State.NAME);
        boolean v0 = StrictCharacterStreamJsonWriter$a.a(this.c);
        if (v0 != 0) {
            this.s(",");
        }
        boolean v0 = this.b.e();
        if (v0 != 0) {
            String v0 = this.b.d();
            this.s(v0);
            String v0 = StrictCharacterStreamJsonWriter$a.c(this.c);
            this.s(v0);
        } else {
            boolean v0 = StrictCharacterStreamJsonWriter$a.a(this.c);
            if (v0 != 0) {
                this.s(" ");
            }
        }
        this.v(p0);
        this.s(": ");
        this.d = StrictCharacterStreamJsonWriter$State.VALUE;
    }

    public void c() {
        this.l(StrictCharacterStreamJsonWriter$State.NAME);
        boolean v0 = this.b.e();
        if (v0 != 0) {
            boolean v0 = StrictCharacterStreamJsonWriter$a.a(this.c);
            if (v0 != 0) {
                String v0 = this.b.d();
                this.s(v0);
                StrictCharacterStreamJsonWriter$a v0 = StrictCharacterStreamJsonWriter$a.d(this.c);
                String v0 = StrictCharacterStreamJsonWriter$a.c(v0);
                this.s(v0);
            }
        }
        this.s("}");
        StrictCharacterStreamJsonWriter$a v0 = StrictCharacterStreamJsonWriter$a.d(this.c);
        this.c = v0;
        StrictCharacterStreamJsonWriter$JsonContextType v0 = StrictCharacterStreamJsonWriter$a.e(v0);
        if (v0 == StrictCharacterStreamJsonWriter$JsonContextType.TOP_LEVEL) {
            this.d = StrictCharacterStreamJsonWriter$State.DONE;
        } else {
            this.p();
        }
    }

    public void d(String p0) {
        this.b(p0);
        this.j();
    }

    public void e(String p0) {
        a.d("value", p0);
        this.l(StrictCharacterStreamJsonWriter$State.VALUE);
        this.o();
        this.s(p0);
        this.p();
    }

    public void f(boolean p0) {
        this.l(StrictCharacterStreamJsonWriter$State.VALUE);
        this.o();
        if (p0 != 0) {
        } else {
        }
        this.s("false");
        this.p();
    }

    public void g(String p0, String p1) {
        a.d("name", p0);
        a.d("value", p1);
        this.b(p0);
        this.k(p1);
    }

    public void h(String p0, boolean p1) {
        a.d("name", p0);
        this.b(p0);
        this.f(p1);
    }

    public void i() {
        this.l(StrictCharacterStreamJsonWriter$State.VALUE);
        this.o();
        this.s("null");
        this.p();
    }

    public void j() {
        if (this.d != StrictCharacterStreamJsonWriter$State.INITIAL) {
            if (this.d == StrictCharacterStreamJsonWriter$State.VALUE) {
            } else {
                StringBuilder v1 = new StringBuilder();
                v1.append("Invalid state ");
                v1.append(this.d);
                String v1 = v1.toString();
                BsonInvalidOperationException v0 = new BsonInvalidOperationException(v1);
                throw v0;
            }
        }
        this.o();
        this.s("{");
        String v3 = this.b.b();
        StrictCharacterStreamJsonWriter$a v0 = new StrictCharacterStreamJsonWriter$a(this.c, StrictCharacterStreamJsonWriter$JsonContextType.DOCUMENT, v3);
        this.c = v0;
        this.d = StrictCharacterStreamJsonWriter$State.NAME;
    }

    public void k(String p0) {
        a.d("value", p0);
        this.l(StrictCharacterStreamJsonWriter$State.VALUE);
        this.o();
        this.s(p0);
        this.p();
    }

    java.io.Writer m() {
        return this.a;
    }

    public boolean n() {
        return this.f;
    }

    public void t() {
        this.l(StrictCharacterStreamJsonWriter$State.VALUE);
        StrictCharacterStreamJsonWriter$JsonContextType v0 = StrictCharacterStreamJsonWriter$a.e(this.c);
        if (v0 == StrictCharacterStreamJsonWriter$JsonContextType.ARRAY) {
            boolean v0 = this.b.e();
            if (v0 != 0) {
                boolean v0 = StrictCharacterStreamJsonWriter$a.a(this.c);
                if (v0 != 0) {
                    String v0 = this.b.d();
                    this.s(v0);
                    StrictCharacterStreamJsonWriter$a v0 = StrictCharacterStreamJsonWriter$a.d(this.c);
                    String v0 = StrictCharacterStreamJsonWriter$a.c(v0);
                    this.s(v0);
                }
            }
            this.s("]");
            StrictCharacterStreamJsonWriter$a v0 = StrictCharacterStreamJsonWriter$a.d(this.c);
            this.c = v0;
            StrictCharacterStreamJsonWriter$JsonContextType v0 = StrictCharacterStreamJsonWriter$a.e(v0);
            if (v0 == StrictCharacterStreamJsonWriter$JsonContextType.TOP_LEVEL) {
                this.d = StrictCharacterStreamJsonWriter$State.DONE;
            } else {
                this.p();
            }
            return;
        }
        BsonInvalidOperationException v0 = new BsonInvalidOperationException("Can't end an array if not in an array");
        throw v0;
    }

    public void u() {
        this.o();
        this.s("[");
        String v3 = this.b.b();
        StrictCharacterStreamJsonWriter$a v0 = new StrictCharacterStreamJsonWriter$a(this.c, StrictCharacterStreamJsonWriter$JsonContextType.ARRAY, v3);
        this.c = v0;
        this.d = StrictCharacterStreamJsonWriter$State.VALUE;
    }

    public void writeString(String p0) {
        a.d("value", p0);
        this.l(StrictCharacterStreamJsonWriter$State.VALUE);
        this.o();
        this.v(p0);
        this.p();
    }

    // === Inner / Anonymous Class: StrictCharacterStreamJsonWriter$a ===
    // Source file: SourceFile
    class StrictCharacterStreamJsonWriter$a {
        private final org.bson.json.StrictCharacterStreamJsonWriter$a a;
        private final org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType b;
        private final String c;
        private boolean d;

        StrictCharacterStreamJsonWriter$a(org.bson.json.StrictCharacterStreamJsonWriter$a p0, org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType p1, String p2) {
            super();
            this.a = p0;
            this.b = p1;
            if (p0 == 0) {
            } else {
                StringBuilder p1 = new StringBuilder();
                p1.append(p0.c);
                p1.append(p2);
                String p2 = p1.toString();
            }
            this.c = p2;
        }

        static boolean a(org.bson.json.StrictCharacterStreamJsonWriter$a p0) {
            return p0.d;
        }

        static boolean b(org.bson.json.StrictCharacterStreamJsonWriter$a p0, boolean p1) {
            p0.d = p1;
            return p1;
        }

        static String c(org.bson.json.StrictCharacterStreamJsonWriter$a p0) {
            return p0.c;
        }

        static org.bson.json.StrictCharacterStreamJsonWriter$a d(org.bson.json.StrictCharacterStreamJsonWriter$a p0) {
            return p0.a;
        }

        static org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType e(org.bson.json.StrictCharacterStreamJsonWriter$a p0) {
            return p0.b;
        }

    }

    // === Inner / Anonymous Class: StrictCharacterStreamJsonWriter$JsonContextType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/json/StrictCharacterStreamJsonWriter$JsonContextType;>;
    final enum StrictCharacterStreamJsonWriter$JsonContextType {
        private static final org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType[] $VALUES;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType ARRAY;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType DOCUMENT;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType TOP_LEVEL;

        static {
            StrictCharacterStreamJsonWriter$JsonContextType v0 = new StrictCharacterStreamJsonWriter$JsonContextType("TOP_LEVEL", 0);
            StrictCharacterStreamJsonWriter$JsonContextType.TOP_LEVEL = v0;
            StrictCharacterStreamJsonWriter$JsonContextType v1 = new StrictCharacterStreamJsonWriter$JsonContextType("DOCUMENT", 1);
            StrictCharacterStreamJsonWriter$JsonContextType.DOCUMENT = v1;
            StrictCharacterStreamJsonWriter$JsonContextType v3 = new StrictCharacterStreamJsonWriter$JsonContextType("ARRAY", 2);
            StrictCharacterStreamJsonWriter$JsonContextType.ARRAY = v3;
            new StrictCharacterStreamJsonWriter$JsonContextType[][3][0] = v0;
            new StrictCharacterStreamJsonWriter$JsonContextType[][3][1] = v1;
            new StrictCharacterStreamJsonWriter$JsonContextType[][3][2] = v3;
            StrictCharacterStreamJsonWriter$JsonContextType.$VALUES = new StrictCharacterStreamJsonWriter$JsonContextType[][3];
        }

        // Signature: ()V
        private StrictCharacterStreamJsonWriter$JsonContextType(String p0, int p1) {
            super(p0, p1);
        }

        public static org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType valueOf(String p0) {
            Enum p0 = Enum.valueOf(StrictCharacterStreamJsonWriter$JsonContextType.class, p0);
            return ((StrictCharacterStreamJsonWriter$JsonContextType) p0);
        }

        public static org.bson.json.StrictCharacterStreamJsonWriter$JsonContextType[] values() {
            Object v0 = StrictCharacterStreamJsonWriter$JsonContextType.$VALUES.clone();
            return ((StrictCharacterStreamJsonWriter$JsonContextType[]) v0);
        }

    }

    // === Inner / Anonymous Class: StrictCharacterStreamJsonWriter$State ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/json/StrictCharacterStreamJsonWriter$State;>;
    final enum StrictCharacterStreamJsonWriter$State {
        private static final org.bson.json.StrictCharacterStreamJsonWriter$State[] $VALUES;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$State DONE;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$State INITIAL;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$State NAME;
        public static final org.bson.json.StrictCharacterStreamJsonWriter$State VALUE;

        static {
            StrictCharacterStreamJsonWriter$State v0 = new StrictCharacterStreamJsonWriter$State("INITIAL", 0);
            StrictCharacterStreamJsonWriter$State.INITIAL = v0;
            StrictCharacterStreamJsonWriter$State v1 = new StrictCharacterStreamJsonWriter$State("NAME", 1);
            StrictCharacterStreamJsonWriter$State.NAME = v1;
            StrictCharacterStreamJsonWriter$State v3 = new StrictCharacterStreamJsonWriter$State("VALUE", 2);
            StrictCharacterStreamJsonWriter$State.VALUE = v3;
            StrictCharacterStreamJsonWriter$State v5 = new StrictCharacterStreamJsonWriter$State("DONE", 3);
            StrictCharacterStreamJsonWriter$State.DONE = v5;
            new StrictCharacterStreamJsonWriter$State[][4][0] = v0;
            new StrictCharacterStreamJsonWriter$State[][4][1] = v1;
            new StrictCharacterStreamJsonWriter$State[][4][2] = v3;
            new StrictCharacterStreamJsonWriter$State[][4][3] = v5;
            StrictCharacterStreamJsonWriter$State.$VALUES = new StrictCharacterStreamJsonWriter$State[][4];
        }

        // Signature: ()V
        private StrictCharacterStreamJsonWriter$State(String p0, int p1) {
            super(p0, p1);
        }

        public static org.bson.json.StrictCharacterStreamJsonWriter$State valueOf(String p0) {
            Enum p0 = Enum.valueOf(StrictCharacterStreamJsonWriter$State.class, p0);
            return ((StrictCharacterStreamJsonWriter$State) p0);
        }

        public static org.bson.json.StrictCharacterStreamJsonWriter$State[] values() {
            Object v0 = StrictCharacterStreamJsonWriter$State.$VALUES.clone();
            return ((StrictCharacterStreamJsonWriter$State[]) v0);
        }

    }
}
