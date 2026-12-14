package com.kiyo.mobile.room.avroom.activity;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.kiyo.mobile.room.presenter.frame.RoomFramePresenter;
import com.tongdaxing.erban.databinding.ActivityVideoRoomMasterFinishedBinding;
import com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import of.h;

@b(RoomFramePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective
 */
public final class VideoRoomMasterFinishedActivity extends BaseMvpActivity<ga.a, RoomFramePresenter> implements ga.a {
    public static final a b = new a(null);
    private ActivityVideoRoomMasterFinishedBinding a;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, long j, long j2, String str) {
            r.h(context, "context");
            Intent intent = new Intent(context, VideoRoomMasterFinishedActivity.class);
            intent.putExtra("ROOM_ID", j);
            intent.putExtra("ROOM_UID", j2);
            intent.putExtra("ROOM_COVER", str);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final void k1(VideoRoomMasterFinishedActivity videoRoomMasterFinishedActivity, View view) {
        videoRoomMasterFinishedActivity.finish();
    }

    public boolean blackStatusBar() {
        return false;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBindingInflate = ActivityVideoRoomMasterFinishedBinding.inflate(getLayoutInflater());
        this.a = activityVideoRoomMasterFinishedBindingInflate;
        setContentView(activityVideoRoomMasterFinishedBindingInflate.getRoot());
        long longExtra = getIntent().getLongExtra("ROOM_ID", 0L);
        long longExtra2 = getIntent().getLongExtra("ROOM_UID", 0L);
        String stringExtra = getIntent().getStringExtra("ROOM_COVER");
        getMvpPresenter().l(longExtra, longExtra2);
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding = null;
        if (stringExtra == null || stringExtra.length() == 0) {
            UserInfo cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(longExtra2);
            CharSequence avatar = cacheUserInfoByUid != null ? cacheUserInfoByUid.getAvatar() : null;
            if (avatar == null || avatar.length() == 0) {
                ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding2 = this.a;
                if (activityVideoRoomMasterFinishedBinding2 == null) {
                    r.z("_binding");
                    activityVideoRoomMasterFinishedBinding2 = null;
                }
                activityVideoRoomMasterFinishedBinding2.avatarIv.setImageResource(R.mipmap.ic_live_prepare_audio_background);
            } else {
                ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding3 = this.a;
                if (activityVideoRoomMasterFinishedBinding3 == null) {
                    r.z("_binding");
                    activityVideoRoomMasterFinishedBinding3 = null;
                }
                h.j(activityVideoRoomMasterFinishedBinding3.avatarIv, avatar, false, 200, 0, 8, (Object) null);
            }
        } else {
            ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding4 = this.a;
            if (activityVideoRoomMasterFinishedBinding4 == null) {
                r.z("_binding");
                activityVideoRoomMasterFinishedBinding4 = null;
            }
            h.j(activityVideoRoomMasterFinishedBinding4.avatarIv, stringExtra, false, 200, 0, 8, (Object) null);
        }
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding5 = this.a;
        if (activityVideoRoomMasterFinishedBinding5 == null) {
            r.z("_binding");
        } else {
            activityVideoRoomMasterFinishedBinding = activityVideoRoomMasterFinishedBinding5;
        }
        activityVideoRoomMasterFinishedBinding.exitBtn.setOnClickListener(new View.OnClickListener() { // from class: i7.x0
            public final void onClick(View view) {
                VideoRoomMasterFinishedActivity.k1(this.a, view);
            }
        });
    }

    @Override // ga.a
    public void q3(LiveRoomFinishInfo liveRoomFinishInfo) {
        if (liveRoomFinishInfo == null) {
            return;
        }
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding = this.a;
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding2 = null;
        if (activityVideoRoomMasterFinishedBinding == null) {
            r.z("_binding");
            activityVideoRoomMasterFinishedBinding = null;
        }
        activityVideoRoomMasterFinishedBinding.liveTimeTv.setText(StringUtils.isNotEmpty(liveRoomFinishInfo.getLiveTime()) ? liveRoomFinishInfo.getLiveTime() : "00:00:00");
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding3 = this.a;
        if (activityVideoRoomMasterFinishedBinding3 == null) {
            r.z("_binding");
            activityVideoRoomMasterFinishedBinding3 = null;
        }
        activityVideoRoomMasterFinishedBinding3.beholderTv.setText(String.valueOf(liveRoomFinishInfo.getWatchNum()));
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding4 = this.a;
        if (activityVideoRoomMasterFinishedBinding4 == null) {
            r.z("_binding");
            activityVideoRoomMasterFinishedBinding4 = null;
        }
        activityVideoRoomMasterFinishedBinding4.earningsTv.setText(String.valueOf(liveRoomFinishInfo.getRedBeanNum()));
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding5 = this.a;
        if (activityVideoRoomMasterFinishedBinding5 == null) {
            r.z("_binding");
        } else {
            activityVideoRoomMasterFinishedBinding2 = activityVideoRoomMasterFinishedBinding5;
        }
        activityVideoRoomMasterFinishedBinding2.addFansTv.setText(String.valueOf(liveRoomFinishInfo.getFansNum()));
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}