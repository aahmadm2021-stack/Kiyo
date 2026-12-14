package com.kiyo.mobile.ui.find.fragment;

import android.content.Context;
import android.os.Bundle;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.find.adapter.GiftBroadcastAdapter;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.bean.find.GiftBroadcastInfo;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.im.broadcast.bean.GiftBroadcastMessage;
import com.tongdaxing.xchat_core.bean.im.broadcast.core.IGiftBroadcastCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import na.h;

@b(FindInfomationPresenter.class)
public final class GiftBroadcastListFragment extends BaseMvpListFragment<GiftBroadcastAdapter, qa.a, FindInfomationPresenter> implements qa.a, h {
    public static final a i = new a(null);
    private int g;
    private long h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final GiftBroadcastListFragment a(int i) {
            GiftBroadcastListFragment giftBroadcastListFragment = new GiftBroadcastListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("GIFT_BROADCAST_TYPE", i);
            giftBroadcastListFragment.setArguments(bundle);
            return giftBroadcastListFragment;
        }

        private a() {
        }
    }

    @Override // qa.a
    public void C0(List list) {
        qa.a.C٠٠٧٦a.d(this, list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void E5() {
        this.b.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_16), getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // qa.a
    public void F(BannerMergeInfo bannerMergeInfo) {
        qa.a.C٠٠٧٦a.b(this, bannerMergeInfo);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
    }

    @Override // na.h
    public void T4(long j, int i2) {
        Context context = this.mContext;
        r.g(context, "mContext");
        o.m(context, j, i2, null, 0, false, 56, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().d(this.g, this.h, 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().d(this.g, this.h, 0);
    }

    @Override // na.h
    public void Y2(long j) {
        com.kiyo.mobile.utils.h.c(this.mContext, j);
    }

    public final List a6(List list) {
        List data = ((GiftBroadcastAdapter) this.c).getData();
        r.g(data, "getData(...)");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                if (data.isEmpty()) {
                    arrayList.addAll(list);
                    return arrayList;
                }
                for (GiftBroadcastInfo giftBroadcastInfo : list) {
                    Iterator it = data.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(giftBroadcastInfo);
                            break;
                        }
                    } while (!giftBroadcastInfo.equals((GiftBroadcastInfo) it.next()));
                }
            }
        }
        return arrayList;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public GiftBroadcastAdapter N5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        GiftBroadcastAdapter giftBroadcastAdapter = new GiftBroadcastAdapter(context);
        giftBroadcastAdapter.k(this);
        return giftBroadcastAdapter;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_gift_broadcast_list;
    }

    @Override // qa.a
    public void h4(List list) {
        qa.a.C٠٠٧٦a.a(this, list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.g = arguments != null ? arguments.getInt("GIFT_BROADCAST_TYPE", 0) : 0;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IGiftBroadcastCoreClient.class)
    public final void onGetGiftBroadcastMessage(GiftBroadcastMessage giftBroadcastMessage) {
        ArrayList arrayList;
        List giftBroadcastInfos;
        if (giftBroadcastMessage == null || (giftBroadcastInfos = giftBroadcastMessage.getGiftBroadcastInfos()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : giftBroadcastInfos) {
                GiftBroadcastInfo giftBroadcastInfo = (GiftBroadcastInfo) obj;
                int i2 = this.g;
                if (i2 != 0) {
                    if (i2 == 1) {
                        if (giftBroadcastInfo.getOriginal() == 1 || giftBroadcastInfo.getOriginal() == 2) {
                        }
                    } else if (giftBroadcastInfo.getOriginal() == this.g) {
                    }
                }
                arrayList.add(obj);
            }
        }
        Collection collectionA6 = a6(arrayList);
        if (collectionA6 != null) {
            Collection collection = collectionA6.isEmpty() ? null : collectionA6;
            if (collection != null) {
                if (((GiftBroadcastAdapter) this.c).getData().size() == 0) {
                    ((GiftBroadcastAdapter) this.c).setNewData(collection);
                    ((GiftBroadcastAdapter) this.c).disableLoadMoreIfNotFullPage(this.b);
                } else {
                    ((GiftBroadcastAdapter) this.c).getData().addAll(0, collection);
                    ((GiftBroadcastAdapter) this.c).notifyItemRangeInserted(0, collection.size());
                    ((GiftBroadcastAdapter) this.c).notifyDataSetChanged();
                }
                this.h = ((GiftBroadcastInfo) ((GiftBroadcastAdapter) this.c).getData().get(0)).getId();
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().d(this.g, this.h, 0);
    }

    @Override // qa.a
    public void x1(List list) {
        hideStatus();
        int size = ((GiftBroadcastAdapter) this.c).getData().size();
        Collection collectionA6 = a6(list);
        if (collectionA6 != null) {
            if (collectionA6.isEmpty()) {
                collectionA6 = null;
            }
            if (collectionA6 != null) {
                if (size == 0) {
                    this.a.setRefreshing(false);
                    ((GiftBroadcastAdapter) this.c).setNewData(collectionA6);
                    ((GiftBroadcastAdapter) this.c).disableLoadMoreIfNotFullPage(this.b);
                } else {
                    this.a.setRefreshing(false);
                    ((GiftBroadcastAdapter) this.c).getData().addAll(0, collectionA6);
                    ((GiftBroadcastAdapter) this.c).notifyItemRangeInserted(0, collectionA6.size());
                    ((GiftBroadcastAdapter) this.c).notifyDataSetChanged();
                    ((GiftBroadcastAdapter) this.c).loadMoreComplete();
                }
                this.h = ((GiftBroadcastInfo) ((GiftBroadcastAdapter) this.c).getData().get(0)).getId();
                return;
            }
        }
        if (size != 0) {
            this.a.setRefreshing(false);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                ((GiftBroadcastAdapter) this.c).loadMoreEnd(true);
                return;
            } else {
                X5(K5() - 1);
                ((GiftBroadcastAdapter) this.c).loadMoreFail();
                return;
            }
        }
        ((GiftBroadcastAdapter) this.c).setNewData((List) null);
        this.a.setRefreshing(false);
        this.b.smoothScrollToPosition(0);
        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            showNoData(0, getString(R.string.find_title_discoveries_none));
        } else {
            showNetworkErr();
        }
    }
}