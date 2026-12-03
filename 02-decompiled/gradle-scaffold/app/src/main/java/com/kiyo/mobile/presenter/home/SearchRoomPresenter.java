package com.kiyo.mobile.presenter.home;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import p5.b;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/home/IRoomSearchView;>;
public final class SearchRoomPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f searchModel$delegate;

    public SearchRoomPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, SearchRoomPresenter$searchModel$2.INSTANCE);
        this.searchModel$delegate = v0;
    }

    private final p5.b getSearchModel() {
        Object v0 = this.searchModel$delegate.getValue();
        return ((b) v0);
    }

    public final void roomSearch(String p0) {
        t.f(p0, "key");
        b v0 = this.getSearchModel();
        SearchRoomPresenter$roomSearch$1 v1 = new SearchRoomPresenter$roomSearch$1(this);
        v0.a(p0, v1);
    }

    // === Inner / Anonymous Class: SearchRoomPresenter$roomSearch$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;>;
    public final class SearchRoomPresenter$roomSearch$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.home.SearchRoomPresenter this$0;

        SearchRoomPresenter$roomSearch$1(com.kiyo.mobile.presenter.home.SearchRoomPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((IRoomSearchView) p0) != 0) {
                ((IRoomSearchView) p0).onSearchRoomListResult(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((IRoomSearchView) p0) != 0) {
                ((IRoomSearchView) p0).onSearchRoomListResult(p1);
            }
        }

    }
}
