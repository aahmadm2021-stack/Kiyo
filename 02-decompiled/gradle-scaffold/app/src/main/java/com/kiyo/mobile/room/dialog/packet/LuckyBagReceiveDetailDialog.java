package com.kiyo.mobile.room.dialog.packet;

import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import h9.h;
import kotlin.jvm.internal.t;
import x6.a;
import x6.b;

// Source file: SourceFile
public final class LuckyBagReceiveDetailDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog$a k;
    private androidx.appcompat.widget.AppCompatImageView b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private androidx.appcompat.widget.AppCompatImageView e;
    private androidx.appcompat.widget.AppCompatTextView f;
    private androidx.appcompat.widget.AppCompatTextView g;
    private androidx.appcompat.widget.AppCompatImageView h;
    private com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo i;
    private int j;

    static {
        LuckyBagReceiveDetailDialog$a v0 = new LuckyBagReceiveDetailDialog$a(0);
        LuckyBagReceiveDetailDialog.k = v0;
    }

    public LuckyBagReceiveDetailDialog() {
        super();
    }

    public static void a4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog p0, android.view.View p1) {
        LuckyBagReceiveDetailDialog.d4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog p0, android.view.View p1) {
        LuckyBagReceiveDetailDialog.e4(p0, p1);
    }

    public static final com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog c4(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0, int p1) {
        LuckyBagReceiveDetailDialog p0 = LuckyBagReceiveDetailDialog.k.a(p0, p1);
        return p0;
    }

    private static final void d4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.i != 0) {
            t.e(p0.a, "mContext");
            RoomLuckyBagRecordActivity.i.a(p0.a, p0.i);
        }
        p0.dismiss();
    }

    private static final void e4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Parcelable v0 = p0.getParcelable("LUCKY_BAG_INFO");
            this.i = ((LuckyBagInfo) v0);
            int p0 = p0.getInt("LUCKY_BAG_RECEIVE_GOLD", 0);
            this.j = p0;
        }
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        if (this.i == 0) {
            this.dismiss();
            return;
        }
        View v0 = p0.findViewById(R.id.iv_avatar);
        this.b = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.tv_nick);
        this.c = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.tv_gold);
        this.d = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.iv_gold);
        this.e = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.tv_tips);
        this.f = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.tv_receive_detail);
        this.g = ((AppCompatTextView) v0);
        View p0 = p0.findViewById(R.id.iv_close);
        this.h = ((AppCompatImageView) p0);
    }

    protected int U3() {
        return R.layout.dialog_lucky_bag_receive_detail;
    }

    protected void W3() {
        if (this.g != 0) {
            a v1 = new a(this);
            this.g.setOnClickListener(v1);
        }
        if (this.h != 0) {
            b v1 = new b(this);
            this.h.setOnClickListener(v1);
        }
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    protected void initiate() {
        if (this.i != 0) {
            if (this.d == 0) {
            } else {
                String v2 = String.valueOf(this.j);
                this.d.setText(v2);
            }
            String v4 = this.i.getAvatar();
            h.h(this.b, v4, 1, 0, 0, 12, 0);
            if (this.c == 0) {
            } else {
                String v0 = this.i.getNick();
                this.c.setText(v0);
            }
            if (this.e == 0) {
            } else {
                if (this.j > 0) {
                } else {
                }
                this.e.setVisibility(4);
            }
            if (this.d == 0) {
            } else {
                if (this.j > 0) {
                } else {
                }
                this.d.setVisibility(4);
            }
            if (this.f == 0) {
            } else {
                if (this.j > 0) {
                } else {
                }
                String v1 = this.getString(R.string.grab_lucky_bag_tips_fail);
                this.f.setText(v1);
            }
        }
    }

    // === Inner / Anonymous Class: LuckyBagReceiveDetailDialog$a ===
    // Source file: SourceFile
    public final class LuckyBagReceiveDetailDialog$a {
        private LuckyBagReceiveDetailDialog$a() {
            super();
        }

        public LuckyBagReceiveDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog a(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0, int p1) {
            t.f(p0, "luckyBagInfo");
            LuckyBagReceiveDetailDialog v0 = new LuckyBagReceiveDetailDialog();
            Bundle v1 = new Bundle();
            v1.putParcelable("LUCKY_BAG_INFO", p0);
            v1.putInt("LUCKY_BAG_RECEIVE_GOLD", p1);
            v0.setArguments(v1);
            return v0;
        }

    }
}
