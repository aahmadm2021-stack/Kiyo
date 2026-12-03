package com.kiyo.mobile.presenter.shopping;

import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import p7.b;
import s5.a;
import v5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lp7/b;>;
public final class DressUpPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f dressUpModel$delegate;
    private final kotlin.f messageModel$delegate;

    public DressUpPresenter() {
        super();
        f v1 = g.a(LazyThreadSafetyMode.NONE, DressUpPresenter$dressUpModel$2.INSTANCE);
        this.dressUpModel$delegate = v1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, DressUpPresenter$messageModel$2.INSTANCE);
        this.messageModel$delegate = v0;
    }

    public static void getDressUpData$default(com.kiyo.mobile.presenter.shopping.DressUpPresenter p0, int p1, boolean p2, int p3, Object p4) {
        if ((p3 & 2) != 0) {
        }
        p0.getDressUpData(p1, 0);
    }

    private final v5.a getDressUpModel() {
        Object v0 = this.dressUpModel$delegate.getValue();
        return ((a) v0);
    }

    private final s5.a getMessageModel() {
        Object v0 = this.messageModel$delegate.getValue();
        return ((a) v0);
    }

    public final void getAttentionList(int p0) {
        a v0 = this.getMessageModel();
        DressUpPresenter$getAttentionList$1 v1 = new DressUpPresenter$getAttentionList$1(this);
        v0.b(p0, v1);
    }

    public final void getDressUpData(int p0, boolean p1) {
        a v0 = this.getDressUpModel();
        DressUpPresenter$getDressUpData$1 v1 = new DressUpPresenter$getDressUpData$1(this, p1);
        v0.a(p0, v1);
    }

    // Signature: ()Ljava/util/List<Lcom/netease/nimlib/sdk/uinfo/model/NimUserInfo;>;
    public final java.util.List getFriendsList() {
        IBaseCore v0 = CoreManager.getCore(IIMFriendCore.class);
        List v0 = ((IIMFriendCore) v0).getMyFriends();
        return v0;
    }

    public final void giveGift(int p0, String p1, String p2) {
        t.f(p1, "targetUid");
        t.f(p2, "goodsId");
        a v0 = this.getDressUpModel();
        DressUpPresenter$giveGift$1 v1 = new DressUpPresenter$giveGift$1(this);
        v0.b(p0, p1, p2, v1);
    }

    public final void onChangeDressUpState(int p0, int p1) {
        a v0 = this.getDressUpModel();
        DressUpPresenter$onChangeDressUpState$1 v1 = new DressUpPresenter$onChangeDressUpState$1(this, p1);
        v0.c(p0, p1, v1);
    }

    public final void onPurseDressUp(int p0, int p1, int p2) {
        a v0 = this.getDressUpModel();
        DressUpPresenter$onPurseDressUp$1 v1 = new DressUpPresenter$onPurseDressUp$1(this, p1, p0);
        v0.d(p0, p1, p2, v1);
    }

    // === Inner / Anonymous Class: DressUpPresenter$getAttentionList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;>;>;
    public final class DressUpPresenter$getAttentionList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.shopping.DressUpPresenter this$0;

        DressUpPresenter$getAttentionList$1(com.kiyo.mobile.presenter.shopping.DressUpPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).onGetAttentionListResult(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).onGetAttentionListResult(p1);
            }
        }

    }

    // === Inner / Anonymous Class: DressUpPresenter$getDressUpData$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/DressUpInfo;>;>;
    public final class DressUpPresenter$getDressUpData$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final boolean $isFromBuy;
        final com.kiyo.mobile.presenter.shopping.DressUpPresenter this$0;

        DressUpPresenter$getDressUpData$1(com.kiyo.mobile.presenter.shopping.DressUpPresenter p0, boolean p1) {
            this.this$0 = p0;
            this.$isFromBuy = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/DressUpInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                if (p1 != 0) {
                    boolean v3 = ((Collection) p1).isEmpty();
                    if ((v3 ^ 1) != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        Iterator v3 = 0.iterator();
                        boolean v5 = v3.hasNext();
                        if (v5 != 0) {
                            Object v6 = v3.next();
                            boolean v7 = ((DressUpInfo) v6).isPurchasedAndWear();
                            if (v7 != 0) {
                            } else {
                                // loop back -> :goto_24
                            }
                            ((b) p0).z2(0, 0, 0, this.$isFromBuy);
                            if (0 == 0) {
                                ((b) p0).z2(0, 0, 0, this.$isFromBuy);
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: DressUpPresenter$giveGift$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class DressUpPresenter$giveGift$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.shopping.DressUpPresenter this$0;

        DressUpPresenter$giveGift$1(com.kiyo.mobile.presenter.shopping.DressUpPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).dismissDialog();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).dismissDialog();
                String p1 = this.this$0.getString(R.string.send_success);
                ((b) p0).toast(p1);
            }
        }

    }

    // === Inner / Anonymous Class: DressUpPresenter$onChangeDressUpState$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class DressUpPresenter$onChangeDressUpState$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int $dressId;
        final com.kiyo.mobile.presenter.shopping.DressUpPresenter this$0;

        DressUpPresenter$onChangeDressUpState$1(com.kiyo.mobile.presenter.shopping.DressUpPresenter p0, int p1) {
            this.this$0 = p0;
            this.$dressId = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).dismissDialog();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).dismissDialog();
                ((b) p0).V2(this.$dressId);
            }
            IBaseCore p0 = CoreManager.getCore(IUserCore.class);
            long v0 = this.this$0.getCurrentUserId();
            ((IUserCore) p0).requestUserInfo(v0, v1);
        }

    }

    // === Inner / Anonymous Class: DressUpPresenter$onPurseDressUp$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class DressUpPresenter$onPurseDressUp$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int $dressType;
        final int $purseType;
        final com.kiyo.mobile.presenter.shopping.DressUpPresenter this$0;

        DressUpPresenter$onPurseDressUp$1(com.kiyo.mobile.presenter.shopping.DressUpPresenter p0, int p1, int p2) {
            this.this$0 = p0;
            this.$purseType = p1;
            this.$dressType = p2;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).dismissDialog();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.this$0.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).dismissDialog();
                if (this.$purseType != 1) {
                    if (this.$purseType != 2) {
                    } else {
                    }
                    ((b) p0).toast(R.string.black_renewal_success);
                    IBaseCore p0 = CoreManager.getCore(IUserCore.class);
                    long v3 = this.this$0.getCurrentUserId();
                    ((IUserCore) p0).requestUserInfo(v3, v4);
                    this.this$0.getDressUpData(this.$dressType, 1);
                }
            }
        }

    }
}
