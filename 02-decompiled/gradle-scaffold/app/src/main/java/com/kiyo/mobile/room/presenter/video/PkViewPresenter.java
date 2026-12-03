package com.kiyo.mobile.room.presenter.video;

import com.kiyo.mobile.room.model.b;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/room/presenter/video/c;>;
public final class PkViewPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f a;

    public PkViewPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, PkViewPresenter$viewModel$2.INSTANCE);
        this.a = v0;
    }

    private final com.kiyo.mobile.room.model.b e() {
        Object v0 = this.a.getValue();
        return ((b) v0);
    }

    public final void a(int p0, boolean p1, String p2, String p3) {
        t.f(p2, "roomId");
        t.f(p3, "queryUid");
        b v1 = this.e();
        PkViewPresenter$getContributeList$1 v6 = new PkViewPresenter$getContributeList$1(this);
        v1.a(p0, p1, p2, p3, v6);
    }

    public final void b() {
        b v0 = this.e();
        PkViewPresenter$getHourRankList$1 v1 = new PkViewPresenter$getHourRankList$1(this);
        v0.b(v1);
    }

    public final void c(int p0, boolean p1) {
        b v0 = this.e();
        PkViewPresenter$getPkFriendOrAgencyList$1 v1 = new PkViewPresenter$getPkFriendOrAgencyList$1(this);
        v0.c(p0, p1, v1);
    }

    public final void d(int p0) {
        b v0 = this.e();
        PkViewPresenter$getPkRecommendList$1 v1 = new PkViewPresenter$getPkRecommendList$1(this, p0);
        v0.d(p0, v1);
    }

    public final void f(String p0) {
        t.f(p0, "searchKey");
        b v0 = this.e();
        PkViewPresenter$searchPkUsers$1 v1 = new PkViewPresenter$searchPkUsers$1(this);
        v0.e(p0, v1);
    }

    // === Inner / Anonymous Class: PkViewPresenter$getContributeList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;>;>;
    public final class PkViewPresenter$getContributeList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.PkViewPresenter a;

        PkViewPresenter$getContributeList$1(com.kiyo.mobile.room.presenter.video.PkViewPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).x(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).x(p1);
            }
        }

    }

    // === Inner / Anonymous Class: PkViewPresenter$getHourRankList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/rank/RankInfo;>;
    public final class PkViewPresenter$getHourRankList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.PkViewPresenter a;

        PkViewPresenter$getHourRankList$1(com.kiyo.mobile.room.presenter.video.PkViewPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.rank.RankInfo p1) {
            if (p1 != 0) {
                a p0 = this.a.getMvpView();
                if (((c) p0) != 0) {
                    List v1 = p1.getRankVoList();
                    long v2 = p1.getCountdown();
                    long v4 = p1.getNow();
                    ((c) p0).D1(v1, v2, v3, v4, v5);
                } else {
                }
                if (0 == 0) {
                    a p0 = this.a.getMvpView();
                    if (((c) p0) != 0) {
                        ((c) p0).D1(0, 0, v3, 0, v5);
                    }
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).D1(0, 0, v3, 0, v5);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RankInfo) p1));
        }

    }

    // === Inner / Anonymous Class: PkViewPresenter$getPkFriendOrAgencyList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;>;
    public final class PkViewPresenter$getPkFriendOrAgencyList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.PkViewPresenter a;

        PkViewPresenter$getPkFriendOrAgencyList$1(com.kiyo.mobile.room.presenter.video.PkViewPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).K(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).K(p1);
            }
        }

    }

    // === Inner / Anonymous Class: PkViewPresenter$getPkRecommendList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/ArrayList<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;>;
    public final class PkViewPresenter$getPkRecommendList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.PkViewPresenter a;
        final int b;

        PkViewPresenter$getPkRecommendList$1(com.kiyo.mobile.room.presenter.video.PkViewPresenter p0, int p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void a(String p0, java.util.ArrayList p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                if (this.b == 1) {
                    if (p1 == 0) {
                        ArrayList p1 = new ArrayList(1);
                    }
                    HomeRoom v0 = new HomeRoom();
                    v0.setItemType(1);
                    p1.add(0, v0);
                    ((c) p0).j(p1);
                } else {
                    ((c) p0).j(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                if (this.b == 1) {
                    ArrayList p1 = new ArrayList(1);
                    HomeRoom v1 = new HomeRoom();
                    v1.setItemType(1);
                    p1.add(0, v1);
                    ((c) p0).j(p1);
                } else {
                    ((c) p0).j(0);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((ArrayList) p1));
        }

    }

    // === Inner / Anonymous Class: PkViewPresenter$searchPkUsers$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;>;
    public final class PkViewPresenter$searchPkUsers$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.PkViewPresenter a;

        PkViewPresenter$searchPkUsers$1(com.kiyo.mobile.room.presenter.video.PkViewPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).S(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (((c) p0) != 0) {
                ((c) p0).S(p1);
            }
        }

    }
}
