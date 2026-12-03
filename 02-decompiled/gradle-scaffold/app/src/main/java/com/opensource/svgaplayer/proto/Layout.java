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
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/Layout;Lcom/opensource/svgaplayer/proto/Layout$Builder;>;
public final class Layout extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final Float DEFAULT_HEIGHT;
    public static final Float DEFAULT_WIDTH;
    public static final Float DEFAULT_X;
    public static final Float DEFAULT_Y;
    private static final long serialVersionUID;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float height;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float width;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float x;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float y;

    static {
        Layout$ProtoAdapter_Layout v0 = new Layout$ProtoAdapter_Layout();
        Layout.ADAPTER = v0;
        Float v0 = Float.valueOf(0);
        Layout.DEFAULT_X = v0;
        Layout.DEFAULT_Y = v0;
        Layout.DEFAULT_WIDTH = v0;
        Layout.DEFAULT_HEIGHT = v0;
    }

    public Layout(Float p0, Float p1, Float p2, Float p3) {
        this.<init>(p0, p1, p2, p3, ByteString.EMPTY);
    }

    public Layout(Float p0, Float p1, Float p2, Float p3, okio.ByteString p4) {
        super(Layout.ADAPTER, p4);
        this.x = p0;
        this.y = p1;
        this.width = p2;
        this.height = p3;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof Layout) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((Layout) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.x, ((Layout) p0).x);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.y, ((Layout) p0).y);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.width, ((Layout) p0).width);
                    if (v1 != 0) {
                        boolean p0 = Internal.equals(this.height, ((Layout) p0).height);
                        if (p0 != 0) {
                        } else {
                        }
                        return 0;
                    }
                }
            }
        }
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            ByteString v0 = this.unknownFields();
            int v0 = v0.hashCode();
            if (this.x != 0) {
                int v1 = this.x.hashCode();
            } else {
            }
            if (this.y != 0) {
                int v1 = this.y.hashCode();
            } else {
            }
            if (this.width != 0) {
                int v1 = this.width.hashCode();
            } else {
            }
            if (this.height != 0) {
                int v2 = this.height.hashCode();
            }
            this.hashCode = ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }
        return ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
    }

    public com.opensource.svgaplayer.proto.Layout$Builder newBuilder() {
        Layout$Builder v0 = new Layout$Builder();
        v0.x = this.x;
        v0.y = this.y;
        v0.width = this.width;
        v0.height = this.height;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        Layout$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.x != 0) {
            v0.append(", x=");
            v0.append(this.x);
        }
        if (this.y != 0) {
            v0.append(", y=");
            v0.append(this.y);
        }
        if (this.width != 0) {
            v0.append(", width=");
            v0.append(this.width);
        }
        if (this.height != 0) {
            v0.append(", height=");
            v0.append(this.height);
        }
        StringBuilder v0 = v0.replace(0, 2, "Layout{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: Layout$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/Layout;Lcom/opensource/svgaplayer/proto/Layout$Builder;>;
    public final class Layout$Builder extends com.squareup.wire.Message$Builder {
        public Float height;
        public Float width;
        public Float x;
        public Float y;

        public Layout$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.Layout build() {
            ByteString v5 = this.buildUnknownFields();
            new Layout().<init>(this.x, this.y, this.width, this.height, v5);
            return new Layout();
        }

        public com.squareup.wire.Message build() {
            Layout v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.Layout$Builder height(Float p0) {
            this.height = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Layout$Builder width(Float p0) {
            this.width = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Layout$Builder x(Float p0) {
            this.x = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.Layout$Builder y(Float p0) {
            this.y = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: Layout$ProtoAdapter_Layout ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/Layout;>;
    final class Layout$ProtoAdapter_Layout extends com.squareup.wire.ProtoAdapter {
        Layout$ProtoAdapter_Layout() {
            super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
        }

        public com.opensource.svgaplayer.proto.Layout decode(com.squareup.wire.ProtoReader p0) {
            Layout$Builder v0 = new Layout$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                if (v3 != 1) {
                    if (v3 != 2) {
                        if (v3 != 3) {
                            if (v3 != 4) {
                                FieldEncoding v4 = p0.peekFieldEncoding();
                                ProtoAdapter v5 = v4.rawProtoAdapter();
                                Object v5 = v5.decode(p0);
                                v0.addUnknownField(v3, v4, v5);
                                // loop back -> :goto_9
                            }
                            Object v3 = ProtoAdapter.FLOAT.decode(p0);
                            v0.height(((Float) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = ProtoAdapter.FLOAT.decode(p0);
                        v0.width(((Float) v3));
                        // loop back -> :goto_9
                    }
                    Object v3 = ProtoAdapter.FLOAT.decode(p0);
                    v0.y(((Float) v3));
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.x(((Float) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            Layout p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            Layout p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.Layout p1) {
            if (p1.x != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 1, p1.x);
            }
            if (p1.y != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 2, p1.y);
            }
            if (p1.width != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 3, p1.width);
            }
            if (p1.height != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 4, p1.height);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((Layout) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.Layout p0) {
            if (p0.x != 0) {
                int v0 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, p0.x);
            } else {
            }
            if (p0.y != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, p0.y);
            } else {
            }
            if (p0.width != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, p0.width);
            } else {
            }
            if (p0.height != 0) {
                int v1 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, p0.height);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return ((((0 + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((Layout) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.Layout redact(com.opensource.svgaplayer.proto.Layout p0) {
            Layout$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            Layout p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            Layout p0 = this.redact(((Layout) p0));
            return p0;
        }

    }
}
