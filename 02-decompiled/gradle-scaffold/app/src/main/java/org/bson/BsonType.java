package org.bson;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/bson/BsonType;>;
public final enum BsonType {
    private static final org.bson.BsonType[] $VALUES;
    public static final org.bson.BsonType ARRAY;
    public static final org.bson.BsonType BINARY;
    public static final org.bson.BsonType BOOLEAN;
    public static final org.bson.BsonType DATE_TIME;
    public static final org.bson.BsonType DB_POINTER;
    public static final org.bson.BsonType DECIMAL128;
    public static final org.bson.BsonType DOCUMENT;
    public static final org.bson.BsonType DOUBLE;
    public static final org.bson.BsonType END_OF_DOCUMENT;
    public static final org.bson.BsonType INT32;
    public static final org.bson.BsonType INT64;
    public static final org.bson.BsonType JAVASCRIPT;
    public static final org.bson.BsonType JAVASCRIPT_WITH_SCOPE;
    private static final org.bson.BsonType[] LOOKUP_TABLE;
    public static final org.bson.BsonType MAX_KEY;
    public static final org.bson.BsonType MIN_KEY;
    public static final org.bson.BsonType NULL;
    public static final org.bson.BsonType OBJECT_ID;
    public static final org.bson.BsonType REGULAR_EXPRESSION;
    public static final org.bson.BsonType STRING;
    public static final org.bson.BsonType SYMBOL;
    public static final org.bson.BsonType TIMESTAMP;
    public static final org.bson.BsonType UNDEFINED;
    private final int value;

    static {
        BsonType v0 = new BsonType("END_OF_DOCUMENT", 0, 0);
        BsonType.END_OF_DOCUMENT = v0;
        BsonType v1 = new BsonType("DOUBLE", 1, 1);
        BsonType.DOUBLE = v1;
        BsonType v3 = new BsonType("STRING", 2, 2);
        BsonType.STRING = v3;
        BsonType v5 = new BsonType("DOCUMENT", 3, 3);
        BsonType.DOCUMENT = v5;
        BsonType v7 = new BsonType("ARRAY", 4, 4);
        BsonType.ARRAY = v7;
        BsonType v9 = new BsonType("BINARY", 5, 5);
        BsonType.BINARY = v9;
        BsonType v11 = new BsonType("UNDEFINED", 6, 6);
        BsonType.UNDEFINED = v11;
        BsonType v13 = new BsonType("OBJECT_ID", 7, 7);
        BsonType.OBJECT_ID = v13;
        BsonType v15 = new BsonType("BOOLEAN", 8, 8);
        BsonType.BOOLEAN = v15;
        BsonType v14 = new BsonType("DATE_TIME", 9, 9);
        BsonType.DATE_TIME = v14;
        BsonType v12 = new BsonType("NULL", 10, 10);
        BsonType.NULL = v12;
        BsonType v10 = new BsonType("REGULAR_EXPRESSION", 11, 11);
        BsonType.REGULAR_EXPRESSION = v10;
        BsonType v8 = new BsonType("DB_POINTER", 12, 12);
        BsonType.DB_POINTER = v8;
        BsonType v6 = new BsonType("JAVASCRIPT", 13, 13);
        BsonType.JAVASCRIPT = v6;
        BsonType v4 = new BsonType("SYMBOL", 14, 14);
        BsonType.SYMBOL = v4;
        BsonType v2 = new BsonType("JAVASCRIPT_WITH_SCOPE", 15, 15);
        BsonType.JAVASCRIPT_WITH_SCOPE = v2;
        BsonType v6 = new BsonType("INT32", 16, 16);
        BsonType.INT32 = v6;
        BsonType v4 = new BsonType("TIMESTAMP", 17, 17);
        BsonType.TIMESTAMP = v4;
        BsonType v2 = new BsonType("INT64", 18, 18);
        BsonType.INT64 = v2;
        BsonType v6 = new BsonType("DECIMAL128", 19, 19);
        BsonType.DECIMAL128 = v6;
        BsonType v4 = new BsonType("MIN_KEY", 20, 255);
        BsonType.MIN_KEY = v4;
        BsonType v2 = new BsonType("MAX_KEY", 21, 127);
        BsonType.MAX_KEY = v2;
        new BsonType[][22][0] = v0;
        new BsonType[][22][1] = v1;
        new BsonType[][22][2] = v3;
        new BsonType[][22][3] = v5;
        new BsonType[][22][4] = v7;
        new BsonType[][22][5] = v9;
        new BsonType[][22][6] = v11;
        new BsonType[][22][7] = v13;
        new BsonType[][22][8] = v15;
        new BsonType[][22][9] = v14;
        new BsonType[][22][10] = v12;
        new BsonType[][22][11] = v10;
        new BsonType[][22][12] = v8;
        new BsonType[][22][13] = v6;
        new BsonType[][22][14] = v4;
        new BsonType[][22][15] = v2;
        new BsonType[][22][16] = v6;
        new BsonType[][22][17] = v4;
        new BsonType[][22][18] = v2;
        new BsonType[][22][19] = v6;
        new BsonType[][22][20] = v4;
        new BsonType[][22][21] = v2;
        BsonType.$VALUES = new BsonType[][22];
        int v0 = v4.getValue();
        BsonType.LOOKUP_TABLE = new BsonType[][(v0 + 1)];
        BsonType[] v0 = BsonType.values();
        if (0 < v0.length) {
            int v5 = v0[0].getValue();
            BsonType.LOOKUP_TABLE[v5] = v0[0];
            // loop back -> :goto_164
        }
    }

    // Signature: (I)V
    private BsonType(String p0, int p1, int p2) {
        super(p0, p1);
        this.value = p2;
    }

    public static org.bson.BsonType findByValue(int p0) {
        return BsonType.LOOKUP_TABLE[(p0 & 255)];
    }

    public static org.bson.BsonType valueOf(String p0) {
        Enum p0 = Enum.valueOf(BsonType.class, p0);
        return ((BsonType) p0);
    }

    public static org.bson.BsonType[] values() {
        Object v0 = BsonType.$VALUES.clone();
        return ((BsonType[]) v0);
    }

    public int getValue() {
        return this.value;
    }

    public boolean isContainer() {
        if (this != BsonType.DOCUMENT) {
            if (this == BsonType.ARRAY) {
            } else {
            } else {
            }
            return 1;
        }
    }

}