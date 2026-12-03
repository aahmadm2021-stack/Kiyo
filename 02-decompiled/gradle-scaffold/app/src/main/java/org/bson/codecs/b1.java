package org.bson.codecs;

import java.math.BigDecimal;
import org.bson.BsonInvalidOperationException;
import org.bson.BsonType;
import org.bson.a0;
import org.bson.types.Decimal128;

// Source file: SourceFile
abstract class b1 {
    static double a(org.bson.a0 p0) {
        BsonType v0 = p0.X0();
        int v2 = v0.ordinal();
        if (b1$a.a[v2] != 1) {
            if (b1$a.a[v2] != 2) {
                if (b1$a.a[v2] != 3) {
                    if (b1$a.a[v2] == 4) {
                        Decimal128 p0 = p0.k();
                        try {
                            double v0 = p0.doubleValue();
                            BigDecimal v3 = new BigDecimal(v0, b1$a.a[v2]);
                            Decimal128 v2 = new Decimal128(v3);
                            boolean v2 = p0.equals(v2);
                            if (v2 != 0) {
                            } else {
                                BsonInvalidOperationException v0 = b1.d(Double.class, p0);
                                throw v0;
                            }
                            catch (NumberFormatException e) {
                                BsonInvalidOperationException p0 = b1.d(Double.class, p0);
                                throw p0;
                                new Object[][v2][0] = v0;
                                String v0 = String.format("Invalid numeric type, found: %s", new Object[][v2]);
                                BsonInvalidOperationException p0 = new BsonInvalidOperationException(v0);
                                throw p0;
                                double v0 = p0.readDouble();
                                long v0 = p0.h();
                                if (Double.compare(v0, ((long) ((double) v0))) == 0) {
                                } else {
                                Long p0 = Long.valueOf(((double) v0), new Object[][v2]);
                                BsonInvalidOperationException p0 = b1.d(Double.class, p0);
                                throw p0;
                                int p0 = p0.g();
                                }
                                return ((double) p0);
                            }
                        }
                    }
                }
            }
        }
    }

    static int b(org.bson.a0 p0) {
        BsonType v0 = p0.X0();
        int v2 = v0.ordinal();
        if (b1$a.a[v2] != 1) {
            if (b1$a.a[v2] != 2) {
                if (b1$a.a[v2] != 3) {
                    if (b1$a.a[v2] == 4) {
                        Decimal128 p0 = p0.k();
                        int v0 = p0.intValue();
                        Decimal128 v1 = new Decimal128(((long) v0), 4);
                        boolean v1 = p0.equals(v1);
                        if (v1 != 0) {
                        } else {
                            BsonInvalidOperationException p0 = b1.d(Integer.class, p0);
                            throw p0;
                            new Object[][((long) v0)][0] = v0;
                            String v0 = String.format("Invalid numeric type, found: %s", new Object[][((long) v0)]);
                            BsonInvalidOperationException p0 = new BsonInvalidOperationException(v0);
                            throw p0;
                            double v0 = p0.readDouble();
                            if (Double.compare(v0, ((double) ((int) v0))) == 0) {
                            } else {
                                Double p0 = Double.valueOf(v0, new Object[][((long) v0)]);
                                BsonInvalidOperationException p0 = b1.d(Integer.class, p0);
                                throw p0;
                                long v0 = p0.h();
                                if (Double.compare(v0, ((long) ((int) v0))) == 0) {
                                } else {
                                Long p0 = Long.valueOf(((int) v0), new Object[][((long) v0)]);
                                BsonInvalidOperationException p0 = b1.d(Integer.class, p0);
                                throw p0;
                                int v0 = p0.g();
                                }
                                return v0;
                            }
                        }
                    }
                }
            }
        }
    }

    static long c(org.bson.a0 p0) {
        BsonType v0 = p0.X0();
        int v2 = v0.ordinal();
        if (b1$a.a[v2] != 1) {
            if (b1$a.a[v2] != 2) {
                if (b1$a.a[v2] != 3) {
                    if (b1$a.a[v2] == 4) {
                        Decimal128 p0 = p0.k();
                        long v0 = p0.longValue();
                        Decimal128 v2 = new Decimal128(v0, b1$a.a[v2]);
                        boolean v2 = p0.equals(v2);
                        if (v2 != 0) {
                        } else {
                            BsonInvalidOperationException p0 = b1.d(Long.class, p0);
                            throw p0;
                            new Object[][v2][0] = v0;
                            String v0 = String.format("Invalid numeric type, found: %s", new Object[][v2]);
                            BsonInvalidOperationException p0 = new BsonInvalidOperationException(v0);
                            throw p0;
                            double v0 = p0.readDouble();
                            if (Double.compare(v0, ((double) ((long) v0))) == 0) {
                            } else {
                                Double p0 = Double.valueOf(((long) v0), new Object[][v2]);
                                BsonInvalidOperationException p0 = b1.d(Long.class, p0);
                                throw p0;
                                long v0 = p0.h();
                                int p0 = p0.g();
                            }
                        }
                        return ((long) p0);
                    }
                }
            }
        }
    }

    private static org.bson.BsonInvalidOperationException d(Class p0, Number p1) {
        new Object[][2][0] = p1;
        new Object[][2][1] = p0;
        String p0 = String.format("Could not convert `%s` to a %s without losing precision", new Object[][2]);
        BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
        return v0;
    }

    // === Inner / Anonymous Class: b1$a ===
    // Source file: SourceFile
    abstract class b1$a {
        static final int[] a;

        static {
            BsonType[] v0 = BsonType.values();
            b1$a.a = new int[][v0.length];
            try {
                int v1 = BsonType.INT32.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = BsonType.INT64.ordinal();
                    b1$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = BsonType.DOUBLE.ordinal();
                        b1$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = BsonType.DECIMAL128.ordinal();
                            b1$a.a[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                        }
                    }
                }
            }
        }

    }
}
