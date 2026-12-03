package com.kiyo.mobile.ui.wrapper;

import android.util.ArrayMap;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.RxUtilsKt;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.NetEaseAuthManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import kotlin.jvm.internal.t;
import wa.s;

// Source file: SourceFile
public final class NetEaseAuthVerifyCodeWrapper extends com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper {
    private androidx.appcompat.widget.AppCompatTextView e;
    private com.tongdaxing.erban.libcommon.widget.dialog.i f;
    private final io.reactivex.disposables.a g;

    public NetEaseAuthVerifyCodeWrapper(androidx.lifecycle.Lifecycle p0, androidx.appcompat.widget.AppCompatTextView p1, com.tongdaxing.erban.libcommon.widget.dialog.i p2) {
        t.f(p0, "lifecycle");
        super(p0);
        this.e = p1;
        this.f = p2;
        a p0 = new a();
        this.g = p0;
    }

    public static final void j(com.kiyo.mobile.ui.wrapper.NetEaseAuthVerifyCodeWrapper p0, String p1) {
        p0.l(p1);
    }

    public static final void k(com.kiyo.mobile.ui.wrapper.NetEaseAuthVerifyCodeWrapper p0) {
        p0.m();
    }

    private final void l(String p0) {
        if (this.f != 0) {
            this.f.e();
        }
        ToastUtils.t(p0, new Object[][0]);
    }

    private final void m() {
        if (this.f != 0) {
            this.f.e();
        }
        ToastUtils.r(R.string.send_success_msg);
        BaseAuthVerifyCodeWrapper.i(this, this.e, 0, v4, 0, v6, 6, 0);
    }

    public void b(androidx.appcompat.app.AppCompatActivity p0, String p1, String p2) {
        t.f(p0, "activity");
        t.f(p1, "areaCode");
        t.f(p2, "phoneNumber");
        if (this.f != 0) {
            boolean p0 = this.f.i();
            if (p0 == 1) {
            }
        }
        if (1 == 0) {
            if (this.f != 0) {
                this.f.y();
            }
        }
        NetEaseAuthManager.doRequestSmsCode(p1, p2);
        ArrayMap p0 = CommonParamUtil.getDefaultParam();
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        long v1 = ((IAuthCore) v1).getCurrentUid();
        String v1 = String.valueOf(v1, v2);
        p0.put("uid", v1);
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        String v0 = ((IAuthCore) v0).getTicket();
        p0.put("ticket", v0);
        p0.put("type", "4");
        StringBuilder v0 = new StringBuilder();
        v0.append(p1);
        v0.append("-");
        v0.append(p2);
        String p1 = v0.toString();
        p0.put("phone", p1);
        RxNetHelper p1 = RxNetHelper.Companion.get();
        Object p1 = p1.create(ServerApi.class);
        t.c(p0);
        s v0 = ((ServerApi) p1).getAuthLoginSmsCode(p0);
        NetEaseAuthVerifyCodeWrapper$doRequestSmsCode$1 v1 = new NetEaseAuthVerifyCodeWrapper$doRequestSmsCode$1(this);
        NetEaseAuthVerifyCodeWrapper$doRequestSmsCode$2 v2 = new NetEaseAuthVerifyCodeWrapper$doRequestSmsCode$2(this);
        b p0 = RxUtilsKt.h(v0, v1, v2, 0, 0, 12, 0);
        RxUtilsKt.e(p0, this.g);
    }

    public void c(String p0, String p1, String p2) {
        t.f(p0, "areaCode");
        t.f(p1, "phoneNumber");
        if (p2 != 0) {
            int v0 = p2.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                ToastUtils.r(R.string.register_code_empty);
            } else {
                if (this.f != 0) {
                    this.f.y();
                }
                b v0 = this.e();
                if (v0 != 0) {
                    v0.T(p1, p2, R.string.register_code_empty);
                }
            }
        }
    }

    public void f() {
        this.g.d();
        NetEaseAuthManager.INSTANCE.doClear();
        this.f();
    }

}