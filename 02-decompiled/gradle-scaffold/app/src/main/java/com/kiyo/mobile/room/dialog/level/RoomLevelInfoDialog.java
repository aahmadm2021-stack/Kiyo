package com.kiyo.mobile.room.dialog.level;

import a6.b;
import a6.c;
import a8.c;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelManagerFragment;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import d8.b;
import h9.h;
import io.reactivex.disposables.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import w6.a;
import w6.b;
import w6.c;

// Source file: SourceFile
public final class RoomLevelInfoDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements com.kiyo.mobile.room.avroom.fragment.level.d, com.kiyo.mobile.room.avroom.fragment.level.c {
    public static final com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog$a o;
    static final kotlin.reflect.j[] p;
    private com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo b;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView c;
    private android.widget.TextView d;
    private com.kiyo.mobile.ui.widget.PrettyIDView e;
    private android.widget.TextView f;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView g;
    private com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator h;
    private com.juxiao.androidx.international.widget.viewpager.RtlViewPager i;
    private io.reactivex.disposables.a j;
    private boolean k;
    private boolean l;
    private final com.tongdaxing.erban.libcommon.ext.n m;
    private long n;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/level/RoomLevelInfoDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomLevelInfoDialog.p = new j[][1];
        RoomLevelInfoDialog$a v0 = new RoomLevelInfoDialog$a(0);
        RoomLevelInfoDialog.o = v0;
    }

    public RoomLevelInfoDialog(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        t.f(p0, "data");
        super();
        this.b = p0;
        a p0 = new a();
        this.j = p0;
        n p0 = new n();
        this.m = p0;
    }

    public static void a4(com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog p0, android.view.View p1) {
        RoomLevelInfoDialog.k4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog p0, int p1) {
        RoomLevelInfoDialog.h4(p0, p1);
    }

    private final java.util.List d4() {
        ArrayList v0 = new ArrayList(2);
        RoomLevelInfoFragment v1 = RoomLevelInfoFragment.d.a(this.b);
        v1.V3(this);
        v0.add(v1);
        List v2 = this.b.getManagers();
        t.e(v2, "getManagers(...)");
        RoomLevelManagerFragment v1 = RoomLevelManagerFragment.i.a(v2);
        v1.o4(this);
        v0.add(v1);
        return v0;
    }

    private final String e4(int p0) {
        if (p0 != 3) {
            if (p0 != 6) {
            } else {
                Integer p0 = Integer.valueOf(R.string.video);
                Integer p0 = Integer.valueOf(R.string.music);
            }
            if (p0 != 0) {
                int p0 = p0.intValue();
                String p0 = this.getString(p0);
                t.e(p0, "getString(...)");
            } else {
            }
            return "";
        }
    }

    private final java.util.List f4() {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.room_level_info_tab_info);
        TabInfo v1 = new TabInfo(1, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.room_level_info_tab_manager);
        TabInfo v1 = new TabInfo(2, v2);
        v0.add(v1);
        return v0;
    }

    private final w6.c g4() {
        Object v0 = this.m.a(this, RoomLevelInfoDialog.p[0]);
        return ((c) v0);
    }

    private static final void h4(com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog p0, int p1) {
        t.f(p0, "this$0");
        if (p0.i == 0) {
            t.x("viewPager");
        }
        0.setCurrentItem(p1);
    }

    public static final com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog i4(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        RoomLevelInfoDialog p0 = RoomLevelInfoDialog.o.a(p0);
        return p0;
    }

    private final void j4(boolean p0) {
        this.l = p0;
        if (this.g == 0) {
            t.x("btn");
        }
        if (this.l != 0) {
        } else {
        }
        0.setImageResource(R.mipmap.room_level_task_follow);
    }

    private static final void k4(com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.k != 0) {
            t.e(p0.a, "mContext");
            RoomSettingsActivity.h.a(p0.a);
        } else {
            if (p0.a.l != 0) {
                IBaseCore p1 = CoreManager.getCore(IRoomAttentionCore.class);
                if (((IRoomAttentionCore) p1) != 0) {
                    ((IRoomAttentionCore) p1).deleteRoomAttention(p0.a.n, v1);
                    IBaseCore p1 = CoreManager.getCore(p0.a.n);
                    if (((IRoomAttentionCore) p1) != 0) {
                        ((IRoomAttentionCore) p1).roomAttention(p0.a.n, v1);
                    }
                }
            }
        }
    }

    private final void l4(w6.c p0) {
        this.m.b(this, RoomLevelInfoDialog.p[0], p0);
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.room_avatar);
        t.e(v0, "findViewById(...)");
        this.c = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.room_name);
        t.e(v0, "findViewById(...)");
        this.d = ((TextView) v0);
        View v0 = p0.findViewById(R.id.tv_id);
        t.e(v0, "findViewById(...)");
        this.e = ((PrettyIDView) v0);
        View v0 = p0.findViewById(R.id.room_type);
        t.e(v0, "findViewById(...)");
        this.f = ((TextView) v0);
        View v0 = p0.findViewById(R.id.btn);
        t.e(v0, "findViewById(...)");
        this.g = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.magic_indicator);
        t.e(v0, "findViewById(...)");
        this.h = ((MagicIndicator) v0);
        View p0 = p0.findViewById(R.id.viewpager);
        t.e(p0, "findViewById(...)");
        this.i = ((RtlViewPager) p0);
    }

    public void U1(long p0) {
        c v0 = this.g4();
        if (v0 != 0) {
            v0.l1(p0, p1);
        }
    }

    protected int U3() {
        return R.layout.dialog_layout_room_level_info;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        if (this.g == 0) {
            t.x("btn");
        }
        b v1 = new b(this);
        0.setOnClickListener(v1);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public final void c4(w6.c p0) {
        this.l4(p0);
    }

    public void d() {
        if (this.k != 0) {
            c v0 = this.g4();
            if (v0 != 0) {
                v0.d();
            }
        }
    }

    protected void initiate() {
        List v1 = this.f4();
        b v0 = new b(v1);
        b v1 = new b(this.a);
        a v2 = new a(this);
        v0.j(v2);
        v1.setAdapter(v0);
        if (this.h == 0) {
            t.x("indicator");
        }
        0.setNavigator(v1);
        FragmentManager v1 = this.getChildFragmentManager();
        t.e(v1, "getChildFragmentManager(...)");
        List v4 = this.d4();
        c v0 = new c(v1, v4);
        if (this.i == 0) {
            t.x("viewPager");
        }
        0.setAdapter(v0);
        if (this.h == 0) {
            t.x("indicator");
        }
        if (this.i == 0) {
            t.x("viewPager");
        }
        c.a(0, 0);
        if (this.i == 0) {
            t.x("viewPager");
        }
        0.setOffscreenPageLimit(2);
        if (this.c == 0) {
            t.x("roomAvatar");
        } else {
        }
        String v5 = this.b.getAvatar();
        h.h("roomAvatar", v5, 0, 0, 0, 12, 0);
        if (this.d == 0) {
            t.x("roomName");
        }
        String v1 = this.b.getTitle();
        0.setText(v1);
        if (this.e == 0) {
            t.x("roomOnwerId");
        }
        long v1 = this.b.getErbanNo();
        Long v1 = Long.valueOf(v1, "indicator");
        boolean v2 = this.b.isHasPrettyErbanNo();
        int v4 = this.b.getNoLevel();
        Integer v4 = Integer.valueOf(v4);
        0.h(v1, v2, v4);
        if (this.f == 0) {
            t.x("roomType");
        }
        int v1 = this.b.getRoomType();
        String v1 = this.e4(v1);
        0.setText(v1);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 != 0) {
            long v0 = v0.getRoomId();
        } else {
        }
        this.n = 0;
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        if (v0 == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isRoomAdmin();
            if (v0 != 0) {
            } else {
                IBaseCore v0 = CoreManager.getCore(IRoomAttentionCore.class);
                if (((IRoomAttentionCore) v0) != 0) {
                    ((IRoomAttentionCore) v0).checkAttention(this.n, v2);
                    this.k = 1;
                    if (this.g == 0) {
                        t.x("btn");
                    } else {
                    }
                    "btn".setImageResource(R.mipmap.room_level_task_setting);
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoom(boolean p0) {
        this.j4(p0);
    }

    public void onCancel(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        this.dismiss();
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        CoreManager.addClient(this);
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        this.j.d();
        CoreManager.removeClient(this);
    }

    // === Inner / Anonymous Class: RoomLevelInfoDialog$a ===
    // Source file: SourceFile
    public final class RoomLevelInfoDialog$a {
        private RoomLevelInfoDialog$a() {
            super();
        }

        public RoomLevelInfoDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog a(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
            t.f(p0, "data");
            RoomLevelInfoDialog v0 = new RoomLevelInfoDialog(p0);
            return v0;
        }

    }
}
