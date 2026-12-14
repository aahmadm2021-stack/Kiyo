package com.kiyo.mobile.ui.widget.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.widget.dialog.CommonSelectPopupDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutCommonSelectPopupDialogBinding;
import com.tongdaxing.xchat_core.bean.CommonSelectPopupInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public class CommonSelectPopupDialog extends BaseCustomDialogFragment {
    private CommonSelectPopupInfo c;
    private lc.e e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(CommonSelectPopupDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/LayoutCommonSelectPopupDialogBinding;", 0))};
    public static final a f = new a(null);
    private final com.tongdaxing.erban.libcommon.ext.e b = new com.tongdaxing.erban.libcommon.ext.e(new e(this));
    private int d = -1;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final CommonSelectPopupDialog a(CommonSelectPopupInfo commonSelectPopupInfo) {
            r.h(commonSelectPopupInfo, "data");
            CommonSelectPopupDialog commonSelectPopupDialog = new CommonSelectPopupDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", commonSelectPopupInfo);
            commonSelectPopupDialog.setArguments(bundle);
            return commonSelectPopupDialog;
        }

        private a() {
        }
    }

    static final class b extends RecyclerView.ViewHolder {
        private final DrawableTextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DrawableTextView drawableTextView) {
            super(drawableTextView);
            r.h(drawableTextView, "view");
            this.a = drawableTextView;
        }

        public final DrawableTextView b() {
            return this.a;
        }
    }

    public static final class c extends RecyclerView.ItemDecoration {
        final /* synthetic */ int a;

        c(int i) {
            this.a = i;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            r.h(rect, "outRect");
            r.h(view, "view");
            r.h(recyclerView, "parent");
            r.h(state, "state");
            super.getItemOffsets(rect, view, recyclerView, state);
            if (recyclerView.getChildAdapterPosition(view) > 0) {
                rect.top = this.a;
            }
        }
    }

    public static final class d extends RecyclerView.Adapter {
        final /* synthetic */ RecyclerView a;
        final /* synthetic */ CommonSelectPopupDialog b;

        d(RecyclerView recyclerView, CommonSelectPopupDialog commonSelectPopupDialog) {
            this.a = recyclerView;
            this.b = commonSelectPopupDialog;
        }

        public static final void g(CommonSelectPopupDialog commonSelectPopupDialog, b bVar, d dVar, View view) {
            int i = commonSelectPopupDialog.d;
            commonSelectPopupDialog.d = bVar.getAdapterPosition();
            commonSelectPopupDialog.X5().btOk.setAlpha(1.0f);
            dVar.notifyItemChanged(i);
            dVar.notifyItemChanged(commonSelectPopupDialog.d);
        }

        public void onBindViewHolder(final b bVar, int i) {
            int[] itemIds;
            r.h(bVar, "holder");
            Context context = this.a.getContext();
            if (context == null) {
                return;
            }
            DrawableTextView drawableTextViewB = bVar.b();
            final CommonSelectPopupDialog commonSelectPopupDialog = this.b;
            drawableTextViewB.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.widget.dialog.a
                public final void onClick(View view) {
                    CommonSelectPopupDialog.d.g(commonSelectPopupDialog, bVar, this, view);
                }
            });
            CommonSelectPopupInfo commonSelectPopupInfo = this.b.c;
            int i2 = (commonSelectPopupInfo == null || (itemIds = commonSelectPopupInfo.getItemIds()) == null) ? 0 : itemIds[bVar.getAdapterPosition()];
            bVar.b().setText(i2 > 0 ? this.b.getString(i2) : "");
            if (bVar.getAdapterPosition() == this.b.d) {
                bVar.b().setTextColor(androidx.core.content.a.getColor(context, R.color.color_ffff4746));
                bVar.b().setSelected(true);
            } else {
                bVar.b().setTextColor(androidx.core.content.a.getColor(context, R.color.color_black_ff666666));
                bVar.b().setSelected(false);
            }
        }

        public int getItemCount() {
            int[] itemIds;
            CommonSelectPopupInfo commonSelectPopupInfo = this.b.c;
            if (commonSelectPopupInfo == null || (itemIds = commonSelectPopupInfo.getItemIds()) == null) {
                return 0;
            }
            return itemIds.length;
        }

        public b onCreateViewHolder(ViewGroup viewGroup, int i) {
            r.h(viewGroup, "parent");
            DrawableTextView drawableTextViewInflate = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_item_select_popup, viewGroup, false);
            r.f(drawableTextViewInflate, "null cannot be cast to non-null type com.juxiao.androidx.widget.DrawableTextView");
            return new b(drawableTextViewInflate);
        }
    }

    public static final class e implements vh.a {
        final /* synthetic */ Fragment a;

        public e(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = LayoutCommonSelectPopupDialogBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (LayoutCommonSelectPopupDialogBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.LayoutCommonSelectPopupDialogBinding");
        }
    }

    public final LayoutCommonSelectPopupDialogBinding X5() {
        return (LayoutCommonSelectPopupDialogBinding) this.b.c(this, g[0]);
    }

    public static final void Y5(CommonSelectPopupDialog commonSelectPopupDialog, View view) {
        commonSelectPopupDialog.dismiss();
    }

    public static final void Z5(CommonSelectPopupDialog commonSelectPopupDialog, View view) {
        commonSelectPopupDialog.dismiss();
    }

    public static final void a6(CommonSelectPopupDialog commonSelectPopupDialog, View view) {
        lc.e eVar = commonSelectPopupDialog.e;
        if (eVar != null) {
            int i = commonSelectPopupDialog.d;
            if (i <= -1) {
                eVar = null;
            }
            if (eVar != null) {
                eVar.a(i);
            }
        }
    }

    protected void E5(Bundle bundle) {
        this.c = bundle != null ? (CommonSelectPopupInfo) bundle.getParcelable("data") : null;
    }

    protected void G5(View view) {
        Resources resources;
        RecyclerView recyclerView = X5().rvItem;
        Context context = recyclerView.getContext();
        recyclerView.addItemDecoration(new c((context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelOffset(R.dimen.dp_6)));
        recyclerView.setAdapter(new d(recyclerView, this));
    }

    protected int J5() {
        return R.layout.layout_common_select_popup_dialog;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        X5().blank.setOnClickListener(new View.OnClickListener() { // from class: lc.b
            public final void onClick(View view) {
                CommonSelectPopupDialog.Y5(this.a, view);
            }
        });
        X5().btCancel.setOnClickListener(new View.OnClickListener() { // from class: lc.c
            public final void onClick(View view) {
                CommonSelectPopupDialog.Z5(this.a, view);
            }
        });
        X5().btOk.setOnClickListener(new View.OnClickListener() { // from class: lc.d
            public final void onClick(View view) {
                CommonSelectPopupDialog.a6(this.a, view);
            }
        });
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
            Dimens dimens = Dimens.INSTANCE;
            if (dimens.getDecorViewPaddingBottom() > 0) {
                window.setLayout(-1, -1);
            } else {
                window.setLayout(-1, dimens.getScreenHeight());
            }
        }
    }

    public final void W5(lc.e eVar) {
        this.e = eVar;
    }

    protected void initiate() {
        CommonSelectPopupInfo commonSelectPopupInfo = this.c;
        if (commonSelectPopupInfo == null) {
            dismiss();
            return;
        }
        X5().tvTitle.setText(commonSelectPopupInfo.getTitle());
        X5().tvMessage.setText(commonSelectPopupInfo.getMessage());
        X5().btOk.setText(commonSelectPopupInfo.getOkBtnText());
        X5().btCancel.setText(commonSelectPopupInfo.getCancelBtnText());
    }
}