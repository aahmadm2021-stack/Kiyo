package org.bson.codecs;

import org.bson.BsonInvalidOperationException;
import org.bson.h0;

// Source file: SourceFile
public class g1 implements org.bson.codecs.l0 {
    public g1() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Short) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Short p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Short.class;
    }

    public Short d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        int p0 = b1.b(p0);
        if (p0 >= -32768) {
            if (p0 <= 32767) {
                Short p0 = Short.valueOf(((short) p0));
                return p0;
            }
        }
        Integer p0 = Integer.valueOf(p0);
        new Object[][1][0] = p0;
        String p0 = String.format("%s can not be converted into a Short.", new Object[][1]);
        BsonInvalidOperationException p1 = new BsonInvalidOperationException(p0);
        throw p1;
    }

    public void e(org.bson.h0 p0, Short p1, org.bson.codecs.u0 p2) {
        short p1 = p1.shortValue();
        p0.writeInt32(p1);
    }

}