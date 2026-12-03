package com.kiyo.mobile.ui.me.presenter;

import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.invitation.BonusInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationDivisionResult;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import l7.a;
import m9.a;
import q7.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lq7/a;>;
public final class InvitationPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f a;

    public InvitationPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, InvitationPresenter$invitationModel$2.INSTANCE);
        this.a = v0;
    }

    public static final java.util.List a(com.kiyo.mobile.ui.me.presenter.InvitationPresenter p0, java.util.List p1, int p2) {
        List p0 = p0.h(p1, p2);
        return p0;
    }

    private final boolean b(java.util.List p0, String p1) {
        boolean v0 = a.b(p0);
        if (v0 != 0) {
            Iterator p0 = p0.iterator();
            boolean v0 = p0.hasNext();
            if (v0 != 0) {
                Object v0 = p0.next();
                int v2 = ((BonusInfo) v0).getItemType();
                if (1 != v2) { /* -> :cond_b */ }
                String v0 = ((BonusInfo) v0).getTime();
                boolean v0 = v0.equals(p1);
                if (v0 == 0) { /* -> :cond_b */ }
                // loop back -> :goto_b
            }
        }
        return 1;
    }

    private final l7.a d() {
        Object v0 = this.a.getValue();
        return ((a) v0);
    }

    private final java.util.List h(java.util.List p0, int p1) {
        ArrayList v0 = new ArrayList();
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            Set v1 = ((Map) v1).entrySet();
            Iterator v1 = v1.iterator();
            boolean v2 = v1.hasNext();
            if (v2 == 0) { /* -> :cond_9 */ }
            Object v2 = v1.next();
            if (1 != p1) {
                a v4 = this.getMvpView();
                if (((a) v4) != 0) {
                    List v4 = ((a) v4).u3();
                    if (v4 == 0) {
                        ArrayList v4 = new ArrayList();
                    }
                    Object v5 = ((Map$Entry) v2).getKey();
                    boolean v4 = this.b(v4, ((String) v5));
                    if (v4 != 0) {
                        Object v5 = ((Map$Entry) v2).getKey();
                        BonusInfo v4 = new BonusInfo(1, ((String) v5));
                        v0.add(v4);
                    }
                    Object v2 = ((Map$Entry) v2).getValue();
                    boolean v3 = a.a(((List) v2));
                    if (v3 != 0) {
                        // loop back -> :goto_1d
                    }
                    v0.addAll(((Collection) ((List) v2)));
                    // loop back -> :goto_1d
                    return v0;
                }
            }
        }
    }

    public final void c(String p0) {
        t.f(p0, "code");
        a v0 = this.d();
        InvitationPresenter$checkInputCodeValid$1 v1 = new InvitationPresenter$checkInputCodeValid$1(this);
        v0.a(p0, v1);
    }

    public final void e(int p0, String p1) {
        t.f(p1, "time");
        a v0 = this.d();
        InvitationPresenter$loadInvitationDivisionList$1 v1 = new InvitationPresenter$loadInvitationDivisionList$1(this, p0);
        v0.b(p0, p1, v1);
    }

    public final void f(int p0) {
        a v0 = this.d();
        InvitationPresenter$loadInvitationPeopleList$1 v1 = new InvitationPresenter$loadInvitationPeopleList$1(this);
        v0.c(p0, v1);
    }

    public final void g() {
        a v0 = this.d();
        InvitationPresenter$loadRechargeShareInfo$1 v1 = new InvitationPresenter$loadRechargeShareInfo$1(this);
        v0.d(v1);
    }

    // === Inner / Anonymous Class: InvitationPresenter$checkInputCodeValid$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class InvitationPresenter$checkInputCodeValid$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.InvitationPresenter a;

        InvitationPresenter$checkInputCodeValid$1(com.kiyo.mobile.ui.me.presenter.InvitationPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).toast(p1);
                ((a) p0).dismissDialog();
                ((a) p0).N2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).dismissDialog();
                String p1 = this.a.getString(R.string.check_invitation_code);
                ((a) p0).toast(p1);
                ((a) p0).N2(1);
            }
        }

    }

    // === Inner / Anonymous Class: InvitationPresenter$loadInvitationDivisionList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/invitation/InvitationDivisionResult;>;
    public final class InvitationPresenter$loadInvitationDivisionList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.InvitationPresenter a;
        final int b;

        InvitationPresenter$loadInvitationDivisionList$1(com.kiyo.mobile.ui.me.presenter.InvitationPresenter p0, int p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.invitation.InvitationDivisionResult p1) {
            if (p1 != 0) {
                a v1 = this.a.getMvpView();
                if (((a) v1) != 0) {
                    List v2 = p1.getBonusList();
                    t.e(v2, "getBonusList(...)");
                    List p0 = InvitationPresenter.a(this.a, v2, this.b);
                    String v0 = p1.getBonusNew();
                    t.e(v0, "getBonusNew(...)");
                    String p1 = p1.getBonusTotal();
                    t.e(p1, "getBonusTotal(...)");
                    ((a) v1).e0(p0, v0, p1);
                    a p0 = this.a.getMvpView();
                    if (((a) p0) != 0) {
                        ((a) p0).e0(0, "0", "0");
                    }
                }
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((InvitationDivisionResult) p1));
        }

    }

    // === Inner / Anonymous Class: InvitationPresenter$loadInvitationPeopleList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/invitation/InvitationPeopleResult;>;
    public final class InvitationPresenter$loadInvitationPeopleList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.InvitationPresenter a;

        InvitationPresenter$loadInvitationPeopleList$1(com.kiyo.mobile.ui.me.presenter.InvitationPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).c0(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((InvitationPeopleResult) p1));
        }

    }

    // === Inner / Anonymous Class: InvitationPresenter$loadRechargeShareInfo$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/invitation/InvitationInfo;>;
    public final class InvitationPresenter$loadRechargeShareInfo$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.presenter.InvitationPresenter a;

        InvitationPresenter$loadRechargeShareInfo$1(com.kiyo.mobile.ui.me.presenter.InvitationPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.invitation.InvitationInfo p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).dismissDialog();
                ((a) p0).W0(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((a) p0) != 0) {
                ((a) p0).dismissDialog();
                ((a) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((InvitationInfo) p1));
        }

    }
}
