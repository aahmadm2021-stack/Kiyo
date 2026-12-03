package com.kiyo.mobile.room.model;

import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import java.util.Map;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class b extends com.tongdaxing.xchat_core.model.BaseMvpModel {
    public b() {
        super();
    }

    public final void a(int p0, boolean p1, String p2, String p3, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p4) {
        t.f(p2, "roomId");
        t.f(p3, "queryUid");
        t.f(p4, "callback");
        AvRoomDataManager v2 = AvRoomDataManager.get();
        RoomInfo v2 = v2.getCurrentRoomInfo();
        if (v2 != 0) {
            Map v2 = this.getDefaultParams();
            String p0 = String.valueOf(p0);
            v2.put("pageNum", p0);
            v2.put("pageSize", "20");
            v2.put("roomId", p2);
            if (p1 != 0) {
                v2.put("queryUid", p3);
            }
            if (p1 != 0) {
                String p0 = UriProvider.multiContributeList();
            } else {
                String p0 = UriProvider.pkContributeList();
            }
            this.getRequest(p0, v2, p4);
        } else {
        }
        if (0 == 0) {
            p4.onFailure(-1, "roomInfo is null");
        }
    }

    public final void b(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        t.f(p0, "callback");
        Map v0 = this.getDefaultParams();
        v0.put("type", "1");
        v0.put("datetype", "7");
        v0.put("rankRegion", "-1");
        String v1 = UriProvider.getRankList();
        this.getRequest(v1, v0, p0);
    }

    public final void c(int p0, boolean p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        t.f(p2, "callBack");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            String p0 = String.valueOf(p0);
            v1.put("pageNum", p0);
            v1.put("pageSize", "20");
            if (p1 != 0) {
                String p0 = UriProvider.getInviteFollowList();
            } else {
                String p0 = UriProvider.getInviteAgencyList();
            }
            this.getRequest(p0, v1, p2);
        }
    }

    public final void d(int p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        t.f(p1, "callBack");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            String p0 = String.valueOf(p0);
            v1.put("pageNum", p0);
            long v2 = v0.getRoomId();
            String p0 = String.valueOf(v2, v3);
            v1.put("roomId", p0);
            v1.put("pageSize", "20");
            String p0 = UriProvider.getPkRecommendList();
            this.getRequest(p0, v1, p1);
        }
    }

    public final void e(String p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        t.f(p0, "searchKey");
        t.f(p1, "callBack");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            v1.put("searchText", p0);
            String p0 = UriProvider.getSearchList();
            this.getRequest(p0, v1, p1);
        }
    }

}