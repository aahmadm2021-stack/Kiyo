package com.kiyo.mobile.ui.me.setting.presenter;

import androidx.appcompat.app.o;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_framework.util.util.json.Json;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Ljava/lang/Object;>;
public class MessageNotDisturbPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    public MessageNotDisturbPresenter() {
        super();
    }

    // === Inner / Anonymous Class: MessageNotDisturbPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MessageNotDisturbPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.ui.me.setting.presenter.MessageNotDisturbPresenter a;

        public void onError(Exception p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                o.a(v0);
                if (p0 != 0) {
                    p0.getMessage();
                }
                throw 0;
            }
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            if (p0 != 0) {
                int v1 = p0.num("code");
                if (v1 == 200) {
                    Json p0 = p0.json("data");
                    if (p0 != 0) {
                        p0.num("chatPermission");
                    }
                    a p0 = this.a.getMvpView();
                    if (p0 == 0) {
                    } else {
                        a p0 = this.a.getMvpView();
                        o.a(p0);
                        throw 0;
                        a v1 = this.a.getMvpView();
                        if (v1 != 0) {
                            a v1 = this.a.getMvpView();
                            o.a(v1);
                            if (p0 != 0) {
                                p0.str("message");
                            }
                            throw 0;
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: MessageNotDisturbPresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MessageNotDisturbPresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.ui.me.setting.presenter.MessageNotDisturbPresenter a;

        public void onError(Exception p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                o.a(v0);
                if (p0 != 0) {
                    p0.getMessage();
                }
                throw 0;
            }
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            if (p0 != 0) {
                int v1 = p0.num("code");
                if (v1 == 200) {
                    a p0 = this.a.getMvpView();
                    if (p0 == 0) {
                    } else {
                        a p0 = this.a.getMvpView();
                        o.a(p0);
                        throw 0;
                        a v1 = this.a.getMvpView();
                        if (v1 != 0) {
                            a v1 = this.a.getMvpView();
                            o.a(v1);
                            if (p0 != 0) {
                                p0.str("message");
                            }
                            throw 0;
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }
}
