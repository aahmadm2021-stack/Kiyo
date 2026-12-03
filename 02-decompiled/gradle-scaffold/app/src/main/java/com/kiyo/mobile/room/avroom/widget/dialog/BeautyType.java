package com.kiyo.mobile.room.avroom.widget.dialog;

import kotlin.enums.a;
import kotlin.enums.b;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/kiyo/mobile/room/avroom/widget/dialog/BeautyType;>;
public final enum BeautyType {
    private static final kotlin.enums.a $ENTRIES;
    private static final com.kiyo.mobile.room.avroom.widget.dialog.BeautyType[] $VALUES;
    public static final com.kiyo.mobile.room.avroom.widget.dialog.BeautyType Beauty;
    public static final com.kiyo.mobile.room.avroom.widget.dialog.BeautyType Filter;
    public static final com.kiyo.mobile.room.avroom.widget.dialog.BeautyType Sticker;
    private final int value;

    private static final com.kiyo.mobile.room.avroom.widget.dialog.BeautyType[] $values() {
        new BeautyType[][3][0] = BeautyType.Sticker;
        new BeautyType[][3][1] = BeautyType.Beauty;
        new BeautyType[][3][2] = BeautyType.Filter;
        return new BeautyType[][3];
    }

    static {
        BeautyType v0 = new BeautyType("Sticker", 0, 0);
        BeautyType.Sticker = v0;
        BeautyType v0 = new BeautyType("Beauty", 1, 1);
        BeautyType.Beauty = v0;
        BeautyType v0 = new BeautyType("Filter", 2, 2);
        BeautyType.Filter = v0;
        BeautyType[] v0 = BeautyType.$values();
        BeautyType.$VALUES = v0;
        a v0 = b.a(v0);
        BeautyType.$ENTRIES = v0;
    }

    // Signature: (I)V
    private BeautyType(String p0, int p1, int p2) {
        super(p0, p1);
        this.value = p2;
    }

    // Signature: ()Lkotlin/enums/a;
    public static kotlin.enums.a getEntries() {
        return BeautyType.$ENTRIES;
    }

    public static com.kiyo.mobile.room.avroom.widget.dialog.BeautyType valueOf(String p0) {
        Enum p0 = Enum.valueOf(BeautyType.class, p0);
        return ((BeautyType) p0);
    }

    public static com.kiyo.mobile.room.avroom.widget.dialog.BeautyType[] values() {
        Object v0 = BeautyType.$VALUES.clone();
        return ((BeautyType[]) v0);
    }

    public final int getValue() {
        return this.value;
    }

}