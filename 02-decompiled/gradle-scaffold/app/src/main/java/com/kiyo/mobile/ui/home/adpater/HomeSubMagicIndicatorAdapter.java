package com.kiyo.mobile.ui.home.adpater;

import android.graphics.Typeface;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import c8.a;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import e8.a;
import h8.c;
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
public final class HomeSubMagicIndicatorAdapter extends e8.a {
    static final kotlin.reflect.j[] h;
    private final java.util.List b;
    private int c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private final int e;
    private final int f;
    private final kotlin.f g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(HomeSubMagicIndicatorAdapter.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/adpater/HomeSubMagicIndicatorAdapterDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        HomeSubMagicIndicatorAdapter.h = new j[][1];
    }

    public HomeSubMagicIndicatorAdapter(android.content.Context p0, java.util.List p1) {
        t.f(p0, "context");
        t.f(p1, "titleList");
        super();
        this.b = p1;
        this.c = 1;
        n p1 = new n();
        this.d = p1;
        int p1 = a.getColor(p0, R.color.color_FF71998C);
        this.e = p1;
        int p0 = a.getColor(p0, R.color.color_FF008305);
        this.f = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, HomeSubMagicIndicatorAdapter$commonPagerTitleViewSparseArray$2.INSTANCE);
        this.g = p0;
    }

    public static void h(com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter p0, int p1, com.tongdaxing.xchat_core.bean.home.TabInfo p2, android.view.View p3) {
        HomeSubMagicIndicatorAdapter.m(p0, p1, p2, p3);
    }

    public static final int i(com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter p0) {
        return p0.e;
    }

    public static final int j(com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter p0) {
        return p0.f;
    }

    public static final void k(com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter p0, int p1) {
        p0.c = p1;
    }

    private final android.util.SparseArray l() {
        Object v0 = this.g.getValue();
        return ((SparseArray) v0);
    }

    private static final void m(com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter p0, int p1, com.tongdaxing.xchat_core.bean.home.TabInfo p2, android.view.View p3) {
        t.f(p0, "this$0");
        t.f(p2, "$tabInfo");
        if (p0.c == p1) {
            int p3 = p2.getId();
            if (p3 == -1) {
                h p3 = p0.n();
                if (p3 != 0) {
                    p3.e();
                }
                StringBuilder v4 = new StringBuilder();
                v4.append("tabInfo0 : ");
                v4.append(p2);
                v4.append(" ; index : ");
                v4.append(p1);
                v4.append(" ; currentPosition : ");
                v4.append(p0.c);
                v4.append(".");
                String p2 = v4.toString();
                LogUtil.d("HomeMagicIndicatorAdapter", p2);
            } else {
                StringBuilder v4 = new StringBuilder();
                v4.append("tabInfo1 : ");
                v4.append(p2);
                v4.append(" ; index : ");
                v4.append(p1);
                v4.append(" ; currentPosition : ");
                v4.append(p0.c);
                v4.append(".");
                String p2 = v4.toString();
                LogUtil.d("HomeMagicIndicatorAdapter", p2);
                h p2 = p0.n();
                if (p2 != 0) {
                    p2.c(p1);
                }
            }
            p0.c = p1;
        }
    }

    public int a() {
        int v0 = this.b.size();
        return v0;
    }

    public e8.c b(android.content.Context p0) {
        return 0;
    }

    public e8.d c(android.content.Context p0, int p1) {
        t.f(p0, "context");
        Object v0 = this.b.get(p1);
        c v1 = new c(p0);
        v1.setContentView(R.layout.home_sub_magic_indicator_item);
        View p0 = v1.findViewById(R.id.tv_name_ind);
        View v2 = v1.findViewById(R.id.iv_start);
        View v4 = v1.findViewById(R.id.indicator_bg_ll);
        int v5 = ((TabInfo) v0).getId();
        if (v5 == 25) {
        } else {
        }
        ((ImageView) v2).setImageResource(R.mipmap.icon_sub_tab_party_start);
        String v2 = ((TabInfo) v0).getName();
        ((AppCompatTextView) p0).setText(v2);
        HomeSubMagicIndicatorAdapter$a v2 = new HomeSubMagicIndicatorAdapter$a(v4, ((AppCompatTextView) p0), this);
        v1.setOnPagerTitleChangeListener(v2);
        View p0 = v1.findViewById(R.id.indicator_bg_ll);
        g v2 = new g(this, p1, ((TabInfo) v0));
        p0.setOnClickListener(v2);
        SparseArray p0 = this.l();
        int p1 = ((TabInfo) v0).getId();
        p0.put(p1, v1);
        return v1;
    }

    public final com.kiyo.mobile.ui.home.adpater.h n() {
        Object v0 = this.d.a(this, HomeSubMagicIndicatorAdapter.h[0]);
        return ((h) v0);
    }

    public final void o(com.kiyo.mobile.ui.home.adpater.h p0) {
        this.d.b(this, HomeSubMagicIndicatorAdapter.h[0], p0);
    }

    // === Inner / Anonymous Class: HomeSubMagicIndicatorAdapter$a ===
    // Source file: SourceFile
    public final class HomeSubMagicIndicatorAdapter$a implements h8.c$b {
        final android.view.View a;
        final androidx.appcompat.widget.AppCompatTextView b;
        final com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter c;

        HomeSubMagicIndicatorAdapter$a(android.view.View p0, androidx.appcompat.widget.AppCompatTextView p1, com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public void a(int p0, int p1) {
            this.a.setBackgroundResource(R.drawable.bg_home_sub_tab_default);
            Typeface p1 = Typeface.defaultFromStyle(0);
            this.b.setTypeface(p1);
            this.b.setTextSize(1, 1096810496);
        }

        public void b(int p0, int p1, float p2, boolean p3) {
            int p0 = HomeSubMagicIndicatorAdapter.j(this.c);
            int p1 = HomeSubMagicIndicatorAdapter.j(this.c);
            int p0 = a.a(p2, p0, p1);
            this.b.setTextColor(p0);
        }

        public void c(int p0, int p1) {
            this.a.setBackgroundResource(R.drawable.bg_home_sub_tab_select);
            Typeface v1 = Typeface.defaultFromStyle(1);
            this.b.setTypeface(v1);
            this.b.setTextSize(1, 1096810496);
            HomeSubMagicIndicatorAdapter.k(this.c, p0);
        }

        public void d(int p0, int p1, float p2, boolean p3) {
            int p0 = HomeSubMagicIndicatorAdapter.i(this.c);
            int p1 = HomeSubMagicIndicatorAdapter.i(this.c);
            int p0 = a.a(p2, p0, p1);
            this.b.setTextColor(p0);
        }

    }
}
