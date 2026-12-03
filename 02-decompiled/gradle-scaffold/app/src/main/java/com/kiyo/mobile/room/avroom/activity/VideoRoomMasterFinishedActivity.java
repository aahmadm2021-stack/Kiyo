package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.presenter.frame.RoomFramePresenter;
import com.kiyo.mobile.room.presenter.frame.a;
import com.tongdaxing.erban.databinding.ActivityVideoRoomMasterFinishedBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/room/presenter/frame/b;Lcom/kiyo/mobile/room/presenter/frame/RoomFramePresenter;>;Lcom/kiyo/mobile/room/presenter/frame/b;
@b("Lcom/kiyo/mobile/room/presenter/frame/RoomFramePresenter;")
public final class VideoRoomMasterFinishedActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.room.presenter.frame.b {
    public static final com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity$a b;
    private com.tongdaxing.erban.databinding.ActivityVideoRoomMasterFinishedBinding a;

    static {
        VideoRoomMasterFinishedActivity$a v0 = new VideoRoomMasterFinishedActivity$a(0);
        VideoRoomMasterFinishedActivity.b = v0;
    }

    public VideoRoomMasterFinishedActivity() {
        super();
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity p0, android.view.View p1) {
        VideoRoomMasterFinishedActivity.n1(p0, p1);
    }

    private static final void n1(com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    public void E() {
        a.e(this);
    }

    public void Q2(com.tongdaxing.xchat_core.bean.room.RoomClosedInfo p0) {
        a.b(this, p0);
    }

    public void Z2() {
        a.d(this);
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public void g2() {
        a.c(this);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityVideoRoomMasterFinishedBinding p0 = ActivityVideoRoomMasterFinishedBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Intent p0 = this.getIntent();
        long v3 = p0.getLongExtra("ROOM_ID", 0, v2);
        Intent p0 = this.getIntent();
        long v0 = p0.getLongExtra("ROOM_UID", 0, v2);
        Intent p0 = this.getIntent();
        String v6 = p0.getStringExtra("ROOM_COVER");
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((RoomFramePresenter) p0).j(v3, v4, v0, 0);
        if (v6 != 0) {
            int v2 = v6.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                IBaseCore v2 = CoreManager.getCore(IUserCore.class);
                UserInfo v0 = ((IUserCore) v2).getCacheUserInfoByUid(v0, 0);
                if (v0 != 0) {
                    if (this.a == 0) {
                        t.x("_binding");
                    }
                    String v2 = v0.getAvatar();
                    int v0 = v0.getGender();
                    h.g(0.avatarIv, v2, 0, 200, v0);
                    if (this.a == 0) {
                        t.x("_binding");
                    }
                    h.h(0.avatarIv, v6, 0, 200, 0, 8, 0);
                }
                if (this.a == 0) {
                    t.x("_binding");
                } else {
                }
                p0 v0 = new p0(this);
                this.a.exitBtn.setOnClickListener(v0);
            }
        }
    }

    public void s0(com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo p0) {
        if (p0 == 0) {
            return;
        }
        if (this.a == 0) {
            t.x("_binding");
        }
        String v3 = p0.getLiveTime();
        boolean v3 = StringUtils.isNotEmpty(v3);
        if (v3 != 0) {
            String v3 = p0.getLiveTime();
        } else {
        }
        0.liveTimeTv.setText("00:00:00");
        if (this.a == 0) {
            t.x("_binding");
        }
        int v3 = p0.getWatchNum();
        String v3 = String.valueOf(v3);
        0.beholderTv.setText(v3);
        if (this.a == 0) {
            t.x("_binding");
        }
        double v3 = p0.getRedBeanNum();
        String v3 = String.valueOf(v3, v4);
        0.earningsTv.setText(v3);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        int p0 = p0.getFansNum();
        String p0 = String.valueOf(p0);
        this.a.addFansTv.setText(p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: VideoRoomMasterFinishedActivity$a ===
    // Source file: SourceFile
    public final class VideoRoomMasterFinishedActivity$a {
        private VideoRoomMasterFinishedActivity$a() {
            super();
        }

        public VideoRoomMasterFinishedActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1, long p2, String p3) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, VideoRoomMasterFinishedActivity.class);
            v0.putExtra("ROOM_ID", p1, p2);
            v0.putExtra("ROOM_UID", p3, p4);
            v0.putExtra("ROOM_COVER", p5);
            p0.startActivity(v0);
        }

    }
}
