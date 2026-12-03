package org.bson.codecs;

import org.bson.BsonDocumentWrapper;

// Source file: SourceFile
public class n implements org.bson.codecs.l0 {
    private final org.bson.codecs.l0 a;

    public n(org.bson.codecs.l0 p0) {
        super();
        this.a = p0;
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((BsonDocumentWrapper) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonDocumentWrapper p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return BsonDocumentWrapper.class;
    }

    public org.bson.BsonDocumentWrapper d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("Decoding into a BsonDocumentWrapper is not allowed");
        throw p0;
    }

    public void e(org.bson.h0 p0, org.bson.BsonDocumentWrapper p1, org.bson.codecs.u0 p2) {
        boolean v0 = p1.isUnwrapped();
        if (v0 != 0) {
            this.a.a(p0, p1, p2);
        } else {
            t0 v0 = p1.getEncoder();
            Object p1 = p1.getWrappedDocument();
            v0.a(p0, p1, p2);
        }
    }

}