package org.bson.codecs;

import java.util.concurrent.atomic.AtomicInteger;
import org.bson.h0;

// Source file: SourceFile
public class b implements org.bson.codecs.l0 {
    public b() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((AtomicInteger) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        AtomicInteger p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return AtomicInteger.class;
    }

    public java.util.concurrent.atomic.AtomicInteger d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        int p0 = b1.b(p0);
        AtomicInteger p1 = new AtomicInteger(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, java.util.concurrent.atomic.AtomicInteger p1, org.bson.codecs.u0 p2) {
        int p1 = p1.intValue();
        p0.writeInt32(p1);
    }

}