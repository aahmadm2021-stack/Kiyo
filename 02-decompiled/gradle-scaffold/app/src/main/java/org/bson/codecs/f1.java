package org.bson.codecs;

import jc.a;
import jc.e;
import org.bson.RawBsonDocument;
import org.bson.g;
import org.bson.h;
import org.bson.h0;
import org.bson.j0;

// Source file: SourceFile
public class f1 implements org.bson.codecs.l0 {
    public f1() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((RawBsonDocument) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        RawBsonDocument p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return RawBsonDocument.class;
    }

    public org.bson.RawBsonDocument d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        a p1 = new a(0);
        h v1 = new h(p1);
        try {
            v1.s0(p0);
            byte[] v2 = p1.W();
            int v3 = p1.getPosition();
            RawBsonDocument p0 = new RawBsonDocument(v2, 0, v3);
        }
        v1.close();
        p1.close();
        return p0;
        catch (Throwable e) {
            v1.close();
            p1.close();
            throw e;
        }
    }

    public void e(org.bson.h0 p0, org.bson.RawBsonDocument p1, org.bson.codecs.u0 p2) {
        j0 p1 = p1.getByteBuffer();
        e v0 = new e(p1);
        g p2 = new g(v0);
        try {
            p0.s0(p2);
        }
        p2.close();
        return;
        catch (Throwable e) {
            p2.close();
            throw e;
        }
    }

}