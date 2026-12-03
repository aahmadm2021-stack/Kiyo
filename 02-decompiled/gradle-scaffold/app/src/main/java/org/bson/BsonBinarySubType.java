package org.bson;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/bson/BsonBinarySubType;>;
public final enum BsonBinarySubType {
    private static final org.bson.BsonBinarySubType[] $VALUES;
    public static final org.bson.BsonBinarySubType BINARY;
    public static final org.bson.BsonBinarySubType FUNCTION;
    public static final org.bson.BsonBinarySubType MD5;
    public static final org.bson.BsonBinarySubType OLD_BINARY;
    public static final org.bson.BsonBinarySubType USER_DEFINED;
    public static final org.bson.BsonBinarySubType UUID_LEGACY;
    public static final org.bson.BsonBinarySubType UUID_STANDARD;
    private final byte value;

    static {
        BsonBinarySubType v0 = new BsonBinarySubType("BINARY", 0, 0);
        BsonBinarySubType.BINARY = v0;
        BsonBinarySubType v1 = new BsonBinarySubType("FUNCTION", 1, 1);
        BsonBinarySubType.FUNCTION = v1;
        BsonBinarySubType v3 = new BsonBinarySubType("OLD_BINARY", 2, 2);
        BsonBinarySubType.OLD_BINARY = v3;
        BsonBinarySubType v5 = new BsonBinarySubType("UUID_LEGACY", 3, 3);
        BsonBinarySubType.UUID_LEGACY = v5;
        BsonBinarySubType v7 = new BsonBinarySubType("UUID_STANDARD", 4, 4);
        BsonBinarySubType.UUID_STANDARD = v7;
        BsonBinarySubType v9 = new BsonBinarySubType("MD5", 5, 5);
        BsonBinarySubType.MD5 = v9;
        BsonBinarySubType v11 = new BsonBinarySubType("USER_DEFINED", 6, -128);
        BsonBinarySubType.USER_DEFINED = v11;
        new BsonBinarySubType[][7][0] = v0;
        new BsonBinarySubType[][7][1] = v1;
        new BsonBinarySubType[][7][2] = v3;
        new BsonBinarySubType[][7][3] = v5;
        new BsonBinarySubType[][7][4] = v7;
        new BsonBinarySubType[][7][5] = v9;
        new BsonBinarySubType[][7][6] = v11;
        BsonBinarySubType.$VALUES = new BsonBinarySubType[][7];
    }

    // Signature: (B)V
    private BsonBinarySubType(String p0, int p1, byte p2) {
        super(p0, p1);
        this.value = p2;
    }

    public static boolean isUuid(byte p0) {
        byte v0 = BsonBinarySubType.UUID_LEGACY.getValue();
        if (p0 != v0) {
            byte v0 = BsonBinarySubType.UUID_STANDARD.getValue();
            if (p0 == v0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    public static org.bson.BsonBinarySubType valueOf(String p0) {
        Enum p0 = Enum.valueOf(BsonBinarySubType.class, p0);
        return ((BsonBinarySubType) p0);
    }

    public static org.bson.BsonBinarySubType[] values() {
        Object v0 = BsonBinarySubType.$VALUES.clone();
        return ((BsonBinarySubType[]) v0);
    }

    public byte getValue() {
        return this.value;
    }

}