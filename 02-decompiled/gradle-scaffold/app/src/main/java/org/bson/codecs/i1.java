package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.Symbol;

// Source file: SourceFile
public class i1 implements org.bson.codecs.l0 {
    public i1() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Symbol) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Symbol p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Symbol.class;
    }

    public org.bson.types.Symbol d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String p0 = p0.C();
        Symbol p1 = new Symbol(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.types.Symbol p1, org.bson.codecs.u0 p2) {
        String p1 = p1.getSymbol();
        p0.G(p1);
    }

}