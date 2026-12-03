package org.bson.json;

import ic.a;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.bson.AbstractBsonReader;
import org.bson.BsonBinarySubType;
import org.bson.BsonContextType;
import org.bson.BsonInvalidOperationException;
import org.bson.BsonType;
import org.bson.b0;
import org.bson.e0;
import org.bson.f0;
import org.bson.f;
import org.bson.l;
import org.bson.types.Decimal128;
import org.bson.types.MaxKey;
import org.bson.types.MinKey;
import org.bson.types.ObjectId;

// Source file: SourceFile
public class u extends org.bson.AbstractBsonReader {
    private final org.bson.json.JsonScanner f;
    private org.bson.json.y g;
    private Object h;

    public u(String p0) {
        JsonScanner v0 = new JsonScanner(p0);
        super(v0);
    }

    private u(org.bson.json.JsonScanner p0) {
        super();
        this.f = p0;
        u$b p0 = new u$b(this, 0, BsonContextType.TOP_LEVEL);
        this.q1(p0);
    }

    static org.bson.json.y A1(org.bson.json.u p0) {
        return p0.g;
    }

    static org.bson.json.y B1(org.bson.json.u p0, org.bson.json.y p1) {
        p0.g = p1;
        return p1;
    }

    static Object C1(org.bson.json.u p0) {
        return p0.h;
    }

    static Object D1(org.bson.json.u p0, Object p1) {
        p0.h = p1;
        return p1;
    }

    static org.bson.json.JsonScanner E1(org.bson.json.u p0) {
        return p0.f;
    }

    static void F1(org.bson.json.u p0, org.bson.AbstractBsonReader$b p1) {
        p0.q1(p1);
    }

    private static byte[] G1(String p0) {
        int v0 = p0.length();
        if ((v0 % 2) == 0) {
            int v0 = p0.length();
            int v2 = p0.length();
            if (0 < v2) {
                char v2 = p0.charAt(0);
                int v2 = Character.digit(v2, 16);
                char v4 = p0.charAt((0 + 1));
                int v3 = Character.digit(v4, 16);
                if (v2 != -1) {
                    if (v3 != -1) {
                        new byte[][(v0 / 2)][(0 / 2)] = ((byte) ((v2 * 16) + v3));
                        // loop back -> :goto_11
                    }
                }
                StringBuilder v1 = new StringBuilder();
                v1.append("A hex string can only contain the characters 0-9, A-F, a-f: ");
                v1.append(p0);
                String p0 = v1.toString();
                IllegalArgumentException v0 = new IllegalArgumentException(p0);
                throw v0;
            }
            return v0;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("A hex string must contain an even number of characters: ");
        v1.append(p0);
        String p0 = v1.toString();
        IllegalArgumentException v0 = new IllegalArgumentException(p0);
        throw v0;
    }

    private org.bson.json.y I1() {
        if (this.g != 0) {
            this.g = 0;
            return this.g;
        }
        y v0 = this.f.c();
        return v0;
    }

    private void J1(org.bson.json.y p0) {
        if (this.g == 0) {
            this.g = p0;
            return;
        }
        BsonInvalidOperationException p0 = new BsonInvalidOperationException("There is already a pending token.");
        throw p0;
    }

    private byte K1() {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 != JsonTokenType.STRING) {
            JsonTokenType v1 = v0.a();
            if (v1 == JsonTokenType.INT32) {
            } else {
                Object v0 = v0.b();
                new Object[][1][0] = v0;
                JsonParseException v1 = new JsonParseException("JSON reader expected a string or number but found '%s'.", new Object[][1]);
                throw v1;
            }
        }
        JsonTokenType v1 = "JSON reader expected a string or number but found '%s'.".a();
        if (v1 == new Object[][1]) {
            Object v0 = "JSON reader expected a string or number but found '%s'.".c(String.class);
            int v0 = Integer.parseInt(((String) v0), 16);
            return ((byte) v0);
        }
        Object v0 = ((byte) v0).c(Integer.class);
        byte v0 = ((Integer) v0).byteValue();
        return v0;
    }

    private org.bson.types.ObjectId L1() {
        this.P1(JsonTokenType.COLON);
        this.P1(JsonTokenType.BEGIN_OBJECT);
        this.Q1(JsonTokenType.STRING, "$oid");
        ObjectId v0 = this.q2();
        return v0;
    }

    private int M1() {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.INT32) {
            Object v0 = v0.c(Integer.class);
            int v0 = ((Integer) v0).intValue();
        } else {
            JsonTokenType v1 = v0.a();
            if (v1 == JsonTokenType.INT64) {
                Object v0 = v0.c(Long.class);
                int v0 = ((Long) v0).intValue();
                return v0;
            }
            Object v0 = v0.b();
            new Object[][1][0] = v0;
            JsonParseException v1 = new JsonParseException("JSON reader expected an integer but found '%s'.", new Object[][1]);
            throw v1;
        }
    }

    private String N1() {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.STRING) {
            Object v0 = v0.c(String.class);
            return ((String) v0);
        }
        Object v0 = ((String) v0).b();
        new Object[][1][0] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected a string but found '%s'.", new Object[][1]);
        throw v1;
    }

    private void O1(String p0) {
        if (p0 != 0) {
            y v0 = this.I1();
            JsonTokenType v1 = v0.a();
            if (v1 != JsonTokenType.STRING) {
                if (v1 == JsonTokenType.UNQUOTED_STRING) {
                    Object v1 = v0.b();
                    boolean v1 = p0.equals(v1);
                    if (v1 != 0) {
                        return;
                    }
                }
                new Object[][2][0] = p0;
                Object v0 = v0.b();
                new Object[][2][1] = v0;
                JsonParseException v1 = new JsonParseException("JSON reader expected '%s' but found '%s'.", new Object[][2]);
                throw v1;
                IllegalArgumentException p0 = new IllegalArgumentException("Can't be null");
                throw p0;
            }
        }
    }

    private void P1(org.bson.json.JsonTokenType p0) {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (p0 == v1) {
            return;
        }
        new Object[][2][0] = p0;
        Object v0 = v0.b();
        new Object[][2][1] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected token type '%s' but found '%s'.", new Object[][2]);
        throw v1;
    }

    private void Q1(org.bson.json.JsonTokenType p0, Object p1) {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (p0 == v1) {
            Object p0 = v0.b();
            boolean p0 = p1.equals(p0);
            if (p0 != 0) {
                return;
            }
            new Object[][2][0] = p1;
            Object p1 = v0.b();
            new Object[][2][1] = p1;
            JsonParseException p0 = new JsonParseException("JSON reader expected '%s' but found '%s'.", new Object[][2]);
            throw p0;
        }
        new Object[][2][0] = p0;
        Object p0 = v0.b();
        new Object[][2][1] = p0;
        JsonParseException p1 = new JsonParseException("JSON reader expected token type '%s' but found '%s'.", new Object[][2]);
        throw p1;
    }

    private org.bson.f R1() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.INT32) {
            this.P1(JsonTokenType.COMMA);
            y v1 = this.I1();
            JsonTokenType v2 = v1.a();
            if (v2 != JsonTokenType.UNQUOTED_STRING) {
                JsonTokenType v2 = v1.a();
                if (v2 == JsonTokenType.STRING) {
                } else {
                    Object v1 = v1.b();
                    new Object[][1][0] = v1;
                    JsonParseException v0 = new JsonParseException("JSON reader expected a string but found '%s'.", new Object[][1]);
                    throw v0;
                }
            }
            this.P1(JsonTokenType.RIGHT_PAREN);
            Object v1 = "JSON reader expected a string but found '%s'.".c(String.class);
            byte[] v1 = a.b(((String) v1));
            Object v0 = v0.c(Integer.class);
            byte v0 = ((Integer) v0).byteValue();
            f v2 = new f(v0, v1);
            return v2;
        }
        Object v0 = v0.b();
        new Object[][1][Integer.class] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected a binary subtype but found '%s'.", new Object[][1]);
        throw v1;
    }

    private org.bson.f S1(String p0) {
        u$c v1 = new u$c(this);
        try {
            this.P1(JsonTokenType.COLON);
            boolean v3 = p0.equals("$binary");
            if (v3 != 0) {
                y v3 = this.I1();
                JsonTokenType v3 = v3.a();
                if (v3 == JsonTokenType.BEGIN_OBJECT) {
                    y p0 = this.I1();
                    Object p0 = p0.c(String.class);
                    boolean v3 = ((String) p0).equals("base64");
                }
                if (v3 != 0) {
                    try {
                        this.P1(JsonTokenType.COLON);
                        String p0 = this.N1();
                        byte[] p0 = a.b(p0);
                        this.P1(JsonTokenType.COMMA);
                        this.O1("subType");
                        this.P1(JsonTokenType.COLON);
                        byte v0 = this.K1();
                    } else {
                        boolean v3 = p0.equals("subType");
                        if (v3 != 0) {
                            this.P1(JsonTokenType.COLON);
                            byte p0 = this.K1();
                            this.P1(JsonTokenType.COMMA);
                            this.O1(v0);
                            this.P1(JsonTokenType.COLON);
                            String v0 = this.N1();
                            byte[] v0 = a.b(v0);
                            this.P1(JsonTokenType.END_OBJECT);
                            this.P1(JsonTokenType.END_OBJECT);
                            f v2 = new f(p0, v0);
                        }
                        v1.d();
                        return v2;
                    }
                    try {
                        StringBuilder v2 = new StringBuilder();
                        v2.append("Unexpected key for $binary: ");
                        v2.append(v0);
                        String p0 = v2.toString();
                        JsonParseException v0 = new JsonParseException(p0);
                        throw v0;
                        v1.c();
                        f p0 = this.d2(p0);
                    }
                    v1.d();
                    return p0;
                    try {
                        v1.c();
                        f p0 = this.d2(p0);
                    }
                    v1.d();
                    return p0;
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                v1.d();
                                throw e;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private org.bson.l T1() {
        this.P1(JsonTokenType.LEFT_PAREN);
        String v0 = this.N1();
        this.P1(JsonTokenType.COMMA);
        String v2 = this.N1();
        ObjectId v1 = new ObjectId(v2);
        this.P1(JsonTokenType.RIGHT_PAREN);
        l v2 = new l(v0, v1);
        return v2;
    }

    private long U1() {
        SimpleDateFormat v0 = new SimpleDateFormat("EEE MMM dd yyyy HH:mm:ss z", Locale.ENGLISH);
        this.P1(JsonTokenType.LEFT_PAREN);
        y v1 = this.I1();
        JsonTokenType v2 = v1.a();
        if (v2 == JsonTokenType.RIGHT_PAREN) {
            Date v0 = new Date();
            long v0 = v0.getTime();
            return v0;
        }
        JsonTokenType v2 = v1.a();
        if (v2 == JsonTokenType.STRING) {
            this.P1(JsonTokenType.RIGHT_PAREN);
            Object v1 = v1.c(String.class);
            ParsePosition v2 = new ParsePosition(0);
            Date v0 = v0.parse(((String) v1), v2);
            if (v0 != 0) {
                int v2 = v2.getIndex();
                int v3 = ((String) v1).length();
                if (v2 == v3) {
                    long v0 = v0.getTime();
                    return v0;
                }
            }
            new Object[][1][0] = ((String) v1);
            JsonParseException v0 = new JsonParseException("JSON reader expected a date in 'EEE MMM dd yyyy HH:mm:ss z' format but found '%s'.", new Object[][1]);
            throw v0;
        }
        JsonTokenType v0 = "JSON reader expected a date in 'EEE MMM dd yyyy HH:mm:ss z' format but found '%s'.".a();
        if (v0 != JsonTokenType.INT32) {
            JsonTokenType v0 = "JSON reader expected a date in 'EEE MMM dd yyyy HH:mm:ss z' format but found '%s'.".a();
            if (v0 == JsonTokenType.INT64) {
            } else {
                Object v1 = "JSON reader expected a date in 'EEE MMM dd yyyy HH:mm:ss z' format but found '%s'.".b();
                new Object[][1][0] = v1;
                JsonParseException v0 = new JsonParseException("JSON reader expected an integer or a string but found '%s'.", new Object[][1]);
                throw v0;
            }
        }
        if (0 < 7) {
            Object v1 = "JSON reader expected an integer or a string but found '%s'.".c(Long.class);
            long v7 = ((Long) v1).longValue();
            new long[][7][0] = v7;
        }
        y v1 = this.I1();
        JsonTokenType v4 = v1.a();
        if (v4 == JsonTokenType.RIGHT_PAREN) {
            if ((0 + 1) == 1) {
                return new long[][7][0];
            }
            if ((0 + 1) >= 3) {
                if ((0 + 1) <= new long[][7][0]) {
                    TimeZone v0 = TimeZone.getTimeZone("UTC");
                    Calendar v0 = Calendar.getInstance(v0);
                    v0.set(1, ((int) new long[][7][0]));
                    v0.set(2, ((int) new long[][7][1]));
                    v0.set(5, ((int) new long[][7][2]));
                    v0.set(11, ((int) new long[][7][3]));
                    v0.set(12, ((int) new long[][7][4]));
                    v0.set(13, ((int) new long[][7][5]));
                    v0.set(14, ((int) new long[][7][6]));
                    long v0 = v0.getTimeInMillis();
                    return v0;
                }
            }
            Integer v2 = Integer.valueOf(13);
            new Object[][new long[][7][4]][0] = v2;
            JsonParseException v0 = new JsonParseException("JSON reader expected 1 or 3-7 integers but found %d.", new Object[][new long[][7][4]]);
            throw v0;
        }
        JsonTokenType v4 = new Object[][new long[][7][4]].a();
        if (v4 == JsonTokenType.COMMA) {
            y v1 = this.I1();
            JsonTokenType v4 = v1.a();
            if (v4 == JsonTokenType.INT32) { /* -> :cond_84 */ }
            JsonTokenType v4 = v1.a();
            if (v4 == JsonTokenType.INT64) {
                // loop back -> :goto_84
            }
            Object v1 = v1.b();
            new Object[][new long[][7][4]][0] = v1;
            JsonParseException v0 = new JsonParseException("JSON reader expected an integer but found '%s'.", new Object[][new long[][7][4]]);
            throw v0;
        }
        Object v1 = "JSON reader expected an integer but found '%s'.".b();
        new Object[][new long[][7][4]][0] = v1;
        JsonParseException v0 = new JsonParseException("JSON reader expected a ',' or a ')' but found '%s'.", new Object[][new long[][7][4]]);
        throw v0;
    }

    private String V1() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 != JsonTokenType.RIGHT_PAREN) {
            JsonTokenType v1 = v0.a();
            if (v1 != JsonTokenType.END_OF_FILE) {
                y v0 = this.I1();
                JsonTokenType v1 = v0.a();
                if (v1 != JsonTokenType.RIGHT_PAREN) { /* -> :cond_11 */ }
            }
            JsonTokenType v1 = v0.a();
            if (v1 == JsonTokenType.RIGHT_PAREN) {
            } else {
                Object v0 = v0.b();
                new Object[][1][0] = v0;
                JsonParseException v1 = new JsonParseException("JSON reader expected a ')' but found '%s'.", new Object[][1]);
                throw v1;
            }
        }
        SimpleDateFormat v0 = new SimpleDateFormat("EEE MMM dd yyyy HH:mm:ss z", Locale.ENGLISH);
        Date v1 = new Date();
        String v0 = v0.format(v1);
        return v0;
    }

    private long W1() {
        this.P1(JsonTokenType.COLON);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.BEGIN_OBJECT) {
            y v0 = this.I1();
            Object v0 = v0.c(String.class);
            boolean v1 = ((String) v0).equals("$numberLong");
            if (v1 != 0) {
                Long v0 = this.o2();
                long v0 = v0.longValue();
                this.P1(JsonTokenType.END_OBJECT);
            } else {
                new Object[][1][0] = v0;
                String v0 = String.format("JSON reader expected $numberLong within $date, but found %s", new Object[][1]);
                JsonParseException v1 = new JsonParseException(v0);
                throw v1;
                JsonTokenType v1 = v0.a();
                if (v1 != JsonTokenType.INT32) {
                    JsonTokenType v1 = v0.a();
                    if (v1 == JsonTokenType.INT64) {
                    } else {
                        JsonTokenType v1 = v0.a();
                        if (v1 == JsonTokenType.STRING) {
                            Object v0 = v0.c(String.class);
                            try {
                                long v0 = b.c(((String) v0));
                            }
                            catch (IllegalArgumentException e) {
                                new Object[][1][0] = e;
                                JsonParseException v1 = new JsonParseException("Failed to parse string as a date", new Object[][1]);
                                throw v1;
                                Object v0 = "Failed to parse string as a date".b();
                                new Object[][1][0] = v0;
                                JsonParseException v1 = new JsonParseException("JSON reader expected an integer or string but found '%s'.", new Object[][1]);
                                throw v1;
                                Object v0 = "JSON reader expected an integer or string but found '%s'.".c(Long.class);
                                long v0 = ((Long) v0).longValue();
                                this.P1(JsonTokenType.END_OBJECT);
                                return v0;
                            }
                        }
                    }
                }
            }
        }
    }

    private org.bson.l X1() {
        this.P1(JsonTokenType.COLON);
        this.P1(JsonTokenType.BEGIN_OBJECT);
        String v1 = this.N1();
        boolean v3 = v1.equals("$ref");
        if (v3 != 0) {
            this.P1(JsonTokenType.COLON);
            String v0 = this.N1();
            this.P1(JsonTokenType.COMMA);
            this.O1("$id");
            ObjectId v1 = this.L1();
            this.P1(JsonTokenType.END_OBJECT);
        } else {
            boolean v3 = v1.equals("$id");
            if (v3 != 0) {
                ObjectId v1 = this.L1();
                this.P1(JsonTokenType.COMMA);
                this.O1(JsonTokenType.END_OBJECT);
                this.P1(v0);
                String v0 = this.N1();
                this.P1(JsonTokenType.END_OBJECT);
                l v2 = new l(v0, v1);
                return v2;
            }
            StringBuilder v2 = new StringBuilder();
            v2.append("Expected $ref and $id fields in $dbPointer document but found ");
            v2.append(v1);
            String v1 = v2.toString();
            JsonParseException v0 = new JsonParseException(v1);
            throw v0;
        }
    }

    private void Y1() {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.LEFT_PAREN) {
            this.P1(JsonTokenType.RIGHT_PAREN);
        } else {
            this.J1(JsonTokenType.RIGHT_PAREN);
        }
    }

    private void Z1() {
        y v0 = this.I1();
        Object v1 = v0.c(String.class);
        JsonTokenType v2 = v0.a();
        if (v2 != JsonTokenType.STRING) {
            if (v2 == JsonTokenType.UNQUOTED_STRING) {
                boolean v2 = "$binary".equals(((String) v1));
                if (v2 == 0) {
                    boolean v2 = "$type".equals(((String) v1));
                    if (v2 != 0) {
                    } else {
                        boolean v2 = "$regex".equals(((String) v1));
                        if (v2 == 0) {
                            boolean v2 = "$options".equals(((String) v1));
                            if (v2 != 0) {
                            } else {
                                boolean v2 = "$code".equals(((String) v1));
                                if (v2 != 0) {
                                this.c2();
                                return;
                                }
                                boolean v2 = "$date".equals(((String) v1));
                                if (v2 != 0) {
                                long v0 = this.W1();
                                Long v0 = Long.valueOf(v0, ((String) v1));
                                this.h = v0;
                                this.r1(BsonType.DATE_TIME);
                                return;
                                }
                                boolean v2 = "$maxKey".equals(((String) v1));
                                if (v2 != 0) {
                                MaxKey v0 = this.e2();
                                this.h = v0;
                                this.r1(BsonType.MAX_KEY);
                                return;
                                }
                                boolean v2 = "$minKey".equals(((String) v1));
                                if (v2 != 0) {
                                MinKey v0 = this.f2();
                                this.h = v0;
                                this.r1(BsonType.MIN_KEY);
                                return;
                                }
                                boolean v2 = "$oid".equals(((String) v1));
                                if (v2 != 0) {
                                ObjectId v0 = this.q2();
                                this.h = v0;
                                this.r1(BsonType.OBJECT_ID);
                                return;
                                }
                                boolean v2 = "$regularExpression".equals(((String) v1));
                                if (v2 != 0) {
                                b0 v0 = this.h2();
                                this.h = v0;
                                this.r1(BsonType.REGULAR_EXPRESSION);
                                return;
                                }
                                boolean v2 = "$symbol".equals(((String) v1));
                                if (v2 != 0) {
                                String v0 = this.t2();
                                this.h = v0;
                                this.r1(BsonType.SYMBOL);
                                return;
                                }
                                boolean v2 = "$timestamp".equals(((String) v1));
                                if (v2 != 0) {
                                e0 v0 = this.v2();
                                this.h = v0;
                                this.r1(BsonType.TIMESTAMP);
                                return;
                                }
                                boolean v2 = "$undefined".equals(((String) v1));
                                if (v2 != 0) {
                                f0 v0 = this.x2();
                                this.h = v0;
                                this.r1(BsonType.UNDEFINED);
                                return;
                                }
                                boolean v2 = "$numberLong".equals(((String) v1));
                                if (v2 != 0) {
                                Long v0 = this.o2();
                                this.h = v0;
                                this.r1(BsonType.INT64);
                                return;
                                }
                                boolean v2 = "$numberInt".equals(((String) v1));
                                if (v2 != 0) {
                                Integer v0 = this.m2();
                                this.h = v0;
                                this.r1(BsonType.INT32);
                                return;
                                }
                                boolean v2 = "$numberDouble".equals(((String) v1));
                                if (v2 != 0) {
                                Double v0 = this.k2();
                                this.h = v0;
                                this.r1(BsonType.DOUBLE);
                                return;
                                }
                                boolean v2 = "$numberDecimal".equals(((String) v1));
                                if (v2 != 0) {
                                Decimal128 v0 = this.j2();
                                this.h = v0;
                                this.r1(BsonType.DECIMAL128);
                                return;
                                }
                                boolean v1 = "$dbPointer".equals(((String) v1));
                                if (v1 != 0) {
                                l v0 = this.X1();
                                this.h = v0;
                                this.r1(BsonType.DB_POINTER);
                                return;
                                b0 v1 = this.s2(v1);
                                this.h = v1;
                                if (v1 != 0) {
                                this.r1(BsonType.REGULAR_EXPRESSION);
                                return;
                                f v1 = this.S1(v1);
                                this.h = v1;
                                if (v1 == 0) { /* -> :cond_16c */ }
                                this.r1(BsonType.BINARY);
                                return;
                                }
                                }
                                this.J1(BsonType.BINARY);
                                this.r1(BsonType.DOCUMENT);
                            }
                        }
                    }
                }
            }
        }
    }

    private org.bson.f a2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.INT32) {
            this.P1(JsonTokenType.COMMA);
            String v1 = this.N1();
            this.P1(JsonTokenType.RIGHT_PAREN);
            int v2 = v1.length();
            if ((v2 & 1) != 0) {
                StringBuilder v2 = new StringBuilder();
                v2.append("0");
                v2.append(v1);
                String v1 = v2.toString();
            }
            BsonBinarySubType[] v2 = BsonBinarySubType.values();
            if (0 < v2.length) {
                byte v6 = v2[0].getValue();
                Object v7 = v0.c(Integer.class);
                int v7 = ((Integer) v7).intValue();
                if (v6 == v7) {
                    byte[] v1 = u.G1(v1);
                    f v0 = new f(v2[0], v1);
                    return v0;
                }
                // loop back -> :goto_3e
            }
            byte[] v1 = u.G1(v1);
            f v0 = new f(v1);
            return v0;
        }
        Object v0 = v0.b();
        new Object[][v2.length][(0 + 1)] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected a binary subtype but found '%s'.", new Object[][v2.length]);
        throw v1;
    }

    private long b2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.RIGHT_PAREN) {
            Date v0 = new Date();
            long v0 = v0.getTime();
            return v0;
        }
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.STRING) {
            this.P1(JsonTokenType.RIGHT_PAREN);
            String[] v1 = new String[]{"yyyy-MM-dd", "yyyy-MM-dd'T'HH:mm:ssz", "yyyy-MM-dd'T'HH:mm:ss.SSSz"};
            SimpleDateFormat v2 = new SimpleDateFormat(v1[0], Locale.ENGLISH);
            ParsePosition v3 = new ParsePosition(0);
            Object v0 = v0.c(String.class);
            boolean v6 = ((String) v0).endsWith("Z");
            if (v6 != 0) {
                StringBuilder v6 = new StringBuilder();
                int v7 = ((String) v0).length();
                String v0 = ((String) v0).substring(0, (v7 - 1));
                v6.append(v0);
                v6.append("GMT-00:00");
                String v0 = v6.toString();
            }
            if (0 < 3) {
                v2.applyPattern(v1[0]);
                v2.setLenient(1);
                v3.setIndex(0);
                Date v7 = v2.parse(v0, v3);
                if (v7 != 0) {
                    int v8 = v3.getIndex();
                    int v9 = v0.length();
                    if (v8 == v9) {
                        long v0 = v7.getTime();
                        return v0;
                    }
                }
                // loop back -> :goto_6b
            }
            JsonParseException v0 = new JsonParseException("Invalid date format.");
            throw v0;
        }
        Object v0 = v0.b();
        new Object[][1][0] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected a string but found '%s'.", new Object[][1]);
        throw v1;
    }

    private void c2() {
        this.P1(JsonTokenType.COLON);
        String v1 = this.N1();
        y v2 = this.I1();
        JsonTokenType v4 = v2.a();
        int v4 = v4.ordinal();
        if (u$a.a[v4] != 3) {
            if (u$a.a[v4] == 11) {
                this.O1("$scope");
                this.P1(JsonTokenType.COLON);
                this.t1(AbstractBsonReader$State.VALUE);
                this.h = v1;
                this.r1(BsonType.JAVASCRIPT_WITH_SCOPE);
                u$b v1 = this.H1();
                u$b v0 = new u$b(this, v1, BsonContextType.SCOPE_DOCUMENT);
                this.q1(v0);
            } else {
                new Object[][1][0] = BsonContextType.SCOPE_DOCUMENT;
                JsonParseException v0 = new JsonParseException("JSON reader expected ',' or '}' but found '%s'.", new Object[][1]);
                throw v0;
                this.h = new Object[][1];
                this.r1(BsonType.JAVASCRIPT);
            }
        }
    }

    private org.bson.f d2(String p0) {
        u$c v1 = new u$c(this);
        try {
            this.P1(JsonTokenType.COLON);
            boolean p0 = p0.equals("$binary");
            if (p0 != 0) {
                String p0 = this.N1();
                byte[] p0 = a.b(p0);
                this.P1(JsonTokenType.COMMA);
                this.O1("$type");
                this.P1(JsonTokenType.COLON);
                byte v0 = this.K1();
            } else {
                byte p0 = this.K1();
                this.P1(JsonTokenType.COMMA);
                this.O1(v0);
                this.P1(JsonTokenType.COLON);
                String v0 = this.N1();
                byte[] v0 = a.b(v0);
            }
            this.P1(JsonTokenType.END_OBJECT);
            f v3 = new f(p0, v0);
        }
        v1.d();
        return v3;
        catch (Throwable e) {
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (NumberFormatException e) {
                        try {
                            v1.c();
                        }
                        v1.d();
                        return 0;
                        catch (JsonParseException e) {
                            try {
                                v1.c();
                            }
                            v1.d();
                            return 0;
                            v1.d();
                            throw e;
                        }
                    }
                }
            }
        }
    }

    private org.bson.types.MaxKey e2() {
        this.P1(JsonTokenType.COLON);
        Integer v1 = Integer.valueOf(1);
        this.Q1(JsonTokenType.INT32, v1);
        this.P1(JsonTokenType.END_OBJECT);
        MaxKey v0 = new MaxKey();
        return v0;
    }

    private org.bson.types.MinKey f2() {
        this.P1(JsonTokenType.COLON);
        Integer v1 = Integer.valueOf(1);
        this.Q1(JsonTokenType.INT32, v1);
        this.P1(JsonTokenType.END_OBJECT);
        MinKey v0 = new MinKey();
        return v0;
    }

    private void g2() {
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.UNQUOTED_STRING) {
            Object v0 = v0.c(String.class);
            boolean v1 = "MinKey".equals(((String) v0));
            if (v1 != 0) {
                this.Y1();
                this.r1(BsonType.MIN_KEY);
                MinKey v0 = new MinKey();
                this.h = v0;
            } else {
                boolean v1 = "MaxKey".equals(v0);
                if (v1 != 0) {
                    this.Y1();
                    this.r1(BsonType.MAX_KEY);
                    MaxKey v0 = new MaxKey();
                    this.h = v0;
                } else {
                    boolean v1 = "BinData".equals(v0);
                    if (v1 != 0) {
                        f v0 = this.R1();
                        this.h = v0;
                        this.r1(BsonType.BINARY);
                    } else {
                        boolean v1 = "Date".equals(BsonType.BINARY);
                        if (v1 != 0) {
                            long v0 = this.U1();
                            Long v0 = Long.valueOf(v0, v1);
                            this.h = v0;
                            this.r1(BsonType.DATE_TIME);
                        } else {
                            boolean v1 = "HexData".equals(BsonType.DATE_TIME);
                            if (v1 != 0) {
                                f v0 = this.a2();
                                this.h = v0;
                                this.r1(BsonType.BINARY);
                            } else {
                                boolean v1 = "ISODate".equals(BsonType.BINARY);
                                if (v1 != 0) {
                                long v0 = this.b2();
                                Long v0 = Long.valueOf(v0, v1);
                                this.h = v0;
                                this.r1(BsonType.DATE_TIME);
                                } else {
                                boolean v1 = "NumberInt".equals(BsonType.DATE_TIME);
                                if (v1 != 0) {
                                int v0 = this.l2();
                                Integer v0 = Integer.valueOf(v0);
                                this.h = v0;
                                this.r1(BsonType.INT32);
                                } else {
                                boolean v1 = "NumberLong".equals(BsonType.INT32);
                                if (v1 == 0) { /* -> :cond_d8 */ }
                                long v0 = this.n2();
                                Long v0 = Long.valueOf(v0, v1);
                                this.h = v0;
                                this.r1(BsonType.INT64);
                                boolean v1 = "NumberDecimal".equals(BsonType.INT64);
                                if (v1 == 0) { /* -> :cond_ed */ }
                                Decimal128 v0 = this.i2();
                                this.h = v0;
                                this.r1(BsonType.DECIMAL128);
                                boolean v1 = "ObjectId".equals(BsonType.DECIMAL128);
                                if (v1 == 0) { /* -> :cond_102 */ }
                                ObjectId v0 = this.p2();
                                this.h = v0;
                                this.r1(BsonType.OBJECT_ID);
                                boolean v1 = "RegExp".equals(BsonType.OBJECT_ID);
                                if (v1 == 0) { /* -> :cond_116 */ }
                                b0 v0 = this.r2();
                                this.h = v0;
                                this.r1(BsonType.REGULAR_EXPRESSION);
                                boolean v1 = "DBPointer".equals(BsonType.REGULAR_EXPRESSION);
                                if (v1 == 0) { /* -> :cond_12a */ }
                                l v0 = this.T1();
                                this.h = v0;
                                this.r1(BsonType.DB_POINTER);
                                boolean v1 = "UUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "GUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "CSUUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "CSGUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "JUUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "JGUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "PYUUID".equals(BsonType.DB_POINTER);
                                if (v1 != 0) { /* -> :cond_175 */ }
                                boolean v1 = "PYGUID".equals(BsonType.DB_POINTER);
                                if (v1 == 0) { /* -> :cond_16b */ }
                                new Object[][1][0] = BsonType.DB_POINTER;
                                JsonParseException v1 = new JsonParseException("JSON reader expected a type name but found '%s'.", new Object[][1]);
                                throw v1;
                                f v0 = this.w2(BsonType.DB_POINTER);
                                this.h = v0;
                                this.r1(BsonType.BINARY);
                                }
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
        Object v0 = BsonType.BINARY.b();
        new Object[][1][0] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected a type name but found '%s'.", new Object[][1]);
        throw v1;
    }

    private org.bson.b0 h2() {
        this.P1(JsonTokenType.COLON);
        this.P1(JsonTokenType.BEGIN_OBJECT);
        String v1 = this.N1();
        boolean v3 = v1.equals("pattern");
        if (v3 != 0) {
            this.P1(JsonTokenType.COLON);
            String v1 = this.N1();
            this.P1(JsonTokenType.COMMA);
            this.O1("options");
            this.P1(JsonTokenType.COLON);
            String v0 = this.N1();
        } else {
            boolean v3 = v1.equals("options");
            if (v3 != 0) {
                this.P1(v0);
                String v1 = this.N1();
                this.P1(JsonTokenType.COMMA);
                this.O1(JsonTokenType.COMMA);
                this.P1(v0);
                String v0 = this.N1();
                this.P1(JsonTokenType.END_OBJECT);
                this.P1(JsonTokenType.END_OBJECT);
                b0 v2 = new b0(v0, v1);
                return v2;
            }
            StringBuilder v2 = new StringBuilder();
            v2.append("Expected 't' and 'i' fields in $timestamp document but found ");
            v2.append(v0);
            String v1 = v2.toString();
            JsonParseException v0 = new JsonParseException(v1);
            throw v0;
        }
    }

    private org.bson.types.Decimal128 i2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 != JsonTokenType.INT32) {
            JsonTokenType v1 = v0.a();
            if (v1 != JsonTokenType.INT64) {
                JsonTokenType v1 = v0.a();
                if (v1 == JsonTokenType.DOUBLE) {
                } else {
                    JsonTokenType v1 = v0.a();
                    if (v1 == JsonTokenType.STRING) {
                        Object v0 = v0.c(String.class);
                        Decimal128 v0 = Decimal128.parse(((String) v0));
                    } else {
                        Object v0 = v0.b();
                        new Object[][1][0] = v0;
                        JsonParseException v1 = new JsonParseException("JSON reader expected a number or a string but found '%s'.", new Object[][1]);
                        throw v1;
                        Object v0 = "JSON reader expected a number or a string but found '%s'.".c(Decimal128.class);
                    }
                    this.P1(JsonTokenType.RIGHT_PAREN);
                    return ((Decimal128) v0);
                }
            }
        }
    }

    private org.bson.types.Decimal128 j2() {
        this.P1(JsonTokenType.COLON);
        String v0 = this.N1();
        try {
            Decimal128 v0 = Decimal128.parse(v0);
        }
        this.P1(JsonTokenType.END_OBJECT);
        return v0;
        catch (NumberFormatException e) {
            new Object[][2][0] = v0;
            String v0 = Decimal128.class.getName();
            new Object[][2][1] = v0;
            String v0 = String.format("Exception converting value '%s' to type %s", new Object[][2]);
            new Object[][1][0] = e;
            JsonParseException v2 = new JsonParseException(v0, new Object[][1]);
            throw v2;
        }
    }

    private Double k2() {
        this.P1(JsonTokenType.COLON);
        String v0 = this.N1();
        try {
            Double v0 = Double.valueOf(v0);
        }
        this.P1(JsonTokenType.END_OBJECT);
        return v0;
        catch (NumberFormatException e) {
            new Object[][2][0] = v0;
            String v0 = Double.class.getName();
            new Object[][2][1] = v0;
            String v0 = String.format("Exception converting value '%s' to type %s", new Object[][2]);
            new Object[][1][0] = e;
            JsonParseException v2 = new JsonParseException(v0, new Object[][1]);
            throw v2;
        }
    }

    private int l2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.INT32) {
            Object v0 = v0.c(Integer.class);
            int v0 = ((Integer) v0).intValue();
        } else {
            JsonTokenType v1 = v0.a();
            if (v1 == JsonTokenType.STRING) {
                Object v0 = v0.c(String.class);
                int v0 = Integer.parseInt(((String) v0));
                this.P1(JsonTokenType.RIGHT_PAREN);
                return v0;
            }
            Object v0 = v0.b();
            new Object[][1][0] = v0;
            JsonParseException v1 = new JsonParseException("JSON reader expected an integer or a string but found '%s'.", new Object[][1]);
            throw v1;
        }
    }

    private Integer m2() {
        this.P1(JsonTokenType.COLON);
        String v0 = this.N1();
        try {
            Integer v0 = Integer.valueOf(v0);
        }
        this.P1(JsonTokenType.END_OBJECT);
        return v0;
        catch (NumberFormatException e) {
            new Object[][2][0] = v0;
            String v0 = Integer.class.getName();
            new Object[][2][1] = v0;
            String v0 = String.format("Exception converting value '%s' to type %s", new Object[][2]);
            new Object[][1][0] = e;
            JsonParseException v2 = new JsonParseException(v0, new Object[][1]);
            throw v2;
        }
    }

    private long n2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 != JsonTokenType.INT32) {
            JsonTokenType v1 = v0.a();
            if (v1 == JsonTokenType.INT64) {
            } else {
                JsonTokenType v1 = v0.a();
                if (v1 == JsonTokenType.STRING) {
                    Object v0 = v0.c(String.class);
                    long v0 = Long.parseLong(((String) v0));
                } else {
                    Object v0 = v0.b();
                    new Object[][1][0] = v0;
                    JsonParseException v1 = new JsonParseException("JSON reader expected an integer or a string but found '%s'.", new Object[][1]);
                    throw v1;
                    Object v0 = "JSON reader expected an integer or a string but found '%s'.".c(Long.class);
                    long v0 = ((Long) v0).longValue();
                }
                this.P1(JsonTokenType.RIGHT_PAREN);
                return v0;
            }
        }
    }

    private Long o2() {
        this.P1(JsonTokenType.COLON);
        String v0 = this.N1();
        try {
            Long v0 = Long.valueOf(v0);
        }
        this.P1(JsonTokenType.END_OBJECT);
        return v0;
        catch (NumberFormatException e) {
            new Object[][2][0] = v0;
            String v0 = Long.class.getName();
            new Object[][2][1] = v0;
            String v0 = String.format("Exception converting value '%s' to type %s", new Object[][2]);
            new Object[][1][0] = e;
            JsonParseException v2 = new JsonParseException(v0, new Object[][1]);
            throw v2;
        }
    }

    private org.bson.types.ObjectId p2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        String v1 = this.N1();
        ObjectId v0 = new ObjectId(v1);
        this.P1(JsonTokenType.RIGHT_PAREN);
        return v0;
    }

    private org.bson.types.ObjectId q2() {
        this.P1(JsonTokenType.COLON);
        String v1 = this.N1();
        ObjectId v0 = new ObjectId(v1);
        this.P1(JsonTokenType.END_OBJECT);
        return v0;
    }

    private org.bson.b0 r2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        String v0 = this.N1();
        y v1 = this.I1();
        JsonTokenType v2 = v1.a();
        if (v2 == JsonTokenType.COMMA) {
            String v1 = this.N1();
        } else {
            this.J1(v1);
        }
        this.P1(JsonTokenType.RIGHT_PAREN);
        b0 v2 = new b0(v0, "");
        return v2;
    }

    private org.bson.b0 s2(String p0) {
        u$c v1 = new u$c(this);
        try {
            this.P1(JsonTokenType.COLON);
            boolean p0 = p0.equals("$regex");
            if (p0 != 0) {
                String p0 = this.N1();
                this.P1(JsonTokenType.COMMA);
                this.O1("$options");
                this.P1(JsonTokenType.COLON);
                String v0 = this.N1();
            } else {
                String p0 = this.N1();
                this.P1(JsonTokenType.COMMA);
                this.O1(v0);
                this.P1(JsonTokenType.COLON);
                String v0 = this.N1();
            }
            this.P1(JsonTokenType.END_OBJECT);
            b0 v2 = new b0(v0, p0);
        }
        v1.d();
        return v2;
        catch (Throwable e) {
            catch (Throwable e) {
                catch (JsonParseException e) {
                    try {
                        v1.c();
                    }
                    v1.d();
                    return 0;
                    v1.d();
                    throw 0;
                }
            }
        }
    }

    private String t2() {
        this.P1(JsonTokenType.COLON);
        String v0 = this.N1();
        this.P1(JsonTokenType.END_OBJECT);
        return v0;
    }

    private org.bson.e0 u2() {
        this.P1(JsonTokenType.LEFT_PAREN);
        y v0 = this.I1();
        JsonTokenType v1 = v0.a();
        if (v1 == JsonTokenType.INT32) {
            Object v6 = v0.c(Integer.class);
            int v6 = ((Integer) v6).intValue();
            this.P1(JsonTokenType.COMMA);
            y v7 = this.I1();
            JsonTokenType v8 = v7.a();
            if (v8 == JsonTokenType.INT32) {
                Object v0 = v7.c(Integer.class);
                int v0 = ((Integer) v0).intValue();
                this.P1(JsonTokenType.RIGHT_PAREN);
                e0 v1 = new e0(v6, v0);
                return v1;
            }
            Object v0 = v0.b();
            new Object[][1][0] = v0;
            JsonParseException v1 = new JsonParseException("JSON reader expected an integer but found '%s'.", new Object[][1]);
            throw v1;
        }
        Object v0 = v0.b();
        new Object[][1][0] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader expected an integer but found '%s'.", new Object[][1]);
        throw v1;
    }

    private org.bson.e0 v2() {
        this.P1(JsonTokenType.COLON);
        this.P1(JsonTokenType.BEGIN_OBJECT);
        String v1 = this.N1();
        boolean v3 = v1.equals("t");
        if (v3 != 0) {
            this.P1(JsonTokenType.COLON);
            int v1 = this.M1();
            this.P1(JsonTokenType.COMMA);
            this.O1("i");
            this.P1(JsonTokenType.COLON);
            int v0 = this.M1();
        } else {
            boolean v3 = v1.equals("i");
            if (v3 != 0) {
                this.P1(v0);
                int v1 = this.M1();
                this.P1(JsonTokenType.COMMA);
                this.O1(JsonTokenType.COMMA);
                this.P1(v0);
                int v0 = this.M1();
                this.P1(JsonTokenType.END_OBJECT);
                this.P1(JsonTokenType.END_OBJECT);
                e0 v2 = new e0(v0, v1);
                return v2;
            }
            StringBuilder v2 = new StringBuilder();
            v2.append("Expected 't' and 'i' fields in $timestamp document but found ");
            v2.append(v0);
            String v1 = v2.toString();
            JsonParseException v0 = new JsonParseException(v1);
            throw v0;
        }
    }

    private org.bson.f w2(String p0) {
        this.P1(JsonTokenType.LEFT_PAREN);
        String v0 = this.N1();
        String v0 = v0.replaceAll("\\{", "");
        String v0 = v0.replaceAll("}", "");
        String v0 = v0.replaceAll("-", "");
        this.P1(JsonTokenType.RIGHT_PAREN);
        byte[] v0 = u.G1(v0);
        boolean v2 = "UUID".equals(p0);
        if (v2 != 0) {
            boolean p0 = "GUID".equals(p0);
            if (p0 == 0) {
            }
            f p0 = new f(BsonBinarySubType.UUID_LEGACY, v0);
            return p0;
        }
    }

    private org.bson.f0 x2() {
        this.P1(JsonTokenType.COLON);
        y v0 = this.I1();
        Object v1 = v0.c(String.class);
        boolean v1 = ((String) v1).equals("true");
        if (v1 != 0) {
            this.P1(JsonTokenType.END_OBJECT);
            f0 v0 = new f0();
            return v0;
        }
        Object v0 = v0.b();
        new Object[][1][0] = v0;
        JsonParseException v1 = new JsonParseException("JSON reader requires $undefined to have the value of true but found '%s'.", new Object[][1]);
        throw v1;
    }

    protected org.bson.json.u$b H1() {
        AbstractBsonReader$b v0 = this.n1();
        return ((u$b) v0);
    }

    protected int I() {
        f v0 = this.W();
        byte[] v0 = v0.g();
        return v0.length;
    }

    protected void I0() {
        u$b v0 = this.H1();
        u$b v0 = v0.e();
        this.q1(v0);
        u$b v0 = this.H1();
        if (v0 != 0) {
            u$b v0 = this.H1();
            BsonContextType v0 = v0.c();
            if (v0 == BsonContextType.SCOPE_DOCUMENT) {
                u$b v0 = this.H1();
                u$b v0 = v0.e();
                this.q1(v0);
                this.P1(JsonTokenType.END_OBJECT);
            }
        }
        u$b v0 = this.H1();
        if (v0 != 0) {
            u$b v0 = this.H1();
            BsonContextType v0 = v0.c();
            if (v0 != BsonContextType.ARRAY) {
                u$b v0 = this.H1();
                BsonContextType v0 = v0.c();
                if (v0 == BsonContextType.DOCUMENT) {
                    y v0 = this.I1();
                    JsonTokenType v1 = v0.a();
                    if (v1 != JsonTokenType.COMMA) {
                        this.J1(v0);
                    }
                }
                return;
                JsonParseException v0 = new JsonParseException("Unexpected end of document.");
                throw v0;
            }
        }
    }

    protected int N0() {
        int v0 = ((Integer) this.h).intValue();
        return v0;
    }

    public org.bson.BsonType O0() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.INITIAL) {
                AbstractBsonReader$State v0 = this.p1();
                if (v0 != AbstractBsonReader$State.DONE) {
                    AbstractBsonReader$State v0 = this.p1();
                    if (v0 == AbstractBsonReader$State.SCOPE_DOCUMENT) {
                        this.t1(AbstractBsonReader$State.TYPE);
                    }
                    AbstractBsonReader$State v0 = this.p1();
                    if (v0 != AbstractBsonReader$State.TYPE) {
                        new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.TYPE;
                        this.y1("readBSONType", new AbstractBsonReader$State[][1]);
                    }
                    u$b v0 = this.H1();
                    BsonContextType v0 = v0.c();
                    if (v0 == BsonContextType.DOCUMENT) {
                        y v0 = this.I1();
                        JsonTokenType v7 = v0.a();
                        int v7 = v7.ordinal();
                        if (u$a.a[v7] != 1) {
                            if (u$a.a[v7] != 2) {
                                if (u$a.a[v7] == 3) {
                                this.t1(AbstractBsonReader$State.END_OF_DOCUMENT);
                                return BsonType.END_OF_DOCUMENT;
                                }
                                Object v0 = BsonType.END_OF_DOCUMENT.b();
                                new Object[][1][0] = v0;
                                JsonParseException v1 = new JsonParseException("JSON reader was expecting a name but found '%s'.", new Object[][1]);
                                throw v1;
                            }
                        }
                        Object v0 = "JSON reader was expecting a name but found '%s'.".c(String.class);
                        this.s1(((String) v0));
                        y v0 = this.I1();
                        JsonTokenType v6 = v0.a();
                        if (v6 == JsonTokenType.COLON) {
                        } else {
                            Object v0 = v0.b();
                            new Object[][new Object[][1]][0] = v0;
                            JsonParseException v1 = new JsonParseException("JSON reader was expecting ':' but found '%s'.", new Object[][new Object[][1]]);
                            throw v1;
                        }
                    }
                    y v0 = this.I1();
                    u$b v6 = this.H1();
                    BsonContextType v6 = v6.c();
                    if (v6 == BsonContextType.ARRAY) {
                        JsonTokenType v6 = v0.a();
                        if (v6 == JsonTokenType.END_ARRAY) {
                            this.t1(AbstractBsonReader$State.END_OF_ARRAY);
                            return BsonType.END_OF_DOCUMENT;
                        }
                    }
                    JsonTokenType v8 = BsonType.END_OF_DOCUMENT.a();
                    int v8 = v8.ordinal();
                    switch (u$a.a[v8]) {
                        case 1: /* branch -> @0x305 */ break;
                        case 2: /* branch -> @0x113 */ break;
                        case 3: /* branch -> @0xc9 */ break;
                        case 4: /* branch -> @0x10c */ break;
                        case 5: /* branch -> @0x107 */ break;
                        case 6: /* branch -> @0xfa */ break;
                        case 7: /* branch -> @0xf3 */ break;
                        case 8: /* branch -> @0xe6 */ break;
                        case 9: /* branch -> @0xd9 */ break;
                        case 10: /* branch -> @0xcc */ break;
                    }
                    this.r1(BsonType.REGULAR_EXPRESSION);
                    Object v4 = BsonType.END_OF_DOCUMENT.b();
                    this.h = v4;
                    this.r1(BsonType.INT64);
                    Object v4 = BsonType.END_OF_DOCUMENT.b();
                    this.h = v4;
                    this.r1(BsonType.INT32);
                    Object v4 = BsonType.END_OF_DOCUMENT.b();
                    this.h = v4;
                    this.r1(BsonType.END_OF_DOCUMENT);
                    this.r1(BsonType.DOUBLE);
                    Object v4 = BsonType.END_OF_DOCUMENT.b();
                    this.h = v4;
                    this.Z1();
                    this.r1(BsonType.ARRAY);
                    Object v4 = BsonType.END_OF_DOCUMENT.c(BsonType.ARRAY);
                    boolean v6 = "false".equals(((String) v4));
                    if (v6 == 0) {
                        boolean v6 = "true".equals(((String) v4));
                        if (v6 != 0) {
                        } else {
                            boolean v6 = "Infinity".equals(((String) v4));
                            if (v6 != 0) {
                                this.r1(BsonType.DOUBLE);
                                Double v4 = Double.valueOf(2146435072, v9);
                                this.h = v4;
                            } else {
                                boolean v6 = "NaN".equals(v4);
                                if (v6 != 0) {
                                this.r1(BsonType.DOUBLE);
                                Double v4 = Double.valueOf(2146959360, v9);
                                this.h = v4;
                                } else {
                                boolean v6 = "null".equals(v4);
                                if (v6 != 0) {
                                this.r1(BsonType.NULL);
                                } else {
                                boolean v6 = "undefined".equals(BsonType.NULL);
                                if (v6 == 0) { /* -> :cond_177 */ }
                                this.r1(BsonType.UNDEFINED);
                                boolean v6 = "MinKey".equals(BsonType.UNDEFINED);
                                if (v6 == 0) { /* -> :cond_190 */ }
                                this.Y1();
                                this.r1(BsonType.MIN_KEY);
                                MinKey v4 = new MinKey();
                                this.h = v4;
                                boolean v6 = "MaxKey".equals(v4);
                                if (v6 == 0) { /* -> :cond_1a9 */ }
                                this.Y1();
                                this.r1(BsonType.MAX_KEY);
                                MaxKey v4 = new MaxKey();
                                this.h = v4;
                                boolean v6 = "BinData".equals(v4);
                                if (v6 == 0) { /* -> :cond_1be */ }
                                this.r1(BsonType.BINARY);
                                f v4 = this.R1();
                                this.h = v4;
                                boolean v6 = "Date".equals(v4);
                                if (v6 == 0) { /* -> :cond_1d3 */ }
                                String v4 = this.V1();
                                this.h = v4;
                                this.r1(BsonType.STRING);
                                boolean v6 = "HexData".equals(BsonType.STRING);
                                if (v6 == 0) { /* -> :cond_1e8 */ }
                                this.r1(BsonType.BINARY);
                                f v4 = this.a2();
                                this.h = v4;
                                boolean v6 = "ISODate".equals(v4);
                                if (v6 == 0) { /* -> :cond_201 */ }
                                this.r1(BsonType.DATE_TIME);
                                long v8 = this.b2();
                                Long v4 = Long.valueOf(v8, v9);
                                this.h = v4;
                                boolean v6 = "NumberInt".equals(v4);
                                if (v6 == 0) { /* -> :cond_21a */ }
                                this.r1(BsonType.INT32);
                                int v4 = this.l2();
                                Integer v4 = Integer.valueOf(v4);
                                this.h = v4;
                                boolean v6 = "NumberLong".equals(v4);
                                if (v6 == 0) { /* -> :cond_233 */ }
                                this.r1(BsonType.INT64);
                                long v8 = this.n2();
                                Long v4 = Long.valueOf(v8, v9);
                                this.h = v4;
                                boolean v6 = "NumberDecimal".equals(v4);
                                if (v6 == 0) { /* -> :cond_248 */ }
                                this.r1(BsonType.DECIMAL128);
                                Decimal128 v4 = this.i2();
                                this.h = v4;
                                boolean v6 = "ObjectId".equals(v4);
                                if (v6 == 0) { /* -> :cond_25d */ }
                                this.r1(BsonType.OBJECT_ID);
                                ObjectId v4 = this.p2();
                                this.h = v4;
                                boolean v6 = "Timestamp".equals(v4);
                                if (v6 == 0) { /* -> :cond_272 */ }
                                this.r1(BsonType.TIMESTAMP);
                                e0 v4 = this.u2();
                                this.h = v4;
                                boolean v6 = "RegExp".equals(v4);
                                if (v6 == 0) { /* -> :cond_287 */ }
                                this.r1(BsonType.REGULAR_EXPRESSION);
                                b0 v4 = this.r2();
                                this.h = v4;
                                boolean v6 = "DBPointer".equals(v4);
                                if (v6 == 0) { /* -> :cond_29c */ }
                                this.r1(BsonType.DB_POINTER);
                                l v4 = this.T1();
                                this.h = v4;
                                boolean v6 = "UUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "GUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "CSUUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "CSGUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "JUUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "JGUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "PYUUID".equals(v4);
                                if (v6 != 0) { /* -> :cond_2e9 */ }
                                boolean v6 = "PYGUID".equals(v4);
                                if (v6 == 0) { /* -> :cond_2dd */ }
                                boolean v4 = "new".equals(v4);
                                if (v4 == 0) { /* -> :cond_c9 */ }
                                this.g2();
                                this.r1(BsonType.BINARY);
                                f v4 = this.w2(v4);
                                this.h = v4;
                                this.r1(BsonType.BOOLEAN);
                                boolean v4 = Boolean.parseBoolean(v4);
                                Boolean v4 = Boolean.valueOf(v4);
                                this.h = v4;
                                this.r1(BsonType.STRING);
                                Object v4 = BsonType.END_OF_DOCUMENT.b();
                                this.h = v4;
                                }
                                }
                            }
                            if (0 == 0) {
                                u$b v0 = this.H1();
                                BsonContextType v0 = v0.c();
                                if (v0 != BsonContextType.ARRAY) {
                                u$b v0 = this.H1();
                                BsonContextType v0 = v0.c();
                                if (v0 == v1) {
                                y v0 = this.I1();
                                JsonTokenType v1 = v0.a();
                                if (v1 == JsonTokenType.COMMA) { /* -> :cond_336 */ }
                                this.J1(v0);
                                }
                                u$b v1 = this.H1();
                                BsonContextType v1 = v1.c();
                                int v1 = v1.ordinal();
                                if (u$a.b[v1] != 3) {
                                if (u$a.b[v1] == 4) { /* -> :cond_354 */ }
                                if (u$a.b[v1] == 5) { /* -> :cond_354 */ }
                                this.t1(AbstractBsonReader$State.NAME);
                                } else {
                                this.t1(AbstractBsonReader$State.VALUE);
                                }
                                BsonType v0 = this.X0();
                                return v0;
                                Object v0 = v0.b();
                                new Object[][new Object[][new Object[][1]]][JsonTokenType.COMMA] = v0;
                                JsonParseException v1 = new JsonParseException("JSON reader was expecting a value but found '%s'.", new Object[][new Object[][new Object[][1]]]);
                                throw v1;
                                IllegalStateException v0 = new IllegalStateException("This instance has been closed");
                                throw v0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected byte P() {
        f v0 = this.W();
        byte v0 = v0.h();
        return v0;
    }

    protected long T0() {
        long v0 = ((Long) this.h).longValue();
        return v0;
    }

    protected String V0() {
        return ((String) this.h);
    }

    protected org.bson.f W() {
        return ((f) this.h);
    }

    protected boolean Y() {
        boolean v0 = ((Boolean) this.h).booleanValue();
        return v0;
    }

    protected String Z0() {
        return ((String) this.h);
    }

    protected void a1() {
        return;
    }

    protected void b1() {
        return;
    }

    protected org.bson.l c0() {
        return ((l) this.h);
    }

    protected void c1() {
        return;
    }

    protected org.bson.types.ObjectId d1() {
        return ((ObjectId) this.h);
    }

    protected org.bson.b0 e1() {
        return ((b0) this.h);
    }

    protected void f1() {
        u$b v1 = this.H1();
        u$b v0 = new u$b(this, v1, BsonContextType.ARRAY);
        this.q1(v0);
    }

    protected void g1() {
        u$b v1 = this.H1();
        u$b v0 = new u$b(this, v1, BsonContextType.DOCUMENT);
        this.q1(v0);
    }

    protected String h1() {
        return ((String) this.h);
    }

    protected String i1() {
        return ((String) this.h);
    }

    protected long j0() {
        long v0 = ((Long) this.h).longValue();
        return v0;
    }

    protected org.bson.e0 j1() {
        return ((e0) this.h);
    }

    protected void k1() {
        return;
    }

    protected void l1() {
        return;
    }

    protected void m1() {
        BsonType v1 = this.X0();
        int v1 = v1.ordinal();
        switch (u$a.c[v1]) {
            case 1: /* branch -> @0x8d */ break;
            case 2: /* branch -> @0x89 */ break;
            case 3: /* branch -> @0x85 */ break;
            case 4: /* branch -> @0x81 */ break;
            case 5: /* branch -> @0x6b */ break;
            case 6: /* branch -> @0x67 */ break;
            case 7: /* branch -> @0x63 */ break;
            case 8: /* branch -> @0x5f */ break;
            case 9: /* branch -> @0x5b */ break;
            case 10: /* branch -> @0x57 */ break;
            case 11: /* branch -> @0x3e */ break;
            case 12: /* branch -> @0x39 */ break;
            case 13: /* branch -> @0x34 */ break;
            case 14: /* branch -> @0x2f */ break;
            case 15: /* branch -> @0x2a */ break;
            case 16: /* branch -> @0x25 */ break;
            case 17: /* branch -> @0x20 */ break;
            case 18: /* branch -> @0x1b */ break;
            case 19: /* branch -> @0x16 */ break;
            case 20: /* branch -> @0x11 */ break;
        }
        this.u0();
        this.v();
        this.C();
        this.readString();
        this.E0();
        this.d();
        this.readNull();
        this.x();
        this.b0();
        this.Z();
        this.w0();
        BsonType v0 = this.O0();
        if (v0 != BsonType.END_OF_DOCUMENT) {
            this.v1();
            this.w1();
            // loop back -> :goto_44
        }
        this.r0();
        this.p0();
        this.k();
        this.h();
        this.g();
        this.readDouble();
        this.w0();
        BsonType v0 = this.O0();
        if (v0 != BsonType.END_OF_DOCUMENT) {
            this.v1();
            this.w1();
            // loop back -> :goto_6e
        }
        this.r0();
        this.O();
        this.readBoolean();
        this.j();
        this.R();
        BsonType v0 = this.O0();
        if (v0 != BsonType.END_OF_DOCUMENT) {
            this.w1();
            // loop back -> :goto_90
        }
        this.e0();
        return;
    }

    protected org.bson.AbstractBsonReader$b n1() {
        u$b v0 = this.H1();
        return v0;
    }

    public org.bson.types.Decimal128 q0() {
        return ((Decimal128) this.h);
    }

    protected double s0() {
        double v0 = ((Double) this.h).doubleValue();
        return v0;
    }

    protected void z0() {
        u$b v0 = this.H1();
        u$b v0 = v0.e();
        this.q1(v0);
        u$b v0 = this.H1();
        BsonContextType v0 = v0.c();
        if (v0 != BsonContextType.ARRAY) {
            u$b v0 = this.H1();
            BsonContextType v0 = v0.c();
            if (v0 == BsonContextType.DOCUMENT) {
                y v0 = this.I1();
                JsonTokenType v1 = v0.a();
                if (v1 != JsonTokenType.COMMA) {
                    this.J1(v0);
                }
            }
        }
    }

    // === Inner / Anonymous Class: u$a ===
    // Source file: SourceFile
    abstract class u$a {
        static final int[] a;
        static final int[] b;
        static final int[] c;

        static {
            BsonType[] v0 = BsonType.values();
            u$a.c = new int[][v0.length];
            try {
                int v2 = BsonType.ARRAY.ordinal();
                new int[][v0.length][v2] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v3 = BsonType.BINARY.ordinal();
                    u$a.c[v3] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v4 = BsonType.BOOLEAN.ordinal();
                        u$a.c[v4] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v5 = BsonType.DATE_TIME.ordinal();
                            u$a.c[v5] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v6 = BsonType.DOCUMENT.ordinal();
                                u$a.c[v6] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v7 = BsonType.DOUBLE.ordinal();
                                    u$a.c[v7] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v8 = BsonType.INT32.ordinal();
                                    u$a.c[v8] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v9 = BsonType.INT64.ordinal();
                                    u$a.c[v9] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v10 = BsonType.DECIMAL128.ordinal();
                                    u$a.c[v10] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v11 = BsonType.JAVASCRIPT.ordinal();
                                    u$a.c[v11] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.JAVASCRIPT_WITH_SCOPE.ordinal();
                                    u$a.c[v12] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.MAX_KEY.ordinal();
                                    u$a.c[v12] = 12;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.MIN_KEY.ordinal();
                                    u$a.c[v12] = 13;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.NULL.ordinal();
                                    u$a.c[v12] = 14;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.OBJECT_ID.ordinal();
                                    u$a.c[v12] = 15;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.REGULAR_EXPRESSION.ordinal();
                                    u$a.c[v12] = 16;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.STRING.ordinal();
                                    u$a.c[v12] = 17;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.SYMBOL.ordinal();
                                    u$a.c[v12] = 18;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.TIMESTAMP.ordinal();
                                    u$a.c[v12] = 19;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonType.UNDEFINED.ordinal();
                                    u$a.c[v12] = 20;
                                    }
                                    catch (NoSuchFieldError e) {
                                    BsonContextType[] v11 = BsonContextType.values();
                                    u$a.b = new int[][v11.length];
                                    try {
                                    int v12 = BsonContextType.DOCUMENT.ordinal();
                                    new int[][v11.length][v12] = 1;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonContextType.SCOPE_DOCUMENT.ordinal();
                                    u$a.b[v12] = 2;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonContextType.ARRAY.ordinal();
                                    u$a.b[v12] = 3;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonContextType.JAVASCRIPT_WITH_SCOPE.ordinal();
                                    u$a.b[v12] = 4;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v12 = BsonContextType.TOP_LEVEL.ordinal();
                                    u$a.b[v12] = 5;
                                    }
                                    catch (NoSuchFieldError e) {
                                    JsonTokenType[] v11 = JsonTokenType.values();
                                    u$a.a = new int[][v11.length];
                                    try {
                                    int v12 = JsonTokenType.STRING.ordinal();
                                    new int[][v11.length][v12] = 1;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v11 = JsonTokenType.UNQUOTED_STRING.ordinal();
                                    u$a.a[v11] = 2;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.END_OBJECT.ordinal();
                                    u$a.a[v1] = 3;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.BEGIN_ARRAY.ordinal();
                                    u$a.a[v1] = 4;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.BEGIN_OBJECT.ordinal();
                                    u$a.a[v1] = 5;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.DOUBLE.ordinal();
                                    u$a.a[v1] = 6;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.END_OF_FILE.ordinal();
                                    u$a.a[v1] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.INT32.ordinal();
                                    u$a.a[v1] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.INT64.ordinal();
                                    u$a.a[v1] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.REGULAR_EXPRESSION.ordinal();
                                    u$a.a[v1] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = JsonTokenType.COMMA.ordinal();
                                    u$a.a[v1] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: u$b ===
    // Source file: SourceFile
    public class u$b extends org.bson.AbstractBsonReader$b {
        final org.bson.json.u d;

        protected u$b(org.bson.json.u p0, org.bson.AbstractBsonReader$b p1, org.bson.BsonContextType p2) {
            this.d = p0;
            super(p0, p1, p2);
        }

        protected org.bson.BsonContextType c() {
            BsonContextType v0 = this.c();
            return v0;
        }

        protected org.bson.json.u$b e() {
            AbstractBsonReader$b v0 = this.d();
            return ((u$b) v0);
        }

    }

    // === Inner / Anonymous Class: u$c ===
    // Source file: SourceFile
    public class u$c extends org.bson.AbstractBsonReader$c {
        private final org.bson.json.y g;
        private final Object h;
        private final int i;
        final org.bson.json.u j;

        protected u$c(org.bson.json.u p0) {
            this.j = p0;
            super(p0);
            y v0 = u.A1(p0);
            this.g = v0;
            Object v0 = u.C1(p0);
            this.h = v0;
            JsonScanner p0 = u.E1(p0);
            int p0 = p0.b();
            this.i = p0;
        }

        public void c() {
            this.c();
            u.B1(this.j, this.g);
            u.D1(this.j, this.h);
            JsonScanner v0 = u.E1(this.j);
            v0.d(this.i);
            AbstractBsonReader$b v2 = this.b();
            BsonContextType v3 = this.a();
            u$b v1 = new u$b(this.j, v2, v3);
            u.F1(this.j, v1);
        }

        public void d() {
            JsonScanner v0 = u.E1(this.j);
            v0.a(this.i);
        }

    }
}
