package com.kiyo.mobile.presenter.home;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.HomeLiveInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.home.RoomAttentionInfo;
import com.tongdaxing.xchat_core.bean.user.HomeTopInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import p5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/home/IHomeView;>;
public final class HomePresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private com.tongdaxing.xchat_core.bean.home.CountryInfo _countryInfo;
    private final kotlin.f homeModel$delegate;

    public HomePresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, HomePresenter$homeModel$2.INSTANCE);
        this.homeModel$delegate = v0;
    }

    public static final void access$addMasterBanner(com.kiyo.mobile.presenter.home.HomePresenter p0, java.util.List p1, java.util.List p2, int p3) {
        p0.addMasterBanner(p1, p2, p3);
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/BannerInfo;>;I)V
    private final void addMasterBanner(java.util.List p0, java.util.List p1, int p2) {
        if (((Collection) p1) != 0) {
            boolean v0 = ((Collection) p1).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            HomeRoom v0 = new HomeRoom();
            v0.setItemType(1);
            v0.setMasterBanner(p1);
            if (p2 == -1) {
                p0.add(v0);
            } else {
                p0.add(p2, v0);
            }
        }
    }

    private final p5.a getHomeModel() {
        Object v0 = this.homeModel$delegate.getValue();
        return ((a) v0);
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo comparisonCountryInfo(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        if (this._countryInfo == 0) {
            this._countryInfo = p0;
        } else {
            if (p0 == 0) {
            } else {
                if (this._countryInfo != 0) {
                    int v0 = this._countryInfo.getCountryId();
                    int v3 = 0.getCountryId();
                    if (v0 == v3) {
                    }
                }
                if (1 != 0) {
                    // loop back -> :goto_a
                }
                this._countryInfo = 0;
            }
        }
        return 0;
    }

    public final void getCountryVideoRoom(int p0, String p1) {
        t.f(p1, "countryCode");
        a v0 = this.getHomeModel();
        HomePresenter$getCountryVideoRoom$1 v1 = new HomePresenter$getCountryVideoRoom$1(this);
        v0.a(p0, p1, v1);
    }

    public final void getHomeTopInfo() {
        a v0 = this.getHomeModel();
        HomePresenter$getHomeTopInfo$1 v1 = new HomePresenter$getHomeTopInfo$1(this);
        v0.b(v1);
    }

    public final void getHomeVideoRoomList(int p0) {
        a v0 = this.getHomeModel();
        HomePresenter$getHomeVideoRoomList$1 v1 = new HomePresenter$getHomeVideoRoomList$1(this, p0);
        v0.f(p0, v1);
    }

    public final void getRoomAttention(int p0) {
        a v0 = this.getHomeModel();
        HomePresenter$getRoomAttention$1 v1 = new HomePresenter$getRoomAttention$1(this);
        v0.c(p0, v1);
    }

    public final void getTagVideoRoomList(int p0, int p1) {
        a v0 = this.getHomeModel();
        HomePresenter$getTagVideoRoomList$1 v1 = new HomePresenter$getTagVideoRoomList$1(this);
        v0.d(p0, p1, v1);
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo getUserCountryInfo() {
        UserInfo v0 = this.getCurrentUserInfo();
        if (v0 != 0) {
            CountryInfo v1 = v0.getCountryInfo();
        } else {
        }
        if (v0 != 0) {
            if (0 == 0) {
            } else {
                this._countryInfo = 0;
            } else {
                CountryInfo v1 = new CountryInfo();
                v1.setCountryName(" Pakistan");
                v1.setCountryNameAr("باكستان");
                v1.setCountryNameCn("巴基斯坦");
                v1.setCountryNameVi("Pakistan");
                v1.setCountryIcon("https://pic.vchat-onlie.com/country/flag/ic_pakistan.png");
                v1.setCountryShort("PK");
                v1.setCountryCode("92");
            }
            return v1;
        }
    }

    public final void getVideoRoomContinents() {
        a v0 = this.getHomeModel();
        HomePresenter$getVideoRoomContinents$1 v1 = new HomePresenter$getVideoRoomContinents$1(this);
        v0.e(v1);
    }

    // === Inner / Anonymous Class: HomePresenter$getCountryVideoRoom$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;>;
    public final class HomePresenter$getCountryVideoRoom$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.HomePresenter this$0;

        HomePresenter$getCountryVideoRoom$1(com.kiyo.mobile.presenter.home.HomePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                ((IHomeView) p0).onGetCountryVideoRoomListResult(p1);
            }
        }

    }

    // === Inner / Anonymous Class: HomePresenter$getHomeTopInfo$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/user/HomeTopInfo;>;
    public final class HomePresenter$getHomeTopInfo$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.HomePresenter this$0;

        HomePresenter$getHomeTopInfo$1(com.kiyo.mobile.presenter.home.HomePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.user.HomeTopInfo p1) {
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                ((IHomeView) p0).onGetHomeTopInfoResult(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((HomeTopInfo) p1));
        }

    }

    // === Inner / Anonymous Class: HomePresenter$getHomeVideoRoomList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/HomeLiveInfo;>;
    public final class HomePresenter$getHomeVideoRoomList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int $pageNum;
        final com.kiyo.mobile.presenter.home.HomePresenter this$0;

        HomePresenter$getHomeVideoRoomList$1(com.kiyo.mobile.presenter.home.HomePresenter p0, int p1) {
            this.this$0 = p0;
            this.$pageNum = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.HomeLiveInfo p1) {
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                if (p1 == 0) {
                    ((IHomeView) p0).onLiveVideoRoomSucceed(0);
                    return;
                }
                List v2 = 0.getRoomList();
                if (v2 == 0) {
                    ArrayList v2 = new ArrayList(0);
                }
                if (this.$pageNum == 1) {
                    List p1 = 0.getMasterBanner();
                    HomePresenter.access$addMasterBanner(this.this$0, v2, p1, 0);
                }
                ((IHomeView) p0).onLiveVideoRoomSucceed(v2);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((HomeLiveInfo) p1));
        }

    }

    // === Inner / Anonymous Class: HomePresenter$getRoomAttention$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/home/RoomAttentionInfo;>;
    public final class HomePresenter$getRoomAttention$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.HomePresenter this$0;

        HomePresenter$getRoomAttention$1(com.kiyo.mobile.presenter.home.HomePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.home.RoomAttentionInfo p1) {
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                if (p1 == 0) {
                    ((IHomeView) p0).onHomeAttentionListSuccess(0);
                    return;
                }
                List v0 = 0.getAttentions();
                if (v0 == 0) {
                    ArrayList v0 = new ArrayList(0);
                } else {
                    t.c(v0);
                }
                boolean v2 = v0.isEmpty();
                if (v2 != 0) {
                    HomeRoom v2 = new HomeRoom();
                    v2.setItemType(3);
                    v0.add(v2);
                }
                List p1 = 0.getVideoRoomList();
                t.e(Constants.SHOW_RECOMMEND_ROOM, "SHOW_RECOMMEND_ROOM");
                boolean v2 = Constants.SHOW_RECOMMEND_ROOM.booleanValue();
                if (v2 != 0) {
                    if (((Collection) p1) != 0) {
                        boolean v2 = ((Collection) p1).isEmpty();
                        if (v2 != 0) {
                        }
                        if (1 == 0) {
                            HomeRoom v1 = new HomeRoom();
                            v1.setItemType(4);
                            v0.add(v1);
                            v0.addAll(((Collection) p1));
                        }
                        ((IHomeView) p0).onHomeAttentionListSuccess(v0);
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((RoomAttentionInfo) p1));
        }

    }

    // === Inner / Anonymous Class: HomePresenter$getTagVideoRoomList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;>;
    public final class HomePresenter$getTagVideoRoomList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.HomePresenter this$0;

        HomePresenter$getTagVideoRoomList$1(com.kiyo.mobile.presenter.home.HomePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                ((IHomeView) p0).onGetTagVideoRoomListResult(p1);
            }
        }

    }

    // === Inner / Anonymous Class: HomePresenter$getVideoRoomContinents$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/ContinentsInfo;>;>;
    public final class HomePresenter$getVideoRoomContinents$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.HomePresenter this$0;

        HomePresenter$getVideoRoomContinents$1(com.kiyo.mobile.presenter.home.HomePresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                ((IHomeView) p0).onGetVideoRoomContinentsResult(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/ContinentsInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((IHomeView) p0) != 0) {
                ((IHomeView) p0).onGetVideoRoomContinentsResult(p1);
            }
            if (((Collection) p1) != 0) {
                boolean p0 = ((Collection) p1).isEmpty();
                if (p0 != 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    Constants.hasRequestContinents = 1;
                    DemoCache.saveContinentList(p1);
                }
            }
        }

    }
}
