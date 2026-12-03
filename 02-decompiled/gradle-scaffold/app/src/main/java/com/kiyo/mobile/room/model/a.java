package com.kiyo.mobile.room.model;

import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import java.util.Map;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class a extends com.tongdaxing.xchat_core.model.BaseMvpModel {
    public a() {
        super();
    }

    public final void a(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        t.f(p2, "callBack");
        Map v0 = this.getDefaultParams();
        t.c(v0);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.getCustomInfo();
        this.getRequest(p0, v0, p2);
    }

    public final void b(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        t.f(p2, "callBack");
        Map v0 = this.getDefaultParams();
        t.c(v0);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.getRoomBackList();
        this.getRequest(p0, v0, p2);
    }

    public final void c(long p0, String p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        t.f(p2, "roomBackgroundPath");
        t.f(p3, "callBack");
        Map v0 = this.getDefaultParams();
        t.c(v0);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        v0.put("chart", p2);
        String p0 = UriProvider.uploadCustom();
        this.postRequest(p0, v0, p3);
    }

}