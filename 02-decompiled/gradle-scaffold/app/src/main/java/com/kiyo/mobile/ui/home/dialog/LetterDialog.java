package com.kiyo.mobile.ui.home.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.home.adpater.ThankLetterRewardAdapter;
import com.kiyo.mobile.ui.home.dialog.LetterDialog;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogLetter2Binding;
import com.tongdaxing.erban.databinding.LayoutDialogLetter3Binding;
import com.tongdaxing.erban.databinding.LayoutDialogLetterBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.erban.libcommon.widget.image.RtlImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.home.LetterInfo;
import com.tongdaxing.xchat_core.bean.home.LetterRewardInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;
import vh.l;

public final class LetterDialog extends BaseCustomDialogFragment implements BaseQuickAdapter.OnItemClickListener {
    private ArrayList c;
    private int d;
    static final /* synthetic */ j[] m = {u.i(new PropertyReference1Impl(LetterDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogLetterBinding;", 0))};
    public static final a l = new a(null);
    private final e b = new e(new b(this));
    private ThankLetterRewardAdapter e = new ThankLetterRewardAdapter(R.layout.item_letter_gift_s1);
    private ThankLetterRewardAdapter f = new ThankLetterRewardAdapter(R.layout.item_letter_gift_s2);
    private int g = c0.a(54.0f);
    private int h = c0.a(49.0f);
    private int i = c0.a(60.0f);
    private int j = f.e(h0.a()) - c0.a(120.0f);
    private int k = c0.a(60.0f);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LetterDialog a(ArrayList arrayList) {
            r.h(arrayList, "dataList");
            LetterDialog letterDialog = new LetterDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("LETTER_LIST", arrayList);
            letterDialog.setArguments(bundle);
            return letterDialog;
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
            Object objInvoke = LayoutDialogLetterBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (LayoutDialogLetterBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.LayoutDialogLetterBinding");
        }
    }

    private final LayoutDialogLetterBinding c6() {
        return (LayoutDialogLetterBinding) this.b.c(this, m[0]);
    }

    public static final q f6(final LetterDialog letterDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: ta.q
            public final Object invoke(Object obj) {
                return LetterDialog.g6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q g6(LetterDialog letterDialog, View view) {
        letterDialog.c6().ivRewardDetail.v();
        return q.a;
    }

    public static final q h6(final LetterDialog letterDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: ta.m
            public final Object invoke(Object obj) {
                return LetterDialog.i6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q i6(LetterDialog letterDialog, View view) {
        letterDialog.c6().ivRewardDetailFullscreen.v();
        return q.a;
    }

    public static final q j6(final LetterDialog letterDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: ta.o
            public final Object invoke(Object obj) {
                return LetterDialog.k6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q k6(LetterDialog letterDialog, View view) {
        letterDialog.p6(1);
        return q.a;
    }

    public static final q l6(final LetterDialog letterDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: ta.p
            public final Object invoke(Object obj) {
                return LetterDialog.m6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q m6(LetterDialog letterDialog, View view) {
        letterDialog.p6(2);
        return q.a;
    }

    public static final q n6(final LetterDialog letterDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: ta.n
            public final Object invoke(Object obj) {
                return LetterDialog.o6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public static final q o6(LetterDialog letterDialog, View view) {
        ArrayList arrayList = letterDialog.c;
        if (arrayList == null) {
            letterDialog.dismiss();
        } else {
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                int i = letterDialog.d + 1;
                letterDialog.d = i;
                if (i < arrayList.size()) {
                    letterDialog.e6(((LetterInfo) arrayList.get(letterDialog.d)).getLetterType());
                    letterDialog.p6(1);
                } else {
                    letterDialog.dismiss();
                }
            } else {
                letterDialog.dismiss();
            }
        }
        return q.a;
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("LETTER_LIST");
            this.c = parcelableArrayList;
            if (parcelableArrayList != null) {
                if (parcelableArrayList.isEmpty()) {
                    parcelableArrayList = null;
                }
                if (parcelableArrayList != null) {
                    return;
                }
            }
            dismiss();
            q qVar = q.a;
        }
    }

    protected void G5(View view) {
        c6().letter2.g2GiftList.setAdapter(this.e);
        c6().letter3.g3GiftList.setAdapter(this.f);
        this.e.setOnItemClickListener(this);
        this.f.setOnItemClickListener(this);
        c6().letter2.g2Btn.setText(getString(R.string.thank_letter_receive));
    }

    protected int J5() {
        return R.layout.layout_dialog_letter;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        com.tongdaxing.erban.libcommon.ext.b.k(c6().letter1.g1Btn, new l() { // from class: ta.h
            public final Object invoke(Object obj) {
                return LetterDialog.j6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(c6().letter2.g2Btn, new l() { // from class: ta.i
            public final Object invoke(Object obj) {
                return LetterDialog.l6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(c6().letter3.g3Btn, new l() { // from class: ta.j
            public final Object invoke(Object obj) {
                return LetterDialog.n6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(c6().ivRewardDetail, new l() { // from class: ta.k
            public final Object invoke(Object obj) {
                return LetterDialog.f6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(c6().ivRewardDetailFullscreen, new l() { // from class: ta.l
            public final Object invoke(Object obj) {
                return LetterDialog.h6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    public final void d6(LetterRewardInfo letterRewardInfo) throws UnsupportedOperationException {
        String vapUrl;
        if (letterRewardInfo != null) {
            String vggUrl = letterRewardInfo.getVggUrl();
            if ((vggUrl == null || vggUrl.length() == 0) && ((vapUrl = letterRewardInfo.getVapUrl()) == null || vapUrl.length() == 0)) {
                c6().ivRewardDetail.v();
                c6().ivRewardDetailFullscreen.v();
            } else if (r.c(letterRewardInfo.getType(), "CAR") || r.c(letterRewardInfo.getType(), "PACKAGE_GIFT")) {
                com.tongdaxing.erban.libcommon.ext.b.l(c6().ivRewardDetailFullscreen);
                AnimationPlayerView.x(c6().ivRewardDetailFullscreen, letterRewardInfo.getVapUrl(), letterRewardInfo.getVggUrl(), null, null, null, 28, null);
                c6().ivRewardDetail.v();
            } else {
                com.tongdaxing.erban.libcommon.ext.b.l(c6().ivRewardDetail);
                AnimationPlayerView.x(c6().ivRewardDetail, letterRewardInfo.getVapUrl(), letterRewardInfo.getVggUrl(), null, null, null, 28, null);
                c6().ivRewardDetailFullscreen.v();
            }
        }
    }

    public final void e6(int i) {
        c6().letter1.g1Bg.setImageDrawable((Drawable) null);
        c6().letter2.g2Bg.setImageDrawable((Drawable) null);
        c6().letter3.g3Bg.setImageDrawable((Drawable) null);
        c6().letter2.g2Title.setImageDrawable((Drawable) null);
        c6().letter3.g3Title.setImageDrawable((Drawable) null);
        RtlImageView rtlImageView = c6().letter1.g1Bg;
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        h.t(rtlImageView, appGlobalVariable.getResourceOnlinePathById("bg_letter_" + i + "_1"));
        h.t(c6().letter2.g2Bg, appGlobalVariable.getResourceOnlinePathById("bg_letter_" + i + "_2"));
        h.t(c6().letter3.g3Bg, appGlobalVariable.getResourceOnlinePathById("bg_letter_" + i + "_3"));
        h.t(c6().letter2.g2Title, appGlobalVariable.getResourceOnlinePathById("ic_letter_title_" + i + "_1"));
        h.t(c6().letter3.g3Title, appGlobalVariable.getResourceOnlinePathById("ic_letter_title_" + i + "_2"));
    }

    protected void initiate() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                e6(((LetterInfo) arrayList.get(this.d)).getLetterType());
                p6(0);
                return;
            }
        }
        dismiss();
    }

    public void onDestroyView() {
        c6().ivRewardDetail.t();
        c6().ivRewardDetailFullscreen.t();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws UnsupportedOperationException {
        List data;
        if (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) {
            return;
        }
        if (data.size() <= i) {
            data = null;
        }
        if (data != null) {
            d6((LetterRewardInfo) data.get(i));
        }
    }

    public final void p6(int i) {
        ArrayList arrayList;
        if (i == 0) {
            com.tongdaxing.erban.libcommon.ext.b.l(c6().letter1.g1);
            com.tongdaxing.erban.libcommon.ext.b.h(c6().letter2.g2);
            com.tongdaxing.erban.libcommon.ext.b.h(c6().letter3.g3);
            this.e.setNewData((List) null);
            this.f.setNewData((List) null);
            return;
        }
        if (i != 1) {
            if (i == 2 && (arrayList = this.c) != null) {
                if (arrayList.isEmpty() || arrayList.size() <= this.d) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    com.tongdaxing.erban.libcommon.ext.b.h(c6().letter1.g1);
                    com.tongdaxing.erban.libcommon.ext.b.h(c6().letter2.g2);
                    final List awardList = ((LetterInfo) arrayList.get(this.d)).getAwardList();
                    LayoutDialogLetter3Binding layoutDialogLetter3Binding = c6().letter3;
                    RecyclerView recyclerView = layoutDialogLetter3Binding.g3GiftList;
                    final Context context = getContext();
                    recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.kiyo.mobile.ui.home.dialog.LetterDialog$showLetter$4$1$1
                        public boolean canScrollHorizontally() {
                            return this.a.j < this.a.i * awardList.size();
                        }

                        public boolean canScrollVertically() {
                            return false;
                        }
                    });
                    this.e.setNewData((List) null);
                    this.f.setNewData(awardList);
                    ArrayList arrayList2 = this.c;
                    if (arrayList2 != null) {
                        ArrayList arrayList3 = arrayList2.isEmpty() ? null : arrayList2;
                        if (arrayList3 != null) {
                            if (this.d + 1 < arrayList3.size()) {
                                layoutDialogLetter3Binding.g3Btn.setText(getString(R.string.next));
                            } else {
                                layoutDialogLetter3Binding.g3Btn.setText(getString(R.string.confirm));
                            }
                        }
                    }
                    com.tongdaxing.erban.libcommon.ext.b.l(layoutDialogLetter3Binding.g3);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList4 = this.c;
        if (arrayList4 != null) {
            if (arrayList4.isEmpty() || arrayList4.size() <= this.d) {
                arrayList4 = null;
            }
            if (arrayList4 != null) {
                com.tongdaxing.erban.libcommon.ext.b.h(c6().letter1.g1);
                Object obj = arrayList4.get(this.d);
                r.g(obj, "get(...)");
                LetterInfo letterInfo = (LetterInfo) obj;
                final List awardList2 = letterInfo.getAwardList();
                this.e.setNewData(awardList2);
                this.f.setNewData((List) null);
                LayoutDialogLetter2Binding layoutDialogLetter2Binding = c6().letter2;
                RecyclerView recyclerView2 = layoutDialogLetter2Binding.g2GiftList;
                final Context context2 = getContext();
                recyclerView2.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.kiyo.mobile.ui.home.dialog.LetterDialog$showLetter$2$1$1
                    public boolean canScrollHorizontally() {
                        return this.a.j < this.a.h * awardList2.size();
                    }

                    public boolean canScrollVertically() {
                        return false;
                    }
                });
                if (this.j - (this.h * awardList2.size()) >= this.g) {
                    ImageView imageView = layoutDialogLetter2Binding.g2GiftIcon;
                    ViewGroup.MarginLayoutParams layoutParams = imageView.getLayoutParams();
                    r.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
                    marginLayoutParams.setMarginStart(this.k + (awardList2.size() * this.h));
                    imageView.setLayoutParams(marginLayoutParams);
                    com.tongdaxing.erban.libcommon.ext.b.l(imageView);
                    r.e(imageView);
                } else {
                    com.tongdaxing.erban.libcommon.ext.b.h(layoutDialogLetter2Binding.g2GiftIcon);
                }
                TextView textView = layoutDialogLetter2Binding.g2Content1;
                String preface = letterInfo.getPreface();
                r.g(preface, "getPreface(...)");
                String name = letterInfo.getName();
                r.g(name, "getName(...)");
                textView.setText(Html.fromHtml(kotlin.text.q.M(preface, name, "<b>" + letterInfo.getName() + "</b>", false, 4, (Object) null)));
                layoutDialogLetter2Binding.g2Content2.setText(letterInfo.getContent());
                layoutDialogLetter2Binding.g2Content3.setText(letterInfo.getSubContent());
                layoutDialogLetter2Binding.g2Sign.setText(letterInfo.getRemark());
                com.tongdaxing.erban.libcommon.ext.b.l(layoutDialogLetter2Binding.g2);
                com.tongdaxing.erban.libcommon.ext.b.h(c6().letter3.g3);
            }
        }
    }
}