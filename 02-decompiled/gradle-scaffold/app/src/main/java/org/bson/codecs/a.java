package org.bson.codecs;

import java.util.concurrent.atomic.AtomicBoolean;
import org.bson.a0;
import org.bson.h0;

// Source file: SourceFile
public class a implements org.bson.codecs.l0 {
    public a() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((AtomicBoolean) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        AtomicBoolean p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return AtomicBoolean.class;
    }

    public java.util.concurrent.atomic.AtomicBoolean d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        boolean p0 = p0.readBoolean();
        AtomicBoolean p1 = new AtomicBoolean(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, java.util.concurrent.atomic.AtomicBoolean p1, org.bson.codecs.u0 p2) {
        boolean p1 = p1.get();
        p0.f(p1);
    }

}