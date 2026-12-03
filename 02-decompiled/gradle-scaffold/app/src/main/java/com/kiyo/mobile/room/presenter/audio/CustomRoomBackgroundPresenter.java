package com.kiyo.mobile.room.presenter.audio;

import com.kiyo.mobile.R;
import com.kiyo.mobile.room.model.a;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/room/presenter/audio/c;>;
public final class CustomRoomBackgroundPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f a;

    public CustomRoomBackgroundPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, CustomRoomBackgroundPresenter$model$2.INSTANCE);
        this.a = v0;
    }

    private final com.kiyo.mobile.room.model.a b() {
        Object v0 = this.a.getValue();
        return ((a) v0);
    }

    public final void a() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            a v1 = this.b();
            long v2 = v0.getRoomId();
            CustomRoomBackgroundPresenter$getCustomInfo$1$1 v0 = new CustomRoomBackgroundPresenter$getCustomInfo$1$1(this);
            v1.a(v2, v3, v0);
        } else {
            a v0 = this.getMvpView();
            if (((c) v0) != 0) {
                ((c) v0).dismissDialog();
                ((c) v0).toast(R.string.data_exception);
                ((c) v0).finish();
            }
        }
    }

    public final void c() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            a v1 = this.b();
            long v2 = v0.getRoomId();
            CustomRoomBackgroundPresenter$getRoomBackgroundList$1$1 v0 = new CustomRoomBackgroundPresenter$getRoomBackgroundList$1$1(this);
            v1.b(v2, v3, v0);
        } else {
            a v0 = this.getMvpView();
            if (((c) v0) != 0) {
                ((c) v0).y1(0);
            }
        }
    }

    public final void d(String p0) {
        t.f(p0, "roomBackgroundPath");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            a v1 = this.b();
            long v2 = v0.getRoomId();
            CustomRoomBackgroundPresenter$uploadCustomRoomBackgroundPath$1$1 v0 = new CustomRoomBackgroundPresenter$uploadCustomRoomBackgroundPath$1$1(this);
            v1.c(v2, v3, p0, v0);
        } else {
            a p0 = this.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).dismissDialog();
                ((c) p0).toast(R.string.data_exception);
                ((c) p0).finish();
            }
        }
    }

    // === Inner / Anonymous Class: CustomRoomBackgroundPresenter$getCustomInfo$1$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/background/CustomBackgroundInfo;>;
    public final class CustomRoomBackgroundPresenter$getCustomInfo$1$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter a;

        CustomRoomBackgroundPresenter$getCustomInfo$1$1(com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).dismissDialog();
                if (p1 != 0) {
                    ((c) p0).K0(p1);
                } else {
                }
                if (0 == 0) {
                    ((c) p0).toast(R.string.data_exception);
                    ((c) p0).finish();
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).dismissDialog();
                ((c) p0).toast(p1);
                ((c) p0).finish();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((CustomBackgroundInfo) p1));
        }

    }

    // === Inner / Anonymous Class: CustomRoomBackgroundPresenter$getRoomBackgroundList$1$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/ChatSelectBackgroundInfo;>;>;
    public final class CustomRoomBackgroundPresenter$getRoomBackgroundList$1$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter a;

        CustomRoomBackgroundPresenter$getRoomBackgroundList$1$1(com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).y1(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            t.f(p0, "message");
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                boolean v0 = v0.isRoomOwner();
                if (v0 != 0) {
                    if (p1 == 0) {
                        ArrayList p1 = new ArrayList(1);
                    }
                    ChatSelectBackgroundInfo v1 = new ChatSelectBackgroundInfo();
                    v1.setItemType(1);
                    p1.add(v1);
                    ((c) p0).y1(p1);
                } else {
                    ((c) p0).y1(p1);
                }
            }
        }

    }

    // === Inner / Anonymous Class: CustomRoomBackgroundPresenter$uploadCustomRoomBackgroundPath$1$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class CustomRoomBackgroundPresenter$uploadCustomRoomBackgroundPath$1$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter a;

        CustomRoomBackgroundPresenter$uploadCustomRoomBackgroundPath$1$1(com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).dismissDialog();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).dismissDialog();
                ((c) p0).toast(R.string.upload_success);
                ((c) p0).o();
            }
        }

    }
}
