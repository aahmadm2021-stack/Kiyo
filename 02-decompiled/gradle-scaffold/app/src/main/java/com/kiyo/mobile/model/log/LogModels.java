package com.kiyo.mobile.model.log;

import com.juxiao.library_utils.log.LogHelper;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import j9.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.t;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;

// Source file: SourceFile
public final class LogModels extends com.tongdaxing.xchat_core.model.BaseMvpModel implements kotlinx.coroutines.i0 {
    public static final com.kiyo.mobile.model.log.LogModels$a c;
    private final kotlinx.coroutines.i0 a;
    private j9.a b;

    static {
        LogModels$a v0 = new LogModels$a(0);
        LogModels.c = v0;
    }

    public LogModels() {
        super();
        i0 v0 = j0.b();
        this.a = v0;
    }

    public static final void a(com.kiyo.mobile.model.log.LogModels p0, boolean p1) {
        p0.e(p1);
    }

    public static final void b(com.kiyo.mobile.model.log.LogModels p0, int p1) {
        p0.h(p1);
    }

    public static final void c(com.kiyo.mobile.model.log.LogModels p0, String p1) {
        p0.i(p1);
    }

    private final void e(boolean p0) {
        this.d();
        if (this.b != 0) {
            Boolean p0 = Boolean.valueOf(p0);
            this.b.onSuccess(p0);
        }
    }

    static void f(com.kiyo.mobile.model.log.LogModels p0, boolean p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.e(0);
    }

    private final void h(int p0) {
        ArrayList v0 = new ArrayList(0);
        if (1 <= p0) {
            if (p0 < 8) {
            } else {
            }
            if (0 != 0) {
                List p0 = LogHelper.getLogFilePath(p0);
                t.e(p0, "getLogFilePath(...)");
                v0.addAll(((Collection) p0));
            } else {
                List p0 = LogHelper.getDefaultLogFilePath();
                t.e(p0, "getDefaultLogFilePath(...)");
                v0.addAll(((Collection) p0));
            }
            String p0 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_LOG);
            StringBuilder v3 = new StringBuilder();
            v3.append(p0);
            v3.append("/agora-rtc.log");
            String p0 = v3.toString();
            v0.add(p0);
            LogHelper p0 = LogHelper.getInstance();
            File p0 = p0.getLogFile(0, v0);
            if (p0 != 0) {
                boolean v0 = p0.exists();
                if (v0 != 0) {
                    IBaseCore v0 = CoreManager.getCore(IFileCore.class);
                    LogModels$b v1 = new LogModels$b(this);
                    ((IFileCore) v0).upload(p0, v1);
                } else {
                    LogModels.f(this, v1, 1, 0);
                }
            }
        }
    }

    private final void i(String p0) {
        Map v0 = this.getDefaultParams();
        t.c(v0);
        v0.put("url", p0);
        v0.put("sn", "");
        String p0 = UriProvider.uploadLogFile();
        LogModels$uploadLogFilePath$1 v1 = new LogModels$uploadLogFilePath$1(this);
        this.postRequest(p0, v0, v1);
    }

    public final void d() {
        j0.d(this, 0, 1, 0);
    }

    public final void g(j9.a p0, int p1) {
        this.b = p0;
        LogModels$uploadLog$1 p0 = new LogModels$uploadLog$1(this, p1, 0);
        CoroutineScopeExtKt.c(this, 0, p0, 1, 0);
    }

    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
        CoroutineContext v0 = this.a.getCoroutineContext();
        return v0;
    }

    // === Inner / Anonymous Class: LogModels$a ===
    // Source file: SourceFile
    public final class LogModels$a {
        private LogModels$a() {
            super();
        }

        public LogModels$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: LogModels$b ===
    // Source file: SourceFile
    public final class LogModels$b extends j9.a {
        final com.kiyo.mobile.model.log.LogModels a;

        LogModels$b(com.kiyo.mobile.model.log.LogModels p0) {
            this.a = p0;
            super();
        }

        public void a(String p0) {
            if (p0 != 0) {
                int v2 = p0.length();
                if (v2 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    LogModels.f(this.a, 0, 1, 0);
                } else {
                    LogModels.c(this.a, this.a);
                }
            }
        }

        public void onFail(int p0, String p1) {
            LogModels.a(this.a, 0);
        }

        public void onSuccess(Object p0) {
            this.a(((String) p0));
        }

    }

    // === Inner / Anonymous Class: LogModels$uploadLogFilePath$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class LogModels$uploadLogFilePath$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.model.log.LogModels a;

        LogModels$uploadLogFilePath$1(com.kiyo.mobile.model.log.LogModels p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            LogModels.a(this.a, 0);
        }

        public void onSuccess(String p0, Object p1) {
            LogModels.a(this.a, 1);
        }

    }
}
