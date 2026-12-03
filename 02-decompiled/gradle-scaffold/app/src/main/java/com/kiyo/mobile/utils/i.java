package com.kiyo.mobile.utils;

import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.R;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.nim.cache.NimUserInfoCache;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import mb.l;

// Source file: SourceFile
public abstract class i {
    public static void a(long p0, mb.l p1) {
        NimUserInfoCache v0 = NimUserInfoCache.getInstance();
        StringBuilder v1 = new StringBuilder();
        v1.append(p0, p1);
        v1.append("");
        String v1 = v1.toString();
        NimUserInfo v0 = v0.getUserInfo(v1);
        if (v0 != 0) {
            p2.invoke(Boolean.TRUE);
        } else {
            NimUserInfoCache v0 = NimUserInfoCache.getInstance();
            StringBuilder v1 = new StringBuilder();
            v1.append(Boolean.TRUE, p1);
            v1.append("");
            String p0 = v1.toString();
            i$b p1 = new i$b(p2);
            v0.getUserInfoFromRemote(p0, p1);
        }
    }

    public static void b(android.content.Context p0, String p1) {
        i.c(p0, p1, 0);
    }

    public static void c(android.content.Context p0, String p1, com.netease.nimlib.sdk.msg.model.IMMessage p2) {
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        long v0 = ((IAuthCore) v0).getCurrentUid();
        String v0 = String.valueOf(v0, v1);
        boolean v0 = v0.equals(p1);
        if (v0 == 0) {
            NimUIKit.startP2PSession(p0, p1, p2);
        }
    }

    public static void d(android.content.Context p0, long p1) {
        NimUserInfoCache v0 = NimUserInfoCache.getInstance();
        StringBuilder v1 = new StringBuilder();
        v1.append(p1, p2);
        v1.append("");
        String v1 = v1.toString();
        NimUserInfo v0 = v0.getUserInfo(v1);
        if (v0 != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append(p1, p2);
            v0.append("");
            String p1 = v0.toString();
            NimUIKit.startP2PSession(p0, p1);
        } else {
            NimUserInfoCache v0 = NimUserInfoCache.getInstance();
            StringBuilder v1 = new StringBuilder();
            v1.append(p1, p2);
            v1.append("");
            String v1 = v1.toString();
            i$a v2 = new i$a(p0, p1, p2);
            v0.getUserInfoFromRemote(v1, v2);
        }
    }

    public static void e(android.content.Context p0, String p1) {
        i.f(p0, p1, 0);
    }

    public static void f(android.content.Context p0, String p1, com.netease.nimlib.sdk.msg.model.IMMessage p2) {
        NimUIKit.startTeamSession(p0, p1, p2);
    }

    // === Inner / Anonymous Class: i$a ===
    // Source file: SourceFile
    class i$a extends com.netease.nimlib.sdk.RequestCallbackWrapper {
        final android.content.Context d;
        final long e;

        i$a(android.content.Context p0, long p1) {
            this.d = p0;
            this.e = p1;
            super();
        }

        public void a(int p0, com.netease.nimlib.sdk.uinfo.model.NimUserInfo p1, Throwable p2) {
            if (p0 == 200) {
                StringBuilder p1 = new StringBuilder();
                p1.append(this.e, v1);
                p1.append("");
                String p1 = p1.toString();
                NimUIKit.startP2PSession(this.d, p1);
            } else {
                ToastUtils.r(R.string.data_exception);
            }
        }

        public void onResult(int p0, Object p1, Throwable p2) {
            this.a(p0, ((NimUserInfo) p1), p2);
        }

    }

    // === Inner / Anonymous Class: i$b ===
    // Source file: SourceFile
    class i$b extends com.netease.nimlib.sdk.RequestCallbackWrapper {
        final mb.l d;

        i$b(mb.l p0) {
            this.d = p0;
            super();
        }

        public void a(int p0, com.netease.nimlib.sdk.uinfo.model.NimUserInfo p1, Throwable p2) {
            if (p0 == 200) {
                this.d.invoke(Boolean.TRUE);
            } else {
                this.d.invoke(Boolean.FALSE);
                ToastUtils.r(R.string.data_exception);
            }
        }

        public void onResult(int p0, Object p1, Throwable p2) {
            this.a(p0, ((NimUserInfo) p1), p2);
        }

    }
}
