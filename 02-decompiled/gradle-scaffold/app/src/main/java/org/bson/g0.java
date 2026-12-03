package org.bson;

// Source file: SourceFile
public abstract class g0 {
    g0() {
        super();
    }

    private void d(org.bson.BsonType p0) {
        BsonType v0 = this.getBsonType();
        if (v0 == p0) {
            return;
        }
        new Object[][2][0] = p0;
        BsonType v2 = this.getBsonType();
        new Object[][2][1] = v2;
        String p0 = String.format("Value expected to be of type %s is of unexpected type %s", new Object[][2]);
        BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
        throw v0;
    }

    public org.bson.e asArray() {
        this.d(BsonType.ARRAY);
        return ((e) this);
    }

    public org.bson.f asBinary() {
        this.d(BsonType.BINARY);
        return ((f) this);
    }

    public org.bson.j asBoolean() {
        this.d(BsonType.BOOLEAN);
        return ((j) this);
    }

    public org.bson.l asDBPointer() {
        this.d(BsonType.DB_POINTER);
        return ((l) this);
    }

    public org.bson.k asDateTime() {
        this.d(BsonType.DATE_TIME);
        return ((k) this);
    }

    public org.bson.m asDecimal128() {
        this.d(BsonType.DECIMAL128);
        return ((m) this);
    }

    public org.bson.BsonDocument asDocument() {
        this.d(BsonType.DOCUMENT);
        return ((BsonDocument) this);
    }

    public org.bson.p asDouble() {
        this.d(BsonType.DOUBLE);
        return ((p) this);
    }

    public org.bson.r asInt32() {
        this.d(BsonType.INT32);
        return ((r) this);
    }

    public org.bson.s asInt64() {
        this.d(BsonType.INT64);
        return ((s) this);
    }

    public org.bson.t asJavaScript() {
        this.d(BsonType.JAVASCRIPT);
        return ((t) this);
    }

    public org.bson.u asJavaScriptWithScope() {
        this.d(BsonType.JAVASCRIPT_WITH_SCOPE);
        return ((u) this);
    }

    public org.bson.y asNumber() {
        BsonType v0 = this.getBsonType();
        if (v0 != BsonType.INT32) {
            BsonType v0 = this.getBsonType();
            if (v0 != BsonType.INT64) {
                BsonType v0 = this.getBsonType();
                if (v0 == BsonType.DOUBLE) {
                } else {
                    BsonType v3 = this.getBsonType();
                    new Object[][1][0] = v3;
                    String v1 = String.format("Value expected to be of a numerical BSON type is of unexpected type %s", new Object[][1]);
                    BsonInvalidOperationException v0 = new BsonInvalidOperationException(v1);
                    throw v0;
                }
            }
        }
        return ((y) this);
    }

    public org.bson.z asObjectId() {
        this.d(BsonType.OBJECT_ID);
        return ((z) this);
    }

    public org.bson.b0 asRegularExpression() {
        this.d(BsonType.REGULAR_EXPRESSION);
        return ((b0) this);
    }

    public org.bson.c0 asString() {
        this.d(BsonType.STRING);
        return ((c0) this);
    }

    public org.bson.d0 asSymbol() {
        this.d(BsonType.SYMBOL);
        return ((d0) this);
    }

    public org.bson.e0 asTimestamp() {
        this.d(BsonType.TIMESTAMP);
        return ((e0) this);
    }

    public abstract org.bson.BsonType getBsonType();

    public boolean isArray() {
        return (this instanceof e);
    }

    public boolean isBinary() {
        return (this instanceof f);
    }

    public boolean isBoolean() {
        return (this instanceof j);
    }

    public boolean isDBPointer() {
        return (this instanceof l);
    }

    public boolean isDateTime() {
        return (this instanceof k);
    }

    public boolean isDecimal128() {
        return (this instanceof m);
    }

    public boolean isDocument() {
        return (this instanceof BsonDocument);
    }

    public boolean isDouble() {
        return (this instanceof p);
    }

    public boolean isInt32() {
        return (this instanceof r);
    }

    public boolean isInt64() {
        return (this instanceof s);
    }

    public boolean isJavaScript() {
        return (this instanceof t);
    }

    public boolean isJavaScriptWithScope() {
        return (this instanceof u);
    }

    public boolean isNull() {
        return (this instanceof x);
    }

    public boolean isNumber() {
        boolean v0 = this.isInt32();
        if (v0 == 0) {
            boolean v0 = this.isInt64();
            if (v0 == 0) {
                boolean v0 = this.isDouble();
                if (v0 != 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    public boolean isObjectId() {
        return (this instanceof z);
    }

    public boolean isRegularExpression() {
        return (this instanceof b0);
    }

    public boolean isString() {
        return (this instanceof c0);
    }

    public boolean isSymbol() {
        return (this instanceof d0);
    }

    public boolean isTimestamp() {
        return (this instanceof e0);
    }

}