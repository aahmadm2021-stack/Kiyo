package com.kiyo.mobile.room.avroom.activity.redpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.redpackage.RedPackagePresenter;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.packet.RoomLuckyBagRecordAdapter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/avroom/adapter/packet/RoomLuckyBagRecordAdapter;Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;Lcom/kiyo/mobile/presenter/redpackage/RedPackagePresenter;>;Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;
@b("Lcom/kiyo/mobile/presenter/redpackage/RedPackagePresenter;")
public final class RoomLuckyBagRecordActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.presenter.redpackage.IRedPackageView {
    public static final com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity$a i;
    private com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo h;

    static {
        RoomLuckyBagRecordActivity$a v0 = new RoomLuckyBagRecordActivity$a(0);
        RoomLuckyBagRecordActivity.i = v0;
    }

    public RoomLuckyBagRecordActivity() {
        super();
    }

    public static final void f2(android.content.Context p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
        RoomLuckyBagRecordActivity.i.a(p0, p1);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        RoomLuckyBagRecordAdapter v0 = this.d2();
        return v0;
    }

    protected void H1() {
        ((RoomLuckyBagRecordAdapter) this.a).setOnItemClickListener(this);
    }

    protected void M1(android.content.Intent p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelableExtra("LUCKY_BAG_ID");
        } else {
        }
        if (0 == 0) {
            LuckyBagInfo p0 = new LuckyBagInfo();
        }
        this.h = p0;
    }

    protected void N1() {
        this.e.setRefreshing(1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (this.h == 0) {
            t.x("luckyBagInfo");
        }
        int v2 = this.w1();
        ((RedPackagePresenter) v0).getRoomLuckyDetailList(0, v2);
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (this.h == 0) {
            t.x("luckyBagInfo");
        }
        int v2 = this.w1();
        ((RedPackagePresenter) v0).getRoomLuckyDetailList(0, v2);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.lucky_bag_detail);
        t.e(v0, "getString(...)");
        return v0;
    }

    public boolean blackStatusBar() {
        return 0;
    }

    protected com.kiyo.mobile.room.avroom.adapter.packet.RoomLuckyBagRecordAdapter d2() {
        RoomLuckyBagRecordAdapter v0 = new RoomLuckyBagRecordAdapter();
        return v0;
    }

    protected void o1(com.juxiao.androidx.widget.AppToolBar p0) {
        t.f(p0, "toolbar");
        p0.setLeftImgRes(R.drawable.arrow_left_white);
        TextView v0 = p0.getTvTitle();
        if (v0 != 0) {
            TextPaint v0 = v0.getPaint();
        } else {
        }
        if (0 == 0) {
        } else {
            0.setTypeface(Typeface.DEFAULT_BOLD);
        }
        int v0 = a.getColor(this, R.color.white);
        p0.setTitleColor(v0);
        int v0 = a.getColor(this, R.color.color_ffc8164e);
        p0.setBackgroundColor(v0);
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        this.q1(p0);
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

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((RoomLuckyBagRecordAdapter) this.a).getData();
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
                if (((LuckyBagInfo) p0) != 0) {
                    long v0 = ((LuckyBagInfo) p0).getUid();
                    UserInfoActivity.l.a(this, v0, v1);
                }
            }
        }
    }

    public void onReloadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (this.h == 0) {
            t.x("luckyBagInfo");
        }
        int v2 = this.w1();
        ((RedPackagePresenter) v0).getRoomLuckyDetailList(0, v2);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: RoomLuckyBagRecordActivity$a ===
    // Source file: SourceFile
    public final class RoomLuckyBagRecordActivity$a {
        private RoomLuckyBagRecordActivity$a() {
            super();
        }

        public RoomLuckyBagRecordActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
            t.f(p0, "context");
            t.f(p1, "luckyBagInfo");
            Intent v0 = new Intent(p0, RoomLuckyBagRecordActivity.class);
            v0.putExtra("LUCKY_BAG_ID", p1);
            p0.startActivity(v0);
        }

    }
}
