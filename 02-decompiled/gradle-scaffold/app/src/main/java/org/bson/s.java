package org.bson;

// Source file: SourceFile
public final class s extends org.bson.y implements Comparable {
    private final long a;

    public s(long p0) {
        super();
        this.a = p0;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((s) p0));
        return p0;
    }

    public int e(org.bson.s p0) {
        if (Double.compare(this.a, p0.a) < 0) {
        } else {
            if (Double.compare(this.a, p0.a) == 0) {
            } else {
            }
        }
        return 1;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (s.class != v3) {
            } else {
                if (Double.compare(this.a, ((s) p0).a) != 0) {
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
        return BsonType.INT64;
    }

    public int hashCode() {
        return ((int) (this.a ^ (this.a >>> 32)));
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonInt64{value=");
        v0.append(this.a, v2);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}