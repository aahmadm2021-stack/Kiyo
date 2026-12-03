package org.java_websocket.enums;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/java_websocket/enums/ReadyState;>;
public final enum ReadyState {
    private static final org.java_websocket.enums.ReadyState[] $VALUES;
    public static final org.java_websocket.enums.ReadyState CLOSED;
    public static final org.java_websocket.enums.ReadyState CLOSING;
    public static final org.java_websocket.enums.ReadyState NOT_YET_CONNECTED;
    public static final org.java_websocket.enums.ReadyState OPEN;

    static {
        ReadyState v0 = new ReadyState("NOT_YET_CONNECTED", 0);
        ReadyState.NOT_YET_CONNECTED = v0;
        ReadyState v1 = new ReadyState("OPEN", 1);
        ReadyState.OPEN = v1;
        ReadyState v3 = new ReadyState("CLOSING", 2);
        ReadyState.CLOSING = v3;
        ReadyState v5 = new ReadyState("CLOSED", 3);
        ReadyState.CLOSED = v5;
        new ReadyState[][4][0] = v0;
        new ReadyState[][4][1] = v1;
        new ReadyState[][4][2] = v3;
        new ReadyState[][4][3] = v5;
        ReadyState.$VALUES = new ReadyState[][4];
    }

    // Signature: ()V
    private ReadyState(String p0, int p1) {
        super(p0, p1);
    }

    public static org.java_websocket.enums.ReadyState valueOf(String p0) {
        Enum p0 = Enum.valueOf(ReadyState.class, p0);
        return ((ReadyState) p0);
    }

    public static org.java_websocket.enums.ReadyState[] values() {
        Object v0 = ReadyState.$VALUES.clone();
        return ((ReadyState[]) v0);
    }

}