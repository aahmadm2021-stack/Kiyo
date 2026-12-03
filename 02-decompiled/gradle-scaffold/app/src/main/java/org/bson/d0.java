package org.bson;

// Source file: SourceFile
public class d0 extends org.bson.g0 {
    private final String a;

    public d0(String p0) {
        super();
        if (p0 != 0) {
            this.a = p0;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Value can not be null");
        throw p0;
    }

    public String e() {
        return this.a;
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
                boolean p0 = this.a.equals(((d0) p0).a);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.SYMBOL;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

    public String toString() {
        return this.a;
    }

}