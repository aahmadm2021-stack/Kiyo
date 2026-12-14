package com.kiyo.mobile.room.avroom.dialog.exit;

import com.kiyo.mobile.R;

import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Chronometer;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.tongdaxing.erban.databinding.DialogVideoRoomMasterExitBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import v7.g;
import vh.l;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective
 */

public final class VideoRoomMasterExitDialog extends BaseCustomDialogFragment {
    private final v b = new v();
    private final b c = new b(DialogVideoRoomMasterExitBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] e = {u.f(new MutablePropertyReference1Impl(VideoRoomMasterExitDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/exit/VideoRoomMasterExitDialogDelegate;", 0)), u.i(new PropertyReference1Impl(VideoRoomMasterExitDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogVideoRoomMasterExitBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final VideoRoomMasterExitDialog a() {
            return new VideoRoomMasterExitDialog();
        }

        private a() {
        }
    }

    private final DialogVideoRoomMasterExitBinding U5() {
        return (DialogVideoRoomMasterExitBinding) this.c.g(this, e[1]);
    }

    private final g V5() {
        return (g) this.b.a(this, e[0]);
    }

    public static final void W5(Chronometer chronometer) {
        chronometer.setText(TimeUtils.secondToTimes(SystemClock.elapsedRealtime() - chronometer.getBase()));
    }

    public static final void X5(VideoRoomMasterExitDialog videoRoomMasterExitDialog, View view) {
        g gVarV5 = videoRoomMasterExitDialog.V5();
        if (gVarV5 != null) {
            gVarV5.u4();
        }
        videoRoomMasterExitDialog.dismiss();
    }

    public static final void Y5(VideoRoomMasterExitDialog videoRoomMasterExitDialog, View view) {
        videoRoomMasterExitDialog.dismiss();
    }

    public static final void Z5(VideoRoomMasterExitDialog videoRoomMasterExitDialog, View view) {
        videoRoomMasterExitDialog.dismiss();
    }

    private final void a6(g gVar) {
        this.b.b(this, e[0], gVar);
    }

    protected int J5() {
        return R.layout.dialog_video_room_master_exit;
    }

    protected int K5() {
        return 80;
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

    public final void T5(g gVar) {
        a6(gVar);
    }

    protected void initiate() {
        U5().chronometer.setBase(SystemClock.elapsedRealtime() - (SystemClock.elapsedRealtime() - AvRoomDataManager.get().getElapsedRealtime()));
        U5().chronometer.start();
        U5().chronometer.setOnChronometerTickListener(new Chronometer.OnChronometerTickListener() { // from class: v7.c
            public final void onChronometerTick(Chronometer chronometer) {
                VideoRoomMasterExitDialog.W5(chronometer);
            }
        });
        U5().tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: v7.d
            public final void onClick(View view) {
                VideoRoomMasterExitDialog.X5(this.a, view);
            }
        });
        U5().tvCancel.setOnClickListener(new View.OnClickListener() { // from class: v7.e
            public final void onClick(View view) {
                VideoRoomMasterExitDialog.Y5(this.a, view);
            }
        });
        U5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: v7.f
            public final void onClick(View view) {
                VideoRoomMasterExitDialog.Z5(this.a, view);
            }
        });
    }

    public void onDestroyView() {
        U5().chronometer.setOnChronometerTickListener((Chronometer.OnChronometerTickListener) null);
        U5().chronometer.stop();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}