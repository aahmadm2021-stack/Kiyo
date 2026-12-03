package org.bson;

import org.bson.types.ObjectId;

// Source file: SourceFile
public class l extends org.bson.g0 {
    private final String a;
    private final org.bson.types.ObjectId b;

    public l(String p0, org.bson.types.ObjectId p1) {
        super();
        if (p0 != 0) {
            if (p1 != 0) {
                this.a = p0;
                this.b = p1;
                return;
            }
            IllegalArgumentException p0 = new IllegalArgumentException("id can not be null");
            throw p0;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("namespace can not be null");
        throw p0;
    }

    public org.bson.types.ObjectId e() {
        return this.b;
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
                boolean v2 = this.b.equals(((l) p0).b);
                if (v2 == 0) {
                    return 0;
                }
                boolean p0 = this.a.equals(((l) p0).a);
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
        return BsonType.DB_POINTER;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        int v1 = this.b.hashCode();
        return ((v0 * 31) + v1);
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonDbPointer{namespace='");
        v0.append(this.a);
        v0.append(39);
        v0.append(", id=");
        v0.append(this.b);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}