package org.bson;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/bson/BsonContextType;>;
public final enum BsonContextType {
    private static final org.bson.BsonContextType[] $VALUES;
    public static final org.bson.BsonContextType ARRAY;
    public static final org.bson.BsonContextType DOCUMENT;
    public static final org.bson.BsonContextType JAVASCRIPT_WITH_SCOPE;
    public static final org.bson.BsonContextType SCOPE_DOCUMENT;
    public static final org.bson.BsonContextType TOP_LEVEL;

    static {
        BsonContextType v0 = new BsonContextType("TOP_LEVEL", 0);
        BsonContextType.TOP_LEVEL = v0;
        BsonContextType v1 = new BsonContextType("DOCUMENT", 1);
        BsonContextType.DOCUMENT = v1;
        BsonContextType v3 = new BsonContextType("ARRAY", 2);
        BsonContextType.ARRAY = v3;
        BsonContextType v5 = new BsonContextType("JAVASCRIPT_WITH_SCOPE", 3);
        BsonContextType.JAVASCRIPT_WITH_SCOPE = v5;
        BsonContextType v7 = new BsonContextType("SCOPE_DOCUMENT", 4);
        BsonContextType.SCOPE_DOCUMENT = v7;
        new BsonContextType[][5][0] = v0;
        new BsonContextType[][5][1] = v1;
        new BsonContextType[][5][2] = v3;
        new BsonContextType[][5][3] = v5;
        new BsonContextType[][5][4] = v7;
        BsonContextType.$VALUES = new BsonContextType[][5];
    }

    // Signature: ()V
    private BsonContextType(String p0, int p1) {
        super(p0, p1);
    }

    public static org.bson.BsonContextType valueOf(String p0) {
        Enum p0 = Enum.valueOf(BsonContextType.class, p0);
        return ((BsonContextType) p0);
    }

    public static org.bson.BsonContextType[] values() {
        Object v0 = BsonContextType.$VALUES.clone();
        return ((BsonContextType[]) v0);
    }

}