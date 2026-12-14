package com.kiyo.mobile.room.avroom.activity.redpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.redpackage.IRedPackageView;
import com.kiyo.mobile.presenter.redpackage.RedPackagePresenter;
import com.kiyo.mobile.room.avroom.adapter.packet.RoomLuckyBagRecordAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(RedPackagePresenter.class)
public final class RoomLuckyBagRecordActivity extends BaseMvpListActivity<RoomLuckyBagRecordAdapter, IRedPackageView, RedPackagePresenter> implements IRedPackageView {
    public static final a j = new a(null);
    private String h = "";
    private String i = "";

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, String str, String str2) {
            r.h(context, "context");
            Intent intent = new Intent(context, RoomLuckyBagRecordActivity.class);
            intent.putExtra("LUCKY_BAG_ID", str);
            intent.putExtra("LUCKY_BAG_TYPE", str2);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final void w2(Context context, String str, String str2) {
        j.a(context, str, str2);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        this.a.setOnItemClickListener(this);
    }

    public boolean blackStatusBar() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void d2(Intent intent) {
        String stringExtra;
        String stringExtra2;
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("LUCKY_BAG_ID")) == null) {
            stringExtra = "";
        }
        this.h = stringExtra;
        if (intent != null && (stringExtra2 = intent.getStringExtra("LUCKY_BAG_TYPE")) != null) {
            str = stringExtra2;
        }
        this.i = str;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        this.e.setRefreshing(true);
        getMvpPresenter().getRoomLuckyDetailList(this.h, this.i, B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().getRoomLuckyDetailList(this.h, this.i, B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void l1(AppToolBar appToolBar) {
        TextPaint paint;
        r.h(appToolBar, "toolbar");
        appToolBar.setLeftImgRes(R.drawable.bitmap_icon_arrow_left_white);
        TextView tvTitle = appToolBar.getTvTitle();
        if (tvTitle != null && (paint = tvTitle.getPaint()) != null) {
            paint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        appToolBar.setTitleColor(androidx.core.content.a.getColor(this, R.color.white));
        appToolBar.setBackgroundColor(androidx.core.content.a.getColor(this, R.color.color_ffc8164e));
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.lucky_bag_detail);
        r.g(string, "getString(...)");
        return string;
    }

    @Override // com.kiyo.mobile.presenter.redpackage.IRedPackageView
    public void onGetRoomLuckyDetailListResult(List list) {
        n1(list);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LuckyBagInfo luckyBagInfo;
        if (m1()) {
            return;
        }
        List data = this.a.getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (luckyBagInfo = (LuckyBagInfo) data.get(i)) == null) {
            return;
        }
        h.c(this, luckyBagInfo.getUid());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onReloadData() {
        getMvpPresenter().getRoomLuckyDetailList(this.h, this.i, B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public RoomLuckyBagRecordAdapter J1() {
        return new RoomLuckyBagRecordAdapter();
    }
}