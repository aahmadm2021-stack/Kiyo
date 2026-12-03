package com.kiyo.mobile.room.dialog;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import j9.c;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class RoomHourRankRuleDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog$a c;
    static final kotlin.reflect.j[] d;
    private final com.tongdaxing.erban.libcommon.ext.n b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomHourRankRuleDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/RoomHourRankRuleDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomHourRankRuleDialog.d = new j[][1];
        RoomHourRankRuleDialog$a v0 = new RoomHourRankRuleDialog$a(0);
        RoomHourRankRuleDialog.c = v0;
    }

    public RoomHourRankRuleDialog() {
        super();
        n v0 = new n();
        this.b = v0;
    }

    public static final com.kiyo.mobile.room.dialog.h a4(com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog p0) {
        h p0 = p0.c4();
        return p0;
    }

    private final com.kiyo.mobile.room.dialog.h c4() {
        Object v0 = this.b.a(this, RoomHourRankRuleDialog.d[0]);
        return ((h) v0);
    }

    public static final com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog d4() {
        RoomHourRankRuleDialog v0 = RoomHourRankRuleDialog.c.a();
        return v0;
    }

    private final void e4(com.kiyo.mobile.room.dialog.h p0) {
        this.b.b(this, RoomHourRankRuleDialog.d[0], p0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.iv_close);
            if (((AppCompatImageView) p0) != 0) {
                RoomHourRankRuleDialog$b v0 = new RoomHourRankRuleDialog$b(this);
                ((AppCompatImageView) p0).setOnClickListener(v0);
            }
        }
    }

    protected int U3() {
        return R.layout.layout_dialog_room_hour_rank_rule;
    }

    protected int V3() {
        return 80;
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

    public final void b4(com.kiyo.mobile.room.dialog.h p0) {
        this.e4(p0);
    }

    // === Inner / Anonymous Class: RoomHourRankRuleDialog$a ===
    // Source file: SourceFile
    public final class RoomHourRankRuleDialog$a {
        private RoomHourRankRuleDialog$a() {
            super();
        }

        public RoomHourRankRuleDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog a() {
            RoomHourRankRuleDialog v0 = new RoomHourRankRuleDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomHourRankRuleDialog$b ===
    // Source file: SourceFile
    public final class RoomHourRankRuleDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog a;

        RoomHourRankRuleDialog$b(com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            h p0 = RoomHourRankRuleDialog.a4(this.a);
            if (p0 != 0) {
                p0.I1();
            }
            this.a.dismiss();
        }

    }
}
