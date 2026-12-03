package com.kiyo.mobile.room.avroom.dialog.apply;

import a8.c;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import b8.a;
import com.hi.dhl.binding.databind.b;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.LayoutDialogMultiMicroApplyBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import d8.b;
import j9.c;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import n5.b;

// Source file: SourceFile
public final class MultiMicroApplyMasterDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog$a h;
    static final kotlin.reflect.j[] i;
    private int b;
    private int c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private final com.hi.dhl.binding.databind.b e;
    private final kotlin.f f;
    private final kotlin.f g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MultiMicroApplyMasterDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/apply/MultiMicroApplyMasterDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(MultiMicroApplyMasterDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiMicroApplyBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        MultiMicroApplyMasterDialog.i = new j[][2];
        MultiMicroApplyMasterDialog$a v0 = new MultiMicroApplyMasterDialog$a(0);
        MultiMicroApplyMasterDialog.h = v0;
    }

    public MultiMicroApplyMasterDialog() {
        super();
        this.c = -2;
        n v0 = new n();
        this.d = v0;
        new b().<init>(LayoutDialogMultiMicroApplyBinding.class, this, 0, 4, 0);
        this.e = new b();
        MultiMicroApplyMasterDialog$tabItems$2 v0 = new MultiMicroApplyMasterDialog$tabItems$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.f = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, MultiMicroApplyMasterDialog$fragments$2.INSTANCE);
        this.g = v0;
    }

    public static final com.kiyo.mobile.room.avroom.dialog.apply.b a4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog p0) {
        b p0 = p0.f4();
        return p0;
    }

    private final java.util.List c4() {
        Object v0 = this.g.getValue();
        return ((List) v0);
    }

    private final java.util.List d4() {
        Object v0 = this.f.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.LayoutDialogMultiMicroApplyBinding e4() {
        ViewDataBinding v0 = this.e.f(this, MultiMicroApplyMasterDialog.i[1]);
        return ((LayoutDialogMultiMicroApplyBinding) v0);
    }

    private final com.kiyo.mobile.room.avroom.dialog.apply.b f4() {
        Object v0 = this.d.a(this, MultiMicroApplyMasterDialog.i[0]);
        return ((b) v0);
    }

    private final void g4(com.kiyo.mobile.room.avroom.dialog.apply.b p0) {
        this.d.b(this, MultiMicroApplyMasterDialog.i[0], p0);
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            int v0 = p0.getInt("ITEM_POSITION", 0);
        }
        this.b = v0;
        if (p0 != 0) {
            int v0 = p0.getInt("INVITE_MICRO_POSITION", -2);
        }
        this.c = v0;
    }

    protected void R3(android.view.View p0) {
        return;
    }

    protected int U3() {
        return R.layout.layout_dialog_multi_micro_apply;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        LayoutDialogMultiMicroApplyBinding v0 = this.e4();
        MultiMicroApplyMasterDialog$b v1 = new MultiMicroApplyMasterDialog$b(this);
        v0.ivSeatsSettings.setOnClickListener(v1);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public void a(int p0) {
        LayoutDialogMultiMicroApplyBinding v0 = this.e4();
        v0.viewpager.setCurrentItem(p0, 1);
    }

    public final void b4(com.kiyo.mobile.room.avroom.dialog.apply.b p0) {
        this.g4(p0);
    }

    protected void initiate() {
        LayoutDialogMultiMicroApplyBinding v0 = this.e4();
        Context v2 = this.getContext();
        b v1 = new b(v2);
        List v3 = this.d4();
        c v2 = new c(v3);
        v2.p(this);
        v2.o(R.color.white_alpha_50);
        v2.j(R.color.white);
        v2.q(R.color.white);
        v2.k(1101004800);
        v2.m(1095761920);
        v1.setAdapter(v2);
        v0.magicIndicator.setNavigator(v1);
        LayoutDialogMultiMicroApplyBinding v0 = this.e4();
        FragmentManager v2 = this.getChildFragmentManager();
        List v3 = this.c4();
        b v1 = new b(v2, v3);
        v0.viewpager.setAdapter(v1);
        v0.viewpager.setCurrentItem(this.b, 1);
        List v1 = this.d4();
        int v1 = v1.size();
        v0.viewpager.setOffscreenPageLimit(v1);
        LayoutDialogMultiMicroApplyBinding v0 = this.e4();
        a v0 = v0.magicIndicator.getNavigator();
        if (v0 != 0) {
            v0.onPageSelected(this.b);
        }
        LayoutDialogMultiMicroApplyBinding v0 = this.e4();
        LayoutDialogMultiMicroApplyBinding v1 = this.e4();
        c.a(v0.magicIndicator, v1.viewpager);
    }

    // === Inner / Anonymous Class: MultiMicroApplyMasterDialog$a ===
    // Source file: SourceFile
    public final class MultiMicroApplyMasterDialog$a {
        private MultiMicroApplyMasterDialog$a() {
            super();
        }

        public MultiMicroApplyMasterDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public static com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog b(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog$a p0, int p1, int p2, int p3, Object p4) {
            if ((p3 & 1) != 0) {
            }
            if ((p3 & 2) != 0) {
            }
            MultiMicroApplyMasterDialog p0 = p0.a(0, -2);
            return p0;
        }

        public final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog a(int p0, int p1) {
            MultiMicroApplyMasterDialog v0 = new MultiMicroApplyMasterDialog();
            Bundle v1 = new Bundle();
            v1.putInt("ITEM_POSITION", p0);
            v1.putInt("INVITE_MICRO_POSITION", p1);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: MultiMicroApplyMasterDialog$b ===
    // Source file: SourceFile
    public final class MultiMicroApplyMasterDialog$b extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog a;

        MultiMicroApplyMasterDialog$b(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            b p0 = MultiMicroApplyMasterDialog.a4(this.a);
            if (p0 != 0) {
                p0.H0();
            }
            this.a.dismiss();
        }

    }
}
