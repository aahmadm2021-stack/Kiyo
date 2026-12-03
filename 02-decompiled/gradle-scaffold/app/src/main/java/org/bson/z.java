package org.bson;

import org.bson.types.ObjectId;

// Source file: SourceFile
public class z extends org.bson.g0 implements Comparable {
    private final org.bson.types.ObjectId a;

    public z(org.bson.types.ObjectId p0) {
        super();
        if (p0 != 0) {
            this.a = p0;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("value may not be null");
        throw p0;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((z) p0));
        return p0;
    }

    public int e(org.bson.z p0) {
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
                boolean p0 = this.a.equals(((z) p0).a);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public org.bson.types.ObjectId g() {
        return this.a;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.OBJECT_ID;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonObjectId{value=");
        String v1 = this.a.toHexString();
        v0.append(v1);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}