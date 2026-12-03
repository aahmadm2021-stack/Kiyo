package com.kiyo.mobile.room.avroom.fragment.redpackage;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.RedPackagePresenter;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import q6.a;
import x6.j;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;Lcom/kiyo/mobile/presenter/redpackage/RedPackagePresenter;>;Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;
@b("Lcom/kiyo/mobile/presenter/redpackage/RedPackagePresenter;")
public final class RoomLuckyBagFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.redpackage.IRedPackageView {
    public static final com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment$a f;
    static final kotlin.reflect.j[] g;
    private com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView a;
    private com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private final com.tongdaxing.erban.libcommon.ext.n e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLuckyBagFragment.class, "_roomDelegate", "get_roomDelegate()Lcom/kiyo/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomLuckyBagFragment.g = new j[][1];
        RoomLuckyBagFragment$a v0 = new RoomLuckyBagFragment$a(0);
        RoomLuckyBagFragment.f = v0;
    }

    public RoomLuckyBagFragment() {
        super();
        n v0 = new n();
        this.e = v0;
    }

    public static void P3(com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment p0, android.view.View p1) {
        RoomLuckyBagFragment.S3(p0, p1);
    }

    public static final androidx.appcompat.widget.AppCompatTextView Q3(com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment p0) {
        return p0.d;
    }

    private static final void S3(com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.a != 0) {
            String p1 = p0.a.getSelectData();
        } else {
        }
        if (p0.b != 0) {
            String v0 = p0.b.getSelectData();
        }
        boolean v1 = StringUtils.isEmpty(0);
        if (v1 == 0) {
            boolean v1 = StringUtils.isEmpty(v0);
            if (v1 != 0) {
            } else {
                j p0 = p0.R3();
                if (p0 != 0) {
                    p0.N1(0, v0);
                }
                return;
            }
        }
        p0.toast("Select Data Error, Please try again later !");
        j p0 = p0.R3();
        if (p0 != 0) {
            p0.N1("", "");
        }
    }

    public final x6.j R3() {
        Object v0 = this.e.a(this, RoomLuckyBagFragment.g[0]);
        return ((j) v0);
    }

    public final void T3(x6.j p0) {
        this.e.b(this, RoomLuckyBagFragment.g[0], p0);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_room_lucky_bag;
    }

    public void initiate() {
        if (this.b != 0) {
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            List v1 = ((RedPackagePresenter) v1).getLuckyBagNum();
            this.b.setupLuckyBagTypeView(v1);
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        List v0 = ((RedPackagePresenter) v0).getRoomLuckyBagGolds();
        if (this.a != 0) {
            this.a.setupLuckyBagTypeView(v0);
        }
        if (this.d == 0) {
        } else {
            String v3 = this.getString(R.string.tv_send_redpackage_handing_fee_tips);
            t.e(v3, "getString(...)");
            AbstractMvpPresenter v6 = this.getMvpPresenter();
            Object v0 = v0.get(0);
            int v0 = ((RedPackagePresenter) v6).doCalculateHandingFee(((String) v0));
            Integer v0 = Integer.valueOf(v0);
            new Object[][1][0] = v0;
            Object[] v0 = Arrays.copyOf(new Object[][1], 1);
            String v0 = String.format(Locale.US, v3, v0);
            t.e(v0, "format(locale, format, *args)");
            this.d.setText(v0);
        }
    }

    public void onFindViews() {
        View v0 = this.mView.findViewById(R.id.lucky_type_coins);
        this.a = ((LuckyBagTypeView) v0);
        View v0 = this.mView.findViewById(R.id.lucky_type_quantity);
        this.b = ((LuckyBagTypeView) v0);
        View v0 = this.mView.findViewById(R.id.tv_handing_fee);
        this.d = ((AppCompatTextView) v0);
        View v0 = this.mView.findViewById(R.id.tv_send);
        this.c = ((AppCompatTextView) v0);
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
        if (this.c != 0) {
            a v1 = new a(this);
            this.c.setOnClickListener(v1);
        }
        if (this.a != 0) {
            RoomLuckyBagFragment$b v1 = new RoomLuckyBagFragment$b(this);
            this.a.setOnItemSelectListener(v1);
        }
    }

    // === Inner / Anonymous Class: RoomLuckyBagFragment$a ===
    // Source file: SourceFile
    public final class RoomLuckyBagFragment$a {
        private RoomLuckyBagFragment$a() {
            super();
        }

        public RoomLuckyBagFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment a() {
            RoomLuckyBagFragment v0 = new RoomLuckyBagFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomLuckyBagFragment$b ===
    // Source file: SourceFile
    public final class RoomLuckyBagFragment$b implements com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView$a {
        final com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment a;

        RoomLuckyBagFragment$b(com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment p0) {
            this.a = p0;
            super();
        }

        public void a(String p0) {
            t.f(p0, "value");
            AppCompatTextView v0 = RoomLuckyBagFragment.Q3(this.a);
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
