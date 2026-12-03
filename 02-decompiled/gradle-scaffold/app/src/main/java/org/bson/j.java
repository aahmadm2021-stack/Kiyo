package org.bson;

// Source file: SourceFile
public final class j extends org.bson.g0 implements Comparable {
    public static final org.bson.j b;
    public static final org.bson.j c;
    private final boolean a;

    static {
        j v0 = new j(1);
        j.b = v0;
        j v0 = new j(0);
        j.c = v0;
    }

    public j(boolean p0) {
        super();
        this.a = p0;
    }

    public static org.bson.j h(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        return j.c;
    }

    public int compareTo(Object p0) {
        int p0 = this.e(((j) p0));
        return p0;
    }

    public int e(org.bson.j p0) {
        Boolean v0 = Boolean.valueOf(this.a);
        Boolean p0 = Boolean.valueOf(p0.a);
        int p0 = v0.compareTo(p0);
        return p0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (j.class != v3) {
            } else {
                if (this.a != ((j) p0).a) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public boolean g() {
        return this.a;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.BOOLEAN;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonBoolean{value=");
        v0.append(this.a);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}