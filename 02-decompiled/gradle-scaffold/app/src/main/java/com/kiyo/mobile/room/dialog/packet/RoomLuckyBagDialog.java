package com.kiyo.mobile.room.dialog.packet;

import a8.c;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment;
import com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import d6.b;
import d6.c;
import d8.b;
import h9.h;
import j9.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import x6.f;
import x6.g;
import x6.h;
import x6.i;
import x6.j;

// Source file: SourceFile
public final class RoomLuckyBagDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements x6.j {
    public static final com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog$a m;
    static final kotlin.reflect.j[] n;
    private androidx.appcompat.widget.AppCompatImageView b;
    private androidx.appcompat.widget.AppCompatImageView c;
    private com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator d;
    private com.juxiao.androidx.international.widget.viewpager.RtlViewPager e;
    private androidx.appcompat.widget.AppCompatTextView f;
    private androidx.appcompat.widget.AppCompatImageView g;
    private androidx.appcompat.widget.AppCompatImageView h;
    private androidx.constraintlayout.widget.Group i;
    private androidx.constraintlayout.widget.Group j;
    private androidx.constraintlayout.widget.ConstraintLayout k;
    private final com.tongdaxing.erban.libcommon.ext.n l;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLuckyBagDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomLuckyBagDialog.n = new j[][1];
        RoomLuckyBagDialog$a v0 = new RoomLuckyBagDialog$a(0);
        RoomLuckyBagDialog.m = v0;
    }

    public RoomLuckyBagDialog() {
        super();
        n v0 = new n();
        this.l = v0;
    }

    public static void a4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, int p1) {
        RoomLuckyBagDialog.i4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, android.view.View p1) {
        RoomLuckyBagDialog.n4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, android.view.View p1) {
        RoomLuckyBagDialog.m4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, android.view.View p1) {
        RoomLuckyBagDialog.l4(p0, p1);
    }

    private final java.util.List f4() {
        ArrayList v0 = new ArrayList(2);
        RoomLuckyBagFragment v1 = RoomLuckyBagFragment.f.a();
        v1.T3(this);
        v0.add(v1);
        WorldLuckyBagFragment v1 = WorldLuckyBagFragment.h.a();
        v1.W3(this);
        v0.add(v1);
        return v0;
    }

    private final java.util.List g4() {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.room_lucky_bags);
        TabInfo v1 = new TabInfo(1, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.world_lucky_bags);
        TabInfo v1 = new TabInfo(2, v2);
        v0.add(v1);
        return v0;
    }

    private final x6.j h4() {
        Object v0 = this.l.a(this, RoomLuckyBagDialog.n[0]);
        return ((j) v0);
    }

    private static final void i4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, int p1) {
        t.f(p0, "this$0");
        if (p0.e != 0) {
            p0.e.setCurrentItem(p1, 1);
        }
    }

    private final void j4(boolean p0) {
        if (this.i == 0) {
        } else {
            if (p0 != 0) {
            } else {
            }
            this.i.setVisibility(0);
        }
        if (this.j == 0) {
        } else {
            if (p0 != 0) {
            }
            this.j.setVisibility(0);
        }
    }

    public static final com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog k4() {
        RoomLuckyBagDialog v0 = RoomLuckyBagDialog.m.a();
        return v0;
    }

    private static final void l4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void m4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.j4(1);
    }

    private static final void n4(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.j4(0);
    }

    private final void o4(x6.j p0) {
        this.l.b(this, RoomLuckyBagDialog.n[0], p0);
    }

    public void N1(String p0, String p1) {
        if (p0 != 0) {
            int v2 = p0.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (p1 != 0) {
                    int v2 = p1.length();
                    if (v2 == 0) {
                    }
                    if (1 != 0) {
                    } else {
                        j v0 = this.h4();
                        if (v0 != 0) {
                            v0.N1(p0, p1);
                        }
                        this.dismiss();
                        return;
                    }
                    this.dismiss();
                }
            }
        }
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.iv_close);
        this.b = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.indicator_lucky_type);
        this.d = ((MagicIndicator) v0);
        View v0 = p0.findViewById(R.id.viewPager);
        this.e = ((RtlViewPager) v0);
        View v0 = p0.findViewById(R.id.explain_image_view);
        this.c = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.iv_rule_back);
        this.g = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.iv_rule_medal);
        this.h = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.group_content);
        this.i = ((Group) v0);
        View v0 = p0.findViewById(R.id.group_rule);
        this.j = ((Group) v0);
        View v0 = p0.findViewById(R.id.tv_rule);
        this.f = ((AppCompatTextView) v0);
        View p0 = p0.findViewById(R.id.root);
        RoomLuckyBagDialog$b v0 = new RoomLuckyBagDialog$b(this);
        ((ConstraintLayout) p0).setOnClickListener(v0);
        this.k = ((ConstraintLayout) p0);
    }

    protected int U3() {
        return R.layout.dialog_layout_room_lucky_bag;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        if (this.b != 0) {
            g v1 = new g(this);
            this.b.setOnClickListener(v1);
        }
        if (this.c != 0) {
            h v1 = new h(this);
            this.c.setOnClickListener(v1);
        }
        if (this.g != 0) {
            i v1 = new i(this);
            this.g.setOnClickListener(v1);
        }
    }

    protected boolean X3() {
        return 1;
    }

    public void Y2(String p0) {
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.dismiss();
                return;
            }
            j v0 = this.h4();
            if (v0 != 0) {
                v0.Y2(p0);
            }
            this.dismiss();
        }
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -1);
        }
    }

    public final void e4(x6.j p0) {
        this.o4(p0);
    }

    protected void initiate() {
        List v2 = this.g4();
        b v0 = new b(this.a, v2);
        f v1 = new f(this);
        v0.l(v1);
        v0.m(R.color.color_fff24861);
        v0.n(R.color.color_ffdba757);
        int v1 = DisplayUtils.dip2px(this.a, 1096810496);
        v0.o(v1);
        v0.j(R.color.color_ffe8044c);
        int v1 = DisplayUtils.dip2px(this.a, 1109393408);
        v0.k(((float) v1));
        v0.p(1);
        b v2 = new b(this.a);
        v2.setAdapter(v0);
        v2.setAdjustMode(1);
        if (this.d != 0) {
            this.d.setBackgroundResource(R.drawable.shape_lucky_bag_indicator_22);
        }
        if (this.d == 0) {
        } else {
            this.d.setNavigator(v2);
        }
        FragmentManager v2 = this.getChildFragmentManager();
        t.e(v2, "getChildFragmentManager(...)");
        List v3 = this.f4();
        c v0 = new c(v2, v3);
        if (this.e == 0) {
        } else {
            this.e.setAdapter(v0);
        }
        c.a(this.d, this.e);
        if (this.e == 0) {
        } else {
            this.e.setOffscreenPageLimit(2);
        }
        ClientConfigure v0 = DemoCache.readClientConfigure();
        if (v0 != 0) {
            String v0 = v0.getLuckyBagMedalPic();
            if (v0 != 0) {
                int v3 = v0.length();
                if (v3 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    h.n(this.h, 0);
                }
            }
        }
        ClientConfigure v0 = DemoCache.readClientConfigure();
        if (v0 != 0) {
            double v4 = v0.getLuckyBagFeeRatio();
            if (Double.compare(v4, 0) > 0) {
            }
        }
        if (this.f == 0) {
        } else {
            StringBuilder v4 = new StringBuilder();
            v4.append(((int) (v4 * ((double) 100))));
            v4.append("%");
            String v3 = v4.toString();
            new Object[][1][0] = v3;
            String v1 = this.getString(R.string.rule_content, new Object[][1]);
            this.f.setText(v1);
        }
    }

    // === Inner / Anonymous Class: RoomLuckyBagDialog$a ===
    // Source file: SourceFile
    public final class RoomLuckyBagDialog$a {
        private RoomLuckyBagDialog$a() {
            super();
        }

        public RoomLuckyBagDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog a() {
            RoomLuckyBagDialog v0 = new RoomLuckyBagDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomLuckyBagDialog$b ===
    // Source file: SourceFile
    public final class RoomLuckyBagDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog a;

        RoomLuckyBagDialog$b(com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            this.a.dismiss();
        }

    }
}
