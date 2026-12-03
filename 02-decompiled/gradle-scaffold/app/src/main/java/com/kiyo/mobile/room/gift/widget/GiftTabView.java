package com.kiyo.mobile.room.gift.widget;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class GiftTabView extends androidx.recyclerview.widget.RecyclerView implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    static final kotlin.reflect.j[] c;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final com.kiyo.mobile.room.gift.widget.GiftTabAdapter b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(GiftTabView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/gift/widget/GiftTabViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        GiftTabView.c = new j[][1];
    }

    public GiftTabView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GiftTabView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        GiftTabAdapter p1 = new GiftTabAdapter();
        p1.setOnItemClickListener(this);
        this.b = p1;
        this.setHasFixedSize(1);
        RecyclerView$ItemAnimator p2 = this.getItemAnimator();
        if ((p2 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        NoBugLinearLayoutManager p2 = new NoBugLinearLayoutManager(p0, 0, 0);
        this.setLayoutManager(p2);
        this.setAdapter(p1);
    }

    public GiftTabView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void a(int p0) {
        this.b.j(p0);
    }

    public final com.kiyo.mobile.room.gift.widget.d get_delegate() {
        Object v0 = this.a.a(this, GiftTabView.c[0]);
        return ((d) v0);
    }

    protected void onDetachedFromWindow() {
        this.b.setOnItemClickListener(0);
        this.onDetachedFromWindow();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = this.b.getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((TabInfo) p0) != 0) {
                        d p1 = this.get_delegate();
                        if (p1 != 0) {
                            p1.e(((TabInfo) p0), p2);
                        }
                        this.b.j(p2);
                    }
                }
            }
        }
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/TabInfo;>;)V
    public final void setNewData(java.util.List p0) {
        t.f(p0, "tabItems");
        this.b.setNewData(p0);
    }

    public final void set_delegate(com.kiyo.mobile.room.gift.widget.d p0) {
        this.a.b(this, GiftTabView.c[0], p0);
    }

}