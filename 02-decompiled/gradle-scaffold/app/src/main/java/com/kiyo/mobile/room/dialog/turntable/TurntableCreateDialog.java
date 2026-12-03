package com.kiyo.mobile.room.dialog.turntable;

import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateConfig;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.text.k;

// Source file: SourceFile
public final class TurntableCreateDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog$a w;
    private final com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo b;
    private androidx.appcompat.widget.AppCompatImageView c;
    private androidx.appcompat.widget.AppCompatImageView d;
    private androidx.appcompat.widget.AppCompatImageView e;
    private androidx.appcompat.widget.AppCompatImageView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.LinearLayout i;
    private androidx.appcompat.widget.AppCompatImageView j;
    private androidx.appcompat.widget.AppCompatImageView k;
    private androidx.recyclerview.widget.RecyclerView l;
    private androidx.recyclerview.widget.RecyclerView m;
    private final kotlin.f n;
    private final kotlin.f o;
    private final kotlin.f p;
    private final kotlin.f q;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateConfig r;
    private String s;
    private String t;
    private boolean u;
    private com.kiyo.mobile.room.dialog.turntable.k v;

    static {
        TurntableCreateDialog$a v0 = new TurntableCreateDialog$a(0);
        TurntableCreateDialog.w = v0;
    }

    public TurntableCreateDialog(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        t.f(p0, "turntableCreateInfo");
        super();
        this.b = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, TurntableCreateDialog$entranceFeeAdapter$2.INSTANCE);
        this.n = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, TurntableCreateDialog$maxPlayerAdapter$2.INSTANCE);
        this.o = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, TurntableCreateDialog$turnTableMoney$2.INSTANCE);
        this.p = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, TurntableCreateDialog$turnTablePeople$2.INSTANCE);
        this.q = p0;
        this.s = "0";
        this.t = "0";
    }

    private static final void A4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.v != 0) {
            p0.v.F(p0.s, p0.t, p0.u);
        }
        p0.s4();
        p0.dismiss();
    }

    private static final void B4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.u = (p0.u ^ 1);
        p0.t4();
    }

    private final void C4(String p0) {
        this.s = p0;
        if (this.g == 0) {
            t.x("tvEntranceFee");
        }
        0.setText(p0);
        TurntableCreateDialog$EntranceFeeAdapter v0 = this.l4();
        v0.h(p0);
        if (this.l == 0) {
            t.x("rvEntranceFee");
        } else {
        }
        c.i("rvEntranceFee");
    }

    private final void D4(String p0) {
        this.t = p0;
        if (this.h == 0) {
            t.x("tvMaxPlayer");
        }
        0.setText(p0);
        TurntableCreateDialog$MaxPlayerAdapter v0 = this.m4();
        v0.h(p0);
        if (this.m == 0) {
            t.x("rvMaxPlayer");
        } else {
        }
        c.i("rvMaxPlayer");
    }

    public static void a4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        TurntableCreateDialog.q4(p0, p1, p2, p3);
    }

    public static void b4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.z4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.y4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.x4(p0, p1);
    }

    public static void e4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.A4(p0, p1);
    }

    public static void f4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.B4(p0, p1);
    }

    public static void g4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.w4(p0, p1);
    }

    public static void h4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.v4(p0, p1);
    }

    public static void i4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        TurntableCreateDialog.p4(p0, p1, p2, p3);
    }

    public static void j4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        TurntableCreateDialog.u4(p0, p1);
    }

    private final com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog$EntranceFeeAdapter l4() {
        Object v0 = this.n.getValue();
        return ((TurntableCreateDialog$EntranceFeeAdapter) v0);
    }

    private final com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog$MaxPlayerAdapter m4() {
        Object v0 = this.o.getValue();
        return ((TurntableCreateDialog$MaxPlayerAdapter) v0);
    }

    private final java.util.List n4() {
        Object v0 = this.p.getValue();
        return ((List) v0);
    }

    private final java.util.List o4() {
        Object v0 = this.q.getValue();
        return ((List) v0);
    }

    private static final void p4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        TurntableCreateDialog$MaxPlayerAdapter p1 = p0.m4();
        List p1 = p1.getData();
        t.c(p1);
        boolean p2 = ((Collection) p1).isEmpty();
        if ((p2 ^ 1) != 0) {
            if (p3 >= 0) {
                int p2 = p1.size();
                if (p3 < p2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p1 = 0.get(p3);
                    if (((String) p1) != 0) {
                        p0.D4(((String) p1));
                    }
                }
            }
        }
    }

    private static final void q4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        TurntableCreateDialog$EntranceFeeAdapter p1 = p0.l4();
        List p1 = p1.getData();
        t.c(p1);
        boolean p2 = ((Collection) p1).isEmpty();
        if ((p2 ^ 1) != 0) {
            if (p3 >= 0) {
                int p2 = p1.size();
                if (p3 < p2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p1 = 0.get(p3);
                    if (((String) p1) != 0) {
                        p0.C4(((String) p1));
                    }
                }
            }
        }
    }

    public static final com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog r4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        TurntableCreateDialog p0 = TurntableCreateDialog.w.a(p0);
        return p0;
    }

    private final void s4() {
        if (this.r == 0) {
            t.x("turntableCreateConfig");
        }
        0.setEntranceFee(this.s);
        0.setMaxPlayer(this.t);
        0.setSign(this.u);
        if (this.r == 0) {
            t.x("turntableCreateConfig");
        } else {
        }
        DemoCache.saveTurntableCreateConfig(this.r);
    }

    private final void t4() {
        if (this.j == 0) {
            t.x("icSelected");
        }
        if (this.u != 0) {
        } else {
        }
        0.setImageResource(R.mipmap.ic_game_turntable_unselected);
    }

    private static final void u4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.l == 0) {
            t.x("rvEntranceFee");
        }
        c.i(0);
        if (p0.m == 0) {
            t.x("rvMaxPlayer");
        } else {
        }
        c.i("rvMaxPlayer");
    }

    private static final void v4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.s4();
        p0.dismiss();
    }

    private static final void w4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.v != 0) {
            p0.v.g0();
        }
    }

    private static final void x4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.v != 0) {
            p0.v.f();
        }
    }

    private static final void y4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.l == 0) {
            t.x("rvEntranceFee");
        }
        if (p0.l == 0) {
            t.x("rvEntranceFee");
        }
        int v0 = 0.getVisibility();
        if (v0 == 0) {
        } else {
        }
        c.o(0, (0 ^ 1));
        if (p0.m == 0) {
            t.x("rvMaxPlayer");
        } else {
        }
        c.i("rvMaxPlayer");
    }

    private static final void z4(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.l == 0) {
            t.x("rvEntranceFee");
        }
        c.i(0);
        if (p0.m == 0) {
            t.x("rvMaxPlayer");
        }
        if (p0.m == 0) {
            t.x("rvMaxPlayer");
        } else {
        }
        int p0 = p0.m.getVisibility();
        if (p0 == 0) {
        } else {
        }
        c.o(0, (0 ^ 1));
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.bg);
        t.e(v0, "findViewById(...)");
        this.c = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_close);
        t.e(v0, "findViewById(...)");
        this.d = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_rule);
        t.e(v0, "findViewById(...)");
        this.e = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_rank);
        t.e(v0, "findViewById(...)");
        this.f = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.tv_entrancefee);
        t.e(v0, "findViewById(...)");
        this.g = ((TextView) v0);
        View v0 = p0.findViewById(R.id.tv_maxplayer);
        t.e(v0, "findViewById(...)");
        this.h = ((TextView) v0);
        View v0 = p0.findViewById(R.id.btn_join);
        t.e(v0, "findViewById(...)");
        this.i = ((LinearLayout) v0);
        View v0 = p0.findViewById(R.id.ic_select);
        t.e(v0, "findViewById(...)");
        this.j = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_start);
        t.e(v0, "findViewById(...)");
        this.k = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.rv_entrancefee);
        t.e(v0, "findViewById(...)");
        this.l = ((RecyclerView) v0);
        View p0 = p0.findViewById(R.id.rv_maxplayer);
        t.e(p0, "findViewById(...)");
        this.m = ((RecyclerView) p0);
        if (this.l == 0) {
            t.x("rvEntranceFee");
        }
        LinearLayoutManager v1 = new LinearLayoutManager(this.a);
        0.setLayoutManager(v1);
        TurntableCreateDialog$EntranceFeeAdapter v1 = this.l4();
        a v2 = new a(this);
        v1.setOnItemClickListener(v2);
        0.setAdapter(v1);
        if (this.m == 0) {
            t.x("rvMaxPlayer");
        } else {
        }
        LinearLayoutManager p0 = new LinearLayoutManager(this.a);
        "rvMaxPlayer".setLayoutManager(p0);
        TurntableCreateDialog$MaxPlayerAdapter p0 = this.m4();
        b v1 = new b(this);
        p0.setOnItemClickListener(v1);
        "rvMaxPlayer".setAdapter(p0);
    }

    protected int U3() {
        return R.layout.dialog_turntable_create;
    }

    protected void W3() {
        this.W3();
        if (this.c == 0) {
            t.x("bg");
        }
        c v2 = new c(this);
        0.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("btnClose");
        }
        d v2 = new d(this);
        0.setOnClickListener(v2);
        if (this.e == 0) {
            t.x("btnRule");
        }
        e v2 = new e(this);
        0.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("btnRank");
        }
        f v2 = new f(this);
        0.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("tvEntranceFee");
        }
        g v2 = new g(this);
        0.setOnClickListener(v2);
        if (this.h == 0) {
            t.x("tvMaxPlayer");
        }
        h v2 = new h(this);
        0.setOnClickListener(v2);
        if (this.k == 0) {
            t.x("btnStart");
        }
        i v2 = new i(this);
        0.setOnClickListener(v2);
        if (this.i == 0) {
            t.x("btnJoin");
        } else {
        }
        j v0 = new j(this);
        "btnJoin".setOnClickListener(v0);
    }

    protected boolean X3() {
        return 0;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    protected void initiate() {
        TurntableCreateConfig v0 = DemoCache.readTurntableCreateConfig();
        t.e(v0, "readTurntableCreateConfig(...)");
        this.r = v0;
        List v1 = this.n4();
        v1.clear();
        List v1 = this.o4();
        v1.clear();
        List v1 = this.n4();
        List v2 = this.b.getGolds();
        t.e(v2, "getGolds(...)");
        v1.addAll(((Collection) v2));
        List v1 = this.o4();
        List v2 = this.b.getPeople();
        t.e(v2, "getPeople(...)");
        v1.addAll(((Collection) v2));
        TurntableCreateDialog$EntranceFeeAdapter v1 = this.l4();
        List v2 = this.n4();
        v1.setNewData(v2);
        TurntableCreateDialog$MaxPlayerAdapter v1 = this.m4();
        List v2 = this.o4();
        v1.setNewData(v2);
        List v1 = this.b.getGolds();
        if (v1 != 0) {
            t.c(v1);
            int v6 = v1.size();
            if (v6 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                List v1 = this.b.getGolds();
                int v1 = v1.size();
                if (0 < v1) {
                    List v7 = this.b.getGolds();
                    Object v7 = v7.get(0);
                    if (this.r == 0) {
                        t.x("turntableCreateConfig");
                    }
                    String v8 = 0.getEntranceFee();
                    boolean v7 = k.s(((String) v7), v8, 1);
                    if (v7 != 0) {
                    } else {
                        // loop back -> :goto_7b
                    }
                    List v1 = this.b.getGolds();
                    Object v1 = v1.get(0);
                    t.e(v1, "get(...)");
                    this.C4(((String) v1));
                    List v1 = this.b.getPeople();
                    if (v1 != 0) {
                        t.c(v1);
                        int v7 = v1.size();
                        if (v7 > 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            List v1 = this.b.getPeople();
                            int v1 = v1.size();
                            if (0 < v1) {
                                List v8 = this.b.getPeople();
                                Object v8 = v8.get(0);
                                if (this.r == 0) {
                                t.x("turntableCreateConfig");
                                }
                                String v9 = 0.getMaxPlayer();
                                boolean v8 = k.s(((String) v8), v9, 1);
                                if (v8 != 0) {
                                } else {
                                // loop back -> :goto_d1
                                }
                            }
                        }
                    }
                    List v0 = this.b.getPeople();
                    Object v0 = v0.get(0);
                    t.e(v0, "get(...)");
                    this.D4(((String) v0));
                    if (this.r == 0) {
                        t.x("turntableCreateConfig");
                    } else {
                    }
                    boolean v0 = this.r.getSign();
                    this.u = v0;
                    this.t4();
                }
            }
        }
    }

    public final void k4(com.kiyo.mobile.room.dialog.turntable.k p0) {
        this.v = p0;
    }

    // === Inner / Anonymous Class: TurntableCreateDialog$a ===
    // Source file: SourceFile
    public final class TurntableCreateDialog$a {
        private TurntableCreateDialog$a() {
            super();
        }

        public TurntableCreateDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog a(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
            t.f(p0, "turntableCreateInfo");
            TurntableCreateDialog v0 = new TurntableCreateDialog(p0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: TurntableCreateDialog$EntranceFeeAdapter ===
    // Source file: SourceFile
    // Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Ljava/lang/String;Lcom/chad/library/adapter/base/BaseViewHolder;>;
    public final class TurntableCreateDialog$EntranceFeeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
        private String a;

        public TurntableCreateDialog$EntranceFeeAdapter() {
            super(R.layout.item_turntable_create_money);
            this.a = "0";
        }

        public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
            this.g(p0, ((String) p1));
        }

        protected void g(com.chad.library.adapter.base.BaseViewHolder p0, String p1) {
            t.f(p0, "helper");
            if (p1 == 0) {
                return;
            }
            p0.setText(R.id.tv_num, p1);
            boolean p1 = t.a(this.a, p1);
            if (p1 != 0) {
            } else {
            }
            int p1 = a.getColor(this.mContext, R.color.color_FF510C8F);
            p0.setBackgroundColor(R.id.ll_item_root, p1);
        }

        public final void h(String p0) {
            t.f(p0, "gold");
            this.a = p0;
            this.notifyDataSetChanged();
        }

    }

    // === Inner / Anonymous Class: TurntableCreateDialog$MaxPlayerAdapter ===
    // Source file: SourceFile
    // Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Ljava/lang/String;Lcom/chad/library/adapter/base/BaseViewHolder;>;
    public final class TurntableCreateDialog$MaxPlayerAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
        private String a;

        public TurntableCreateDialog$MaxPlayerAdapter() {
            super(R.layout.item_turntable_create_people);
            this.a = "0";
        }

        public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
            this.g(p0, ((String) p1));
        }

        protected void g(com.chad.library.adapter.base.BaseViewHolder p0, String p1) {
            t.f(p0, "helper");
            if (p1 == 0) {
                return;
            }
            p0.setText(R.id.tv_num, p1);
            boolean p1 = t.a(this.a, p1);
            if (p1 != 0) {
            } else {
            }
            int p1 = a.getColor(this.mContext, R.color.color_FF510C8F);
            p0.setBackgroundColor(R.id.ll_item_root, p1);
        }

        public final void h(String p0) {
            t.f(p0, "people");
            this.a = p0;
            this.notifyDataSetChanged();
        }

    }
}
