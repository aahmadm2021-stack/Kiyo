package org.bson;

import ic.h;

// Source file: SourceFile
public final class e0 extends org.bson.g0 implements Comparable {
    private final long a;

    public e0(int p0, int p1) {
        super();
        this.a = ((((long) p1) & 0x00000000ffffffffL) | (((long) p0) << 32));
    }

    public e0(long p0) {
        super();
        this.a = p0;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((e0) p0));
        return p0;
    }

    public int e(org.bson.e0 p0) {
        int p0 = h.a(this.a, v1, p0.a, v3);
        return p0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (e0.class != v3) {
            } else {
                if (Double.compare(this.a, ((e0) p0).a) != 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public int g() {
        return ((int) this.a);
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.TIMESTAMP;
    }

    public int h() {
        return ((int) (this.a >> 32));
    }

    public int hashCode() {
        return ((int) (this.a ^ (this.a >>> 32)));
    }

    public long j() {
        return this.a;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("Timestamp{value=");
        long v1 = this.j();
        v0.append(v1, v2);
        v0.append(", seconds=");
        int v1 = this.h();
        v0.append(v1);
        v0.append(", inc=");
        int v1 = this.g();
        v0.append(v1);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}