package com.kiyo.mobile.ui.me.user.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.netease.nim.uikit.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.bean.user.MedalDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import of.h;

@b(MinePresenter.class)
public final class MedalInfoDetailDialog extends BaseMvpStatusDialogFragment<rb.b, MinePresenter> implements rb.b {
    public static final a p = new a(null);
    private SVGAImageView g;
    private TextView h;
    private TextView i;
    private DrawableTextView j;
    private View k;
    private long l;
    private String m = "";
    private int n;
    private int o;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MedalInfoDetailDialog a(long j, String str, int i, int i2) {
            Bundle bundle = new Bundle();
            bundle.putLong("UID", j);
            if (str == null) {
                str = "";
            }
            bundle.putString("MEDAL_ID", str);
            bundle.putInt("MEDAL_GRADE", i);
            bundle.putInt("MEDAL_TYPE", i2);
            MedalInfoDetailDialog medalInfoDetailDialog = new MedalInfoDetailDialog();
            medalInfoDetailDialog.setArguments(bundle);
            return medalInfoDetailDialog;
        }

        private a() {
        }
    }

    public static final void S5(MedalInfoDetailDialog medalInfoDetailDialog, View view) {
        medalInfoDetailDialog.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        this.l = bundle.getLong("UID");
        String string = bundle.getString("MEDAL_ID", "");
        r.g(string, "getString(...)");
        this.m = string;
        this.n = bundle.getInt("MEDAL_GRADE", 0);
        this.o = bundle.getInt("MEDAL_TYPE");
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
        this.g = view.findViewById(R.id.iv_medal);
        this.h = view.findViewById(R.id.tv_name);
        this.i = view.findViewById(R.id.tv_time);
        this.j = view.findViewById(R.id.tv_des);
        this.k = view.findViewById(R.id.root_layout);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        if (this.m.length() == 0) {
            dismiss();
        } else {
            getMvpPresenter().Q(this.m, this.n, this.l);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_medal_info;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        View view = this.k;
        if (view == null) {
            r.z("rootView");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: qb.g
            public final void onClick(View view2) {
                MedalInfoDetailDialog.S5(this.a, view2);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int P5() {
        return 0;
    }

    @Override // rb.b
    public void j2(MedalDetailInfo medalDetailInfo) {
        SVGAImageView sVGAImageView;
        r.h(medalDetailInfo, "detailInfo");
        TextView textView = this.h;
        if (textView == null) {
            r.z("tvName");
            textView = null;
        }
        textView.setText(medalDetailInfo.getName());
        TextView textView2 = this.j;
        if (textView2 == null) {
            r.z("dtDesc");
            textView2 = null;
        }
        textView2.setText(medalDetailInfo.getDetail());
        if (this.o == 1 || medalDetailInfo.getTime() <= 0 || !getMvpPresenter().isMyself(this.l)) {
            View view = this.i;
            if (view == null) {
                r.z("tvTime");
                view = null;
            }
            view.setVisibility(4);
        } else {
            View view2 = this.i;
            if (view2 == null) {
                r.z("tvTime");
                view2 = null;
            }
            view2.setVisibility(0);
            String string = this.d.getString(R.string.medal_out_time, new Object[]{TimeUtils.getDateTimeString(medalDetailInfo.getTime(), "yyyy-MM-dd")});
            r.g(string, "getString(...)");
            TextView textView3 = this.i;
            if (textView3 == null) {
                r.z("tvTime");
                textView3 = null;
            }
            textView3.setText(string);
        }
        if (TextUtils.isEmpty(medalDetailInfo.getVggUrl())) {
            ImageView imageView = this.g;
            if (imageView == null) {
                r.z("ivMedal");
                imageView = null;
            }
            h.a0(imageView, medalDetailInfo.getUrl(), 0, 2, (Object) null);
            return;
        }
        int dimensionPixelOffset = (int) (((double) getResources().getDimensionPixelOffset(R.dimen.dp_200)) * 0.5d);
        SVGAImageView sVGAImageView2 = this.g;
        if (sVGAImageView2 == null) {
            r.z("ivMedal");
            sVGAImageView = null;
        } else {
            sVGAImageView = sVGAImageView2;
        }
        SVGAExtKt.loadValueWithDynamic$default(sVGAImageView, medalDetailInfo.getMedalCustomize(), medalDetailInfo.getVggUrl(), true, (SVGAParserManager.SVGAParserManagerCallback) null, dimensionPixelOffset, dimensionPixelOffset, 0, 72, (Object) null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        SVGAImageView sVGAImageView = this.g;
        if (sVGAImageView == null) {
            r.z("ivMedal");
            sVGAImageView = null;
        }
        SVGAExtKt.release$default(sVGAImageView, false, 1, (Object) null);
    }
}