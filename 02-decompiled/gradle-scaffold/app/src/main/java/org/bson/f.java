package org.bson;

import java.util.Arrays;

// Source file: SourceFile
public class f extends org.bson.g0 {
    private final byte a;
    private final byte[] b;

    public f(byte p0, byte[] p1) {
        super();
        if (p1 != 0) {
            this.a = p0;
            this.b = p1;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("data may not be null");
        throw p0;
    }

    public f(org.bson.BsonBinarySubType p0, byte[] p1) {
        super();
        if (p0 != 0) {
            if (p1 != 0) {
                byte p0 = p0.getValue();
                this.a = p0;
                this.b = p1;
                return;
            }
            IllegalArgumentException p0 = new IllegalArgumentException("data may not be null");
            throw p0;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("type may not be null");
        throw p0;
    }

    public f(byte[] p0) {
        super(BsonBinarySubType.BINARY, p0);
    }

    static org.bson.f e(org.bson.f p0) {
        Object p0 = p0.b.clone();
        f v0 = new f(p0.a, ((byte[]) p0));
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
                boolean v2 = Arrays.equals(this.b, ((f) p0).b);
                if (v2 == 0) {
                    return 0;
                }
                if (this.a != ((f) p0).a) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public byte[] g() {
        return this.b;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.BINARY;
    }

    public byte h() {
        return this.a;
    }

    public int hashCode() {
        int v1 = Arrays.hashCode(this.b);
        return ((this.a * 31) + v1);
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonBinary{type=");
        v0.append(this.a);
        v0.append(", data=");
        String v1 = Arrays.toString(this.b);
        v0.append(v1);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}