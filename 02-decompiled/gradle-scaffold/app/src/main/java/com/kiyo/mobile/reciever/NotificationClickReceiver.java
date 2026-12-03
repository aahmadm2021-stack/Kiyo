package com.kiyo.mobile.reciever;

import android.content.BroadcastReceiver;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.kiyo.mobile.ui.RoomNotificationActivity;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class NotificationClickReceiver extends android.content.BroadcastReceiver {
    public NotificationClickReceiver() {
        super();
    }

    public void onReceive(android.content.Context p0, android.content.Intent p1) {
        t.f(p0, "context");
        AvRoomDataManager p1 = AvRoomDataManager.get();
        RoomInfo p1 = p1.getCurrentRoomInfo();
        if (p1 != 0) {
            int v0 = p1.getRoomType();
            if (v0 == 3) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                boolean v0 = UIUtils.isTopActivity(RoomFrameActivity.class);
                if (v0 != 0) {
                    LogUtil.i("NotificationClickReceiver", "isTopActivity true");
                    return;
                }
                LogUtil.i("NotificationClickReceiver", "isTopActivity false");
                long v4 = 0.getUid();
                int v6 = 0.getType();
                String v7 = 0.getAvatar();
                RoomNotificationActivity.e.a("isTopActivity true", v4, v5, v6, v7);
            }
        }
    }

}