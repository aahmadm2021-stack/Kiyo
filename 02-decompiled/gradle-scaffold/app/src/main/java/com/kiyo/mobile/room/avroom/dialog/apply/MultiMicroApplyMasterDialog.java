package com.kiyo.mobile.room.avroom.dialog.apply;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment;
import com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogMultiMicroApplyBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import r7.t;
import sa.c;
import vh.l;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyMasterDialog, MultiMicroApplyListFragment, MultiMicroApplyMasterDialogDelegate, multiMicroApplyMasterDialog
 */

public final class MultiMicroApplyMasterDialog extends BaseCustomDialogFragment implements c.a {
    private int b;
    private int c = -2;
    private final v d = new v();
    private final com.hi.dhl.binding.databind.b e = new com.hi.dhl.binding.databind.b(LayoutDialogMultiMicroApplyBinding.class, this, (l) null, 4, (k) null);
    private final f f;
    private final f g;
    static final /* synthetic */ j[] i = {u.f(new MutablePropertyReference1Impl(MultiMicroApplyMasterDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/apply/MultiMicroApplyMasterDialogDelegate;", 0)), u.i(new PropertyReference1Impl(MultiMicroApplyMasterDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiMicroApplyBinding;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ MultiMicroApplyMasterDialog b(a aVar, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = -2;
            }
            return aVar.a(i, i2);
        }

        public final MultiMicroApplyMasterDialog a(int i, int i2) {
            MultiMicroApplyMasterDialog multiMicroApplyMasterDialog = new MultiMicroApplyMasterDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("ITEM_POSITION", i);
            bundle.putInt("INVITE_MICRO_POSITION", i2);
            multiMicroApplyMasterDialog.setArguments(bundle);
            return multiMicroApplyMasterDialog;
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            t tVarY5 = MultiMicroApplyMasterDialog.this.Y5();
            if (tVarY5 != null) {
                tVarY5.A0();
            }
            MultiMicroApplyMasterDialog.this.dismiss();
        }
    }

    public MultiMicroApplyMasterDialog() {
        vh.a aVar = new vh.a() { // from class: r7.r
            public final Object invoke() {
                return MultiMicroApplyMasterDialog.b6(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = g.a(lazyThreadSafetyMode, aVar);
        this.g = g.a(lazyThreadSafetyMode, new vh.a() { // from class: r7.s
            public final Object invoke() {
                return MultiMicroApplyMasterDialog.U5();
            }
        });
    }

    public static final ArrayList U5() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(MultiMicroApplyListFragment.j.a());
        arrayList.add(MultiMicroInviteListFragment.a.b(MultiMicroInviteListFragment.h, 0, 1, null));
        return arrayList;
    }

    private final List V5() {
        return (List) this.g.getValue();
    }

    private final List W5() {
        return (List) this.f.getValue();
    }

    private final LayoutDialogMultiMicroApplyBinding X5() {
        return (LayoutDialogMultiMicroApplyBinding) this.e.g(this, i[1]);
    }

    public final t Y5() {
        return (t) this.d.a(this, i[0]);
    }

    public static final void Z5(MultiMicroApplyMasterDialog multiMicroApplyMasterDialog, View view) {
        multiMicroApplyMasterDialog.dismiss();
    }

    private final void a6(t tVar) {
        this.d.b(this, i[0], tVar);
    }

    public static final ArrayList b6(MultiMicroApplyMasterDialog multiMicroApplyMasterDialog) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, multiMicroApplyMasterDialog.getString(R.string.queue)));
        arrayList.add(new TabInfo(2, multiMicroApplyMasterDialog.getString(R.string.invite_text)));
        return arrayList;
    }

    protected void E5(Bundle bundle) {
        this.b = bundle != null ? bundle.getInt("ITEM_POSITION", 0) : 0;
        this.c = bundle != null ? bundle.getInt("INVITE_MICRO_POSITION", -2) : -2;
    }

    protected void G5(View view) {
    }

    protected int J5() {
        return R.layout.layout_dialog_multi_micro_apply;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        X5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: r7.q
            public final void onClick(View view) {
                MultiMicroApplyMasterDialog.Z5(this.a, view);
            }
        });
        X5().ivSeatsSettings.setOnClickListener(new b());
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

    public final void T5(t tVar) {
        a6(tVar);
    }

    @Override // sa.c.a
    public void a(int i2) {
        X5().viewpager.setCurrentItem(i2, true);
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
        MagicIndicator magicIndicator = X5().magicIndicator;
        rc.b bVar = new rc.b(getContext());
        c cVar = new c(W5());
        cVar.p(this);
        cVar.o(R.color.color_80333333);
        cVar.j(R.color.color_FFFF6F00);
        cVar.q(R.color.color_FFFF6F00);
        cVar.k(20.0f);
        cVar.l(0.0f);
        cVar.s(Typeface.defaultFromStyle(1));
        cVar.r(18);
        bVar.setAdapter(cVar);
        magicIndicator.setNavigator(bVar);
        RtlViewPagerFixed rtlViewPagerFixed = X5().viewpager;
        rtlViewPagerFixed.setAdapter(new v6.b(getChildFragmentManager(), V5()));
        rtlViewPagerFixed.setCurrentItem(this.b, true);
        rtlViewPagerFixed.setOffscreenPageLimit(W5().size());
        pc.a navigator = X5().magicIndicator.getNavigator();
        if (navigator != null) {
            navigator.onPageSelected(this.b);
        }
        oc.c.a(X5().magicIndicator, X5().viewpager);
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onHideMicroApplyDialog() {
        dismiss();
    }
}