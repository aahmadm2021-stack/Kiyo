package org.bson;

import hc.c;
import java.io.InvalidObjectException;
import java.util.Collection;
import java.util.Set;
import org.bson.codecs.l0;
import org.bson.codecs.t0;
import org.bson.codecs.u0;

// Source file: SourceFile
// Generic Signature: <T:Ljava/lang/Object;>Lorg/bson/BsonDocument;
public final class BsonDocumentWrapper extends org.bson.BsonDocument {
    private static final long serialVersionUID;
    private final transient org.bson.codecs.t0 encoder;
    private org.bson.BsonDocument unwrapped;
    private final transient Object wrappedDocument;

    // Signature: (TT;Lorg/bson/codecs/t0;)V
    public BsonDocumentWrapper(Object p0, org.bson.codecs.t0 p1) {
        super();
        if (p0 != 0) {
            this.wrappedDocument = p0;
            this.encoder = p1;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Document can not be null");
        throw p0;
    }

    public static org.bson.BsonDocument asBsonDocument(Object p0, hc.c p1) {
        if (p0 == 0) {
            return 0;
        }
        if ((0 instanceof BsonDocument) != 0) {
            return ((BsonDocument) 0);
        }
        Class v1 = ((BsonDocument) 0).getClass();
        l0 p1 = p1.get(v1);
        BsonDocumentWrapper v0 = new BsonDocumentWrapper(((BsonDocument) 0), p1);
        return v0;
    }

    private org.bson.BsonDocument getUnwrapped() {
        if (this.encoder != 0) {
            if (this.unwrapped == 0) {
                BsonDocument v0 = new BsonDocument();
                o v1 = new o(v0);
                u0$b v4 = u0.a();
                u0 v4 = v4.b();
                this.encoder.a(v1, this.wrappedDocument, v4);
                this.unwrapped = v0;
            }
            return this.unwrapped;
        }
        BsonInvalidOperationException v0 = new BsonInvalidOperationException("Can not unwrap a BsonDocumentWrapper with no Encoder");
        throw v0;
    }

    private void readObject(java.io.ObjectInputStream p0) {
        InvalidObjectException p0 = new InvalidObjectException("Proxy required");
        throw p0;
    }

    private Object writeReplace() {
        BsonDocument v0 = this.getUnwrapped();
        return v0;
    }

    public void clear() {
        this.clear();
    }

    public Object clone() {
        BsonDocument v0 = this.clone();
        return v0;
    }

    public org.bson.BsonDocument clone() {
        BsonDocument v0 = this.getUnwrapped();
        BsonDocument v0 = v0.clone();
        return v0;
    }

    public boolean containsKey(Object p0) {
        BsonDocument v0 = this.getUnwrapped();
        boolean p0 = v0.containsKey(p0);
        return p0;
    }

    public boolean containsValue(Object p0) {
        BsonDocument v0 = this.getUnwrapped();
        boolean p0 = v0.containsValue(p0);
        return p0;
    }

    // Signature: ()Ljava/util/Set<Ljava/util/Map$Entry<Ljava/lang/String;Lorg/bson/g0;>;>;
    public java.util.Set entrySet() {
        BsonDocument v0 = this.getUnwrapped();
        Set v0 = v0.entrySet();
        return v0;
    }

    public boolean equals(Object p0) {
        BsonDocument v0 = this.getUnwrapped();
        boolean p0 = v0.equals(p0);
        return p0;
    }

    public Object get(Object p0) {
        g0 p0 = this.get(p0);
        return p0;
    }

    public org.bson.g0 get(Object p0) {
        BsonDocument v0 = this.getUnwrapped();
        g0 p0 = v0.get(p0);
        return p0;
    }

    // Signature: ()Lorg/bson/codecs/t0;
    public org.bson.codecs.t0 getEncoder() {
        return this.encoder;
    }

    // Signature: ()TT;
    public Object getWrappedDocument() {
        return this.wrappedDocument;
    }

    public int hashCode() {
        BsonDocument v0 = this.getUnwrapped();
        int v0 = v0.hashCode();
        return v0;
    }

    public boolean isEmpty() {
        BsonDocument v0 = this.getUnwrapped();
        boolean v0 = v0.isEmpty();
        return v0;
    }

    public boolean isUnwrapped() {
        if (this.unwrapped != 0) {
        } else {
        }
        return 0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set keySet() {
        BsonDocument v0 = this.getUnwrapped();
        Set v0 = v0.keySet();
        return v0;
    }

    public Object put(Object p0, Object p1) {
        g0 p0 = this.put(((String) p0), ((g0) p1));
        return p0;
    }

    public org.bson.g0 put(String p0, org.bson.g0 p1) {
        BsonDocument v0 = this.getUnwrapped();
        g0 p0 = v0.put(p0, p1);
        return p0;
    }

    // Signature: (Ljava/util/Map<+Ljava/lang/String;+Lorg/bson/g0;>;)V
    public void putAll(java.util.Map p0) {
        this.putAll(p0);
    }

    public Object remove(Object p0) {
        g0 p0 = this.remove(p0);
        return p0;
    }

    public org.bson.g0 remove(Object p0) {
        BsonDocument v0 = this.getUnwrapped();
        g0 p0 = v0.remove(p0);
        return p0;
    }

    public int size() {
        BsonDocument v0 = this.getUnwrapped();
        int v0 = v0.size();
        return v0;
    }

    public String toString() {
        BsonDocument v0 = this.getUnwrapped();
        String v0 = v0.toString();
        return v0;
    }

    // Signature: ()Ljava/util/Collection<Lorg/bson/g0;>;
    public java.util.Collection values() {
        BsonDocument v0 = this.getUnwrapped();
        Collection v0 = v0.values();
        return v0;
    }

}