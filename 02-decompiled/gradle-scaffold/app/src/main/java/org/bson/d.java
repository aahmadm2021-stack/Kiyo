package org.bson;

import java.lang.reflect.Array;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import jc.a;
import jc.d;
import jc.f;
import org.bson.types.BSONTimestamp;
import org.bson.types.Binary;
import org.bson.types.Code;
import org.bson.types.CodeWScope;
import org.bson.types.Decimal128;
import org.bson.types.MaxKey;
import org.bson.types.MinKey;
import org.bson.types.ObjectId;
import org.bson.types.Symbol;

// Source file: SourceFile
public class d implements org.bson.b {
    private org.bson.h a;
    private jc.f b;

    public d() {
        super();
    }

    private static void E(byte[] p0, int p1, long p2) {
        p0[p1] = ((byte) ((int) (p2 & 255)));
        p0[(p1 + 1)] = ((byte) ((int) ((p2 >> 8) & 255)));
        p0[(p1 + 2)] = ((byte) ((int) ((p2 >> 16) & 255)));
        p0[(p1 + 3)] = ((byte) ((int) ((p2 >> 24) & 255)));
        p0[(p1 + 4)] = ((byte) ((int) ((p2 >> 32) & 255)));
        p0[(p1 + 5)] = ((byte) ((int) ((p2 >> 40) & 255)));
        p0[(p1 + 6)] = ((byte) ((int) ((p2 >> 48) & 255)));
        p0[(p1 + 7)] = ((byte) ((int) ((p2 >> 56) & 255)));
    }

    private boolean e() {
        h$a v0 = this.a.U1();
        h$a v0 = v0.g();
        if (v0 == 0) {
        } else {
        }
        return 0;
    }

    protected void A(String p0, org.bson.types.Symbol p1) {
        this.r(p0);
        String p1 = p1.getSymbol();
        this.a.G(p1);
    }

    protected void B(String p0, org.bson.types.BSONTimestamp p1) {
        this.r(p0);
        int v1 = p1.getTime();
        int p1 = p1.getInc();
        e0 v0 = new e0(v1, p1);
        this.a.Y(v0);
    }

    protected void C(String p0, java.util.UUID p1) {
        this.r(p0);
        long v0 = p1.getMostSignificantBits();
        d.E(new byte[][16], 0, v0, v1);
        long v1 = p1.getLeastSignificantBits();
        d.E(new byte[][16], 8, v1, 0);
        f v0 = new f(BsonBinarySubType.UUID_LEGACY, new byte[][16]);
        this.a.n(v0);
    }

    public void D(jc.f p0) {
        if (this.a == 0) {
            this.b = p0;
            h v0 = new h(p0);
            this.a = v0;
            return;
        }
        IllegalStateException p0 = new IllegalStateException("Performing another operation at this moment");
        throw p0;
    }

    public byte[] a(org.bson.c p0) {
        a v0 = new a();
        this.D(v0);
        this.v(p0);
        this.c();
        byte[] p0 = v0.i();
        return p0;
    }

    protected void b(String p0, Object p1) {
        boolean v0 = "_transientFields".equals(p0);
        if (v0 != 0) {
            return;
        }
        boolean v0 = p0.contains("��");
        if (v0 == 0) {
            boolean v0 = "$where".equals(p0);
            if (v0 != 0) {
                if ((p1 instanceof String) != 0) {
                    Code v0 = new Code(((String) p1));
                    this.j(p0, v0);
                }
            }
            Object p1 = a.a(p1);
            if (p1 == 0) {
                this.s(p0);
            } else {
                if ((p1 instanceof Date) != 0) {
                    this.l(p0, ((Date) p1));
                } else {
                    if ((((Date) p1) instanceof Decimal128) != 0) {
                        this.m(p0, ((Decimal128) ((Date) p1)));
                    } else {
                        if ((((Decimal128) ((Date) p1)) instanceof Number) != 0) {
                            this.t(p0, ((Number) ((Decimal128) ((Date) p1))));
                        } else {
                            if ((((Number) ((Decimal128) ((Date) p1))) instanceof Character) != 0) {
                                String p1 = ((Number) ((Decimal128) ((Date) p1))).toString();
                                this.z(p0, p1);
                            } else {
                                if ((p1 instanceof String) != 0) {
                                String p1 = p1.toString();
                                this.z(p0, p1);
                                } else {
                                if ((p1 instanceof ObjectId) != 0) {
                                this.w(p0, ((ObjectId) p1));
                                } else {
                                if ((((ObjectId) p1) instanceof Boolean) == 0) { /* -> :cond_84 */ }
                                this.i(p0, ((Boolean) ((ObjectId) p1)));
                                if ((((Boolean) ((ObjectId) p1)) instanceof Pattern) == 0) { /* -> :cond_8f */ }
                                this.x(p0, ((Pattern) ((Boolean) ((ObjectId) p1))));
                                if ((((Pattern) ((Boolean) ((ObjectId) p1))) instanceof Iterable) == 0) { /* -> :cond_9a */ }
                                this.n(p0, ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))));
                                if ((((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))) instanceof c) == 0) { /* -> :cond_a5 */ }
                                this.u(p0, ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))));
                                if ((((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))) instanceof Map) == 0) { /* -> :cond_b0 */ }
                                this.o(p0, ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))));
                                if ((((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))) instanceof byte[]) == 0) { /* -> :cond_ba */ }
                                this.h(p0, ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))));
                                if ((((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))) instanceof Binary) == 0) { /* -> :cond_c4 */ }
                                this.g(p0, ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))))));
                                if ((((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))))) instanceof UUID) == 0) { /* -> :cond_ce */ }
                                this.C(p0, ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))));
                                Class v0 = ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))).getClass();
                                boolean v0 = v0.isArray();
                                if (v0 == 0) { /* -> :cond_dc */ }
                                this.f(p0, ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))));
                                if ((((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))) instanceof Symbol) == 0) { /* -> :cond_e6 */ }
                                this.A(p0, ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))))))));
                                if ((((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))))))) instanceof BSONTimestamp) == 0) { /* -> :cond_f0 */ }
                                this.B(p0, ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))));
                                if ((((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))) instanceof CodeWScope) == 0) { /* -> :cond_fa */ }
                                this.k(p0, ((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))))))))));
                                if ((((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1)))))))))))) instanceof Code) == 0) { /* -> :cond_104 */ }
                                this.j(p0, ((Code) ((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))))));
                                if ((((Code) ((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))))) instanceof MinKey) == 0) { /* -> :cond_10c */ }
                                this.q(p0);
                                if ((((Code) ((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))))) instanceof MaxKey) == 0) { /* -> :cond_114 */ }
                                this.p(p0);
                                boolean p0 = this.y(p0, ((Code) ((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))))));
                                if (p0 == 0) { /* -> :cond_11b */ }
                                }
                                }
                            }
                        }
                    }
                }
            }
            return;
            StringBuilder v0 = new StringBuilder();
            v0.append("Can't serialize ");
            Class p1 = ((Code) ((CodeWScope) ((BSONTimestamp) ((Symbol) ((UUID) ((Binary) ((byte[]) ((Map) ((c) ((Iterable) ((Pattern) ((Boolean) ((ObjectId) p1))))))))))))).getClass();
            v0.append(p1);
            String p1 = v0.toString();
            IllegalArgumentException p0 = new IllegalArgumentException(p1);
            throw p0;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("Document field names can't have a NULL character. (Bad Key: '");
        v0.append(p0);
        v0.append("')");
        String p0 = v0.toString();
        IllegalArgumentException p1 = new IllegalArgumentException(p0);
        throw p1;
    }

    public void c() {
        this.a.close();
        this.a = 0;
    }

    protected jc.f d() {
        return this.b;
    }

    protected void f(String p0, Object p1) {
        this.r(p0);
        this.a.N0();
        if ((p1 instanceof int[]) != 0) {
            if (0 < ((int[]) p1).length) {
                this.a.writeInt32(((int[]) p1)[0]);
                // loop back -> :goto_10
                if ((((int[]) p1) instanceof long[]) != 0) {
                    if ((0 + 1) < ((long[]) ((int[]) p1)).length) {
                        this.a.writeInt64(((long[]) ((int[]) p1))[(0 + 1)], this.a);
                        // loop back -> :goto_23
                        if ((((long[]) ((int[]) p1)) instanceof float[]) != 0) {
                            if (((0 + 1) + 1) < ((float[]) ((long[]) ((int[]) p1))).length) {
                                this.a.writeDouble(((double) ((float[]) ((long[]) ((int[]) p1)))[((0 + 1) + 1)]), v4);
                                // loop back -> :goto_36
                                if ((((float[]) ((long[]) ((int[]) p1))) instanceof short[]) != 0) {
                                if ((((0 + 1) + 1) + 1) < ((short[]) ((float[]) ((long[]) ((int[]) p1)))).length) {
                                this.a.writeInt32(((short[]) ((float[]) ((long[]) ((int[]) p1))))[(((0 + 1) + 1) + 1)]);
                                // loop back -> :goto_4a
                                if ((((short[]) ((float[]) ((long[]) ((int[]) p1)))) instanceof byte[]) == 0) { /* -> :cond_69 */ }
                                if (((((0 + 1) + 1) + 1) + 1) >= ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1))))).length) { /* -> :cond_b6 */ }
                                this.a.writeInt32(((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))[((((0 + 1) + 1) + 1) + 1)]);
                                // loop back -> :goto_5d
                                if ((((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1))))) instanceof double[]) == 0) { /* -> :cond_7c */ }
                                if ((((((0 + 1) + 1) + 1) + 1) + 1) >= ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))).length) { /* -> :cond_b6 */ }
                                this.a.writeDouble(((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1))))))[(((((0 + 1) + 1) + 1) + 1) + 1)], this.a);
                                // loop back -> :goto_70
                                if ((((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))) instanceof boolean[]) == 0) { /* -> :cond_8f */ }
                                if (((((((0 + 1) + 1) + 1) + 1) + 1) + 1) >= ((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1))))))).length) { /* -> :cond_b6 */ }
                                this.a.f(((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))))[((((((0 + 1) + 1) + 1) + 1) + 1) + 1)]);
                                // loop back -> :goto_83
                                if ((((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1))))))) instanceof String[]) == 0) { /* -> :cond_a2 */ }
                                if ((((((((0 + 1) + 1) + 1) + 1) + 1) + 1) + 1) >= ((String[]) ((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))))).length) { /* -> :cond_b6 */ }
                                this.a.writeString(((String[]) ((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1))))))))[(((((((0 + 1) + 1) + 1) + 1) + 1) + 1) + 1)]);
                                // loop back -> :goto_96
                                int p0 = Array.getLength(((String[]) ((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))))));
                                if (((((((((0 + 1) + 1) + 1) + 1) + 1) + 1) + 1) + 1) >= p0) { /* -> :cond_b6 */ }
                                String v1 = String.valueOf(((((((((0 + 1) + 1) + 1) + 1) + 1) + 1) + 1) + 1));
                                Object v2 = Array.get(((String[]) ((boolean[]) ((double[]) ((byte[]) ((short[]) ((float[]) ((long[]) ((int[]) p1)))))))), ((((((((0 + 1) + 1) + 1) + 1) + 1) + 1) + 1) + 1));
                                this.b(v1, v2);
                                // loop back -> :goto_a6
                                }
                                this.a.F();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected void g(String p0, org.bson.types.Binary p1) {
        this.r(p0);
        byte v1 = p1.getType();
        byte[] p1 = p1.getData();
        f v0 = new f(v1, p1);
        this.a.n(v0);
    }

    protected void h(String p0, byte[] p1) {
        this.r(p0);
        f v0 = new f(p1);
        this.a.n(v0);
    }

    protected void i(String p0, Boolean p1) {
        this.r(p0);
        boolean p1 = p1.booleanValue();
        this.a.f(p1);
    }

    protected void j(String p0, org.bson.types.Code p1) {
        this.r(p0);
        String p1 = p1.getCode();
        this.a.j0(p1);
    }

    protected void k(String p0, org.bson.types.CodeWScope p1) {
        this.r(p0);
        String v0 = p1.getCode();
        this.a.I0(v0);
        c p0 = p1.getScope();
        this.v(p0);
    }

    protected void l(String p0, java.util.Date p1) {
        this.r(p0);
        long v0 = p1.getTime();
        this.a.q0(v0, v1);
    }

    protected void m(String p0, org.bson.types.Decimal128 p1) {
        this.r(p0);
        this.a.V0(p1);
    }

    protected void n(String p0, Iterable p1) {
        this.r(p0);
        this.a.N0();
        Iterator p0 = p1.iterator();
        boolean p1 = p0.hasNext();
        if (p1 != 0) {
            Object p1 = p0.next();
            String v0 = String.valueOf(0);
            this.b(v0, p1);
            // loop back -> :goto_c
        }
        this.a.F();
    }

    protected void o(String p0, java.util.Map p1) {
        this.r(p0);
        this.a.c0();
        Set p0 = p1.entrySet();
        Iterator p0 = p0.iterator();
        boolean p1 = p0.hasNext();
        if (p1 != 0) {
            Object p1 = p0.next();
            Object v0 = ((Map$Entry) p1).getKey();
            Object p1 = ((Map$Entry) p1).getValue();
            this.b(((String) v0), p1);
            // loop back -> :goto_10
        }
        this.a.z0();
    }

    protected void p(String p0) {
        this.r(p0);
        this.a.l();
    }

    protected void q(String p0) {
        this.r(p0);
        this.a.W();
    }

    protected void r(String p0) {
        AbstractBsonWriter$State v0 = this.a.D1();
        if (v0 == AbstractBsonWriter$State.NAME) {
            this.a.b(p0);
        }
    }

    protected void s(String p0) {
        this.r(p0);
        this.a.i();
    }

    protected void t(String p0, Number p1) {
        this.r(p0);
        if ((p1 instanceof Integer) == 0) {
            if ((p1 instanceof Short) == 0) {
                if ((p1 instanceof Byte) == 0) {
                    if ((p1 instanceof AtomicInteger) != 0) {
                    } else {
                        if ((p1 instanceof Long) == 0) {
                            if ((p1 instanceof AtomicLong) != 0) {
                            } else {
                                if ((p1 instanceof Float) == 0) {
                                if ((p1 instanceof Double) != 0) {
                                } else {
                                StringBuilder v0 = new StringBuilder();
                                v0.append("Can't serialize ");
                                Class p1 = p1.getClass();
                                v0.append(p1);
                                String p1 = v0.toString();
                                IllegalArgumentException p0 = new IllegalArgumentException(p1);
                                throw p0;
                                }
                                }
                                double v0 = p1.doubleValue();
                                this.a.writeDouble(v0, "Can't serialize ");
                            } else {
                                long v0 = p1.longValue();
                                this.a.writeInt64(v0, "Can't serialize ");
                                int p1 = p1.intValue();
                                this.a.writeInt32(p1);
                            }
                        }
                    }
                }
            }
        }
    }

    protected int u(String p0, org.bson.c p1) {
        this.r(p0);
        int p0 = this.v(p1);
        return p0;
    }

    public int v(org.bson.c p0) {
        f v0 = this.d();
        int v0 = v0.getPosition();
        this.a.c0();
        boolean v1 = this.e();
        if (v1 != 0) {
            boolean v1 = p0.containsField("_id");
            if (v1 != 0) {
                Object v1 = p0.get("_id");
                this.b("_id", v1);
            }
        }
        Set v1 = p0.keySet();
        Iterator v1 = v1.iterator();
        boolean v3 = v1.hasNext();
        if (v3 != 0) {
            Object v3 = v1.next();
            boolean v4 = this.e();
            if (v4 != 0) {
                boolean v4 = ((String) v3).equals("_id");
                if (v4 != 0) {
                    // loop back -> :goto_2a
                }
            }
            Object v4 = p0.get(((String) v3));
            this.b(((String) v3), v4);
            // loop back -> :goto_2a
        }
        this.a.z0();
        f p0 = this.d();
        int p0 = p0.getPosition();
        return (p0 - v0);
    }

    protected void w(String p0, org.bson.types.ObjectId p1) {
        this.r(p0);
        this.a.I(p1);
    }

    protected void x(String p0, java.util.regex.Pattern p1) {
        this.r(p0);
        String v1 = p1.pattern();
        int p1 = p1.flags();
        String p1 = a.c(p1);
        b0 v0 = new b0(v1, p1);
        this.a.p(v0);
    }

    protected boolean y(String p0, Object p1) {
        return 0;
    }

    protected void z(String p0, String p1) {
        this.r(p0);
        this.a.writeString(p1);
    }

}