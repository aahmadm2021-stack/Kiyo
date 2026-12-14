package com.kiyo.mobile.ui.me.wallet.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.wallet.adapter.FirstChargeRewardAdapter;
import com.kiyo.mobile.ui.me.wallet.dialog.NewbieFirstChargeDetailDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.kiyo.mobile.ui.widget.b;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeInfo;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeRewardInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class NewbieFirstChargeDetailDialog extends BaseCustomDialogFragment implements b {
    public static final a l = new a(null);
    private TextView b;
    private RecyclerView c;
    private View d;
    private TextView e;
    private TextView f;
    private AnimationPlayerView g;
    private AnimationPlayerView h;
    private View i;
    private FirstChargeInfo j;
    private final f k = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ub.i
        public final Object invoke() {
            return NewbieFirstChargeDetailDialog.V5();
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final NewbieFirstChargeDetailDialog a(FirstChargeInfo firstChargeInfo) {
            r.h(firstChargeInfo, "chargeInfoInfo");
            NewbieFirstChargeDetailDialog newbieFirstChargeDetailDialog = new NewbieFirstChargeDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("CHARGE_DATA", firstChargeInfo);
            newbieFirstChargeDetailDialog.setArguments(bundle);
            return newbieFirstChargeDetailDialog;
        }

        private a() {
        }
    }

    public static final FirstChargeRewardAdapter V5() {
        return new FirstChargeRewardAdapter();
    }

    private final FirstChargeRewardAdapter W5() {
        return (FirstChargeRewardAdapter) this.k.getValue();
    }

    public static final void X5(NewbieFirstChargeDetailDialog newbieFirstChargeDetailDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) throws UnsupportedOperationException {
        AnimationPlayerView animationPlayerView;
        AnimationPlayerView animationPlayerView2;
        FirstChargeInfo firstChargeInfo = newbieFirstChargeDetailDialog.j;
        if (firstChargeInfo != null) {
            List awards = firstChargeInfo.getAwards();
            r.g(awards, "getAwards(...)");
            View view2 = null;
            if (awards.isEmpty() || firstChargeInfo.getAwards().size() <= i || firstChargeInfo.getAwards().get(i) == null) {
                firstChargeInfo = null;
            }
            if (firstChargeInfo != null) {
                FirstChargeRewardInfo firstChargeRewardInfo = (FirstChargeRewardInfo) firstChargeInfo.getAwards().get(i);
                String vggUrl = firstChargeRewardInfo.getVggUrl();
                r.g(vggUrl, "getVggUrl(...)");
                if (vggUrl.length() <= 0) {
                    AnimationPlayerView animationPlayerView3 = newbieFirstChargeDetailDialog.h;
                    if (animationPlayerView3 == null) {
                        r.z("ivRewardDetail");
                        animationPlayerView3 = null;
                    }
                    animationPlayerView3.v();
                    AnimationPlayerView animationPlayerView4 = newbieFirstChargeDetailDialog.g;
                    if (animationPlayerView4 == null) {
                        r.z("ivRewardDetailFullScreen");
                        animationPlayerView4 = null;
                    }
                    animationPlayerView4.v();
                    View view3 = newbieFirstChargeDetailDialog.i;
                    if (view3 == null) {
                        r.z("bgRewardDetail");
                    } else {
                        view2 = view3;
                    }
                    com.tongdaxing.erban.libcommon.ext.b.h(view2);
                    return;
                }
                if (r.c(firstChargeRewardInfo.getType(), "CAR") || r.c(firstChargeRewardInfo.getType(), "PACKAGE_GIFT")) {
                    View view4 = newbieFirstChargeDetailDialog.g;
                    if (view4 == null) {
                        r.z("ivRewardDetailFullScreen");
                        view4 = null;
                    }
                    com.tongdaxing.erban.libcommon.ext.b.l(view4);
                    AnimationPlayerView animationPlayerView5 = newbieFirstChargeDetailDialog.g;
                    if (animationPlayerView5 == null) {
                        r.z("ivRewardDetailFullScreen");
                        animationPlayerView = null;
                    } else {
                        animationPlayerView = animationPlayerView5;
                    }
                    AnimationPlayerView.x(animationPlayerView, firstChargeRewardInfo.getVapUrl(), firstChargeRewardInfo.getVggUrl(), null, null, null, 28, null);
                    AnimationPlayerView animationPlayerView6 = newbieFirstChargeDetailDialog.h;
                    if (animationPlayerView6 == null) {
                        r.z("ivRewardDetail");
                        animationPlayerView6 = null;
                    }
                    animationPlayerView6.v();
                    View view5 = newbieFirstChargeDetailDialog.i;
                    if (view5 == null) {
                        r.z("bgRewardDetail");
                    } else {
                        view2 = view5;
                    }
                    com.tongdaxing.erban.libcommon.ext.b.l(view2);
                    return;
                }
                View view6 = newbieFirstChargeDetailDialog.h;
                if (view6 == null) {
                    r.z("ivRewardDetail");
                    view6 = null;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(view6);
                AnimationPlayerView animationPlayerView7 = newbieFirstChargeDetailDialog.h;
                if (animationPlayerView7 == null) {
                    r.z("ivRewardDetail");
                    animationPlayerView2 = null;
                } else {
                    animationPlayerView2 = animationPlayerView7;
                }
                AnimationPlayerView.x(animationPlayerView2, firstChargeRewardInfo.getVapUrl(), firstChargeRewardInfo.getVggUrl(), null, null, null, 28, null);
                AnimationPlayerView animationPlayerView8 = newbieFirstChargeDetailDialog.g;
                if (animationPlayerView8 == null) {
                    r.z("ivRewardDetailFullScreen");
                    animationPlayerView8 = null;
                }
                animationPlayerView8.v();
                View view7 = newbieFirstChargeDetailDialog.i;
                if (view7 == null) {
                    r.z("bgRewardDetail");
                } else {
                    view2 = view7;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(view2);
            }
        }
    }

    public static final void Y5(NewbieFirstChargeDetailDialog newbieFirstChargeDetailDialog) {
        AnimationPlayerView animationPlayerView = newbieFirstChargeDetailDialog.g;
        View view = null;
        if (animationPlayerView == null) {
            r.z("ivRewardDetailFullScreen");
            animationPlayerView = null;
        }
        animationPlayerView.v();
        View view2 = newbieFirstChargeDetailDialog.i;
        if (view2 == null) {
            r.z("bgRewardDetail");
        } else {
            view = view2;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(view);
    }

    public static final void Z5(NewbieFirstChargeDetailDialog newbieFirstChargeDetailDialog, View view) {
        FirstChargeInfo firstChargeInfo = newbieFirstChargeDetailDialog.j;
        if (firstChargeInfo != null) {
            CoreManager.notifyClients(IPayCoreClient.class, "onStartGooglePay", new Object[]{firstChargeInfo.getChargeProdId(), 1});
            FirebaseStatisticManager.onFirebaseEvent("click_rechange_new_pay");
        }
    }

    public static final void a6(NewbieFirstChargeDetailDialog newbieFirstChargeDetailDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) newbieFirstChargeDetailDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getFirstChargeUrl());
        FirebaseStatisticManager.onFirebaseEvent("click_rechange_new_detail");
    }

    public static final void b6(NewbieFirstChargeDetailDialog newbieFirstChargeDetailDialog, View view) {
        AnimationPlayerView animationPlayerView = newbieFirstChargeDetailDialog.h;
        View view2 = null;
        if (animationPlayerView == null) {
            r.z("ivRewardDetail");
            animationPlayerView = null;
        }
        animationPlayerView.v();
        AnimationPlayerView animationPlayerView2 = newbieFirstChargeDetailDialog.g;
        if (animationPlayerView2 == null) {
            r.z("ivRewardDetailFullScreen");
            animationPlayerView2 = null;
        }
        animationPlayerView2.v();
        View view3 = newbieFirstChargeDetailDialog.i;
        if (view3 == null) {
            r.z("bgRewardDetail");
        } else {
            view2 = view3;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(view2);
    }

    protected void E5(Bundle bundle) {
        super.E5(bundle);
        if (bundle != null) {
            FirstChargeInfo parcelable = bundle.getParcelable("CHARGE_DATA");
            this.j = parcelable;
            if (parcelable != null) {
                List awards = parcelable.getAwards();
                if (awards == null || awards.isEmpty()) {
                    parcelable = null;
                }
                if (parcelable != null) {
                    return;
                }
            }
            dismiss();
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.tv_content);
        this.c = view.findViewById(R.id.list_for_reward);
        this.d = view.findViewById(R.id.btn_buy);
        this.e = view.findViewById(R.id.tv_detail);
        this.f = view.findViewById(R.id.tv_price);
        this.h = view.findViewById(R.id.iv_reward_detail);
        this.g = view.findViewById(R.id.iv_reward_detail_fullscreen);
        this.i = view.findViewById(R.id.bg_reward_detail);
        View view2 = this.c;
        TextView textView = null;
        if (view2 == null) {
            r.z("rewardRv");
            view2 = null;
        }
        final Context context = view2.getContext();
        view2.setLayoutManager(new NoBugGridLayoutManager(context) { // from class: com.kiyo.mobile.ui.me.wallet.dialog.NewbieFirstChargeDetailDialog$initiateView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 3, 0, false, 12, null);
                r.e(context);
            }

            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        });
        view2.setNestedScrollingEnabled(false);
        FirstChargeRewardAdapter firstChargeRewardAdapterW5 = W5();
        FirstChargeInfo firstChargeInfo = this.j;
        if (firstChargeInfo != null) {
            List awards = firstChargeInfo.getAwards();
            r.g(awards, "getAwards(...)");
            if (awards.isEmpty()) {
                firstChargeInfo = null;
            }
            if (firstChargeInfo != null) {
                firstChargeRewardAdapterW5.setNewData(firstChargeInfo.getAwards());
            }
        }
        firstChargeRewardAdapterW5.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: ub.h
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) throws UnsupportedOperationException {
                NewbieFirstChargeDetailDialog.X5(this.a, baseQuickAdapter, view3, i);
            }
        });
        view2.setAdapter(firstChargeRewardAdapterW5);
        view2.setHasFixedSize(true);
        view2.addItemDecoration(new SpacingDecoration(0, view2.getResources().getDimensionPixelOffset(R.dimen.dp_4), false));
        FirstChargeInfo firstChargeInfo2 = this.j;
        if (firstChargeInfo2 != null) {
            TextView textView2 = this.f;
            if (textView2 == null) {
                r.z("tvPrice");
                textView2 = null;
            }
            CharSequence desc = firstChargeInfo2.getDesc();
            if (desc == null) {
                desc = "";
            }
            textView2.setText(desc);
            TextView textView3 = this.b;
            if (textView3 == null) {
                r.z("tvContent");
            } else {
                textView = textView3;
            }
            String desc2 = firstChargeInfo2.getDesc();
            if (desc2 == null) {
                desc2 = "";
            }
            String price = firstChargeInfo2.getPrice();
            textView.setText(getString(R.string.charge_newbie_first_detail_tip, new Object[]{desc2, price != null ? price : ""}));
        }
    }

    protected int J5() {
        return R.layout.dialog_layout_newbie_first_charge_detail;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        View view = this.d;
        AnimationPlayerView animationPlayerView = null;
        if (view == null) {
            r.z("btnBuy");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: ub.j
            public final void onClick(View view2) {
                NewbieFirstChargeDetailDialog.Z5(this.a, view2);
            }
        });
        View view2 = this.e;
        if (view2 == null) {
            r.z("btnDetail");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: ub.k
            public final void onClick(View view3) {
                NewbieFirstChargeDetailDialog.a6(this.a, view3);
            }
        });
        View view3 = this.i;
        if (view3 == null) {
            r.z("bgRewardDetail");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: ub.l
            public final void onClick(View view4) {
                NewbieFirstChargeDetailDialog.b6(this.a, view4);
            }
        });
        AnimationPlayerView animationPlayerView2 = this.g;
        if (animationPlayerView2 == null) {
            r.z("ivRewardDetailFullScreen");
        } else {
            animationPlayerView = animationPlayerView2;
        }
        animationPlayerView.k(this);
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-1, -2);
        }
        CoreManager.addClient(this);
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void W4() {
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void i2() {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: ub.m
            public final void run() {
                NewbieFirstChargeDetailDialog.Y5(this.a);
            }
        });
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        AnimationPlayerView animationPlayerView = this.h;
        AnimationPlayerView animationPlayerView2 = null;
        if (animationPlayerView == null) {
            r.z("ivRewardDetail");
            animationPlayerView = null;
        }
        animationPlayerView.t();
        AnimationPlayerView animationPlayerView3 = this.g;
        if (animationPlayerView3 == null) {
            r.z("ivRewardDetailFullScreen");
        } else {
            animationPlayerView2 = animationPlayerView3;
        }
        animationPlayerView2.t();
        CoreManager.removeClient(this);
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onFinishGooglePay() {
        dismiss();
    }
}