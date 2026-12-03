package org.java_websocket.enums;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/java_websocket/enums/Opcode;>;
public final enum Opcode {
    private static final org.java_websocket.enums.Opcode[] $VALUES;
    public static final org.java_websocket.enums.Opcode BINARY;
    public static final org.java_websocket.enums.Opcode CLOSING;
    public static final org.java_websocket.enums.Opcode CONTINUOUS;
    public static final org.java_websocket.enums.Opcode PING;
    public static final org.java_websocket.enums.Opcode PONG;
    public static final org.java_websocket.enums.Opcode TEXT;

    static {
        Opcode v0 = new Opcode("CONTINUOUS", 0);
        Opcode.CONTINUOUS = v0;
        Opcode v1 = new Opcode("TEXT", 1);
        Opcode.TEXT = v1;
        Opcode v3 = new Opcode("BINARY", 2);
        Opcode.BINARY = v3;
        Opcode v5 = new Opcode("PING", 3);
        Opcode.PING = v5;
        Opcode v7 = new Opcode("PONG", 4);
        Opcode.PONG = v7;
        Opcode v9 = new Opcode("CLOSING", 5);
        Opcode.CLOSING = v9;
        new Opcode[][6][0] = v0;
        new Opcode[][6][1] = v1;
        new Opcode[][6][2] = v3;
        new Opcode[][6][3] = v5;
        new Opcode[][6][4] = v7;
        new Opcode[][6][5] = v9;
        Opcode.$VALUES = new Opcode[][6];
    }

    // Signature: ()V
    private Opcode(String p0, int p1) {
        super(p0, p1);
    }

    public static org.java_websocket.enums.Opcode valueOf(String p0) {
        Enum p0 = Enum.valueOf(Opcode.class, p0);
        return ((Opcode) p0);
    }

    public static org.java_websocket.enums.Opcode[] values() {
        Object v0 = Opcode.$VALUES.clone();
        return ((Opcode[]) v0);
    }

}