package com.kiyo.mobile.room.gift.constants;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class a {
    public static final com.kiyo.mobile.room.gift.constants.a a;
    private static int b;
    private static com.kiyo.mobile.room.gift.constants.GiftType c;

    static {
        a v0 = new a();
        a.a = v0;
        int v1 = GiftType.Normal.getValue();
        a.b = v1;
        a.c = GiftType.Normal;
    }

    private a() {
        super();
    }

    public static final void c() {
        a.c = GiftType.Normal;
        int v0 = GiftType.Normal.getValue();
        a.b = v0;
    }

    public final com.kiyo.mobile.room.gift.constants.GiftType a() {
        return a.c;
    }

    public final int b() {
        return a.b;
    }

    public final void d(com.kiyo.mobile.room.gift.constants.GiftType p0) {
        t.f(p0, "<set-?>");
        a.c = p0;
    }

    public final void e(int p0) {
        a.b = p0;
    }

}