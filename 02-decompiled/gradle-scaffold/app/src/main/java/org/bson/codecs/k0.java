package org.bson.codecs;

import org.bson.Document;
import org.bson.a0;
import org.bson.h0;
import org.bson.types.Code;
import org.bson.types.CodeWithScope;

// Source file: SourceFile
public class k0 implements org.bson.codecs.l0 {
    private final org.bson.codecs.l0 a;

    public k0(org.bson.codecs.l0 p0) {
        super();
        this.a = p0;
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((CodeWithScope) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        CodeWithScope p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return CodeWithScope.class;
    }

    public org.bson.types.CodeWithScope d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String v0 = p0.Z();
        Object p0 = this.a.b(p0, p1);
        CodeWithScope p1 = new CodeWithScope(v0, ((Document) p0));
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.types.CodeWithScope p1, org.bson.codecs.u0 p2) {
        String v0 = p1.getCode();
        p0.I0(v0);
        Document p1 = p1.getScope();
        this.a.a(p0, p1, p2);
    }

}