package org.bson.json;

import org.bson.p;
import org.bson.types.Decimal128;

// Source file: SourceFile
class y {
    private final Object a;
    private final org.bson.json.JsonTokenType b;

    y(org.bson.json.JsonTokenType p0, Object p1) {
        super();
        this.a = p1;
        this.b = p0;
    }

    public org.bson.json.JsonTokenType a() {
        return this.b;
    }

    public Object b() {
        return this.a;
    }

    public Object c(Class p0) {
        try {
            if (Long.class == p0) {
                if ((this.a instanceof Integer) != 0) {
                    long v0 = ((Integer) this.a).longValue();
                    Long v0 = Long.valueOf(v0, (this.a instanceof Integer));
                    Object p0 = p0.cast(v0);
                    return p0;
                }
                if ((v0 instanceof String) != 0) {
                    Long v0 = Long.valueOf(((String) v0));
                    Object p0 = p0.cast(v0);
                    return p0;
                    if (Integer.class == p0) {
                        if ((this.a instanceof String) != 0) {
                            Integer v0 = Integer.valueOf(((String) this.a));
                            Object p0 = p0.cast(v0);
                            return p0;
                            if (Double.class == p0) {
                                if ((this.a instanceof String) != 0) {
                                Double v0 = Double.valueOf(((String) this.a));
                                Object p0 = p0.cast(v0);
                                return p0;
                                if (Decimal128.class == p0) {
                                if ((this.a instanceof Integer) != 0) {
                                int v1 = ((Integer) this.a).intValue();
                                Decimal128 v0 = new Decimal128(((long) v1), v2);
                                Object p0 = p0.cast(v0);
                                return p0;
                                }
                                if ((v0 instanceof Long) != 0) {
                                long v1 = ((Long) this.a).longValue();
                                Decimal128 v0 = new Decimal128(v1, v2);
                                Object p0 = p0.cast(v0);
                                return p0;
                                }
                                if ((v0 instanceof Double) != 0) {
                                double v2 = ((Double) v0).doubleValue();
                                p v1 = new p(v2, v3);
                                Decimal128 v0 = v1.g();
                                Object p0 = p0.cast(v0);
                                return p0;
                                }
                                if ((v0 instanceof String) != 0) {
                                Decimal128 v0 = Decimal128.parse(((String) v0));
                                Object p0 = p0.cast(v0);
                                return p0;
                                }
                                }
                                }
                                Object p0 = p0.cast(this.a);
                            }
                            return p0;
                            catch (Exception e) {
                                new Object[][2][0] = this.a;
                                String p0 = p0.getName();
                                new Object[][2][1] = p0;
                                String p0 = String.format("Exception converting value '%s' to type %s", new Object[][2]);
                                new Object[][1][0] = e;
                                JsonParseException v1 = new JsonParseException(p0, new Object[][1]);
                                throw v1;
                            }
                        }
                    }
                }
            }
        }
    }

}