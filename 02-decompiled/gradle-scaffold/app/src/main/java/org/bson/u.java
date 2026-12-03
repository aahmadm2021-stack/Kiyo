package org.bson;

// Source file: SourceFile
public class u extends org.bson.g0 {
    private final String a;
    private final org.bson.BsonDocument b;

    public u(String p0, org.bson.BsonDocument p1) {
        super();
        if (p0 != 0) {
            if (p1 != 0) {
                this.a = p0;
                this.b = p1;
                return;
            }
            IllegalArgumentException p0 = new IllegalArgumentException("scope can not be null");
            throw p0;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("code can not be null");
        throw p0;
    }

    static org.bson.u e(org.bson.u p0) {
        BsonDocument p0 = p0.b.clone();
        u v0 = new u(p0.a, p0);
        return v0;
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
                boolean v2 = this.a.equals(((u) p0).a);
                if (v2 == 0) {
                    return 0;
                }
                boolean p0 = this.b.equals(((u) p0).b);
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
        return BsonType.JAVASCRIPT_WITH_SCOPE;
    }

    public org.bson.BsonDocument h() {
        return this.b;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        int v1 = this.b.hashCode();
        return ((v0 * 31) + v1);
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonJavaScriptWithScope{code=");
        String v1 = this.g();
        v0.append(v1);
        v0.append("scope=");
        v0.append(this.b);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}