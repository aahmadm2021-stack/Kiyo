package org.java_websocket.enums;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/java_websocket/enums/CloseHandshakeType;>;
public final enum CloseHandshakeType {
    private static final org.java_websocket.enums.CloseHandshakeType[] $VALUES;
    public static final org.java_websocket.enums.CloseHandshakeType NONE;
    public static final org.java_websocket.enums.CloseHandshakeType ONEWAY;
    public static final org.java_websocket.enums.CloseHandshakeType TWOWAY;

    static {
        CloseHandshakeType v0 = new CloseHandshakeType("NONE", 0);
        CloseHandshakeType.NONE = v0;
        CloseHandshakeType v1 = new CloseHandshakeType("ONEWAY", 1);
        CloseHandshakeType.ONEWAY = v1;
        CloseHandshakeType v3 = new CloseHandshakeType("TWOWAY", 2);
        CloseHandshakeType.TWOWAY = v3;
        new CloseHandshakeType[][3][0] = v0;
        new CloseHandshakeType[][3][1] = v1;
        new CloseHandshakeType[][3][2] = v3;
        CloseHandshakeType.$VALUES = new CloseHandshakeType[][3];
    }

    // Signature: ()V
    private CloseHandshakeType(String p0, int p1) {
        super(p0, p1);
    }

    public static org.java_websocket.enums.CloseHandshakeType valueOf(String p0) {
        Enum p0 = Enum.valueOf(CloseHandshakeType.class, p0);
        return ((CloseHandshakeType) p0);
    }

    public static org.java_websocket.enums.CloseHandshakeType[] values() {
        Object v0 = CloseHandshakeType.$VALUES.clone();
        return ((CloseHandshakeType[]) v0);
    }

}