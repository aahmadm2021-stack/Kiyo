package com.kiyo.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.kiyo.mobile.ui.RoomNotificationActivity;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import kotlin.jvm.internal.r;

public final class NotificationClickReceiver extends BroadcastReceiver {
    public void onReceive(Context context, Intent intent) {
        r.h(context, "context");
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (currentRoomInfo.getRoomType() != 3) {
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                if (UIUtils.isTopActivity(RoomFrameActivity.class)) {
                    LogUtil.i("NotificationClickReceiver", "isTopActivity true");
                } else {
                    LogUtil.i("NotificationClickReceiver", "isTopActivity false");
                    RoomNotificationActivity.e.a(context, currentRoomInfo.getUid(), currentRoomInfo.getType(), currentRoomInfo.getAvatar());
                }
            }
        }
    }
}