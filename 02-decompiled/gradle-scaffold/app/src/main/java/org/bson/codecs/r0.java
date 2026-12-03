package org.bson.codecs;

import gc.a;
import hc.c;
import org.bson.Document;
import org.bson.types.CodeWithScope;

// Source file: SourceFile
public class r0 implements hc.a {
    private final org.bson.codecs.b0 a;
    private final org.bson.p0 b;

    public r0() {
        b0 v0 = new b0();
        super(v0);
    }

    public r0(org.bson.codecs.b0 p0) {
        super(p0, 0);
    }

    public r0(org.bson.codecs.b0 p0, org.bson.p0 p1) {
        super();
        Object p0 = a.d("bsonTypeClassMap", p0);
        this.a = ((b0) p0);
        this.b = p1;
    }

    public org.bson.codecs.l0 a(Class p0, hc.c p1) {
        if (p0 == CodeWithScope.class) {
            l0 p1 = p1.get(Document.class);
            k0 p0 = new k0(p1);
            return p0;
        }
        if (p0 == Document.class) {
            q0 p0 = new q0(p1, this.a, this.b);
            return p0;
        }
        return 0;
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
                boolean v2 = this.a.equals(((r0) p0).a);
                if (v2 == 0) {
                    return 0;
                }
                if (this.b != 0) {
                    boolean p0 = this.b.equals(((r0) p0).b);
                    if (p0 == 0) {
                        if (p0 != 0) {
                            return 0;
                        }
                    }
                    return 1;
                    return 0;
                }
            }
        }
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        if (this.b != 0) {
            int v1 = this.b.hashCode();
        } else {
        }
        return ((v0 * 31) + 0);
    }

}