package com.kiyo.mobile.room.dialog.level;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.Group;
import com.blankj.utilcode.util.h0;
import com.juxiao.androidx.international.widget.viewpager.c;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment;
import com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.erban.libcommon.widget.image.RtlImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import f8.h;
import f8.j;
import j9.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import m7.b;

public final class RoomLevelTaskDialog extends BaseCustomDialogFragment implements h, j {
    private View b;
    private View c;
    private Group d;
    private RtlImageView e;
    private Group f;
    private RecycledImageView g;
    private RecycledImageView h;
    private MagicIndicator i;
    private c j;
    private long k;
    private final v l = new v();
    static final /* synthetic */ kotlin.reflect.j[] n = {u.f(new MutablePropertyReference1Impl(RoomLevelTaskDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/level/RoomLevelTaskDialogDelegate;", 0))};
    public static final a m = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelTaskDialog a(long j) {
            RoomLevelTaskDialog roomLevelTaskDialog = new RoomLevelTaskDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_ID", j);
            roomLevelTaskDialog.setArguments(bundle);
            return roomLevelTaskDialog;
        }

        private a() {
        }
    }

    private final List W5() {
        ArrayList arrayList = new ArrayList(2);
        RoomLevelTaskFragment roomLevelTaskFragmentA = RoomLevelTaskFragment.h.a(this.k);
        roomLevelTaskFragmentA.I5(this);
        arrayList.add(roomLevelTaskFragmentA);
        RoomLevelRewardFragment roomLevelRewardFragmentA = RoomLevelRewardFragment.f.a(this.k);
        roomLevelRewardFragmentA.K5(this);
        arrayList.add(roomLevelRewardFragmentA);
        return arrayList;
    }

    private final List X5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabInfo(1, getString(R.string.room_level_task_tab_upgrade)));
        arrayList.add(new TabInfo(2, getString(R.string.room_level_task_tab_reward)));
        return arrayList;
    }

    private final q Y5() {
        return (q) this.l.a(this, n[0]);
    }

    public static final void Z5(RoomLevelTaskDialog roomLevelTaskDialog, int i) {
        c cVar = roomLevelTaskDialog.j;
        if (cVar == null) {
            r.z("viewPager");
            cVar = null;
        }
        cVar.setCurrentItem(i);
    }

    public static final RoomLevelTaskDialog a6(long j) {
        return m.a(j);
    }

    public static final void b6(RoomLevelTaskDialog roomLevelTaskDialog, View view) {
        roomLevelTaskDialog.dismiss();
    }

    public static final void c6(RoomLevelTaskDialog roomLevelTaskDialog, View view) {
        roomLevelTaskDialog.dismiss();
    }

    public static final void d6(RoomLevelTaskDialog roomLevelTaskDialog, View view) {
        roomLevelTaskDialog.dismiss();
    }

    public static final void e6(RoomLevelTaskDialog roomLevelTaskDialog, View view) {
        Group group = roomLevelTaskDialog.d;
        Group group2 = null;
        if (group == null) {
            r.z("ruleGroup");
            group = null;
        }
        group.setVisibility(0);
        Group group3 = roomLevelTaskDialog.f;
        if (group3 == null) {
            r.z("taskGroup");
        } else {
            group2 = group3;
        }
        group2.setVisibility(8);
    }

    public static final void f6(RoomLevelTaskDialog roomLevelTaskDialog, View view) {
        Group group = roomLevelTaskDialog.d;
        Group group2 = null;
        if (group == null) {
            r.z("ruleGroup");
            group = null;
        }
        group.setVisibility(8);
        Group group3 = roomLevelTaskDialog.f;
        if (group3 == null) {
            r.z("taskGroup");
        } else {
            group2 = group3;
        }
        group2.setVisibility(0);
    }

    private final void g6(q qVar) {
        this.l.b(this, n[0], qVar);
    }

    protected void E5(Bundle bundle) {
        long j = bundle != null ? bundle.getLong("ROOM_ID", 0L) : 0L;
        if (j <= 0) {
            dismiss();
        } else {
            this.k = j;
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            view.setPadding(0, 0, 0, f.a(h0.a(), 15.0f) + dimens.getNewInsetsBottom());
        }
        this.b = view.findViewById(R.id.blank_rule);
        this.c = view.findViewById(R.id.blank_task);
        this.d = view.findViewById(R.id.group_rule);
        this.e = view.findViewById(R.id.btn_back);
        this.f = view.findViewById(R.id.group_task);
        this.g = view.findViewById(R.id.btn_rule);
        this.h = view.findViewById(R.id.btn_close);
        this.i = view.findViewById(R.id.magic_indicator);
        this.j = view.findViewById(R.id.viewpager);
    }

    protected int J5() {
        return R.layout.dialog_layout_room_level_task;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        View view = this.b;
        View view2 = null;
        if (view == null) {
            r.z("ruleBlank");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: j9.k
            public final void onClick(View view3) {
                RoomLevelTaskDialog.b6(this.a, view3);
            }
        });
        View view3 = this.c;
        if (view3 == null) {
            r.z("taskBlank");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: j9.l
            public final void onClick(View view4) {
                RoomLevelTaskDialog.c6(this.a, view4);
            }
        });
        View view4 = this.h;
        if (view4 == null) {
            r.z("taskClose");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: j9.m
            public final void onClick(View view5) {
                RoomLevelTaskDialog.d6(this.a, view5);
            }
        });
        View view5 = this.g;
        if (view5 == null) {
            r.z("taskRule");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: j9.n
            public final void onClick(View view6) {
                RoomLevelTaskDialog.e6(this.a, view6);
            }
        });
        View view6 = this.e;
        if (view6 == null) {
            r.z("ruleBack");
        } else {
            view2 = view6;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: j9.o
            public final void onClick(View view7) {
                RoomLevelTaskDialog.f6(this.a, view7);
            }
        });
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

    public final void V5(q qVar) {
        g6(qVar);
    }

    protected void initiate() {
        b bVar = new b(X5());
        rc.b bVar2 = new rc.b(((BaseCustomDialogFragment) this).a);
        bVar.j(new b.InterfaceC٠٠٧٢b() { // from class: j9.p
            @Override // m7.b.InterfaceC٠٠٧٢b
            public final void a(int i) {
                RoomLevelTaskDialog.Z5(this.a, i);
            }
        });
        bVar2.setAdapter(bVar);
        MagicIndicator magicIndicator = this.i;
        c cVar = null;
        if (magicIndicator == null) {
            r.z("indicator");
            magicIndicator = null;
        }
        magicIndicator.setNavigator(bVar2);
        androidx.fragment.app.u childFragmentManager = getChildFragmentManager();
        r.g(childFragmentManager, "getChildFragmentManager(...)");
        androidx.viewpager.widget.a cVar2 = new m7.c(childFragmentManager, W5());
        c cVar3 = this.j;
        if (cVar3 == null) {
            r.z("viewPager");
            cVar3 = null;
        }
        cVar3.setAdapter(cVar2);
        MagicIndicator magicIndicator2 = this.i;
        if (magicIndicator2 == null) {
            r.z("indicator");
            magicIndicator2 = null;
        }
        c cVar4 = this.j;
        if (cVar4 == null) {
            r.z("viewPager");
            cVar4 = null;
        }
        oc.c.a(magicIndicator2, cVar4);
        c cVar5 = this.j;
        if (cVar5 == null) {
            r.z("viewPager");
        } else {
            cVar = cVar5;
        }
        cVar.setOffscreenPageLimit(2);
    }

    @Override // f8.j
    public void q0(int i) {
        q qVarY5 = Y5();
        if (qVarY5 != null) {
            qVarY5.u3(i);
        }
        dismiss();
    }

    @Override // f8.h
    public void r2() {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) this).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getRoomLevelRewardUrl(this.k, CoreManager.getCore(IAuthCore.class).getCurrentUid()));
    }
}