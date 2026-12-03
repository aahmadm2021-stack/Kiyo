package com.kiyo.mobile.room.gift.constants;

import kotlin.enums.a;
import kotlin.enums.b;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/kiyo/mobile/room/gift/constants/GiftType;>;
public final enum GiftType {
    private static final kotlin.enums.a $ENTRIES;
    private static final com.kiyo.mobile.room.gift.constants.GiftType[] $VALUES;
    public static final com.kiyo.mobile.room.gift.constants.GiftType CP;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Country;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Custom;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Lucky;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Normal;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Package;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Sticker;
    public static final com.kiyo.mobile.room.gift.constants.GiftType Vip;
    private final int value;

    private static final com.kiyo.mobile.room.gift.constants.GiftType[] $values() {
        new GiftType[][8][0] = GiftType.Normal;
        new GiftType[][8][1] = GiftType.Lucky;
        new GiftType[][8][2] = GiftType.Sticker;
        new GiftType[][8][3] = GiftType.Vip;
        new GiftType[][8][4] = GiftType.Custom;
        new GiftType[][8][5] = GiftType.Country;
        new GiftType[][8][6] = GiftType.Package;
        new GiftType[][8][7] = GiftType.CP;
        return new GiftType[][8];
    }

    static {
        GiftType v0 = new GiftType("Normal", 0, 0);
        GiftType.Normal = v0;
        GiftType v0 = new GiftType("Lucky", 1, 1);
        GiftType.Lucky = v0;
        GiftType v0 = new GiftType("Sticker", 2, 2);
        GiftType.Sticker = v0;
        GiftType v0 = new GiftType("Vip", 3, 3);
        GiftType.Vip = v0;
        GiftType v0 = new GiftType("Custom", 4, 4);
        GiftType.Custom = v0;
        GiftType v0 = new GiftType("Country", 5, 5);
        GiftType.Country = v0;
        GiftType v0 = new GiftType("Package", 6, 6);
        GiftType.Package = v0;
        GiftType v0 = new GiftType("CP", 7, 7);
        GiftType.CP = v0;
        GiftType[] v0 = GiftType.$values();
        GiftType.$VALUES = v0;
        a v0 = b.a(v0);
        GiftType.$ENTRIES = v0;
    }

    // Signature: (I)V
    private GiftType(String p0, int p1, int p2) {
        super(p0, p1);
        this.value = p2;
    }

    // Signature: ()Lkotlin/enums/a;
    public static kotlin.enums.a getEntries() {
        return GiftType.$ENTRIES;
    }

    public static com.kiyo.mobile.room.gift.constants.GiftType valueOf(String p0) {
        Enum p0 = Enum.valueOf(GiftType.class, p0);
        return ((GiftType) p0);
    }

    public static com.kiyo.mobile.room.gift.constants.GiftType[] values() {
        Object v0 = GiftType.$VALUES.clone();
        return ((GiftType[]) v0);
    }

    public final int getValue() {
        return this.value;
    }

}