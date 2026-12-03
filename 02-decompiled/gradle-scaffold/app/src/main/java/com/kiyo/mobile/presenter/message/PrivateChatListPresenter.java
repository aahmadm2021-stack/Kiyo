package com.kiyo.mobile.presenter.message;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import s5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/message/PrivateChatListView;>;
public class PrivateChatListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private s5.a mMessageModel;

    public PrivateChatListPresenter() {
        super();
        a v0 = new a();
        this.mMessageModel = v0;
    }

    public void checkBlackList(String p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        PrivateChatListPresenter$1 v1 = new PrivateChatListPresenter$1(this, p1);
        this.mMessageModel.checkUserBlacklist(p0, v1);
    }

    // === Inner / Anonymous Class: PrivateChatListPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class PrivateChatListPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.message.PrivateChatListPresenter this$0;
        final com.netease.nimlib.sdk.msg.model.RecentContact val$recent;

        PrivateChatListPresenter$1(com.kiyo.mobile.presenter.message.PrivateChatListPresenter p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
            this.this$0 = p0;
            this.val$recent = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((PrivateChatListView) p0).onCheckBlacklistFailed(p1);
            }
        }

        public void onFinish() {
            a v0 = this.this$0.getMvpView();
            if (v0 != 0) {
                a v0 = this.this$0.getMvpView();
                ((PrivateChatListView) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                boolean p1 = p1.boo("inTgUserBlacklist");
                ((PrivateChatListView) p0).onCheckBlacklist(p1, this.val$recent);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }
}
