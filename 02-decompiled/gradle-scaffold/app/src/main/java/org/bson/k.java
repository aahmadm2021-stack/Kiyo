package org.bson;

// Source file: SourceFile
public class k extends org.bson.g0 implements Comparable {
    private final long a;

    public k(long p0) {
        super();
        this.a = p0;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((k) p0));
        return p0;
    }

    public int e(org.bson.k p0) {
        Long v0 = Long.valueOf(this.a, v1);
        Long p0 = Long.valueOf(p0.a, v2);
        int p0 = v0.compareTo(p0);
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
                if (Double.compare(this.a, ((k) p0).a) != 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public long g() {
        return this.a;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.DATE_TIME;
    }

    public int hashCode() {
        return ((int) (this.a ^ (this.a >>> 32)));
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonDateTime{value=");
        v0.append(this.a, v2);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}