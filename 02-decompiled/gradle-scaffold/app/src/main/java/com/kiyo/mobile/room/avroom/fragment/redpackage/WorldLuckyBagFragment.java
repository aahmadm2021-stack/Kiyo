package com.kiyo.mobile.room.avroom.fragment.redpackage;

import a6.d;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.RedPackagePresenter;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import h9.h;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import q6.b;
import x6.j;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;Lcom/kiyo/mobile/presenter/redpackage/RedPackagePresenter;>;Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;
@b("Lcom/kiyo/mobile/presenter/redpackage/RedPackagePresenter;")
public final class WorldLuckyBagFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.redpackage.IRedPackageView {
    public static final com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment$a h;
    static final kotlin.reflect.j[] i;
    private com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView a;
    private com.tongdaxing.xchat_core.bean.user.UserInfo b;
    private androidx.appcompat.widget.AppCompatImageView c;
    private com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView d;
    private androidx.appcompat.widget.AppCompatTextView e;
    private androidx.appcompat.widget.AppCompatTextView f;
    private final com.tongdaxing.erban.libcommon.ext.n g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(WorldLuckyBagFragment.class, "_worldDelegate", "get_worldDelegate()Lcom/kiyo/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        WorldLuckyBagFragment.i = new j[][1];
        WorldLuckyBagFragment$a v0 = new WorldLuckyBagFragment$a(0);
        WorldLuckyBagFragment.h = v0;
    }

    public WorldLuckyBagFragment() {
        super();
        n v0 = new n();
        this.g = v0;
    }

    public static void P3(com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment p0, android.view.View p1) {
        WorldLuckyBagFragment.U3(p0, p1);
    }

    public static final androidx.appcompat.widget.AppCompatTextView Q3(com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment p0) {
        return p0.f;
    }

    public static final com.tongdaxing.xchat_core.bean.user.UserInfo R3(com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment p0) {
        return p0.b;
    }

    public static final void S3(com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment p0, String p1, String p2) {
        p0.V3(p1, p2);
    }

    private static final void U3(com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.a != 0) {
            String p1 = p0.a.getSelectData();
        } else {
        }
        boolean v0 = StringUtils.isEmpty(0);
        if (v0 != 0) {
            p0.toast("Select Data Error, Please try again later !");
            j p0 = p0.T3();
            if (p0 != 0) {
                p0.Y2("");
            }
            return;
        }
        j p0 = p0.T3();
        if (p0 != 0) {
            p0.Y2("");
        }
    }

    private final void V3(String p0, String p1) {
        if (Build$VERSION.SDK_INT >= 24) {
            if (this.d == 0) {
            } else {
                new Object[][2][0] = p0;
                new Object[][2][1] = p1;
                String p0 = this.getString(R.string.room_lucky_bag_banner, new Object[][2]);
                Spanned p0 = d.a(p0, 63);
                this.d.setText(p0);
                if (this.d == 0) {
                } else {
                    new Object[][2][0] = p0;
                    new Object[][2][1] = 63;
                    String p0 = this.getString(R.string.room_lucky_bag_banner, new Object[][2]);
                    Spanned p0 = Html.fromHtml(p0);
                    this.d.setText(p0);
                }
            }
        }
    }

    public final x6.j T3() {
        Object v0 = this.g.a(this, WorldLuckyBagFragment.i[0]);
        return ((j) v0);
    }

    public final void W3(x6.j p0) {
        this.g.b(this, WorldLuckyBagFragment.i[0], p0);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_world_lucky_bag;
    }

    public void initiate() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        List v0 = ((RedPackagePresenter) v0).getAllRoomLuckyBagGolds();
        if (this.a != 0) {
            this.a.setupLuckyBagTypeView(v0);
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        UserInfo v1 = ((RedPackagePresenter) v1).getCurrentUserInfo();
        if (v1 != 0) {
            String v4 = v1.getNick();
            t.e(v4, "getNick(...)");
            Object v5 = v0.get(0);
            this.V3(v4, ((String) v5));
            String v5 = v1.getAvatar();
            int v7 = v1.getGender();
            h.g(this.c, v5, 1, 100, v7);
            if (this.d == 0) {
            } else {
                this.d.setFocusableInTouchMode(1);
            }
            if (this.d == 0) {
            } else {
                this.d.setFocusable(1);
            }
            if (this.d == 0) {
            } else {
                this.d.setSelected(1);
            }
            this.b = 0;
            if (this.f == 0) {
            } else {
                String v5 = this.getString(R.string.tv_send_redpackage_handing_fee_tips);
                t.e(v5, "getString(...)");
                AbstractMvpPresenter v7 = this.getMvpPresenter();
                Object v0 = v0.get(0);
                int v0 = ((RedPackagePresenter) v7).doCalculateHandingFee(((String) v0));
                Integer v0 = Integer.valueOf(v0);
                new Object[][1][0] = v0;
                Object[] v0 = Arrays.copyOf(new Object[][1], 1);
                String v0 = String.format(Locale.US, v5, v0);
                t.e(v0, "format(locale, format, *args)");
                this.f.setText(v0);
            }
        }
    }

    public void onFindViews() {
        View v0 = this.mView.findViewById(R.id.lucky_type_coins);
        this.a = ((LuckyBagTypeView) v0);
        View v0 = this.mView.findViewById(R.id.tv_handing_fee);
        this.f = ((AppCompatTextView) v0);
        View v0 = this.mView.findViewById(R.id.user_avatar);
        this.c = ((AppCompatImageView) v0);
        View v0 = this.mView.findViewById(R.id.tv_tip);
        this.d = ((MarqueeTextView) v0);
        View v0 = this.mView.findViewById(R.id.tv_send);
        this.e = ((AppCompatTextView) v0);
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGrabRoomLuckyBagAlreadyReceived() {
        a.b(this);
    }

    public void onGrabRoomLuckyBagReset() {
        a.c(this);
    }

    public void onGrabRoomLuckyBagResult(int p0) {
        a.d(this, p0);
    }

    public void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        a.e(this, p0);
    }

    public void onSetListener() {
        if (this.a != 0) {
            WorldLuckyBagFragment$b v1 = new WorldLuckyBagFragment$b(this);
            this.a.setOnItemSelectListener(v1);
        }
        if (this.e != 0) {
            b v1 = new b(this);
            this.e.setOnClickListener(v1);
        }
    }

    // === Inner / Anonymous Class: WorldLuckyBagFragment$a ===
    // Source file: SourceFile
    public final class WorldLuckyBagFragment$a {
        private WorldLuckyBagFragment$a() {
            super();
        }

        public WorldLuckyBagFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment a() {
            WorldLuckyBagFragment v0 = new WorldLuckyBagFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: WorldLuckyBagFragment$b ===
    // Source file: SourceFile
    public final class WorldLuckyBagFragment$b implements com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView$a {
        final com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment a;

        WorldLuckyBagFragment$b(com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment p0) {
            this.a = p0;
            super();
        }

        public void a(String p0) {
            t.f(p0, "value");
            UserInfo v0 = WorldLuckyBagFragment.R3(this.a);
            if (v0 != 0) {
                String v0 = v0.getNick();
                t.e(v0, "getNick(...)");
                WorldLuckyBagFragment.S3(this.a, v0, p0);
            }
            AppCompatTextView v0 = WorldLuckyBagFragment.Q3(this.a);
            if (v0 == 0) {
            } else {
                String v2 = this.a.getString(R.string.tv_send_redpackage_handing_fee_tips);
                t.e(v2, "getString(...)");
                AbstractMvpPresenter v5 = this.a.getMvpPresenter();
                int p0 = ((RedPackagePresenter) v5).doCalculateHandingFee(p0);
                Integer p0 = Integer.valueOf(p0);
                new Object[][1][0] = p0;
                Object[] p0 = Arrays.copyOf(new Object[][1], 1);
                String p0 = String.format(Locale.US, v2, p0);
                t.e(p0, "format(locale, format, *args)");
                v0.setText(p0);
            }
        }

    }
}
