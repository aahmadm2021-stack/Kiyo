package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

// Source file: SourceFile
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/FrameEntity;Lcom/opensource/svgaplayer/proto/FrameEntity$Builder;>;
public final class FrameEntity extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final Float DEFAULT_ALPHA;
    public static final String DEFAULT_CLIPPATH;
    private static final long serialVersionUID;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float alpha;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String clipPath;
    @WireField(adapter = "com.opensource.svgaplayer.proto.Layout#ADAPTER", tag = 2)
    public final com.opensource.svgaplayer.proto.Layout layout;
    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity#ADAPTER", label = "WireField$Label.REPEATED", tag = 5)
    public final java.util.List shapes;
    @WireField(adapter = "com.opensource.svgaplayer.proto.Transform#ADAPTER", tag = 3)
    public final com.opensource.svgaplayer.proto.Transform transform;

    static {
        FrameEntity$ProtoAdapter_FrameEntity v0 = new FrameEntity$ProtoAdapter_FrameEntity();
        FrameEntity.ADAPTER = v0;
        Float v0 = Float.valueOf(0);
        FrameEntity.DEFAULT_ALPHA = v0;
    }

    // Signature: (Ljava/lang/Float;Lcom/opensource/svgaplayer/proto/Layout;Lcom/opensource/svgaplayer/proto/Transform;Ljava/lang/String;Ljava/util/List<Lcom/opensource/svgaplayer/proto/ShapeEntity;>;)V
    public FrameEntity(Float p0, com.opensource.svgaplayer.proto.Layout p1, com.opensource.svgaplayer.proto.Transform p2, String p3, java.util.List p4) {
        this.<init>(p0, p1, p2, p3, p4, ByteString.EMPTY);
    }

    // Signature: (Ljava/lang/Float;Lcom/opensource/svgaplayer/proto/Layout;Lcom/opensource/svgaplayer/proto/Transform;Ljava/lang/String;Ljava/util/List<Lcom/opensource/svgaplayer/proto/ShapeEntity;>;Lokio/ByteString;)V
    public FrameEntity(Float p0, com.opensource.svgaplayer.proto.Layout p1, com.opensource.svgaplayer.proto.Transform p2, String p3, java.util.List p4, okio.ByteString p5) {
        super(FrameEntity.ADAPTER, p5);
        this.alpha = p0;
        this.layout = p1;
        this.transform = p2;
        this.clipPath = p3;
        List p0 = Internal.immutableCopyOf("shapes", p4);
        this.shapes = p0;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof FrameEntity) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((FrameEntity) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.alpha, ((FrameEntity) p0).alpha);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.layout, ((FrameEntity) p0).layout);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.transform, ((FrameEntity) p0).transform);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.clipPath, ((FrameEntity) p0).clipPath);
                        if (v1 != 0) {
                            boolean p0 = this.shapes.equals(((FrameEntity) p0).shapes);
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

    public int hashCode() {
        if (this.hashCode == 0) {
            ByteString v0 = this.unknownFields();
            int v0 = v0.hashCode();
            if (this.alpha != 0) {
                int v1 = this.alpha.hashCode();
            } else {
            }
            if (this.layout != 0) {
                int v1 = this.layout.hashCode();
            } else {
            }
            if (this.transform != 0) {
                int v1 = this.transform.hashCode();
            } else {
            }
            if (this.clipPath != 0) {
                int v2 = this.clipPath.hashCode();
            }
            int v1 = this.shapes.hashCode();
            this.hashCode = ((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2) * 37) + v1);
        }
        return ((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2) * 37) + v1);
    }

    public com.opensource.svgaplayer.proto.FrameEntity$Builder newBuilder() {
        FrameEntity$Builder v0 = new FrameEntity$Builder();
        v0.alpha = this.alpha;
        v0.layout = this.layout;
        v0.transform = this.transform;
        v0.clipPath = this.clipPath;
        List v1 = Internal.copyOf("shapes", this.shapes);
        v0.shapes = v1;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        FrameEntity$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.alpha != 0) {
            v0.append(", alpha=");
            v0.append(this.alpha);
        }
        if (this.layout != 0) {
            v0.append(", layout=");
            v0.append(this.layout);
        }
        if (this.transform != 0) {
            v0.append(", transform=");
            v0.append(this.transform);
        }
        if (this.clipPath != 0) {
            v0.append(", clipPath=");
            v0.append(this.clipPath);
        }
        boolean v1 = this.shapes.isEmpty();
        if (v1 == 0) {
            v0.append(", shapes=");
            v0.append(this.shapes);
        }
        StringBuilder v0 = v0.replace(0, 2, "FrameEntity{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: FrameEntity$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/FrameEntity;Lcom/opensource/svgaplayer/proto/FrameEntity$Builder;>;
    public final class FrameEntity$Builder extends com.squareup.wire.Message$Builder {
        public Float alpha;
        public String clipPath;
        public com.opensource.svgaplayer.proto.Layout layout;
        public java.util.List shapes;
        public com.opensource.svgaplayer.proto.Transform transform;

        public FrameEntity$Builder() {
            super();
            List v0 = Internal.newMutableList();
            this.shapes = v0;
        }

        public com.opensource.svgaplayer.proto.FrameEntity$Builder alpha(Float p0) {
            this.alpha = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.FrameEntity build() {
            ByteString v6 = this.buildUnknownFields();
            new FrameEntity().<init>(this.alpha, this.layout, this.transform, this.clipPath, this.shapes, v6);
            return new FrameEntity();
        }

        public com.squareup.wire.Message build() {
            FrameEntity v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.FrameEntity$Builder clipPath(String p0) {
            this.clipPath = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.FrameEntity$Builder layout(com.opensource.svgaplayer.proto.Layout p0) {
            this.layout = p0;
            return this;
        }

        // Signature: (Ljava/util/List<Lcom/opensource/svgaplayer/proto/ShapeEntity;>;)Lcom/opensource/svgaplayer/proto/FrameEntity$Builder;
        public com.opensource.svgaplayer.proto.FrameEntity$Builder shapes(java.util.List p0) {
            Internal.checkElementsNotNull(p0);
            this.shapes = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.FrameEntity$Builder transform(com.opensource.svgaplayer.proto.Transform p0) {
            this.transform = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: FrameEntity$ProtoAdapter_FrameEntity ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/FrameEntity;>;
    final class FrameEntity$ProtoAdapter_FrameEntity extends com.squareup.wire.ProtoAdapter {
        FrameEntity$ProtoAdapter_FrameEntity() {
            super(FieldEncoding.LENGTH_DELIMITED, FrameEntity.class);
        }

        public com.opensource.svgaplayer.proto.FrameEntity decode(com.squareup.wire.ProtoReader p0) {
            FrameEntity$Builder v0 = new FrameEntity$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                if (v3 != 1) {
                    if (v3 != 2) {
                        if (v3 != 3) {
                            if (v3 != 4) {
                                if (v3 != 5) {
                                    FieldEncoding v4 = p0.peekFieldEncoding();
                                    ProtoAdapter v5 = v4.rawProtoAdapter();
                                    Object v5 = v5.decode(p0);
                                    v0.addUnknownField(v3, v4, v5);
                                    // loop back -> :goto_9
                                }
                                Object v4 = ShapeEntity.ADAPTER.decode(p0);
                                v0.shapes.add(v4);
                                // loop back -> :goto_9
                            }
                            Object v3 = ProtoAdapter.STRING.decode(p0);
                            v0.clipPath(((String) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = Transform.ADAPTER.decode(p0);
                        v0.transform(((Transform) v3));
                        // loop back -> :goto_9
                    }
                    Object v3 = Layout.ADAPTER.decode(p0);
                    v0.layout(((Layout) v3));
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.alpha(((Float) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            FrameEntity p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            FrameEntity p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.FrameEntity p1) {
            if (p1.alpha != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 1, p1.alpha);
            }
            if (p1.layout != 0) {
                Layout.ADAPTER.encodeWithTag(p0, 2, p1.layout);
            }
            if (p1.transform != 0) {
                Transform.ADAPTER.encodeWithTag(p0, 3, p1.transform);
            }
            if (p1.clipPath != 0) {
                ProtoAdapter.STRING.encodeWithTag(p0, 4, p1.clipPath);
            }
            ProtoAdapter v0 = ShapeEntity.ADAPTER.asRepeated();
            v0.encodeWithTag(p0, 5, p1.shapes);
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((FrameEntity) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.FrameEntity p0) {
            if (p0.alpha != 0) {
                int v0 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, p0.alpha);
            } else {
            }
            if (p0.layout != 0) {
                int v2 = Layout.ADAPTER.encodedSizeWithTag(2, p0.layout);
            } else {
            }
            if (p0.transform != 0) {
                int v2 = Transform.ADAPTER.encodedSizeWithTag(3, p0.transform);
            } else {
            }
            if (p0.clipPath != 0) {
                int v1 = ProtoAdapter.STRING.encodedSizeWithTag(4, p0.clipPath);
            }
            ProtoAdapter v1 = ShapeEntity.ADAPTER.asRepeated();
            int v1 = v1.encodedSizeWithTag(5, p0.shapes);
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (((((0 + 0) + 0) + v1) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((FrameEntity) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.FrameEntity redact(com.opensource.svgaplayer.proto.FrameEntity p0) {
            FrameEntity$Builder p0 = p0.newBuilder();
            if (p0.layout != 0) {
                Object v0 = Layout.ADAPTER.redact(p0.layout);
                p0.layout = ((Layout) v0);
            }
            if (p0.transform != 0) {
                Object v0 = Transform.ADAPTER.redact(p0.transform);
                p0.transform = ((Transform) v0);
            }
            Internal.redactElements(p0.shapes, ShapeEntity.ADAPTER);
            p0.clearUnknownFields();
            FrameEntity p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            FrameEntity p0 = this.redact(((FrameEntity) p0));
            return p0;
        }

    }
}
