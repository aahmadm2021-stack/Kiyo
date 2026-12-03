package com.kiyo.mobile.presenter.home;

import com.kiyo.mobile.model.log.LogModels;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.model.RoomModel;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo;
import com.tongdaxing.xchat_core.bean.home.mission.Missions;
import com.tongdaxing.xchat_core.bean.home.view.IMainView;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import r5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/tongdaxing/xchat_core/bean/home/view/IMainView;>;
public final class MainPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f mLogModel$delegate;
    private final kotlin.f mainModel$delegate;
    private final kotlin.f roomModel$delegate;

    public MainPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, MainPresenter$roomModel$2.INSTANCE);
        this.roomModel$delegate = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, MainPresenter$mLogModel$2.INSTANCE);
        this.mLogModel$delegate = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, MainPresenter$mainModel$2.INSTANCE);
        this.mainModel$delegate = v0;
    }

    private final com.kiyo.mobile.model.log.LogModels getMLogModel() {
        Object v0 = this.mLogModel$delegate.getValue();
        return ((LogModels) v0);
    }

    private final r5.a getMainModel() {
        Object v0 = this.mainModel$delegate.getValue();
        return ((a) v0);
    }

    private final com.kiyo.mobile.room.model.RoomModel getRoomModel() {
        Object v0 = this.roomModel$delegate.getValue();
        return ((RoomModel) v0);
    }

    public final boolean checkRoomParamsValid(long p0, int p1) {
        if (Double.compare(p0, 0) > 0) {
            if (p2 != 3) {
                if (p2 != 6) {
                    if (p2 != 7) {
                    } else {
                    } else {
                    }
                    return 1;
                }
            }
        }
    }

    public final void exitRoom() {
        RoomModel v0 = this.getRoomModel();
        v0.o(0);
        a v0 = this.getMvpView();
        if (((IMainView) v0) != 0) {
            ((IMainView) v0).onRoomExit();
        }
    }

    public final void getSignInMissions() {
        a v0 = this.getMainModel();
        MainPresenter$getSignInMissions$1 v1 = new MainPresenter$getSignInMissions$1(this);
        v0.a(v1);
    }

    public final void miniReEnterRoom(android.content.Context p0) {
        t.f(p0, "context");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            long v2 = v0.getUid();
            int v4 = v0.getType();
            p.i(p0, v2, v3, v4, 0, 0, 0, 56, 0);
        } else {
        }
        if (0 == 0) {
            this.exitRoom();
        }
    }

    public final void postSignInMission() {
        a v0 = this.getMainModel();
        MainPresenter$postSignInMission$1 v1 = new MainPresenter$postSignInMission$1(this);
        v0.b(v1);
    }

    public final void reEnterRoom(android.content.Context p0) {
        t.f(p0, "context");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            long v2 = v0.getUid();
            int v4 = v0.getType();
            p.n(p0, v2, v3, v4, 0, 0, 0, 56, 0);
        } else {
        }
        if (0 == 0) {
            this.exitRoom();
        }
    }

    public final void uploadLogFile(int p0) {
        LogModels v0 = this.getMLogModel();
        v0.g(0, p0);
    }

    // === Inner / Anonymous Class: MainPresenter$getSignInMissions$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/home/mission/Missions;>;
    public final class MainPresenter$getSignInMissions$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.MainPresenter this$0;

        MainPresenter$getSignInMissions$1(com.kiyo.mobile.presenter.home.MainPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            return;
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.home.mission.Missions p1) {
            if (p1 != 0) {
                List p0 = p1.getCheckInMissions();
                if (p0 != 0) {
                    boolean p1 = ((Collection) p0).isEmpty();
                    if ((p1 ^ 1) != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        a p1 = this.this$0.getMvpView();
                        if (((IMainView) p1) != 0) {
                            ((IMainView) p1).showSignInMissionDialog(0);
                        }
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Missions) p1));
        }

    }

    // === Inner / Anonymous Class: MainPresenter$postSignInMission$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/home/mission/CheckInMissionInfo;>;
    public final class MainPresenter$postSignInMission$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.MainPresenter this$0;

        MainPresenter$postSignInMission$1(com.kiyo.mobile.presenter.home.MainPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((IMainView) p0) != 0) {
                ((IMainView) p0).dismissDialog();
                ((IMainView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo p1) {
            a p0 = this.this$0.getMvpView();
            if (((IMainView) p0) != 0) {
                if (p1 != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    0.dismissDialog();
                    0.showMissionRewardDialog(p1);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((CheckInMissionInfo) p1));
        }

    }
}
