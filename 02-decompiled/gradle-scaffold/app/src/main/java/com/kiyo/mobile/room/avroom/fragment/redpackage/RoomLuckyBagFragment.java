package com.kiyo.mobile.room.avroom.fragment.redpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.IRedPackageView;
import com.kiyo.mobile.presenter.redpackage.RedPackagePresenter;
import com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.reflect.j;

@lf.b(RedPackagePresenter.class)
public final class RoomLuckyBagFragment extends BaseMvpFragment<IRedPackageView, RedPackagePresenter> implements IRedPackageView {
    private LuckyBagTypeView a;
    private LuckyBagTypeView b;
    private AppCompatTextView c;
    private AppCompatTextView d;
    private final v e = new v();
    static final /* synthetic */ j[] g = {u.f(new MutablePropertyReference1Impl(RoomLuckyBagFragment.class, "_roomDelegate", "get_roomDelegate()Lcom/kiyo/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLuckyBagFragment a() {
            return new RoomLuckyBagFragment();
        }

        private a() {
        }
    }

    public static final class b implements LuckyBagTypeView.a {
        b() {
        }

        @Override // com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView.a
        public void a(String str) {
            r.h(str, "value");
            AppCompatTextView appCompatTextView = RoomLuckyBagFragment.this.d;
            if (appCompatTextView != null) {
                x xVar = x.a;
                Locale locale = Locale.US;
                String string = RoomLuckyBagFragment.this.getString(R.string.tv_send_redpackage_handing_fee_tips);
                r.g(string, "getString(...)");
                String str2 = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(RoomLuckyBagFragment.this.getMvpPresenter().doCalculateHandingFee(str))}, 1));
                r.g(str2, "format(...)");
                appCompatTextView.setText(str2);
            }
        }
    }

    public static final void G5(RoomLuckyBagFragment roomLuckyBagFragment, View view) {
        LuckyBagTypeView luckyBagTypeView = roomLuckyBagFragment.a;
        String selectData = luckyBagTypeView != null ? luckyBagTypeView.getSelectData() : null;
        LuckyBagTypeView luckyBagTypeView2 = roomLuckyBagFragment.b;
        String selectData2 = luckyBagTypeView2 != null ? luckyBagTypeView2.getSelectData() : null;
        if (!StringUtils.isEmpty(selectData) && !StringUtils.isEmpty(selectData2)) {
            k9.j jVarF5 = roomLuckyBagFragment.F5();
            if (jVarF5 != null) {
                jVarF5.l4(selectData, selectData2);
                return;
            }
            return;
        }
        roomLuckyBagFragment.toast("Select Data Error, Please try again later !");
        k9.j jVarF6 = roomLuckyBagFragment.F5();
        if (jVarF6 != null) {
            jVarF6.l4("", "");
        }
    }

    public final k9.j F5() {
        return (k9.j) this.e.a(this, g[0]);
    }

    public final void H5(k9.j jVar) {
        this.e.b(this, g[0], jVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_room_lucky_bag;
    }

    public void initiate() {
        LuckyBagTypeView luckyBagTypeView = this.b;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setupLuckyBagTypeView(getMvpPresenter().getLuckyBagNum());
        }
        List<String> roomLuckyBagGolds = getMvpPresenter().getRoomLuckyBagGolds();
        LuckyBagTypeView luckyBagTypeView2 = this.a;
        if (luckyBagTypeView2 != null) {
            luckyBagTypeView2.setupLuckyBagTypeView(roomLuckyBagGolds);
        }
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            x xVar = x.a;
            Locale locale = Locale.US;
            String string = getString(R.string.tv_send_redpackage_handing_fee_tips);
            r.g(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(getMvpPresenter().doCalculateHandingFee((String) roomLuckyBagGolds.get(0)))}, 1));
            r.g(str, "format(...)");
            appCompatTextView.setText(str);
        }
    }

    public void onFindViews() {
        this.a = this.mView.findViewById(R.id.lucky_type_coins);
        this.b = this.mView.findViewById(R.id.lucky_type_quantity);
        this.d = this.mView.findViewById(R.id.tv_handing_fee);
        this.c = this.mView.findViewById(R.id.tv_send);
    }

    public void onSetListener() {
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: i8.a
                public final void onClick(View view) {
                    RoomLuckyBagFragment.G5(this.a, view);
                }
            });
        }
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setOnItemSelectListener(new b());
        }
    }
}