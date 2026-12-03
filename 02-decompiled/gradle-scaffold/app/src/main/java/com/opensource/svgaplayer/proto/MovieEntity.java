package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

// Source file: SourceFile
// Generic Signature: Lcom/squareup/wire/Message<Lcom/opensource/svgaplayer/proto/MovieEntity;Lcom/opensource/svgaplayer/proto/MovieEntity$Builder;>;
public final class MovieEntity extends com.squareup.wire.Message {
    public static final com.squareup.wire.ProtoAdapter ADAPTER;
    public static final String DEFAULT_VERSION;
    private static final long serialVersionUID;
    @WireField(adapter = "com.opensource.svgaplayer.proto.AudioEntity#ADAPTER", label = "WireField$Label.REPEATED", tag = 5)
    public final java.util.List audios;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final java.util.Map images;
    @WireField(adapter = "com.opensource.svgaplayer.proto.MovieParams#ADAPTER", tag = 2)
    public final com.opensource.svgaplayer.proto.MovieParams params;
    @WireField(adapter = "com.opensource.svgaplayer.proto.SpriteEntity#ADAPTER", label = "WireField$Label.REPEATED", tag = 4)
    public final java.util.List sprites;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String version;

    static {
        MovieEntity$ProtoAdapter_MovieEntity v0 = new MovieEntity$ProtoAdapter_MovieEntity();
        MovieEntity.ADAPTER = v0;
    }

    // Signature: (Ljava/lang/String;Lcom/opensource/svgaplayer/proto/MovieParams;Ljava/util/Map<Ljava/lang/String;Lokio/ByteString;>;Ljava/util/List<Lcom/opensource/svgaplayer/proto/SpriteEntity;>;Ljava/util/List<Lcom/opensource/svgaplayer/proto/AudioEntity;>;)V
    public MovieEntity(String p0, com.opensource.svgaplayer.proto.MovieParams p1, java.util.Map p2, java.util.List p3, java.util.List p4) {
        this.<init>(p0, p1, p2, p3, p4, ByteString.EMPTY);
    }

    // Signature: (Ljava/lang/String;Lcom/opensource/svgaplayer/proto/MovieParams;Ljava/util/Map<Ljava/lang/String;Lokio/ByteString;>;Ljava/util/List<Lcom/opensource/svgaplayer/proto/SpriteEntity;>;Ljava/util/List<Lcom/opensource/svgaplayer/proto/AudioEntity;>;Lokio/ByteString;)V
    public MovieEntity(String p0, com.opensource.svgaplayer.proto.MovieParams p1, java.util.Map p2, java.util.List p3, java.util.List p4, okio.ByteString p5) {
        super(MovieEntity.ADAPTER, p5);
        this.version = p0;
        this.params = p1;
        Map p0 = Internal.immutableCopyOf("images", p2);
        this.images = p0;
        List p0 = Internal.immutableCopyOf("sprites", p3);
        this.sprites = p0;
        List p0 = Internal.immutableCopyOf("audios", p4);
        this.audios = p0;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((p0 instanceof MovieEntity) == 0) {
            return 0;
        }
        ByteString v1 = this.unknownFields();
        ByteString v3 = ((MovieEntity) p0).unknownFields();
        boolean v1 = v1.equals(v3);
        if (v1 != 0) {
            boolean v1 = Internal.equals(this.version, ((MovieEntity) p0).version);
            if (v1 != 0) {
                boolean v1 = Internal.equals(this.params, ((MovieEntity) p0).params);
                if (v1 != 0) {
                    boolean v1 = this.images.equals(((MovieEntity) p0).images);
                    if (v1 != 0) {
                        boolean v1 = this.sprites.equals(((MovieEntity) p0).sprites);
                        if (v1 != 0) {
                            boolean p0 = this.audios.equals(((MovieEntity) p0).audios);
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
            if (this.version != 0) {
                int v1 = this.version.hashCode();
            } else {
            }
            if (this.params != 0) {
                int v2 = this.params.hashCode();
            }
            int v1 = this.images.hashCode();
            int v1 = this.sprites.hashCode();
            int v1 = this.audios.hashCode();
            this.hashCode = ((((((((((v0 * 37) + 0) * 37) + v2) * 37) + v1) * 37) + v1) * 37) + v1);
        }
        return ((((((((((v0 * 37) + 0) * 37) + v2) * 37) + v1) * 37) + v1) * 37) + v1);
    }

    public com.opensource.svgaplayer.proto.MovieEntity$Builder newBuilder() {
        MovieEntity$Builder v0 = new MovieEntity$Builder();
        v0.version = this.version;
        v0.params = this.params;
        Map v1 = Internal.copyOf("images", this.images);
        v0.images = v1;
        List v1 = Internal.copyOf("sprites", this.sprites);
        v0.sprites = v1;
        List v1 = Internal.copyOf("audios", this.audios);
        v0.audios = v1;
        ByteString v1 = this.unknownFields();
        v0.addUnknownFields(v1);
        return v0;
    }

    public com.squareup.wire.Message$Builder newBuilder() {
        MovieEntity$Builder v0 = this.newBuilder();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        if (this.version != 0) {
            v0.append(", version=");
            v0.append(this.version);
        }
        if (this.params != 0) {
            v0.append(", params=");
            v0.append(this.params);
        }
        boolean v1 = this.images.isEmpty();
        if (v1 == 0) {
            v0.append(", images=");
            v0.append(this.images);
        }
        boolean v1 = this.sprites.isEmpty();
        if (v1 == 0) {
            v0.append(", sprites=");
            v0.append(this.sprites);
        }
        boolean v1 = this.audios.isEmpty();
        if (v1 == 0) {
            v0.append(", audios=");
            v0.append(this.audios);
        }
        StringBuilder v0 = v0.replace(0, 2, "MovieEntity{");
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: MovieEntity$Builder ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/Message$Builder<Lcom/opensource/svgaplayer/proto/MovieEntity;Lcom/opensource/svgaplayer/proto/MovieEntity$Builder;>;
    public final class MovieEntity$Builder extends com.squareup.wire.Message$Builder {
        public java.util.List audios;
        public java.util.Map images;
        public com.opensource.svgaplayer.proto.MovieParams params;
        public java.util.List sprites;
        public String version;

        public MovieEntity$Builder() {
            super();
            Map v0 = Internal.newMutableMap();
            this.images = v0;
            List v0 = Internal.newMutableList();
            this.sprites = v0;
            List v0 = Internal.newMutableList();
            this.audios = v0;
        }

        // Signature: (Ljava/util/List<Lcom/opensource/svgaplayer/proto/AudioEntity;>;)Lcom/opensource/svgaplayer/proto/MovieEntity$Builder;
        public com.opensource.svgaplayer.proto.MovieEntity$Builder audios(java.util.List p0) {
            Internal.checkElementsNotNull(p0);
            this.audios = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.MovieEntity build() {
            ByteString v6 = this.buildUnknownFields();
            new MovieEntity().<init>(this.version, this.params, this.images, this.sprites, this.audios, v6);
            return new MovieEntity();
        }

        public com.squareup.wire.Message build() {
            MovieEntity v0 = this.build();
            return v0;
        }

        // Signature: (Ljava/util/Map<Ljava/lang/String;Lokio/ByteString;>;)Lcom/opensource/svgaplayer/proto/MovieEntity$Builder;
        public com.opensource.svgaplayer.proto.MovieEntity$Builder images(java.util.Map p0) {
            Internal.checkElementsNotNull(p0);
            this.images = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.MovieEntity$Builder params(com.opensource.svgaplayer.proto.MovieParams p0) {
            this.params = p0;
            return this;
        }

        // Signature: (Ljava/util/List<Lcom/opensource/svgaplayer/proto/SpriteEntity;>;)Lcom/opensource/svgaplayer/proto/MovieEntity$Builder;
        public com.opensource.svgaplayer.proto.MovieEntity$Builder sprites(java.util.List p0) {
            Internal.checkElementsNotNull(p0);
            this.sprites = p0;
            return this;
        }

        public com.opensource.svgaplayer.proto.MovieEntity$Builder version(String p0) {
            this.version = p0;
            return this;
        }

    }

    // === Inner / Anonymous Class: MovieEntity$ProtoAdapter_MovieEntity ===
    // Source file: SourceFile
    // Generic Signature: Lcom/squareup/wire/ProtoAdapter<Lcom/opensource/svgaplayer/proto/MovieEntity;>;
    final class MovieEntity$ProtoAdapter_MovieEntity extends com.squareup.wire.ProtoAdapter {
        private final com.squareup.wire.ProtoAdapter images;

        MovieEntity$ProtoAdapter_MovieEntity() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieEntity.class);
            ProtoAdapter v0 = ProtoAdapter.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BYTES);
            this.images = v0;
        }

        public com.opensource.svgaplayer.proto.MovieEntity decode(com.squareup.wire.ProtoReader p0) {
            MovieEntity$Builder v0 = new MovieEntity$Builder();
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
                                Object v4 = AudioEntity.ADAPTER.decode(p0);
                                v0.audios.add(v4);
                                // loop back -> :goto_9
                            }
                            Object v4 = SpriteEntity.ADAPTER.decode(p0);
                            v0.sprites.add(v4);
                            // loop back -> :goto_9
                        }
                        Object v4 = this.images.decode(p0);
                        v0.images.putAll(((Map) v4));
                        // loop back -> :goto_9
                    }
                    Object v3 = MovieParams.ADAPTER.decode(p0);
                    v0.params(((MovieParams) v3));
                    // loop back -> :goto_9
                }
                Object v3 = ProtoAdapter.STRING.decode(p0);
                v0.version(((String) v3));
                // loop back -> :goto_9
            }
            p0.endMessage(v1, v2);
            MovieEntity p0 = v0.build();
            return p0;
        }

        public Object decode(com.squareup.wire.ProtoReader p0) {
            MovieEntity p0 = this.decode(p0);
            return p0;
        }

        public void encode(com.squareup.wire.ProtoWriter p0, com.opensource.svgaplayer.proto.MovieEntity p1) {
            if (p1.version != 0) {
                ProtoAdapter.STRING.encodeWithTag(p0, 1, p1.version);
            }
            if (p1.params != 0) {
                MovieParams.ADAPTER.encodeWithTag(p0, 2, p1.params);
            }
            this.images.encodeWithTag(p0, 3, p1.images);
            ProtoAdapter v0 = SpriteEntity.ADAPTER.asRepeated();
            v0.encodeWithTag(p0, 4, p1.sprites);
            ProtoAdapter v0 = AudioEntity.ADAPTER.asRepeated();
            v0.encodeWithTag(p0, 5, p1.audios);
            ByteString p1 = p1.unknownFields();
            p0.writeBytes(p1);
        }

        public void encode(com.squareup.wire.ProtoWriter p0, Object p1) {
            this.encode(p0, ((MovieEntity) p1));
        }

        public int encodedSize(com.opensource.svgaplayer.proto.MovieEntity p0) {
            if (p0.version != 0) {
                int v0 = ProtoAdapter.STRING.encodedSizeWithTag(1, p0.version);
            } else {
            }
            if (p0.params != 0) {
                int v1 = MovieParams.ADAPTER.encodedSizeWithTag(2, p0.params);
            }
            int v1 = this.images.encodedSizeWithTag(3, p0.images);
            ProtoAdapter v1 = SpriteEntity.ADAPTER.asRepeated();
            int v1 = v1.encodedSizeWithTag(4, p0.sprites);
            ProtoAdapter v1 = AudioEntity.ADAPTER.asRepeated();
            int v1 = v1.encodedSizeWithTag(5, p0.audios);
            ByteString p0 = p0.unknownFields();
            int p0 = p0.size();
            return (((((0 + v1) + v1) + v1) + v1) + p0);
        }

        public int encodedSize(Object p0) {
            int p0 = this.encodedSize(((MovieEntity) p0));
            return p0;
        }

        public com.opensource.svgaplayer.proto.MovieEntity redact(com.opensource.svgaplayer.proto.MovieEntity p0) {
            MovieEntity$Builder p0 = p0.newBuilder();
            if (p0.params != 0) {
                Object v0 = MovieParams.ADAPTER.redact(p0.params);
                p0.params = ((MovieParams) v0);
            }
            Internal.redactElements(p0.sprites, SpriteEntity.ADAPTER);
            Internal.redactElements(p0.audios, AudioEntity.ADAPTER);
            p0.clearUnknownFields();
            MovieEntity p0 = p0.build();
            return p0;
        }

        public Object redact(Object p0) {
            MovieEntity p0 = this.redact(((MovieEntity) p0));
            return p0;
        }

    }
}
