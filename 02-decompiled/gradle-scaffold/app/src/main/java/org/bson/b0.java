package org.bson;

import gc.a;
import java.util.Arrays;

// Source file: SourceFile
public final class b0 extends org.bson.g0 {
    private final String a;
    private final String b;

    public b0(String p0, String p1) {
        super();
        Object p0 = a.d("pattern", p0);
        this.a = ((String) p0);
        if (p1 == 0) {
        } else {
            String p0 = this.h(p1);
        }
        this.b = p0;
    }

    private String h(String p0) {
        char[] p0 = p0.toCharArray();
        Arrays.sort(p0);
        String v0 = new String(p0);
        return v0;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            if (b0.class != v3) {
            } else {
                boolean v2 = this.b.equals(((b0) p0).b);
                if (v2 == 0) {
                    return 0;
                }
                boolean p0 = this.a.equals(((b0) p0).a);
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
        return BsonType.REGULAR_EXPRESSION;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        int v1 = this.b.hashCode();
        return ((v0 * 31) + v1);
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonRegularExpression{pattern='");
        v0.append(this.a);
        v0.append(39);
        v0.append(", options='");
        v0.append(this.b);
        v0.append(39);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}