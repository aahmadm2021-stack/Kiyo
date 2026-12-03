package org.bson.codecs;

import org.bson.BsonInvalidOperationException;
import org.bson.h0;

// Source file: SourceFile
public class v0 implements org.bson.codecs.l0 {
    public v0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Float) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Float p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Float.class;
    }

    public Float d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        double p0 = b1.a(p0);
        if (Double.compare(p0, 0xc7efffffe0000000L) >= 0) {
            if (Double.compare(p0, 0x47efffffe0000000L) <= 0) {
                Float p0 = Float.valueOf(((float) p0));
                return p0;
            }
        }
        Double p0 = Double.valueOf(p0, p1);
        new Object[][1][0] = p0;
        String p0 = String.format("%s can not be converted into a Float.", new Object[][1]);
        BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
        throw v0;
    }

    public void e(org.bson.h0 p0, Float p1, org.bson.codecs.u0 p2) {
        float p1 = p1.floatValue();
        p0.writeDouble(((double) p1), p2);
    }

}