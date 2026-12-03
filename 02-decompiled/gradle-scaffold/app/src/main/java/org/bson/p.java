package org.bson;

import java.math.BigDecimal;
import org.bson.types.Decimal128;

// Source file: SourceFile
public class p extends org.bson.y implements Comparable {
    private final double a;

    public p(double p0) {
        super();
        this.a = p0;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((p) p0));
        return p0;
    }

    public int e(org.bson.p p0) {
        int p0 = Double.compare(this.a, v1, p0.a, v3);
        return p0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v2 = this.getClass();
            Class v3 = p0.getClass();
            if (v2 != v3) {
            } else {
                int p0 = Double.compare(((p) p0).a, v3, this.a, v5);
                if (p0 != 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public org.bson.types.Decimal128 g() {
        boolean v0 = Double.isNaN(this.a, v1);
        if (v0 != 0) {
            return Decimal128.NaN;
        }
        boolean v0 = Double.isInfinite(this.a, v1);
        if (v0 != 0) {
            if (Double.compare(this.a, 0) > 0) {
            } else {
            }
            return Decimal128.NEGATIVE_INFINITY;
        }
        BigDecimal v1 = new BigDecimal(this.a, v3);
        Decimal128 v0 = new Decimal128(v1);
        return v0;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.DOUBLE;
    }

    public double h() {
        return this.a;
    }

    public int hashCode() {
        long v0 = Double.doubleToLongBits(this.a, v1);
        return ((int) (v0 ^ (v0 >>> 32)));
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonDouble{value=");
        v0.append(this.a, v2);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}