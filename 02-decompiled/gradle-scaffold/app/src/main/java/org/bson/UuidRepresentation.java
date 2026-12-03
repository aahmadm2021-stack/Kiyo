package org.bson;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/bson/UuidRepresentation;>;
public final enum UuidRepresentation {
    private static final org.bson.UuidRepresentation[] $VALUES;
    public static final org.bson.UuidRepresentation C_SHARP_LEGACY;
    public static final org.bson.UuidRepresentation JAVA_LEGACY;
    public static final org.bson.UuidRepresentation PYTHON_LEGACY;
    public static final org.bson.UuidRepresentation STANDARD;
    public static final org.bson.UuidRepresentation UNSPECIFIED;

    static {
        UuidRepresentation v0 = new UuidRepresentation("UNSPECIFIED", 0);
        UuidRepresentation.UNSPECIFIED = v0;
        UuidRepresentation v1 = new UuidRepresentation("STANDARD", 1);
        UuidRepresentation.STANDARD = v1;
        UuidRepresentation v3 = new UuidRepresentation("C_SHARP_LEGACY", 2);
        UuidRepresentation.C_SHARP_LEGACY = v3;
        UuidRepresentation v5 = new UuidRepresentation("JAVA_LEGACY", 3);
        UuidRepresentation.JAVA_LEGACY = v5;
        UuidRepresentation v7 = new UuidRepresentation("PYTHON_LEGACY", 4);
        UuidRepresentation.PYTHON_LEGACY = v7;
        new UuidRepresentation[][5][0] = v0;
        new UuidRepresentation[][5][1] = v1;
        new UuidRepresentation[][5][2] = v3;
        new UuidRepresentation[][5][3] = v5;
        new UuidRepresentation[][5][4] = v7;
        UuidRepresentation.$VALUES = new UuidRepresentation[][5];
    }

    // Signature: ()V
    private UuidRepresentation(String p0, int p1) {
        super(p0, p1);
    }

    public static org.bson.UuidRepresentation valueOf(String p0) {
        Enum p0 = Enum.valueOf(UuidRepresentation.class, p0);
        return ((UuidRepresentation) p0);
    }

    public static org.bson.UuidRepresentation[] values() {
        Object v0 = UuidRepresentation.$VALUES.clone();
        return ((UuidRepresentation[]) v0);
    }

}