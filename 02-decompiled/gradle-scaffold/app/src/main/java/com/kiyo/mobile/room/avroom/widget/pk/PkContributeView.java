package com.kiyo.mobile.room.avroom.widget.pk;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import c9.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.adapter.pk.PkDetailPageContributeAdapter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class PkContributeView extends androidx.recyclerview.widget.RecyclerView implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    static final kotlin.reflect.j[] g;
    private int a;
    private boolean b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final kotlin.f d;
    private final kotlin.f e;
    private final kotlin.f f;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkContributeView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/PkContributeViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkContributeView.g = new j[][1];
    }

    public PkContributeView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkContributeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n v0 = new n();
        this.c = v0;
        f v1 = g.a(LazyThreadSafetyMode.NONE, PkContributeView$defaultPkDetailInfo$2.INSTANCE);
        this.d = v1;
        PkContributeView$defaultPkDetailEmptyList$2 v1 = new PkContributeView$defaultPkDetailEmptyList$2(this);
        f v1 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.e = v1;
        PkContributeView$pkDetailPageContributeAdapter$2 v1 = new PkContributeView$pkDetailPageContributeAdapter$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.f = v0;
        TypedArray p1 = p0.obtainStyledAttributes(p1, a.I1, p2, 0);
        t.e(p1, "obtainStyledAttributes(...)");
        int p2 = p1.getInt(0, 0);
        this.a = p2;
        if (p2 == 0) {
        } else {
        }
        LinearLayoutManager v0 = new LinearLayoutManager(p0, 0, 0);
        this.setLayoutManager(v0);
        RecyclerView$ItemAnimator p0 = this.getItemAnimator();
        if ((p0 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        PkDetailPageContributeAdapter p0 = this.getPkDetailPageContributeAdapter();
        this.setAdapter(p0);
        this.setHasFixedSize(1);
        p1.recycle();
    }

    public PkContributeView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo a(com.kiyo.mobile.room.avroom.widget.pk.PkContributeView p0) {
        ContributeInfo p0 = p0.getDefaultPkDetailInfo();
        return p0;
    }

    public static final int b(com.kiyo.mobile.room.avroom.widget.pk.PkContributeView p0) {
        return p0.a;
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/pk/ContributeInfo;>;
    private final java.util.List getDefaultPkDetailEmptyList() {
        Object v0 = this.e.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo getDefaultPkDetailInfo() {
        Object v0 = this.d.getValue();
        return ((ContributeInfo) v0);
    }

    private final com.kiyo.mobile.room.avroom.adapter.pk.PkDetailPageContributeAdapter getPkDetailPageContributeAdapter() {
        Object v0 = this.f.getValue();
        return ((PkDetailPageContributeAdapter) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.c get_delegate() {
        Object v0 = this.c.a(this, PkContributeView.g[0]);
        return ((c) v0);
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.pk.c p0) {
        this.c.b(this, PkContributeView.g[0], p0);
    }

    public final void c(com.kiyo.mobile.room.avroom.widget.pk.c p0) {
        this.set_delegate(p0);
    }

    public final void d(java.util.List p0, boolean p1, int p2) {
        if (p2 == -1) {
        } else {
        }
        this.b = 0;
        if (p1 != 0) {
            if (p0 != 0) {
                boolean p1 = ((Collection) p0).isEmpty();
                if ((p1 ^ 1) != 0) {
                } else {
                }
                if (0 != 0) {
                    LogUtil.d("PkContributeView", "");
                    int p1 = 0.size();
                    if (p1 != 1) {
                        if (p1 != 2) {
                        } else {
                            ContributeInfo p1 = this.getDefaultPkDetailInfo();
                            0.add(p1);
                            ContributeInfo p1 = this.getDefaultPkDetailInfo();
                            0.add(p1);
                            ContributeInfo p1 = this.getDefaultPkDetailInfo();
                            0.add(p1);
                            List p0 = this.getDefaultPkDetailEmptyList();
                        }
                        PkDetailPageContributeAdapter p1 = this.getPkDetailPageContributeAdapter();
                        p1.setNewData(p0);
                        PkDetailPageContributeAdapter p0 = this.getPkDetailPageContributeAdapter();
                        p0.setNewData(2);
                    }
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        PkDetailPageContributeAdapter v0 = this.getPkDetailPageContributeAdapter();
        v0.setOnItemClickListener(0);
        PkDetailPageContributeAdapter v0 = this.getPkDetailPageContributeAdapter();
        v0.setNewData(0);
        this.onDetachedFromWindow();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        PkDetailPageContributeAdapter p0 = this.getPkDetailPageContributeAdapter();
        List p0 = p0.getData();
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
                    if (((ContributeInfo) p0) != 0) {
                        c p1 = this.get_delegate();
                        if (p1 != 0) {
                            p1.d(((ContributeInfo) p0));
                        }
                    }
                }
            }
        }
    }

}