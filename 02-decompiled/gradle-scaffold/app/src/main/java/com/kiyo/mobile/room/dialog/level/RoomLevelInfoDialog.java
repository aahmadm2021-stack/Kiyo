package com.kiyo.mobile.room.dialog.level;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.androidx.international.widget.viewpager.c;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelManagerFragment;
import com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import f8.d;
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
import of.h;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L387 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner() && !AvRoomDataManager.get().isRoomAdmin()) {
 */

public final class RoomLevelInfoDialog extends BaseCustomDialogFragment implements e, d {
    private View b;
    private RecycledImageView c;
    private NickNameView d;
    private PrettyIDView e;
    private TextView f;
    private RecycledImageView g;
    private MagicIndicator h;
    private c i;
    private RoomLevelInfo j;
    private boolean l;
    private boolean m;
    private long o;
    static final /* synthetic */ j[] q = {u.f(new MutablePropertyReference1Impl(RoomLevelInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/level/RoomLevelInfoDialogDelegate;", 0))};
    public static final a p = new a(null);
    private io.reactivex.disposables.a k = new io.reactivex.disposables.a();
    private final v n = new v();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelInfoDialog a(RoomLevelInfo roomLevelInfo) {
            r.h(roomLevelInfo, "data");
            RoomLevelInfoDialog roomLevelInfoDialog = new RoomLevelInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ROOM_LEVEL_INFO", roomLevelInfo);
            roomLevelInfoDialog.setArguments(bundle);
            return roomLevelInfoDialog;
        }

        private a() {
        }
    }

    private final List T5() {
        ArrayList arrayList = new ArrayList(2);
        RoomLevelInfoFragment.a aVar = RoomLevelInfoFragment.d;
        RoomLevelInfo roomLevelInfo = this.j;
        RoomLevelInfo roomLevelInfo2 = null;
        if (roomLevelInfo == null) {
            r.z("data");
            roomLevelInfo = null;
        }
        RoomLevelInfoFragment roomLevelInfoFragmentA = aVar.a(roomLevelInfo);
        roomLevelInfoFragmentA.N5(this);
        arrayList.add(roomLevelInfoFragmentA);
        RoomLevelManagerFragment.a aVar2 = RoomLevelManagerFragment.i;
        RoomLevelInfo roomLevelInfo3 = this.j;
        if (roomLevelInfo3 == null) {
            r.z("data");
        } else {
            roomLevelInfo2 = roomLevelInfo3;
        }
        List managers = roomLevelInfo2.getManagers();
        r.g(managers, "getManagers(...)");
        RoomLevelManagerFragment roomLevelManagerFragmentA = aVar2.a(managers);
        roomLevelManagerFragmentA.d6(this);
        arrayList.add(roomLevelManagerFragmentA);
        return arrayList;
    }

    private final String U5(int i) {
        Integer numValueOf;
        if (i != 3) {
            numValueOf = i != 6 ? null : R.string.video;
        } else {
            numValueOf = Integer.valueOf(R.string.music);
        }
        if (numValueOf == null) {
            return "";
        }
        String string = getString(numValueOf.intValue());
        r.g(string, "getString(...)");
        return string;
    }

    private final List V5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabInfo(1, getString(R.string.room_level_info_tab_info)));
        arrayList.add(new TabInfo(2, getString(R.string.room_level_info_tab_manager)));
        return arrayList;
    }

    private final i W5() {
        return (i) this.n.a(this, q[0]);
    }

    public static final void X5(RoomLevelInfoDialog roomLevelInfoDialog, int i) {
        c cVar = roomLevelInfoDialog.i;
        if (cVar == null) {
            r.z("viewPager");
            cVar = null;
        }
        cVar.setCurrentItem(i);
    }

    public static final RoomLevelInfoDialog Y5(RoomLevelInfo roomLevelInfo) {
        return p.a(roomLevelInfo);
    }

    private final void Z5(boolean z) {
        this.m = z;
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView == null) {
            r.z("btn");
            appCompatImageView = null;
        }
        appCompatImageView.setImageResource(this.m ? R.mipmap.room_level_task_followed : R.mipmap.room_level_task_follow);
    }

    public static final void a6(RoomLevelInfoDialog roomLevelInfoDialog, View view) {
        roomLevelInfoDialog.dismiss();
    }

    public static final void b6(RoomLevelInfoDialog roomLevelInfoDialog, View view) {
        if (roomLevelInfoDialog.l) {
            RoomSettingsActivity.a aVar = RoomSettingsActivity.i;
            Context context = ((BaseCustomDialogFragment) roomLevelInfoDialog).a;
            r.g(context, "mContext");
            aVar.a(context);
            return;
        }
        if (roomLevelInfoDialog.m) {
            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
            if (core != null) {
                core.deleteRoomAttention(roomLevelInfoDialog.o);
                return;
            }
            return;
        }
        IRoomAttentionCore core2 = CoreManager.getCore(IRoomAttentionCore.class);
        if (core2 != null) {
            core2.roomAttention(roomLevelInfoDialog.o);
        }
    }

    private final void c6(i iVar) {
        this.n.b(this, q[0], iVar);
    }

    protected void E5(Bundle bundle) {
        RoomLevelInfo roomLevelInfo = bundle != null ? (RoomLevelInfo) bundle.getParcelable("ROOM_LEVEL_INFO") : null;
        if (roomLevelInfo != null) {
            this.j = roomLevelInfo;
        } else {
            dismiss();
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.blank_close);
        this.c = view.findViewById(R.id.room_avatar);
        this.d = view.findViewById(R.id.room_name);
        this.e = view.findViewById(R.id.tv_id);
        this.f = view.findViewById(R.id.room_type);
        this.g = view.findViewById(R.id.btn);
        this.h = view.findViewById(R.id.magic_indicator);
        this.i = view.findViewById(R.id.viewpager);
    }

    protected int J5() {
        return R.layout.dialog_layout_room_level_info;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        View view = this.b;
        View view2 = null;
        if (view == null) {
            r.z("blankClose");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: j9.g
            public final void onClick(View view3) {
                RoomLevelInfoDialog.a6(this.a, view3);
            }
        });
        View view3 = this.g;
        if (view3 == null) {
            r.z("btn");
        } else {
            view2 = view3;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: j9.h
            public final void onClick(View view4) {
                RoomLevelInfoDialog.b6(this.a, view4);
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
    public void P2(long j) {
        i iVarW5 = W5();
        if (iVarW5 != null) {
            iVarW5.j1(j);
        }
    }

    public final void S5(i iVar) {
        c6(iVar);
    }

    @Override // f8.d
    public void c() {
        i iVarW5 = W5();
        if (iVarW5 != null) {
            iVarW5.c();
        }
    }

    protected void initiate() {
        ImageView imageView;
        PrettyIDView prettyIDView;
        b bVar = new b(V5());
        rc.b bVar2 = new rc.b(((BaseCustomDialogFragment) this).a);
        bVar.j(new b.InterfaceC٠٠٧٢b() { // from class: j9.f
            @Override // m7.b.InterfaceC٠٠٧٢b
            public final void a(int i) {
                RoomLevelInfoDialog.X5(this.a, i);
            }
        });
        bVar2.setAdapter(bVar);
        MagicIndicator magicIndicator = this.h;
        AppCompatImageView appCompatImageView = null;
        if (magicIndicator == null) {
            r.z("indicator");
            magicIndicator = null;
        }
        magicIndicator.setNavigator(bVar2);
        androidx.fragment.app.u childFragmentManager = getChildFragmentManager();
        r.g(childFragmentManager, "getChildFragmentManager(...)");
        androidx.viewpager.widget.a cVar = new m7.c(childFragmentManager, T5());
        c cVar2 = this.i;
        if (cVar2 == null) {
            r.z("viewPager");
            cVar2 = null;
        }
        cVar2.setAdapter(cVar);
        MagicIndicator magicIndicator2 = this.h;
        if (magicIndicator2 == null) {
            r.z("indicator");
            magicIndicator2 = null;
        }
        c cVar3 = this.i;
        if (cVar3 == null) {
            r.z("viewPager");
            cVar3 = null;
        }
        oc.c.a(magicIndicator2, cVar3);
        c cVar4 = this.i;
        if (cVar4 == null) {
            r.z("viewPager");
            cVar4 = null;
        }
        cVar4.setOffscreenPageLimit(2);
        ImageView imageView2 = this.c;
        if (imageView2 == null) {
            r.z("roomAvatar");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        RoomLevelInfo roomLevelInfo = this.j;
        if (roomLevelInfo == null) {
            r.z("data");
            roomLevelInfo = null;
        }
        h.W(imageView, roomLevelInfo.getAvatar(), 0, 0, 6, (Object) null);
        TextView textView = this.d;
        if (textView == null) {
            r.z("roomName");
            textView = null;
        }
        RoomLevelInfo roomLevelInfo2 = this.j;
        if (roomLevelInfo2 == null) {
            r.z("data");
            roomLevelInfo2 = null;
        }
        textView.setText(roomLevelInfo2.getTitle());
        RoomLevelInfo roomLevelInfo3 = this.j;
        if (roomLevelInfo3 == null) {
            r.z("data");
            roomLevelInfo3 = null;
        }
        textView.setVipGrade(Integer.valueOf(roomLevelInfo3.getVipGrade()));
        PrettyIDView prettyIDView2 = this.e;
        if (prettyIDView2 == null) {
            r.z("roomOnwerId");
            prettyIDView = null;
        } else {
            prettyIDView = prettyIDView2;
        }
        RoomLevelInfo roomLevelInfo4 = this.j;
        if (roomLevelInfo4 == null) {
            r.z("data");
            roomLevelInfo4 = null;
        }
        Long lValueOf = Long.valueOf(roomLevelInfo4.getErbanNo());
        RoomLevelInfo roomLevelInfo5 = this.j;
        if (roomLevelInfo5 == null) {
            r.z("data");
            roomLevelInfo5 = null;
        }
        boolean zIsHasPrettyErbanNo = roomLevelInfo5.isHasPrettyErbanNo();
        RoomLevelInfo roomLevelInfo6 = this.j;
        if (roomLevelInfo6 == null) {
            r.z("data");
            roomLevelInfo6 = null;
        }
        PrettyIDView.j(prettyIDView, lValueOf, zIsHasPrettyErbanNo, Integer.valueOf(roomLevelInfo6.getNoLevel()), false, 8, null);
        TextView textView2 = this.f;
        if (textView2 == null) {
            r.z("roomType");
            textView2 = null;
        }
        RoomLevelInfo roomLevelInfo7 = this.j;
        if (roomLevelInfo7 == null) {
            r.z("data");
            roomLevelInfo7 = null;
        }
        textView2.setText(U5(roomLevelInfo7.getRoomType()));
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.o = roomInfo != null ? roomInfo.getRoomId() : 0L;
        if (!AvRoomDataManager.get().isRoomOwner() && !AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
            if (core != null) {
                core.checkAttention(this.o);
                return;
            }
            return;
        }
        this.l = true;
        AppCompatImageView appCompatImageView2 = this.g;
        if (appCompatImageView2 == null) {
            r.z("btn");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        appCompatImageView.setImageResource(R.mipmap.room_level_task_setting);
    }

    @Override // f8.d
    public void j() {
        i iVarW5;
        if (!this.l || (iVarW5 = W5()) == null) {
            return;
        }
        iVarW5.j();
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        Z5(z);
    }

    public void onCancel(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CoreManager.addClient(this);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        this.k.d();
        CoreManager.removeClient(this);
    }
}