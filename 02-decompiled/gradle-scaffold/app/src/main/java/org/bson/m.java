package org.bson;

import gc.a;
import org.bson.types.Decimal128;

// Source file: SourceFile
public final class m extends org.bson.y {
    private final org.bson.types.Decimal128 a;

    public m(org.bson.types.Decimal128 p0) {
        super();
        a.d("value", p0);
        this.a = p0;
    }

    public org.bson.types.Decimal128 e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (m.class != v3) {
            } else {
                boolean p0 = this.a.equals(((m) p0).a);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.DECIMAL128;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonDecimal128{value=");
        v0.append(this.a);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}