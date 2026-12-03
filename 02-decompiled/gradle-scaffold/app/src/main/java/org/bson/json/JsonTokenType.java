package org.bson.json;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/bson/json/JsonTokenType;>;
final enum JsonTokenType {
    private static final org.bson.json.JsonTokenType[] $VALUES;
    public static final org.bson.json.JsonTokenType BEGIN_ARRAY;
    public static final org.bson.json.JsonTokenType BEGIN_OBJECT;
    public static final org.bson.json.JsonTokenType COLON;
    public static final org.bson.json.JsonTokenType COMMA;
    public static final org.bson.json.JsonTokenType DOUBLE;
    public static final org.bson.json.JsonTokenType END_ARRAY;
    public static final org.bson.json.JsonTokenType END_OBJECT;
    public static final org.bson.json.JsonTokenType END_OF_FILE;
    public static final org.bson.json.JsonTokenType INT32;
    public static final org.bson.json.JsonTokenType INT64;
    public static final org.bson.json.JsonTokenType INVALID;
    public static final org.bson.json.JsonTokenType LEFT_PAREN;
    public static final org.bson.json.JsonTokenType REGULAR_EXPRESSION;
    public static final org.bson.json.JsonTokenType RIGHT_PAREN;
    public static final org.bson.json.JsonTokenType STRING;
    public static final org.bson.json.JsonTokenType UNQUOTED_STRING;

    static {
        JsonTokenType v0 = new JsonTokenType("INVALID", 0);
        JsonTokenType.INVALID = v0;
        JsonTokenType v1 = new JsonTokenType("BEGIN_ARRAY", 1);
        JsonTokenType.BEGIN_ARRAY = v1;
        JsonTokenType v3 = new JsonTokenType("BEGIN_OBJECT", 2);
        JsonTokenType.BEGIN_OBJECT = v3;
        JsonTokenType v5 = new JsonTokenType("END_ARRAY", 3);
        JsonTokenType.END_ARRAY = v5;
        JsonTokenType v7 = new JsonTokenType("LEFT_PAREN", 4);
        JsonTokenType.LEFT_PAREN = v7;
        JsonTokenType v9 = new JsonTokenType("RIGHT_PAREN", 5);
        JsonTokenType.RIGHT_PAREN = v9;
        JsonTokenType v11 = new JsonTokenType("END_OBJECT", 6);
        JsonTokenType.END_OBJECT = v11;
        JsonTokenType v13 = new JsonTokenType("COLON", 7);
        JsonTokenType.COLON = v13;
        JsonTokenType v15 = new JsonTokenType("COMMA", 8);
        JsonTokenType.COMMA = v15;
        JsonTokenType v14 = new JsonTokenType("DOUBLE", 9);
        JsonTokenType.DOUBLE = v14;
        JsonTokenType v12 = new JsonTokenType("INT32", 10);
        JsonTokenType.INT32 = v12;
        JsonTokenType v10 = new JsonTokenType("INT64", 11);
        JsonTokenType.INT64 = v10;
        JsonTokenType v8 = new JsonTokenType("REGULAR_EXPRESSION", 12);
        JsonTokenType.REGULAR_EXPRESSION = v8;
        JsonTokenType v6 = new JsonTokenType("STRING", 13);
        JsonTokenType.STRING = v6;
        JsonTokenType v4 = new JsonTokenType("UNQUOTED_STRING", 14);
        JsonTokenType.UNQUOTED_STRING = v4;
        JsonTokenType v2 = new JsonTokenType("END_OF_FILE", 15);
        JsonTokenType.END_OF_FILE = v2;
        new JsonTokenType[][16][0] = v0;
        new JsonTokenType[][16][1] = v1;
        new JsonTokenType[][16][2] = v3;
        new JsonTokenType[][16][3] = v5;
        new JsonTokenType[][16][4] = v7;
        new JsonTokenType[][16][5] = v9;
        new JsonTokenType[][16][6] = v11;
        new JsonTokenType[][16][7] = v13;
        new JsonTokenType[][16][8] = v15;
        new JsonTokenType[][16][9] = v14;
        new JsonTokenType[][16][10] = v12;
        new JsonTokenType[][16][11] = v10;
        new JsonTokenType[][16][12] = v8;
        new JsonTokenType[][16][13] = v6;
        new JsonTokenType[][16][14] = v4;
        new JsonTokenType[][16][15] = v2;
        JsonTokenType.$VALUES = new JsonTokenType[][16];
    }

    // Signature: ()V
    private JsonTokenType(String p0, int p1) {
        super(p0, p1);
    }

    public static org.bson.json.JsonTokenType valueOf(String p0) {
        Enum p0 = Enum.valueOf(JsonTokenType.class, p0);
        return ((JsonTokenType) p0);
    }

    public static org.bson.json.JsonTokenType[] values() {
        Object v0 = JsonTokenType.$VALUES.clone();
        return ((JsonTokenType[]) v0);
    }

}