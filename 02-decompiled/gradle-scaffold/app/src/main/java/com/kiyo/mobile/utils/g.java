package com.kiyo.mobile.utils;

import android.content.Context;
import com.blankj.utilcode.util.ToastUtils;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.R;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.nim.cache.NimUserInfoCache;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import vh.l;

public abstract class g {

    class a extends RequestCallbackWrapper {
        final /* synthetic */ Context d;
        final /* synthetic */ long e;

        a(Context context, long j) {
            this.d = context;
            this.e = j;
        }

        @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
        public void onResult(int i, NimUserInfo nimUserInfo, Throwable th) {
            if (i != 200) {
                ToastUtils.r(R.string.data_exception);
                return;
            }
            NimUIKit.startP2PSession(this.d, this.e + "");
        }
    }

    class b extends RequestCallbackWrapper {
        final /* synthetic */ l d;

        b(l lVar) {
            this.d = lVar;
        }

        @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
        public void onResult(int i, NimUserInfo nimUserInfo, Throwable th) {
            if (i == 200) {
                this.d.invoke(Boolean.TRUE);
            } else {
                this.d.invoke(Boolean.FALSE);
                ToastUtils.r(R.string.data_exception);
            }
        }
    }

    public static void a(long j, l lVar) {
        if (NimUserInfoCache.getInstance().getUserInfo(j + "") != null) {
            lVar.invoke(Boolean.TRUE);
            return;
        }
        NimUserInfoCache.getInstance().getUserInfoFromRemote(j + "", new b(lVar));
    }

    public static void b(Context context, String str) {
        c(context, str, null);
    }

    public static void c(Context context, String str, IMMessage iMMessage) {
        if (String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()).equals(str)) {
            return;
        }
        NimUIKit.startP2PSession(context, str, iMMessage);
    }

    public static void d(Context context, long j) {
        if (NimUserInfoCache.getInstance().getUserInfo(j + "") != null) {
            NimUIKit.startP2PSession(context, j + "");
            return;
        }
        NimUserInfoCache.getInstance().getUserInfoFromRemote(j + "", new a(context, j));
    }

    public static void e(Context context, String str) {
        f(context, str, null);
    }

    public static void f(Context context, String str, IMMessage iMMessage) {
        NimUIKit.startTeamSession(context, str, iMMessage);
    }
}