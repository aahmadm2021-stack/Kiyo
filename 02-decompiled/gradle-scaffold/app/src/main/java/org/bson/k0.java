package org.bson;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicInteger;

// Source file: SourceFile
public class k0 implements org.bson.j0 {
    private java.nio.ByteBuffer a;
    private final java.util.concurrent.atomic.AtomicInteger b;

    public k0(java.nio.ByteBuffer p0) {
        super();
        AtomicInteger v0 = new AtomicInteger(1);
        this.b = v0;
        ByteBuffer p0 = p0.order(ByteOrder.LITTLE_ENDIAN);
        this.a = p0;
    }

    public double a() {
        double v0 = this.a.getDouble();
        return v0;
    }

    public long b() {
        long v0 = this.a.getLong();
        return v0;
    }

    public int c() {
        int v0 = this.a.limit();
        return v0;
    }

    public int d() {
        int v0 = this.a.position();
        return v0;
    }

    public byte[] e() {
        byte[] v0 = this.a.array();
        return v0;
    }

    public org.bson.j0 f(byte[] p0) {
        this.a.get(p0);
        return this;
    }

    public org.bson.j0 g(java.nio.ByteOrder p0) {
        this.a.order(p0);
        return this;
    }

    public byte get() {
        byte v0 = this.a.get();
        return v0;
    }

    public int h() {
        int v0 = this.a.getInt();
        return v0;
    }

    public int i() {
        int v0 = this.a.remaining();
        return v0;
    }

    public org.bson.j0 j(int p0) {
        this.a.position(p0);
        return this;
    }

    public void release() {
        int v0 = this.b.decrementAndGet();
        if (v0 >= 0) {
            int v0 = this.b.get();
            if (v0 == 0) {
                this.a = 0;
            }
            return;
        }
        this.b.incrementAndGet();
        IllegalStateException v0 = new IllegalStateException("Attempted to decrement the reference count below 0");
        throw v0;
    }

}