package com.kiyo.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.GiftWallStateAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityGiftWallStateEidtBinding;
import com.tongdaxing.xchat_core.bean.user.GiftWallInfo;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.u;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class GiftWallStateEditActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b, BaseQuickAdapter.OnItemClickListener {
    public static final a c = new a(null);
    private ActivityGiftWallStateEidtBinding a;
    private final kotlin.f b = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.a
        public final Object invoke() {
            return GiftWallStateEditActivity.s1(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final void B1(GiftWallStateEditActivity giftWallStateEditActivity, View view) {
        GiftWallStateAdapter giftWallStateAdapterW1 = giftWallStateEditActivity.w1();
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = giftWallStateEditActivity.a;
        if (activityGiftWallStateEidtBinding == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding = null;
        }
        giftWallStateAdapterW1.l(activityGiftWallStateEidtBinding.ckAllState.isChecked());
    }

    private final void C1() {
        List data = w1().getData();
        r.g(data, "getData(...)");
        final String json = JsonParser.toJson(kotlin.sequences.j.B(kotlin.sequences.j.y(kotlin.sequences.j.q(u.P(data), new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GiftWallStateEditActivity.H1((GiftWallInfo) obj));
            }
        }), new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.e
            public final Object invoke(Object obj) {
                return Integer.valueOf(GiftWallStateEditActivity.J1((GiftWallInfo) obj));
            }
        })));
        getDialogManager().z(getString(R.string.gift_wall_edit_post_tips), true, new vf.g.c() { // from class: com.kiyo.mobile.ui.me.user.activity.f
            public final void a() {
                GiftWallStateEditActivity.O1(this.a, json);
            }
        });
    }

    public static final boolean H1(GiftWallInfo giftWallInfo) {
        return giftWallInfo.isHiddenGift();
    }

    public static final int J1(GiftWallInfo giftWallInfo) {
        return giftWallInfo.getGiftId();
    }

    public static final void O1(GiftWallStateEditActivity giftWallStateEditActivity, String str) {
        giftWallStateEditActivity.getDialogManager().D();
        giftWallStateEditActivity.getMvpPresenter().i0(str);
    }

    private final void initiate() {
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.a;
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding2 = null;
        if (activityGiftWallStateEidtBinding == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding = null;
        }
        activityGiftWallStateEidtBinding.srlBaseRefresh.setEnabled(false);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding3 = this.a;
        if (activityGiftWallStateEidtBinding3 == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding3 = null;
        }
        activityGiftWallStateEidtBinding3.srlBaseRefresh.setRefreshing(true);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding4 = this.a;
        if (activityGiftWallStateEidtBinding4 == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding4 = null;
        }
        RecyclerView recyclerView = activityGiftWallStateEidtBinding4.rvBaseList;
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(this, 4, 0, false, 12, null));
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setAdapter(w1());
        recyclerView.setHasFixedSize(true);
        getMvpPresenter().h0(getMvpPresenter().getCurrentUserId(), true);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding5 = this.a;
        if (activityGiftWallStateEidtBinding5 == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding5 = null;
        }
        activityGiftWallStateEidtBinding5.toolbar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: com.kiyo.mobile.ui.me.user.activity.b
            public final void a() {
                GiftWallStateEditActivity.y1(this.a);
            }
        });
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding6 = this.a;
        if (activityGiftWallStateEidtBinding6 == null) {
            r.z("_binding");
        } else {
            activityGiftWallStateEidtBinding2 = activityGiftWallStateEidtBinding6;
        }
        activityGiftWallStateEidtBinding2.ckAllState.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.c
            public final void onClick(View view) {
                GiftWallStateEditActivity.B1(this.a, view);
            }
        });
    }

    public static final GiftWallStateAdapter s1(GiftWallStateEditActivity giftWallStateEditActivity) {
        GiftWallStateAdapter giftWallStateAdapter = new GiftWallStateAdapter();
        giftWallStateAdapter.setOnItemClickListener(giftWallStateEditActivity);
        return giftWallStateAdapter;
    }

    private final GiftWallStateAdapter w1() {
        return (GiftWallStateAdapter) this.b.getValue();
    }

    public static final void y1(GiftWallStateEditActivity giftWallStateEditActivity) {
        giftWallStateEditActivity.C1();
    }

    @Override // rb.b
    public void P1() {
        setResult(-1);
        finish();
    }

    @Override // rb.b
    public void o5(List list) {
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.a;
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding2 = null;
        if (activityGiftWallStateEidtBinding == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding = null;
        }
        activityGiftWallStateEidtBinding.srlBaseRefresh.setRefreshing(false);
        w1().setNewData(list);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding3 = this.a;
        if (activityGiftWallStateEidtBinding3 == null) {
            r.z("_binding");
        } else {
            activityGiftWallStateEidtBinding2 = activityGiftWallStateEidtBinding3;
        }
        activityGiftWallStateEidtBinding2.ckAllState.setChecked(w1().k());
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBindingInflate = ActivityGiftWallStateEidtBinding.inflate(getLayoutInflater());
        this.a = activityGiftWallStateEidtBindingInflate;
        setContentView(activityGiftWallStateEidtBindingInflate.getRoot());
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.a;
        if (activityGiftWallStateEidtBinding == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding = null;
        }
        back(activityGiftWallStateEidtBinding.toolbar);
        initiate();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        w1().m(i);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.a;
        if (activityGiftWallStateEidtBinding == null) {
            r.z("_binding");
            activityGiftWallStateEidtBinding = null;
        }
        activityGiftWallStateEidtBinding.ckAllState.setChecked(w1().k());
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}