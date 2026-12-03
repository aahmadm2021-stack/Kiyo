package com.kiyo.mobile.room.gift.adapter;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.view.View;
import android.view.animation.CycleInterpolator;
import androidx.databinding.ViewDataBinding;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class g extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a;
    private final com.tongdaxing.erban.libcommon.widget.image.RecycledImageView b;
    private final androidx.appcompat.widget.AppCompatTextView c;
    private final androidx.appcompat.widget.AppCompatTextView d;
    private final androidx.appcompat.widget.AppCompatTextView e;
    private final android.widget.LinearLayout f;
    private final com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView g;
    private android.animation.Animator h;

    public g(com.tongdaxing.erban.databinding.ListItemGiftBinding p0) {
        t.f(p0, "_binding");
        View v0 = p0.getRoot();
        super(v0);
        t.e(p0.ivGiftImage, "ivGiftImage");
        this.a = p0.ivGiftImage;
        t.e(p0.giftImageSelected, "giftImageSelected");
        this.b = p0.giftImageSelected;
        t.e(p0.tvGiftName, "tvGiftName");
        this.c = p0.tvGiftName;
        t.e(p0.tvGiftGold, "tvGiftGold");
        this.d = p0.tvGiftGold;
        t.e(p0.tvFreeGiftCount, "tvFreeGiftCount");
        this.e = p0.tvFreeGiftCount;
        t.e(p0.llGiftTags, "llGiftTags");
        this.f = p0.llGiftTags;
        t.e(p0.dtCustom, "dtCustom");
        this.g = p0.dtCustom;
    }

    private final void b(android.animation.Animator p0) {
        this.h = p0;
    }

    private final android.animation.Animator c() {
        return this.h;
    }

    public final com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView d() {
        return this.g;
    }

    public final com.tongdaxing.erban.libcommon.widget.image.RecycledImageView e() {
        return this.b;
    }

    public final com.tongdaxing.erban.libcommon.widget.image.RecycledImageView f() {
        return this.a;
    }

    public final android.widget.LinearLayout g() {
        return this.f;
    }

    public final androidx.appcompat.widget.AppCompatTextView h() {
        return this.e;
    }

    public final androidx.appcompat.widget.AppCompatTextView i() {
        return this.d;
    }

    public final androidx.appcompat.widget.AppCompatTextView j() {
        return this.c;
    }

    public final void k(android.content.Context p0, boolean p1) {
        t.f(p0, "context");
        if (p1 != 0) {
            LogUtil.d("GiftPagerListItemAnim", "load anim");
            Animator p1 = this.c();
            if (p1 == 0) {
                Animator p0 = AnimatorInflater.loadAnimator(p0, R.animator.anim_gift_select);
                CycleInterpolator p1 = new CycleInterpolator(1065353216);
                p0.setInterpolator(p1);
                p0.setTarget(this.a);
                p0.start();
                this.b(p0);
            } else {
                boolean p0 = this.a.isRunning();
                if (p0 == 0) {
                    this.a.setTarget(this.a);
                    this.a.start();
                    Animator p0 = this.c();
                    if (p0 == 0) {
                        return;
                    }
                    LogUtil.d(1065353216, "clear anim");
                    p0.removeAllListeners();
                    p0.setTarget(0);
                    p0.cancel();
                }
            }
        }
    }

    public final void l() {
        Animator v0 = this.c();
        if (v0 == 0) {
            return;
        }
        v0.removeAllListeners();
        v0.setTarget(0);
        v0.cancel();
        this.b(0);
    }

}