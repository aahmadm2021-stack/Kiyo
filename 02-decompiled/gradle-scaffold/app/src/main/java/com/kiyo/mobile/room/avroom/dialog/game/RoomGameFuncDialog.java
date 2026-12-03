package com.kiyo.mobile.room.avroom.dialog.game;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.k;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.adapter.func.RoomFuncListAdapter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.room.RoomFuncItemInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m9.a;
import z4.b;

// Source file: SourceFile
public final class RoomGameFuncDialog extends com.google.android.material.bottomsheet.BottomSheetDialog implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.room.avroom.dialog.game.RoomGameFuncDialog$a e;
    static final kotlin.reflect.j[] f;
    private androidx.recyclerview.widget.RecyclerView a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final kotlin.f c;
    private final kotlin.f d;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomGameFuncDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/game/RoomGameFuncDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomGameFuncDialog.f = new j[][1];
        RoomGameFuncDialog$a v0 = new RoomGameFuncDialog$a(0);
        RoomGameFuncDialog.e = v0;
    }

    public RoomGameFuncDialog(android.content.Context p0) {
        t.f(p0, "context");
        super(p0, R.style.ErbanBottomSheetDialog);
        n p0 = new n();
        this.b = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, RoomGameFuncDialog$data$2.INSTANCE);
        this.c = p0;
        RoomGameFuncDialog$roomFuncListAdapter$2 p0 = new RoomGameFuncDialog$roomFuncListAdapter$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.d = p0;
    }

    private final java.util.List c() {
        Object v0 = this.c.getValue();
        return ((List) v0);
    }

    private final com.kiyo.mobile.room.avroom.adapter.func.RoomFuncListAdapter d() {
        Object v0 = this.d.getValue();
        return ((RoomFuncListAdapter) v0);
    }

    private final com.kiyo.mobile.room.avroom.dialog.game.a e() {
        Object v0 = this.b.a(this, RoomGameFuncDialog.f[0]);
        return ((a) v0);
    }

    private final void f() {
        ClientConfigure v0 = DemoCache.readClientConfigure();
        if (v0 != 0) {
            boolean v4 = v0.isBeansSwitch();
            if (v4 != 0) {
            } else {
            }
            if (0 != 0) {
                List v4 = this.c();
                RoomFuncItemInfo v5 = RoomFuncItemInfo.create(R.string.tv_seed_beans, R.mipmap.iv_seed_beans, 9);
                v5.setNew(1);
                t.e(v5, "apply(...)");
                v4.add(v5);
            }
        }
        if (v0 != 0) {
            int v4 = v0.getDigital_roulette_switch();
            if (v4 == 1) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                List v4 = this.c();
                RoomFuncItemInfo v5 = RoomFuncItemInfo.create(R.string.tv_roulette, R.mipmap.ic_more_roulette, 12);
                v5.setNew(1);
                t.e(v5, "apply(...)");
                v4.add(v5);
            }
        }
        List v1 = this.c();
        RoomFuncItemInfo v2 = RoomFuncItemInfo.create(R.string.tv_poker, R.mipmap.ic_more_btn_poker, 1);
        t.e(v2, "create(...)");
        v1.add(v2);
        List v1 = this.c();
        RoomFuncItemInfo v2 = RoomFuncItemInfo.create(R.string.tv_fruit, R.mipmap.ic_more_room_fruit_loops, 2);
        t.e(v2, "create(...)");
        v1.add(v2);
        List v1 = this.c();
        RoomFuncItemInfo v2 = RoomFuncItemInfo.create(R.string.tv_ferris_wheel, R.mipmap.more_btn_ferris_wheel, 3);
        t.e(v2, "create(...)");
        v1.add(v2);
        if (v0 != 0) {
            boolean v1 = v0.isLuckyBagSwitch();
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
                List v1 = this.c();
                RoomFuncItemInfo v2 = RoomFuncItemInfo.create(R.string.tv_lucky_bags, R.mipmap.ic_more_room_lucky_bag, 10);
                t.e(v2, "create(...)");
                v1.add(v2);
            }
        }
        if (v0 != 0) {
            boolean v1 = v0.isFishingSwitch();
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
                List v1 = this.c();
                RoomFuncItemInfo v2 = RoomFuncItemInfo.create(R.string.tv_ludo_fish, R.mipmap.ic_fishing, 5);
                t.e(v2, "create(...)");
                v1.add(v2);
            }
        }
        if (v0 != 0) {
            boolean v1 = v0.isAircraftSwitch();
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
                List v0 = this.c();
                RoomFuncItemInfo v1 = RoomFuncItemInfo.create(R.string.tv_ludo_aircraft, R.mipmap.ic_plane_war, 7);
                t.e(v1, "create(...)");
                v0.add(v1);
            }
        }
        List v0 = this.c();
        RoomFuncItemInfo v1 = RoomFuncItemInfo.create(R.string.tv_truntable, R.mipmap.ic_more_turntable, 13);
        t.e(v1, "create(...)");
        v0.add(v1);
        RoomFuncListAdapter v0 = this.d();
        List v1 = this.c();
        v0.setNewData(v1);
    }

    private final void g(com.kiyo.mobile.room.avroom.dialog.game.a p0) {
        this.b.b(this, RoomGameFuncDialog.f[0], p0);
    }

    public final void b(com.kiyo.mobile.room.avroom.dialog.game.a p0) {
        this.g(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.setContentView(R.layout.dialog_more);
        this.setCanceledOnTouchOutside(1);
        Window v0 = this.getWindow();
        if (v0 == 0) {
        } else {
            Window v2 = this.getWindow();
            if (v2 != 0) {
                WindowManager$LayoutParams v2 = v2.getAttributes();
                if (v2 != 0) {
                    v2.width = -1;
                    v2.height = -1;
                } else {
                }
                v0.setAttributes(0);
                View v0 = this.findViewById(R.id.room_more_g);
                if (((RecyclerView) v0) != 0) {
                    RecyclerView$ItemAnimator v2 = ((RecyclerView) v0).getItemAnimator();
                    if ((v2 instanceof DefaultItemAnimator) != 0) {
                    }
                    if (((DefaultItemAnimator) v2) == 0) {
                    } else {
                        ((DefaultItemAnimator) v2).setSupportsChangeAnimations(0);
                    }
                    Context v2 = ((RecyclerView) v0).getContext();
                    GridLayoutManager v1 = new GridLayoutManager(v2, 4);
                    ((RecyclerView) v0).setLayoutManager(v1);
                    RoomFuncListAdapter v1 = this.d();
                    ((RecyclerView) v0).setAdapter(v1);
                    ((RecyclerView) v0).setHasFixedSize(1);
                }
                this.a = ((RecyclerView) v0);
                this.f();
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        RoomFuncListAdapter p0 = this.d();
        List p0 = p0.getData();
        boolean p0 = a.a(p0);
        if (p0 != 0) {
            return;
        }
        RoomFuncListAdapter p0 = this.d();
        List p0 = p0.getData();
        Object p0 = p0.get(p2);
        if (((RoomFuncItemInfo) p0) != 0) {
            ((RoomFuncItemInfo) p0).changeSpState();
            int p1 = ((RoomFuncItemInfo) p0).getType();
            switch (p1) {
                case 1: /* branch -> @0x131 */ break;
                case 2: /* branch -> @0x117 */ break;
                case 3: /* branch -> @0xfe */ break;
                case 4: /* branch -> @0xe5 */ break;
                case 5: /* branch -> @0xcc */ break;
                case 6: /* branch -> @0xb2 */ break;
                case 7: /* branch -> @0x98 */ break;
                case 8: /* branch -> @0x7e */ break;
                case 9: /* branch -> @0x6e */ break;
                case 10: /* branch -> @0x5e */ break;
                case 11: /* branch -> @0x4e */ break;
                case 12: /* branch -> @0x37 */ break;
                case 13: /* branch -> @0x2c */ break;
            }
            a p0 = this.e();
            if (p0 != 0) {
                p0.e1();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.ROULETTE, "ROULETTE");
                    p0.c3(BaseUrl.ROULETTE, 1);
                }
                b.c("click_room_game_roulette");
                a p0 = this.e();
                if (p0 != 0) {
                    p0.i3();
                }
                b.c("click_room_game_lottery_lucky");
                a p0 = this.e();
                if (p0 != 0) {
                    p0.o3();
                }
                b.c("click_room_game_lucky_bag");
                a p0 = this.e();
                if (p0 != 0) {
                    p0.H1();
                }
                b.c("click_room_game_seed_beans");
                "click_room_game_seed_beans".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.BEJEWELED_HALF, "BEJEWELED_HALF");
                    p0.z0(BaseUrl.BEJEWELED_HALF);
                }
                b.c("click_room_game_bejeweled");
                "click_room_game_bejeweled".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.AIRCRAFT_HALF, "AIRCRAFT_HALF");
                    p0.z0(BaseUrl.AIRCRAFT_HALF);
                }
                b.c("click_room_game_aircraft");
                "click_room_game_aircraft".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.SLOT_HALF, "SLOT_HALF");
                    p0.z0(BaseUrl.SLOT_HALF);
                }
                b.c("click_room_game_slot");
                "click_room_game_slot".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.FISH_HALF, "FISH_HALF");
                    p0.z0(BaseUrl.FISH_HALF);
                }
                b.c("click_room_game_fish");
                "click_room_game_fish".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.CRAZY_DRAW, "CRAZY_DRAW");
                    p0.c3(BaseUrl.CRAZY_DRAW, "FISH_HALF");
                }
                b.c("click_room_game_crazy_draw");
                "click_room_game_crazy_draw".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.LUCK_WHEEL, "LUCK_WHEEL");
                    p0.c3(BaseUrl.LUCK_WHEEL, "FISH_HALF");
                }
                b.c("click_room_game_ferris");
                "click_room_game_ferris".changeSpState();
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.LUCK_FRUIT, "LUCK_FRUIT");
                    p0.c3(BaseUrl.LUCK_FRUIT, 0);
                }
                b.c("click_room_game_fruit");
                a p0 = this.e();
                if (p0 != 0) {
                    t.e(BaseUrl.SEAT, "SEAT");
                    p0.c3(BaseUrl.SEAT, 0);
                }
                b.c("click_room_game_seat");
            }
            this.dismiss();
        }
        return;
    }

    public void show() {
        try {
            this.show();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // === Inner / Anonymous Class: RoomGameFuncDialog$a ===
    // Source file: SourceFile
    public final class RoomGameFuncDialog$a {
        private RoomGameFuncDialog$a() {
            super();
        }

        public RoomGameFuncDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
