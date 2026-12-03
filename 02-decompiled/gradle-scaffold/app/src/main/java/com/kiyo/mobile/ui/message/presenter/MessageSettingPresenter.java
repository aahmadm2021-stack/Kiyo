package com.kiyo.mobile.ui.message.presenter;

import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import l7.b;
import u7.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lu7/a;>;
public final class MessageSettingPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    public static final com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter$a b;
    private l7.b a;

    static {
        MessageSettingPresenter$a v0 = new MessageSettingPresenter$a(0);
        MessageSettingPresenter.b = v0;
    }

    public MessageSettingPresenter() {
        super();
        b v0 = new b();
        this.a = v0;
    }

    public final void a() {
        MessageSettingPresenter$getMessageSetting$1 v1 = new MessageSettingPresenter$getMessageSetting$1(this);
        this.a.u(v1);
    }

    public final void b(int p0) {
        MessageSettingPresenter$setMessageSetting$1 v1 = new MessageSettingPresenter$setMessageSetting$1(this);
        this.a.G(p0, v1);
    }

    // === Inner / Anonymous Class: MessageSettingPresenter$a ===
    // Source file: SourceFile
    public final class MessageSettingPresenter$a {
        private MessageSettingPresenter$a() {
            super();
        }

        public MessageSettingPresenter$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: MessageSettingPresenter$getMessageSetting$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Integer;>;
    public final class MessageSettingPresenter$getMessageSetting$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter a;

        MessageSettingPresenter$getMessageSetting$1(com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, Integer p1) {
            if (p1 != 0) {
                p1.intValue();
                a p0 = this.a.getMvpView();
                if (((a) p0) != 0) {
                    int p1 = p1.intValue();
                    ((a) p0).H2(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((Integer) p1));
        }

    }

    // === Inner / Anonymous Class: MessageSettingPresenter$setMessageSetting$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class MessageSettingPresenter$setMessageSetting$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter a;

        MessageSettingPresenter$setMessageSetting$1(com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).dismissDialog();
                ((a) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).dismissDialog();
                ((a) p0).toast(R.string.save_success);
                ((a) p0).finish();
            }
        }

    }
}
