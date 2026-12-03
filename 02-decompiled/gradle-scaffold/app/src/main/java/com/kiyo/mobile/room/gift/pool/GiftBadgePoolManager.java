package com.kiyo.mobile.room.gift.pool;

import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.pools.GiftTrackPools;
import com.tongdaxing.xchat_core.pools.SimplePool;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class GiftBadgePoolManager {
    public static final com.kiyo.mobile.room.gift.pool.GiftBadgePoolManager a;
    private static final kotlin.f b;

    static {
        GiftBadgePoolManager v0 = new GiftBadgePoolManager();
        GiftBadgePoolManager.a = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, GiftBadgePoolManager$_giftTrackPools$2.INSTANCE);
        GiftBadgePoolManager.b = v0;
    }

    private GiftBadgePoolManager() {
        super();
    }

    private final com.tongdaxing.xchat_core.pools.GiftTrackPools c() {
        Object v0 = GiftBadgePoolManager.b.getValue();
        return ((GiftTrackPools) v0);
    }

    public final androidx.appcompat.widget.AppCompatImageView a() {
        GiftTrackPools v0 = this.c();
        Object v0 = v0.acquire();
        return ((AppCompatImageView) v0);
    }

    public final void b() {
        GiftTrackPools v0 = this.c();
        v0.clear();
    }

    public final boolean d(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0) {
        t.f(p0, "appCompatImageView");
        GiftTrackPools v0 = this.c();
        boolean p0 = v0.release(p0);
        return p0;
    }

}