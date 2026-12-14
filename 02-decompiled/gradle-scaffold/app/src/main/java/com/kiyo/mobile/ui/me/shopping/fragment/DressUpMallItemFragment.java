package com.kiyo.mobile.ui.me.shopping.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.ThemePreViewActivity;
import com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.kiyo.mobile.ui.me.shopping.adapter.DressUpMallItemAdapter;
import com.kiyo.mobile.ui.me.shopping.dialog.DressUpPreviewEnterDialog;
import com.kiyo.mobile.ui.me.shopping.dialog.DressUpPreviewRoomChatDialog;
import com.kiyo.mobile.ui.me.shopping.dialog.DressUpPreviewUserInfoDialog;
import com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentDressUpMallBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.initial.UserClientConfigure;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.theme.IThemeCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jb.j;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import mb.d;
import vf.g;
import vh.l;

@lf.b(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: wallet, WalletActivity
 */
public final class DressUpMallItemFragment extends BaseMvpListFragment<DressUpMallItemAdapter, ob.a, DressUpPresenter> implements ob.a, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, j {
    private DressUpInfo h;
    public com.kiyo.mobile.ui.me.shopping.fragment.a i;
    static final /* synthetic */ kotlin.reflect.j[] l = {u.i(new PropertyReference1Impl(DressUpMallItemFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentDressUpMallBinding;", 0)), u.f(new MutablePropertyReference1Impl(DressUpMallItemFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/me/shopping/fragment/DressUpMallItemFragmentDelegate;", 0))};
    public static final a k = new a(null);
    private final com.hi.dhl.binding.databind.b g = new com.hi.dhl.binding.databind.b(FragmentDressUpMallBinding.class, this, (l) null, 4, (k) null);
    private final v j = new v();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final DressUpMallItemFragment a(int i, boolean z) {
            DressUpMallItemFragment dressUpMallItemFragment = new DressUpMallItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("DATA_DRESS_TYPE", i);
            bundle.putBoolean("DATA_IS_BACK_PACK", z);
            dressUpMallItemFragment.setArguments(bundle);
            return dressUpMallItemFragment;
        }

        private a() {
        }
    }

    public static final class b implements Comparator {
        public final int compare(Object obj, Object obj2) {
            return ph.a.a(Long.valueOf(((DressUpInfo) obj2).getCreateTime()), Long.valueOf(((DressUpInfo) obj).getCreateTime()));
        }
    }

    private final FragmentDressUpMallBinding d6() {
        return (FragmentDressUpMallBinding) this.g.g(this, l[0]);
    }

    public static final void h6(DressUpMallItemFragment dressUpMallItemFragment, View view) {
        DressUpInfo dressUpInfo = dressUpMallItemFragment.h;
        if (dressUpInfo != null) {
            String dressUpName = dressUpInfo.getDressUpName(dressUpMallItemFragment.f6().a());
            String strValueOf = String.valueOf(dressUpInfo.getDressUpId(dressUpMallItemFragment.f6().a()));
            GiveAwayGoodsActivity.a aVar = GiveAwayGoodsActivity.h;
            Context context = dressUpMallItemFragment.mContext;
            r.g(context, "mContext");
            int iA = dressUpMallItemFragment.f6().a();
            r.e(dressUpName);
            aVar.a(context, iA, dressUpName, strValueOf);
        }
    }

    public static final void i6(DressUpMallItemFragment dressUpMallItemFragment, View view) {
        DressUpInfo dressUpInfo = dressUpMallItemFragment.h;
        if (dressUpInfo != null) {
            dressUpMallItemFragment.t6(dressUpInfo);
        }
    }

    private final void k6(DressUpInfo dressUpInfo) {
        DressUpPreviewRoomChatDialog dressUpPreviewRoomChatDialogA = DressUpPreviewRoomChatDialog.e.a(dressUpInfo);
        dressUpPreviewRoomChatDialogA.R5(this);
        showDialogFragment((DialogFragment) dressUpPreviewRoomChatDialogA);
    }

    private final void l6(DressUpInfo dressUpInfo) {
        DressUpPreviewEnterDialog dressUpPreviewEnterDialogA = DressUpPreviewEnterDialog.f.a(dressUpInfo);
        dressUpPreviewEnterDialogA.S5(this);
        showDialogFragment((DialogFragment) dressUpPreviewEnterDialogA);
    }

    private final void m6(DressUpInfo dressUpInfo) {
        String picUrl;
        if (!UIUtils.checkActivityValid(requireActivity()) || (picUrl = dressUpInfo.getPicUrl()) == null) {
            return;
        }
        if (picUrl.length() <= 0) {
            picUrl = null;
        }
        if (picUrl != null) {
            UserInfoActivity.a aVar = UserInfoActivity.r;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            aVar.a(fragmentActivityRequireActivity, 200, CoreManager.getCore(IAuthCore.class).getCurrentUid(), 7, dressUpInfo);
        }
    }

    private final void n6(DressUpInfo dressUpInfo) {
        if (UIUtils.checkActivityValid(requireActivity())) {
            ThemePreViewActivity.a aVar = ThemePreViewActivity.i;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            aVar.a(fragmentActivityRequireActivity, 200, dressUpInfo);
        }
    }

    private final void o6(DressUpInfo dressUpInfo) {
        DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialogA = DressUpPreviewUserInfoDialog.m.a(dressUpInfo);
        dressUpPreviewUserInfoDialogA.Z5(this);
        showDialogFragment((DialogFragment) dressUpPreviewUserInfoDialogA);
    }

    private final void p6(DressUpInfo dressUpInfo) {
        if (UIUtils.checkActivityValid(requireActivity()) && dressUpInfo.hasHomeDecoration()) {
            UserInfoActivity.a aVar = UserInfoActivity.r;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            aVar.a(fragmentActivityRequireActivity, 200, CoreManager.getCore(IAuthCore.class).getCurrentUid(), 8, dressUpInfo);
        }
    }

    private final void q6(DressUpInfo dressUpInfo, boolean z) {
        if (z) {
            return;
        }
        this.h = dressUpInfo;
        AppCompatTextView appCompatTextView = d6().tvCarPrice;
        x xVar = x.a;
        Locale locale = Locale.ENGLISH;
        String string = getString(R.string.valid_period);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getEffectiveTime()}, 2));
        r.g(str, "format(...)");
        appCompatTextView.setText(str);
        d6().buy.setText(getString((dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) ? R.string.txt_renewal_fee : R.string.buy_for_myself));
    }

    private final void t6(final DressUpInfo dressUpInfo) {
        String string = getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getDressUpName(f6().a()), dressUpInfo.getEffectiveTime()});
        r.g(string, "getString(...)");
        getDialogManager().z(string, true, new g.c() { // from class: mb.a
            public final void a() {
                DressUpMallItemFragment.u6(this.a, dressUpInfo);
            }
        });
    }

    public static final void u6(DressUpMallItemFragment dressUpMallItemFragment, DressUpInfo dressUpInfo) {
        dressUpMallItemFragment.getDialogManager().D();
        dressUpMallItemFragment.getMvpPresenter().onPurseDressUp(dressUpMallItemFragment.f6().a(), dressUpInfo.getIsPurse(), dressUpInfo.getDressUpId(dressUpMallItemFragment.f6().a()));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        d6().give.setOnClickListener(new View.OnClickListener() { // from class: mb.b
            public final void onClick(View view) {
                DressUpMallItemFragment.h6(this.a, view);
            }
        });
        d6().buy.setOnClickListener(new View.OnClickListener() { // from class: mb.c
            public final void onClick(View view) {
                DressUpMallItemFragment.i6(this.a, view);
            }
        });
        ((DressUpMallItemAdapter) this.c).setOnItemClickListener(this);
        ((DressUpMallItemAdapter) this.c).setOnItemChildClickListener(this);
        com.tongdaxing.erban.libcommon.ext.b.m(d6().llBottom, !f6().b());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = f.a(this.mContext, 6.0f);
        this.b.setPadding(iA, 0, iA, 0);
    }

    @Override // ob.a
    public void S3(List list, boolean z) {
        String zipUrl;
        String themeName;
        boolean zC;
        DressUpInfo dressUpInfo;
        if (list == null) {
            F5(list);
            return;
        }
        if (f6().b()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DressUpInfo) obj).getIsPurse() != 0) {
                    arrayList.add(obj);
                }
            }
            List<DressUpInfo> listA0 = kotlin.collections.u.A0(arrayList, new b());
            Iterator it = listA0.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -2;
                    dressUpInfo = null;
                    break;
                } else {
                    int i3 = i2 + 1;
                    dressUpInfo = (DressUpInfo) it.next();
                    if (dressUpInfo.isPurchasedAndWear()) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            int iJ = ((DressUpMallItemAdapter) this.c).j();
            if (dressUpInfo == null && iJ >= 0) {
                for (DressUpInfo dressUpInfo2 : listA0) {
                    int i4 = i + 1;
                    if (dressUpInfo2.getDressUpId(f6().a()) == iJ) {
                        i2 = i;
                        dressUpInfo = dressUpInfo2;
                        break;
                    }
                    i = i4;
                }
            }
            ((DressUpMallItemAdapter) this.c).n(dressUpInfo, i2, z);
            F5(listA0);
        } else {
            F5(list);
        }
        if (f6().a() != 6 || list.size() <= 0) {
            return;
        }
        UserClientConfigure userClientConfigure = DemoCache.readUserClientConfigure();
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                zipUrl = "";
                themeName = "";
                break;
            }
            DressUpInfo dressUpInfo3 = (DressUpInfo) it2.next();
            if (dressUpInfo3.isPurchasedAndWear()) {
                zipUrl = dressUpInfo3.getZipUrl();
                r.g(zipUrl, "getZipUrl(...)");
                themeName = dressUpInfo3.getThemeName();
                r.g(themeName, "getThemeName(...)");
                break;
            }
        }
        if (userClientConfigure == null) {
            userClientConfigure = new UserClientConfigure();
            zC = true;
        } else {
            zC = r.c(userClientConfigure.getThemeZipUrl(), zipUrl);
        }
        if (zC) {
            userClientConfigure.setThemeZipUrl(zipUrl);
            DemoCache.saveUserClientConfigure(userClientConfigure);
        }
        CoreManager.getCore(IThemeCore.class).getDressThemeSkinUrl(zipUrl, themeName);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        DressUpPresenter.getDressUpData$default(getMvpPresenter(), f6().a(), false, 2, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        DressUpPresenter.getDressUpData$default(getMvpPresenter(), f6().a(), false, 2, null);
    }

    @Override // ob.a
    public void b() {
        WalletActivity.a aVar = WalletActivity.w;
        Context context = this.mContext;
        r.g(context, "mContext");
        WalletActivity.a.b(aVar, context, false, true, 2, null);
    }

    public final d e6() {
        return (d) this.j.a(this, l[1]);
    }

    public final com.kiyo.mobile.ui.me.shopping.fragment.a f6() {
        com.kiyo.mobile.ui.me.shopping.fragment.a aVar = this.i;
        if (aVar != null) {
            return aVar;
        }
        r.z("_uiModel");
        return null;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public DressUpMallItemAdapter N5() {
        return new DressUpMallItemAdapter(f6().a(), f6().b());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_dress_up_mall;
    }

    @Override // jb.j
    public void i5(DressUpInfo dressUpInfo) {
        if (dressUpInfo != null) {
            t6(dressUpInfo);
        }
    }

    public final void j6(boolean z) {
        getMvpPresenter().getDressUpData(f6().a(), z);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            s6(com.kiyo.mobile.ui.me.shopping.fragment.a.c.a(arguments.getInt("DATA_DRESS_TYPE", 0), arguments.getBoolean("DATA_IS_BACK_PACK", false)));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        if (f6().b()) {
            if (f6().a() == 6) {
                DressUpInfo dressUpInfoL = ((DressUpMallItemAdapter) this.c).l();
                if (dressUpInfoL != null) {
                    DressUpPresenter mvpPresenter = getMvpPresenter();
                    int themeId = dressUpInfoL.getThemeId();
                    String zipUrl = dressUpInfoL.getZipUrl();
                    if (zipUrl == null) {
                        zipUrl = "";
                    }
                    String themeName = dressUpInfoL.getThemeName();
                    mvpPresenter.onChangeDressUpThemeState(themeId, zipUrl, themeName != null ? themeName : "");
                } else {
                    LogUtil.d(((AbstractMvpFragment) this).TAG, "onDestroyView -- selectDressUpId : -2");
                }
            } else {
                int iM = ((DressUpMallItemAdapter) this.c).m();
                if (iM == -2) {
                    LogUtil.d(((AbstractMvpFragment) this).TAG, "onDestroyView -- selectDressUpId : " + iM);
                } else {
                    getMvpPresenter().onChangeDressUpState(f6().a(), iM);
                }
            }
        }
        super.onDestroyView();
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        DressUpInfo dressUpInfo;
        List data = ((DressUpMallItemAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (dressUpInfo = (DressUpInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.play) {
            if (numValueOf != null && numValueOf.intValue() == R.id.bt_renew) {
                t6(dressUpInfo);
                return;
            }
            return;
        }
        switch (f6().a()) {
            case 0:
                d dVarE6 = e6();
                if (dVarE6 != null) {
                    dVarE6.Z(dressUpInfo, f6().a());
                }
                break;
            case 1:
                d dVarE7 = e6();
                if (dVarE7 != null) {
                    dVarE7.Z(dressUpInfo, f6().a());
                }
                break;
            case 2:
                k6(dressUpInfo);
                break;
            case 3:
                l6(dressUpInfo);
                break;
            case 4:
                o6(dressUpInfo);
                break;
            case 5:
                d dVarE8 = e6();
                if (dVarE8 != null) {
                    dVarE8.Z(dressUpInfo, f6().a());
                }
                break;
            case 6:
                n6(dressUpInfo);
                break;
            case 7:
                m6(dressUpInfo);
                break;
            case 8:
                p6(dressUpInfo);
                break;
        }
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        DressUpInfo dressUpInfo;
        List data = ((DressUpMallItemAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (dressUpInfo = (DressUpInfo) data.get(i)) == null) {
            return;
        }
        if (f6().b()) {
            q6(dressUpInfo, false);
            ((DressUpMallItemAdapter) this.c).p(dressUpInfo, i);
            return;
        }
        this.h = dressUpInfo;
        if (((DressUpMallItemAdapter) this.c).k() == i) {
            LogUtil.d(((AbstractMvpFragment) this).TAG, "click the same item.");
            return;
        }
        q6(dressUpInfo, false);
        ((DressUpMallItemAdapter) this.c).o(dressUpInfo, i);
        d dVarE6 = e6();
        if (dVarE6 != null) {
            d dVar = (f6().a() == 0 || f6().a() == 5) ? dVarE6 : null;
            if (dVar != null) {
                dVar.Z(dressUpInfo, f6().a());
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        DressUpPresenter.getDressUpData$default(getMvpPresenter(), f6().a(), false, 2, null);
    }

    public final void r6(d dVar) {
        this.j.b(this, l[1], dVar);
    }

    public final void s6(com.kiyo.mobile.ui.me.shopping.fragment.a aVar) {
        r.h(aVar, "<set-?>");
        this.i = aVar;
    }
}