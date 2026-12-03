package com.kiyo.mobile.presenter.message;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.msg.BlackListInfo;
import java.util.List;
import s5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/message/MainMessageView;>;
public class MainMessagePresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private s5.a mMessageModel;

    public MainMessagePresenter() {
        super();
        if (this.mMessageModel == 0) {
            a v0 = new a();
            this.mMessageModel = v0;
        }
    }

    public void getAttentionList(int p0) {
        MainMessagePresenter$3 v1 = new MainMessagePresenter$3(this);
        this.mMessageModel.b(p0, v1);
    }

    public void getBlacklist(int p0) {
        MainMessagePresenter$1 v1 = new MainMessagePresenter$1(this);
        this.mMessageModel.d(p0, v1);
    }

    public void getFriendsList(int p0) {
        MainMessagePresenter$4 v1 = new MainMessagePresenter$4(this);
        this.mMessageModel.c(p0, v1);
    }

    public void removeBlacklist(String p0) {
        MainMessagePresenter$2 v1 = new MainMessagePresenter$2(this);
        this.mMessageModel.e(p0, v1);
    }

    // === Inner / Anonymous Class: MainMessagePresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/msg/BlackListInfo;>;
    class MainMessagePresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.message.MainMessagePresenter this$0;

        MainMessagePresenter$1(com.kiyo.mobile.presenter.message.MainMessagePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).onGetBlacklistResult(0);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.msg.BlackListInfo p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                if (p1 == 0) {
                    a p0 = this.this$0.getMvpView();
                    ((MainMessageView) p0).onGetBlacklistResult(0);
                } else {
                    a p0 = this.this$0.getMvpView();
                    List p1 = 0.getList();
                    ((MainMessageView) p0).onGetBlacklistResult(p1);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((BlackListInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MainMessagePresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MainMessagePresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.message.MainMessagePresenter this$0;

        MainMessagePresenter$2(com.kiyo.mobile.presenter.message.MainMessagePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).onRemoveBlacklist();
            }
        }

    }

    // === Inner / Anonymous Class: MainMessagePresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;>;>;
    class MainMessagePresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.message.MainMessagePresenter this$0;

        MainMessagePresenter$3(com.kiyo.mobile.presenter.message.MainMessagePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).onGetAttentionListResult(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).onGetAttentionListResult(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MainMessagePresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/FriendInfo;>;>;
    class MainMessagePresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.message.MainMessagePresenter this$0;

        MainMessagePresenter$4(com.kiyo.mobile.presenter.message.MainMessagePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).onGetFriendsListResult(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/FriendInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((MainMessageView) p0).onGetFriendsListResult(p1);
            }
        }

    }
}
