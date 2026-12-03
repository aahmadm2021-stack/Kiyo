package org.bson.codecs;

import gc.a;
import hc.a;
import hc.b;
import hc.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bson.BsonType;
import org.bson.Document;
import org.bson.UuidRepresentation;
import org.bson.a0;
import org.bson.h0;
import org.bson.p0;

// Source file: SourceFile
public class q0 implements org.bson.codecs.l0 {
    private static final hc.c f;
    private static final org.bson.codecs.b0 g;
    private final org.bson.codecs.c0 a;
    private final hc.c b;
    private final org.bson.codecs.w0 c;
    private final org.bson.p0 d;
    private final org.bson.UuidRepresentation e;

    static {
        k1 v1 = new k1();
        new a[][3][0] = v1;
        f0 v1 = new f0();
        new a[][3][1] = v1;
        r0 v1 = new r0();
        new a[][3][2] = v1;
        List v0 = Arrays.asList(new a[][3]);
        c v0 = b.a(v0);
        q0.f = v0;
        b0 v0 = new b0();
        q0.g = v0;
    }

    public q0() {
        super(q0.f);
    }

    public q0(hc.c p0) {
        super(p0, q0.g);
    }

    public q0(hc.c p0, org.bson.codecs.b0 p1) {
        super(p0, p1, 0);
    }

    public q0(hc.c p0, org.bson.codecs.b0 p1, org.bson.p0 p2) {
        Object p1 = a.d("bsonTypeClassMap", p1);
        c0 v2 = new c0(((b0) p1), p0);
        d1 v3 = new d1();
        this.<init>(p0, v2, v3, p2, UuidRepresentation.JAVA_LEGACY);
    }

    private q0(hc.c p0, org.bson.codecs.c0 p1, org.bson.codecs.w0 p2, org.bson.p0 p3, org.bson.UuidRepresentation p4) {
        super();
        Object p0 = a.d("registry", p0);
        this.b = ((c) p0);
        this.a = p1;
        this.c = p2;
        if (p3 != 0) {
        } else {
            q0$a p3 = new q0$a(this);
        }
        this.d = p3;
        this.e = p4;
    }

    private void d(org.bson.h0 p0, org.bson.codecs.u0 p1, java.util.Map p2) {
        boolean v0 = p1.d();
        if (v0 != 0) {
            boolean v1 = p2.containsKey("_id");
            if (v1 != 0) {
                p0.b("_id");
                Object p2 = p2.get("_id");
                this.l(p0, p1, p2);
            }
        }
    }

    private java.util.List g(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        p0.R();
        ArrayList v0 = new ArrayList();
        BsonType v1 = p0.O0();
        if (v1 != BsonType.END_OF_DOCUMENT) {
            Object v1 = this.h(p0, p1);
            v0.add(v1);
            // loop back -> :goto_8
        }
        p0.e0();
        return v0;
    }

    private Object h(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonType v0 = p0.X0();
        if (v0 == BsonType.NULL) {
            p0.readNull();
            return 0;
        }
        if (v0 == BsonType.ARRAY) {
            List p0 = this.g(0, p1);
            return p0;
        }
        l0 v1 = this.a.a(v0);
        if (v0 == BsonType.BINARY) {
            int v0 = p0.S0();
            if (v0 == 16) {
                byte v0 = p0.v0();
                if (v0 != 3) {
                    if (v0 != 4) {
                    } else {
                        if (this.e != UuidRepresentation.JAVA_LEGACY) {
                            if (this.e == UuidRepresentation.STANDARD) {
                                l0 v1 = this.b.get(UUID.class);
                                if (this.e != UuidRepresentation.JAVA_LEGACY) {
                                if (this.e != UuidRepresentation.C_SHARP_LEGACY) {
                                if (this.e != UuidRepresentation.PYTHON_LEGACY) { /* -> :cond_5a */ }
                                }
                                }
                                l0 v1 = this.b.get(UUID.class);
                            }
                            Object p0 = v1.b(p0, p1);
                            Object p0 = this.d.transform(p0);
                            return p0;
                        }
                    }
                }
            }
        }
    }

    private boolean i(org.bson.codecs.u0 p0, String p1) {
        boolean p0 = p0.d();
        if (p0 != 0) {
            boolean p0 = p1.equals("_id");
            if (p0 != 0) {
            } else {
            }
            return 0;
        }
    }

    private void j(org.bson.h0 p0, Iterable p1, org.bson.codecs.u0 p2) {
        p0.N0();
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            this.l(p0, p2, v0);
            // loop back -> :goto_7
        }
        p0.F();
    }

    private void k(org.bson.h0 p0, java.util.Map p1, org.bson.codecs.u0 p2) {
        p0.c0();
        this.d(p0, p2, p1);
        Set p1 = p1.entrySet();
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            Object v1 = ((Map$Entry) v0).getKey();
            boolean v1 = this.i(p2, ((String) v1));
            if (v1 != 0) {
                // loop back -> :goto_e
            }
            Object v1 = ((Map$Entry) v0).getKey();
            p0.b(((String) v1));
            Object v0 = ((Map$Entry) v0).getValue();
            this.l(p0, p2, v0);
            // loop back -> :goto_e
        }
        p0.z0();
    }

    private void l(org.bson.h0 p0, org.bson.codecs.u0 p1, Object p2) {
        if (p2 == 0) {
            p0.i();
        } else {
            if ((p2 instanceof Iterable) != 0) {
                u0 p1 = p1.c();
                this.j(p0, ((Iterable) p2), p1);
            } else {
                if ((((Iterable) p2) instanceof Map) != 0) {
                    u0 p1 = p1.c();
                    this.k(p0, ((Map) ((Iterable) p2)), p1);
                } else {
                    Class v1 = ((Map) ((Iterable) p2)).getClass();
                    l0 v0 = this.b.get(v1);
                    p1.b(v0, p0, ((Map) ((Iterable) p2)));
                }
            }
        }
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.f(p0, ((Document) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Document p0 = this.e(p0, p1);
        return p0;
    }

    public Class c() {
        return Document.class;
    }

    public org.bson.Document e(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Document v0 = new Document();
        p0.w0();
        BsonType v1 = p0.O0();
        if (v1 != BsonType.END_OF_DOCUMENT) {
            String v1 = p0.F0();
            Object v2 = this.h(p0, p1);
            v0.put(v1, v2);
            // loop back -> :goto_8
        }
        p0.r0();
        return v0;
    }

    public void f(org.bson.h0 p0, org.bson.Document p1, org.bson.codecs.u0 p2) {
        this.k(p0, p1, p2);
    }

    // === Inner / Anonymous Class: q0$a ===
    // Source file: SourceFile
    class q0$a implements org.bson.p0 {
        final org.bson.codecs.q0 a;

        q0$a(org.bson.codecs.q0 p0) {
            this.a = p0;
            super();
        }

        public Object transform(Object p0) {
            return p0;
        }

    }
}
