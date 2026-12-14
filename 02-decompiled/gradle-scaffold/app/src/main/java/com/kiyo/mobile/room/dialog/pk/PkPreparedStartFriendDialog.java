package com.kiyo.mobile.room.dialog.pk;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment;
import com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import sa.c;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartFriendItemFragment, PkPreparedStartFriendDialog, pkPreparedStartFriendDialog, pkPreparedStartFriendItemFragmentA, pkPreparedStartFriendItemFragmentA2
 */

public final class PkPreparedStartFriendDialog extends BaseCustomDialogFragment implements c.a, c9.a {
    private View b;
    private AppCompatImageView c;
    private MagicIndicator d;
    private com.juxiao.androidx.international.widget.viewpager.c e;
    private final v f = new v();
    private final f g;
    private final f h;
    static final /* synthetic */ j[] j = {u.f(new MutablePropertyReference1Impl(PkPreparedStartFriendDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0))};
    public static final a i = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkPreparedStartFriendDialog a() {
            return new PkPreparedStartFriendDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            c9.a aVarX5 = PkPreparedStartFriendDialog.this.X5();
            if (aVarX5 != null) {
                aVarX5.E3();
            }
            PkPreparedStartFriendDialog.this.dismiss();
        }
    }

    public PkPreparedStartFriendDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = g.a(lazyThreadSafetyMode, new vh.a() { // from class: l9.j
            public final Object invoke() {
                return PkPreparedStartFriendDialog.a6(this.a);
            }
        });
        this.h = g.a(lazyThreadSafetyMode, new vh.a() { // from class: l9.k
            public final Object invoke() {
                return PkPreparedStartFriendDialog.U5(this.a);
            }
        });
    }

    public static final ArrayList U5(PkPreparedStartFriendDialog pkPreparedStartFriendDialog) {
        ArrayList arrayList = new ArrayList(2);
        PkPreparedStartFriendItemFragment.a aVar = PkPreparedStartFriendItemFragment.i;
        PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragmentA = aVar.a(true);
        pkPreparedStartFriendItemFragmentA.e6(pkPreparedStartFriendDialog);
        arrayList.add(pkPreparedStartFriendItemFragmentA);
        PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragmentA2 = aVar.a(false);
        pkPreparedStartFriendItemFragmentA2.e6(pkPreparedStartFriendDialog);
        arrayList.add(pkPreparedStartFriendItemFragmentA2);
        return arrayList;
    }

    private final ArrayList V5() {
        return (ArrayList) this.h.getValue();
    }

    private final List W5() {
        return (List) this.g.getValue();
    }

    public final c9.a X5() {
        return (c9.a) this.f.a(this, j[0]);
    }

    public static final void Y5(PkPreparedStartFriendDialog pkPreparedStartFriendDialog, View view) {
        pkPreparedStartFriendDialog.dismiss();
    }

    private final void Z5(c9.a aVar) {
        this.f.b(this, j[0], aVar);
    }

    public static final ArrayList a6(PkPreparedStartFriendDialog pkPreparedStartFriendDialog) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, pkPreparedStartFriendDialog.getString(R.string.pk_friends)));
        arrayList.add(new TabInfo(2, pkPreparedStartFriendDialog.getString(R.string.pk_agency)));
        return arrayList;
    }

    @Override // c9.a
    public void E3() {
        c9.a.C٠٠٠٢a.h(this);
    }

    protected void G5(View view) {
        this.b = view != null ? view.findViewById(R.id.blank_close) : null;
        this.c = view != null ? (AppCompatImageView) view.findViewById(R.id.iv_back) : null;
        this.d = view != null ? (MagicIndicator) view.findViewById(R.id.magic_indicator) : null;
        this.e = view != null ? (com.juxiao.androidx.international.widget.viewpager.c) view.findViewById(R.id.viewpager) : null;
    }

    @Override // c9.a
    public void H0() {
        c9.a.C٠٠٠٢a.f(this);
    }

    protected int J5() {
        return R.layout.dialog_layout_pk_prepared_start_friend;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        View view = this.b;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: l9.l
                public final void onClick(View view2) {
                    PkPreparedStartFriendDialog.Y5(this.a, view2);
                }
            });
        }
        AppCompatImageView appCompatImageView = this.c;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new b());
        }
    }

    @Override // c9.a
    public void M2() {
        c9.a.C٠٠٠٢a.e(this);
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    @Override // c9.a
    public void Q0(HomeRoom homeRoom) {
        c9.a.C٠٠٠٢a.a(this, homeRoom);
    }

    public final void T5(c9.a aVar) {
        Z5(aVar);
    }

    @Override // sa.c.a
    public void a(int i2) {
        com.juxiao.androidx.international.widget.viewpager.c cVar = this.e;
        if (cVar != null) {
            cVar.setCurrentItem(i2, true);
        }
    }

    @Override // c9.a
    public void d3() {
        c9.a.C٠٠٠٢a.d(this);
    }

    @Override // c9.a
    public void i0() {
        c9.a.C٠٠٠٢a.c(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected void initiate() {
        MagicIndicator magicIndicator = this.d;
        if (magicIndicator != null) {
            rc.b bVar = new rc.b(getContext());
            c cVar = new c(W5());
            cVar.p(this);
            cVar.o(R.color.white_alpha_50);
            cVar.j(R.color.white);
            cVar.q(R.color.white);
            cVar.k(20.0f);
            cVar.m(13.0f);
            bVar.setAdapter(cVar);
            magicIndicator.setNavigator(bVar);
        }
        com.juxiao.androidx.international.widget.viewpager.c cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.setAdapter(new v6.b(getChildFragmentManager(), V5()));
            cVar2.setOffscreenPageLimit(W5().size());
        }
        oc.c.a(this.d, this.e);
    }

    @Override // c9.a
    public void s3() {
        c9.a.C٠٠٠٢a.g(this);
    }

    @Override // c9.a
    public void s4(HomeRoom homeRoom) {
        c9.a.C٠٠٠٢a.b(this, homeRoom);
    }

    @Override // c9.a
    public void y4(HomeRoom homeRoom) {
        r.h(homeRoom, "homeRoom");
        c9.a aVarX5 = X5();
        if (aVarX5 != null) {
            aVarX5.y4(homeRoom);
        }
        dismiss();
    }
}