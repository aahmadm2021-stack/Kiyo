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
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/MovieParams;Lcom/opensource/svgaplayer/proto/MovieParams$Builder;>;
public final class MovieParams extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_FPS;
    public static final Integer DEFAULT_FRAMES;
    public static final Float DEFAULT_VIEWBOXHEIGHT;
    public static final Float DEFAULT_VIEWBOXWIDTH;
    private static final long serialVersionUID;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer fps;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer frames;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float viewBoxHeight;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float viewBoxWidth;

    static {
        MovieParams$ProtoAdapter_MovieParams v0 = new MovieParams$ProtoAdapter_MovieParams();
        MovieParams.ADAPTER = v0;
        Float v0 = Float.valueOf(0);
        MovieParams.DEFAULT_VIEWBOXWIDTH = v0;
        MovieParams.DEFAULT_VIEWBOXHEIGHT = v0;
        Integer v0 = Integer.valueOf(0);
        MovieParams.DEFAULT_FPS = v0;
        MovieParams.DEFAULT_FRAMES = v0;
    }

    public MovieParams(Float p0, Float p1, Integer p2, Integer p3) {
        this.<init>(p0, p1, p2, p3, ByteString.EMPTY);
    }

    public MovieParams(Float p0, Float p1, Integer p2, Integer p3, okio.ByteString p4) {
        super(MovieParams.ADAPTER, p4);
        this.viewBoxWidth = p0;
        this.viewBoxHeight = p1;
        this.fps = p2;
        this.frames = p3;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof MovieParams) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((MovieParams) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.viewBoxWidth, ((MovieParams) p0).viewBoxWidth);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.viewBoxHeight, ((MovieParams) p0).viewBoxHeight);
                if (v1 != 0) {
                    boolean v1 = Internal.equals(this.fps, ((MovieParams) p0).fps);
                    if (v1 != 0) {
                        boolean p0 = Internal.equals(this.frames, ((MovieParams) p0).frames);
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
            if (this.viewBoxWidth != 0) {
                int v1 = this.viewBoxWidth.hashCode();
            } else {
            }
            if (this.viewBoxHeight != 0) {
                int v1 = this.viewBoxHeight.hashCode();
            } else {
            }
            if (this.fps != 0) {
                int v1 = this.fps.hashCode();
            } else {
            }
            if (this.frames != 0) {
                int v2 = this.frames.hashCode();
            }
            this.hashCode = ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
        }
        return ((((((((v0 * 37) + 0) * 37) + 0) * 37) + 0) * 37) + v2);
    }

    public com.opensource.svgaplayer.proto.MovieParams$Builder newBuilder() {
        MovieParams$Builder v0 = new MovieParams$Builder();
        v0.viewBoxWidth = this.viewBoxWidth;
        v0.viewBoxHeight = this.viewBoxHeight;
        v0.fps = this.fps;
        v0.frames = this.frames;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        MovieParams$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.viewBoxWidth != 0) {
            v0.append(", viewBoxWidth=");
            v0.append(this.viewBoxWidth);
        }
        if (this.viewBoxHeight != 0) {
            v0.append(", viewBoxHeight=");
            v0.append(this.viewBoxHeight);
        }
        if (this.fps != 0) {
            v0.append(", fps=");
            v0.append(this.fps);
        }
        if (this.frames != 0) {
            v0.append(", frames=");
            v0.append(this.frames);
        }
        StringBuilder v0 = v0.replace(0, 2, "MovieParams{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: MovieParams$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/MovieParams;Lcom/opensource/svgaplayer/proto/MovieParams$Builder;>;
    public final class MovieParams$Builder extends com.squareup.wire.Message$Builder {
        public Integer fps;
        public Integer frames;
        public Float viewBoxHeight;
        public Float viewBoxWidth;

        public MovieParams$Builder() {
            super();
        }

        public com.opensource.svgaplayer.proto.MovieParams build() {
            ByteString v5 = this.buildUnknownFields();
            new MovieParams().<init>(this.viewBoxWidth, this.viewBoxHeight, this.fps, this.frames, v5);
            return new MovieParams();
        }

        public com.squareup.wire.Message build() {
            MovieParams v0 = this.build();
            return v0;
        }

        public com.opensource.svgaplayer.proto.MovieParams$Builder fps(Integer p0) {
            this.fps = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.MovieParams$Builder frames(Integer p0) {
            this.frames = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.MovieParams$Builder viewBoxHeight(Float p0) {
            this.viewBoxHeight = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.MovieParams$Builder viewBoxWidth(Float p0) {
            this.viewBoxWidth = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: MovieParams$ProtoAdapter_MovieParams ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/MovieParams;>;
    final class MovieParams$ProtoAdapter_MovieParams extends com.squareup.wire.ProtoAdapter {
        MovieParams$ProtoAdapter_MovieParams() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieParams.class);
        }

        public com.opensource.svgaplayer.proto.MovieParams decode(com.squareup.wire.ProtoReader p0) {
            MovieParams$Builder v0 = new MovieParams$Builder();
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
                            Object v3 = ProtoAdapter.INT32.decode(p0);
                            v0.frames(((Integer) v3));
                            // loop back -> :goto_9
                        }
                        Object v3 = ProtoAdapter.INT32.decode(p0);
                        v0.fps(((Integer) v3));
                        // loop back -> :goto_9
                    }
                    Object v3 = ProtoAdapter.FLOAT.decode(p0);
                    v0.viewBoxHeight(((Float) v3));
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.FLOAT.decode(p0);
                v0.viewBoxWidth(((Float) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            MovieParams p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            MovieParams p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.MovieParams p1) {
            if (p1.viewBoxWidth != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 1, p1.viewBoxWidth);
            }
            if (p1.viewBoxHeight != 0) {
                ProtoAdapter.FLOAT.encodeWithTag(p0, 2, p1.viewBoxHeight);
            }
            if (p1.fps != 0) {
                ProtoAdapter.INT32.encodeWithTag(p0, 3, p1.fps);
            }
            if (p1.frames != 0) {
                ProtoAdapter.INT32.encodeWithTag(p0, 4, p1.frames);
            }
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((MovieParams) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.MovieParams p0) {
            if (p0.viewBoxWidth != 0) {
                int v0 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, p0.viewBoxWidth);
            } else {
            }
            if (p0.viewBoxHeight != 0) {
                int v2 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, p0.viewBoxHeight);
            } else {
            }
            if (p0.fps != 0) {
                int v2 = ProtoAdapter.INT32.encodedSizeWithTag(3, p0.fps);
            } else {
            }
            if (p0.frames != 0) {
                int v1 = ProtoAdapter.INT32.encodedSizeWithTag(4, p0.frames);
            }
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return ((((0 + 0) + 0) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((MovieParams) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.MovieParams redact(com.opensource.svgaplayer.proto.MovieParams p0) {
            MovieParams$Builder p0 = p0.newBuilder();
            p0.clearUnknownFields();
            MovieParams p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            MovieParams p0 = this.redact(((MovieParams) p0));
            return p0;
        }

    }
}
