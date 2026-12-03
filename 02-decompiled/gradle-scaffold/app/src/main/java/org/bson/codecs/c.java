package org.bson.codecs;

import java.util.concurrent.atomic.AtomicLong;
import org.bson.h0;

// Source file: SourceFile
public class c implements org.bson.codecs.l0 {
    public c() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((AtomicLong) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        AtomicLong p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return AtomicLong.class;
    }

    public java.util.concurrent.atomic.AtomicLong d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        long v0 = b1.c(p0);
        AtomicLong p1 = new AtomicLong(v0, v1);
        return p1;
    }

    public void e(org.bson.h0 p0, java.util.concurrent.atomic.AtomicLong p1, org.bson.codecs.u0 p2) {
        long p1 = p1.longValue();
        p0.writeInt64(p1, p2);
    }

}