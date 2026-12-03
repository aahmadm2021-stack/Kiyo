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
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/AudioEntity;Lcom/opensource/svgaplayer/proto/AudioEntity$Builder;>;
public final class AudioEntity extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final String DEFAULT_AUDIOKEY;
    public static final Integer DEFAULT_ENDFRAME;
    public static final Integer DEFAULT_STARTFRAME;
    public static final Integer DEFAULT_STARTTIME;
    public static final Integer DEFAULT_TOTALTIME;
    private static final long serialVersionUID;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String audioKey;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer endFrame;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer startFrame;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer startTime;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer totalTime;

    static {
        AudioEntity$ProtoAdapter_AudioEntity v0 = new AudioEntity$ProtoAdapter_AudioEntity();
        AudioEntity.ADAPTER = v0;
        Integer v0 = Integer.valueOf(0);
        AudioEntity.DEFAULT_STARTFRAME = v0;
        AudioEntity.DEFAULT_ENDFRAME = v0;
        AudioEntity.DEFAULT_STARTTIME = v0;
        AudioEntity.DEFAULT_TOTALTIME = v0;
    }

    public AudioEntity(String p0, Integer p1, Integer p2, Integer p3, Integer p4) {
        this.<init>(p0, p1, p2, p3, p4, ByteString.EMPTY);
    }

    public AudioEntity(String p0, Integer p1, Integer p2, Integer p3, Integer p4, okio.ByteString p5) {
        super(AudioEntity.ADAPTER, p5);
        this.audioKey = p0;
        this.startFrame = p1;
        this.endFrame = p2;
        this.startTime = p3;
        this.totalTime = p4;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof AudioEntity) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((AudioEntity) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.audioKey, ((AudioEntity) p0).audioKey);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.startFrame, ((AudioEntity) p0).startFrame);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.endFrame, ((AudioEntity) p0).endFrame);
                    if (v1 != 0) {
                        boolean v1 = Internal.equals(this.startTime, ((AudioEntity) p0).startTime);
                        if (v1 != 0) {
                            boolean p0 = Internal.equals(this.totalTime, ((AudioEntity) p0).totalTime);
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
            if (this.audioKey != 0) {
                int v1 = this.audioKey.hashCode();
            } else {
            }
            if (this.startFrame != 0) {
                int v1 = this.startFrame.hashCode();
            } else {
            }
            if (this.endFrame != 0) {
                int v1 = this.endFrame.hashCode();
            } else {
            }
            if (this.startTime != 0) {
                int v1 = this.startTime.hashCode();
            } else {
            }
            if (this.totalTime != 0) {
                int v2 = this.totalTime.hashCode();
            }
            this.hashCode = ((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }
        return ((((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
    }

    public com.opensource.svgaplayer.proto.AudioEntity$Builder newBuilder() {
        AudioEntity$Builder v0 = new AudioEntity$Builder();
        v0.audioKey = this.audioKey;
        v0.startFrame = this.startFrame;
        v0.endFrame = this.endFrame;
        v0.startTime = this.startTime;
        v0.totalTime = this.totalTime;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        AudioEntity$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.audioKey != 0) {
            v0.append(", audioKey=");
            v0.append(this.audioKey);
        }
        if (this.startFrame != 0) {
            v0.append(", startFrame=");
            v0.append(this.startFrame);
        }
        if (this.endFrame != 0) {
            v0.append(", endFrame=");
            v0.append(this.endFrame);
        }
        if (this.startTime != 0) {
            v0.append(", startTime=");
            v0.append(this.startTime);
        }
        if (this.totalTime != 0) {
            v0.append(", totalTime=");
            v0.append(this.totalTime);
        }
        StringBuilder v0 = v0.replace(0, 2, "AudioEntity{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: AudioEntity$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/AudioEntity;Lcom/opensource/svgaplayer/proto/AudioEntity$Builder;>;
    public final class AudioEntity$Builder extends com.squareup.wire.Message$Builder {
        public String audioKey;
        public Integer endFrame;
        public Integer startFrame;
        public Integer startTime;
        public Integer totalTime;

        public AudioEntity$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.AudioEntity$Builder audioKey(String p0) {
            this.audioKey = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.AudioEntity build() {
            ByteString v6 = this.buildUnknownFields();
            new AudioEntity().<init>(this.audioKey, this.startFrame, this.endFrame, this.startTime, this.totalTime, v6);
            return new AudioEntity();
        }

        public com.squareup.wire.Message build() {
            AudioEntity v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.AudioEntity$Builder endFrame(Integer p0) {
            this.endFrame = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.AudioEntity$Builder startFrame(Integer p0) {
            this.startFrame = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.AudioEntity$Builder startTime(Integer p0) {
            this.startTime = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.AudioEntity$Builder totalTime(Integer p0) {
            this.totalTime = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: AudioEntity$ProtoAdapter_AudioEntity ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/AudioEntity;>;
    final class AudioEntity$ProtoAdapter_AudioEntity extends com.squareup.wire.ProtoAdapter {
        AudioEntity$ProtoAdapter_AudioEntity() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioEntity.class);
        }

        public com.opensource.svgaplayer.proto.AudioEntity decode(com.squareup.wire.ProtoReader p0) {
            AudioEntity$Builder v0 = new AudioEntity$Builder();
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
                                Object v3 = ProtoAdapter.INT32.decode(p0);
                                v0.totalTime(((Integer) v3));
                                // loop back -> :goto_9
                            }
                            Object v3 = ProtoAdapter.INT32.decode(p0);
                            v0.startTime(((Integer) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = ProtoAdapter.INT32.decode(p0);
                        v0.endFrame(((Integer) v3));
                        // loop back -> :goto_9
                    }
                    Object v3 = ProtoAdapter.INT32.decode(p0);
                    v0.startFrame(((Integer) v3));
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.STRING.decode(p0);
                v0.audioKey(((String) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            AudioEntity p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            AudioEntity p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.AudioEntity p1) {
            if (p1.audioKey != 0) {
                ProtoAdapter.STRING.encodeWithTag(p0, 1, p1.audioKey);
            }
            if (p1.startFrame != 0) {
                ProtoAdapter.INT32.encodeWithTag(p0, 2, p1.startFrame);
            }
            if (p1.endFrame != 0) {
                ProtoAdapter.INT32.encodeWithTag(p0, 3, p1.endFrame);
            }
            if (p1.startTime != 0) {
                ProtoAdapter.INT32.encodeWithTag(p0, 4, p1.startTime);
            }
            if (p1.totalTime != 0) {
                ProtoAdapter.INT32.encodeWithTag(p0, 5, p1.totalTime);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((AudioEntity) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.AudioEntity p0) {
            if (p0.audioKey != 0) {
                int v0 = ProtoAdapter.STRING.encodedSizeWithTag(1, p0.audioKey);
            } else {
            }
            if (p0.startFrame != 0) {
                int v2 = ProtoAdapter.INT32.encodedSizeWithTag(2, p0.startFrame);
            } else {
            }
            if (p0.endFrame != 0) {
                int v2 = ProtoAdapter.INT32.encodedSizeWithTag(3, p0.endFrame);
            } else {
            }
            if (p0.startTime != 0) {
                int v2 = ProtoAdapter.INT32.encodedSizeWithTag(4, p0.startTime);
            } else {
            }
            if (p0.totalTime != 0) {
                int v1 = ProtoAdapter.INT32.encodedSizeWithTag(5, p0.totalTime);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (((((0 + 0) + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((AudioEntity) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.AudioEntity redact(com.opensource.svgaplayer.proto.AudioEntity p0) {
            AudioEntity$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            AudioEntity p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            AudioEntity p0 = this.redact(((AudioEntity) p0));
            return p0;
        }

    }
}
