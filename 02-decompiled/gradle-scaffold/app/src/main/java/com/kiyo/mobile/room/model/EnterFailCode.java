package com.kiyo.mobile.room.model;

import kotlin.enums.a;
import kotlin.enums.b;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/kiyo/mobile/room/model/EnterFailCode;>;
public final enum EnterFailCode {
    private static final kotlin.enums.a $ENTRIES;
    private static final com.kiyo.mobile.room.model.EnterFailCode[] $VALUES;
    public static final com.kiyo.mobile.room.model.EnterFailCode OtherError;
    public static final com.kiyo.mobile.room.model.EnterFailCode RenderError;
    public static final com.kiyo.mobile.room.model.EnterFailCode SocketError;
    private final int code;

    private static final com.kiyo.mobile.room.model.EnterFailCode[] $values() {
        new EnterFailCode[][3][0] = EnterFailCode.OtherError;
        new EnterFailCode[][3][1] = EnterFailCode.RenderError;
        new EnterFailCode[][3][2] = EnterFailCode.SocketError;
        return new EnterFailCode[][3];
    }

    static {
        EnterFailCode v0 = new EnterFailCode("OtherError", 0, 0);
        EnterFailCode.OtherError = v0;
        EnterFailCode v0 = new EnterFailCode("RenderError", 1, 1);
        EnterFailCode.RenderError = v0;
        EnterFailCode v0 = new EnterFailCode("SocketError", 2, 2);
        EnterFailCode.SocketError = v0;
        EnterFailCode[] v0 = EnterFailCode.$values();
        EnterFailCode.$VALUES = v0;
        a v0 = b.a(v0);
        EnterFailCode.$ENTRIES = v0;
    }

    // Signature: (I)V
    private EnterFailCode(String p0, int p1, int p2) {
        super(p0, p1);
        this.code = p2;
    }

    // Signature: ()Lkotlin/enums/a;
    public static kotlin.enums.a getEntries() {
        return EnterFailCode.$ENTRIES;
    }

    public static com.kiyo.mobile.room.model.EnterFailCode valueOf(String p0) {
        Enum p0 = Enum.valueOf(EnterFailCode.class, p0);
        return ((EnterFailCode) p0);
    }

    public static com.kiyo.mobile.room.model.EnterFailCode[] values() {
        Object v0 = EnterFailCode.$VALUES.clone();
        return ((EnterFailCode[]) v0);
    }

    public final int getCode() {
        return this.code;
    }

}