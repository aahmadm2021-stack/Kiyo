package com.kiyo.mobile.ui.home.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.h0;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.home.adpater.ThankLetterRewardAdapter;
import com.kiyo.mobile.ui.home.dialog.LetterDetailDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogLetter2Binding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.erban.libcommon.widget.image.RtlImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.home.LetterInfo;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;
import vh.l;

public final class LetterDetailDialog extends BaseCustomDialogFragment {
    private LetterInfo c;
    static final /* synthetic */ j[] j = {u.i(new PropertyReference1Impl(LetterDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogLetter2Binding;", 0))};
    public static final a i = new a(null);
    private final e b = new e(new b(this));
    private ThankLetterRewardAdapter d = new ThankLetterRewardAdapter(R.layout.item_letter_gift_s1);
    private int e = c0.a(54.0f);
    private int f = c0.a(49.0f);
    private int g = f.e(h0.a()) - c0.a(120.0f);
    private int h = c0.a(60.0f);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = LayoutDialogLetter2Binding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (LayoutDialogLetter2Binding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.LayoutDialogLetter2Binding");
        }
    }

    private final LayoutDialogLetter2Binding T5() {
        return (LayoutDialogLetter2Binding) this.b.c(this, j[0]);
    }

    public static final q U5(final LetterDetailDialog letterDetailDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: ta.g
            public final Object invoke(Object obj) {
                return LetterDetailDialog.V5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q V5(LetterDetailDialog letterDetailDialog, View view) {
        letterDetailDialog.dismiss();
        return q.a;
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            LetterInfo parcelable = bundle.getParcelable("LETTER_INFO");
            this.c = parcelable;
            if (parcelable == null) {
                dismiss();
                q qVar = q.a;
            }
        }
    }

    protected void G5(View view) {
        com.tongdaxing.erban.libcommon.ext.b.l(T5().g2);
        T5().g2GiftList.setAdapter(this.d);
        T5().g2Btn.setText(getString(R.string.confirm));
    }

    protected int J5() {
        return R.layout.layout_dialog_letter_2;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        com.tongdaxing.erban.libcommon.ext.b.k(T5().g2Btn, new l() { // from class: ta.f
            public final Object invoke(Object obj) {
                return LetterDetailDialog.U5(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    protected void initiate() {
        LetterInfo letterInfo = this.c;
        if (letterInfo == null) {
            dismiss();
            q qVar = q.a;
            return;
        }
        RtlImageView rtlImageView = T5().g2Bg;
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        h.t(rtlImageView, appGlobalVariable.getResourceOnlinePathById("bg_letter_" + letterInfo.getLetterType() + "_2"));
        h.t(T5().g2Title, appGlobalVariable.getResourceOnlinePathById("ic_letter_title_" + letterInfo.getLetterType() + "_1"));
        final List awardList = letterInfo.getAwardList();
        this.d.setNewData(awardList);
        LayoutDialogLetter2Binding layoutDialogLetter2BindingT5 = T5();
        RecyclerView recyclerView = layoutDialogLetter2BindingT5.g2GiftList;
        final Context context = getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.kiyo.mobile.ui.home.dialog.LetterDetailDialog$initiate$1$1$1
            public boolean canScrollHorizontally() {
                return this.a.g < this.a.f * awardList.size();
            }

            public boolean canScrollVertically() {
                return false;
            }
        });
        if (this.g - (this.f * awardList.size()) >= this.e) {
            ImageView imageView = layoutDialogLetter2BindingT5.g2GiftIcon;
            ViewGroup.MarginLayoutParams layoutParams = imageView.getLayoutParams();
            r.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
            marginLayoutParams.setMarginStart(this.h + (awardList.size() * this.f));
            imageView.setLayoutParams(marginLayoutParams);
            com.tongdaxing.erban.libcommon.ext.b.l(imageView);
            r.e(imageView);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(layoutDialogLetter2BindingT5.g2GiftIcon);
        }
        TextView textView = layoutDialogLetter2BindingT5.g2Content1;
        String preface = letterInfo.getPreface();
        r.g(preface, "getPreface(...)");
        String name = letterInfo.getName();
        r.g(name, "getName(...)");
        textView.setText(Html.fromHtml(kotlin.text.q.M(preface, name, "<b>" + letterInfo.getName() + "</b>", false, 4, (Object) null)));
        layoutDialogLetter2BindingT5.g2Content2.setText(letterInfo.getContent());
        layoutDialogLetter2BindingT5.g2Content3.setText(letterInfo.getSubContent());
        layoutDialogLetter2BindingT5.g2Sign.setText(letterInfo.getRemark());
        com.tongdaxing.erban.libcommon.ext.b.l(layoutDialogLetter2BindingT5.g2);
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}