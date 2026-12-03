package com.kiyo.mobile.ui.home.fragment.country;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.ContinentsDetailInfoAdapter;
import com.kiyo.mobile.ui.home.dialog.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import e9.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m9.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/home/adpater/ContinentsDetailInfoAdapter;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class ContinentsDetailInfoFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment$a k;
    static final kotlin.reflect.j[] l;
    private final com.tongdaxing.erban.libcommon.ext.n g;
    private java.util.ArrayList h;
    private String i;
    private String j;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(ContinentsDetailInfoFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        ContinentsDetailInfoFragment.l = new j[][1];
        ContinentsDetailInfoFragment$a v0 = new ContinentsDetailInfoFragment$a(0);
        ContinentsDetailInfoFragment.k = v0;
    }

    public ContinentsDetailInfoFragment() {
        super();
        n v0 = new n();
        this.g = v0;
        ArrayList v0 = new ArrayList();
        this.h = v0;
    }

    public boolean U3() {
        return 0;
    }

    public boolean V3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        ContinentsDetailInfoAdapter v0 = this.m4();
        return v0;
    }

    protected void Z3() {
        ((ContinentsDetailInfoAdapter) this.c).setOnItemClickListener(this);
    }

    public void a4() {
        if (this.h != 0) {
            ArrayList v1 = new ArrayList();
            Iterator v2 = this.h.iterator();
            boolean v3 = v2.hasNext();
            if (v3 != 0) {
                Object v3 = v2.next();
                boolean v4 = ((CountryInfo) v3).isHot();
                if (v4 == 0) { /* -> :cond_d */ }
                v1.add(v3);
                // loop back -> :goto_d
            }
            int v1 = v1.size();
            if (v1 < 2) {
                Object v1 = s.O(this.h, 1);
                if (((CountryInfo) v1) == 0) {
                } else {
                    ((CountryInfo) v1).setHot(1);
                }
                Object v1 = s.O(this.h, 2);
                if (((CountryInfo) v1) == 0) {
                } else {
                    ((CountryInfo) v1).setHot(1);
                }
            }
            if (this.j != 0) {
                int v1 = this.j.length();
                if (v1 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    Iterator v1 = this.h.iterator();
                    boolean v4 = v1.hasNext();
                    if (v4 != 0) {
                        Object v4 = v1.next();
                        String v6 = ((CountryInfo) v4).getCountryName();
                        boolean v6 = t.a(v6, this.j);
                        if (v6 == 0) { /* -> :cond_59 */ }
                    } else {
                    }
                    if (((CountryInfo) 0) != 0) {
                        String v1 = ((CountryInfo) 0).getCountryIcon();
                        if (v1 != 0) {
                            int v1 = v1.length();
                            if (v1 == 0) {
                            }
                            if ((1 ^ 1) != 0) {
                            }
                            if (((CountryInfo) 0) != 0) {
                                this.h.remove(((CountryInfo) 0));
                                this.h.add(1, ((CountryInfo) 0));
                            }
                            this.R3(this.h);
                        }
                    }
                }
            }
        }
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugGridLayoutManager().<init>(this.mContext, 3, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    protected void c4() {
        int v0 = DisplayUtils.dip2px(this.mContext, 1086324736);
        this.b.setPadding(v0, 0, v0, 0);
    }

    public final com.kiyo.mobile.ui.home.dialog.f l4() {
        Object v0 = this.g.a(this, ContinentsDetailInfoFragment.l[0]);
        return ((f) v0);
    }

    protected com.kiyo.mobile.ui.home.adpater.ContinentsDetailInfoAdapter m4() {
        if (this.j == 0) {
        }
        ContinentsDetailInfoAdapter v0 = new ContinentsDetailInfoAdapter("");
        return v0;
    }

    public final void n4(com.kiyo.mobile.ui.home.dialog.f p0) {
        this.g.b(this, ContinentsDetailInfoFragment.l[0], p0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        StringBuilder v1 = new StringBuilder();
        v1.append("last_click_home_country_");
        v1.append(this.i);
        String v0 = v1.toString();
        Object v0 = b.a(v0, "");
        t.d(v0, "null cannot be cast to non-null type kotlin.String");
        this.j = ((String) v0);
        View p0 = this.onCreateView(p0, p1, p2);
        return p0;
    }

    public void onDestroyView() {
        if (this.h != 0) {
            this.h.clear();
        }
        this.h = 0;
        this.onDestroyView();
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
        a.e(this, p0);
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            ArrayList v1 = p0.getParcelableArrayList("COUNTRY_LIST");
        } else {
        }
        if (0 != 0) {
            if (this.h != 0) {
                this.h.addAll(0);
            }
        }
        if (p0 != 0) {
            String v0 = p0.getString("CONTINENT_NAME");
        }
        this.i = v0;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((ContinentsDetailInfoAdapter) this.c).getData();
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
                    if (((CountryInfo) p0) != 0) {
                        f p1 = this.l4();
                        if (p1 != 0) {
                            p1.X0(((CountryInfo) p0));
                        }
                        StringBuilder p2 = new StringBuilder();
                        p2.append("last_click_home_country_");
                        p2.append(this.i);
                        String p1 = p2.toString();
                        String p0 = ((CountryInfo) p0).getCountryName();
                        t.e(p0, "getCountryName(...)");
                        b.b(p1, p0);
                    }
                }
            }
        }
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: ContinentsDetailInfoFragment$a ===
    // Source file: SourceFile
    public final class ContinentsDetailInfoFragment$a {
        private ContinentsDetailInfoFragment$a() {
            super();
        }

        public ContinentsDetailInfoFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment a(String p0, java.util.ArrayList p1) {
            t.f(p0, "continentName");
            t.f(p1, "countryList");
            ContinentsDetailInfoFragment v0 = new ContinentsDetailInfoFragment();
            Bundle v1 = new Bundle();
            v1.putParcelableArrayList("COUNTRY_LIST", p1);
            v1.putString("CONTINENT_NAME", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
