package com.kiyo.mobile.room.gift.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.blankj.utilcode.util.q;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter;
import com.kiyo.mobile.room.gift.constants.GiftType;
import com.kiyo.mobile.room.gift.constants.a;
import com.kiyo.mobile.room.gift.widget.PageIndicatorView;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;
import com.tongdaxing.erban.databinding.FragmentRoomGiftListBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.h;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import m9.a;

// Source file: SourceFile
public final class GiftRvPagerFragment extends androidx.fragment.app.Fragment implements com.kiyo.mobile.room.gift.adapter.f {
    public static final com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment$a i;
    private final kotlin.f a;
    private com.tongdaxing.xchat_core.bean.gift.GiftInfo b;
    private java.util.List c;
    private boolean d;
    private com.tongdaxing.erban.databinding.FragmentRoomGiftListBinding e;
    private androidx.recyclerview.widget.RecyclerView$RecycledViewPool f;
    private com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter g;
    private final kotlin.f h;

    static {
        GiftRvPagerFragment$a v0 = new GiftRvPagerFragment$a(0);
        GiftRvPagerFragment.i = v0;
    }

    public GiftRvPagerFragment() {
        super();
        GiftRvPagerFragment$giftTypeInt$2 v0 = new GiftRvPagerFragment$giftTypeInt$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.a = v0;
        this.d = 1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, GiftRvPagerFragment$_coreImpl$2.INSTANCE);
        this.h = v0;
    }

    public static final com.tongdaxing.erban.databinding.FragmentRoomGiftListBinding N3(com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment p0) {
        return p0.e;
    }

    private final int Q3() {
        Object v0 = this.a.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final com.tongdaxing.xchat_core.bean.gift.IGiftCore S3() {
        Object v0 = this.h.getValue();
        return ((IGiftCore) v0);
    }

    public static void V3(com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment p0, boolean p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.U3(0);
    }

    public final void O3(androidx.recyclerview.widget.RecyclerView$RecycledViewPool p0) {
        this.f = p0;
    }

    public final int P3() {
        int v0 = this.Q3();
        return v0;
    }

    public final com.tongdaxing.xchat_core.bean.gift.GiftInfo R3() {
        return this.b;
    }

    public final void T3(boolean p0, boolean p1) {
        if (this.c != 0) {
            boolean v1 = ((Collection) this.c).isEmpty();
            if ((v1 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                if (this.g != 0) {
                    int v4 = 0.size();
                    this.g.notifyItemRangeChanged(0, v4);
                }
                if (p1 != 0) {
                    int p1 = a.a.b();
                    Object p1 = 0.get(p1);
                    this.b = ((GiftInfo) p1);
                } else {
                    this.b = 0;
                }
                if (p0 != 0) {
                    Object p0 = 0.get(0);
                    this.b = ((GiftInfo) p0);
                    if (this.e == 0) {
                        t.x("_binding");
                    }
                    0.pivGiftPageIndicator.setSelectedPage(0);
                    if (this.e == 0) {
                        t.x("_binding");
                    } else {
                    }
                    RecyclerView$LayoutManager p0 = this.e.recyclerView.getLayoutManager();
                    if (p0 != 0) {
                        p0.scrollToPosition(0);
                    }
                }
            }
        }
    }

    public final void U3(boolean p0) {
        if (this.c != 0) {
            h.a(this.c);
        }
        int v0 = this.P3();
        Integer v0 = Integer.valueOf(v0);
        new Object[][1][0] = v0;
        q.j(new Object[][1]);
        int v0 = this.P3();
        int v1 = GiftType.Normal.getValue();
        if (v0 == v1) {
            IGiftCore v0 = this.S3();
            List v0 = v0.getGiftInfosByType2And4();
            this.c = v0;
        } else {
            int v1 = GiftType.Lucky.getValue();
            if (v0 == v1) {
                IGiftCore v0 = this.S3();
                List v0 = v0.getGiftInfosByType(6);
                this.c = v0;
            } else {
                int v1 = GiftType.Sticker.getValue();
                if (v0 == v1) {
                    IGiftCore v0 = this.S3();
                    List v0 = v0.getGiftInfosByType(12);
                    this.c = v0;
                } else {
                    int v1 = GiftType.Vip.getValue();
                    if (v0 == v1) {
                        IGiftCore v0 = this.S3();
                        List v0 = v0.getGiftInfosByType(10);
                        this.c = v0;
                    } else {
                        int v1 = GiftType.Custom.getValue();
                        if (v0 == v1) {
                            IGiftCore v0 = this.S3();
                            List v0 = v0.getGiftInfosByType(9);
                            this.c = v0;
                        } else {
                            int v1 = GiftType.CP.getValue();
                            if (v0 == v1) {
                                IGiftCore v0 = this.S3();
                                List v0 = v0.getGiftInfosByType(13);
                                this.c = v0;
                            } else {
                                int v1 = GiftType.Country.getValue();
                                if (v0 == v1) {
                                IGiftCore v0 = this.S3();
                                List v0 = v0.getGiftInfosByType(11);
                                this.c = v0;
                                } else {
                                int v1 = GiftType.Package.getValue();
                                if (v0 == v1) {
                                IGiftCore v0 = this.S3();
                                List v0 = v0.getPackageGiftList();
                                this.c = v0;
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
        boolean v0 = a.b(this.c);
        if (v0 != 0) {
            if (this.e == 0) {
                t.x("_binding");
            }
            c.n(0.pivGiftPageIndicator);
            if (this.e == 0) {
                t.x("_binding");
            }
            c.n(0.recyclerView);
            if (this.e == 0) {
                t.x("_binding");
            }
            c.i(0.tvGiftEmpty);
            if (this.g != 0) {
                this.g.r(this.c);
            }
            if (this.e == 0) {
                t.x("_binding");
            }
            t.c(this.c);
            int v4 = this.c.size();
            double v4 = Math.ceil((((double) v4) / ((double) 8)), v5);
            0.pivGiftPageIndicator.a(((int) v4));
            if (p0 != 0) {
                if (this.e == 0) {
                    t.x("_binding");
                }
                0.pivGiftPageIndicator.setSelectedPage(0);
                if (this.e == 0) {
                    t.x("_binding");
                } else {
                }
                RecyclerView$LayoutManager p0 = this.e.recyclerView.getLayoutManager();
                if (p0 != 0) {
                    p0.scrollToPosition(0);
                    if (this.c != 0) {
                        Object p0 = this.c.get(0);
                    }
                    this.b = ((GiftInfo) p0);
                    if (this.e == 0) {
                        t.x("_binding");
                    }
                    c.n(((GiftInfo) p0).tvGiftEmpty);
                    if (this.e == 0) {
                        t.x("_binding");
                    }
                    c.i(((GiftInfo) p0).pivGiftPageIndicator);
                    if (this.e == 0) {
                        t.x("_binding");
                    }
                    c.i(((GiftInfo) p0).recyclerView);
                    if (this.g != 0) {
                        this.g.r(this.c);
                    }
                    if (this.e == 0) {
                        t.x("_binding");
                    }
                    ((GiftInfo) p0).pivGiftPageIndicator.a(0);
                    if (this.e == 0) {
                        t.x("_binding");
                    } else {
                    }
                    this.e.pivGiftPageIndicator.removeAllViews();
                    if (this.c != 0) {
                        h.a(this.c);
                    }
                }
            }
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        ViewDataBinding p0 = g.h(p0, R.layout.fragment_room_gift_list, p1, 0);
        t.e(p0, "inflate(...)");
        this.e = ((FragmentRoomGiftListBinding) p0);
        if (((FragmentRoomGiftListBinding) p0) == 0) {
            t.x("_binding");
        }
        View p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void onDestroyView() {
        int v0 = this.Q3();
        String v1 = GiftRvPagerFragment.class.getName();
        StringBuilder v2 = new StringBuilder();
        v2.append("giftTypeInt : ");
        v2.append(v0);
        v2.append(" ; onDestroyView : ");
        v2.append(v1);
        String v0 = v2.toString();
        LogUtil.d("GiftRvPagerFragment--", v0);
        if (this.e != 0) {
            if (this.e == 0) {
                t.x("_binding");
            }
            0.pivGiftPageIndicator.removeAllViews();
            if (this.e == 0) {
                t.x("_binding");
            }
            0.recyclerView.setAdapter(0);
        }
        if (this.g != 0) {
            this.g.q();
        }
        this.g = 0;
        if (this.c != 0) {
            h.a(this.c);
        }
        this.b = 0;
        if (this.f != 0) {
            this.f.clear();
        }
        this.f = 0;
        this.onDestroyView();
    }

    public void onResume() {
        this.onResume();
        if (this.d != 0) {
            this.d = 0;
            GiftRvPagerFragment.V3(this, 0, 1, 0);
        }
        int v0 = this.Q3();
        String v1 = GiftRvPagerFragment.class.getName();
        StringBuilder v2 = new StringBuilder();
        v2.append("giftTypeInt : ");
        v2.append(v0);
        v2.append(" ; onResume : ");
        v2.append(v1);
        String v0 = v2.toString();
        LogUtil.d("GiftRvPagerFragment--", v0);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        int v0 = this.Q3();
        String v1 = GiftRvPagerFragment.class.getName();
        StringBuilder v2 = new StringBuilder();
        v2.append("giftTypeInt : ");
        v2.append(v0);
        v2.append(" ; onViewCreated : ");
        v2.append(v1);
        String v0 = v2.toString();
        LogUtil.d("GiftRvPagerFragment--", v0);
        this.onViewCreated(p0, p1);
        PagerGridLayoutManager.N(1);
        PagerGridLayoutManager p1 = new PagerGridLayoutManager(2, 4);
        p1.O(1);
        Context v2 = this.requireContext();
        t.e(v2, "requireContext(...)");
        int v3 = this.P3();
        GiftPagerListItemAdapter v0 = new GiftPagerListItemAdapter(v2, v3);
        v0.s(this);
        v0.setHasStableIds(1);
        this.g = v0;
        if (this.e == 0) {
            t.x("_binding");
        }
        RecyclerView$ItemAnimator v3 = 0.recyclerView.getItemAnimator();
        if ((v3 instanceof DefaultItemAnimator) != 0) {
        }
        if (((DefaultItemAnimator) v3) == 0) {
        } else {
            ((DefaultItemAnimator) v3).setSupportsChangeAnimations(0);
        }
        0.recyclerView.setLayoutManager(p1);
        if (this.f == 0) {
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("_recycledViewPool is null : ");
        v2.append(1);
        String v2 = v2.toString();
        LogUtil.d("GiftRvPagerFragment--", v2);
        0.recyclerView.setRecycledViewPool(this.f);
        0.recyclerView.setAdapter(this.g);
        0.recyclerView.setHasFixedSize(1);
        GiftRvPagerFragment$b p0 = new GiftRvPagerFragment$b(this);
        p1.P(p0);
    }

    public void w1(com.tongdaxing.xchat_core.bean.gift.GiftInfo p0, int p1) {
        t.f(p0, "giftInfo");
        int v1 = a.a.b();
        if (p1 == v1) {
            return;
        }
        a.a.e(p1);
        this.b = p0;
        if (this.g != 0) {
            if (this.c != 0) {
                int p1 = this.c.size();
            } else {
            }
            this.g.notifyItemRangeChanged(0, 0);
        }
    }

    // === Inner / Anonymous Class: GiftRvPagerFragment$a ===
    // Source file: SourceFile
    public final class GiftRvPagerFragment$a {
        private GiftRvPagerFragment$a() {
            super();
        }

        public GiftRvPagerFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment a(com.kiyo.mobile.room.gift.constants.GiftType p0) {
            t.f(p0, "giftType");
            GiftRvPagerFragment v0 = new GiftRvPagerFragment();
            Bundle v1 = new Bundle();
            int p0 = p0.getValue();
            v1.putInt("GIFT_TYPE", p0);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: GiftRvPagerFragment$b ===
    // Source file: SourceFile
    public final class GiftRvPagerFragment$b implements com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$e {
        final com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment a;

        GiftRvPagerFragment$b(com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment p0) {
            this.a = p0;
            super();
        }

        public void a(int p0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("onPagerCountChanged --> pagerCount : ");
            v0.append(p0);
            String p0 = v0.toString();
            LogUtil.d("GiftRvPagerFragment", p0);
        }

        public void b(int p0, int p1) {
            FragmentRoomGiftListBinding v0 = GiftRvPagerFragment.N3(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.pivGiftPageIndicator.setSelectedPage(p1);
            StringBuilder v0 = new StringBuilder();
            v0.append("onPagerIndexSelected --> prePagerIndex : ");
            v0.append(p0);
            v0.append(" ; currentPagerIndex : ");
            v0.append(p1);
            String p0 = v0.toString();
            LogUtil.d("GiftRvPagerFragment", p0);
        }

    }
}
