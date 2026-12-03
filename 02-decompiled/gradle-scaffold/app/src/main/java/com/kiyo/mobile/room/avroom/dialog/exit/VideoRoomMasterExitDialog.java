package com.kiyo.mobile.room.avroom.dialog.exit;

import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.Chronometer;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogVideoRoomMasterExitBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import g6.a;
import g6.b;
import g6.c;
import g6.d;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class VideoRoomMasterExitDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog$a d;
    static final kotlin.reflect.j[] e;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final com.hi.dhl.binding.databind.b c;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(VideoRoomMasterExitDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/exit/VideoRoomMasterExitDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(VideoRoomMasterExitDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogVideoRoomMasterExitBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        VideoRoomMasterExitDialog.e = new j[][2];
        VideoRoomMasterExitDialog$a v0 = new VideoRoomMasterExitDialog$a(0);
        VideoRoomMasterExitDialog.d = v0;
    }

    public VideoRoomMasterExitDialog() {
        super();
        n v0 = new n();
        this.b = v0;
        new b().<init>(DialogVideoRoomMasterExitBinding.class, this, 0, 4, 0);
        this.c = new b();
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog p0, android.view.View p1) {
        VideoRoomMasterExitDialog.h4(p0, p1);
    }

    public static void b4(android.widget.Chronometer p0) {
        VideoRoomMasterExitDialog.g4(p0);
    }

    public static void c4(com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog p0, android.view.View p1) {
        VideoRoomMasterExitDialog.i4(p0, p1);
    }

    private final com.tongdaxing.erban.databinding.DialogVideoRoomMasterExitBinding e4() {
        ViewDataBinding v0 = this.c.f(this, VideoRoomMasterExitDialog.e[1]);
        return ((DialogVideoRoomMasterExitBinding) v0);
    }

    private final g6.d f4() {
        Object v0 = this.b.a(this, VideoRoomMasterExitDialog.e[0]);
        return ((d) v0);
    }

    private static final void g4(android.widget.Chronometer p0) {
        long v0 = SystemClock.elapsedRealtime();
        long v2 = p0.getBase();
        String v0 = TimeUtils.secondToTimes((v0 - v2), v1);
        p0.setText(v0);
    }

    private static final void h4(com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        d p1 = p0.f4();
        if (p1 != 0) {
            p1.h2();
        }
        p0.dismiss();
    }

    private static final void i4(com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private final void j4(g6.d p0) {
        this.b.b(this, VideoRoomMasterExitDialog.e[0], p0);
    }

    protected int U3() {
        return R.layout.dialog_video_room_master_exit;
    }

    protected int V3() {
        return 80;
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            v0.dimAmount = 0;
            p0.setLayout(-1, -2);
        }
    }

    public final void d4(g6.d p0) {
        this.j4(p0);
    }

    protected void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        long v0 = v0.getElapsedRealtime();
        long v2 = SystemClock.elapsedRealtime();
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        long v4 = SystemClock.elapsedRealtime();
        v0.chronometer.setBase((v4 - (v2 - v0)), v5);
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        v0.chronometer.start();
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        a v1 = new a();
        v0.chronometer.setOnChronometerTickListener(v1);
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        b v1 = new b(this);
        v0.tvConfirm.setOnClickListener(v1);
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        c v1 = new c(this);
        v0.tvCancel.setOnClickListener(v1);
    }

    public void onDestroyView() {
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        v0.chronometer.setOnChronometerTickListener(0);
        DialogVideoRoomMasterExitBinding v0 = this.e4();
        v0.chronometer.stop();
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: VideoRoomMasterExitDialog$a ===
    // Source file: SourceFile
    public final class VideoRoomMasterExitDialog$a {
        private VideoRoomMasterExitDialog$a() {
            super();
        }

        public VideoRoomMasterExitDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog a() {
            VideoRoomMasterExitDialog v0 = new VideoRoomMasterExitDialog();
            return v0;
        }

    }
}
