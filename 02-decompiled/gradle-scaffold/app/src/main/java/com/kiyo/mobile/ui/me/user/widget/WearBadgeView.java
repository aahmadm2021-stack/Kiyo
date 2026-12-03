package com.kiyo.mobile.ui.me.user.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.WearMedalBean;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import h9.h;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class WearBadgeView extends androidx.recyclerview.widget.RecyclerView {
    public WearBadgeView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public WearBadgeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        WearBadgeView$1 p1 = new WearBadgeView$1(p0);
        this.setLayoutManager(p1);
        WearBadgeView$2 p1 = new WearBadgeView$2();
        this.setAdapter(p1);
        WearBadgeView$a p1 = new WearBadgeView$a(p0);
        this.addItemDecoration(p1);
        this.setHasFixedSize(1);
        RecyclerView$ItemAnimator p0 = this.getItemAnimator();
        if (p0 != 0) {
            if ((p0 instanceof DefaultItemAnimator) != 0) {
            } else {
            }
            if (0 == 0) {
            } else {
                0.setSupportsChangeAnimations(0);
            }
        }
    }

    public WearBadgeView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        int v0 = this.getChildCount();
        if (0 < v0) {
            View v3 = this.getChildAt(0);
            SVGAExtKt.loadValue(((SVGAImageView) v3), 0, 0);
            // loop back -> :goto_9
        }
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/WearMedalBean;>;)V
    public final void setupGiftBadgeView(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                RecyclerView$Adapter p0 = this.getAdapter();
                t.d(p0, "null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<*, *>");
                ((BaseQuickAdapter) p0).setNewData(0);
                c.i(this);
                return;
            }
            c.n(this);
            RecyclerView$Adapter v0 = this.getAdapter();
            t.d(v0, "null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<com.tongdaxing.xchat_core.bean.user.WearMedalBean, *>");
            ((BaseQuickAdapter) v0).setNewData(((BaseQuickAdapter) p0));
        }
    }

    // === Inner / Anonymous Class: WearBadgeView$1 ===
    // Source file: SourceFile
    public final class WearBadgeView$1 extends androidx.recyclerview.widget.LinearLayoutManager {
        WearBadgeView$1(android.content.Context p0) {
            super(p0, 0, 0);
        }

        public boolean canScrollHorizontally() {
            return 0;
        }

        public boolean canScrollVertically() {
            return 0;
        }

    }

    // === Inner / Anonymous Class: WearBadgeView$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/WearMedalBean;Lcom/chad/library/adapter/base/BaseViewHolder;>;
    public final class WearBadgeView$2 extends com.chad.library.adapter.base.BaseQuickAdapter {
        WearBadgeView$2() {
            super(R.layout.item_mine_wear_badge);
        }

        public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
            this.g(p0, ((WearMedalBean) p1));
        }

        protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.WearMedalBean p1) {
            t.f(p0, "helper");
            if (p1 != 0) {
                View p0 = p0.getView(R.id.iv_medal);
                String p0 = p1.getVggUrl();
                if (p0 != 0) {
                    int p0 = p0.length();
                    if (p0 == 0) {
                    } else {
                    } else {
                    }
                    if (1 == 0) {
                        List v1 = p1.getMedalCustomize();
                        String v2 = p1.getDecryptVggUrl();
                        SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v1, v2, 1, 0, 8, 0);
                    } else {
                        String p0 = p1.getUrl();
                        h.T(((SVGAImageView) p0), p0, v1, 2, 0);
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: WearBadgeView$a ===
    // Source file: SourceFile
    public final class WearBadgeView$a extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
        private final int a;

        WearBadgeView$a(android.content.Context p0) {
            super();
            Resources p0 = p0.getResources();
            int p0 = p0.getDimensionPixelOffset(R.dimen.dp_7);
            this.a = p0;
        }

        public void getItemOffsets(android.graphics.Rect p0, android.view.View p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$State p3) {
            t.f(p0, "outRect");
            t.f(p1, "view");
            t.f(p2, "parent");
            t.f(p3, "state");
            this.getItemOffsets(p0, p1, p2, p3);
            p0.right = this.a;
        }

    }
}
