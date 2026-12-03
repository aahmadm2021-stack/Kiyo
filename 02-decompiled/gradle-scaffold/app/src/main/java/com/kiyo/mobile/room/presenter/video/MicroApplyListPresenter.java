package com.kiyo.mobile.room.presenter.video;

import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.model.RoomModel;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/room/presenter/video/a;>;
public class MicroApplyListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    protected com.kiyo.mobile.room.model.RoomModel a;

    public MicroApplyListPresenter() {
        super();
        RoomModel v0 = new RoomModel();
        this.a = v0;
    }

    public void a(com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p0) {
        long v1 = p0.getUid();
        MicroApplyListPresenter$2 p0 = new MicroApplyListPresenter$2(this);
        this.a.a(v1, v2, p0);
    }

    public void b(int p0, j9.a p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("MicroApplyListDialog downMicro --> CURRENT : ");
        long v1 = this.getCurrentUserId();
        v0.append(v1, v2);
        String v0 = v0.toString();
        LogUtil.i("room_log ---> POLL", v0);
        IMNetEaseManager v0 = IMNetEaseManager.get();
        v0.downMicroPhoneBySdk(p0, p1);
    }

    public void c() {
        MicroApplyListPresenter$1 v1 = new MicroApplyListPresenter$1(this);
        this.a.v(v1);
    }

    public void d(int p0) {
        MicroApplyListPresenter$5 v1 = new MicroApplyListPresenter$5(this, p0);
        this.a.R(v1);
    }

    public void e(com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p0) {
        long v1 = p0.getUid();
        String p0 = String.valueOf(v1, v2);
        MicroApplyListPresenter$3 v1 = new MicroApplyListPresenter$3(this);
        this.a.V(p0, v1);
    }

    public void f(boolean p0) {
        MicroApplyListPresenter$4 v1 = new MicroApplyListPresenter$4(this);
        this.a.a0(p0, 6, v1);
    }

    // === Inner / Anonymous Class: MicroApplyListPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomMicroApplyInfo;>;
    class MicroApplyListPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter a;

        MicroApplyListPresenter$1(com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    a p0 = this.a.getMvpView();
                    ((a) p0).j2(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((a) p0).toast(p1);
                a p0 = this.a.getMvpView();
                ((a) p0).j2(0);
            }
        }

        public void onFinish() {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((a) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomMicroApplyInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MicroApplyListPresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomMicroApplyInfo;>;
    class MicroApplyListPresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter a;

        MicroApplyListPresenter$2(com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    a p0 = this.a.getMvpView();
                    ((a) p0).B1(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((a) p0).toast(p1);
            }
        }

        public void onFinish() {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((a) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomMicroApplyInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MicroApplyListPresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomMicroApplyInfo;>;
    class MicroApplyListPresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter a;

        MicroApplyListPresenter$3(com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((a) p0).j2(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((a) p0).toast(p1);
            }
        }

        public void onFinish() {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((a) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomMicroApplyInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MicroApplyListPresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomInfo;>;
    class MicroApplyListPresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter a;

        MicroApplyListPresenter$4(com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((a) p0).toast(p1);
            }
        }

        public void onFinish() {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((a) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
            if (p1 == 0) {
                return;
            }
            AvRoomDataManager p0 = AvRoomDataManager.get();
            RoomInfo p0 = p0.getRoomInfo();
            if (p0 != 0) {
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomInfo p0 = p0.getRoomInfo();
                int v0 = p1.getIsCanConnectMic();
                p0.setIsCanConnectMic(v0);
            }
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                int p1 = p1.getIsCanConnectMic();
                if (p1 == 1) {
                } else {
                }
                ((a) p0).d1(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((RoomInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MicroApplyListPresenter$5 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MicroApplyListPresenter$5 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter b;

        MicroApplyListPresenter$5(com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter p0, int p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            return;
        }

        public void onSuccess(String p0, Object p1) {
            this.b.b(this.a, 0);
        }

    }
}
