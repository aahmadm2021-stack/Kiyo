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
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/SpriteEntity;Lcom/opensource/svgaplayer/proto/SpriteEntity$Builder;>;
public final class SpriteEntity extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final String DEFAULT_IMAGEKEY;
    public static final String DEFAULT_MATTEKEY;
    private static final long serialVersionUID;
    @WireField(adapter = "com.opensource.svgaplayer.proto.FrameEntity#ADAPTER", label = "WireField$Label.REPEATED", tag = 2)
    public final java.util.List frames;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String imageKey;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String matteKey;

    static {
        SpriteEntity$ProtoAdapter_SpriteEntity v0 = new SpriteEntity$ProtoAdapter_SpriteEntity();
        SpriteEntity.ADAPTER = v0;
    }

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/opensource/svgaplayer/proto/FrameEntity;>;Ljava/lang/String;)V
    public SpriteEntity(String p0, java.util.List p1, String p2) {
        super(p0, p1, p2, ByteString.EMPTY);
    }

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/opensource/svgaplayer/proto/FrameEntity;>;Ljava/lang/String;Lokio/ByteString;)V
    public SpriteEntity(String p0, java.util.List p1, String p2, okio.ByteString p3) {
        super(SpriteEntity.ADAPTER, p3);
        this.imageKey = p0;
        List p0 = Internal.immutableCopyOf("frames", p1);
        this.frames = p0;
        this.matteKey = p2;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof SpriteEntity) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((SpriteEntity) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.imageKey, ((SpriteEntity) p0).imageKey);
            if (v1 != 0) {
                boolean v1 = this.frames.equals(((SpriteEntity) p0).frames);
                if (v1 != 0) {
                    boolean p0 = Internal.equals(this.matteKey, ((SpriteEntity) p0).matteKey);
                    if (p0 != 0) {
                    } else {
                    }
                    return 0;
                }
            }
        }
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            ByteString v0 = this.unknownFields();
            int v0 = v0.hashCode();
            if (this.imageKey != 0) {
                int v1 = this.imageKey.hashCode();
            } else {
            }
            int v1 = this.frames.hashCode();
            if (this.matteKey != 0) {
                int v2 = this.matteKey.hashCode();
            }
            this.hashCode = ((((((v0 * 37) + 0) * 37) + v1) * 37) + v2);
        }
        return ((((((v0 * 37) + 0) * 37) + v1) * 37) + v2);
    }

    public com.opensource.svgaplayer.proto.SpriteEntity$Builder newBuilder() {
        SpriteEntity$Builder v0 = new SpriteEntity$Builder();
        v0.imageKey = this.imageKey;
        List v1 = Internal.copyOf("frames", this.frames);
        v0.frames = v1;
        v0.matteKey = this.matteKey;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        SpriteEntity$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.imageKey != 0) {
            v0.append(", imageKey=");
            v0.append(this.imageKey);
        }
        boolean v1 = this.frames.isEmpty();
        if (v1 == 0) {
            v0.append(", frames=");
            v0.append(this.frames);
        }
        if (this.matteKey != 0) {
            v0.append(", matteKey=");
            v0.append(this.matteKey);
        }
        StringBuilder v0 = v0.replace(0, 2, "SpriteEntity{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: SpriteEntity$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/SpriteEntity;Lcom/opensource/svgaplayer/proto/SpriteEntity$Builder;>;
    public final class SpriteEntity$Builder extends com.squareup.wire.Message$Builder {
        public java.util.List frames;
        public String imageKey;
        public String matteKey;

        public SpriteEntity$Builder() {
            super();
            List v0 = Internal.newMutableList();
            this.frames = v0;
        }

        public com.opensource.svgaplayer.proto.SpriteEntity build() {
            ByteString v4 = this.buildUnknownFields();
            SpriteEntity v0 = new SpriteEntity(this.imageKey, this.frames, this.matteKey, v4);
            return v0;
        }

        public com.squareup.wire.Message build() {
            SpriteEntity v0 = this.build();
            return v0;
        }

        // Signature: (Ljava/util/List<Lcom/opensource/svgaplayer/proto/FrameEntity;>;)Lcom/opensource/svgaplayer/proto/SpriteEntity$Builder;
        public com.opensource.svgaplayer.proto.SpriteEntity$Builder frames(java.util.List p0) {
            Internal.checkElementsNotNull(p0);
            this.frames = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.SpriteEntity$Builder imageKey(String p0) {
            this.imageKey = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.SpriteEntity$Builder matteKey(String p0) {
            this.matteKey = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: SpriteEntity$ProtoAdapter_SpriteEntity ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/SpriteEntity;>;
    final class SpriteEntity$ProtoAdapter_SpriteEntity extends com.squareup.wire.ProtoAdapter {
        SpriteEntity$ProtoAdapter_SpriteEntity() {
            super(FieldEncoding.LENGTH_DELIMITED, SpriteEntity.class);
        }

        public com.opensource.svgaplayer.proto.SpriteEntity decode(com.squareup.wire.ProtoReader p0) {
            SpriteEntity$Builder v0 = new SpriteEntity$Builder();
            long v1 = p0.beginMessage();
            int v3 = p0.nextTag();
            if (v3 != -1) {
                if (v3 != 1) {
                    if (v3 != 2) {
                        if (v3 != 3) {
                            FieldEncoding v4 = p0.peekFieldEncoding();
                            ProtoAdapter v5 = v4.rawProtoAdapter();
                            Object v5 = v5.decode(p0);
                            v0.addUnknownField(v3, v4, v5);
                            // loop back -> :goto_9
                        }
                        Object v3 = ProtoAdapter.STRING.decode(p0);
                        v0.matteKey(((String) v3));
                        // loop back -> :goto_9
                    }
                    Object v4 = FrameEntity.ADAPTER.decode(p0);
                    v0.frames.add(v4);
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.STRING.decode(p0);
                v0.imageKey(((String) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            SpriteEntity p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            SpriteEntity p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.SpriteEntity p1) {
            if (p1.imageKey != 0) {
                ProtoAdapter.STRING.encodeWithTag(p0, 1, p1.imageKey);
            }
            ProtoAdapter v0 = FrameEntity.ADAPTER.asRepeated();
            v0.encodeWithTag(p0, 2, p1.frames);
            if (p1.matteKey != 0) {
                ProtoAdapter.STRING.encodeWithTag(p0, 3, p1.matteKey);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((SpriteEntity) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.SpriteEntity p0) {
            if (p0.imageKey != 0) {
                int v0 = ProtoAdapter.STRING.encodedSizeWithTag(1, p0.imageKey);
            } else {
            }
            ProtoAdapter v2 = FrameEntity.ADAPTER.asRepeated();
            int v2 = v2.encodedSizeWithTag(2, p0.frames);
            if (p0.matteKey != 0) {
                int v1 = ProtoAdapter.STRING.encodedSizeWithTag(3, p0.matteKey);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (((0 + v2) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((SpriteEntity) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.SpriteEntity redact(com.opensource.svgaplayer.proto.SpriteEntity p0) {
            SpriteEntity$Builder p0 = p0.newBuilder();
            Internal.redactElements(p0.frames, FrameEntity.ADAPTER);
            p0.clearUnknownFields();
            SpriteEntity p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            SpriteEntity p0 = this.redact(((SpriteEntity) p0));
            return p0;
        }

    }
}
