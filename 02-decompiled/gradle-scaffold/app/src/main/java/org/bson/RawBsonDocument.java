package org.bson;

import gc.a;
import java.io.InvalidObjectException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Set;
import jc.a;
import jc.e;
import org.bson.codecs.f1;
import org.bson.codecs.m;
import org.bson.codecs.o0;
import org.bson.codecs.p0;
import org.bson.codecs.t0;
import org.bson.codecs.u0;
import org.bson.json.a0;
import org.bson.json.u;
import org.bson.json.z;

// Source file: SourceFile
public final class RawBsonDocument extends org.bson.BsonDocument {
    private static final int MIN_BSON_DOCUMENT_SIZE;
    private static final long serialVersionUID;
    private final byte[] bytes;
    private final int length;
    private final int offset;

    // Signature: <T:Ljava/lang/Object;>(TT;Lorg/bson/codecs/l0;)V
    public RawBsonDocument(Object p0, org.bson.codecs.l0 p1) {
        super();
        a.d("document", p0);
        a.d("codec", p1);
        a v0 = new a();
        h v1 = new h(v0);
        try {
            u0$b v2 = u0.a();
            u0 v2 = v2.b();
            p1.a(v1, p0, v2);
            byte[] p0 = v0.W();
            this.bytes = p0;
            this.offset = 0;
            int p0 = v0.getPosition();
            this.length = p0;
        }
        v1.close();
        return;
        catch (Throwable e) {
            v1.close();
            throw e;
        }
    }

    public RawBsonDocument(byte[] p0) {
        Object v0 = a.d("bytes", p0);
        super(((byte[]) v0), 0, p0.length);
    }

    public RawBsonDocument(byte[] p0, int p1, int p2) {
        super();
        a.d("bytes", p0);
        if (p1 >= 0) {
        } else {
        }
        a.c("offset >= 0", 0);
        if (p1 < p0.length) {
        } else {
        }
        a.c("offset < bytes.length", 0);
        if (p2 <= (p0.length - p1)) {
        } else {
        }
        a.c("length <= bytes.length - offset", 0);
        if (p2 >= 5) {
        } else {
        }
        a.c("length >= 5", 0);
        this.bytes = p0;
        this.offset = p1;
        this.length = p2;
    }

    private org.bson.g createReader() {
        j0 v2 = this.getByteBuffer();
        e v1 = new e(v2);
        g v0 = new g(v1);
        return v0;
    }

    public static org.bson.RawBsonDocument parse(String p0) {
        a.d("json", p0);
        f1 v0 = new f1();
        u v1 = new u(p0);
        p0$b p0 = p0.a();
        p0 p0 = p0.a();
        RawBsonDocument p0 = v0.d(v1, p0);
        return p0;
    }

    private void readObject(java.io.ObjectInputStream p0) {
        InvalidObjectException p0 = new InvalidObjectException("Proxy required");
        throw p0;
    }

    private org.bson.BsonDocument toBsonDocument() {
        g v0 = this.createReader();
        try {
            m v1 = new m();
            p0$b v2 = p0.a();
            p0 v2 = v2.a();
            BsonDocument v1 = v1.e(v0, v2);
        }
        v0.close();
        return v1;
        catch (Throwable e) {
            v0.close();
            throw e;
        }
    }

    private Object writeReplace() {
        RawBsonDocument$SerializationProxy v0 = new RawBsonDocument$SerializationProxy(this.bytes, this.offset, this.length);
        return v0;
    }

    public org.bson.BsonDocument append(String p0, org.bson.g0 p1) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonDocument instances are immutable");
        throw p0;
    }

    public void clear() {
        UnsupportedOperationException v0 = new UnsupportedOperationException("RawBsonDocument instances are immutable");
        throw v0;
    }

    public Object clone() {
        BsonDocument v0 = this.clone();
        return v0;
    }

    public org.bson.BsonDocument clone() {
        Object v1 = this.bytes.clone();
        RawBsonDocument v0 = new RawBsonDocument(((byte[]) v1), this.offset, this.length);
        return v0;
    }

    public boolean containsKey(Object p0) {
        if (p0 != 0) {
            g v0 = this.createReader();
            try {
                v0.w0();
                BsonType v1 = v0.O0();
                if (v1 != BsonType.END_OF_DOCUMENT) {
                    String v1 = v0.F0();
                    boolean v1 = v1.equals(p0);
                }
                if (v1 != 0) {
                    v0.close();
                    return 1;
                }
                try {
                    v0.w1();
                    // loop back -> :goto_9
                }
                v0.r0();
            }
            v0.close();
            return 0;
            catch (Throwable e) {
                catch (Throwable e) {
                    v0.close();
                    throw e;
                    IllegalArgumentException p0 = new IllegalArgumentException("key can not be null");
                    throw p0;
                }
            }
        }
    }

    public boolean containsValue(Object p0) {
        g v0 = this.createReader();
        try {
            v0.w0();
            BsonType v1 = v0.O0();
            if (v1 != BsonType.END_OF_DOCUMENT) {
                v0.v1();
                g0 v1 = n0.a(this.bytes, v0);
                boolean v1 = v1.equals(p0);
            }
            if (v1 == 0) { /* -> :cond_7 */ }
            v0.close();
            return 1;
        }
        try {
            v0.r0();
        }
        v0.close();
        return 0;
        catch (Throwable e) {
            catch (Throwable e) {
                v0.close();
                throw e;
            }
        }
    }

    // Signature: <T:Ljava/lang/Object;>(Lorg/bson/codecs/l0;)TT;
    public Object decode(org.bson.codecs.l0 p0) {
        Object p0 = this.decode(p0);
        return p0;
    }

    // Signature: <T:Ljava/lang/Object;>(Lorg/bson/codecs/o0;)TT;
    public Object decode(org.bson.codecs.o0 p0) {
        g v0 = this.createReader();
        try {
            p0$b v1 = p0.a();
            p0 v1 = v1.a();
            Object p0 = p0.b(v0, v1);
        }
        v0.close();
        return p0;
        catch (Throwable e) {
            v0.close();
            throw e;
        }
    }

    // Signature: ()Ljava/util/Set<Ljava/util/Map$Entry<Ljava/lang/String;Lorg/bson/g0;>;>;
    public java.util.Set entrySet() {
        BsonDocument v0 = this.toBsonDocument();
        Set v0 = v0.entrySet();
        return v0;
    }

    public boolean equals(Object p0) {
        BsonDocument v0 = this.toBsonDocument();
        boolean p0 = v0.equals(p0);
        return p0;
    }

    public Object get(Object p0) {
        g0 p0 = this.get(p0);
        return p0;
    }

    public org.bson.g0 get(Object p0) {
        a.d("key", p0);
        g v0 = this.createReader();
        try {
            v0.w0();
            BsonType v1 = v0.O0();
            if (v1 != BsonType.END_OF_DOCUMENT) {
                String v1 = v0.F0();
                boolean v1 = v1.equals(p0);
                if (v1 != 0) {
                    g0 p0 = n0.a(this.bytes, v0);
                }
                v0.close();
                return p0;
            }
            try {
                v0.w1();
                // loop back -> :goto_c
            }
            v0.r0();
        }
        v0.close();
        return 0;
        catch (Throwable e) {
            catch (Throwable e) {
                v0.close();
                throw e;
            }
        }
    }

    public org.bson.j0 getByteBuffer() {
        ByteBuffer v0 = ByteBuffer.wrap(this.bytes, this.offset, this.length);
        v0.order(ByteOrder.LITTLE_ENDIAN);
        k0 v1 = new k0(v0);
        return v1;
    }

    public String getFirstKey() {
        g v0 = this.createReader();
        try {
            v0.w0();
        }
        try {
            String v1 = v0.F0();
        }
        v0.close();
        return v1;
        catch (BsonInvalidOperationException e) {
            try {
                NoSuchElementException v1 = new NoSuchElementException();
                throw v1;
            }
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        v0.close();
                        throw e;
                    }
                }
            }
        }
    }

    public int hashCode() {
        BsonDocument v0 = this.toBsonDocument();
        int v0 = v0.hashCode();
        return v0;
    }

    public boolean isEmpty() {
        g v0 = this.createReader();
        try {
            v0.w0();
            BsonType v1 = v0.O0();
        }
        if (v1 != BsonType.END_OF_DOCUMENT) {
            v0.close();
            return 0;
        }
        try {
            0.r0();
        }
        0.close();
        return 1;
        catch (Throwable e) {
            catch (Throwable e) {
                1.close();
                throw e;
            }
        }
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set keySet() {
        BsonDocument v0 = this.toBsonDocument();
        Set v0 = v0.keySet();
        return v0;
    }

    public Object put(Object p0, Object p1) {
        g0 p0 = this.put(((String) p0), ((g0) p1));
        return p0;
    }

    public org.bson.g0 put(String p0, org.bson.g0 p1) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonDocument instances are immutable");
        throw p0;
    }

    // Signature: (Ljava/util/Map<+Ljava/lang/String;+Lorg/bson/g0;>;)V
    public void putAll(java.util.Map p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonDocument instances are immutable");
        throw p0;
    }

    public Object remove(Object p0) {
        g0 p0 = this.remove(p0);
        return p0;
    }

    public org.bson.g0 remove(Object p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonDocument instances are immutable");
        throw p0;
    }

    public int size() {
        g v0 = this.createReader();
        try {
            v0.w0();
            BsonType v2 = v0.O0();
            if (v2 != BsonType.END_OF_DOCUMENT) {
                v0.F0();
                v0.w1();
                // loop back -> :goto_8
            }
            v0.r0();
        }
        v0.close();
        return (0 + 1);
        catch (Throwable e) {
            v0.close();
            throw e;
        }
    }

    public String toJson() {
        a0 v0 = new a0();
        String v0 = this.toJson(v0);
        return v0;
    }

    public String toJson(org.bson.json.a0 p0) {
        StringWriter v0 = new StringWriter();
        f1 v1 = new f1();
        z v2 = new z(v0, p0);
        u0$b p0 = u0.a();
        u0 p0 = p0.b();
        v1.e(v2, this, p0);
        String p0 = v0.toString();
        return p0;
    }

    // Signature: ()Ljava/util/Collection<Lorg/bson/g0;>;
    public java.util.Collection values() {
        BsonDocument v0 = this.toBsonDocument();
        Collection v0 = v0.values();
        return v0;
    }

    // === Inner / Anonymous Class: RawBsonDocument$SerializationProxy ===
    // Source file: SourceFile
    class RawBsonDocument$SerializationProxy implements java.io.Serializable {
        private static final long serialVersionUID;
        private final byte[] bytes;

        RawBsonDocument$SerializationProxy(byte[] p0, int p1, int p2) {
            super();
            if (p0.length == p2) {
                this.bytes = p0;
            } else {
                this.bytes = new byte[][p2];
                System.arraycopy(p0, p1, new byte[][p2], 0, p2);
            }
        }

        private Object readResolve() {
            RawBsonDocument v0 = new RawBsonDocument(this.bytes);
            return v0;
        }

    }
}
