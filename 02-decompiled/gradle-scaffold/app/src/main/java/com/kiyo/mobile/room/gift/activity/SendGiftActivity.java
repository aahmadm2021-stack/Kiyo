package com.kiyo.mobile.room.gift.activity;

import android.os.Bundle;
import android.view.View;
import ca.m;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.gift.ISendGiftView;
import com.kiyo.mobile.presenter.gift.SendGiftPresenter;
import com.kiyo.mobile.room.avroom.other.s;
import com.kiyo.mobile.room.gift.activity.SendGiftActivity;
import com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog;
import com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivitySendGiftBinding;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import vf.g;

@b(SendGiftPresenter.class)
public final class SendGiftActivity extends BaseMvpActivity<ISendGiftView, SendGiftPresenter> implements ISendGiftView, m, s {
    public static final a d = new a(null);
    private ActivitySendGiftBinding a;
    private long b;
    private int c;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final void l1(SendGiftActivity sendGiftActivity) {
        CommonWebViewActivity.C.b(sendGiftActivity, BaseUrl.getHallFameUrl());
    }

    public static final void n1(SendGiftActivity sendGiftActivity, View view) {
        sendGiftActivity.m1();
    }

    @Override // ca.m
    public void G(GiftInfo giftInfo, List list, long j, int i, long j2, long j3, long j4, boolean z) {
        r.h(giftInfo, "giftInfo");
        SendGiftPresenter.sendGiftV3$default(getMvpPresenter(), j, giftInfo.getGiftId(), i, null, this.c, 8, null);
    }

    @Override // com.kiyo.mobile.room.avroom.other.s
    public void G0(int i) {
        ActivitySendGiftBinding activitySendGiftBinding = this.a;
        if (activitySendGiftBinding == null) {
            r.z("mBinding");
            activitySendGiftBinding = null;
        }
        activitySendGiftBinding.giftSelector.e0(i);
    }

    @Override // com.kiyo.mobile.room.avroom.other.s
    public void f2(int i) {
        ActivitySendGiftBinding activitySendGiftBinding = this.a;
        if (activitySendGiftBinding == null) {
            r.z("mBinding");
            activitySendGiftBinding = null;
        }
        activitySendGiftBinding.giftSelector.e0(0);
    }

    @Override // ca.m
    public void i3(String str) {
        r.h(str, "webUrl");
        CommonWebViewActivity.C.b(this, str);
    }

    public final void m1() {
        finish();
    }

    @Override // ca.m
    public void o2() {
        getDialogManager().x(getString(R.string.honor_gift_hint), getString(R.string.honor_gift_next), getString(R.string.cancel), true, new g.c() { // from class: w9.b
            public final void a() {
                SendGiftActivity.l1(this.a);
            }
        });
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivitySendGiftBinding activitySendGiftBindingInflate = ActivitySendGiftBinding.inflate(getLayoutInflater());
        this.a = activitySendGiftBindingInflate;
        setContentView(activitySendGiftBindingInflate.getRoot());
        this.b = getIntent().getLongExtra("TARGET_UID", 0L);
        this.c = getIntent().getIntExtra("SessionTypeEnum", 0);
        ActivitySendGiftBinding activitySendGiftBinding = this.a;
        ActivitySendGiftBinding activitySendGiftBinding2 = null;
        if (activitySendGiftBinding == null) {
            r.z("mBinding");
            activitySendGiftBinding = null;
        }
        activitySendGiftBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: w9.a
            public final void onClick(View view) {
                SendGiftActivity.n1(this.a, view);
            }
        });
        ActivitySendGiftBinding activitySendGiftBinding3 = this.a;
        if (activitySendGiftBinding3 == null) {
            r.z("mBinding");
            activitySendGiftBinding3 = null;
        }
        activitySendGiftBinding3.giftSelector.B0(this.b, "");
        ActivitySendGiftBinding activitySendGiftBinding4 = this.a;
        if (activitySendGiftBinding4 == null) {
            r.z("mBinding");
            activitySendGiftBinding4 = null;
        }
        activitySendGiftBinding4.giftSelector.N(this);
        ActivitySendGiftBinding activitySendGiftBinding5 = this.a;
        if (activitySendGiftBinding5 == null) {
            r.z("mBinding");
        } else {
            activitySendGiftBinding2 = activitySendGiftBinding5;
        }
        activitySendGiftBinding2.giftSelector.C0();
        com.kiyo.mobile.room.avroom.other.r.e.a(this, this);
    }

    @Override // com.kiyo.mobile.presenter.gift.ISendGiftView
    public void showLackOfCandyDialog() {
        showDialogFragment(LackOfCandyDialog.c.a());
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.presenter.gift.ISendGiftView
    public void showRechargeTipDialog() {
        WalletHalfScreenActivity.a.b(WalletHalfScreenActivity.r, this, false, true, 2, null);
    }

    @Override // ca.m
    public void w() {
        m1();
    }
}