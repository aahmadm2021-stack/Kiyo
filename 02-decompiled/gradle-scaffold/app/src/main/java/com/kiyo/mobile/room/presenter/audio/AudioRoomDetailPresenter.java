package com.kiyo.mobile.room.presenter.audio;

import android.util.SparseArray;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.presenter.redpackage.IRedPackageView;
import com.kiyo.mobile.room.model.RoomModel;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.b;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.im.RoomCoupleUpMicroAttachment;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.im.room.IIMRoomCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<Lcom/kiyo/mobile/room/presenter/audio/a;>;
public final class AudioRoomDetailPresenter extends com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter {
    public AudioRoomDetailPresenter() {
        super();
    }

    public final void D0(long p0, String p1) {
        t.f(p2, "reason");
        AudioRoomDetailPresenter$blockAnchor$1 v1 = new AudioRoomDetailPresenter$blockAnchor$1(this);
        this.a.c(p0, p1, p2, v1);
    }

    public final void E0(String p0, boolean p1) {
        t.f(p0, "account");
        RoomInfo v0 = this.H();
        if (v0 == 0) {
            return;
        }
        boolean v1 = this.isMyself(p0);
        if (v1 != 0) {
            if (p1 != 0) {
            } else {
                UserInfo p0 = this.getCurrentUserInfo();
                if (p0 != 0) {
                    List v1 = p0.getCpList();
                    boolean v1 = a.b(v1);
                    if (v1 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        AvRoomDataManager v1 = AvRoomDataManager.get();
                        List v3 = 0.getCpList();
                        int v3 = v3.size();
                        int v4 = v1.mMicQueueMemberMap.size();
                        if (v3 > v4) {
                            int v1 = v1.mMicQueueMemberMap.size();
                            if (0 < v1) {
                                AvRoomDataManager v10 = AvRoomDataManager.get();
                                int v10 = v10.getMicPositionByMicroViewPosition(0);
                                AvRoomDataManager v11 = AvRoomDataManager.get();
                                RoomQueueInfo v10 = v11.getRoomQueueMemberInfoByMicPosition(v10);
                                if (v10 != 0) {
                                } else {
                                }
                                if (0 == 0) {
                                LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- roomQueueInfo mChatRoomMember  is null or empty.");
                                } else {
                                List v11 = 0.getCpList();
                                String v12 = 0.getAccount();
                                boolean v11 = v11.contains(v12);
                                if (v11 != 0) {
                                if (0 != 0) { /* -> :cond_82 */ }
                                ArrayList v4 = new ArrayList(0);
                                if (0 != 0) { /* -> :cond_89 */ }
                                ArrayList v9 = new ArrayList(0);
                                String v11 = 0.getAccount();
                                t.e(v11, "getAccount(...)");
                                v4.add(v11);
                                String v10 = 0.getNick();
                                t.e(v10, "getNick(...)");
                                v9.add(v10);
                                } else {
                                String v10 = v10.getAccount();
                                StringBuilder v11 = new StringBuilder();
                                v11.append("do checkCoupleUpMicro -- is not my couple : ");
                                v11.append(v10);
                                String v10 = v11.toString();
                                LogUtil.d("checkCoupleUpMicro", v10);
                                }
                                }
                                // loop back -> :goto_4f
                                List v1 = 0.getCpList();
                                Iterator v1 = v1.iterator();
                                boolean v3 = v1.hasNext();
                                if (v3 != 0) {
                                Object v3 = v1.next();
                                boolean v10 = StringUtils.isEmpty(((String) v3));
                                if (v10 != 0) {
                                LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- cpUid is null or empty.");
                                // loop back -> :goto_c3
                                }
                                AvRoomDataManager v10 = AvRoomDataManager.get();
                                RoomQueueInfo v3 = v10.getRoomQueueMemberInfoByAccount("do checkCoupleUpMicro -- cpUid is null or empty.");
                                if (v3 != 0) {
                                } else {
                                }
                                if (0 == 0) {
                                LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- roomQueueInfo mChatRoomMember  is null or empty.");
                                // loop back -> :goto_c3
                                }
                                if (0 == 0) {
                                ArrayList v4 = new ArrayList(0);
                                }
                                if (0 == 0) {
                                ArrayList v9 = new ArrayList(0);
                                }
                                String v10 = 0.getAccount();
                                t.e(v10, "getAccount(...)");
                                v4.add(v10);
                                String v3 = 0.getNick();
                                t.e(v3, "getNick(...)");
                                v9.add(v3);
                                // loop back -> :goto_c3
                                }
                            }
                            if (v4 != 0) {
                                boolean v1 = v4.isEmpty();
                                if (v1 != 0) {
                                } else {
                                } else {
                                }
                                if (1 == 0) {
                                if (v9 != 0) {
                                boolean v1 = v9.isEmpty();
                                if (v1 == 0) { /* -> :cond_12a */ }
                                } else {
                                }
                                if (1 != 0) {
                                } else {
                                ChatRoomMessage v1 = new ChatRoomMessage();
                                long v5 = v0.getRoomId();
                                String v0 = String.valueOf(v5, "getAccount(...)");
                                v1.setRoomId(v0);
                                IMChatRoomMember v0 = this.L();
                                v1.setImChatRoomMember(v0);
                                RoomCoupleUpMicroAttachment v0 = new RoomCoupleUpMicroAttachment(37, 1);
                                String p1 = 0.getNick();
                                v0.setOwnerNick(p1);
                                long p0 = 0.getUid();
                                String p0 = String.valueOf(p0, p1);
                                v0.setOwnerUid(p0);
                                v0.setTargetUids(v4);
                                v0.setTargetNicks(v9);
                                v1.setAttachment(v0);
                                IBaseCore p0 = CoreManager.getCore(IIMRoomCore.class);
                                ((IIMRoomCore) p0).sendMessage(v1);
                                } else {
                                if (v4 == 0) { /* -> :cond_182 */ }
                                boolean p0 = v4.isEmpty();
                                if (p0 == 0) { /* -> :cond_180 */ }
                                if (v9 == 0) { /* -> :cond_18b */ }
                                boolean v0 = v9.isEmpty();
                                if (v0 == 0) { /* -> :cond_18c */ }
                                StringBuilder p1 = new StringBuilder();
                                p1.append("targetUid is null or empty ");
                                p1.append(v.a);
                                p1.append(", targetUid is null or empty ");
                                p1.append(v.a);
                                p1.append(".");
                                String p0 = p1.toString();
                                LogUtil.d("checkCoupleUpMicro", p0);
                                return;
                                }
                                if (p1 == 0) {
                                LogUtil.d("checkCoupleUpMicro", "currentUserInfo is null.");
                                }
                                return;
                                boolean p0 = this.isMyself("currentUserInfo is null.");
                                StringBuilder v0 = new StringBuilder();
                                v0.append("do checkCoupleUpMicro -- isMyself : ");
                                v0.append(p0);
                                v0.append(" ; switchMicroPosState : ");
                                v0.append(p1);
                                String p0 = v0.toString();
                                LogUtil.d("checkCoupleUpMicro", p0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void F0(long p0) {
        AudioRoomDetailPresenter$kickOutRoom$1 v1 = new AudioRoomDetailPresenter$kickOutRoom$1(this);
        this.a.I(p0, p1, v1);
    }

    public final void G0(long p0) {
        AudioRoomDetailPresenter$warnAnchor$1 v1 = new AudioRoomDetailPresenter$warnAnchor$1(this);
        this.a.d0(p0, p1, v1);
    }

    // === Inner / Anonymous Class: AudioRoomDetailPresenter$blockAnchor$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class AudioRoomDetailPresenter$blockAnchor$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter a;

        AudioRoomDetailPresenter$blockAnchor$1(com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter p0) {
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
            a p1 = this.a.getMvpView();
            if (((a) p1) != 0) {
                ((a) p1).dismissDialog();
                ((a) p1).h();
                ((a) p1).toast(p0);
            }
        }

    }

    // === Inner / Anonymous Class: AudioRoomDetailPresenter$kickOutRoom$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class AudioRoomDetailPresenter$kickOutRoom$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter a;

        AudioRoomDetailPresenter$kickOutRoom$1(com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter p0) {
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
            a p1 = this.a.getMvpView();
            if (((a) p1) != 0) {
                ((a) p1).dismissDialog();
                ((a) p1).toast(p0);
            }
        }

    }

    // === Inner / Anonymous Class: AudioRoomDetailPresenter$warnAnchor$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class AudioRoomDetailPresenter$warnAnchor$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter a;

        AudioRoomDetailPresenter$warnAnchor$1(com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter p0) {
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
            a p1 = this.a.getMvpView();
            if (((a) p1) != 0) {
                ((a) p1).dismissDialog();
                ((a) p1).toast(p0);
            }
        }

    }
}
