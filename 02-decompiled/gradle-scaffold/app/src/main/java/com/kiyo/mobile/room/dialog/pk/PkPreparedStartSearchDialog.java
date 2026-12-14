package com.kiyo.mobile.room.dialog.pk;

import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import qf.c;

@lf.b(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartSearchDialog, pkPreparedStartSearchDialog
 */
public final class PkPreparedStartSearchDialog extends BaseMvpListStatusDialogFragment<PkItemInfoAdapter, com.kiyo.mobile.room.presenter.video.b, PkViewPresenter> implements com.kiyo.mobile.room.presenter.video.b {
    private View n;
    private AppCompatEditText o;
    private AppCompatTextView p;
    private final v q = new v();
    private final f r = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: l9.m
        public final Object invoke() {
            return PkPreparedStartSearchDialog.p6();
        }
    });
    static final /* synthetic */ j[] t = {u.f(new MutablePropertyReference1Impl(PkPreparedStartSearchDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0))};
    public static final a s = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkPreparedStartSearchDialog a() {
            return new PkPreparedStartSearchDialog();
        }

        private a() {
        }
    }

    public static final class b extends c {
        b() {
        }

        public void singleClick(View view) {
            c9.a aVarR6 = PkPreparedStartSearchDialog.this.r6();
            if (aVarR6 != null) {
                aVarR6.E3();
            }
            View view2 = PkPreparedStartSearchDialog.this.o;
            if (view2 != null) {
                PkPreparedStartSearchDialog.this.E5(view2);
            }
            PkPreparedStartSearchDialog.this.dismiss();
        }
    }

    public static final Handler p6() {
        return new Handler(Looper.getMainLooper());
    }

    private final Handler q6() {
        return (Handler) this.r.getValue();
    }

    public final c9.a r6() {
        return (c9.a) this.q.a(this, t[0]);
    }

    public static final boolean t6(PkPreparedStartSearchDialog pkPreparedStartSearchDialog, TextView textView, int i, KeyEvent keyEvent) {
        String string;
        Editable text;
        if (i == 3) {
            pkPreparedStartSearchDialog.g.setRefreshing(true);
            PkViewPresenter mvpPresenter = pkPreparedStartSearchDialog.getMvpPresenter();
            AppCompatEditText appCompatEditText = pkPreparedStartSearchDialog.o;
            if (appCompatEditText == null || (text = appCompatEditText.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            mvpPresenter.g(string);
            AppCompatEditText appCompatEditText2 = pkPreparedStartSearchDialog.o;
            if (appCompatEditText2 != null) {
                pkPreparedStartSearchDialog.E5(appCompatEditText2);
            }
        }
        return i == 3;
    }

    public static final void u6(PkPreparedStartSearchDialog pkPreparedStartSearchDialog, View view) {
        pkPreparedStartSearchDialog.dismiss();
    }

    public static final void v6(PkPreparedStartSearchDialog pkPreparedStartSearchDialog, HomeRoom homeRoom) {
        c9.a aVarR6 = pkPreparedStartSearchDialog.r6();
        if (aVarR6 != null) {
            aVarR6.y4(homeRoom);
        }
        pkPreparedStartSearchDialog.dismiss();
    }

    private final void w6(c9.a aVar) {
        this.q.b(this, t[0], aVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_pk_prepared_start_search;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    @Override // com.kiyo.mobile.room.presenter.video.b
    public void U(List list) {
        R5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean V5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        AppCompatEditText appCompatEditText = this.o;
        if (appCompatEditText != null) {
            appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: l9.n
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return PkPreparedStartSearchDialog.t6(this.a, textView, i, keyEvent);
                }
            });
        }
        AppCompatTextView appCompatTextView = this.p;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new b());
        }
        View view = this.n;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: l9.o
                public final void onClick(View view2) {
                    PkPreparedStartSearchDialog.u6(this.a, view2);
                }
            });
        }
        this.i.setOnItemClickListener(this);
        this.i.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        this.n = view.findViewById(R.id.blank_close);
        this.o = view.findViewById(R.id.input_edit);
        this.p = view.findViewById(R.id.tv_cancel);
    }

    public final void o6(c9.a aVar) {
        w6(aVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        q6().removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final HomeRoom homeRoom;
        if (c6()) {
            return;
        }
        List data = this.i.getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        getDialogManager().z(getString(R.string.pk_prepared_start_invite_tips, new Object[]{homeRoom.getNick()}), true, new vf.g.c() { // from class: l9.p
            public final void a() {
                PkPreparedStartSearchDialog.v6(this.a, homeRoom);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (c6()) {
            return;
        }
        List data = this.i.getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        h.c(this.d, homeRoom.getUid());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public PkItemInfoAdapter X5() {
        return new PkItemInfoAdapter(1);
    }
}