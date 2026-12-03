package com.kiyo.mobile.room.dialog.pk;

import a8.c;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.widget.pk.a;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.libcommon.ext.n;
import d8.b;
import j9.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import n5.b;

// Source file: SourceFile
public final class PkPreparedStartFriendDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements com.kiyo.mobile.ui.home.adpater.c$a, com.kiyo.mobile.room.avroom.widget.pk.a {
    public static final com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog$a h;
    static final kotlin.reflect.j[] i;
    private androidx.appcompat.widget.AppCompatImageView b;
    private com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator c;
    private com.juxiao.androidx.international.widget.viewpager.RtlViewPager d;
    private final com.tongdaxing.erban.libcommon.ext.n e;
    private final kotlin.f f;
    private final kotlin.f g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPreparedStartFriendDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPreparedStartFriendDialog.i = new j[][1];
        PkPreparedStartFriendDialog$a v0 = new PkPreparedStartFriendDialog$a(0);
        PkPreparedStartFriendDialog.h = v0;
    }

    public PkPreparedStartFriendDialog() {
        super();
        n v0 = new n();
        this.e = v0;
        PkPreparedStartFriendDialog$tabItems$2 v1 = new PkPreparedStartFriendDialog$tabItems$2(this);
        f v1 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.f = v1;
        PkPreparedStartFriendDialog$fragments$2 v1 = new PkPreparedStartFriendDialog$fragments$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.g = v0;
    }

    public static final com.kiyo.mobile.room.avroom.widget.pk.a a4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog p0) {
        a p0 = p0.e4();
        return p0;
    }

    private final java.util.ArrayList c4() {
        Object v0 = this.g.getValue();
        return ((ArrayList) v0);
    }

    private final java.util.List d4() {
        Object v0 = this.f.getValue();
        return ((List) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.a e4() {
        Object v0 = this.e.a(this, PkPreparedStartFriendDialog.i[0]);
        return ((a) v0);
    }

    private final void f4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.e.b(this, PkPreparedStartFriendDialog.i[0], p0);
    }

    public void A() {
        a$a.e(this);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.iv_back);
        } else {
        }
        this.b = 0;
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.magic_indicator);
        } else {
        }
        this.c = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.viewpager);
        }
        this.d = ((RtlViewPager) p0);
    }

    public void S0() {
        a$a.h(this);
    }

    protected int U3() {
        return R.layout.dialog_layout_pk_prepared_start_friend;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        if (this.b != 0) {
            PkPreparedStartFriendDialog$b v1 = new PkPreparedStartFriendDialog$b(this);
            this.b.setOnClickListener(v1);
        }
    }

    public void X() {
        a$a.d(this);
    }

    protected boolean X3() {
        return 1;
    }

    public void Z0() {
        a$a.f(this);
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            v0.dimAmount = 0;
            p0.setLayout(-1, -2);
        }
    }

    public void a(int p0) {
        if (this.d != 0) {
            this.d.setCurrentItem(p0, 1);
        }
    }

    public final void b4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.f4(p0);
    }

    public void f2(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        a$a.b(this, p0);
    }

    protected void initiate() {
        if (this.c == 0) {
        } else {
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
            this.c.setNavigator(v1);
        }
        if (this.d != 0) {
            FragmentManager v2 = this.getChildFragmentManager();
            ArrayList v3 = this.c4();
            b v1 = new b(v2, v3);
            this.d.setAdapter(v1);
            List v1 = this.d4();
            int v1 = v1.size();
            this.d.setOffscreenPageLimit(v1);
        }
        c.a(this.c, this.d);
    }

    public void k0() {
        a$a.c(this);
    }

    public void l2(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        t.f(p0, "homeRoom");
        a v0 = this.e4();
        if (v0 != 0) {
            v0.l2(p0);
        }
        this.dismiss();
    }

    public void n1(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        a$a.a(this, p0);
    }

    public void u0() {
        a$a.g(this);
    }

    // === Inner / Anonymous Class: PkPreparedStartFriendDialog$a ===
    // Source file: SourceFile
    public final class PkPreparedStartFriendDialog$a {
        private PkPreparedStartFriendDialog$a() {
            super();
        }

        public PkPreparedStartFriendDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog a() {
            PkPreparedStartFriendDialog v0 = new PkPreparedStartFriendDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkPreparedStartFriendDialog$b ===
    // Source file: SourceFile
    public final class PkPreparedStartFriendDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog a;

        PkPreparedStartFriendDialog$b(com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPreparedStartFriendDialog.a4(this.a);
            if (p0 != 0) {
                p0.S0();
            }
            this.a.dismiss();
        }

    }
}
