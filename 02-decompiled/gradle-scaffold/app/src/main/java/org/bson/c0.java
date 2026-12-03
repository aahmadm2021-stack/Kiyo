package org.bson;

// Source file: SourceFile
public class c0 extends org.bson.g0 implements Comparable {
    private final String a;

    public c0(String p0) {
        super();
        if (p0 != 0) {
            this.a = p0;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Value can not be null");
        throw p0;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((c0) p0));
        return p0;
    }

    public int e(org.bson.c0 p0) {
        int p0 = this.a.compareTo(p0.a);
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
                boolean p0 = this.a.equals(((c0) p0).a);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public String g() {
        return this.a;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.STRING;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonString{value='");
        v0.append(this.a);
        v0.append(39);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}