package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.AppToolBar$b;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.MedalWearListAdapter;
import com.kiyo.mobile.ui.me.user.fragment.MedalListFragment;
import com.kiyo.mobile.ui.me.viewmodels.MedalViewModel;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityMedalListBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.bean.user.MedalWearInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.ActivityExtKt$a;
import com.tongdaxing.xchat_core.state.UiState;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;

@lf.b(MinePresenter.class)
public final class MedalListActivity extends Hilt_MedalListActivity<ActivityMedalListBinding> implements pb.d.b {
    public static final a j = new a(null);
    private final kotlin.f e;
    private final kotlin.f f;
    private final kotlin.f g;
    private UserInfo h;
    private final List i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context, long j) {
            r.h(context, "context");
            Intent intent = new Intent(context, MedalListActivity.class);
            intent.putExtra("UID", j);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b implements vh.l {
        final /* synthetic */ BaseMvvmActivity a;

        public b(BaseMvvmActivity baseMvvmActivity) {
            this.a = baseMvvmActivity;
        }

        public final void a(UiState uiState) throws NoWhenBranchMatchedException {
            switch (n.a[uiState.getStateEvent().ordinal()]) {
                case 1:
                    BaseMvvmActivity.showLoading$default(this.a, (String) null, 1, (Object) null);
                    return;
                case 2:
                    this.a.toast(uiState.getToastStr());
                    this.a.dismissDialog();
                    return;
                case 3:
                    this.a.dismissDialog();
                    this.a.toast(uiState.getToastStr());
                    this.a.finish();
                    return;
                case 4:
                    this.a.toast(uiState.getToastStr());
                    return;
                case 5:
                    this.a.dismissDialog();
                    this.a.finish();
                    return;
                case 6:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((UiState) obj);
            return kotlin.q.a;
        }
    }

    public static final class c implements vh.l {
        public c() {
        }

        public final void a(Object obj) {
            List list = (List) obj;
            if (MedalListActivity.this.w1().getData().size() == 0) {
                MedalListActivity.this.w1().setNewData(list);
                return;
            }
            int size = MedalListActivity.this.w1().getData().size();
            for (int i = 0; i < size; i++) {
                MedalInfo medalInfo = ((MedalWearInfo) MedalListActivity.this.w1().getData().get(i)).getMedalInfo();
                int id2 = medalInfo != null ? medalInfo.getId() : 0;
                MedalInfo medalInfo2 = ((MedalWearInfo) list.get(i)).getMedalInfo();
                if (id2 != (medalInfo2 != null ? medalInfo2.getId() : 0) || ((MedalWearInfo) MedalListActivity.this.w1().getData().get(i)).getMedalPit().getLock() == ((MedalWearInfo) list.get(i)).getMedalPit().getLock()) {
                    MedalListActivity.this.w1().setData(i, list.get(i));
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return kotlin.q.a;
        }
    }

    public static final class d implements vh.l {
        public d() {
        }

        public final void a(Object obj) {
            MedalListActivity.this.Q1(((Boolean) obj).booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return kotlin.q.a;
        }
    }

    public MedalListActivity() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.j
            public final Object invoke() {
                return MedalListActivity.J1();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.f = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.k
            public final Object invoke() {
                return Long.valueOf(MedalListActivity.O1(this.a));
            }
        });
        final vh.a aVar2 = null;
        this.g = new androidx.lifecycle.i1(u.b(MedalViewModel.class), new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.MedalListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final androidx.lifecycle.k1 m٣٢invoke() {
                return this.getViewModelStore();
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.MedalListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final androidx.lifecycle.j1.c m٣١invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.MedalListActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t1.a invoke() {
                t1.a aVar3;
                vh.a aVar4 = aVar2;
                return (aVar4 == null || (aVar3 = (t1.a) aVar4.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar3;
            }
        });
        this.i = new ArrayList(2);
    }

    private final MedalViewModel B1() {
        return (MedalViewModel) this.g.getValue();
    }

    public static final void C1(MedalListActivity medalListActivity) {
        CommonWebViewActivity.C.b(medalListActivity, BaseUrl.getBadgeRuleUrl());
    }

    public static final void H1(MedalListActivity medalListActivity, View view) {
        medalListActivity.B1().r();
    }

    public static final MedalWearListAdapter J1() {
        return new MedalWearListAdapter();
    }

    public static final long O1(MedalListActivity medalListActivity) {
        return medalListActivity.getIntent().getLongExtra("UID", 0L);
    }

    public final void Q1(boolean z) {
        getMBinding().tvWear.setText(getString(z ? R.string.save : R.string.up_medal));
        getMBinding().tvWear.i(com.blankj.utilcode.util.g.a(z ? R.color.white : R.color.white_alpha_70));
    }

    public final MedalWearListAdapter w1() {
        return (MedalWearListAdapter) this.e.getValue();
    }

    private final long y1() {
        return ((Number) this.f.getValue()).longValue();
    }

    @Override // pb.d.b
    public void a(int i) {
        getMBinding().viewPager.setCurrentItem(i, true);
    }

    public boolean blackStatusBar() {
        return false;
    }

    public Class getBindingClass() {
        return ActivityMedalListBinding.class;
    }

    public void initiate() {
        AppToolBar appToolBar = getMBinding().toolbar;
        r.g(appToolBar, "toolbar");
        back(appToolBar);
        getMBinding().toolbar.setOnRightImgBtnClickListener(new AppToolBar$b() { // from class: com.kiyo.mobile.ui.me.user.activity.l
            @Override // com.juxiao.androidx.widget.AppToolBar$b
            public final void a() {
                MedalListActivity.C1(this.a);
            }
        });
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, getString(R.string.medal_type_1)));
        arrayList.add(new TabInfo(2, getString(R.string.medal_type_2)));
        List list = this.i;
        MedalListFragment.a aVar = MedalListFragment.j;
        list.add(aVar.a(1, y1()));
        this.i.add(aVar.a(2, y1()));
        pb.d dVar = new pb.d(arrayList);
        dVar.j(this);
        rc.b bVar = new rc.b(this);
        bVar.setAdapter(dVar);
        bVar.setAdjustMode(true);
        getMBinding().tabIndicator.setNavigator(bVar);
        getMBinding().viewPager.setAdapter(new v6.c(getSupportFragmentManager(), this.i));
        getMBinding().viewPager.setOffscreenPageLimit(2);
        oc.c.a(getMBinding().tabIndicator, getMBinding().viewPager);
        RecyclerView recyclerView = getMBinding().medalList;
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(context) { // from class: com.kiyo.mobile.ui.me.user.activity.MedalListActivity$initiate$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 5, 0, false, 12, null);
                r.e(context);
            }

            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        });
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(w1());
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_7), recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_5), false));
        if (B1().isMyself(y1())) {
            getMBinding().groupWear.setVisibility(0);
            IUserCore core = CoreManager.getCore(IUserCore.class);
            UserInfo cacheUserInfoByUid = core != null ? core.getCacheUserInfoByUid(y1(), true) : null;
            this.h = cacheUserInfoByUid;
            if (cacheUserInfoByUid != null) {
                of.h.j(getMBinding().avatar, cacheUserInfoByUid.getAvatar(), true, 0, 0, 12, (Object) null);
            } else {
                CoreManager.getCore(IUserCore.class).requestUserInfo(y1());
            }
            getMBinding().tvWear.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.m
                public final void onClick(View view) {
                    MedalListActivity.H1(this.a, view);
                }
            });
            B1().h().h(this, new ActivityExtKt$a(new c()));
            B1().n().h(this, new ActivityExtKt$a(new d()));
        } else {
            getMBinding().groupWear.setVisibility(8);
        }
        B1().j().h(this, new ActivityExtKt$a(new b(this)));
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != y1()) {
                userInfo = null;
            }
            if (userInfo != null) {
                of.h.j(getMBinding().avatar, userInfo.getAvatar(), true, 0, 0, 12, (Object) null);
            }
        }
    }
}