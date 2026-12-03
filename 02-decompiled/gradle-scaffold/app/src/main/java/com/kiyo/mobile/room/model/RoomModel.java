package com.kiyo.mobile.room.model;

import android.util.ArrayMap;
import android.util.SparseArray;
import com.blankj.utilcode.util.b0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.gift.IGiftCoreClient;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.im.entity.IMReportBean;
import com.tongdaxing.xchat_framework.im.entity.ReportData;
import com.tongdaxing.xchat_framework.im.listener.IMProCallBack;
import io.reactivex.processors.PublishProcessor;
import j9.a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m9.a;
import z4.b;

// Source file: SourceFile
public class RoomModel extends com.tongdaxing.xchat_core.model.BaseMvpModel {
    private static final String a;

    static {
        String v0 = b0.b(R.string.return_data_error);
        RoomModel.a = v0;
    }

    public RoomModel() {
        super();
    }

    private boolean H(int p0, boolean p1) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        Object v0 = v0.mMicQueueMemberMap.get(p0);
        if (((RoomQueueInfo) v0) != 0) {
            if (((RoomQueueInfo) v0).mRoomMicInfo != 0) {
                long v3 = this.getCurrentUserId();
                String v3 = String.valueOf(v3, v4);
                if (p0 == -1) {
                    AvRoomDataManager p0 = AvRoomDataManager.get();
                    boolean p0 = p0.isRoomOwner();
                    if (p0 == 0) {
                        return 0;
                    }
                }
                if (((RoomQueueInfo) v0).mChatRoomMember == 0) {
                    boolean p0 = ((RoomQueueInfo) v0).mRoomMicInfo.isMicLock();
                    if (p0 != 0) {
                        AvRoomDataManager p0 = AvRoomDataManager.get();
                        boolean p0 = p0.isRoomOwner(v3);
                        if (p0 == 0) {
                            AvRoomDataManager p0 = AvRoomDataManager.get();
                            boolean p0 = p0.isRoomAdmin(v3);
                            if (p0 == 0) {
                                if (p1 != 0) {
                                }
                                return 1;
                            }
                        }
                    }
                }
            }
        }
    }

    public void A(com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack p0) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        Map v0 = v0.getImDefaultParamsMap();
        if (v0 == 0) {
            return;
        }
        AvRoomDataManager v1 = AvRoomDataManager.get();
        long v1 = v1.readRoomManagersVersion();
        StringBuilder v3 = new StringBuilder();
        v3.append("roomManagerVersion -- ");
        v3.append(v1, v2);
        String v3 = v3.toString();
        LogUtil.d("roomManagerVersion", v3);
        String v1 = String.valueOf(v1, v2);
        v0.put("room_manager_version", v1);
        OkHttpManager v1 = OkHttpManager.getInstance();
        String v2 = UriProvider.fetchRoomManagers();
        v1.doPostRequest(v2, v0, p0);
    }

    public void B(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.getRoomMission();
        this.getRequest(p0, v0, p2);
    }

    public void C(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.getRoomMissionInfo();
        this.getRequest(p0, v0, p2);
    }

    public void D(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.getRoomMissionReward();
        this.getRequest(p0, v0, p2);
    }

    public void E(long p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomUid", p0);
        String p1 = String.valueOf(p2);
        v0.put("roomType", p1);
        String p0 = UriProvider.roomRocketReEnter();
        this.postRequest(p0, v0, p3);
    }

    public void G(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        String v0 = UriProvider.getVideoChannel();
        Map v1 = this.getDefaultParams();
        this.getRequest(v0, v1, p0);
    }

    public void I(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.officialKickAnchor();
        this.postRequest(p0, v0, p2);
    }

    public void J(boolean p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        String p1 = String.valueOf(p1);
        v1.put("position", p1);
        long v2 = v0.getRoomId();
        String p1 = String.valueOf(v2, v3);
        v1.put("roomId", p1);
        String p0 = String.valueOf((p0 ^ 1));
        v1.put("backgroundStatus", p0);
        String p0 = UriProvider.multiVideoSwitchForegroundState();
        this.postRequest(p0, v1, p2);
    }

    public void K(com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p0, boolean p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        long v2 = p0.getUid();
        String p0 = String.valueOf(v2, v3);
        v1.put("tgUid", p0);
        if (p1 != 0) {
            String p0 = UriProvider.multiVideoAgreeUpMic();
        } else {
            String p0 = UriProvider.multiVideoRejectUpMic();
        }
        this.postRequest(p0, v1, p2);
    }

    public void L(boolean p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        String p0 = String.valueOf(p0);
        v1.put("type", p0);
        String p0 = UriProvider.multiVideoApplyUpMic();
        this.postRequest(p0, v1, p1);
    }

    public void M(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        String v0 = UriProvider.multiVideoCancelUpMic();
        this.postRequest(v0, v1, p0);
    }

    public void N(int p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0);
        v0.put("roomType", p0);
        String p0 = UriProvider.checkLiveWarnState();
        this.postRequest(p0, v0, p1);
    }

    public void O(int p0, boolean p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            boolean v1 = v1.isRoomAdmin();
            if (v1 == 0) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                boolean v1 = v1.isRoomOwner();
                if (v1 != 0) {
                    Map v1 = this.getDefaultParams();
                    String p0 = String.valueOf(p0);
                    v1.put("position", p0);
                    String p0 = String.valueOf(p1);
                    v1.put("state", p0);
                    long p0 = v0.getUid();
                    String p0 = String.valueOf(p0, "state");
                    v1.put("roomUid", p0);
                    long p0 = v0.getRoomId();
                    String p0 = String.valueOf(p0, "roomUid");
                    v1.put("roomId", p0);
                    int p0 = v0.getType();
                    String p0 = String.valueOf(p0);
                    v1.put("type", p0);
                    OkHttpManager p0 = OkHttpManager.getInstance();
                    String p1 = UriProvider.getlockMicroPhone();
                    p0.doPostRequest(p1, v1, p2);
                } else {
                    if (p2 != 0) {
                        p2.onFinish();
                        p2.onFailure(-1, "");
                    }
                }
            }
        }
    }

    public void P(int p0, boolean p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            boolean v1 = v1.isRoomAdmin();
            if (v1 == 0) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                boolean v1 = v1.isRoomOwner();
                if (v1 != 0) {
                    Map v1 = this.getDefaultParams();
                    String p0 = String.valueOf(p0);
                    v1.put("position", p0);
                    String p0 = String.valueOf((p1 ^ 1));
                    v1.put("state", p0);
                    long p0 = v0.getUid();
                    String p0 = String.valueOf(p0, "state");
                    v1.put("roomUid", p0);
                    long p0 = v0.getRoomId();
                    String p0 = String.valueOf(p0, "roomUid");
                    v1.put("roomId", p0);
                    int p0 = v0.getType();
                    String p0 = String.valueOf(p0);
                    v1.put("type", p0);
                    OkHttpManager p0 = OkHttpManager.getInstance();
                    String p1 = UriProvider.operateMicroPhone();
                    p0.doPostRequest(p1, v1, p2);
                } else {
                    p2.onFailure(-1, "");
                }
            }
        }
    }

    public void Q(int p0, boolean p1, j9.a p2) {
        RoomInfo v0 = this.q();
        StringBuilder v1 = new StringBuilder();
        v1.append("operateUpMicro : roomType : ");
        if (v0 == 0) {
        } else {
            int v2 = v0.getType();
        }
        v1.append(v2);
        v1.append(" ; roomId : ");
        if (v0 == 0) {
        } else {
            long v2 = v0.getRoomId();
        }
        v1.append(v2, v3);
        v1.append(" ; micPosition : ");
        v1.append(p0);
        v1.append(" ; isInviteUpMic : ");
        v1.append(p1);
        String v1 = v1.toString();
        LogUtil.i("room_log ---> IM", v1);
        boolean v1 = this.H(p0, p1);
        if (v1 != 0) {
            if (v0 != 0) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                v1.mIsNeedOpenMic = (p1 ^ 1);
                long v0 = v0.getRoomId();
                String p1 = String.valueOf(v0, v1);
                long v0 = this.getCurrentUserId();
                RoomModel$a v2 = new RoomModel$a(this, p2);
                ReUsedSocketFactory.updateQueue(p1, p0, v0, v1, v2);
            }
        }
    }

    public void R(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        String v0 = UriProvider.postHangOutConnectMic();
        this.postRequest(v0, v1, p0);
    }

    public void S(com.tongdaxing.xchat_core.bean.home.HomeRoom p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        long v2 = p0.getRoomId();
        String p0 = String.valueOf(v2, v3);
        v1.put("initiatorRoomId", p0);
        String p0 = UriProvider.pkInviteAgree();
        this.postRequest(p0, v1, p1);
    }

    public void T(com.tongdaxing.xchat_core.bean.home.HomeRoom p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        long v2 = p0.getRoomId();
        String p0 = String.valueOf(v2, v3);
        v1.put("inviteRoomId", p0);
        String p0 = UriProvider.pkInvite();
        this.postRequest(p0, v1, p1);
    }

    public void U(com.tongdaxing.xchat_core.bean.home.HomeRoom p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        long v2 = p0.getRoomId();
        String p0 = String.valueOf(v2, v3);
        v1.put("initiatorRoomId", p0);
        String p0 = UriProvider.pkReject();
        this.postRequest(p0, v1, p1);
    }

    public void V(String p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            v1.put("tgUid", p0);
            String p0 = UriProvider.rejectMicroApply();
            this.postRequest(p0, v1, p1);
        } else {
            if (p1 != 0) {
                p1.onFinish();
                p1.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void W(String p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack p2) {
        Map v0 = this.getDefaultParams();
        v0.put("avatar", p0);
        String p1 = String.valueOf(p1);
        v0.put("roomType", p1);
        String p0 = UriProvider.roomFrontCheck();
        this.postRequest(p0, v0, p2);
    }

    public void X(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        String v0 = UriProvider.roomPkMatchReady();
        this.postRequest(v0, v1, p0);
    }

    public void Y(long p0, String p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack p2) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("room_id", p0);
        String p0 = p2.replace(" ", "%20");
        v0.put("barrage_msg", p0);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.getBarrageSend();
        p0.doPostRequest(p1, v0, p3);
    }

    public void Z(int p0, long p1, java.util.List p2, int p3, long p4, long p5, long p6, j9.a p7) {
        RoomInfo v2 = this.q();
        if (v2 != 0) {
            if (Double.compare(p1, 0) <= 0) {
                boolean v3 = a.a(p3);
                if (v3 != 0) {
                } else {
                    Map v3 = this.getDefaultParams();
                    String v5 = String.valueOf(p0);
                    v3.put("giftId", v5);
                    long v4 = v2.getUid();
                    String v4 = String.valueOf(v4, v5);
                    v3.put("roomUid", v4);
                    long v4 = v2.getRoomId();
                    String v4 = String.valueOf(v4, "roomUid");
                    v3.put("roomId", v4);
                    String v5 = String.valueOf(p4);
                    v3.put("giftNum", v5);
                    int v4 = v2.getType();
                    String v4 = String.valueOf(v4);
                    v3.put("roomType", v4);
                    boolean v4 = a.b(p3);
                    if (v4 != 0) {
                        int v4 = p3.size();
                        if (v4 == 1) {
                            String v4 = UriProvider.sendGiftV4();
                            Object v9 = p3.get(0);
                            long v9 = ((Long) v9).longValue();
                            String v11 = String.valueOf(v9, p3);
                            v3.put("targetUid", v11);
                            long v11 = v2.getUid();
                            if (Double.compare(v9, v11) == 0) {
                            } else {
                            }
                            v3.put("type", "3");
                        } else {
                            String v4 = UriProvider.sendWholeGiftV4();
                            StringBuilder v2 = new StringBuilder();
                            Iterator v5 = p3.iterator();
                            boolean v6 = v5.hasNext();
                            if (v6 != 0) {
                                Object v6 = v5.next();
                                v2.append(((Long) v6));
                                v2.append(",");
                                // loop back -> :goto_9e
                            }
                            int v5 = v2.length();
                            v2.deleteCharAt((v5 - v9));
                            String v2 = v2.toString();
                            v3.put("targetUids", v2);
                            String v4 = UriProvider.sendGiftV4();
                            String v9 = String.valueOf(p1, p2);
                            v3.put("targetUid", v9);
                            long v8 = v2.getUid();
                            if (Double.compare(p1, v8) == 0) {
                            } else {
                            }
                            v3.put("type", ",");
                        }
                        String v5 = String.valueOf(p5, p6);
                        v3.put("comboId", v5);
                        String v5 = String.valueOf(p7, p8);
                        v3.put("comboCount", v5);
                        String v5 = String.valueOf(p9, p10);
                        v3.put("comboFrequencyCount", v5);
                        RoomModel$2 v2 = new RoomModel$2(this, p11);
                        this.postRequest(v4, v3, v2);
                        if (p11 != 0) {
                            String v2 = b0.b(R.string.send_gift_error);
                            p11.onFail(-1, v2);
                        }
                    }
                }
            }
        }
    }

    public void a(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            String p0 = String.valueOf(p0, p1);
            v1.put("tgUid", p0);
            String p0 = UriProvider.agreeMicroApply();
            this.postRequest(p0, v1, p2);
        } else {
            if (p2 != 0) {
                p2.onFinish();
                p2.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void a0(int p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v0 = this.getDefaultParams();
            String p0 = String.valueOf(p0);
            v0.put("isCanConnectMic", p0);
            String p1 = String.valueOf(p1);
            v0.put("roomType", p1);
            String p0 = UriProvider.setRoomConnectMic();
            this.postRequest(p0, v0, p2);
        } else {
            if (p2 != 0) {
                p2.onFinish();
                p2.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void b(int p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            String p0 = String.valueOf(p0);
            v1.put("type", p0);
            OkHttpManager p0 = OkHttpManager.getInstance();
            String v0 = UriProvider.applyLianMicro();
            p0.doPostRequest(v0, v1, p1);
        } else {
            if (p1 != 0) {
                p1.onFinish();
                p1.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void b0(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        String v0 = UriProvider.roomPkMatchStart();
        this.postRequest(v0, v1, p0);
    }

    public void c(long p0, String p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        v0.put("type", p2);
        String p0 = UriProvider.officialBlockAnchor();
        this.postRequest(p0, v0, p3);
    }

    public void c0(boolean p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        if (p0 != 0) {
        } else {
        }
        v1.put("finishType", "1");
        long v2 = v0.getRoomId();
        String p0 = String.valueOf(v2, v3);
        v1.put("roomId", p0);
        String p0 = UriProvider.roomPkInitiativeStop();
        this.postRequest(p0, v1, p1);
    }

    public void checkImages(String p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        v0.put("img", p0);
        String p0 = UriProvider.checkImages();
        this.postRequest(p0, v0, p1);
    }

    public void d(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            OkHttpManager v0 = OkHttpManager.getInstance();
            String v2 = UriProvider.cancelLianMicroApply();
            v0.doPostRequest(v2, v1, p0);
        } else {
            if (p0 != 0) {
                p0.onFinish();
                p0.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void d0(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.officialWarn();
        this.postRequest(p0, v0, p2);
    }

    public void e(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        long v2 = v0.getRoomId();
        String v0 = String.valueOf(v2, v3);
        v1.put("roomId", v0);
        String v0 = UriProvider.roomPkMatchCancel();
        this.postRequest(v0, v1, p0);
    }

    public void f(int p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        String p0 = String.valueOf(p0);
        v1.put("seats", p0);
        String p1 = String.valueOf(p1);
        v1.put("freeMic", p1);
        long p0 = v0.getUid();
        String p0 = String.valueOf(p0, p1);
        v1.put("roomUid", p0);
        long p0 = v0.getRoomId();
        String p0 = String.valueOf(p0, "roomUid");
        v1.put("roomId", p0);
        int p0 = v0.getType();
        String p0 = String.valueOf(p0);
        v1.put("type", p0);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.isRoomOwner();
        if (p0 != 0) {
            String p0 = UriProvider.updateRoomInfo();
        } else {
            String p0 = UriProvider.updateByAdimin();
        }
        this.postRequest(p0, v1, p2);
    }

    public void g(boolean p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        if (p0 != 0) {
        } else {
        }
        v1.put("media", "0");
        String p1 = String.valueOf(p1);
        v1.put("position", p1);
        long p0 = v0.getRoomId();
        String p0 = String.valueOf(p0, p1);
        v1.put("roomId", p0);
        String p0 = UriProvider.changedMicroMedia();
        this.postRequest(p0, v1, p2);
    }

    public void h(boolean p0, int p1, com.tongdaxing.xchat_core.bean.room.RoomInfo p2, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p3) {
        Map v0 = this.getDefaultParams();
        if (p0 != 0) {
        } else {
        }
        v0.put("changeType", "0");
        String p1 = String.valueOf(p1);
        v0.put("giftId", p1);
        long p0 = p2.getUid();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomUid", p0);
        int p0 = p2.getType();
        String p0 = String.valueOf(p0);
        v0.put("roomType", p0);
        long p0 = p2.getRoomId();
        String p0 = String.valueOf(p0, "roomType");
        v0.put("roomId", p0);
        String p0 = UriProvider.feeRoomChangeStatus();
        this.postRequest(p0, v0, p3);
    }

    public void i(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        long v1 = p0.getUid();
        String v1 = String.valueOf(v1, v2);
        v0.put("roomUid", v1);
        int v1 = p0.getType();
        String v1 = String.valueOf(v1);
        v0.put("roomType", v1);
        long v1 = p0.getRoomId();
        String p0 = String.valueOf(v1, "roomType");
        v0.put("roomId", p0);
        String p0 = UriProvider.feeRoomHaveRecord();
        this.getRequest(p0, v0, p1);
    }

    public void j(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("tgUid", p0);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.getCheckBlacklist();
        p0.getRequest(p1, v0, p2);
    }

    public void k(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.release();
        RoomModel$b v0 = new RoomModel$b(this, p2);
        ReUsedSocketFactory.closeRoom(p0, p1, v0);
    }

    public void l(int p0, long p1, int p2, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p3) {
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        StringBuilder v1 = new StringBuilder();
        v1.append(p3);
        v1.append("");
        String v1 = v1.toString();
        v0.put("reportType", v1);
        StringBuilder v1 = new StringBuilder();
        v1.append(p0);
        v1.append("");
        String p0 = v1.toString();
        v0.put("type", p0);
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        UserInfo p0 = ((IUserCore) p0).getCacheLoginUserInfo();
        if (p0 != 0) {
            String p0 = p0.getPhone();
        } else {
        }
        v0.put("phoneNo", "");
        StringBuilder p0 = new StringBuilder();
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        p0.append(v2, v3);
        p0.append("");
        String p0 = p0.toString();
        v0.put("reportUid", p0);
        IBaseCore p0 = CoreManager.getCore(IAuthCore.class);
        long v1 = ((IAuthCore) p0).getCurrentUid();
        String p0 = String.valueOf(v1, v2);
        v0.put("ticket", p0);
        String p1 = String.valueOf(p1, p2);
        v0.put("uid", p1);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.reportUserUrl();
        p0.doPostRequest(p1, v0, p4);
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        long v1 = p0.getUid();
        String v1 = String.valueOf(v1, v2);
        v0.put("roomUid", v1);
        int v1 = p0.getType();
        String v1 = String.valueOf(v1);
        v0.put("roomType", v1);
        long v1 = p0.getRoomId();
        String p0 = String.valueOf(v1, "roomType");
        v0.put("roomId", p0);
        String p0 = UriProvider.dutyRocketBlast();
        this.postRequest(p0, v0, p1);
    }

    public void n(long p0, int p1, com.kiyo.mobile.room.model.EnterFailCode p2, String p3) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomUid", p0);
        String p1 = String.valueOf(p2);
        v0.put("roomType", p1);
        int p0 = p3.getCode();
        String p0 = String.valueOf(p0);
        v0.put("failType", p0);
        v0.put("failDesc", p4);
        String p0 = UriProvider.getEnterRoomFailReport();
        this.postRequest(p0, v0, 0);
    }

    public void o(j9.a p0) {
        RoomInfo v0 = this.q();
        AvRoomDataManager v1 = AvRoomDataManager.get();
        v1.release();
        if (v0 == 0) {
            if (p0 != 0) {
                p0.onFail(0, "");
            }
            return;
        }
        long v0 = 0.getRoomId();
        RoomModel$c v2 = new RoomModel$c(this, p0);
        ReUsedSocketFactory.exitRoom(v0, "", v2);
    }

    public void p(int p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0);
        v0.put("type", p0);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String v1 = UriProvider.getRedBagDialogType();
        p0.getRequest(v1, v0, p1);
    }

    public com.tongdaxing.xchat_core.bean.room.RoomInfo q() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        return v0;
    }

    public void r(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        Map v0 = this.getDefaultParams();
        String v1 = UriProvider.getFreeBarrages();
        this.getRequest(v1, v0, p0);
    }

    public long s() {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
        } else {
            long v0 = 0.getUid();
        }
        return v0;
    }

    public void t(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            long v2 = v0.getRoomId();
            String v0 = String.valueOf(v2, v3);
            v1.put("roomId", v0);
            OkHttpManager v0 = OkHttpManager.getInstance();
            String v2 = UriProvider.getLianMicroStatus();
            v0.getRequest(v2, v1, p0);
        } else {
            if (p0 != 0) {
                p0.onFinish();
                p0.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void u(long p0, long p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        Map v0 = this.getDefaultParams();
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        String v1 = ((IAuthCore) v1).getTicket();
        v0.put("ticket", v1);
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p1 = String.valueOf(p2, p3);
        v0.put("uid", p1);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.getLiveRoomFinish();
        p0.doPostRequest(p1, v0, p4);
    }

    public void v(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        RoomInfo v0 = this.q();
        if (v0 != 0) {
            Map v1 = this.getDefaultParams();
            int v2 = v0.getType();
            String v2 = String.valueOf(v2);
            v1.put("roomType", v2);
            long v2 = v0.getRoomId();
            String v2 = String.valueOf(v2, "roomType");
            v1.put("roomId", v2);
            long v2 = v0.getUid();
            String v0 = String.valueOf(v2, "roomId");
            v1.put("roomUid", v0);
            String v0 = UriProvider.getMicApplyList();
            this.getRequest(v0, v1, p0);
        } else {
            if (p0 != 0) {
                p0.onFailure(-1, RoomModel.a);
            }
        }
    }

    public void w(int p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        RoomInfo v0 = this.q();
        if (v0 == 0) {
            return;
        }
        Map v1 = this.getDefaultParams();
        String p0 = String.valueOf(p0);
        v1.put("pageNum", p0);
        String p1 = String.valueOf(p1);
        v1.put("pageSize", p1);
        long p0 = v0.getRoomId();
        String p0 = String.valueOf(p0, p1);
        v1.put("roomId", p0);
        int p0 = v0.getType();
        String p0 = String.valueOf(p0);
        v1.put("roomType", p0);
        String p0 = UriProvider.getMultiConnectMicroApplyList();
        this.getRequest(p0, v1, p2);
    }

    public void x(com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p0) {
        String v0 = UriProvider.feeRoomGifts();
        Map v1 = this.getDefaultParams();
        this.getRequest(v0, v1, p0);
    }

    public void y(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, int p1, int p2, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p3) {
        Map v0 = this.getDefaultParams();
        String p1 = String.valueOf(p1);
        v0.put("pageNum", p1);
        String p2 = String.valueOf(p2);
        v0.put("pageSize", p2);
        long p1 = p0.getUid();
        String p1 = String.valueOf(p1, p2);
        v0.put("roomUid", p1);
        int p1 = p0.getType();
        String p1 = String.valueOf(p1);
        v0.put("roomType", p1);
        long p0 = p0.getRoomId();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomId", p0);
        String p0 = UriProvider.feeRoomEnterRecord();
        this.getRequest(p0, v0, p3);
    }

    public void z(long p0, int p1, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p2) {
        Map v0 = this.getDefaultParams();
        String p0 = String.valueOf(p0, p1);
        v0.put("roomUid", p0);
        String p1 = String.valueOf(p2);
        v0.put("roomType", p1);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.getClosedInfo();
        p0.getRequest(p1, v0, p3);
    }

    // === Inner / Anonymous Class: RoomModel$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/gift/GiftReceiveInfo;>;
    class RoomModel$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final j9.a a;
        final com.kiyo.mobile.room.model.RoomModel b;

        RoomModel$2(com.kiyo.mobile.room.model.RoomModel p0, j9.a p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p1) {
            p1.setApiRequest(1);
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isNotClearScreen();
            if (v0 != 0) {
                boolean v0 = AudienceConfigManager.interceptGiftAnnouncementBySuperGift(p1);
                if (v0 != 0) {
                    List v0 = p1.getTargetUids();
                    if (v0 != 0) {
                        List v0 = p1.getTargetUids();
                        int v0 = v0.size();
                        if (v0 < 2) {
                        } else {
                            new Object[][1][0] = p1;
                            CoreManager.notifyClients(IGiftCoreClient.class, "onReceiveMultiGiftMsg", new Object[][1]);
                        } else {
                            new Object[][new Object[][1]][0] = p1;
                            CoreManager.notifyClients(IGiftCoreClient.class, "onReceiveGiftMsg", new Object[][new Object[][1]]);
                        }
                        BranchTrackManager.createSpendCreditsEvent();
                        b.c("room_send_gift");
                        IBaseCore p0 = CoreManager.getCore(IPayCore.class);
                        int v0 = p1.getUseGiftPurseGold();
                        ((IPayCore) p0).minusGold(((double) v0), 0);
                        if (this.a == 0) {
                            return;
                        }
                        IBaseCore p0 = CoreManager.getCore(IGiftCore.class);
                        int v0 = p1.getGiftId();
                        GiftInfo p0 = ((IGiftCore) p0).findPackageGiftInfoById(v0);
                        if (p0 == 0) {
                            this.a.onSuccess(Boolean.FALSE);
                            return;
                        }
                        int v0 = this.a.getGiftId();
                        int v1 = Boolean.FALSE.getGiftId();
                        if (v0 == v1) {
                            boolean v0 = this.a.isPackageGift();
                            if (v0 != 0) {
                                int v0 = Boolean.FALSE.getUserGiftPurseNum();
                                this.a.setUserGiftPurseNum(v0);
                                boolean p1 = Boolean.FALSE.isDisplayable();
                                this.a.setDisplayable(p1);
                                this.a.onSuccess(Boolean.TRUE);
                            } else {
                                this.a.onSuccess(Boolean.FALSE);
                            }
                        }
                    }
                }
            }
        }

        public void onFailure(int p0, String p1) {
            if (this.a != 0) {
                this.a.onFail(p0, p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((GiftReceiveInfo) p1));
        }

    }

    // === Inner / Anonymous Class: RoomModel$a ===
    // Source file: SourceFile
    class RoomModel$a extends com.tongdaxing.xchat_framework.im.listener.IMProCallBack {
        final j9.a a;
        final com.kiyo.mobile.room.model.RoomModel b;

        RoomModel$a(com.kiyo.mobile.room.model.RoomModel p0, j9.a p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onError(int p0, String p1) {
            if (this.a != 0) {
                new Object[][1][0] = p1;
                String p1 = b0.c(R.string.up_micro_fail, new Object[][1]);
                this.a.onFail(p0, p1);
            }
        }

        public void onSuccessPro(com.tongdaxing.xchat_framework.im.entity.IMReportBean p0) {
            if (p0 == 0) {
                if (this.a != 0) {
                    String v0 = b0.b(R.string.data_exception);
                    this.a.onFail(-1, v0);
                }
                return;
            }
            ReportData v0 = this.a.getReportData();
            if (v0.errno == 0) {
                if (this.a != 0) {
                    String v0 = b0.b(R.string.up_micro_success);
                    this.a.onSuccess(v0);
                    if (this.a != 0) {
                        ReportData v1 = this.a.getReportData();
                        ReportData p0 = this.a.getReportData();
                        new Object[][1][0] = p0.errmsg;
                        String p0 = b0.c(R.string.up_micro_fail, new Object[][1]);
                        this.a.onFail(v1.errno, p0);
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: RoomModel$b ===
    // Source file: SourceFile
    class RoomModel$b extends com.tongdaxing.xchat_framework.im.listener.IMProCallBack {
        final com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack a;
        final com.kiyo.mobile.room.model.RoomModel b;

        RoomModel$b(com.kiyo.mobile.room.model.RoomModel p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onError(int p0, String p1) {
            if (this.a != 0) {
                this.a.onFailure(p0, p1);
            }
        }

        public void onSuccessPro(com.tongdaxing.xchat_framework.im.entity.IMReportBean p0) {
            ReportData p0 = p0.getReportData();
            if (p0.errno == 0) {
                if (this.a != 0) {
                    this.a.onSuccess(p0.errmsg, p0.data);
                }
                IMNetEaseManager p0 = IMNetEaseManager.get();
                PublishProcessor p0 = p0.getChatRoomEventObservable();
                RoomEvent v0 = new RoomEvent();
                RoomEvent v0 = v0.setEvent(32);
                p0.onNext(v0);
            } else {
                if (this.a != 0) {
                    this.a.onFailure(0, "");
                }
            }
        }

    }

    // === Inner / Anonymous Class: RoomModel$c ===
    // Source file: SourceFile
    class RoomModel$c extends com.tongdaxing.xchat_framework.im.listener.IMProCallBack {
        final j9.a a;
        final com.kiyo.mobile.room.model.RoomModel b;

        RoomModel$c(com.kiyo.mobile.room.model.RoomModel p0, j9.a p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onError(int p0, String p1) {
            if (this.a != 0) {
                this.a.onFail(0, "");
            }
        }

        public void onSuccessPro(com.tongdaxing.xchat_framework.im.entity.IMReportBean p0) {
            ReportData p0 = p0.getReportData();
            if (p0.errno == 0) {
                if (this.a != 0) {
                    this.a.onSuccess("");
                }
                IMNetEaseManager p0 = IMNetEaseManager.get();
                PublishProcessor p0 = p0.getChatRoomEventObservable();
                RoomEvent v0 = new RoomEvent();
                RoomEvent v0 = v0.setEvent(32);
                p0.onNext(v0);
            } else {
                if (this.a != 0) {
                    this.a.onFail(0, v0);
                }
            }
        }

    }
}
