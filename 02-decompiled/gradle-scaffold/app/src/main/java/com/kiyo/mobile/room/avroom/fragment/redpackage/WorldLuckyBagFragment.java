package com.kiyo.mobile.room.avroom.fragment.redpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.IRedPackageView;
import com.kiyo.mobile.presenter.redpackage.RedPackagePresenter;
import com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment;
import com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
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
import kotlin.text.q;
import of.h;

@lf.b(RedPackagePresenter.class)
public final class WorldLuckyBagFragment extends BaseMvpFragment<IRedPackageView, RedPackagePresenter> implements IRedPackageView {
    private LuckyBagTypeView a;
    private UserInfo b;
    private AppCompatImageView c;
    private MarqueeTextView d;
    private AppCompatTextView e;
    private AppCompatTextView f;
    private final v g = new v();
    static final /* synthetic */ j[] i = {u.f(new MutablePropertyReference1Impl(WorldLuckyBagFragment.class, "_worldDelegate", "get_worldDelegate()Lcom/kiyo/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final WorldLuckyBagFragment a() {
            return new WorldLuckyBagFragment();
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
            UserInfo userInfo = WorldLuckyBagFragment.this.b;
            if (userInfo != null) {
                WorldLuckyBagFragment worldLuckyBagFragment = WorldLuckyBagFragment.this;
                String nick = userInfo.getNick();
                r.g(nick, "getNick(...)");
                worldLuckyBagFragment.J5(nick, str);
            }
            AppCompatTextView appCompatTextView = WorldLuckyBagFragment.this.f;
            if (appCompatTextView != null) {
                x xVar = x.a;
                Locale locale = Locale.US;
                String string = WorldLuckyBagFragment.this.getString(R.string.tv_send_redpackage_handing_fee_tips);
                r.g(string, "getString(...)");
                String str2 = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(WorldLuckyBagFragment.this.getMvpPresenter().doCalculateHandingFee(str))}, 1));
                r.g(str2, "format(...)");
                appCompatTextView.setText(str2);
            }
        }
    }

    public static final void I5(WorldLuckyBagFragment worldLuckyBagFragment, View view) {
        LuckyBagTypeView luckyBagTypeView = worldLuckyBagFragment.a;
        String selectData = luckyBagTypeView != null ? luckyBagTypeView.getSelectData() : null;
        if (!StringUtils.isEmpty(selectData)) {
            k9.j jVarH5 = worldLuckyBagFragment.H5();
            if (jVarH5 != null) {
                jVarH5.U4(selectData);
                return;
            }
            return;
        }
        worldLuckyBagFragment.toast("Select Data Error, Please try again later !");
        k9.j jVarH6 = worldLuckyBagFragment.H5();
        if (jVarH6 != null) {
            jVarH6.U4("");
        }
    }

    public final void J5(String str, String str2) {
        String string = this.mContext.getString(R.string.room_lucky_bag_banner, new Object[]{str, str2});
        r.g(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        int iI0 = q.i0(string, str, 0, false, 6, (Object) null);
        int length = str.length() + iI0;
        if (iI0 >= 0 && length <= string.length() && iI0 < length) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.mContext.getColor(R.color.color_FFF8E71C)), iI0, length, 33);
        }
        MarqueeTextView marqueeTextView = this.d;
        if (marqueeTextView != null) {
            marqueeTextView.setText(spannableStringBuilder);
        }
    }

    public final k9.j H5() {
        return (k9.j) this.g.a(this, i[0]);
    }

    public final void K5(k9.j jVar) {
        this.g.b(this, i[0], jVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_world_lucky_bag;
    }

    public void initiate() {
        List<String> allRoomLuckyBagGolds = getMvpPresenter().getAllRoomLuckyBagGolds();
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setupLuckyBagTypeView(allRoomLuckyBagGolds);
        }
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        if (currentUserInfo != null) {
            String nick = currentUserInfo.getNick();
            r.g(nick, "getNick(...)");
            J5(nick, (String) allRoomLuckyBagGolds.get(0));
            h.i(this.c, currentUserInfo.getAvatar(), true, 100, currentUserInfo.getGender());
            MarqueeTextView marqueeTextView = this.d;
            if (marqueeTextView != null) {
                marqueeTextView.setFocusableInTouchMode(true);
            }
            MarqueeTextView marqueeTextView2 = this.d;
            if (marqueeTextView2 != null) {
                marqueeTextView2.setFocusable(true);
            }
            MarqueeTextView marqueeTextView3 = this.d;
            if (marqueeTextView3 != null) {
                marqueeTextView3.setSelected(true);
            }
        } else {
            currentUserInfo = null;
        }
        this.b = currentUserInfo;
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            x xVar = x.a;
            Locale locale = Locale.US;
            String string = getString(R.string.tv_send_redpackage_handing_fee_tips);
            r.g(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(getMvpPresenter().doCalculateHandingFee((String) allRoomLuckyBagGolds.get(0)))}, 1));
            r.g(str, "format(...)");
            appCompatTextView.setText(str);
        }
    }

    public void onFindViews() {
        this.a = this.mView.findViewById(R.id.lucky_type_coins);
        this.f = this.mView.findViewById(R.id.tv_handing_fee);
        this.c = this.mView.findViewById(R.id.user_avatar);
        this.d = this.mView.findViewById(R.id.tv_tip);
        this.e = this.mView.findViewById(R.id.tv_send);
    }

    public void onSetListener() {
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setOnItemSelectListener(new b());
        }
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: i8.b
                public final void onClick(View view) {
                    WorldLuckyBagFragment.I5(this.a, view);
                }
            });
        }
    }
}