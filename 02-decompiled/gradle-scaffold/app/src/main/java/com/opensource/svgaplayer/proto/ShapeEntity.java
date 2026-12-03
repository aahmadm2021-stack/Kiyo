package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.RuntimeEnumAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

// Source file: SourceFile
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/ShapeEntity;Lcom/opensource/svgaplayer/proto/ShapeEntity$Builder;>;
public final class ShapeEntity extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType DEFAULT_TYPE;
    private static final long serialVersionUID;
    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs#ADAPTER", tag = 4)
    public final com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs ellipse;
    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$RectArgs#ADAPTER", tag = 3)
    public final com.opensource.svgaplayer.proto.ShapeEntity$RectArgs rect;
    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs#ADAPTER", tag = 2)
    public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs shape;
    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle#ADAPTER", tag = 10)
    public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle styles;
    @WireField(adapter = "com.opensource.svgaplayer.proto.Transform#ADAPTER", tag = 11)
    public final com.opensource.svgaplayer.proto.Transform transform;
    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeType#ADAPTER", tag = 1)
    public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType type;

    static {
        ShapeEntity$ProtoAdapter_ShapeEntity v0 = new ShapeEntity$ProtoAdapter_ShapeEntity();
        ShapeEntity.ADAPTER = v0;
        ShapeEntity.DEFAULT_TYPE = ShapeEntity$ShapeType.SHAPE;
    }

    public ShapeEntity(com.opensource.svgaplayer.proto.ShapeEntity$ShapeType p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle p1, com.opensource.svgaplayer.proto.Transform p2, com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs p3, com.opensource.svgaplayer.proto.ShapeEntity$RectArgs p4, com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs p5) {
        this.<init>(p0, p1, p2, p3, p4, p5, ByteString.EMPTY);
    }

    public ShapeEntity(com.opensource.svgaplayer.proto.ShapeEntity$ShapeType p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle p1, com.opensource.svgaplayer.proto.Transform p2, com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs p3, com.opensource.svgaplayer.proto.ShapeEntity$RectArgs p4, com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs p5, okio.ByteString p6) {
        super(ShapeEntity.ADAPTER, p6);
        int p6 = Internal.countNonNull(p3, p4, p5);
        if (p6 <= 1) {
            this.type = p0;
            this.styles = p1;
            this.transform = p2;
            this.shape = p3;
            this.rect = p4;
            this.ellipse = p5;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
        throw p0;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof ShapeEntity) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((ShapeEntity) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.type, ((ShapeEntity) p0).type);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.styles, ((ShapeEntity) p0).styles);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.transform, ((ShapeEntity) p0).transform);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.shape, ((ShapeEntity) p0).shape);
                        if (v1 != 0) {
                            boolean v1 = Internal.equals(this.rect, ((ShapeEntity) p0).rect);
                            if (v1 != 0) {
                                boolean p0 = Internal.equals(this.ellipse, ((ShapeEntity) p0).ellipse);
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
            if (this.type != 0) {
                int v1 = this.type.hashCode();
            } else {
            }
            if (this.styles != 0) {
                int v1 = this.styles.hashCode();
            } else {
            }
            if (this.transform != 0) {
                int v1 = this.transform.hashCode();
            } else {
            }
            if (this.shape != 0) {
                int v1 = this.shape.hashCode();
            } else {
            }
            if (this.rect != 0) {
                int v1 = this.rect.hashCode();
            } else {
            }
            if (this.ellipse != 0) {
                int v2 = this.ellipse.hashCode();
            }
            this.hashCode = ((((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }
        return ((((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
    }

    public com.opensource.svgaplayer.proto.ShapeEntity$Builder newBuilder() {
        ShapeEntity$Builder v0 = new ShapeEntity$Builder();
        v0.type = this.type;
        v0.styles = this.styles;
        v0.transform = this.transform;
        v0.shape = this.shape;
        v0.rect = this.rect;
        v0.ellipse = this.ellipse;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        ShapeEntity$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.type != 0) {
            v0.append(", type=");
            v0.append(this.type);
        }
        if (this.styles != 0) {
            v0.append(", styles=");
            v0.append(this.styles);
        }
        if (this.transform != 0) {
            v0.append(", transform=");
            v0.append(this.transform);
        }
        if (this.shape != 0) {
            v0.append(", shape=");
            v0.append(this.shape);
        }
        if (this.rect != 0) {
            v0.append(", rect=");
            v0.append(this.rect);
        }
        if (this.ellipse != 0) {
            v0.append(", ellipse=");
            v0.append(this.ellipse);
        }
        StringBuilder v0 = v0.replace(0, 2, "ShapeEntity{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: ShapeEntity$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/ShapeEntity;Lcom/opensource/svgaplayer/proto/ShapeEntity$Builder;>;
    public final class ShapeEntity$Builder extends com.squareup.wire.Message$Builder {
        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs ellipse;
        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs rect;
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs shape;
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle styles;
        public com.opensource.svgaplayer.proto.Transform transform;
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeType type;

        public ShapeEntity$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.ShapeEntity build() {
            ByteString v7 = this.buildUnknownFields();
            new ShapeEntity().<init>(this.type, this.styles, this.transform, this.shape, this.rect, this.ellipse, v7);
            return new ShapeEntity();
        }

        public com.squareup.wire.Message build() {
            ShapeEntity v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$Builder ellipse(com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs p0) {
            this.ellipse = p0;
            this.shape = 0;
            this.rect = 0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$Builder rect(com.opensource.svgaplayer.proto.ShapeEntity$RectArgs p0) {
            this.rect = p0;
            this.shape = 0;
            this.ellipse = 0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$Builder shape(com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs p0) {
            this.shape = p0;
            this.rect = 0;
            this.ellipse = 0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$Builder styles(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle p0) {
            this.styles = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$Builder transform(com.opensource.svgaplayer.proto.Transform p0) {
            this.transform = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$Builder type(com.opensource.svgaplayer.proto.ShapeEntity$ShapeType p0) {
            this.type = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$EllipseArgs ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/ShapeEntity$EllipseArgs;Lcom/opensource/svgaplayer/proto/ShapeEntity$EllipseArgs$Builder;>;
    public final class ShapeEntity$EllipseArgs extends com.squareup.wire.Message {
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final Float DEFAULT_RADIUSX;
        public static final Float DEFAULT_RADIUSY;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float radiusX;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
        public final Float radiusY;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
        public final Float x;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
        public final Float y;

        static {
            ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs v0 = new ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs();
            ShapeEntity$EllipseArgs.ADAPTER = v0;
            Float v0 = Float.valueOf(0);
            ShapeEntity$EllipseArgs.DEFAULT_X = v0;
            ShapeEntity$EllipseArgs.DEFAULT_Y = v0;
            ShapeEntity$EllipseArgs.DEFAULT_RADIUSX = v0;
            ShapeEntity$EllipseArgs.DEFAULT_RADIUSY = v0;
        }

        public ShapeEntity$EllipseArgs(Float p0, Float p1, Float p2, Float p3) {
            this.<init>(p0, p1, p2, p3, ByteString.EMPTY);
        }

        public ShapeEntity$EllipseArgs(Float p0, Float p1, Float p2, Float p3, okio.ByteString p4) {
            super(ShapeEntity$EllipseArgs.ADAPTER, p4);
            this.x = p0;
            this.y = p1;
            this.radiusX = p2;
            this.radiusY = p3;
        }

        public boolean equals(Object p0) {
            if (p0 == this) {
                return 1;
            }
            if ((p0 instanceof ShapeEntity$EllipseArgs) == 0) {
                return 0;
            }
            ByteString v1 = this.unknownFields();
            ByteString v3 = ((ShapeEntity$EllipseArgs) p0).unknownFields();
            boolean v1 = v1.equals(v3);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.x, ((ShapeEntity$EllipseArgs) p0).x);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.y, ((ShapeEntity$EllipseArgs) p0).y);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.radiusX, ((ShapeEntity$EllipseArgs) p0).radiusX);
                        if (v1 != 0) {
                            boolean p0 = Internal.equals(this.radiusY, ((ShapeEntity$EllipseArgs) p0).radiusY);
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
                if (this.radiusX != 0) {
                    int v1 = this.radiusX.hashCode();
                } else {
                }
                if (this.radiusY != 0) {
                    int v2 = this.radiusY.hashCode();
                }
                this.hashCode = ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
            }
            return ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs$Builder newBuilder() {
            ShapeEntity$EllipseArgs$Builder v0 = new ShapeEntity$EllipseArgs$Builder();
            v0.x = this.x;
            v0.y = this.y;
            v0.radiusX = this.radiusX;
            v0.radiusY = this.radiusY;
            ByteString v1 = this.unknownFields();
            v0.addUnknownFields(v1);
            return v0;
        }

        public com.squareup.wire.Message$Builder newBuilder() {
            ShapeEntity$EllipseArgs$Builder v0 = this.newBuilder();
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
            if (this.radiusX != 0) {
                v0.append(", radiusX=");
                v0.append(this.radiusX);
            }
            if (this.radiusY != 0) {
                v0.append(", radiusY=");
                v0.append(this.radiusY);
            }
            StringBuilder v0 = v0.replace(0, 2, "EllipseArgs{");
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$EllipseArgs$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/ShapeEntity$EllipseArgs;Lcom/opensource/svgaplayer/proto/ShapeEntity$EllipseArgs$Builder;>;
    public final class ShapeEntity$EllipseArgs$Builder extends com.squareup.wire.Message$Builder {
        public Float radiusX;
        public Float radiusY;
        public Float x;
        public Float y;

        public ShapeEntity$EllipseArgs$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs build() {
            ByteString v5 = this.buildUnknownFields();
            new ShapeEntity$EllipseArgs().<init>(this.x, this.y, this.radiusX, this.radiusY, v5);
            return new ShapeEntity$EllipseArgs();
        }

        public com.squareup.wire.Message build() {
            ShapeEntity$EllipseArgs v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs$Builder radiusX(Float p0) {
            this.radiusX = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs$Builder radiusY(Float p0) {
            this.radiusY = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs$Builder x(Float p0) {
            this.x = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs$Builder y(Float p0) {
            this.y = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/ShapeEntity$EllipseArgs;>;
    final class ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs extends com.squareup.wire.ProtoAdapter {
        ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity$EllipseArgs.class);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$EllipseArgs$Builder v0 = new ShapeEntity$EllipseArgs$Builder();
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
                            v0.radiusY(((Float) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = ProtoAdapter.FLOAT.decode(p0);
                        v0.radiusX(((Float) v3));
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
            ShapeEntity$EllipseArgs p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$EllipseArgs p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs p1) {
            if (p1.x != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 1, p1.x);
            }
            if (p1.y != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 2, p1.y);
            }
            if (p1.radiusX != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 3, p1.radiusX);
            }
            if (p1.radiusY != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 4, p1.radiusY);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((ShapeEntity$EllipseArgs) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs p0) {
            if (p0.x != 0) {
                int v0 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, p0.x);
            } else {
            }
            if (p0.y != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, p0.y);
            } else {
            }
            if (p0.radiusX != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, p0.radiusX);
            } else {
            }
            if (p0.radiusY != 0) {
                int v1 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, p0.radiusY);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return ((((0 + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((ShapeEntity$EllipseArgs) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs redact(com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs p0) {
            ShapeEntity$EllipseArgs$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            ShapeEntity$EllipseArgs p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            ShapeEntity$EllipseArgs p0 = this.redact(((ShapeEntity$EllipseArgs) p0));
            return p0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ProtoAdapter_ShapeEntity ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/ShapeEntity;>;
    final class ShapeEntity$ProtoAdapter_ShapeEntity extends com.squareup.wire.ProtoAdapter {
        ShapeEntity$ProtoAdapter_ShapeEntity() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity.class);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$Builder v0 = new ShapeEntity$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                if (v3 != 1) {
                    if (v3 != 2) {
                        if (v3 != 3) {
                            if (v3 != 4) {
                                if (v3 != 10) {
                                    if (v3 != 11) {
                                    FieldEncoding v4 = p0.peekFieldEncoding();
                                    ProtoAdapter v5 = v4.rawProtoAdapter();
                                    Object v5 = v5.decode(p0);
                                    v0.addUnknownField(v3, v4, v5);
                                    // loop back -> :goto_9
                                    }
                                    Object v3 = Transform.ADAPTER.decode(p0);
                                    v0.transform(((Transform) v3));
                                    // loop back -> :goto_9
                                }
                                Object v3 = ShapeEntity$ShapeStyle.ADAPTER.decode(p0);
                                v0.styles(((ShapeEntity$ShapeStyle) v3));
                                // loop back -> :goto_9
                            }
                            Object v3 = ShapeEntity$EllipseArgs.ADAPTER.decode(p0);
                            v0.ellipse(((ShapeEntity$EllipseArgs) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = ShapeEntity$RectArgs.ADAPTER.decode(p0);
                        v0.rect(((ShapeEntity$RectArgs) v3));
                        // loop back -> :goto_9
                    }
                    Object v3 = ShapeEntity$ShapeArgs.ADAPTER.decode(p0);
                    v0.shape(((ShapeEntity$ShapeArgs) v3));
                    // loop back -> :goto_9
                }
                try {
                    Object v4 = ShapeEntity$ShapeType.ADAPTER.decode(p0);
                    v0.type(((ShapeEntity$ShapeType) v4));
                }
                // loop back -> :goto_9
                catch (ProtoAdapter$EnumConstantNotFoundException e) {
                    Long v4 = Long.valueOf(((long) e.value), v7);
                    v0.addUnknownField(((ShapeEntity$ShapeArgs) v3), FieldEncoding.VARINT, v4);
                    // loop back -> :goto_9
                    p0.endMessage(v1, v2);
                    ShapeEntity p0 = v0.build();
                    return p0;
                }
            }
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.ShapeEntity p1) {
            if (p1.type != 0) {
                ShapeEntity$ShapeType.ADAPTER.encodeWithTag(p0, 1, p1.type);
            }
            if (p1.styles != 0) {
                ShapeEntity$ShapeStyle.ADAPTER.encodeWithTag(p0, 10, p1.styles);
            }
            if (p1.transform != 0) {
                Transform.ADAPTER.encodeWithTag(p0, 11, p1.transform);
            }
            if (p1.shape != 0) {
                ShapeEntity$ShapeArgs.ADAPTER.encodeWithTag(p0, 2, p1.shape);
            }
            if (p1.rect != 0) {
                ShapeEntity$RectArgs.ADAPTER.encodeWithTag(p0, 3, p1.rect);
            }
            if (p1.ellipse != 0) {
                ShapeEntity$EllipseArgs.ADAPTER.encodeWithTag(p0, 4, p1.ellipse);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((ShapeEntity) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.ShapeEntity p0) {
            if (p0.type != 0) {
                int v0 = ShapeEntity$ShapeType.ADAPTER.encodedSizeWithTag(1, p0.type);
            } else {
            }
            if (p0.styles != 0) {
                int v2 = ShapeEntity$ShapeStyle.ADAPTER.encodedSizeWithTag(10, p0.styles);
            } else {
            }
            if (p0.transform != 0) {
                int v2 = Transform.ADAPTER.encodedSizeWithTag(11, p0.transform);
            } else {
            }
            if (p0.shape != 0) {
                int v2 = ShapeEntity$ShapeArgs.ADAPTER.encodedSizeWithTag(2, p0.shape);
            } else {
            }
            if (p0.rect != 0) {
                int v2 = ShapeEntity$RectArgs.ADAPTER.encodedSizeWithTag(3, p0.rect);
            } else {
            }
            if (p0.ellipse != 0) {
                int v1 = ShapeEntity$EllipseArgs.ADAPTER.encodedSizeWithTag(4, p0.ellipse);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return ((((((0 + 0) + 0) + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((ShapeEntity) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity redact(com.opensource.svgaplayer.proto.ShapeEntity p0) {
            ShapeEntity$Builder p0 = p0.newBuilder();
            if (p0.styles != 0) {
                Object v0 = ShapeEntity$ShapeStyle.ADAPTER.redact(p0.styles);
                p0.styles = ((ShapeEntity$ShapeStyle) v0);
            }
            if (p0.transform != 0) {
                Object v0 = Transform.ADAPTER.redact(p0.transform);
                p0.transform = ((Transform) v0);
            }
            if (p0.shape != 0) {
                Object v0 = ShapeEntity$ShapeArgs.ADAPTER.redact(p0.shape);
                p0.shape = ((ShapeEntity$ShapeArgs) v0);
            }
            if (p0.rect != 0) {
                Object v0 = ShapeEntity$RectArgs.ADAPTER.redact(p0.rect);
                p0.rect = ((ShapeEntity$RectArgs) v0);
            }
            if (p0.ellipse != 0) {
                Object v0 = ShapeEntity$EllipseArgs.ADAPTER.redact(p0.ellipse);
                p0.ellipse = ((ShapeEntity$EllipseArgs) v0);
            }
            p0.clearUnknownFields();
            ShapeEntity p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            ShapeEntity p0 = this.redact(((ShapeEntity) p0));
            return p0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$RectArgs ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/ShapeEntity$RectArgs;Lcom/opensource/svgaplayer/proto/ShapeEntity$RectArgs$Builder;>;
    public final class ShapeEntity$RectArgs extends com.squareup.wire.Message {
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final Float DEFAULT_CORNERRADIUS;
        public static final Float DEFAULT_HEIGHT;
        public static final Float DEFAULT_WIDTH;
        public static final Float DEFAULT_X;
        public static final Float DEFAULT_Y;
        private static final long serialVersionUID;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
        public final Float cornerRadius;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
        public final Float height;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float width;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
        public final Float x;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
        public final Float y;

        static {
            ShapeEntity$RectArgs$ProtoAdapter_RectArgs v0 = new ShapeEntity$RectArgs$ProtoAdapter_RectArgs();
            ShapeEntity$RectArgs.ADAPTER = v0;
            Float v0 = Float.valueOf(0);
            ShapeEntity$RectArgs.DEFAULT_X = v0;
            ShapeEntity$RectArgs.DEFAULT_Y = v0;
            ShapeEntity$RectArgs.DEFAULT_WIDTH = v0;
            ShapeEntity$RectArgs.DEFAULT_HEIGHT = v0;
            ShapeEntity$RectArgs.DEFAULT_CORNERRADIUS = v0;
        }

        public ShapeEntity$RectArgs(Float p0, Float p1, Float p2, Float p3, Float p4) {
            this.<init>(p0, p1, p2, p3, p4, ByteString.EMPTY);
        }

        public ShapeEntity$RectArgs(Float p0, Float p1, Float p2, Float p3, Float p4, okio.ByteString p5) {
            super(ShapeEntity$RectArgs.ADAPTER, p5);
            this.x = p0;
            this.y = p1;
            this.width = p2;
            this.height = p3;
            this.cornerRadius = p4;
        }

        public boolean equals(Object p0) {
            if (p0 == this) {
                return 1;
            }
            if ((p0 instanceof ShapeEntity$RectArgs) == 0) {
                return 0;
            }
            ByteString v1 = this.unknownFields();
            ByteString v3 = ((ShapeEntity$RectArgs) p0).unknownFields();
            boolean v1 = v1.equals(v3);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.x, ((ShapeEntity$RectArgs) p0).x);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.y, ((ShapeEntity$RectArgs) p0).y);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.width, ((ShapeEntity$RectArgs) p0).width);
                        if (v1 != 0) {
                            boolean v1 = Internal.equals(this.height, ((ShapeEntity$RectArgs) p0).height);
                            if (v1 != 0) {
                                boolean p0 = Internal.equals(this.cornerRadius, ((ShapeEntity$RectArgs) p0).cornerRadius);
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
                    int v1 = this.height.hashCode();
                } else {
                }
                if (this.cornerRadius != 0) {
                    int v2 = this.cornerRadius.hashCode();
                }
                this.hashCode = ((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
            }
            return ((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs$Builder newBuilder() {
            ShapeEntity$RectArgs$Builder v0 = new ShapeEntity$RectArgs$Builder();
            v0.x = this.x;
            v0.y = this.y;
            v0.width = this.width;
            v0.height = this.height;
            v0.cornerRadius = this.cornerRadius;
            ByteString v1 = this.unknownFields();
            v0.addUnknownFields(v1);
            return v0;
        }

        public com.squareup.wire.Message$Builder newBuilder() {
            ShapeEntity$RectArgs$Builder v0 = this.newBuilder();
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
            if (this.cornerRadius != 0) {
                v0.append(", cornerRadius=");
                v0.append(this.cornerRadius);
            }
            StringBuilder v0 = v0.replace(0, 2, "RectArgs{");
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$RectArgs$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/ShapeEntity$RectArgs;Lcom/opensource/svgaplayer/proto/ShapeEntity$RectArgs$Builder;>;
    public final class ShapeEntity$RectArgs$Builder extends com.squareup.wire.Message$Builder {
        public Float cornerRadius;
        public Float height;
        public Float width;
        public Float x;
        public Float y;

        public ShapeEntity$RectArgs$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs build() {
            ByteString v6 = this.buildUnknownFields();
            new ShapeEntity$RectArgs().<init>(this.x, this.y, this.width, this.height, this.cornerRadius, v6);
            return new ShapeEntity$RectArgs();
        }

        public com.squareup.wire.Message build() {
            ShapeEntity$RectArgs v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs$Builder cornerRadius(Float p0) {
            this.cornerRadius = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs$Builder height(Float p0) {
            this.height = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs$Builder width(Float p0) {
            this.width = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs$Builder x(Float p0) {
            this.x = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs$Builder y(Float p0) {
            this.y = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$RectArgs$ProtoAdapter_RectArgs ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/ShapeEntity$RectArgs;>;
    final class ShapeEntity$RectArgs$ProtoAdapter_RectArgs extends com.squareup.wire.ProtoAdapter {
        ShapeEntity$RectArgs$ProtoAdapter_RectArgs() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity$RectArgs.class);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$RectArgs$Builder v0 = new ShapeEntity$RectArgs$Builder();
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
                                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                                v0.cornerRadius(((Float) v3));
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
            ShapeEntity$RectArgs p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$RectArgs p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.ShapeEntity$RectArgs p1) {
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
            if (p1.cornerRadius != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 5, p1.cornerRadius);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((ShapeEntity$RectArgs) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.ShapeEntity$RectArgs p0) {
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
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, p0.height);
            } else {
            }
            if (p0.cornerRadius != 0) {
                int v1 = ProtoAdapter.FLOAT.encodedSizeWithTag(5, p0.cornerRadius);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (((((0 + 0) + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((ShapeEntity$RectArgs) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$RectArgs redact(com.opensource.svgaplayer.proto.ShapeEntity$RectArgs p0) {
            ShapeEntity$RectArgs$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            ShapeEntity$RectArgs p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            ShapeEntity$RectArgs p0 = this.redact(((ShapeEntity$RectArgs) p0));
            return p0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeArgs ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeArgs;Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeArgs$Builder;>;
    public final class ShapeEntity$ShapeArgs extends com.squareup.wire.Message {
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final String DEFAULT_D;
        private static final long serialVersionUID;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String d;

        static {
            ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs v0 = new ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs();
            ShapeEntity$ShapeArgs.ADAPTER = v0;
        }

        public ShapeEntity$ShapeArgs(String p0) {
            super(p0, ByteString.EMPTY);
        }

        public ShapeEntity$ShapeArgs(String p0, okio.ByteString p1) {
            super(ShapeEntity$ShapeArgs.ADAPTER, p1);
            this.d = p0;
        }

        public boolean equals(Object p0) {
            if (p0 == this) {
                return 1;
            }
            if ((p0 instanceof ShapeEntity$ShapeArgs) == 0) {
                return 0;
            }
            ByteString v1 = this.unknownFields();
            ByteString v3 = ((ShapeEntity$ShapeArgs) p0).unknownFields();
            boolean v1 = v1.equals(v3);
            if (v1 != 0) {
                boolean p0 = Internal.equals(this.d, ((ShapeEntity$ShapeArgs) p0).d);
                if (p0 != 0) {
                } else {
                }
                return 0;
            }
        }

        public int hashCode() {
            if (this.hashCode == 0) {
                ByteString v0 = this.unknownFields();
                int v0 = v0.hashCode();
                if (this.d != 0) {
                    int v1 = this.d.hashCode();
                } else {
                }
                this.hashCode = ((v0 * 37) + 0);
            }
            return ((v0 * 37) + 0);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs$Builder newBuilder() {
            ShapeEntity$ShapeArgs$Builder v0 = new ShapeEntity$ShapeArgs$Builder();
            v0.d = this.d;
            ByteString v1 = this.unknownFields();
            v0.addUnknownFields(v1);
            return v0;
        }

        public com.squareup.wire.Message$Builder newBuilder() {
            ShapeEntity$ShapeArgs$Builder v0 = this.newBuilder();
            return v0;
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            if (this.d != 0) {
                v0.append(", d=");
                v0.append(this.d);
            }
            StringBuilder v0 = v0.replace(0, 2, "ShapeArgs{");
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeArgs$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeArgs;Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeArgs$Builder;>;
    public final class ShapeEntity$ShapeArgs$Builder extends com.squareup.wire.Message$Builder {
        public String d;

        public ShapeEntity$ShapeArgs$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs build() {
            ByteString v2 = this.buildUnknownFields();
            ShapeEntity$ShapeArgs v0 = new ShapeEntity$ShapeArgs(this.d, v2);
            return v0;
        }

        public com.squareup.wire.Message build() {
            ShapeEntity$ShapeArgs v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs$Builder d(String p0) {
            this.d = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeArgs;>;
    final class ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs extends com.squareup.wire.ProtoAdapter {
        ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity$ShapeArgs.class);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$ShapeArgs$Builder v0 = new ShapeEntity$ShapeArgs$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                if (v3 != 1) {
                    FieldEncoding v4 = p0.peekFieldEncoding();
                    ProtoAdapter v5 = v4.rawProtoAdapter();
                    Object v5 = v5.decode(p0);
                    v0.addUnknownField(v3, v4, v5);
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.STRING.decode(p0);
                v0.d(((String) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            ShapeEntity$ShapeArgs p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$ShapeArgs p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs p1) {
            if (p1.d != 0) {
                ProtoAdapter.STRING.encodeWithTag(p0, 1, p1.d);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((ShapeEntity$ShapeArgs) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs p0) {
            if (p0.d != 0) {
                int v0 = ProtoAdapter.STRING.encodedSizeWithTag(1, p0.d);
            } else {
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (0 + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((ShapeEntity$ShapeArgs) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs redact(com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs p0) {
            ShapeEntity$ShapeArgs$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            ShapeEntity$ShapeArgs p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            ShapeEntity$ShapeArgs p0 = this.redact(((ShapeEntity$ShapeArgs) p0));
            return p0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle;Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$Builder;>;
    public final class ShapeEntity$ShapeStyle extends com.squareup.wire.Message {
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap DEFAULT_LINECAP;
        public static final Float DEFAULT_LINEDASHI;
        public static final Float DEFAULT_LINEDASHII;
        public static final Float DEFAULT_LINEDASHIII;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin DEFAULT_LINEJOIN;
        public static final Float DEFAULT_MITERLIMIT;
        public static final Float DEFAULT_STROKEWIDTH;
        private static final long serialVersionUID;
        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER", tag = 1)
        public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor fill;
        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap#ADAPTER", tag = 4)
        public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap lineCap;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 7)
        public final Float lineDashI;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 8)
        public final Float lineDashII;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 9)
        public final Float lineDashIII;
        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin#ADAPTER", tag = 5)
        public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin lineJoin;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
        public final Float miterLimit;
        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER", tag = 2)
        public final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor stroke;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float strokeWidth;

        static {
            ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle v0 = new ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle();
            ShapeEntity$ShapeStyle.ADAPTER = v0;
            Float v0 = Float.valueOf(0);
            ShapeEntity$ShapeStyle.DEFAULT_STROKEWIDTH = v0;
            ShapeEntity$ShapeStyle.DEFAULT_LINECAP = ShapeEntity$ShapeStyle$LineCap.LineCap_BUTT;
            ShapeEntity$ShapeStyle.DEFAULT_LINEJOIN = ShapeEntity$ShapeStyle$LineJoin.LineJoin_MITER;
            ShapeEntity$ShapeStyle.DEFAULT_MITERLIMIT = v0;
            ShapeEntity$ShapeStyle.DEFAULT_LINEDASHI = v0;
            ShapeEntity$ShapeStyle.DEFAULT_LINEDASHII = v0;
            ShapeEntity$ShapeStyle.DEFAULT_LINEDASHIII = v0;
        }

        public ShapeEntity$ShapeStyle(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p1, Float p2, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap p3, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin p4, Float p5, Float p6, Float p7, Float p8) {
            this.<init>(p0, p1, p2, p3, p4, p5, p6, p7, p8, ByteString.EMPTY);
        }

        public ShapeEntity$ShapeStyle(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p1, Float p2, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap p3, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin p4, Float p5, Float p6, Float p7, Float p8, okio.ByteString p9) {
            super(ShapeEntity$ShapeStyle.ADAPTER, p9);
            this.fill = p0;
            this.stroke = p1;
            this.strokeWidth = p2;
            this.lineCap = p3;
            this.lineJoin = p4;
            this.miterLimit = p5;
            this.lineDashI = p6;
            this.lineDashII = p7;
            this.lineDashIII = p8;
        }

        public boolean equals(Object p0) {
            if (p0 == this) {
                return 1;
            }
            if ((p0 instanceof ShapeEntity$ShapeStyle) == 0) {
                return 0;
            }
            ByteString v1 = this.unknownFields();
            ByteString v3 = ((ShapeEntity$ShapeStyle) p0).unknownFields();
            boolean v1 = v1.equals(v3);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.fill, ((ShapeEntity$ShapeStyle) p0).fill);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.stroke, ((ShapeEntity$ShapeStyle) p0).stroke);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.strokeWidth, ((ShapeEntity$ShapeStyle) p0).strokeWidth);
                        if (v1 != 0) {
                            boolean v1 = Internal.equals(this.lineCap, ((ShapeEntity$ShapeStyle) p0).lineCap);
                            if (v1 != 0) {
                                boolean v1 = Internal.equals(this.lineJoin, ((ShapeEntity$ShapeStyle) p0).lineJoin);
                                if (v1 != 0) {
                                    boolean v1 = Internal.equals(this.miterLimit, ((ShapeEntity$ShapeStyle) p0).miterLimit);
                                    if (v1 != 0) {
                                    boolean v1 = Internal.equals(this.lineDashI, ((ShapeEntity$ShapeStyle) p0).lineDashI);
                                    if (v1 != 0) {
                                    boolean v1 = Internal.equals(this.lineDashII, ((ShapeEntity$ShapeStyle) p0).lineDashII);
                                    if (v1 == 0) { /* -> :cond_75 */ }
                                    boolean p0 = Internal.equals(this.lineDashIII, ((ShapeEntity$ShapeStyle) p0).lineDashIII);
                                    if (p0 == 0) { /* -> :cond_75 */ }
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
        }

        public int hashCode() {
            if (this.hashCode == 0) {
                ByteString v0 = this.unknownFields();
                int v0 = v0.hashCode();
                if (this.fill != 0) {
                    int v1 = this.fill.hashCode();
                } else {
                }
                if (this.stroke != 0) {
                    int v1 = this.stroke.hashCode();
                } else {
                }
                if (this.strokeWidth != 0) {
                    int v1 = this.strokeWidth.hashCode();
                } else {
                }
                if (this.lineCap != 0) {
                    int v1 = this.lineCap.hashCode();
                } else {
                }
                if (this.lineJoin != 0) {
                    int v1 = this.lineJoin.hashCode();
                } else {
                }
                if (this.miterLimit != 0) {
                    int v1 = this.miterLimit.hashCode();
                } else {
                }
                if (this.lineDashI != 0) {
                    int v1 = this.lineDashI.hashCode();
                } else {
                }
                if (this.lineDashII != 0) {
                    int v1 = this.lineDashII.hashCode();
                } else {
                }
                if (this.lineDashIII != 0) {
                    int v2 = this.lineDashIII.hashCode();
                }
                this.hashCode = ((((((((((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
            }
            return ((((((((((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder newBuilder() {
            ShapeEntity$ShapeStyle$Builder v0 = new ShapeEntity$ShapeStyle$Builder();
            v0.fill = this.fill;
            v0.stroke = this.stroke;
            v0.strokeWidth = this.strokeWidth;
            v0.lineCap = this.lineCap;
            v0.lineJoin = this.lineJoin;
            v0.miterLimit = this.miterLimit;
            v0.lineDashI = this.lineDashI;
            v0.lineDashII = this.lineDashII;
            v0.lineDashIII = this.lineDashIII;
            ByteString v1 = this.unknownFields();
            v0.addUnknownFields(v1);
            return v0;
        }

        public com.squareup.wire.Message$Builder newBuilder() {
            ShapeEntity$ShapeStyle$Builder v0 = this.newBuilder();
            return v0;
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            if (this.fill != 0) {
                v0.append(", fill=");
                v0.append(this.fill);
            }
            if (this.stroke != 0) {
                v0.append(", stroke=");
                v0.append(this.stroke);
            }
            if (this.strokeWidth != 0) {
                v0.append(", strokeWidth=");
                v0.append(this.strokeWidth);
            }
            if (this.lineCap != 0) {
                v0.append(", lineCap=");
                v0.append(this.lineCap);
            }
            if (this.lineJoin != 0) {
                v0.append(", lineJoin=");
                v0.append(this.lineJoin);
            }
            if (this.miterLimit != 0) {
                v0.append(", miterLimit=");
                v0.append(this.miterLimit);
            }
            if (this.lineDashI != 0) {
                v0.append(", lineDashI=");
                v0.append(this.lineDashI);
            }
            if (this.lineDashII != 0) {
                v0.append(", lineDashII=");
                v0.append(this.lineDashII);
            }
            if (this.lineDashIII != 0) {
                v0.append(", lineDashIII=");
                v0.append(this.lineDashIII);
            }
            StringBuilder v0 = v0.replace(0, 2, "ShapeStyle{");
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle;Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$Builder;>;
    public final class ShapeEntity$ShapeStyle$Builder extends com.squareup.wire.Message$Builder {
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor fill;
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap lineCap;
        public Float lineDashI;
        public Float lineDashII;
        public Float lineDashIII;
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin lineJoin;
        public Float miterLimit;
        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor stroke;
        public Float strokeWidth;

        public ShapeEntity$ShapeStyle$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle build() {
            ByteString v10 = this.buildUnknownFields();
            new ShapeEntity$ShapeStyle().<init>(this.fill, this.stroke, this.strokeWidth, this.lineCap, this.lineJoin, this.miterLimit, this.lineDashI, this.lineDashII, this.lineDashIII, v10);
            return new ShapeEntity$ShapeStyle();
        }

        public com.squareup.wire.Message build() {
            ShapeEntity$ShapeStyle v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder fill(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0) {
            this.fill = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder lineCap(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap p0) {
            this.lineCap = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder lineDashI(Float p0) {
            this.lineDashI = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder lineDashII(Float p0) {
            this.lineDashII = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder lineDashIII(Float p0) {
            this.lineDashIII = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder lineJoin(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin p0) {
            this.lineJoin = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder miterLimit(Float p0) {
            this.miterLimit = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder stroke(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0) {
            this.stroke = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$Builder strokeWidth(Float p0) {
            this.strokeWidth = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$LineCap ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$LineCap;>;Lcom/squareup/wire/WireEnum;
    public final enum ShapeEntity$ShapeStyle$LineCap implements com.squareup.wire.WireEnum {
        private static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap[] $VALUES;
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap LineCap_BUTT;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap LineCap_ROUND;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap LineCap_SQUARE;
        private final int value;

        static {
            ShapeEntity$ShapeStyle$LineCap v0 = new ShapeEntity$ShapeStyle$LineCap("LineCap_BUTT", 0, 0);
            ShapeEntity$ShapeStyle$LineCap.LineCap_BUTT = v0;
            ShapeEntity$ShapeStyle$LineCap v1 = new ShapeEntity$ShapeStyle$LineCap("LineCap_ROUND", 1, 1);
            ShapeEntity$ShapeStyle$LineCap.LineCap_ROUND = v1;
            ShapeEntity$ShapeStyle$LineCap v3 = new ShapeEntity$ShapeStyle$LineCap("LineCap_SQUARE", 2, 2);
            ShapeEntity$ShapeStyle$LineCap.LineCap_SQUARE = v3;
            new ShapeEntity$ShapeStyle$LineCap[][3][0] = v0;
            new ShapeEntity$ShapeStyle$LineCap[][3][1] = v1;
            new ShapeEntity$ShapeStyle$LineCap[][3][2] = v3;
            ShapeEntity$ShapeStyle$LineCap.$VALUES = new ShapeEntity$ShapeStyle$LineCap[][3];
            RuntimeEnumAdapter v0 = ProtoAdapter.newEnumAdapter(ShapeEntity$ShapeStyle$LineCap.class);
            ShapeEntity$ShapeStyle$LineCap.ADAPTER = v0;
        }

        // Signature: (I)V
        private ShapeEntity$ShapeStyle$LineCap(String p0, int p1, int p2) {
            super(p0, p1);
            this.value = p2;
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap fromValue(int p0) {
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 != 2) {
                        return 0;
                    }
                    return ShapeEntity$ShapeStyle$LineCap.LineCap_SQUARE;
                }
                return ShapeEntity$ShapeStyle$LineCap.LineCap_ROUND;
            }
            return ShapeEntity$ShapeStyle$LineCap.LineCap_BUTT;
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap valueOf(String p0) {
            Enum p0 = Enum.valueOf(ShapeEntity$ShapeStyle$LineCap.class, p0);
            return ((ShapeEntity$ShapeStyle$LineCap) p0);
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap[] values() {
            Object v0 = ShapeEntity$ShapeStyle$LineCap.$VALUES.clone();
            return ((ShapeEntity$ShapeStyle$LineCap[]) v0);
        }

        public int getValue() {
            return this.value;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$LineJoin ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$LineJoin;>;Lcom/squareup/wire/WireEnum;
    public final enum ShapeEntity$ShapeStyle$LineJoin implements com.squareup.wire.WireEnum {
        private static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin[] $VALUES;
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin LineJoin_BEVEL;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin LineJoin_MITER;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin LineJoin_ROUND;
        private final int value;

        static {
            ShapeEntity$ShapeStyle$LineJoin v0 = new ShapeEntity$ShapeStyle$LineJoin("LineJoin_MITER", 0, 0);
            ShapeEntity$ShapeStyle$LineJoin.LineJoin_MITER = v0;
            ShapeEntity$ShapeStyle$LineJoin v1 = new ShapeEntity$ShapeStyle$LineJoin("LineJoin_ROUND", 1, 1);
            ShapeEntity$ShapeStyle$LineJoin.LineJoin_ROUND = v1;
            ShapeEntity$ShapeStyle$LineJoin v3 = new ShapeEntity$ShapeStyle$LineJoin("LineJoin_BEVEL", 2, 2);
            ShapeEntity$ShapeStyle$LineJoin.LineJoin_BEVEL = v3;
            new ShapeEntity$ShapeStyle$LineJoin[][3][0] = v0;
            new ShapeEntity$ShapeStyle$LineJoin[][3][1] = v1;
            new ShapeEntity$ShapeStyle$LineJoin[][3][2] = v3;
            ShapeEntity$ShapeStyle$LineJoin.$VALUES = new ShapeEntity$ShapeStyle$LineJoin[][3];
            RuntimeEnumAdapter v0 = ProtoAdapter.newEnumAdapter(ShapeEntity$ShapeStyle$LineJoin.class);
            ShapeEntity$ShapeStyle$LineJoin.ADAPTER = v0;
        }

        // Signature: (I)V
        private ShapeEntity$ShapeStyle$LineJoin(String p0, int p1, int p2) {
            super(p0, p1);
            this.value = p2;
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin fromValue(int p0) {
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 != 2) {
                        return 0;
                    }
                    return ShapeEntity$ShapeStyle$LineJoin.LineJoin_BEVEL;
                }
                return ShapeEntity$ShapeStyle$LineJoin.LineJoin_ROUND;
            }
            return ShapeEntity$ShapeStyle$LineJoin.LineJoin_MITER;
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin valueOf(String p0) {
            Enum p0 = Enum.valueOf(ShapeEntity$ShapeStyle$LineJoin.class, p0);
            return ((ShapeEntity$ShapeStyle$LineJoin) p0);
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin[] values() {
            Object v0 = ShapeEntity$ShapeStyle$LineJoin.$VALUES.clone();
            return ((ShapeEntity$ShapeStyle$LineJoin[]) v0);
        }

        public int getValue() {
            return this.value;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle;>;
    final class ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle extends com.squareup.wire.ProtoAdapter {
        ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity$ShapeStyle.class);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$ShapeStyle$Builder v0 = new ShapeEntity$ShapeStyle$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                switch (v3) {
                    case 1: /* branch -> @0xa1 */ break;
                    case 2: /* branch -> @0x94 */ break;
                    case 3: /* branch -> @0x87 */ break;
                    case 4: /* branch -> @0x6d */ break;
                    case 5: /* branch -> @0x53 */ break;
                    case 6: /* branch -> @0x47 */ break;
                    case 7: /* branch -> @0x3b */ break;
                    case 8: /* branch -> @0x2f */ break;
                    case 9: /* branch -> @0x23 */ break;
                }
                FieldEncoding v4 = p0.peekFieldEncoding();
                ProtoAdapter v5 = v4.rawProtoAdapter();
                Object v5 = v5.decode(p0);
                v0.addUnknownField(v3, v4, v5);
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.lineDashIII(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.lineDashII(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.lineDashI(((Float) v3));
                // loop back -> :goto_9
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.miterLimit(((Float) v3));
                // loop back -> :goto_9
                try {
                    Object v4 = ShapeEntity$ShapeStyle$LineJoin.ADAPTER.decode(p0);
                    v0.lineJoin(((ShapeEntity$ShapeStyle$LineJoin) v4));
                }
                // loop back -> :goto_9
                catch (ProtoAdapter$EnumConstantNotFoundException e) {
                    Long v4 = Long.valueOf(((long) e.value), v7);
                    v0.addUnknownField(((Float) v3), FieldEncoding.VARINT, v4);
                    // loop back -> :goto_9
                    try {
                        Object v4 = ShapeEntity$ShapeStyle$LineCap.ADAPTER.decode(p0);
                        v0.lineCap(((ShapeEntity$ShapeStyle$LineCap) v4));
                    }
                    // loop back -> :goto_9
                    catch (ProtoAdapter$EnumConstantNotFoundException e) {
                        Long v4 = Long.valueOf(((long) e.value), v7);
                        v0.addUnknownField(((Float) v3), FieldEncoding.VARINT, v4);
                        // loop back -> :goto_9
                        Object v3 = ProtoAdapter.FLOAT.decode(p0);
                        v0.strokeWidth(((Float) v3));
                        // loop back -> :goto_9
                        Object v3 = ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.decode(p0);
                        v0.stroke(((ShapeEntity$ShapeStyle$RGBAColor) v3));
                        // loop back -> :goto_9
                        Object v3 = ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.decode(p0);
                        v0.fill(((ShapeEntity$ShapeStyle$RGBAColor) v3));
                        // loop back -> :goto_9
                        p0.endMessage(v1, v2);
                        ShapeEntity$ShapeStyle p0 = v0.build();
                        return p0;
                    }
                }
            }
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$ShapeStyle p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle p1) {
            if (p1.fill != 0) {
                ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.encodeWithTag(p0, 1, p1.fill);
            }
            if (p1.stroke != 0) {
                ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.encodeWithTag(p0, 2, p1.stroke);
            }
            if (p1.strokeWidth != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 3, p1.strokeWidth);
            }
            if (p1.lineCap != 0) {
                ShapeEntity$ShapeStyle$LineCap.ADAPTER.encodeWithTag(p0, 4, p1.lineCap);
            }
            if (p1.lineJoin != 0) {
                ShapeEntity$ShapeStyle$LineJoin.ADAPTER.encodeWithTag(p0, 5, p1.lineJoin);
            }
            if (p1.miterLimit != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 6, p1.miterLimit);
            }
            if (p1.lineDashI != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 7, p1.lineDashI);
            }
            if (p1.lineDashII != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 8, p1.lineDashII);
            }
            if (p1.lineDashIII != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 9, p1.lineDashIII);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((ShapeEntity$ShapeStyle) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle p0) {
            if (p0.fill != 0) {
                int v0 = ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.encodedSizeWithTag(1, p0.fill);
            } else {
            }
            if (p0.stroke != 0) {
                int v2 = ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.encodedSizeWithTag(2, p0.stroke);
            } else {
            }
            if (p0.strokeWidth != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, p0.strokeWidth);
            } else {
            }
            if (p0.lineCap != 0) {
                int v2 = ShapeEntity$ShapeStyle$LineCap.ADAPTER.encodedSizeWithTag(4, p0.lineCap);
            } else {
            }
            if (p0.lineJoin != 0) {
                int v2 = ShapeEntity$ShapeStyle$LineJoin.ADAPTER.encodedSizeWithTag(5, p0.lineJoin);
            } else {
            }
            if (p0.miterLimit != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(6, p0.miterLimit);
            } else {
            }
            if (p0.lineDashI != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(7, p0.lineDashI);
            } else {
            }
            if (p0.lineDashII != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(8, p0.lineDashII);
            } else {
            }
            if (p0.lineDashIII != 0) {
                int v1 = ProtoAdapter.FLOAT.encodedSizeWithTag(9, p0.lineDashIII);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (((((((((0 + 0) + 0) + 0) + 0) + 0) + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((ShapeEntity$ShapeStyle) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle redact(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle p0) {
            ShapeEntity$ShapeStyle$Builder p0 = p0.newBuilder();
            if (p0.fill != 0) {
                Object v0 = ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.redact(p0.fill);
                p0.fill = ((ShapeEntity$ShapeStyle$RGBAColor) v0);
            }
            if (p0.stroke != 0) {
                Object v0 = ShapeEntity$ShapeStyle$RGBAColor.ADAPTER.redact(p0.stroke);
                p0.stroke = ((ShapeEntity$ShapeStyle$RGBAColor) v0);
            }
            p0.clearUnknownFields();
            ShapeEntity$ShapeStyle p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            ShapeEntity$ShapeStyle p0 = this.redact(((ShapeEntity$ShapeStyle) p0));
            return p0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$RGBAColor ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$RGBAColor;Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$RGBAColor$Builder;>;
    public final class ShapeEntity$ShapeStyle$RGBAColor extends com.squareup.wire.Message {
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final Float DEFAULT_A;
        public static final Float DEFAULT_B;
        public static final Float DEFAULT_G;
        public static final Float DEFAULT_R;
        private static final long serialVersionUID;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
        public final Float a;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float b;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
        public final Float g;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
        public final Float r;

        static {
            ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor v0 = new ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor();
            ShapeEntity$ShapeStyle$RGBAColor.ADAPTER = v0;
            Float v0 = Float.valueOf(0);
            ShapeEntity$ShapeStyle$RGBAColor.DEFAULT_R = v0;
            ShapeEntity$ShapeStyle$RGBAColor.DEFAULT_G = v0;
            ShapeEntity$ShapeStyle$RGBAColor.DEFAULT_B = v0;
            ShapeEntity$ShapeStyle$RGBAColor.DEFAULT_A = v0;
        }

        public ShapeEntity$ShapeStyle$RGBAColor(Float p0, Float p1, Float p2, Float p3) {
            this.<init>(p0, p1, p2, p3, ByteString.EMPTY);
        }

        public ShapeEntity$ShapeStyle$RGBAColor(Float p0, Float p1, Float p2, Float p3, okio.ByteString p4) {
            super(ShapeEntity$ShapeStyle$RGBAColor.ADAPTER, p4);
            this.r = p0;
            this.g = p1;
            this.b = p2;
            this.a = p3;
        }

        public boolean equals(Object p0) {
            if (p0 == this) {
                return 1;
            }
            if ((p0 instanceof ShapeEntity$ShapeStyle$RGBAColor) == 0) {
                return 0;
            }
            ByteString v1 = this.unknownFields();
            ByteString v3 = ((ShapeEntity$ShapeStyle$RGBAColor) p0).unknownFields();
            boolean v1 = v1.equals(v3);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.r, ((ShapeEntity$ShapeStyle$RGBAColor) p0).r);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.g, ((ShapeEntity$ShapeStyle$RGBAColor) p0).g);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.b, ((ShapeEntity$ShapeStyle$RGBAColor) p0).b);
                        if (v1 != 0) {
                            boolean p0 = Internal.equals(this.a, ((ShapeEntity$ShapeStyle$RGBAColor) p0).a);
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
                if (this.r != 0) {
                    int v1 = this.r.hashCode();
                } else {
                }
                if (this.g != 0) {
                    int v1 = this.g.hashCode();
                } else {
                }
                if (this.b != 0) {
                    int v1 = this.b.hashCode();
                } else {
                }
                if (this.a != 0) {
                    int v2 = this.a.hashCode();
                }
                this.hashCode = ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
            }
            return ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor$Builder newBuilder() {
            ShapeEntity$ShapeStyle$RGBAColor$Builder v0 = new ShapeEntity$ShapeStyle$RGBAColor$Builder();
            v0.r = this.r;
            v0.g = this.g;
            v0.b = this.b;
            v0.a = this.a;
            ByteString v1 = this.unknownFields();
            v0.addUnknownFields(v1);
            return v0;
        }

        public com.squareup.wire.Message$Builder newBuilder() {
            ShapeEntity$ShapeStyle$RGBAColor$Builder v0 = this.newBuilder();
            return v0;
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            if (this.r != 0) {
                v0.append(", r=");
                v0.append(this.r);
            }
            if (this.g != 0) {
                v0.append(", g=");
                v0.append(this.g);
            }
            if (this.b != 0) {
                v0.append(", b=");
                v0.append(this.b);
            }
            if (this.a != 0) {
                v0.append(", a=");
                v0.append(this.a);
            }
            StringBuilder v0 = v0.replace(0, 2, "RGBAColor{");
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$RGBAColor$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$RGBAColor;Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$RGBAColor$Builder;>;
    public final class ShapeEntity$ShapeStyle$RGBAColor$Builder extends com.squareup.wire.Message$Builder {
        public Float a;
        public Float b;
        public Float g;
        public Float r;

        public ShapeEntity$ShapeStyle$RGBAColor$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor$Builder a(Float p0) {
            this.a = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor$Builder b(Float p0) {
            this.b = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor build() {
            ByteString v5 = this.buildUnknownFields();
            new ShapeEntity$ShapeStyle$RGBAColor().<init>(this.r, this.g, this.b, this.a, v5);
            return new ShapeEntity$ShapeStyle$RGBAColor();
        }

        public com.squareup.wire.Message build() {
            ShapeEntity$ShapeStyle$RGBAColor v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor$Builder g(Float p0) {
            this.g = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor$Builder r(Float p0) {
            this.r = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$RGBAColor;>;
    final class ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor extends com.squareup.wire.ProtoAdapter {
        ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity$ShapeStyle$RGBAColor.class);
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$ShapeStyle$RGBAColor$Builder v0 = new ShapeEntity$ShapeStyle$RGBAColor$Builder();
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
                            v0.a(((Float) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = ProtoAdapter.FLOAT.decode(p0);
                        v0.b(((Float) v3));
                        // loop back -> :goto_9
                    }
                    Object v3 = ProtoAdapter.FLOAT.decode(p0);
                    v0.g(((Float) v3));
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.r(((Float) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            ShapeEntity$ShapeStyle$RGBAColor p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            ShapeEntity$ShapeStyle$RGBAColor p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p1) {
            if (p1.r != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 1, p1.r);
            }
            if (p1.g != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 2, p1.g);
            }
            if (p1.b != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 3, p1.b);
            }
            if (p1.a != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 4, p1.a);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((ShapeEntity$ShapeStyle$RGBAColor) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0) {
            if (p0.r != 0) {
                int v0 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, p0.r);
            } else {
            }
            if (p0.g != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, p0.g);
            } else {
            }
            if (p0.b != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, p0.b);
            } else {
            }
            if (p0.a != 0) {
                int v1 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, p0.a);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return ((((0 + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((ShapeEntity$ShapeStyle$RGBAColor) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor redact(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0) {
            ShapeEntity$ShapeStyle$RGBAColor$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            ShapeEntity$ShapeStyle$RGBAColor p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            ShapeEntity$ShapeStyle$RGBAColor p0 = this.redact(((ShapeEntity$ShapeStyle$RGBAColor) p0));
            return p0;
        }

    }

    // === Inner / Anonymous Class: ShapeEntity$ShapeType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeType;>;Lcom/squareup/wire/WireEnum;
    public final enum ShapeEntity$ShapeType implements com.squareup.wire.WireEnum {
        private static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType[] $VALUES;
        public static final com.squareup.wire.ProtoAdapter ADAPTER;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType ELLIPSE;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType KEEP;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType RECT;
        public static final com.opensource.svgaplayer.proto.ShapeEntity$ShapeType SHAPE;
        private final int value;

        static {
            ShapeEntity$ShapeType v0 = new ShapeEntity$ShapeType("SHAPE", 0, 0);
            ShapeEntity$ShapeType.SHAPE = v0;
            ShapeEntity$ShapeType v1 = new ShapeEntity$ShapeType("RECT", 1, 1);
            ShapeEntity$ShapeType.RECT = v1;
            ShapeEntity$ShapeType v3 = new ShapeEntity$ShapeType("ELLIPSE", 2, 2);
            ShapeEntity$ShapeType.ELLIPSE = v3;
            ShapeEntity$ShapeType v5 = new ShapeEntity$ShapeType("KEEP", 3, 3);
            ShapeEntity$ShapeType.KEEP = v5;
            new ShapeEntity$ShapeType[][4][0] = v0;
            new ShapeEntity$ShapeType[][4][1] = v1;
            new ShapeEntity$ShapeType[][4][2] = v3;
            new ShapeEntity$ShapeType[][4][3] = v5;
            ShapeEntity$ShapeType.$VALUES = new ShapeEntity$ShapeType[][4];
            RuntimeEnumAdapter v0 = ProtoAdapter.newEnumAdapter(ShapeEntity$ShapeType.class);
            ShapeEntity$ShapeType.ADAPTER = v0;
        }

        // Signature: (I)V
        private ShapeEntity$ShapeType(String p0, int p1, int p2) {
            super(p0, p1);
            this.value = p2;
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeType fromValue(int p0) {
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 != 2) {
                        if (p0 != 3) {
                            return 0;
                        }
                        return ShapeEntity$ShapeType.KEEP;
                    }
                    return ShapeEntity$ShapeType.ELLIPSE;
                }
                return ShapeEntity$ShapeType.RECT;
            }
            return ShapeEntity$ShapeType.SHAPE;
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeType valueOf(String p0) {
            Enum p0 = Enum.valueOf(ShapeEntity$ShapeType.class, p0);
            return ((ShapeEntity$ShapeType) p0);
        }

        public static com.opensource.svgaplayer.proto.ShapeEntity$ShapeType[] values() {
            Object v0 = ShapeEntity$ShapeType.$VALUES.clone();
            return ((ShapeEntity$ShapeType[]) v0);
        }

        public int getValue() {
            return this.value;
        }

    }
}
