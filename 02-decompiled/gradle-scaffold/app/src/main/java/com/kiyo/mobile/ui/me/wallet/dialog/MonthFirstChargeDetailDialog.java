package com.kiyo.mobile.ui.me.wallet.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.me.wallet.dialog.MonthFirstChargeDetailDialog;
import com.kiyo.mobile.ui.me.wallet.fragment.MonthFirstChargeRewardListFragment;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeInfo;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeRewardInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.x;
import kotlin.q;
import oc.c;
import tb.b;
import vb.e;

public final class MonthFirstChargeDetailDialog extends BaseCustomDialogFragment implements b.InterfaceC٠٠٧٨b, e, com.kiyo.mobile.ui.widget.b {
    public static final a n = new a(null);
    private final int b;
    private TextView c;
    private RtlViewPagerFixed d;
    private View e;
    private TextView f;
    private TextView g;
    private AnimationPlayerView h;
    private AnimationPlayerView i;
    private View j;
    private MagicIndicator k;
    private List l;
    private FirstChargeInfo m;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MonthFirstChargeDetailDialog a(ArrayList arrayList) {
            r.h(arrayList, "chargeInfoInfo");
            MonthFirstChargeDetailDialog monthFirstChargeDetailDialog = new MonthFirstChargeDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("CHARGE_DATA", arrayList);
            monthFirstChargeDetailDialog.setArguments(bundle);
            return monthFirstChargeDetailDialog;
        }

        private a() {
        }
    }

    public static final void T5(MonthFirstChargeDetailDialog monthFirstChargeDetailDialog) {
        AnimationPlayerView animationPlayerView = monthFirstChargeDetailDialog.h;
        View view = null;
        if (animationPlayerView == null) {
            r.z("ivRewardDetailFullScreen");
            animationPlayerView = null;
        }
        animationPlayerView.v();
        View view2 = monthFirstChargeDetailDialog.j;
        if (view2 == null) {
            r.z("bgRewardDetail");
        } else {
            view = view2;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(view);
    }

    public static final void U5(MonthFirstChargeDetailDialog monthFirstChargeDetailDialog, View view) {
        FirstChargeInfo firstChargeInfo = monthFirstChargeDetailDialog.m;
        if (firstChargeInfo != null) {
            CoreManager.notifyClients(IPayCoreClient.class, "onStartGooglePay", new Object[]{firstChargeInfo.getChargeProdId(), 2});
            FirebaseStatisticManager.onFirebaseEvent("click_rechange_month_pay");
        }
    }

    public static final void V5(MonthFirstChargeDetailDialog monthFirstChargeDetailDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) monthFirstChargeDetailDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getFirstChargeUrl());
        FirebaseStatisticManager.onFirebaseEvent("click_rechange_month_detail");
    }

    public static final void W5(MonthFirstChargeDetailDialog monthFirstChargeDetailDialog, View view) {
        AnimationPlayerView animationPlayerView = monthFirstChargeDetailDialog.i;
        View view2 = null;
        if (animationPlayerView == null) {
            r.z("ivRewardDetail");
            animationPlayerView = null;
        }
        animationPlayerView.v();
        AnimationPlayerView animationPlayerView2 = monthFirstChargeDetailDialog.h;
        if (animationPlayerView2 == null) {
            r.z("ivRewardDetailFullScreen");
            animationPlayerView2 = null;
        }
        animationPlayerView2.v();
        View view3 = monthFirstChargeDetailDialog.j;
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
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("CHARGE_DATA");
            this.l = parcelableArrayList;
            if (parcelableArrayList == null) {
                dismiss();
                q qVar = q.a;
            }
        }
    }

    protected void G5(View view) {
        TextView textView;
        r.h(view, "view");
        this.c = view.findViewById(R.id.tv_content);
        this.d = view.findViewById(R.id.vp_reward);
        this.e = view.findViewById(R.id.btn_buy);
        this.f = view.findViewById(R.id.tv_detail);
        this.g = view.findViewById(R.id.tv_price);
        this.k = view.findViewById(R.id.reward_indicator);
        this.i = view.findViewById(R.id.iv_reward_detail);
        this.h = view.findViewById(R.id.iv_reward_detail_fullscreen);
        this.j = view.findViewById(R.id.bg_reward_detail);
        List list = this.l;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            ArrayList arrayList2 = new ArrayList(list.size());
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.ENGLISH);
            r.g(numberFormat, "getInstance(...)");
            int size = list.size();
            int i = 0;
            while (true) {
                textView = null;
                if (i >= size) {
                    break;
                }
                int i2 = i + 1;
                String str = numberFormat.format(Integer.valueOf(i2));
                r.g(str, "format(...)");
                x xVar = x.a;
                String string = getString(R.string.charge_month_first_detail_item);
                r.g(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                r.g(str2, "format(...)");
                arrayList2.add(new TabInfo(i2, str2));
                MonthFirstChargeRewardListFragment monthFirstChargeRewardListFragmentA = MonthFirstChargeRewardListFragment.i.a((FirstChargeInfo) list.get(i));
                monthFirstChargeRewardListFragmentA.a6(this);
                arrayList.add(monthFirstChargeRewardListFragmentA);
                if (i == list.size() - 1) {
                    TextView textView2 = this.c;
                    if (textView2 == null) {
                        r.z("tvContent");
                    } else {
                        textView = textView2;
                    }
                    String price = ((FirstChargeInfo) list.get(i)).getPrice();
                    if (price == null) {
                        price = "";
                    }
                    textView.setText(getString(R.string.charge_month_first_detail_tip, new Object[]{price}));
                }
                i = i2;
            }
            b bVar = new b(arrayList2);
            bVar.j(this);
            rc.b bVar2 = new rc.b(((BaseCustomDialogFragment) this).a);
            bVar2.setAdapter(bVar);
            MagicIndicator magicIndicator = this.k;
            if (magicIndicator == null) {
                r.z("rewardIndicator");
                magicIndicator = null;
            }
            magicIndicator.setNavigator(bVar2);
            RtlViewPagerFixed rtlViewPagerFixed = this.d;
            if (rtlViewPagerFixed == null) {
                r.z("vpReward");
                rtlViewPagerFixed = null;
            }
            rtlViewPagerFixed.setScrollble(false);
            RtlViewPagerFixed rtlViewPagerFixed2 = this.d;
            if (rtlViewPagerFixed2 == null) {
                r.z("vpReward");
                rtlViewPagerFixed2 = null;
            }
            rtlViewPagerFixed2.setAdapter(new v6.a(getChildFragmentManager(), arrayList));
            RtlViewPagerFixed rtlViewPagerFixed3 = this.d;
            if (rtlViewPagerFixed3 == null) {
                r.z("vpReward");
                rtlViewPagerFixed3 = null;
            }
            rtlViewPagerFixed3.setOffscreenPageLimit(arrayList2.size());
            MagicIndicator magicIndicator2 = this.k;
            if (magicIndicator2 == null) {
                r.z("rewardIndicator");
                magicIndicator2 = null;
            }
            RtlViewPagerFixed rtlViewPagerFixed4 = this.d;
            if (rtlViewPagerFixed4 == null) {
                r.z("vpReward");
                rtlViewPagerFixed4 = null;
            }
            c.a(magicIndicator2, rtlViewPagerFixed4);
            TextView textView3 = this.d;
            if (textView3 == null) {
                r.z("vpReward");
            } else {
                textView = textView3;
            }
            textView.setCurrentItem(this.b);
            X5(this.b);
        }
    }

    protected int J5() {
        return R.layout.dialog_layout_month_first_charge_detail;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        View view = this.e;
        AnimationPlayerView animationPlayerView = null;
        if (view == null) {
            r.z("btnBuy");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: ub.a
            public final void onClick(View view2) {
                MonthFirstChargeDetailDialog.U5(this.a, view2);
            }
        });
        View view2 = this.f;
        if (view2 == null) {
            r.z("btnDetail");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: ub.b
            public final void onClick(View view3) {
                MonthFirstChargeDetailDialog.V5(this.a, view3);
            }
        });
        View view3 = this.j;
        if (view3 == null) {
            r.z("bgRewardDetail");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: ub.c
            public final void onClick(View view4) {
                MonthFirstChargeDetailDialog.W5(this.a, view4);
            }
        });
        AnimationPlayerView animationPlayerView2 = this.h;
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

    public final void X5(int i) {
        List list = this.l;
        if (list != null) {
            TextView textView = null;
            if (list.size() <= i) {
                list = null;
            }
            if (list != null) {
                FirstChargeInfo firstChargeInfo = (FirstChargeInfo) list.get(i);
                this.m = firstChargeInfo;
                if (firstChargeInfo != null) {
                    TextView textView2 = this.g;
                    if (textView2 == null) {
                        r.z("tvPrice");
                    } else {
                        textView = textView2;
                    }
                    String desc = firstChargeInfo.getDesc();
                    if (desc == null) {
                        desc = "";
                    }
                    textView.setText(desc);
                }
            }
        }
    }

    @Override // tb.b.InterfaceC٠٠٧٨b
    public void a(int i) {
        RtlViewPagerFixed rtlViewPagerFixed = this.d;
        if (rtlViewPagerFixed == null) {
            r.z("vpReward");
            rtlViewPagerFixed = null;
        }
        rtlViewPagerFixed.setCurrentItem(i);
        X5(i);
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void i2() {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: ub.d
            public final void run() {
                MonthFirstChargeDetailDialog.T5(this.a);
            }
        });
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        AnimationPlayerView animationPlayerView = this.i;
        AnimationPlayerView animationPlayerView2 = null;
        if (animationPlayerView == null) {
            r.z("ivRewardDetail");
            animationPlayerView = null;
        }
        animationPlayerView.t();
        AnimationPlayerView animationPlayerView3 = this.h;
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

    @Override // vb.e
    public void u2(FirstChargeRewardInfo firstChargeRewardInfo) throws UnsupportedOperationException {
        AnimationPlayerView animationPlayerView;
        AnimationPlayerView animationPlayerView2;
        if (firstChargeRewardInfo != null) {
            String vggUrl = firstChargeRewardInfo.getVggUrl();
            r.g(vggUrl, "getVggUrl(...)");
            View view = null;
            if (vggUrl.length() <= 0) {
                AnimationPlayerView animationPlayerView3 = this.i;
                if (animationPlayerView3 == null) {
                    r.z("ivRewardDetail");
                    animationPlayerView3 = null;
                }
                animationPlayerView3.v();
                AnimationPlayerView animationPlayerView4 = this.h;
                if (animationPlayerView4 == null) {
                    r.z("ivRewardDetailFullScreen");
                    animationPlayerView4 = null;
                }
                animationPlayerView4.v();
                View view2 = this.j;
                if (view2 == null) {
                    r.z("bgRewardDetail");
                } else {
                    view = view2;
                }
                com.tongdaxing.erban.libcommon.ext.b.h(view);
                return;
            }
            if (r.c(firstChargeRewardInfo.getType(), "CAR") || r.c(firstChargeRewardInfo.getType(), "PACKAGE_GIFT")) {
                View view3 = this.h;
                if (view3 == null) {
                    r.z("ivRewardDetailFullScreen");
                    view3 = null;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(view3);
                AnimationPlayerView animationPlayerView5 = this.h;
                if (animationPlayerView5 == null) {
                    r.z("ivRewardDetailFullScreen");
                    animationPlayerView = null;
                } else {
                    animationPlayerView = animationPlayerView5;
                }
                AnimationPlayerView.x(animationPlayerView, firstChargeRewardInfo.getVapUrl(), firstChargeRewardInfo.getVggUrl(), null, null, null, 28, null);
                AnimationPlayerView animationPlayerView6 = this.i;
                if (animationPlayerView6 == null) {
                    r.z("ivRewardDetail");
                    animationPlayerView6 = null;
                }
                animationPlayerView6.v();
                View view4 = this.j;
                if (view4 == null) {
                    r.z("bgRewardDetail");
                } else {
                    view = view4;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(view);
                return;
            }
            View view5 = this.i;
            if (view5 == null) {
                r.z("ivRewardDetail");
                view5 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(view5);
            AnimationPlayerView animationPlayerView7 = this.i;
            if (animationPlayerView7 == null) {
                r.z("ivRewardDetail");
                animationPlayerView2 = null;
            } else {
                animationPlayerView2 = animationPlayerView7;
            }
            AnimationPlayerView.x(animationPlayerView2, firstChargeRewardInfo.getVapUrl(), firstChargeRewardInfo.getVggUrl(), null, null, null, 28, null);
            AnimationPlayerView animationPlayerView8 = this.h;
            if (animationPlayerView8 == null) {
                r.z("ivRewardDetailFullScreen");
                animationPlayerView8 = null;
            }
            animationPlayerView8.v();
            View view6 = this.j;
            if (view6 == null) {
                r.z("bgRewardDetail");
            } else {
                view = view6;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(view);
        }
    }
}