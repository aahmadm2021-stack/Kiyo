package com.kiyo.mobile.room.dialog.packet;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.blankj.utilcode.util.h0;
import com.juxiao.androidx.international.widget.viewpager.c;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment;
import com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment;
import com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.constant.Dimens;
import java.util.ArrayList;
import java.util.List;
import k9.j;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import of.h;

public final class RoomLuckyBagDialog extends BaseCustomDialogFragment implements j {
    private AppCompatImageView b;
    private AppCompatImageView c;
    private MagicIndicator d;
    private c e;
    private AppCompatTextView f;
    private AppCompatImageView g;
    private AppCompatImageView h;
    private Group i;
    private Group j;
    private ConstraintLayout k;
    private final v l = new v();
    static final /* synthetic */ kotlin.reflect.j[] n = {u.f(new MutablePropertyReference1Impl(RoomLuckyBagDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0))};
    public static final a m = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLuckyBagDialog a() {
            return new RoomLuckyBagDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            RoomLuckyBagDialog.this.dismiss();
        }
    }

    private final List U5() {
        ArrayList arrayList = new ArrayList(2);
        RoomLuckyBagFragment roomLuckyBagFragmentA = RoomLuckyBagFragment.f.a();
        roomLuckyBagFragmentA.H5(this);
        arrayList.add(roomLuckyBagFragmentA);
        WorldLuckyBagFragment worldLuckyBagFragmentA = WorldLuckyBagFragment.h.a();
        worldLuckyBagFragmentA.K5(this);
        arrayList.add(worldLuckyBagFragmentA);
        return arrayList;
    }

    private final List V5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabInfo(1, getString(R.string.room_lucky_bags)));
        arrayList.add(new TabInfo(2, getString(R.string.world_lucky_bags)));
        return arrayList;
    }

    private final j W5() {
        return (j) this.l.a(this, n[0]);
    }

    public static final void X5(RoomLuckyBagDialog roomLuckyBagDialog, int i) {
        c cVar = roomLuckyBagDialog.e;
        if (cVar != null) {
            cVar.setCurrentItem(i, true);
        }
    }

    private final void Y5(boolean z) {
        Group group = this.i;
        if (group != null) {
            group.setVisibility(z ? 8 : 0);
        }
        Group group2 = this.j;
        if (group2 != null) {
            group2.setVisibility(z ? 0 : 8);
        }
    }

    public static final RoomLuckyBagDialog Z5() {
        return m.a();
    }

    public static final void a6(RoomLuckyBagDialog roomLuckyBagDialog, View view) {
        roomLuckyBagDialog.dismiss();
    }

    public static final void b6(RoomLuckyBagDialog roomLuckyBagDialog, View view) {
        roomLuckyBagDialog.Y5(true);
    }

    public static final void c6(RoomLuckyBagDialog roomLuckyBagDialog, View view) {
        roomLuckyBagDialog.Y5(false);
    }

    private final void d6(j jVar) {
        this.l.b(this, n[0], jVar);
    }

    protected void G5(View view) {
        r.h(view, "view");
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            view.setPadding(0, 0, 0, f.a(h0.a(), 20.0f) + dimens.getNewInsetsBottom());
        }
        this.b = view.findViewById(R.id.iv_close);
        this.d = view.findViewById(R.id.indicator_lucky_type);
        this.e = view.findViewById(R.id.viewPager);
        this.c = view.findViewById(R.id.explain_image_view);
        this.g = view.findViewById(R.id.iv_rule_back);
        this.h = view.findViewById(R.id.iv_rule_medal);
        this.i = view.findViewById(R.id.group_content);
        this.j = view.findViewById(R.id.group_rule);
        this.f = view.findViewById(R.id.tv_rule);
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.root);
        constraintLayoutFindViewById.setOnClickListener(new b());
        this.k = constraintLayoutFindViewById;
    }

    protected int J5() {
        return R.layout.dialog_layout_room_lucky_bag;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        AppCompatImageView appCompatImageView = this.b;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: k9.g
                public final void onClick(View view) {
                    RoomLuckyBagDialog.a6(this.a, view);
                }
            });
        }
        AppCompatImageView appCompatImageView2 = this.c;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new View.OnClickListener() { // from class: k9.h
                public final void onClick(View view) {
                    RoomLuckyBagDialog.b6(this.a, view);
                }
            });
        }
        AppCompatImageView appCompatImageView3 = this.g;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setOnClickListener(new View.OnClickListener() { // from class: k9.i
                public final void onClick(View view) {
                    RoomLuckyBagDialog.c6(this.a, view);
                }
            });
        }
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

    public final void T5(j jVar) {
        d6(jVar);
    }

    @Override // k9.j
    public void U4(String str) {
        if (str == null || str.length() == 0) {
            dismiss();
            return;
        }
        j jVarW5 = W5();
        if (jVarW5 != null) {
            jVarW5.U4(str);
        }
        dismiss();
    }

    protected void initiate() {
        String luckyBagMedalPic;
        p7.b bVar = new p7.b(((BaseCustomDialogFragment) this).a, V5());
        bVar.l(new p7.b.a() { // from class: k9.f
            @Override // p7.b.a
            public final void a(int i) {
                RoomLuckyBagDialog.X5(this.a, i);
            }
        });
        bVar.m(R.color.color_fff24861);
        bVar.n(R.color.color_ffdba757);
        bVar.o(f.a(((BaseCustomDialogFragment) this).a, 14.0f));
        bVar.j(R.color.color_ffe8044c);
        bVar.k(f.a(((BaseCustomDialogFragment) this).a, 40.0f));
        bVar.p(true);
        rc.b bVar2 = new rc.b(((BaseCustomDialogFragment) this).a);
        bVar2.setAdapter(bVar);
        bVar2.setAdjustMode(true);
        MagicIndicator magicIndicator = this.d;
        if (magicIndicator != null) {
            magicIndicator.setBackgroundResource(R.drawable.shape_lucky_bag_indicator_22);
        }
        MagicIndicator magicIndicator2 = this.d;
        if (magicIndicator2 != null) {
            magicIndicator2.setNavigator(bVar2);
        }
        androidx.fragment.app.u childFragmentManager = getChildFragmentManager();
        r.g(childFragmentManager, "getChildFragmentManager(...)");
        androidx.viewpager.widget.a cVar = new p7.c(childFragmentManager, U5());
        c cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.setAdapter(cVar);
        }
        oc.c.a(this.d, this.e);
        c cVar3 = this.e;
        if (cVar3 != null) {
            cVar3.setOffscreenPageLimit(2);
        }
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        if (clientConfigure != null && (luckyBagMedalPic = clientConfigure.getLuckyBagMedalPic()) != null) {
            if (luckyBagMedalPic.length() <= 0) {
                luckyBagMedalPic = null;
            }
            if (luckyBagMedalPic != null) {
                h.t(this.h, luckyBagMedalPic);
            }
        }
        ClientConfigure clientConfigure2 = DemoCache.readClientConfigure();
        int i = 5;
        if (clientConfigure2 != null) {
            double luckyBagFeeRatio = clientConfigure2.getLuckyBagFeeRatio();
            if (luckyBagFeeRatio > 0.0d) {
                i = (int) (luckyBagFeeRatio * ((double) 100));
            }
        }
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(R.string.rule_content, new Object[]{i + "%"}));
        }
    }

    @Override // k9.j
    public void l4(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            dismiss();
            return;
        }
        j jVarW5 = W5();
        if (jVarW5 != null) {
            jVarW5.l4(str, str2);
        }
        dismiss();
    }
}