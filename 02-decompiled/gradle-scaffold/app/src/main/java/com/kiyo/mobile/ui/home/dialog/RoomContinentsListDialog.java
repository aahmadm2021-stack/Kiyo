package com.kiyo.mobile.ui.home.dialog;

import a8.c;
import android.content.Context;
import android.view.Window;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.hi.dhl.binding.databind.b;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.home.adpater.d;
import com.kiyo.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.LayoutDialogRoomContinentsBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.ContinentsInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import d8.b;
import e9.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.v;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment<Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/ui/home/adpater/c$a;Lcom/kiyo/mobile/ui/home/dialog/f;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class RoomContinentsListDialog extends com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.kiyo.mobile.ui.home.adpater.c$a, com.kiyo.mobile.ui.home.dialog.f {
    public static final com.kiyo.mobile.ui.home.dialog.RoomContinentsListDialog$a j;
    static final kotlin.reflect.j[] k;
    private final kotlin.f f;
    private final kotlin.f g;
    private final com.tongdaxing.erban.libcommon.ext.n h;
    private final com.hi.dhl.binding.databind.b i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomContinentsListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomContinentsListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomContinentsBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        RoomContinentsListDialog.k = new j[][2];
        RoomContinentsListDialog$a v0 = new RoomContinentsListDialog$a(0);
        RoomContinentsListDialog.j = v0;
    }

    public RoomContinentsListDialog() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, RoomContinentsListDialog$tabItems$2.INSTANCE);
        this.f = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, RoomContinentsListDialog$fragments$2.INSTANCE);
        this.g = v0;
        n v0 = new n();
        this.h = v0;
        new b().<init>(LayoutDialogRoomContinentsBinding.class, this, 0, 4, 0);
        this.i = new b();
    }

    public static void c4() {
        RoomContinentsListDialog.h4();
    }

    private final java.util.List d4() {
        Object v0 = this.g.getValue();
        return ((List) v0);
    }

    private final java.util.List e4() {
        Object v0 = this.f.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.LayoutDialogRoomContinentsBinding f4() {
        ViewDataBinding v0 = this.i.f(this, RoomContinentsListDialog.k[1]);
        return ((LayoutDialogRoomContinentsBinding) v0);
    }

    private static final void h4() {
        return;
    }

    protected void S3(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
    }

    protected void V3() {
        LayoutDialogRoomContinentsBinding v0 = this.f4();
        v0.swipeRefresh.setRefreshing(1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((HomePresenter) v0).getVideoRoomContinents();
    }

    protected int W3() {
        return R.layout.layout_dialog_room_continents;
    }

    public void X0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "countryInfo");
        f v0 = this.g4();
        if (v0 != 0) {
            v0.X0(p0);
        }
        this.dismiss();
    }

    protected int X3() {
        return 80;
    }

    protected void Y3() {
        LayoutDialogRoomContinentsBinding v0 = this.f4();
        e v1 = new e();
        v0.swipeRefresh.setOnRefreshListener(v1);
    }

    protected boolean Z3() {
        return 1;
    }

    public void a(int p0) {
        LayoutDialogRoomContinentsBinding v0 = this.f4();
        v0.viewpager.setCurrentItem(p0, 1);
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
        } else {
        }
        if (0 == 0) {
        } else {
            0.dimAmount = 1050253722;
        }
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public final com.kiyo.mobile.ui.home.dialog.f g4() {
        Object v0 = this.h.a(this, RoomContinentsListDialog.k[0]);
        return ((f) v0);
    }

    public final void i4(com.kiyo.mobile.ui.home.dialog.f p0) {
        this.h.b(this, RoomContinentsListDialog.k[0], p0);
    }

    public void onDestroyView() {
        LayoutDialogRoomContinentsBinding v0 = this.f4();
        v0.viewpager.clearOnPageChangeListeners();
        LayoutDialogRoomContinentsBinding v0 = this.f4();
        v0.swipeRefresh.setRefreshing(0);
        try {
            List v0 = this.d4();
            boolean v0 = a.b(v0);
            if (v0 != 0) {
                if ((this.d instanceof FragmentActivity) != 0) {
                    Context v0 = this.getContext();
                    t.d(v0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager v0 = ((FragmentActivity) v0).getSupportFragmentManager();
                    t.e(v0, "getSupportFragmentManager(...)");
                    List v1 = this.d4();
                    Iterator v1 = v1.iterator();
                    boolean v2 = v1.hasNext();
                    if (v2 != 0) {
                        Object v2 = v1.next();
                        z v3 = v0.q();
                        z v2 = v3.r(((ContinentsDetailInfoFragment) v2));
                        v2.j();
                    }
                    // loop back -> :goto_3f
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Exception e) {
                                try {
                                e.printStackTrace();
                                }
                                List v0 = this.d4();
                                v0.clear();
                                List v0 = this.e4();
                                v0.clear();
                                this.onDestroyView();
                                return;
                                List v1 = this.d4();
                                v1.clear();
                                throw v0;
                            }
                        }
                    }
                }
            }
        }
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetHomeRoomTagListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        a.c(this, p0);
    }

    public void onGetTagVideoRoomListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void onGetVideoRoomContinentsResult(java.util.List p0) {
        List v0 = this.e4();
        v0.clear();
        List v0 = this.d4();
        v0.clear();
        LayoutDialogRoomContinentsBinding v0 = this.f4();
        v0.swipeRefresh.setRefreshing(0);
        if (p0 != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if ((v0 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                LayoutDialogRoomContinentsBinding v0 = this.f4();
                v0.swipeRefresh.setEnabled(0);
                Iterator p0 = p0.iterator();
                boolean v0 = p0.hasNext();
                if (v0 != 0) {
                    Object v2 = p0.next();
                    String v3 = ((ContinentsInfo) v2).getContinentName();
                    ArrayList v4 = ((ContinentsInfo) v2).getCountryList();
                    t.e(v4, "getCountryList(...)");
                    int v7 = s.t(v4, 10);
                    ArrayList v6 = new ArrayList(v7);
                    Iterator v4 = v4.iterator();
                    boolean v7 = v4.hasNext();
                    if (v7 != 0) {
                        Object v7 = v4.next();
                        String v8 = ((CountryInfo) v7).getCountryName();
                        String v9 = ((ContinentsInfo) v2).getContinentName();
                        boolean v8 = t.a(v8, v9);
                        if (v8 != 0) {
                            Context v3 = this.getContext();
                            String v3 = ((CountryInfo) v7).getCountryNameStr(v3);
                        }
                        v6.add(v.a);
                        // loop back -> :goto_61
                    }
                    List v4 = this.e4();
                    TabInfo v6 = new TabInfo(0, v3);
                    v4.add(v6);
                    List v1 = this.d4();
                    String v4 = ((ContinentsInfo) v2).getContinentName();
                    t.e(v4, "getContinentName(...)");
                    ArrayList v2 = ((ContinentsInfo) v2).getCountryList();
                    t.e(v2, "getCountryList(...)");
                    ContinentsDetailInfoFragment v2 = ContinentsDetailInfoFragment.k.a(v4, v2);
                    v2.n4(this);
                    v1.add(v2);
                    // loop back -> :goto_37
                }
                LayoutDialogRoomContinentsBinding p0 = this.f4();
                Context v1 = this.getContext();
                b v0 = new b(v1);
                List v2 = this.e4();
                c v1 = new c(v2);
                v1.p(this);
                v1.o(R.color.color_7c7d7f);
                v1.q(R.color.color_333333);
                v1.k(1101004800);
                v1.m(1095761920);
                v1.j(R.color.color_FFFFC839);
                v0.setAdapter(v1);
                p0.magicIndicator.setNavigator(v0);
                LayoutDialogRoomContinentsBinding p0 = this.f4();
                FragmentManager v1 = this.getChildFragmentManager();
                t.e(v1, "getChildFragmentManager(...)");
                List v2 = this.d4();
                d v0 = new d(v1, v2);
                p0.viewpager.setAdapter(v0);
                List v0 = this.e4();
                int v0 = v0.size();
                p0.viewpager.setOffscreenPageLimit(v0);
                LayoutDialogRoomContinentsBinding p0 = this.f4();
                LayoutDialogRoomContinentsBinding v0 = this.f4();
                c.a(p0.magicIndicator, v0.viewpager);
            } else {
                String p0 = this.getString(R.string.return_data_error);
                this.toast(p0);
                this.dismiss();
            }
        }
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: RoomContinentsListDialog$a ===
    // Source file: SourceFile
    public final class RoomContinentsListDialog$a {
        private RoomContinentsListDialog$a() {
            super();
        }

        public RoomContinentsListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.dialog.RoomContinentsListDialog a() {
            RoomContinentsListDialog v0 = new RoomContinentsListDialog();
            return v0;
        }

    }
}
