package com.kiyo.mobile.ui.me.presenter;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.b0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.model.log.LogModels;
import com.kiyo.mobile.room.model.RoomModel;
import com.kiyo.mobile.utils.i;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.ApiException;
import com.tongdaxing.erban.libcommon.net.ApiResponse;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.RankingInfo;
import com.tongdaxing.xchat_core.bean.couple.CoupleInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.LaborUnionInfo;
import com.tongdaxing.xchat_core.bean.user.MeInfo;
import com.tongdaxing.xchat_core.bean.user.MedalDetailInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import j9.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import l7.b;
import m9.a;
import q7.c;
import s5.a;
import t5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lq7/c;>;
public class MinePresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final l7.b a;
    private final t5.a b;
    private com.kiyo.mobile.model.log.LogModels c;
    private s5.a d;
    private com.kiyo.mobile.room.model.RoomModel e;

    public MinePresenter() {
        super();
        b v0 = new b();
        this.a = v0;
        a v0 = new a();
        this.b = v0;
    }

    static void a(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, android.content.Context p1, boolean p2, long p3, boolean p4) {
        p0.v(p1, p2, p3, p4, p5);
    }

    static com.tongdaxing.erban.libcommon.base.a b(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a c(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a d(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a e(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a f(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a g(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    private s5.a getMessageModel() {
        if (this.d == 0) {
            a v0 = new a();
            this.d = v0;
        }
        return this.d;
    }

    private com.kiyo.mobile.room.model.RoomModel getRoomModel() {
        if (this.e == 0) {
            RoomModel v0 = new RoomModel();
            this.e = v0;
        }
        return this.e;
    }

    static com.tongdaxing.erban.libcommon.base.a h(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a i(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a j(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a k(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a l(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a m(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
        return p0.mMvpView;
    }

    private void v(android.content.Context p0, boolean p1, long p2, boolean p3) {
        if (p1 != 0) {
            if (p4 != 0) {
                a p0 = this.getMvpView();
                ((c) p0).V0(p2, p3);
            } else {
                i.d(((c) p0), p2, p3);
            }
            return;
        }
        ArrayMap p1 = CommonParamUtil.getDefaultParam();
        String v1 = String.valueOf(p2, p3);
        p1.put("queryUid", v1);
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        long v1 = ((IAuthCore) v1).getCurrentUid();
        String v1 = String.valueOf(v1, v2);
        p1.put("uid", v1);
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        String v0 = ((IAuthCore) v0).getTicket();
        p1.put("ticket", v0);
        OkHttpManager v0 = OkHttpManager.getInstance();
        String v1 = UriProvider.getFocusMsgSwitch();
        new MinePresenter$27().<init>(this, p4, p2, v6, ((c) p0));
        v0.doPostRequest(v1, p1, new MinePresenter$27());
    }

    public java.util.List A(boolean p0) {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.menu_my_recharge_share);
        MeInfo v1 = new MeInfo(18, R.mipmap.ic_me_invitation, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.menu_create_my_room);
        MeInfo v1 = new MeInfo(19, R.mipmap.ic_me_audio_room, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.my_guild);
        MeInfo v1 = new MeInfo(8, R.mipmap.ic_me_agency, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.dress_up_mall);
        MeInfo v1 = new MeInfo(20, R.mipmap.ic_me_shop, v2);
        v0.add(v1);
        if (p0 != 0) {
            String v1 = this.getString(R.string.anchor_record);
            MeInfo p0 = new MeInfo(6, R.mipmap.ic_me_host_record, v1);
            v0.add(p0);
        }
        String v1 = this.getString(R.string.menu_vip);
        MeInfo p0 = new MeInfo(13, R.mipmap.ic_me_vip, v1);
        v0.add(p0);
        String v1 = this.getString(R.string.menu_level);
        MeInfo p0 = new MeInfo(12, R.mipmap.ic_me_level, v1);
        v0.add(p0);
        String v1 = this.getString(R.string.menu_medal);
        MeInfo p0 = new MeInfo(9, R.mipmap.ic_me_medal, v1);
        v0.add(p0);
        return v0;
    }

    public java.util.List B() {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.menu_history);
        MeInfo v1 = new MeInfo(14, R.mipmap.ic_me_watch_list, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.black_list);
        MeInfo v1 = new MeInfo(17, R.mipmap.ic_me_black, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.setting_feedback);
        MeInfo v1 = new MeInfo(4, R.mipmap.ic_me_feedback, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.setting);
        MeInfo v1 = new MeInfo(16, R.mipmap.ic_me_settings, v2);
        v0.add(v1);
        return v0;
    }

    public void C(String p0) {
        MinePresenter$c v1 = new MinePresenter$c(this);
        this.a.l(p0, v1);
    }

    public void D() {
        MinePresenter$31 v1 = new MinePresenter$31(this);
        this.a.m(v1);
    }

    public void E(int p0, String p1) {
        MinePresenter$39 v1 = new MinePresenter$39(this, p0);
        this.a.n(p0, p1, v1);
    }

    public void F(int p0, int p1) {
        MinePresenter$10 v1 = new MinePresenter$10(this);
        this.b.b(p0, p1, v1);
    }

    public void G(long p0) {
        MinePresenter$12 v1 = new MinePresenter$12(this);
        this.a.o(p0, p1, v1);
    }

    public void H(long p0) {
        MinePresenter$13 v1 = new MinePresenter$13(this);
        this.a.p(p0, p1, v1);
    }

    public void I(long p0) {
        MinePresenter$14 v1 = new MinePresenter$14(this);
        this.a.q(p0, p1, v1);
    }

    public void J() {
        MinePresenter$33 v1 = new MinePresenter$33(this);
        this.a.r(v1);
    }

    public void K(com.tongdaxing.xchat_core.bean.user.MedalInfo p0, long p1) {
        MinePresenter$15 v1 = new MinePresenter$15(this);
        this.a.s(p0, p1, p2, v1);
    }

    public void L(int p0, long p1) {
        MinePresenter$11 v1 = new MinePresenter$11(this);
        this.a.t(p0, p1, p2, v1);
    }

    public void M(String p0) {
        MinePresenter$25 v1 = new MinePresenter$25(this);
        this.a.v(p0, v1);
    }

    public void N(int p0) {
        MinePresenter$a v1 = new MinePresenter$a(this);
        this.a.x(p0, v1);
    }

    public void O(long p0) {
        MinePresenter$16 v1 = new MinePresenter$16(this);
        this.a.y(p0, p1, v1);
    }

    public void P(android.content.Context p0, boolean p1, long p2) {
        this.Q(p0, p1, p2, v4, 0);
    }

    public void Q(android.content.Context p0, boolean p1, long p2, boolean p3) {
        a v0 = this.getMessageModel();
        StringBuilder v1 = new StringBuilder();
        v1.append(p2, p3);
        v1.append("");
        String v1 = v1.toString();
        new MinePresenter$26().<init>(this, p0, p1, p2, v7, p4);
        v0.checkUserBlacklist(v1, new MinePresenter$26());
    }

    public void R() {
        UserInfo v0 = this.a.w();
        if (v0 == 0) {
            LogUtil.d("MePresenter", "用户信息不存在！");
        }
        a v1 = this.getMvpView();
        if (v1 != 0) {
            a v1 = this.getMvpView();
            ((c) v1).j1(v0, 0);
        }
    }

    public boolean S(long p0) {
        IBaseCore v0 = CoreManager.getCore(IIMFriendCore.class);
        String p0 = String.valueOf(p0, p1);
        boolean p0 = ((IIMFriendCore) v0).isMyFriend(p0);
        return p0;
    }

    public void T() {
        MinePresenter$1 v1 = new MinePresenter$1(this);
        this.a.z(v1);
    }

    public void U(long p0, int p1) {
        MinePresenter$36 v1 = new MinePresenter$36(this);
        this.a.A(p0, p1, p2, v1);
    }

    public void V(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        long v1 = p0.getUid();
        MinePresenter$21 v3 = new MinePresenter$21(this, p0, p1);
        this.a.B(v1, v2, v3);
    }

    public void W(String p0) {
        a v0 = this.getMessageModel();
        MinePresenter$28 v1 = new MinePresenter$28(this, p0);
        v0.e(p0, v1);
    }

    public void X(long p0, boolean p1) {
        MinePresenter$23 v1 = new MinePresenter$23(this);
        this.a.C(p0, p1, p2, v1);
    }

    public void Y(String p0) {
        MinePresenter$34 v1 = new MinePresenter$34(this);
        this.a.D(p0, v1);
    }

    public void Z(String p0) {
        MinePresenter$18 v1 = new MinePresenter$18(this, p0);
        this.a.H(p0, v1);
    }

    public void a0() {
        if (this.c == 0) {
            LogModels v0 = new LogModels();
            this.c = v0;
        }
        MinePresenter$e v1 = new MinePresenter$e(this);
        this.c.g(v1, -1);
    }

    public void b0(String p0, String p1, String p2, String p3, String p4, String p5, String p6) {
        MinePresenter$4 v9 = new MinePresenter$4(this);
        this.a.I(p0, p1, p2, p3, p4, p5, p6, v9);
    }

    public void c0(String p0, String p1, String p2, String p3, String p4) {
        MinePresenter$5 v6 = new MinePresenter$5(this);
        this.a.J(p0, p1, p2, p3, p4, v6);
    }

    public void filterSms(String p0, String p1, String p2, int p3) {
        MinePresenter$37 v5 = new MinePresenter$37(this);
        this.a.j(p0, p1, p2, p3, v5);
    }

    public void n(String p0, int p1) {
        a v0 = this.getMessageModel();
        MinePresenter$30 v1 = new MinePresenter$30(this, p0);
        v0.a(p0, p1, v1);
    }

    public void o(String p0, String p1, String p2, String p3, String p4) {
        MinePresenter$6 v6 = new MinePresenter$6(this, p0);
        this.a.b(p0, p1, p2, p3, p4, v6);
    }

    public void onDestroyPresenter() {
        if (this.c != 0) {
            this.c.d();
        }
        this.onDestroyPresenter();
    }

    public void p(String p0, String p1, String p2) {
        MinePresenter$7 v1 = new MinePresenter$7(this, p0);
        this.a.c(p0, p1, p2, v1);
    }

    public void q(long p0, String p1) {
        MinePresenter$35 v1 = new MinePresenter$35(this);
        this.a.d(p0, p1, p2, v1);
    }

    public void r(String p0) {
        a v0 = this.getMessageModel();
        MinePresenter$22 v1 = new MinePresenter$22(this);
        v0.checkUserBlacklist(p0, v1);
    }

    public boolean s() {
        UserInfo v0 = this.getCurrentUserInfo();
        if (v0 == 0) {
            return 0;
        }
        boolean v0 = 0.checkBroadcast();
        return v0;
    }

    public void t() {
        MinePresenter$2 v1 = new MinePresenter$2(this);
        this.a.e(v1);
    }

    public void u() {
        MinePresenter$3 v1 = new MinePresenter$3(this);
        this.a.f(v1);
    }

    public void w() {
        MinePresenter$b v1 = new MinePresenter$b(this);
        this.a.g(v1);
    }

    public void x(String p0) {
        MinePresenter$d v1 = new MinePresenter$d(this);
        this.a.h(p0, v1);
    }

    public void y(int p0, long p1, int p2) {
        RoomModel v0 = this.getRoomModel();
        MinePresenter$29 v5 = new MinePresenter$29(this);
        v0.l(p0, p1, v3, p3, v5);
    }

    public void z(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        long v1 = p0.requireValidUid();
        MinePresenter$32 v3 = new MinePresenter$32(this, p0, p1);
        this.a.i(v1, v2, v3);
    }

    // === Inner / Anonymous Class: MinePresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$1(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).y2(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).T1();
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$10 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Lcom/tongdaxing/xchat_core/bean/RankingInfo;>;>;
    class MinePresenter$10 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$10(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            return;
        }

        public void onResponse(com.tongdaxing.erban.libcommon.net.ApiResponse p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p0 != 0) {
                    Object v0 = p0.getResponseData();
                    if (v0 != 0) {
                        Object v0 = p0.getResponseData();
                        List v0 = ((RankingInfo) v0).getList();
                        boolean v0 = a.b(v0);
                        if (v0 != 0) {
                            a v0 = this.a.getMvpView();
                            Object p0 = p0.getResponseData();
                            List p0 = ((RankingInfo) p0).getList();
                            ((c) v0).G1(p0);
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((ApiResponse) p0));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$11 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;>;>;
    class MinePresenter$11 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$11(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).l(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).l(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$12 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;>;>;
    class MinePresenter$12 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$12(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).q2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).q2(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$13 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/user/LaborInfo;>;
    class MinePresenter$13 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$13(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.user.LaborInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                String p0 = p1.getName();
                boolean p0 = TextUtils.isEmpty(p0);
                if (p0 == 0) {
                    a p0 = this.a.getMvpView();
                    ((c) p0).A2(p1);
                } else {
                    a p0 = this.a.getMvpView();
                    ((c) p0).A2(0);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).A2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LaborInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$14 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/user/LaborInfo;>;
    class MinePresenter$14 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$14(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.user.LaborInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                String p0 = p1.getName();
                boolean p0 = TextUtils.isEmpty(p0);
                if (p0 == 0) {
                    a p0 = this.a.getMvpView();
                    ((c) p0).A2(p1);
                } else {
                    a p0 = this.a.getMvpView();
                    ((c) p0).A2(0);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).A2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LaborInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$15 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/user/MedalDetailInfo;>;
    class MinePresenter$15 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$15(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p1 == 0) {
                    a p1 = this.a.getMvpView();
                    ((c) p1).toast(p0);
                } else {
                    a p0 = this.a.getMvpView();
                    ((c) p0).r3(((c) p1));
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((MedalDetailInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$16 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/WearMedalBean;>;>;
    class MinePresenter$16 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$16(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p1 == 0) {
                    a p1 = this.a.getMvpView();
                    ((c) p1).toast(p0);
                } else {
                    a p0 = this.a.getMvpView();
                    ((c) p0).t0(((c) p1));
                }
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$17 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;>;>;
    class MinePresenter$17 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).C(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$18 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$18 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final String a;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter b;

        MinePresenter$18(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((c) p0).G(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MinePresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$2(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((c) v0).dismissDialog();
                a v0 = this.a.getMvpView();
                String p0 = p0.getMessage();
                ((c) v0).toast(p0);
            }
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            if (p0 != 0) {
                int v0 = p0.num("code");
                if (v0 == 200) {
                    a v0 = this.a.getMvpView();
                    if (v0 != 0) {
                        a v0 = this.a.getMvpView();
                        ((c) v0).dismissDialog();
                        a v0 = this.a.getMvpView();
                        boolean p0 = p0.boo("data");
                        ((c) v0).R(p0);
                        a v0 = this.a.getMvpView();
                        if (v0 != 0) {
                            a v0 = this.a.getMvpView();
                            ((c) v0).dismissDialog();
                            a v0 = this.a.getMvpView();
                            String p0 = p0.str("message");
                            ((c) v0).toast(p0);
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$21 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$21 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo a;
        final int b;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter c;

        MinePresenter$21(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p1, int p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.c.getMvpView();
            if (p0 != 0) {
                a p0 = this.c.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.c.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            BranchTrackManager.createSubscribeEvent();
            a p0 = this.c.getMvpView();
            if (p0 != 0) {
                a p0 = this.c.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.c.getMvpView();
                ((c) p0).E3(this.a, this.b);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$22 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MinePresenter$22 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$22(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                boolean v0 = p1.boo("checkBothSides");
                boolean v1 = p1.boo("inBlacklist");
                boolean p1 = p1.boo("inTgUserBlacklist");
                ((c) p0).x3(v0, v1, p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$23 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/GiftWallInfo;>;>;
    class MinePresenter$23 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$23(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).B3(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).B3(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$24 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Lcom/tongdaxing/xchat_core/bean/RankingInfo;>;>;
    class MinePresenter$24 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        public void onError(Exception p0) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).c2(0);
            }
        }

        public void onResponse(com.tongdaxing.erban.libcommon.net.ApiResponse p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p0 != 0) {
                    Object v0 = p0.getResponseData();
                    if (v0 != 0) {
                        Object v0 = p0.getResponseData();
                        List v0 = ((RankingInfo) v0).getList();
                        boolean v0 = a.a(v0);
                        if (v0 != 0) {
                        } else {
                            a v0 = this.a.getMvpView();
                            Object p0 = p0.getResponseData();
                            List p0 = ((RankingInfo) p0).getList();
                            ((c) v0).c2(p0);
                        } else {
                            a p0 = this.a.getMvpView();
                            ((c) p0).c2(0);
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((ApiResponse) p0));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$25 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/SupporterInfo;>;>;
    class MinePresenter$25 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$25(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).y(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).y(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$26 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MinePresenter$26 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final android.content.Context a;
        final boolean b;
        final long c;
        final boolean d;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter e;

        MinePresenter$26(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, android.content.Context p1, boolean p2, long p3, boolean p4) {
            this.e = p0;
            this.a = p1;
            this.b = p2;
            this.c = p3;
            this.d = p5;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.e.getMvpView();
            if (p0 != 0) {
                a p0 = this.e.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.e.getMvpView();
            if (p0 != 0) {
                boolean p0 = p1.boo("inTgUserBlacklist");
                if (p0 != 0) {
                    a p0 = this.e.getMvpView();
                    String p1 = b0.b(R.string.has_black);
                    ((c) p0).toast(p1);
                } else {
                    MinePresenter.a(this.e, this.a, this.b, this.c, v4, this.d);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$27 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MinePresenter$27 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final boolean a;
        final long b;
        final android.content.Context c;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter d;

        MinePresenter$27(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, boolean p1, long p2, android.content.Context p3) {
            this.d = p0;
            this.a = p1;
            this.b = p2;
            this.c = p4;
            super();
        }

        public void onFailure(int p0, String p1) {
            StringBuilder v0 = new StringBuilder();
            v0.append("code : ");
            v0.append(p0);
            v0.append(" ; msg : ");
            v0.append(p1);
            String p0 = v0.toString();
            ToastUtils.s(p0);
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            if (p1 != 0) {
                int p0 = p1.num("chatPermission");
                if (p0 == 1) {
                    ToastUtils.r(R.string.setting_disturb);
                    return;
                }
                if (p0 == 2) {
                    IBaseCore p0 = CoreManager.getCore(IUserCore.class);
                    UserInfo p0 = ((IUserCore) p0).getCacheLoginUserInfo();
                    if (p0 != 0) {
                        int p0 = p0.getExperLevel();
                        if (p0 < 10) {
                            ToastUtils.r(R.string.setting_disturb);
                            return;
                        }
                        if (this.a != 0) {
                            a p0 = this.d.getMvpView();
                            ((c) p0).V0(this.b, v1);
                        } else {
                            i.d(this.c, this.b, v1);
                            ToastUtils.r(R.string.net_error);
                        }
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$28 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$28 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final String a;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter b;

        MinePresenter$28(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                this.b.r(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$29 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$29 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$29(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                String p1 = b0.b(R.string.report_success_tip);
                ((c) p0).toast(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MinePresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$3(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).T2(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                int p1 = p1.num("isSetPwd");
                ((c) p0).O2(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$30 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class MinePresenter$30 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final String a;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter b;

        MinePresenter$30(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                String p1 = this.b.getString(R.string.black_renewal_success);
                ((c) p0).toast(p1);
                this.b.r(this.a);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$31 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/couple/CoupleInfo;>;>;
    class MinePresenter$31 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$31(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).P2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).P2(p1);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$32 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$32 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.tongdaxing.xchat_core.bean.couple.CoupleInfo a;
        final int b;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter c;

        MinePresenter$32(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, com.tongdaxing.xchat_core.bean.couple.CoupleInfo p1, int p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.c.getMvpView();
            if (p0 != 0) {
                a p0 = this.c.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.c.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.c.getMvpView();
            if (p0 != 0) {
                a p0 = this.c.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.c.getMvpView();
                ((c) p0).A1(this.a, this.b);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$33 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/user/LaborUnionInfo;>;
    class MinePresenter$33 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$33(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).q0(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).q0(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LaborUnionInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$34 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$34 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$34(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                String p1 = this.a.getString(R.string.update_success);
                ((c) p0).toast(p1);
                a p0 = this.a.getMvpView();
                ((c) p0).F2();
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$35 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$35 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$35(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = MinePresenter.h(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = MinePresenter.i(this.a);
            ((c) p0).dismissDialog();
            a p0 = MinePresenter.j(this.a);
            ((c) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = MinePresenter.b(this.a);
            if (p1 == 0) {
                return;
            }
            a p1 = MinePresenter.c(this.a);
            ((c) p1).dismissDialog();
            a p1 = MinePresenter.f(this.a);
            ((c) p1).h();
            a p1 = MinePresenter.g(this.a);
            ((c) p1).toast(p0);
        }

    }

    // === Inner / Anonymous Class: MinePresenter$36 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$36 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$36(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = MinePresenter.d(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = MinePresenter.e(this.a);
            ((c) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = MinePresenter.k(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = MinePresenter.l(this.a);
            ((c) p0).toast("重置成功");
            a p0 = MinePresenter.m(this.a);
            ((c) p0).x1();
        }

    }

    // === Inner / Anonymous Class: MinePresenter$37 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/auth/SmsFilterInfo;>;
    class MinePresenter$37 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$37(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.auth.SmsFilterInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).onFilterSmsSuccess(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((SmsFilterInfo) p1));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$39 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/DressUpInfo;>;>;
    class MinePresenter$39 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter b;

        MinePresenter$39(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, int p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                if (this.a == 0) {
                    a p0 = this.b.getMvpView();
                    ((c) p0).v1(0);
                } else {
                    a p0 = this.b.getMvpView();
                    ((c) p0).N0(0);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                if (this.a == 0) {
                    a p0 = this.b.getMvpView();
                    ((c) p0).v1(p1);
                } else {
                    a p0 = this.b.getMvpView();
                    ((c) p0).N0(p1);
                }
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$4(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = this.a.getMvpView();
            if (p1 != 0) {
                a p1 = this.a.getMvpView();
                ((c) p1).dismissDialog();
                a p1 = this.a.getMvpView();
                ((c) p1).toast(p0);
                a p0 = this.a.getMvpView();
                ((c) p0).finish();
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$5 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$5 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$5(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = this.a.getMvpView();
            if (p1 != 0) {
                a p1 = this.a.getMvpView();
                ((c) p1).dismissDialog();
                a p1 = this.a.getMvpView();
                ((c) p1).toast(p0);
                a p0 = this.a.getMvpView();
                ((c) p0).finish();
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$6 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$6 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final String a;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter b;

        MinePresenter$6(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).dismissDialog();
                IBaseCore p0 = CoreManager.getCore(IUserCore.class);
                long v0 = this.b.getCurrentUserId();
                ((IUserCore) p0).requestUserInfo(v0, v1);
                a p0 = this.b.getMvpView();
                ((c) p0).g3(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$7 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MinePresenter$7 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final String a;
        final com.kiyo.mobile.ui.me.presenter.MinePresenter b;

        MinePresenter$7(com.kiyo.mobile.ui.me.presenter.MinePresenter p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((c) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((c) p0).dismissDialog();
                IBaseCore p0 = CoreManager.getCore(IUserCore.class);
                long v0 = this.b.getCurrentUserId();
                ((IUserCore) p0).requestUserInfo(v0, v1);
                a p0 = this.b.getMvpView();
                ((c) p0).g3(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$a ===
    // Source file: SourceFile
    class MinePresenter$a extends com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$a(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(com.tongdaxing.erban.libcommon.net.ApiException p0) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).t(0);
            }
        }

        public void onSuccess(Object p0) {
            this.onSuccess(((List) p0));
        }

        public void onSuccess(java.util.List p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                boolean v0 = a.b(p0);
                if (v0 != 0) {
                    int v0 = p0.size();
                    if (v0 < 20) {
                        WatchHistoryInfo v0 = new WatchHistoryInfo(1);
                        p0.add(v0);
                    }
                }
                a v0 = this.a.getMvpView();
                ((c) v0).t(p0);
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$b ===
    // Source file: SourceFile
    class MinePresenter$b extends com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$b(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(com.tongdaxing.erban.libcommon.net.ApiException p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((c) v0).dismissDialog();
                a v0 = this.a.getMvpView();
                String p0 = p0.getMsg();
                ((c) v0).toast(p0);
            }
        }

        public void onSuccess(Object p0) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).w0();
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$c ===
    // Source file: SourceFile
    class MinePresenter$c extends com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$c(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((c) v0).R0(p0);
            }
        }

        public void onFailure(com.tongdaxing.erban.libcommon.net.ApiException p0) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).R0(0);
            }
        }

        public void onSuccess(Object p0) {
            this.a(((CountryInfo) p0));
        }

    }

    // === Inner / Anonymous Class: MinePresenter$d ===
    // Source file: SourceFile
    class MinePresenter$d extends com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$d(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(com.tongdaxing.erban.libcommon.net.ApiException p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                String p0 = p0.getMsg();
                ((c) v0).X1(p0);
            }
        }

        public void onSuccess(Object p0) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((c) p0).U0();
            }
        }

    }

    // === Inner / Anonymous Class: MinePresenter$e ===
    // Source file: SourceFile
    class MinePresenter$e extends j9.a {
        final com.kiyo.mobile.ui.me.presenter.MinePresenter a;

        MinePresenter$e(com.kiyo.mobile.ui.me.presenter.MinePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(Boolean p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                boolean p0 = p0.booleanValue();
                if (p0 != 0) {
                    a p0 = this.a.getMvpView();
                    String v0 = b0.b(R.string.submit_success);
                    ((c) p0).toast(v0);
                }
                a p0 = this.a.getMvpView();
                ((c) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((c) p0).finish();
            }
        }

        public void onSuccess(Object p0) {
            this.a(((Boolean) p0));
        }

    }
}
