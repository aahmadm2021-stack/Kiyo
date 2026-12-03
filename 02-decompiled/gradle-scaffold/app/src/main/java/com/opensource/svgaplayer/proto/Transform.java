package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

// Source file: SourceFile
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/Transform;Lcom/opensource/svgaplayer/proto/Transform$Builder;>;
public final class Transform extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    private static final long serialVersionUID;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float a;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float b;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float c;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float d;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float tx;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float ty;

    static {
        Transform$ProtoAdapter_Transform v0 = new Transform$ProtoAdapter_Transform();
        Transform.ADAPTER = v0;
        Float v0 = Float.valueOf(0);
        Transform.DEFAULT_A = v0;
        Transform.DEFAULT_B = v0;
        Transform.DEFAULT_C = v0;
        Transform.DEFAULT_D = v0;
        Transform.DEFAULT_TX = v0;
        Transform.DEFAULT_TY = v0;
    }

    public Transform(Float p0, Float p1, Float p2, Float p3, Float p4, Float p5) {
        this.<init>(p0, p1, p2, p3, p4, p5, ByteString.EMPTY);
    }

    public Transform(Float p0, Float p1, Float p2, Float p3, Float p4, Float p5, okio.ByteString p6) {
        super(Transform.ADAPTER, p6);
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.tx = p4;
        this.ty = p5;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof Transform) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((Transform) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.a, ((Transform) p0).a);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.b, ((Transform) p0).b);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.c, ((Transform) p0).c);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.d, ((Transform) p0).d);
                        if (v1 != 0) {
                            boolean v1 = Internal.equals(this.tx, ((Transform) p0).tx);
                            if (v1 != 0) {
                                boolean p0 = Internal.equals(this.ty, ((Transform) p0).ty);
                                if (p0 != 0) {
                                } else {
                                }
                                return 0;
                            }
                        }
                    }
                }
            }
        }
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            ByteString v0 = this.unknownFields();
            int v0 = v0.hashCode();
            if (this.a != 0) {
                int v1 = this.a.hashCode();
            } else {
            }
            if (this.b != 0) {
                int v1 = this.b.hashCode();
            } else {
            }
            if (this.c != 0) {
                int v1 = this.c.hashCode();
            } else {
            }
            if (this.d != 0) {
                int v1 = this.d.hashCode();
            } else {
            }
            if (this.tx != 0) {
                int v1 = this.tx.hashCode();
            } else {
            }
            if (this.ty != 0) {
                int v2 = this.ty.hashCode();
            }
            this.hashCode = ((((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }
        return ((((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
    }

    public com.opensource.svgaplayer.proto.Transform$Builder newBuilder() {
        Transform$Builder v0 = new Transform$Builder();
        v0.a = this.a;
        v0.b = this.b;
        v0.c = this.c;
        v0.d = this.d;
        v0.tx = this.tx;
        v0.ty = this.ty;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        Transform$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.a != 0) {
            v0.append(", a=");
            v0.append(this.a);
        }
        if (this.b != 0) {
            v0.append(", b=");
            v0.append(this.b);
        }
        if (this.c != 0) {
            v0.append(", c=");
            v0.append(this.c);
        }
        if (this.d != 0) {
            v0.append(", d=");
            v0.append(this.d);
        }
        if (this.tx != 0) {
            v0.append(", tx=");
            v0.append(this.tx);
        }
        if (this.ty != 0) {
            v0.append(", ty=");
            v0.append(this.ty);
        }
        StringBuilder v0 = v0.replace(0, 2, "Transform{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: Transform$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/Transform;Lcom/opensource/svgaplayer/proto/Transform$Builder;>;
    public final class Transform$Builder extends com.squareup.wire.Message$Builder {
        public Float a;
        public Float b;
        public Float c;
        public Float d;
        public Float tx;
        public Float ty;

        public Transform$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.Transform$Builder a(Float p0) {
            this.a = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Transform$Builder b(Float p0) {
            this.b = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Transform build() {
            ByteString v7 = this.buildUnknownFields();
            new Transform().<init>(this.a, this.b, this.c, this.d, this.tx, this.ty, v7);
            return new Transform();
        }

        public com.squareup.wire.Message build() {
            Transform v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.Transform$Builder c(Float p0) {
            this.c = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Transform$Builder d(Float p0) {
            this.d = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Transform$Builder tx(Float p0) {
            this.tx = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Transform$Builder ty(Float p0) {
            this.ty = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: Transform$ProtoAdapter_Transform ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/Transform;>;
    final class Transform$ProtoAdapter_Transform extends com.squareup.wire.ProtoAdapter {
        Transform$ProtoAdapter_Transform() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        public com.opensource.svgaplayer.proto.Transform decode(com.squareup.wire.ProtoReader p0) {
            Transform$Builder v0 = new Transform$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                switch (v3) {
                    case 1: /* branch -> @0x5f */ break;
                    case 2: /* branch -> @0x53 */ break;
                    case 3: /* branch -> @0x47 */ break;
                    case 4: /* branch -> @0x3b */ break;
                    case 5: /* branch -> @0x2f */ break;
                    case 6: /* branch -> @0x23 */ break;
                }
                FieldEncoding v4 = p0.peekFieldEncoding();
                ProtoAdapter v5 = v4.rawProtoAdapter();
                Object v5 = v5.decode(p0);
                v0.addUnknownField(v3, v4, v5);
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.ty(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.tx(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.d(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.c(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.b(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.a(((Float) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            Transform p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            Transform p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.Transform p1) {
            if (p1.a != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 1, p1.a);
            }
            if (p1.b != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 2, p1.b);
            }
            if (p1.c != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 3, p1.c);
            }
            if (p1.d != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 4, p1.d);
            }
            if (p1.tx != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 5, p1.tx);
            }
            if (p1.ty != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 6, p1.ty);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((Transform) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.Transform p0) {
            if (p0.a != 0) {
                int v0 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, p0.a);
            } else {
            }
            if (p0.b != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, p0.b);
            } else {
            }
            if (p0.c != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, p0.c);
            } else {
            }
            if (p0.d != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, p0.d);
            } else {
            }
            if (p0.tx != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(5, p0.tx);
            } else {
            }
            if (p0.ty != 0) {
                int v1 = ProtoAdapter.FLOAT.encodedSizeWithTag(6, p0.ty);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return ((((((0 + 0) + 0) + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((Transform) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.Transform redact(com.opensource.svgaplayer.proto.Transform p0) {
            Transform$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            Transform p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            Transform p0 = this.redact(((Transform) p0));
            return p0;
        }

    }
}
