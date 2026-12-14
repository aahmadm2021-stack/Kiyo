package com.kiyo.mobile.room.dialog.pk;

import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vf.g;

@lf.b(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartDialog, pkPreparedStartDialog
 */
public final class PkPreparedStartDialog extends BaseMvpListStatusDialogFragment<PkItemInfoAdapter, com.kiyo.mobile.room.presenter.video.b, PkViewPresenter> implements com.kiyo.mobile.room.presenter.video.b {
    private View n;
    private AppCompatTextView o;
    private DrawableTextView p;
    private DrawableTextView q;
    private final v r = new v();
    static final /* synthetic */ j[] t = {u.f(new MutablePropertyReference1Impl(PkPreparedStartDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0))};
    public static final a s = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkPreparedStartDialog a() {
            return new PkPreparedStartDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            c9.a aVarM6 = PkPreparedStartDialog.this.m6();
            if (aVarM6 != null) {
                aVarM6.d3();
            }
            PkPreparedStartDialog.this.dismiss();
        }
    }

    public static final class c extends qf.c {
        c() {
        }

        public void singleClick(View view) {
            c9.a aVarM6 = PkPreparedStartDialog.this.m6();
            if (aVarM6 != null) {
                aVarM6.M2();
            }
            PkPreparedStartDialog.this.dismiss();
        }
    }

    public static final class d extends qf.c {
        d() {
        }

        public void singleClick(View view) {
            c9.a aVarM6 = PkPreparedStartDialog.this.m6();
            if (aVarM6 != null) {
                aVarM6.i0();
            }
            PkPreparedStartDialog.this.dismiss();
        }
    }

    public final c9.a m6() {
        return (c9.a) this.r.a(this, t[0]);
    }

    public static final void o6(PkPreparedStartDialog pkPreparedStartDialog, View view) {
        pkPreparedStartDialog.dismiss();
    }

    private final void p6(final HomeRoom homeRoom) {
        getDialogManager().z(getString(R.string.pk_prepared_start_invite_tips, new Object[]{homeRoom.getNick()}), true, new g.c() { // from class: l9.i
            public final void a() {
                PkPreparedStartDialog.q6(this.a, homeRoom);
            }
        });
    }

    public static final void q6(PkPreparedStartDialog pkPreparedStartDialog, HomeRoom homeRoom) {
        c9.a aVarM6 = pkPreparedStartDialog.m6();
        if (aVarM6 != null) {
            aVarM6.y4(homeRoom);
        }
        pkPreparedStartDialog.dismiss();
    }

    private final void r6(c9.a aVar) {
        this.r.b(this, t[0], aVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_pk_prepared_start;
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

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        getMvpPresenter().e(W5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        View view = this.n;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: l9.h
                public final void onClick(View view2) {
                    PkPreparedStartDialog.o6(this.a, view2);
                }
            });
        }
        AppCompatTextView appCompatTextView = this.o;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new b());
        }
        DrawableTextView drawableTextView = this.p;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new c());
        }
        DrawableTextView drawableTextView2 = this.q;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new d());
        }
        this.i.setOnItemClickListener(this);
        this.i.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        this.n = view.findViewById(R.id.blank_close);
        this.o = view.findViewById(R.id.tv_rule);
        this.p = view.findViewById(R.id.tv_pk_random);
        this.q = view.findViewById(R.id.tv_pk_friends);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().e(W5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().e(W5());
    }

    public final void l6(c9.a aVar) {
        r6(aVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public PkItemInfoAdapter X5() {
        return new PkItemInfoAdapter(0, 1, null);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        c9.a aVarM6 = m6();
        if (aVarM6 != null) {
            aVarM6.s3();
        }
        r6(null);
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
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
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_search) {
            c9.a aVarM6 = m6();
            if (aVarM6 != null) {
                aVarM6.H0();
            }
            dismiss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_invite_pk) {
            p6(homeRoom);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomInfo roomInfo;
        super.onItemClick(baseQuickAdapter, view, i);
        if (c6()) {
            return;
        }
        List data = this.i.getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomInfo = (HomeRoom) data.get(i)) == null) {
            return;
        }
        RoomInfo roomInfo2 = ((HomeRoom) roomInfo).itemType != 1 ? roomInfo : null;
        if (roomInfo2 != null) {
            h.c(this.d, roomInfo2.getUid());
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.b
    public void x2(ArrayList arrayList) {
        R5(arrayList);
    }
}