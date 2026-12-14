package com.kiyo.mobile.room.dialog.turntable;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.b;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateConfig;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import o9.o;

public final class TurntableCreateDialog extends BaseCustomDialogFragment {
    public static final a w = new a(null);
    private AppCompatImageView b;
    private AppCompatImageView c;
    private AppCompatImageView d;
    private AppCompatImageView e;
    private TextView f;
    private TextView g;
    private LinearLayout h;
    private AppCompatImageView i;
    private AppCompatImageView j;
    private RecyclerView k;
    private RecyclerView l;
    private final f m;
    private final f n;
    private final f o;
    private final f p;
    private TurntableCreateConfig q;
    private TurntableCreateInfo r;
    private String s;
    private String t;
    private boolean u;
    private o v;

    public static final class EntranceFeeAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
        private String a;

        public EntranceFeeAdapter() {
            super(R.layout.item_turntable_create_money);
            this.a = "0";
        }

        public void convert(BaseViewHolder baseViewHolder, String str) {
            r.h(baseViewHolder, "helper");
            if (str == null) {
                return;
            }
            baseViewHolder.setText(R.id.tv_num, str);
            baseViewHolder.setBackgroundColor(R.id.ll_item_root, androidx.core.content.a.getColor(((BaseQuickAdapter) this).mContext, r.c(this.a, str) ? R.color.color_340070 : R.color.color_FF510C8F));
        }

        public final void h(String str) {
            r.h(str, "gold");
            this.a = str;
            notifyDataSetChanged();
        }
    }

    public static final class MaxPlayerAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
        private String a;

        public MaxPlayerAdapter() {
            super(R.layout.item_turntable_create_people);
            this.a = "0";
        }

        public void convert(BaseViewHolder baseViewHolder, String str) {
            r.h(baseViewHolder, "helper");
            if (str == null) {
                return;
            }
            baseViewHolder.setText(R.id.tv_num, str);
            baseViewHolder.setBackgroundColor(R.id.ll_item_root, androidx.core.content.a.getColor(((BaseQuickAdapter) this).mContext, r.c(this.a, str) ? R.color.color_340070 : R.color.color_FF510C8F));
        }

        public final void h(String str) {
            r.h(str, "people");
            this.a = str;
            notifyDataSetChanged();
        }
    }

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final TurntableCreateDialog a(TurntableCreateInfo turntableCreateInfo) {
            r.h(turntableCreateInfo, "turntableCreateInfo");
            TurntableCreateDialog turntableCreateDialog = new TurntableCreateDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("TURNTABLE_CREATE_INFO", turntableCreateInfo);
            turntableCreateDialog.setArguments(bundle);
            return turntableCreateDialog;
        }

        private a() {
        }
    }

    public TurntableCreateDialog() {
        vh.a aVar = new vh.a() { // from class: o9.b
            public final Object invoke() {
                return TurntableCreateDialog.e6();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.m = g.a(lazyThreadSafetyMode, aVar);
        this.n = g.a(lazyThreadSafetyMode, new vh.a() { // from class: o9.c
            public final Object invoke() {
                return TurntableCreateDialog.l6();
            }
        });
        this.o = g.a(lazyThreadSafetyMode, new vh.a() { // from class: o9.d
            public final Object invoke() {
                return TurntableCreateDialog.x6();
            }
        });
        this.p = g.a(lazyThreadSafetyMode, new vh.a() { // from class: o9.e
            public final Object invoke() {
                return TurntableCreateDialog.y6();
            }
        });
        this.s = "0";
        this.t = "0";
    }

    private final void A6(String str) {
        this.t = str;
        TextView textView = this.g;
        View view = null;
        if (textView == null) {
            r.z("tvMaxPlayer");
            textView = null;
        }
        textView.setText(str);
        g6().h(str);
        View view2 = this.l;
        if (view2 == null) {
            r.z("rvMaxPlayer");
        } else {
            view = view2;
        }
        b.h(view);
    }

    public static final EntranceFeeAdapter e6() {
        return new EntranceFeeAdapter();
    }

    private final EntranceFeeAdapter f6() {
        return (EntranceFeeAdapter) this.m.getValue();
    }

    private final MaxPlayerAdapter g6() {
        return (MaxPlayerAdapter) this.n.getValue();
    }

    private final List h6() {
        return (List) this.o.getValue();
    }

    private final List i6() {
        return (List) this.p.getValue();
    }

    public static final void j6(TurntableCreateDialog turntableCreateDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String str;
        List data = turntableCreateDialog.g6().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (str = (String) data.get(i)) == null) {
            return;
        }
        turntableCreateDialog.A6(str);
    }

    public static final void k6(TurntableCreateDialog turntableCreateDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String str;
        List data = turntableCreateDialog.f6().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (str = (String) data.get(i)) == null) {
            return;
        }
        turntableCreateDialog.z6(str);
    }

    public static final MaxPlayerAdapter l6() {
        return new MaxPlayerAdapter();
    }

    public static final TurntableCreateDialog m6(TurntableCreateInfo turntableCreateInfo) {
        return w.a(turntableCreateInfo);
    }

    private final void n6() {
        TurntableCreateConfig turntableCreateConfig = this.q;
        TurntableCreateConfig turntableCreateConfig2 = null;
        if (turntableCreateConfig == null) {
            r.z("turntableCreateConfig");
            turntableCreateConfig = null;
        }
        turntableCreateConfig.setEntranceFee(this.s);
        turntableCreateConfig.setMaxPlayer(this.t);
        turntableCreateConfig.setSign(this.u);
        TurntableCreateConfig turntableCreateConfig3 = this.q;
        if (turntableCreateConfig3 == null) {
            r.z("turntableCreateConfig");
        } else {
            turntableCreateConfig2 = turntableCreateConfig3;
        }
        DemoCache.saveTurntableCreateConfig(turntableCreateConfig2);
    }

    private final void o6() {
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView == null) {
            r.z("icSelected");
            appCompatImageView = null;
        }
        appCompatImageView.setImageResource(this.u ? R.mipmap.ic_game_turntable_selected : R.mipmap.ic_game_turntable_unselected);
    }

    public static final void p6(TurntableCreateDialog turntableCreateDialog, View view) {
        View view2 = turntableCreateDialog.k;
        View view3 = null;
        if (view2 == null) {
            r.z("rvEntranceFee");
            view2 = null;
        }
        b.h(view2);
        View view4 = turntableCreateDialog.l;
        if (view4 == null) {
            r.z("rvMaxPlayer");
        } else {
            view3 = view4;
        }
        b.h(view3);
    }

    public static final void q6(TurntableCreateDialog turntableCreateDialog, View view) {
        turntableCreateDialog.n6();
        turntableCreateDialog.dismiss();
    }

    public static final void r6(TurntableCreateDialog turntableCreateDialog, View view) {
        o oVar = turntableCreateDialog.v;
        if (oVar != null) {
            oVar.k3();
        }
    }

    public static final void s6(TurntableCreateDialog turntableCreateDialog, View view) {
        o oVar = turntableCreateDialog.v;
        if (oVar != null) {
            oVar.f();
        }
    }

    public static final void t6(TurntableCreateDialog turntableCreateDialog, View view) {
        View view2 = turntableCreateDialog.k;
        View view3 = null;
        if (view2 == null) {
            r.z("rvEntranceFee");
            view2 = null;
        }
        View view4 = turntableCreateDialog.k;
        if (view4 == null) {
            r.z("rvEntranceFee");
            view4 = null;
        }
        b.m(view2, !(view4.getVisibility() == 0));
        View view5 = turntableCreateDialog.l;
        if (view5 == null) {
            r.z("rvMaxPlayer");
        } else {
            view3 = view5;
        }
        b.h(view3);
    }

    public static final void u6(TurntableCreateDialog turntableCreateDialog, View view) {
        View view2 = turntableCreateDialog.k;
        View view3 = null;
        if (view2 == null) {
            r.z("rvEntranceFee");
            view2 = null;
        }
        b.h(view2);
        View view4 = turntableCreateDialog.l;
        if (view4 == null) {
            r.z("rvMaxPlayer");
            view4 = null;
        }
        View view5 = turntableCreateDialog.l;
        if (view5 == null) {
            r.z("rvMaxPlayer");
        } else {
            view3 = view5;
        }
        b.m(view4, !(view3.getVisibility() == 0));
    }

    public static final void v6(TurntableCreateDialog turntableCreateDialog, View view) {
        o oVar = turntableCreateDialog.v;
        if (oVar != null) {
            oVar.Q2(turntableCreateDialog.s, turntableCreateDialog.t, turntableCreateDialog.u);
        }
        turntableCreateDialog.n6();
        turntableCreateDialog.dismiss();
    }

    public static final void w6(TurntableCreateDialog turntableCreateDialog, View view) {
        turntableCreateDialog.u = !turntableCreateDialog.u;
        turntableCreateDialog.o6();
    }

    public static final ArrayList x6() {
        return new ArrayList(0);
    }

    public static final ArrayList y6() {
        return new ArrayList(0);
    }

    private final void z6(String str) {
        this.s = str;
        TextView textView = this.f;
        View view = null;
        if (textView == null) {
            r.z("tvEntranceFee");
            textView = null;
        }
        textView.setText(str);
        f6().h(str);
        View view2 = this.k;
        if (view2 == null) {
            r.z("rvEntranceFee");
        } else {
            view = view2;
        }
        b.h(view);
    }

    protected void E5(Bundle bundle) {
        TurntableCreateInfo turntableCreateInfo = bundle != null ? (TurntableCreateInfo) bundle.getParcelable("TURNTABLE_CREATE_INFO") : null;
        if (turntableCreateInfo != null) {
            this.r = turntableCreateInfo;
        } else {
            dismiss();
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.bg);
        this.c = view.findViewById(R.id.btn_close);
        this.d = view.findViewById(R.id.btn_rule);
        this.e = view.findViewById(R.id.btn_rank);
        this.f = view.findViewById(R.id.tv_entrancefee);
        this.g = view.findViewById(R.id.tv_maxplayer);
        this.h = view.findViewById(R.id.btn_join);
        this.i = view.findViewById(R.id.ic_select);
        this.j = view.findViewById(R.id.btn_start);
        this.k = view.findViewById(R.id.rv_entrancefee);
        this.l = view.findViewById(R.id.rv_maxplayer);
        RecyclerView recyclerView = this.k;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            r.z("rvEntranceFee");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(((BaseCustomDialogFragment) this).a));
        EntranceFeeAdapter entranceFeeAdapterF6 = f6();
        entranceFeeAdapterF6.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: o9.a
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                TurntableCreateDialog.k6(this.a, baseQuickAdapter, view2, i);
            }
        });
        recyclerView.setAdapter(entranceFeeAdapterF6);
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 == null) {
            r.z("rvMaxPlayer");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(((BaseCustomDialogFragment) this).a));
        MaxPlayerAdapter maxPlayerAdapterG6 = g6();
        maxPlayerAdapterG6.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: o9.f
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                TurntableCreateDialog.j6(this.a, baseQuickAdapter, view2, i);
            }
        });
        recyclerView2.setAdapter(maxPlayerAdapterG6);
    }

    protected int J5() {
        return R.layout.dialog_turntable_create;
    }

    protected void L5() {
        super.L5();
        View view = this.b;
        View view2 = null;
        if (view == null) {
            r.z("bg");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: o9.g
            public final void onClick(View view3) {
                TurntableCreateDialog.p6(this.a, view3);
            }
        });
        View view3 = this.c;
        if (view3 == null) {
            r.z("btnClose");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: o9.h
            public final void onClick(View view4) {
                TurntableCreateDialog.q6(this.a, view4);
            }
        });
        View view4 = this.d;
        if (view4 == null) {
            r.z("btnRule");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: o9.i
            public final void onClick(View view5) {
                TurntableCreateDialog.r6(this.a, view5);
            }
        });
        View view5 = this.e;
        if (view5 == null) {
            r.z("btnRank");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: o9.j
            public final void onClick(View view6) {
                TurntableCreateDialog.s6(this.a, view6);
            }
        });
        View view6 = this.f;
        if (view6 == null) {
            r.z("tvEntranceFee");
            view6 = null;
        }
        view6.setOnClickListener(new View.OnClickListener() { // from class: o9.k
            public final void onClick(View view7) {
                TurntableCreateDialog.t6(this.a, view7);
            }
        });
        View view7 = this.g;
        if (view7 == null) {
            r.z("tvMaxPlayer");
            view7 = null;
        }
        view7.setOnClickListener(new View.OnClickListener() { // from class: o9.l
            public final void onClick(View view8) {
                TurntableCreateDialog.u6(this.a, view8);
            }
        });
        View view8 = this.j;
        if (view8 == null) {
            r.z("btnStart");
            view8 = null;
        }
        view8.setOnClickListener(new View.OnClickListener() { // from class: o9.m
            public final void onClick(View view9) {
                TurntableCreateDialog.v6(this.a, view9);
            }
        });
        View view9 = this.h;
        if (view9 == null) {
            r.z("btnJoin");
        } else {
            view2 = view9;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: o9.n
            public final void onClick(View view10) {
                TurntableCreateDialog.w6(this.a, view10);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    public final void d6(o oVar) {
        this.v = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0094 A[EDGE_INSN: B:21:0x0094->B:22:0x0095 BREAK  A[LOOP:0: B:13:0x0072->B:20:0x0091]] */
    protected void initiate() {
        int i;
        this.q = DemoCache.readTurntableCreateConfig();
        TurntableCreateInfo turntableCreateInfo = this.r;
        TurntableCreateConfig turntableCreateConfig = null;
        if (turntableCreateInfo == null) {
            r.z("turntableCreateInfo");
            turntableCreateInfo = null;
        }
        h6().clear();
        i6().clear();
        List listH6 = h6();
        List golds = turntableCreateInfo.getGolds();
        r.g(golds, "getGolds(...)");
        listH6.addAll(golds);
        List listI6 = i6();
        List people = turntableCreateInfo.getPeople();
        r.g(people, "getPeople(...)");
        listI6.addAll(people);
        f6().setNewData(h6());
        g6().setNewData(i6());
        List golds2 = turntableCreateInfo.getGolds();
        int i2 = 0;
        if (golds2 == null) {
            i = 0;
            break;
        }
        if (golds2.size() <= 0) {
            golds2 = null;
        }
        if (golds2 == null) {
            i = 0;
            break;
        }
        int size = turntableCreateInfo.getGolds().size();
        i = 0;
        while (true) {
            if (i >= size) {
                i = 0;
                break;
            }
            String str = (String) turntableCreateInfo.getGolds().get(i);
            TurntableCreateConfig turntableCreateConfig2 = this.q;
            if (turntableCreateConfig2 == null) {
                r.z("turntableCreateConfig");
                turntableCreateConfig2 = null;
            }
            if (q.E(str, turntableCreateConfig2.getEntranceFee(), true)) {
                break;
            } else {
                i++;
            }
        }
        Object obj = turntableCreateInfo.getGolds().get(i);
        r.g(obj, "get(...)");
        z6((String) obj);
        List people2 = turntableCreateInfo.getPeople();
        if (people2 != null) {
            if (people2.size() <= 0) {
                people2 = null;
            }
            if (people2 != null) {
                int size2 = turntableCreateInfo.getPeople().size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String str2 = (String) turntableCreateInfo.getPeople().get(i3);
                    TurntableCreateConfig turntableCreateConfig3 = this.q;
                    if (turntableCreateConfig3 == null) {
                        r.z("turntableCreateConfig");
                        turntableCreateConfig3 = null;
                    }
                    if (q.E(str2, turntableCreateConfig3.getMaxPlayer(), true)) {
                        i2 = i3;
                        break;
                    }
                }
            }
        }
        Object obj2 = turntableCreateInfo.getPeople().get(i2);
        r.g(obj2, "get(...)");
        A6((String) obj2);
        TurntableCreateConfig turntableCreateConfig4 = this.q;
        if (turntableCreateConfig4 == null) {
            r.z("turntableCreateConfig");
        } else {
            turntableCreateConfig = turntableCreateConfig4;
        }
        this.u = turntableCreateConfig.getSign();
        o6();
    }
}