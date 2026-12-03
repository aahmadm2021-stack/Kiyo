package com.kiyo.mobile.room.avroom.widget.multi;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiContributeAdapter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;

// Source file: SourceFile
public final class MultiContributeView extends androidx.recyclerview.widget.RecyclerView implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    static final kotlin.reflect.j[] c;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final kotlin.f b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MultiContributeView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/multi/MultiContributeViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        MultiContributeView.c = new j[][1];
    }

    public MultiContributeView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MultiContributeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        MultiContributeView$multiContributeAdapter$2 p1 = new MultiContributeView$multiContributeAdapter$2(this);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.b = p1;
        LinearLayoutManager p1 = new LinearLayoutManager(p0, 0, 1);
        boolean v1 = f.a(p0);
        p1.setStackFromEnd(v1);
        this.setLayoutManager(p1);
        RecyclerView$ItemAnimator p1 = this.getItemAnimator();
        if ((p1 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        MultiContributeAdapter p1 = this.getMultiContributeAdapter();
        this.setAdapter(p1);
        this.setHasFixedSize(1);
        MultiContributeView$a p1 = new MultiContributeView$a(this, p0);
        this.addItemDecoration(p1);
    }

    public MultiContributeView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final com.kiyo.mobile.room.avroom.adapter.multi.MultiContributeAdapter a(com.kiyo.mobile.room.avroom.widget.multi.MultiContributeView p0) {
        MultiContributeAdapter p0 = p0.getMultiContributeAdapter();
        return p0;
    }

    public static void c(com.kiyo.mobile.room.avroom.widget.multi.MultiContributeView p0, java.util.List p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.setupMultiContributeView(0);
    }

    private final com.kiyo.mobile.room.avroom.adapter.multi.MultiContributeAdapter getMultiContributeAdapter() {
        Object v0 = this.b.getValue();
        return ((MultiContributeAdapter) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.multi.a get_delegate() {
        Object v0 = this.a.a(this, MultiContributeView.c[0]);
        return ((a) v0);
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.multi.a p0) {
        this.a.b(this, MultiContributeView.c[0], p0);
    }

    public final void b(com.kiyo.mobile.room.avroom.widget.multi.a p0) {
        this.set_delegate(p0);
    }

    protected void onDetachedFromWindow() {
        MultiContributeAdapter v0 = this.getMultiContributeAdapter();
        v0.setOnItemClickListener(0);
        MultiContributeAdapter v0 = this.getMultiContributeAdapter();
        v0.setNewData(0);
        this.onDetachedFromWindow();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        MultiContributeAdapter p0 = this.getMultiContributeAdapter();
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
                        a p1 = this.get_delegate();
                        if (p1 != 0) {
                            p1.a(((ContributeInfo) p0));
                        }
                    }
                }
            }
        }
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/pk/ContributeInfo;>;)V
    public final void setupMultiContributeView(java.util.List p0) {
        if (p0 != 0) {
            boolean v1 = ((Collection) p0).isEmpty();
            if ((v1 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                s.C(0);
                MultiContributeAdapter v1 = this.getMultiContributeAdapter();
                v1.setNewData(0);
                this.setVisibility(0);
            } else {
            }
            if (0 == 0) {
                MultiContributeAdapter p0 = this.getMultiContributeAdapter();
                p0.setNewData(0);
                this.setVisibility(8);
            }
        }
    }

    // === Inner / Anonymous Class: MultiContributeView$a ===
    // Source file: SourceFile
    public final class MultiContributeView$a extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
        final com.kiyo.mobile.room.avroom.widget.multi.MultiContributeView a;
        final android.content.Context b;

        MultiContributeView$a(com.kiyo.mobile.room.avroom.widget.multi.MultiContributeView p0, android.content.Context p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void getItemOffsets(android.graphics.Rect p0, android.view.View p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$State p3) {
            t.f(p0, "outRect");
            t.f(p1, "view");
            t.f(p2, "parent");
            t.f(p3, "state");
            this.getItemOffsets(p0, p1, p2, p3);
            int p3 = p2.getChildLayoutPosition(p1);
            int v0 = this.a.getChildCount();
            StringBuilder v1 = new StringBuilder();
            v1.append("childLayoutPosition : ");
            v1.append(p3);
            v1.append(" ; childCount : ");
            v1.append(v0);
            String p3 = v1.toString();
            LogUtil.d("MultiContributeView", p3);
            int p1 = p2.getChildAdapterPosition(p1);
            MultiContributeAdapter p2 = MultiContributeView.a(this.a);
            List p2 = p2.getData();
            int p2 = p2.size();
            if (p1 != (p2 + -1)) {
                int p1 = DisplayUtils.dip2px(this.b, -1069547520);
                p0.left = p1;
            }
        }

    }
}
