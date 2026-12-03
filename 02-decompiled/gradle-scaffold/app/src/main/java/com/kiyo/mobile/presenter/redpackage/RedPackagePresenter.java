package com.kiyo.mobile.presenter.redpackage;

import com.kiyo.mobile.model.redpackage.RedPacketModel;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import j9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/redpackage/IRedPackageView;>;
public final class RedPackagePresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f allRoomLuckyBagGoldsList$delegate;
    private final kotlin.f clientConfigure$delegate;
    private final kotlin.f luckyBagNumList$delegate;
    private final kotlin.f packetModel$delegate;
    private final kotlin.f roomLuckyBagGoldsList$delegate;

    public RedPackagePresenter() {
        super();
        f v1 = g.a(LazyThreadSafetyMode.NONE, RedPackagePresenter$packetModel$2.INSTANCE);
        this.packetModel$delegate = v1;
        f v1 = g.a(LazyThreadSafetyMode.NONE, RedPackagePresenter$clientConfigure$2.INSTANCE);
        this.clientConfigure$delegate = v1;
        f v1 = g.a(LazyThreadSafetyMode.NONE, RedPackagePresenter$luckyBagNumList$2.INSTANCE);
        this.luckyBagNumList$delegate = v1;
        f v1 = g.a(LazyThreadSafetyMode.NONE, RedPackagePresenter$roomLuckyBagGoldsList$2.INSTANCE);
        this.roomLuckyBagGoldsList$delegate = v1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, RedPackagePresenter$allRoomLuckyBagGoldsList$2.INSTANCE);
        this.allRoomLuckyBagGoldsList$delegate = v0;
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    private final java.util.List getAllRoomLuckyBagGoldsList() {
        Object v0 = this.allRoomLuckyBagGoldsList$delegate.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.xchat_core.bean.initial.ClientConfigure getClientConfigure() {
        Object v0 = this.clientConfigure$delegate.getValue();
        return ((ClientConfigure) v0);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    private final java.util.List getLuckyBagNumList() {
        Object v0 = this.luckyBagNumList$delegate.getValue();
        return ((List) v0);
    }

    private final com.kiyo.mobile.model.redpackage.RedPacketModel getPacketModel() {
        Object v0 = this.packetModel$delegate.getValue();
        return ((RedPacketModel) v0);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    private final java.util.List getRoomLuckyBagGoldsList() {
        Object v0 = this.roomLuckyBagGoldsList$delegate.getValue();
        return ((List) v0);
    }

    public final int doCalculateHandingFee(String p0) {
        t.f(p0, "roomLuckyGold");
        ClientConfigure v0 = this.getClientConfigure();
        if (v0 != 0) {
            double v1 = v0.getLuckyBagFeeRatio();
            if (Double.compare(v1, 0) > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                double v3 = Double.parseDouble(p0);
                double v5 = 0.getLuckyBagFeeRatio();
                double v0 = Math.ceil((v3 * (((double) 1) - v5)), v4);
            } else {
                double v0 = Double.parseDouble(p0);
                double v0 = Math.ceil((v0 * 0x3fee666666666666L), (((double) 1) - v5));
            }
            return ((int) v0);
        }
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public final java.util.List getAllRoomLuckyBagGolds() {
        ClientConfigure v0 = this.getClientConfigure();
        if (v0 != 0) {
            List v2 = v0.getAllRoomLuckyBagGolds();
            if (v2 != 0) {
                List v2 = v0.getAllRoomLuckyBagGolds();
                int v2 = v2.size();
                if (v2 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    List v1 = 0.getAllRoomLuckyBagGolds();
                }
                if (v1 == 0) {
                    List v1 = this.getAllRoomLuckyBagGoldsList();
                }
                return v1;
            }
        }
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public final java.util.List getLuckyBagNum() {
        ClientConfigure v0 = this.getClientConfigure();
        if (v0 != 0) {
            List v2 = v0.getLuckyBagNum();
            if (v2 != 0) {
                List v2 = v0.getLuckyBagNum();
                int v2 = v2.size();
                if (v2 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    List v1 = 0.getLuckyBagNum();
                }
                if (v1 == 0) {
                    List v1 = this.getLuckyBagNumList();
                }
                return v1;
            }
        }
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public final java.util.List getRoomLuckyBagGolds() {
        ClientConfigure v0 = this.getClientConfigure();
        if (v0 != 0) {
            List v2 = v0.getRoomLuckyBagGolds();
            if (v2 != 0) {
                List v2 = v0.getRoomLuckyBagGolds();
                int v2 = v2.size();
                if (v2 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    List v1 = 0.getRoomLuckyBagGolds();
                }
                if (v1 == 0) {
                    List v1 = this.getRoomLuckyBagGoldsList();
                }
                return v1;
            }
        }
    }

    public final void getRoomLuckyDetailList(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0, int p1) {
        t.f(p0, "luckyBagInfo");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 == 0) {
            return;
        }
        RedPacketModel v1 = this.getPacketModel();
        long v2 = v0.getRoomId();
        RedPackagePresenter$getRoomLuckyDetailList$1 v6 = new RedPackagePresenter$getRoomLuckyDetailList$1(this);
        v1.b(v2, v3, p0, p1, v6);
    }

    // === Inner / Anonymous Class: RedPackagePresenter$getRoomLuckyDetailList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lj9/a;
    public final class RedPackagePresenter$getRoomLuckyDetailList$1 extends j9.a {
        final com.kiyo.mobile.presenter.redpackage.RedPackagePresenter this$0;

        RedPackagePresenter$getRoomLuckyDetailList$1(com.kiyo.mobile.presenter.redpackage.RedPackagePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFail(int p0, String p1) {
            this.onSuccess(0);
        }

        public void onSuccess(Object p0) {
            this.onSuccess(((List) p0));
        }

        // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/room/lucky/LuckyBagInfo;>;)V
        public void onSuccess(java.util.List p0) {
            a v0 = this.this$0.getMvpView();
            if (((IRedPackageView) v0) != 0) {
                ((IRedPackageView) v0).onGetRoomLuckyDetailListResult(p0);
            }
        }

    }
}
