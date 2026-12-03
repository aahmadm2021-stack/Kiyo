package org.bson.codecs;

import gc.a;
import org.bson.BsonInvalidOperationException;
import org.bson.a0;
import org.bson.h0;

// Source file: SourceFile
public class i0 implements org.bson.codecs.l0 {
    public i0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Character) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Character p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Character.class;
    }

    public Character d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String p0 = p0.readString();
        int p1 = p0.length();
        if (p1 == 1) {
            char p0 = p0.charAt(0);
            Character p0 = Character.valueOf(p0);
            return p0;
        }
        new Object[][1][0] = p0;
        String p0 = String.format("Attempting to decode the string '%s' to a character, but its length is not equal to one", new Object[][1]);
        BsonInvalidOperationException p1 = new BsonInvalidOperationException(p0);
        throw p1;
    }

    public void e(org.bson.h0 p0, Character p1, org.bson.codecs.u0 p2) {
        a.d("value", p1);
        String p1 = p1.toString();
        p0.writeString(p1);
    }

}