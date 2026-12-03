package com.kiyo.mobile.model.redpackage;

import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagRecordInfo;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import j9.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.t;
import m9.a;

// Source file: SourceFile
public final class RedPacketModel extends com.tongdaxing.xchat_core.model.BaseMvpModel {
    public RedPacketModel() {
        super();
    }

    public final void a(long p0, String p1, String p2, boolean p3, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p4) {
        t.f(p2, "totalGold");
        t.f(p3, "bagNum");
        Map v2 = this.getDefaultParams();
        t.c(v2);
        String p0 = String.valueOf(p0, p1);
        v2.put("roomId", p0);
        v2.put("totalGold", p2);
        v2.put("bagNum", p3);
        if (p4 != 0) {
        } else {
        }
        v2.put("bagType", "ALL");
        String p0 = UriProvider.createRoomLuckyBag();
        this.postRequest(p0, v2, p5);
    }

    public final void b(long p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1, int p2, j9.a p3) {
        t.f(p2, "luckyBagDetailInfo");
        t.f(p4, "callBack");
        Map v0 = this.getDefaultParams();
        t.c(v0);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p1 = String.valueOf(p3);
        v0.put("pageNum", p1);
        v0.put("pageSize", "20");
        long p0 = p2.getLuckyBagsId();
        String p0 = String.valueOf(p0, "20");
        v0.put("luckyBagsId", p0);
        String p0 = UriProvider.getRoomLuckyDetailList();
        RedPacketModel$getRoomLuckyDetailList$1 p1 = new RedPacketModel$getRoomLuckyDetailList$1(p3, p4, p2);
        this.getRequest(p0, v0, p1);
    }

    public final void c(long p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        t.f(p2, "luckyBagInfo");
        t.f(p3, "callBack");
        Map v0 = this.getDefaultParams();
        t.c(v0);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        long p0 = p2.getLuckyBagsId();
        String p0 = String.valueOf(p0, p1);
        v0.put("luckyBagsId", p0);
        String p0 = UriProvider.grabRoomLuckyBag();
        this.postRequest(p0, v0, p3);
    }

    public final void d(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        t.c(v0);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.initRoomLuckyBag();
        p0.getRequest(p1, v0, p2);
    }

    // === Inner / Anonymous Class: RedPacketModel$getRoomLuckyDetailList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/lucky/LuckyBagRecordInfo;>;
    public final class RedPacketModel$getRoomLuckyDetailList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final j9.a b;
        final com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo c;

        RedPacketModel$getRoomLuckyDetailList$1(int p0, j9.a p1, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagRecordInfo p1) {
            t.f(p0, "message");
            t.f(p1, "luckyBagRecordInfo");
            if (this.a == 1) {
                List p0 = p1.getRecords();
                boolean p0 = a.b(p0);
                if (p0 != 0) {
                    ArrayList p0 = new ArrayList();
                    LuckyBagInfo v1 = new LuckyBagInfo();
                    v1.setItemType(1);
                    int v0 = p1.getGrabBagNum();
                    v1.setGrabBagNum(v0);
                    int v0 = p1.getTotalGold();
                    v1.setTotalGold(((long) v0), v4);
                    String v0 = this.c.getBagType();
                    v1.setBagType(v0);
                    String v0 = p1.getAvatar();
                    v1.setAvatar(v0);
                    int v0 = p1.getBagNum();
                    v1.setBagNum(v0);
                    String v0 = p1.getNick();
                    v1.setNick(v0);
                    long v2 = p1.getUid();
                    v1.setUid(v2, ((long) v0));
                    p0.add(v1);
                    List p1 = p1.getRecords();
                    t.e(p1, "getRecords(...)");
                    p0.addAll(((Collection) p1));
                    this.b.onSuccess(p0);
                } else {
                    List p1 = this.b.getRecords();
                    this.b.onSuccess(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
            this.b.onFail(p0, p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LuckyBagRecordInfo) p1));
        }

    }
}
