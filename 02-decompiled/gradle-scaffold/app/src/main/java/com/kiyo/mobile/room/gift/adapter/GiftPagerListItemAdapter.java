package com.kiyo.mobile.room.gift.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.kiyo.mobile.room.gift.constants.GiftType;
import com.kiyo.mobile.room.gift.constants.a;
import com.kiyo.mobile.room.gift.pool.GiftBadgePoolManager;
import com.tongdaxing.erban.databinding.ListItemGiftBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m9.a;

// Source file: SourceFile
public final class GiftPagerListItemAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    static final kotlin.reflect.j[] f;
    private final android.content.Context a;
    private final int b;
    private java.util.List c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private final kotlin.f e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(GiftPagerListItemAdapter.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/gift/adapter/GiftPagerListItemAdapterDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        GiftPagerListItemAdapter.f = new j[][1];
    }

    public GiftPagerListItemAdapter(android.content.Context p0, int p1) {
        t.f(p0, "context");
        super();
        this.a = p0;
        this.b = p1;
        n p0 = new n();
        this.d = p0;
        GiftPagerListItemAdapter$giftTagParams$2 p0 = new GiftPagerListItemAdapter$giftTagParams$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.e = p0;
    }

    public static void e(com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView p0, boolean p1) {
        GiftPagerListItemAdapter.m(p0, p1);
    }

    public static void f(com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1, int p2, android.view.View p3) {
        GiftPagerListItemAdapter.n(p0, p1, p2, p3);
    }

    public static final android.content.Context g(com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter p0) {
        return p0.a;
    }

    private final android.widget.LinearLayout$LayoutParams h() {
        Object v0 = this.e.getValue();
        return ((LinearLayout$LayoutParams) v0);
    }

    private final com.tongdaxing.xchat_core.bean.gift.GiftInfo i(int p0) {
        boolean v0 = a.a(this.c);
        if (v0 != 0) {
            return 0;
        }
        if (this.c != 0) {
            Object p0 = this.c.get(p0);
        }
        return ((GiftInfo) p0);
    }

    private final boolean k(int p0) {
        int v1 = a.a.b();
        if (p0 == v1) {
            GiftType v0 = a.a.a();
            int v0 = v0.getValue();
            if (this.b == v0) {
            } else {
            }
            return 0;
        }
    }

    private static final void m(com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView p0, boolean p1) {
        t.f(p0, "$it");
        p0.setSelected(p1);
    }

    private static final void n(com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1, int p2, android.view.View p3) {
        t.f(p0, "this$0");
        t.f(p1, "$this_apply");
        f p0 = p0.j();
        if (p0 != 0) {
            p0.w1(p1, p2);
        }
    }

    public int getItemCount() {
        if (((Collection) this.c) != 0) {
            boolean v0 = ((Collection) this.c).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
            } else {
                if (this.c != 0) {
                    int v1 = this.c.size();
                }
            }
            return v1;
        }
    }

    public long getItemId(int p0) {
        return ((long) p0);
    }

    public final com.kiyo.mobile.room.gift.adapter.f j() {
        Object v0 = this.d.a(this, GiftPagerListItemAdapter.f[0]);
        return ((f) v0);
    }

    public void l(com.kiyo.mobile.room.gift.adapter.g p0, int p1) {
        t.f(p0, "holder");
        GiftInfo v0 = this.i(p1);
        if (v0 != 0) {
            AppCompatTextView v1 = p0.j();
            String v2 = v0.getGiftName();
            v1.setText(v2);
            AppCompatTextView v1 = p0.i();
            int v2 = v0.getGoldPrice();
            String v2 = String.valueOf(v2);
            v1.setText(v2);
            AppCompatTextView v1 = p0.h();
            int v2 = v0.getUserGiftPurseNum();
            if (v2 > 0) {
                int v5 = GiftType.Package.getValue();
                if (this.b == v5) {
                } else {
                }
                c.o(v1, 0);
                int v2 = v0.getUserGiftPurseNum();
                if (v2 > 0) {
                    int v2 = v0.getUserGiftPurseNum();
                    StringBuilder v6 = new StringBuilder();
                    v6.append("x");
                    v6.append(v2);
                    String v2 = v6.toString();
                } else {
                }
                v1.setText("");
                String v1 = v0.getGiftCustomName();
                boolean v1 = StringUtils.isNotEmpty(v1);
                MarqueeTextView v2 = p0.d();
                if (v1 != 0) {
                    String v5 = v0.getGiftCustomName();
                }
                v2.setText(v5);
                c.o(v2, v1);
                v2.setEllipsize(TextUtils$TruncateAt.MARQUEE);
                v2.setSingleLine(1);
                v2.setFocusable(v1);
                v2.setFocusableInTouchMode(v1);
                v2.setMarqueeRepeatLimit(-1);
                d v3 = new d(v2, v1);
                v2.post(v3);
                boolean v1 = this.k(p1);
                RecycledImageView v2 = p0.e();
                c.o(v2, v1);
                AppCompatTextView v2 = p0.i();
                v2.setSelected(v1);
                RecycledImageView v2 = p0.f();
                String v3 = v0.getGiftUrl();
                h.l(v2, v3);
                p0.k(this.a, v1);
                LinearLayout v1 = p0.g();
                v1.removeAllViews();
                List v1 = v0.getSubPicUrls();
                Iterator v1 = v1.iterator();
                boolean v2 = v1.hasNext();
                if (v2 != 0) {
                    Object v2 = v1.next();
                    AppCompatImageView v3 = GiftBadgePoolManager.a.a();
                    if (v3 == 0) {
                        Context v7 = p0.itemView.getContext();
                        t.e(v7, "getContext(...)");
                        new RecycledImageView().<init>(v7, 0, 0, 6, 0);
                        StringBuilder v6 = new StringBuilder();
                        v6.append("CREATE-- ");
                        v6.append(new RecycledImageView());
                        String v6 = v6.toString();
                        LogUtil.d("GiftPagerListItemAdapter", v6);
                        LinearLayout$LayoutParams v5 = this.h();
                        new RecycledImageView().setLayoutParams(v5);
                    } else {
                        LogUtil.d(v5, "RECYCLER--");
                    }
                    h.R(new RecycledImageView(), ((String) v2), 0, 2, 0);
                    LinearLayout v2 = p0.g();
                    v2.addView(new RecycledImageView());
                    // loop back -> :goto_c6
                }
                e v1 = new e(this, v0, p1);
                p0.itemView.setOnClickListener(v1);
            }
        }
    }

    public com.kiyo.mobile.room.gift.adapter.g o(android.view.ViewGroup p0, int p1) {
        t.f(p0, "parent");
        Context p1 = p0.getContext();
        LayoutInflater p1 = LayoutInflater.from(p1);
        ListItemGiftBinding p0 = ListItemGiftBinding.inflate(p1, p0, 0);
        t.e(p0, "inflate(...)");
        GiftPagerListItemAdapter$a v0 = new GiftPagerListItemAdapter$a();
        p0.llGiftTags.setOnHierarchyChangeListener(v0);
        g p1 = new g(p0);
        return p1;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        this.l(((g) p0), p1);
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p0, int p1) {
        g p0 = this.o(p0, p1);
        return p0;
    }

    public void onViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.p(((g) p0));
    }

    public void p(com.kiyo.mobile.room.gift.adapter.g p0) {
        t.f(p0, "holder");
        MarqueeTextView v0 = p0.d();
        v0.setSelected(0);
        v0.setFocusable(0);
        v0.setFocusableInTouchMode(0);
        RecycledImageView v0 = p0.f();
        v0.setImageDrawable(0);
        v0.clearAnimation();
        p0.l();
        LinearLayout p0 = p0.g();
        p0.removeAllViews();
    }

    public final void q() {
        GiftBadgePoolManager.a.b();
        this.c = 0;
    }

    public final void r(java.util.List p0) {
        if (((Collection) this.c) != 0) {
            boolean v0 = ((Collection) this.c).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.c = p0;
                if (((Collection) p0) != 0) {
                    boolean v0 = ((Collection) p0).isEmpty();
                    if (v0 != 0) {
                    } else {
                    }
                }
                if (0 != 0) {
                } else {
                    int p0 = 0.size();
                }
                this.notifyItemRangeChanged(0, p0);
                return;
            }
            if (((Collection) p0) != 0) {
                boolean v0 = ((Collection) p0).isEmpty();
                if (v0 != 0) {
                } else {
                }
            }
            if (0 != 0) {
                int p0 = this.getItemCount();
                this.notifyItemRangeRemoved(0, p0);
            } else {
                if (this.c != 0) {
                    int v0 = this.c.size();
                } else {
                }
                int v1 = p0.size();
                if (0 > v1) {
                    int v0 = this.getItemCount();
                    this.notifyItemRangeRemoved(0, v0);
                    this.c = p0;
                    this.notifyItemRangeChanged(0, v1);
                } else {
                    if (v0 == v1) {
                        this.c = p0;
                        int p0 = this.getItemCount();
                        this.notifyItemRangeChanged(0, p0);
                    } else {
                        this.c = p0;
                        this.notifyItemRangeChanged(0, v1);
                    }
                }
            }
        }
    }

    public final void s(com.kiyo.mobile.room.gift.adapter.f p0) {
        this.d.b(this, GiftPagerListItemAdapter.f[0], p0);
    }

    // === Inner / Anonymous Class: GiftPagerListItemAdapter$a ===
    // Source file: SourceFile
    public final class GiftPagerListItemAdapter$a implements android.view.ViewGroup$OnHierarchyChangeListener {
        GiftPagerListItemAdapter$a() {
            super();
        }

        public void onChildViewAdded(android.view.View p0, android.view.View p1) {
            return;
        }

        public void onChildViewRemoved(android.view.View p0, android.view.View p1) {
            if ((p1 instanceof RecycledImageView) != 0) {
            } else {
            }
            if (0 != 0) {
                GiftBadgePoolManager.a.d(0);
            }
        }

    }
}
