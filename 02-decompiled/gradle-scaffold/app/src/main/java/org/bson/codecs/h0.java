package org.bson.codecs;

import org.bson.BsonInvalidOperationException;
import org.bson.h0;

// Source file: SourceFile
public class h0 implements org.bson.codecs.l0 {
    public h0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Byte) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Byte p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Byte.class;
    }

    public Byte d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        int p0 = b1.b(p0);
        if (p0 >= -128) {
            if (p0 <= 127) {
                Byte p0 = Byte.valueOf(((byte) p0));
                return p0;
            }
        }
        Integer p0 = Integer.valueOf(p0);
        new Object[][1][0] = p0;
        String p0 = String.format("%s can not be converted into a Byte.", new Object[][1]);
        BsonInvalidOperationException p1 = new BsonInvalidOperationException(p0);
        throw p1;
    }

    public void e(org.bson.h0 p0, Byte p1, org.bson.codecs.u0 p2) {
        byte p1 = p1.byteValue();
        p0.writeInt32(p1);
    }

}