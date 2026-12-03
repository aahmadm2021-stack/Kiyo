package com.kiyo.mobile.ui.me.shopping.fragment;

import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.me.shopping.adapter.FriendsGiveGoodsAdapter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.nimlib.sdk.uinfo.model.UserInfo;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;
import o7.a;
import p7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/me/shopping/adapter/FriendsGiveGoodsAdapter;Lp7/b;Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;>;Lp7/b;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;")
public final class GiveGoodsFriendsFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements p7.b, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.ui.me.shopping.fragment.GiveGoodsFriendsFragment$a h;
    private o7.a g;

    static {
        GiveGoodsFriendsFragment$a v0 = new GiveGoodsFriendsFragment$a(0);
        GiveGoodsFriendsFragment.h = v0;
    }

    public GiveGoodsFriendsFragment() {
        super();
    }

    public boolean U3() {
        return 0;
    }

    public void V2(int p0) {
        a.b(this, p0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        FriendsGiveGoodsAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        ((FriendsGiveGoodsAdapter) this.c).setOnItemClickListener(this);
        ((FriendsGiveGoodsAdapter) this.c).setOnItemChildClickListener(this);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        List v0 = ((DressUpPresenter) v0).getFriendsList();
        String v1 = this.getString(R.string.no_frenids_text);
        this.S3(v0, v1);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        List v0 = ((DressUpPresenter) v0).getFriendsList();
        String v1 = this.getString(R.string.no_frenids_text);
        this.S3(v0, v1);
    }

    protected com.kiyo.mobile.ui.me.shopping.adapter.FriendsGiveGoodsAdapter l4() {
        FriendsGiveGoodsAdapter v0 = new FriendsGiveGoodsAdapter();
        return v0;
    }

    public final void m4(o7.a p0) {
        this.g = p0;
    }

    public void onDestroyView() {
        this.g = 0;
        this.onDestroyView();
    }

    public void onGetAttentionListResult(java.util.List p0) {
        a.c(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((FriendsGiveGoodsAdapter) this.c).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((NimUserInfo) p0) != 0) {
                        if (this.g != 0) {
                            String p2 = ((NimUserInfo) p0).getAccount();
                            t.e(p2, "getAccount(...)");
                            String p0 = ((NimUserInfo) p0).getName();
                            t.e(p0, "getName(...)");
                            this.g.a(p2, p0);
                        }
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((FriendsGiveGoodsAdapter) this.c).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((NimUserInfo) p0) != 0) {
                        t.e(this.mContext, "mContext");
                        String p0 = ((NimUserInfo) p0).getAccount();
                        t.e(p0, "getAccount(...)");
                        long v0 = Long.parseLong(p0);
                        UserInfoActivity.l.a(this.mContext, v0, v1);
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        List v0 = ((DressUpPresenter) v0).getFriendsList();
        String v1 = this.getString(R.string.no_frenids_text);
        this.S3(v0, v1);
    }

    public void z2(java.util.List p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1, int p2, boolean p3) {
        a.a(this, p0, p1, p2, p3);
    }

    // === Inner / Anonymous Class: GiveGoodsFriendsFragment$a ===
    // Source file: SourceFile
    public final class GiveGoodsFriendsFragment$a {
        private GiveGoodsFriendsFragment$a() {
            super();
        }

        public GiveGoodsFriendsFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.shopping.fragment.GiveGoodsFriendsFragment a() {
            GiveGoodsFriendsFragment v0 = new GiveGoodsFriendsFragment();
            return v0;
        }

    }
}
