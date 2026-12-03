package com.kiyo.mobile.room.dialog;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.func.RoomHourRankListAdapter;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.room.presenter.video.b;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e9.b;
import j9.c;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/func/RoomHourRankListAdapter;Lcom/kiyo/mobile/room/presenter/video/c;Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;>;Lcom/kiyo/mobile/room/presenter/video/c;
@b("Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;")
public final class RoomHourRankListDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.c {
    public static final com.kiyo.mobile.room.dialog.RoomHourRankListDialog$a s;
    static final kotlin.reflect.j[] t;
    private androidx.appcompat.widget.AppCompatTextView m;
    private androidx.appcompat.widget.AppCompatImageView n;
    private long o;
    private long p;
    private final com.tongdaxing.erban.libcommon.ext.n q;
    private final android.os.Handler r;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomHourRankListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/RoomHourRankListDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomHourRankListDialog.t = new j[][1];
        RoomHourRankListDialog$a v0 = new RoomHourRankListDialog$a(0);
        RoomHourRankListDialog.s = v0;
    }

    public RoomHourRankListDialog() {
        super();
        n v0 = new n();
        this.q = v0;
        Looper v0 = Looper.getMainLooper();
        RoomHourRankListDialog$c v1 = new RoomHourRankListDialog$c(this, v0);
        this.r = v1;
    }

    public static final com.kiyo.mobile.room.dialog.RoomHourRankListDialog B4() {
        RoomHourRankListDialog v0 = RoomHourRankListDialog.s.a();
        return v0;
    }

    private final void C4(long p0, long p1) {
        this.o = p0;
        this.p = p2;
        if (Double.compare(p0, 0) > 0) {
            if (Double.compare(p2, 0) > 0) {
            } else {
            }
            this.E4(0);
        }
    }

    private final void D4(com.kiyo.mobile.room.dialog.g p0) {
        this.q.b(this, RoomHourRankListDialog.t[0], p0);
    }

    private final void E4(boolean p0) {
        this.r.removeCallbacksAndMessages(0);
        if (p0 != 0) {
            if (this.m == 0) {
            } else {
                String v2 = TimeUtils.secondToMS(this.o, v5);
                new Object[][1][0] = v2;
                String v0 = b0.c(R.string.rank_list_item_countdown, new Object[][1]);
                this.m.setText(v0);
            }
            Message v0 = Message.obtain(this.r);
            this.r.sendMessageDelayed(v0, 1000, v2);
        } else {
            if (this.m == 0) {
            } else {
                String v4 = TimeUtils.getDateTimeString(this.p, v5, "MM-dd HH:mm:ss");
                new Object[][v2][v0] = v4;
                String v0 = b0.c(R.string.rank_list_item_countdown, new Object[][v2]);
                this.m.setText(v0);
            }
            this.r.removeCallbacksAndMessages(1000);
        }
    }

    public static final long t4(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0) {
        return p0.o;
    }

    public static final long u4(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0) {
        return p0.p;
    }

    public static final androidx.appcompat.widget.AppCompatTextView v4(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0) {
        return p0.m;
    }

    public static final com.kiyo.mobile.room.dialog.g w4(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0) {
        g p0 = p0.z4();
        return p0;
    }

    public static final void x4(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0, long p1) {
        p0.o = p1;
    }

    private final com.kiyo.mobile.room.dialog.g z4() {
        Object v0 = this.q.a(this, RoomHourRankListDialog.t[0]);
        return ((g) v0);
    }

    protected com.kiyo.mobile.room.avroom.adapter.func.RoomHourRankListAdapter A4() {
        RoomHourRankListAdapter v0 = new RoomHourRankListAdapter();
        return v0;
    }

    public void D1(java.util.List p0, long p1, long p2) {
        this.C4(p1, p2, p3, p4);
        this.c4(p0);
    }

    public void K(java.util.List p0) {
        b.c(this, p0);
    }

    public void S(java.util.List p0) {
        b.e(this, p0);
    }

    protected int W3() {
        return R.layout.dialog_layout_room_hour_rank_list;
    }

    protected int X3() {
        return 80;
    }

    protected boolean Z3() {
        return 1;
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public boolean f4() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        RoomHourRankListAdapter v0 = this.A4();
        return v0;
    }

    public void j(java.util.ArrayList p0) {
        b.d(this, p0);
    }

    protected void j4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PkViewPresenter) v0).b();
    }

    protected void l4() {
        if (this.n != 0) {
            RoomHourRankListDialog$b v1 = new RoomHourRankListDialog$b(this);
            this.n.setOnClickListener(v1);
        }
        ((RoomHourRankListAdapter) this.h).setOnItemClickListener(this);
        ((RoomHourRankListAdapter) this.h).setOnItemChildClickListener(this);
    }

    protected void m4(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.tv_countdown);
        this.m = ((AppCompatTextView) v0);
        View p0 = p0.findViewById(R.id.iv_rule);
        this.n = ((AppCompatImageView) p0);
    }

    protected void o4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PkViewPresenter) v0).b();
    }

    public void onDestroyView() {
        this.r.removeCallbacksAndMessages(0);
        this.onDestroyView();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.n4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((RoomHourRankListAdapter) this.h).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((RankItemInfo) p0) != 0) {
                        boolean p1 = ((RankItemInfo) p0).isRoomOpenFlag();
                        if (p1 != 0) {
                            t.e(this.d, "mContext");
                            long v1 = ((RankItemInfo) p0).getUid();
                            int v3 = ((RankItemInfo) p0).getLivingRoomType();
                            String v4 = ((RankItemInfo) p0).getAvatar();
                            p.n(this.d, v1, v2, v3, v4, 0, 0, 48, 0);
                        } else {
                            t.e(this.d, "mContext");
                            long v1 = ((RankItemInfo) p0).getUid();
                            UserInfoActivity.l.a(this.d, v1, v2);
                        }
                    }
                }
            }
        }
    }

    public void p4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PkViewPresenter) v0).b();
    }

    public void x(java.util.List p0) {
        b.a(this, p0);
    }

    public final void y4(com.kiyo.mobile.room.dialog.g p0) {
        this.D4(p0);
    }

    // === Inner / Anonymous Class: RoomHourRankListDialog$a ===
    // Source file: SourceFile
    public final class RoomHourRankListDialog$a {
        private RoomHourRankListDialog$a() {
            super();
        }

        public RoomHourRankListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.RoomHourRankListDialog a() {
            RoomHourRankListDialog v0 = new RoomHourRankListDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomHourRankListDialog$b ===
    // Source file: SourceFile
    public final class RoomHourRankListDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.RoomHourRankListDialog a;

        RoomHourRankListDialog$b(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            g p0 = RoomHourRankListDialog.w4(this.a);
            if (p0 != 0) {
                p0.H();
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: RoomHourRankListDialog$c ===
    // Source file: SourceFile
    public final class RoomHourRankListDialog$c extends android.os.Handler {
        final com.kiyo.mobile.room.dialog.RoomHourRankListDialog a;

        RoomHourRankListDialog$c(com.kiyo.mobile.room.dialog.RoomHourRankListDialog p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            long v0 = RoomHourRankListDialog.t4(this.a);
            if (Double.compare(v0, 0) > 0) {
                long v7 = RoomHourRankListDialog.t4(this.a);
                RoomHourRankListDialog.x4(this.a, (v7 - ((long) 1000)), v8);
                AppCompatTextView p0 = RoomHourRankListDialog.v4(this.a);
                if (p0 == 0) {
                } else {
                    long v8 = RoomHourRankListDialog.t4(this.a);
                    String v8 = TimeUtils.secondToMS(v8, ((long) 1000));
                    new Object[][1][0] = v8;
                    String v7 = b0.c(R.string.rank_list_item_countdown, new Object[][1]);
                    p0.setText(v7);
                }
                long v7 = RoomHourRankListDialog.t4(this.a);
                if (Double.compare(v7, 0) > 0) {
                    Message p0 = Message.obtain();
                    this.sendMessageDelayed(p0, 1000, "MM-dd HH:mm:ss");
                } else {
                    RoomHourRankListDialog.x4(this.a, 0, v3);
                    AppCompatTextView p0 = RoomHourRankListDialog.v4(this.a);
                    if (p0 == 0) {
                    } else {
                        long v7 = RoomHourRankListDialog.u4(this.a);
                        String v1 = TimeUtils.getDateTimeString(v7, v8, "MM-dd HH:mm:ss");
                        new Object[][1][0] = v1;
                        String v1 = b0.c(R.string.rank_list_item_countdown, new Object[][1]);
                        p0.setText(v1);
                    }
                    this.removeCallbacksAndMessages(1000);
                    RoomHourRankListDialog.x4(this.a, new Object[][1], this.a);
                    AppCompatTextView p0 = RoomHourRankListDialog.v4(this.a);
                    if (p0 == 0) {
                    } else {
                        long v7 = RoomHourRankListDialog.u4(this.a);
                        String v1 = TimeUtils.getDateTimeString(v7, v8, v1);
                        new Object[][1][0] = v1;
                        String v1 = b0.c(R.string.rank_list_item_countdown, new Object[][1]);
                        p0.setText(v1);
                    }
                    this.removeCallbacksAndMessages(1000);
                }
            }
        }

    }
}
