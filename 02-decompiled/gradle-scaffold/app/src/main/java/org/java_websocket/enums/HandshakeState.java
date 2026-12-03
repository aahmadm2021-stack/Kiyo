package org.java_websocket.enums;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/java_websocket/enums/HandshakeState;>;
public final enum HandshakeState {
    private static final org.java_websocket.enums.HandshakeState[] $VALUES;
    public static final org.java_websocket.enums.HandshakeState MATCHED;
    public static final org.java_websocket.enums.HandshakeState NOT_MATCHED;

    static {
        HandshakeState v0 = new HandshakeState("MATCHED", 0);
        HandshakeState.MATCHED = v0;
        HandshakeState v1 = new HandshakeState("NOT_MATCHED", 1);
        HandshakeState.NOT_MATCHED = v1;
        new HandshakeState[][2][0] = v0;
        new HandshakeState[][2][1] = v1;
        HandshakeState.$VALUES = new HandshakeState[][2];
    }

    // Signature: ()V
    private HandshakeState(String p0, int p1) {
        super(p0, p1);
    }

    public static org.java_websocket.enums.HandshakeState valueOf(String p0) {
        Enum p0 = Enum.valueOf(HandshakeState.class, p0);
        return ((HandshakeState) p0);
    }

    public static org.java_websocket.enums.HandshakeState[] values() {
        Object v0 = HandshakeState.$VALUES.clone();
        return ((HandshakeState[]) v0);
    }

}