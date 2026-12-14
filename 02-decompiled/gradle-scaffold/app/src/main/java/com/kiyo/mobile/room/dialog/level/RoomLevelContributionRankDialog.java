package com.kiyo.mobile.room.dialog.level;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.juxiao.androidx.international.widget.viewpager.c;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelContributerRankFragment;
import com.kiyo.mobile.room.dialog.level.RoomLevelContributionRankDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import f8.e;
import j9.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import m7.b;

public final class RoomLevelContributionRankDialog extends BaseCustomDialogFragment implements e {
    private View b;
    private ImageView c;
    private RecycledImageView d;
    private RecycledImageView e;
    private MagicIndicator f;
    private c g;
    private long h;
    private final v i = new v();
    static final /* synthetic */ j[] k = {u.f(new MutablePropertyReference1Impl(RoomLevelContributionRankDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/level/RoomLevelInfoDialogDelegate;", 0))};
    public static final a j = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelContributionRankDialog a(long j) {
            RoomLevelContributionRankDialog roomLevelContributionRankDialog = new RoomLevelContributionRankDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_ID", j);
            roomLevelContributionRankDialog.setArguments(bundle);
            return roomLevelContributionRankDialog;
        }

        private a() {
        }
    }

    private final List V5() {
        ArrayList arrayList = new ArrayList(2);
        RoomLevelContributerRankFragment.a aVar = RoomLevelContributerRankFragment.k;
        RoomLevelContributerRankFragment roomLevelContributerRankFragmentA = aVar.a(this.h, true);
        roomLevelContributerRankFragmentA.d6(this);
        arrayList.add(roomLevelContributerRankFragmentA);
        RoomLevelContributerRankFragment roomLevelContributerRankFragmentA2 = aVar.a(this.h, false);
        roomLevelContributerRankFragmentA2.d6(this);
        arrayList.add(roomLevelContributerRankFragmentA2);
        return arrayList;
    }

    private final List W5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabInfo(1, getString(R.string.room_level_rank_tab_now)));
        arrayList.add(new TabInfo(2, getString(R.string.room_level_rank_tab_last)));
        return arrayList;
    }

    private final i X5() {
        return (i) this.i.a(this, k[0]);
    }

    public static final void Y5(RoomLevelContributionRankDialog roomLevelContributionRankDialog, int i) {
        c cVar = roomLevelContributionRankDialog.g;
        if (cVar == null) {
            r.z("viewPager");
            cVar = null;
        }
        cVar.setCurrentItem(i);
    }

    public static final RoomLevelContributionRankDialog Z5(long j2) {
        return j.a(j2);
    }

    public static final void a6(RoomLevelContributionRankDialog roomLevelContributionRankDialog, View view) {
        roomLevelContributionRankDialog.dismiss();
    }

    public static final void b6(RoomLevelContributionRankDialog roomLevelContributionRankDialog, View view) {
        roomLevelContributionRankDialog.dismiss();
    }

    public static final void c6(RoomLevelContributionRankDialog roomLevelContributionRankDialog, View view) {
        i iVarX5 = roomLevelContributionRankDialog.X5();
        if (iVarX5 != null) {
            iVarX5.c2();
        }
    }

    public static final void d6(RoomLevelContributionRankDialog roomLevelContributionRankDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) roomLevelContributionRankDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getRoomLevelRewardUrl(roomLevelContributionRankDialog.h, CoreManager.getCore(IAuthCore.class).getCurrentUid()));
    }

    private final void e6(i iVar) {
        this.i.b(this, k[0], iVar);
    }

    protected void E5(Bundle bundle) {
        long j2 = bundle != null ? bundle.getLong("ROOM_ID", 0L) : 0L;
        if (j2 <= 0) {
            dismiss();
        } else {
            this.h = j2;
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.blank_rank);
        this.c = view.findViewById(R.id.btn_reward);
        this.d = view.findViewById(R.id.btn_rule);
        this.e = view.findViewById(R.id.btn_close);
        this.f = view.findViewById(R.id.magic_indicator);
        this.g = view.findViewById(R.id.viewpager);
    }

    protected int J5() {
        return R.layout.dialog_layout_room_level_contributer_rank;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        View view = this.b;
        View view2 = null;
        if (view == null) {
            r.z("rankBlank");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: j9.a
            public final void onClick(View view3) {
                RoomLevelContributionRankDialog.a6(this.a, view3);
            }
        });
        View view3 = this.e;
        if (view3 == null) {
            r.z("btnClose");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: j9.b
            public final void onClick(View view4) {
                RoomLevelContributionRankDialog.b6(this.a, view4);
            }
        });
        View view4 = this.d;
        if (view4 == null) {
            r.z("btnRule");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: j9.c
            public final void onClick(View view5) {
                RoomLevelContributionRankDialog.c6(this.a, view5);
            }
        });
        View view5 = this.c;
        if (view5 == null) {
            r.z("btnReward");
        } else {
            view2 = view5;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: j9.d
            public final void onClick(View view6) {
                RoomLevelContributionRankDialog.d6(this.a, view6);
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

    @Override // f8.e
    public void P2(long j2) {
        i iVarX5 = X5();
        if (iVarX5 != null) {
            iVarX5.j1(j2);
        }
    }

    public final void U5(i iVar) {
        e6(iVar);
    }

    protected void initiate() {
        b bVar = new b(W5());
        rc.b bVar2 = new rc.b(((BaseCustomDialogFragment) this).a);
        bVar.j(new b.InterfaceC٠٠٧٢b() { // from class: j9.e
            @Override // m7.b.InterfaceC٠٠٧٢b
            public final void a(int i) {
                RoomLevelContributionRankDialog.Y5(this.a, i);
            }
        });
        bVar2.setAdapter(bVar);
        MagicIndicator magicIndicator = this.f;
        c cVar = null;
        if (magicIndicator == null) {
            r.z("indicator");
            magicIndicator = null;
        }
        magicIndicator.setNavigator(bVar2);
        androidx.fragment.app.u childFragmentManager = getChildFragmentManager();
        r.g(childFragmentManager, "getChildFragmentManager(...)");
        androidx.viewpager.widget.a cVar2 = new m7.c(childFragmentManager, V5());
        c cVar3 = this.g;
        if (cVar3 == null) {
            r.z("viewPager");
            cVar3 = null;
        }
        cVar3.setAdapter(cVar2);
        MagicIndicator magicIndicator2 = this.f;
        if (magicIndicator2 == null) {
            r.z("indicator");
            magicIndicator2 = null;
        }
        c cVar4 = this.g;
        if (cVar4 == null) {
            r.z("viewPager");
            cVar4 = null;
        }
        oc.c.a(magicIndicator2, cVar4);
        c cVar5 = this.g;
        if (cVar5 == null) {
            r.z("viewPager");
        } else {
            cVar = cVar5;
        }
        cVar.setOffscreenPageLimit(2);
    }
}