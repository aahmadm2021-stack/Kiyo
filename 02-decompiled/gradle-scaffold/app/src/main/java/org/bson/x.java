package org.bson;

// Source file: SourceFile
public final class x extends org.bson.g0 {
    public static final org.bson.x a;

    static {
        x v0 = new x();
        x.a = v0;
    }

    public x() {
        super();
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class p0 = p0.getClass();
            if (x.class != p0) {
            } else {
                return 1;
            }
        }
        return 0;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.NULL;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "BsonNull";
    }

}