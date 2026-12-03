package com.kiyo.mobile.room.avroom.adapter.holder;

import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class MultiRoomInviteHolder extends com.chad.library.adapter.base.BaseViewHolder {
    private com.juxiao.androidx.widget.DrawableTextView a;
    private com.juxiao.androidx.widget.DrawableTextView b;
    private com.tongdaxing.xchat_core.bean.IMChatRoomMember c;
    private long d;
    private final kotlin.f e;

    public MultiRoomInviteHolder(android.view.View p0) {
        t.f(p0, "itemView");
        super(p0);
        View v0 = p0.findViewById(R.id.tv_invite);
        this.a = ((DrawableTextView) v0);
        View p0 = p0.findViewById(R.id.tv_inviting);
        this.b = ((DrawableTextView) p0);
        MultiRoomInviteHolder$timerRunnable$2 v0 = new MultiRoomInviteHolder$timerRunnable$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = p0;
    }

    public static final long b(com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder p0) {
        return p0.d;
    }

    public static final void c(com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder p0, long p1) {
        p0.d = p1;
    }

    public static final void d(com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder p0) {
        p0.j();
    }

    private final void f() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        Handler v0 = v0.getDelayHandler();
        Runnable v1 = this.g();
        v0.removeCallbacks(v1);
    }

    private final Runnable g() {
        Object v0 = this.e.getValue();
        return ((Runnable) v0);
    }

    private final void i() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        Handler v0 = v0.getDelayHandler();
        Runnable v1 = this.g();
        v0.postDelayed(v1, 1000, v3);
    }

    private final void j() {
        if (Double.compare(this.d, 0) <= 0) {
            if (this.b == 0) {
            } else {
                this.b.setVisibility(8);
            }
            if (this.a == 0) {
            } else {
                this.a.setVisibility(0);
            }
            if (this.c != 0) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                SparseArray v1 = v1.getInviteDelayArray();
                String v0 = this.c.getAccount();
                t.e(v0, "getAccount(...)");
                int v0 = Integer.parseInt(v0);
                v1.remove(v0);
            }
            if (this.b == 0) {
            } else {
                this.b.setText("0s");
            }
            this.f();
        } else {
            if (this.a == 0) {
            } else {
                this.a.setVisibility(8);
            }
            if (this.b == 0) {
            } else {
                this.b.setVisibility("0s");
            }
            if (this.c != 0) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                SparseArray v1 = v1.getInviteDelayArray();
                String v2 = this.c.getAccount();
                t.e(v2, "getAccount(...)");
                int v2 = Integer.parseInt(v2);
                Object v1 = v1.get(v2);
                if (((IMChatRoomMember) v1) != 0) {
                    t.c(((IMChatRoomMember) v1));
                    this.f();
                } else {
                }
                if (0 == 0) {
                    AvRoomDataManager v1 = AvRoomDataManager.get();
                    SparseArray v1 = v1.getInviteDelayArray();
                    String v2 = this.c.getAccount();
                    t.e(v2, "getAccount(...)");
                    int v2 = Integer.parseInt(v2);
                    v1.put(v2, this.c);
                }
                if (this.b == 0) {
                } else {
                    StringBuilder v3 = new StringBuilder();
                    v3.append((this.d / ((long) 1000)), v2);
                    v3.append("s");
                    String v1 = v3.toString();
                    this.b.setText(v1);
                }
                this.i();
            }
        }
    }

    public final void e(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        t.f(p0, "imChatRoomMember");
        this.c = p0;
        int v0 = this.getAdapterPosition();
        StringBuilder v1 = new StringBuilder();
        v1.append("display: ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("MultiRoomInviteHolder", v0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        SparseArray v0 = v0.getInviteDelayArray();
        String v1 = p0.getAccount();
        t.e(v1, "getAccount(...)");
        int v1 = Integer.parseInt(v1);
        Object v0 = v0.get(v1);
        if (((IMChatRoomMember) v0) == 0) {
            long v0 = p0.getTerminalTime();
            long v2 = System.currentTimeMillis();
        } else {
            long v0 = v0.getTerminalTime();
            long v2 = System.currentTimeMillis();
        }
        this.d = (v0 - v2);
        this.j();
    }

    public final void h() {
        int v0 = this.getAdapterPosition();
        StringBuilder v1 = new StringBuilder();
        v1.append("onRecycled: ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("MultiRoomInviteHolder", v0);
        this.f();
    }

}