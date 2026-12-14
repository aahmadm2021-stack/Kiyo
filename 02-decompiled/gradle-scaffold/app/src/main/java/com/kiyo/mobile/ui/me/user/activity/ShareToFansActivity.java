package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.databinding.ActivityShareToFansBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.ext.ActivityExtKt$b;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.state.UiState;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;

public final class ShareToFansActivity extends Hilt_ShareToFansActivity<ActivityShareToFansBinding> implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public static final a g = new a(null);
    private final kotlin.f e;
    private s f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, ShareToFansActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ long b;
        final /* synthetic */ ShareToFansActivity c;

        public static final class a implements Runnable {
            final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            public final void run() {
                com.tongdaxing.erban.libcommon.ext.b.c(this.a);
            }
        }

        public b(View view, long j, ShareToFansActivity shareToFansActivity) {
            this.a = view;
            this.b = j;
            this.c = shareToFansActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            this.c.y1();
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.b);
        }
    }

    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ long b;
        final /* synthetic */ ShareToFansActivity c;

        public static final class a implements Runnable {
            final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            public final void run() {
                com.tongdaxing.erban.libcommon.ext.b.c(this.a);
            }
        }

        public c(View view, long j, ShareToFansActivity shareToFansActivity) {
            this.a = view;
            this.b = j;
            this.c = shareToFansActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            if (ShareToFansActivity.k1(this.c).tvShare.isSelected()) {
                ShareViewModel shareViewModelR1 = this.c.r1();
                s sVar = this.c.f;
                if (sVar == null) {
                    r.z("_itemListViewWrapper");
                    sVar = null;
                }
                shareViewModelR1.shareInfoToNim(sVar.getData());
            }
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.b);
        }
    }

    public static final class d implements vh.l {
        final /* synthetic */ BaseMvvmActivity a;

        public d(BaseMvvmActivity baseMvvmActivity) {
            this.a = baseMvvmActivity;
        }

        public final void a(UiState uiState) throws NoWhenBranchMatchedException {
            switch (q.a[uiState.getStateEvent().ordinal()]) {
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

    public static final class e implements vh.l {
        public e() {
        }

        public final void a(Object obj) {
            List list = (List) obj;
            s sVar = ShareToFansActivity.this.f;
            if (sVar == null) {
                r.z("_itemListViewWrapper");
                sVar = null;
            }
            sVar.fillInItemsByPageIndex(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return kotlin.q.a;
        }
    }

    public ShareToFansActivity() {
        final vh.a aVar = null;
        this.e = new androidx.lifecycle.i1(u.b(ShareViewModel.class), new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final androidx.lifecycle.k1 m٣٥invoke() {
                return this.getViewModelStore();
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final androidx.lifecycle.j1.c m٣٤invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t1.a invoke() {
                t1.a aVar2;
                vh.a aVar3 = aVar;
                return (aVar3 == null || (aVar2 = (t1.a) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar2;
            }
        });
    }

    public static final void B1(Context context) {
        g.a(context);
    }

    public static final /* synthetic */ ActivityShareToFansBinding k1(ShareToFansActivity shareToFansActivity) {
        return shareToFansActivity.getMBinding();
    }

    public final ShareViewModel r1() {
        return (ShareViewModel) this.e.getValue();
    }

    public final void y1() {
        String string = kotlin.text.q.c1(String.valueOf(getMBinding().etSearchInput.getText())).toString();
        s sVar = this.f;
        s sVar2 = null;
        if (sVar == null) {
            r.z("_itemListViewWrapper");
            sVar = null;
        }
        sVar.resetCurrentPage();
        getMBinding().commonIdSwipeRefreshLayout.setRefreshing(true);
        ShareViewModel shareViewModelR1 = r1();
        s sVar3 = this.f;
        if (sVar3 == null) {
            r.z("_itemListViewWrapper");
        } else {
            sVar2 = sVar3;
        }
        shareViewModelR1.getFansList(sVar2.getCurrentPage(), string);
    }

    public Class getBindingClass() {
        return ActivityShareToFansBinding.class;
    }

    public void initiate() {
        AppToolBar appToolBar = getMBinding().toolbar;
        r.g(appToolBar, "toolbar");
        back(appToolBar);
        com.tongdaxing.erban.libcommon.ext.b.e(getMBinding().tvShare, false);
        View root = getMBinding().getRoot();
        r.g(root, "getRoot(...)");
        s sVar = new s(this, root);
        sVar.set_itemListViewWrapperDelegate(this);
        sVar.doLoadNextPageData();
        this.f = sVar;
        r1().get_shareMemberList().h(this, new ActivityExtKt$b(new e()));
        r1().get_uiState().h(this, new ActivityExtKt$b(new d(this)));
        AppCompatTextView appCompatTextView = getMBinding().tvSearch;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new b(appCompatTextView, 500L, this));
        }
        AppCompatTextView appCompatTextView2 = getMBinding().tvShare;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new c(appCompatTextView2, 500L, this));
        }
    }

    public void refreshOrLoadMore(int i) {
        r1().getFansList(i, kotlin.text.q.c1(String.valueOf(getMBinding().etSearchInput.getText())).toString());
    }

    public void listViewControllerOnItemChildSelected(ShareMemberInfo shareMemberInfo, int i, View view) {
        ItemListViewWrapperDelegate.DefaultImpls.listViewControllerOnItemChildSelected(this, shareMemberInfo, i, view);
    }

    public void listViewControllerOnItemSelected(ShareMemberInfo shareMemberInfo, int i) {
        r.h(shareMemberInfo, "item");
        s sVar = this.f;
        s sVar2 = null;
        if (sVar == null) {
            r.z("_itemListViewWrapper");
            sVar = null;
        }
        sVar.notifyItemChanged(shareMemberInfo, i);
        AppCompatTextView appCompatTextView = getMBinding().tvShare;
        s sVar3 = this.f;
        if (sVar3 == null) {
            r.z("_itemListViewWrapper");
        } else {
            sVar2 = sVar3;
        }
        com.tongdaxing.erban.libcommon.ext.b.e(appCompatTextView, sVar2.e());
    }
}