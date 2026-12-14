package com.kiyo.mobile.ui.vip;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.e0;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.vip.VipAdDialog;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VipResUtil;
import gc.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import vf.g;
import vh.l;

public final class VipAdDialog extends BaseCustomDialogFragment {
    public static final a m = new a(null);
    private VipGradeInfo b;
    private Integer c;
    private RecycledImageView d;
    private SVGAImageView e;
    private TextView f;
    private DrawableTextView g;
    private DrawableTextView h;
    private DrawableTextView i;
    private g j;
    private final String k;
    private e l;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final VipAdDialog a(VipGradeInfo vipGradeInfo, Integer num) {
            return new VipAdDialog(vipGradeInfo, num);
        }

        private a() {
        }
    }

    public static final class b implements g.c {
        b() {
        }

        public void a() {
            VipGradeInfo vipGradeInfo = VipAdDialog.this.b;
            if (vipGradeInfo != null) {
                vipGradeInfo.getVipGrade();
                vipGradeInfo.getVipDay();
                CoreManager.getCore(IVipCore.class).purseVip(VipAdDialog.this.V5(), vipGradeInfo.getVipGrade(), vipGradeInfo.getVipDay());
            }
        }

        public void onCancel() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VipAdDialog() {
        VipGradeInfo vipGradeInfo = null;
        this(vipGradeInfo, vipGradeInfo, 3, vipGradeInfo);
    }

    public static final q X5(VipAdDialog vipAdDialog, SVGAImageView sVGAImageView) {
        r.h(sVGAImageView, "it");
        if (UIUtils.isValidContext(vipAdDialog.getContext()) && vipAdDialog.H5()) {
            SVGAExtKt.release$default(sVGAImageView, false, 1, (Object) null);
        }
        return q.a;
    }

    private final void Y5(Integer num, Integer num2) {
        Integer numValueOf;
        if (num == null || num2 == null) {
            return;
        }
        TextView textView = null;
        if (num2.intValue() == 1) {
            numValueOf = Integer.valueOf(R.string.vip_dialog_hint_senes_check_visitors);
        } else if (num2.intValue() == 2) {
            numValueOf = Integer.valueOf(R.string.vip_dialog_hint_senes_delete_visit_record);
        } else if (num2.intValue() == 3) {
            numValueOf = Integer.valueOf(R.string.vip_dialog_hint_senes_follow_into_the_room);
        } else {
            numValueOf = num2.intValue() == 4 ? Integer.valueOf(R.string.vip_dialog_hint_senes_upload_gif_private_photo) : null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            TextView textView2 = this.f;
            if (textView2 == null) {
                r.z("tvVipHint");
            } else {
                textView = textView2;
            }
            textView.setText(e0.c(iIntValue, new Object[]{num}));
        }
    }

    public static final void Z5(VipAdDialog vipAdDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) vipAdDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getVipPrivilegeUrl());
    }

    public static final void a6(VipAdDialog vipAdDialog, View view) {
        vipAdDialog.dismiss();
    }

    public static final void b6(VipAdDialog vipAdDialog, View view) {
        vipAdDialog.c6();
    }

    private final void c6() {
        if (this.j == null) {
            g gVar = new g(((BaseCustomDialogFragment) this).a);
            this.j = gVar;
            gVar.o(false);
        }
        g gVar2 = this.j;
        if (gVar2 != null) {
            VipGradeInfo vipGradeInfo = this.b;
            String strValueOf = String.valueOf(vipGradeInfo != null ? Integer.valueOf(vipGradeInfo.getMoney()) : null);
            VipGradeInfo vipGradeInfo2 = this.b;
            gVar2.w(e0.c(R.string.vip_dialog_btn_buy_hint, new Object[]{strValueOf, String.valueOf(vipGradeInfo2 != null ? Integer.valueOf(vipGradeInfo2.getVipGrade()) : null)}), getString(R.string.vip_dialog_btn_buy_confirm), getString(R.string.cancel), new b());
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.d = view.findViewById(R.id.ic_vip_title);
        this.e = view.findViewById(R.id.ic_vip);
        this.f = view.findViewById(R.id.tv_vip_hint);
        this.g = view.findViewById(R.id.btn_vip_detail);
        this.h = view.findViewById(R.id.btn_vip_cancel);
        this.i = view.findViewById(R.id.btn_vip_buy);
    }

    protected int J5() {
        return R.layout.layout_dialog_vip;
    }

    protected void L5() {
        super.L5();
        View view = this.g;
        View view2 = null;
        if (view == null) {
            r.z("btnVipDetail");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: gc.b
            public final void onClick(View view3) {
                VipAdDialog.Z5(this.a, view3);
            }
        });
        View view3 = this.h;
        if (view3 == null) {
            r.z("btnVipCancel");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: gc.c
            public final void onClick(View view4) {
                VipAdDialog.a6(this.a, view4);
            }
        });
        View view4 = this.i;
        if (view4 == null) {
            r.z("btnVipBuy");
        } else {
            view2 = view4;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: gc.d
            public final void onClick(View view5) {
                VipAdDialog.b6(this.a, view5);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    public final void U5(e eVar) {
        this.l = eVar;
    }

    protected final String V5() {
        return this.k;
    }

    public final void W5() {
        VipGradeInfo vipGradeInfo = this.b;
        if (vipGradeInfo != null) {
            AppCompatImageView appCompatImageView = this.d;
            TextView textView = null;
            if (appCompatImageView == null) {
                r.z("icVipTitle");
                appCompatImageView = null;
            }
            f.c(appCompatImageView, VipResUtil.getVipAdTitle(vipGradeInfo.getVipGrade()));
            int vipMedalResource = VipResUtil.getVipMedalResource(vipGradeInfo.getVipGrade());
            String resourceOnlinePathById = vipMedalResource > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(vipMedalResource) : "";
            if (resourceOnlinePathById == null || resourceOnlinePathById.length() == 0) {
                SVGAImageView sVGAImageView = this.e;
                if (sVGAImageView == null) {
                    r.z("icVip");
                    sVGAImageView = null;
                }
                SVGAExtKt.release$default(sVGAImageView, false, 1, (Object) null);
            } else {
                SVGAImageView sVGAImageView2 = this.e;
                if (sVGAImageView2 == null) {
                    r.z("icVip");
                    sVGAImageView2 = null;
                }
                SVGAImageView.q(sVGAImageView2, resourceOnlinePathById, (d) null, new l() { // from class: gc.a
                    public final Object invoke(Object obj) {
                        return VipAdDialog.X5(this.a, (SVGAImageView) obj);
                    }
                }, (l) null, 10, (Object) null);
            }
            TextView textView2 = this.i;
            if (textView2 == null) {
                r.z("btnVipBuy");
            } else {
                textView = textView2;
            }
            textView.setText(e0.c(R.string.vip_dialog_btn_buy, new Object[]{String.valueOf(vipGradeInfo.getVipGrade())}));
            Y5(Integer.valueOf(vipGradeInfo.getVipGrade()), this.c);
        }
    }

    protected void initiate() {
        W5();
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        g gVar = this.j;
        if (gVar != null) {
            gVar.n();
        }
        this.j = null;
        this.l = null;
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public void onVipPurse(String str) {
        r.h(str, "tag");
        if (r.c(str, this.k)) {
            ToastUtils.u(R.string.buy_success);
            e eVar = this.l;
            if (eVar != null) {
                eVar.D4();
            }
            dismiss();
        }
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public void onVipPurseFaith(String str, int i, String str2) {
        r.h(str, "tag");
        r.h(str2, DualStackEventExtension.KEY_MESSAGE);
        if (r.c(str, this.k)) {
            ToastUtils.v(str2, new Object[0]);
            if (i == 2103) {
                WalletActivity.a aVar = WalletActivity.w;
                Context context = ((BaseCustomDialogFragment) this).a;
                r.g(context, "mContext");
                WalletActivity.a.b(aVar, context, false, true, 2, null);
            }
            dismiss();
        }
    }

    public VipAdDialog(VipGradeInfo vipGradeInfo, Integer num) {
        this.b = vipGradeInfo;
        this.c = num;
        this.k = VipAdDialog.class.getSimpleName();
    }

    public /* synthetic */ VipAdDialog(VipGradeInfo vipGradeInfo, Integer num, int i, k kVar) {
        this((i & 1) != 0 ? null : vipGradeInfo, (i & 2) != 0 ? null : num);
    }
}