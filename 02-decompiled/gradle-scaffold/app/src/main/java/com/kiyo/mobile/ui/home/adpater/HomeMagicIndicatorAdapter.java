package com.kiyo.mobile.ui.home.adpater;

import android.graphics.Typeface;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import c8.a;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import e8.a;
import h8.c;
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
public final class HomeMagicIndicatorAdapter extends e8.a {
    static final kotlin.reflect.j[] h;
    private final java.util.List b;
    private int c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private final int e;
    private final int f;
    private final kotlin.f g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(HomeMagicIndicatorAdapter.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/adpater/HomeMagicIndicatorAdapterDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        HomeMagicIndicatorAdapter.h = new j[][1];
    }

    public HomeMagicIndicatorAdapter(android.content.Context p0, java.util.List p1) {
        t.f(p0, "context");
        t.f(p1, "titleList");
        super();
        this.b = p1;
        this.c = 1;
        n p1 = new n();
        this.d = p1;
        int p1 = a.getColor(p0, R.color.color_FF998A71);
        this.e = p1;
        int p0 = a.getColor(p0, R.color.color_FF333333);
        this.f = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, HomeMagicIndicatorAdapter$commonPagerTitleViewSparseArray$2.INSTANCE);
        this.g = p0;
    }

    public static void h(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0, int p1, com.tongdaxing.xchat_core.bean.home.TabInfo p2, android.view.View p3) {
        HomeMagicIndicatorAdapter.n(p0, p1, p2, p3);
    }

    public static final int i(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0) {
        return p0.e;
    }

    public static final int j(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0) {
        return p0.f;
    }

    public static final void k(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0, int p1) {
        p0.c = p1;
    }

    public static final void l(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0, com.tongdaxing.xchat_core.bean.home.TabInfo p1, androidx.appcompat.widget.AppCompatImageView p2, int p3) {
        p0.q(p1, p2, p3);
    }

    private final android.util.SparseArray m() {
        Object v0 = this.g.getValue();
        return ((SparseArray) v0);
    }

    private static final void n(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0, int p1, com.tongdaxing.xchat_core.bean.home.TabInfo p2, android.view.View p3) {
        t.f(p0, "this$0");
        t.f(p2, "$tabInfo");
        if (p0.c == p1) {
            int p3 = p2.getId();
            if (p3 == -1) {
                f p3 = p0.o();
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
                f p2 = p0.o();
                if (p2 != 0) {
                    p2.c(p1);
                }
            }
            p0.c = p1;
        }
    }

    private final void q(com.tongdaxing.xchat_core.bean.home.TabInfo p0, androidx.appcompat.widget.AppCompatImageView p1, int p2) {
        int p0 = p0.getId();
        if (p0 == -1) {
            c.n(p1);
            p1.setImageResource(p2);
        } else {
            c.j(p1);
            p1.setImageResource(0);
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
        StringBuilder v1 = new StringBuilder();
        v1.append("getTitleView -- index : ");
        v1.append(p1);
        v1.append(" ; title : ");
        v1.append(((TabInfo) v0));
        String v1 = v1.toString();
        LogUtil.d("HomeIndicatorAdapter", v1);
        c v7 = new c(p0);
        v7.setContentView(R.layout.home_magic_indicator_item);
        View p0 = v7.findViewById(R.id.tv_name_ind);
        View v3 = v7.findViewById(R.id.view_ind);
        String p0 = ((TabInfo) v0).getName();
        ((AppCompatTextView) p0).setText(p0);
        View p0 = v7.findViewById(R.id.iv_arrow);
        new HomeMagicIndicatorAdapter$a().<init>(((AppCompatTextView) p0), v3, this, ((TabInfo) v0), ((AppCompatImageView) p0));
        v7.setOnPagerTitleChangeListener(new HomeMagicIndicatorAdapter$a());
        View p0 = v7.findViewById(R.id.indicator_bg_ll);
        e v1 = new e(this, p1, ((TabInfo) v0));
        p0.setOnClickListener(v1);
        SparseArray p0 = this.m();
        int p1 = ((TabInfo) v0).getId();
        p0.put(p1, v7);
        return v7;
    }

    public final com.kiyo.mobile.ui.home.adpater.f o() {
        Object v0 = this.d.a(this, HomeMagicIndicatorAdapter.h[0]);
        return ((f) v0);
    }

    public final void p(android.content.Context p0, com.tongdaxing.xchat_core.bean.home.CountryInfo p1) {
        t.f(p1, "countryInfo");
        if (((Collection) this.b) != 0) {
            boolean v0 = ((Collection) this.b).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                int v0 = this.b.size();
                if (v0 < 3) {
                } else {
                    if (p0 == 0) {
                        return;
                    }
                    Object v0 = this.b.get(2);
                    int v1 = ((TabInfo) v0).getId();
                    if (v1 == -1) {
                        String p0 = p1.getCountryNameStr(p0);
                        ((TabInfo) v0).setName(p0);
                        SparseArray p0 = this.m();
                        int p1 = ((TabInfo) v0).getId();
                        Object p0 = p0.get(p1);
                        if (((c) p0) == 0) {
                            return;
                        }
                        View p0 = ((c) p0).findViewById(R.id.tv_name_ind);
                        String p1 = ((TabInfo) v0).getName();
                        ((AppCompatTextView) p0).setText(p1);
                    }
                }
            }
        }
    }

    public final void r(com.kiyo.mobile.ui.home.adpater.f p0) {
        this.d.b(this, HomeMagicIndicatorAdapter.h[0], p0);
    }

    // === Inner / Anonymous Class: HomeMagicIndicatorAdapter$a ===
    // Source file: SourceFile
    public final class HomeMagicIndicatorAdapter$a implements h8.c$b {
        final androidx.appcompat.widget.AppCompatTextView a;
        final android.view.View b;
        final com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter c;
        final com.tongdaxing.xchat_core.bean.home.TabInfo d;
        final androidx.appcompat.widget.AppCompatImageView e;

        HomeMagicIndicatorAdapter$a(androidx.appcompat.widget.AppCompatTextView p0, android.view.View p1, com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p2, com.tongdaxing.xchat_core.bean.home.TabInfo p3, androidx.appcompat.widget.AppCompatImageView p4) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            this.e = p4;
            super();
        }

        public void a(int p0, int p1) {
            Typeface p1 = Typeface.defaultFromStyle(0);
            this.a.setTypeface(p1);
            this.a.setTextSize(1, 1099956224);
            c.j(this.b);
            t.e(this.e, "$arrowIndicator");
            HomeMagicIndicatorAdapter.l(this.c, this.d, this.e, R.mipmap.ic_home_magic_indicator_arrow_normal);
        }

        public void b(int p0, int p1, float p2, boolean p3) {
            int p0 = HomeMagicIndicatorAdapter.j(this.c);
            int p1 = HomeMagicIndicatorAdapter.j(this.c);
            int p0 = a.a(p2, p0, p1);
            this.a.setTextColor(p0);
        }

        public void c(int p0, int p1) {
            Typeface v1 = Typeface.defaultFromStyle(1);
            this.a.setTypeface(v1);
            this.a.setTextSize(1, 1103101952);
            c.n(this.b);
            t.e(this.e, "$arrowIndicator");
            HomeMagicIndicatorAdapter.l(this.c, this.d, this.e, R.mipmap.ic_home_magic_indicator_arrow_select);
            HomeMagicIndicatorAdapter.k(this.c, p0);
        }

        public void d(int p0, int p1, float p2, boolean p3) {
            int p0 = HomeMagicIndicatorAdapter.i(this.c);
            int p1 = HomeMagicIndicatorAdapter.i(this.c);
            int p0 = a.a(p2, p0, p1);
            this.a.setTextColor(p0);
        }

    }
}
