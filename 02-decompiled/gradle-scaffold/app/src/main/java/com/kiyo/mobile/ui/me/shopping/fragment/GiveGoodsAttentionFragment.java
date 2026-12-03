package com.kiyo.mobile.ui.me.shopping.fragment;

import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.me.shopping.adapter.AttentionGiveGoodsAdapter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.AttentionInfo;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;
import o7.a;
import p7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/me/shopping/adapter/AttentionGiveGoodsAdapter;Lp7/b;Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;>;Lp7/b;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;")
public final class GiveGoodsAttentionFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements p7.b, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.me.shopping.fragment.GiveGoodsAttentionFragment$a h;
    private o7.a g;

    static {
        GiveGoodsAttentionFragment$a v0 = new GiveGoodsAttentionFragment$a(0);
        GiveGoodsAttentionFragment.h = v0;
    }

    public GiveGoodsAttentionFragment() {
        super();
    }

    public void V2(int p0) {
        a.b(this, p0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        AttentionGiveGoodsAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        ((AttentionGiveGoodsAdapter) this.c).setOnItemClickListener(this);
        ((AttentionGiveGoodsAdapter) this.c).setOnItemChildClickListener(this);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((DressUpPresenter) v0).getAttentionList(v1);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((DressUpPresenter) v0).getAttentionList(v1);
    }

    protected com.kiyo.mobile.ui.me.shopping.adapter.AttentionGiveGoodsAdapter l4() {
        AttentionGiveGoodsAdapter v0 = new AttentionGiveGoodsAdapter();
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
        String v0 = this.getString(R.string.no_attention_user_text);
        this.S3(p0, v0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((AttentionGiveGoodsAdapter) this.c).getData();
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
                    if (((AttentionInfo) p0) != 0) {
                        if (this.g != 0) {
                            String p2 = String.valueOf(((AttentionInfo) p0).uid, v1);
                            t.e(((AttentionInfo) p0).nick, "nick");
                            this.g.a(p2, ((AttentionInfo) p0).nick);
                        }
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((AttentionGiveGoodsAdapter) this.c).getData();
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
                    if (((AttentionInfo) p0) != 0) {
                        t.e(this.mContext, "mContext");
                        UserInfoActivity.l.a(this.mContext, ((AttentionInfo) p0).uid, v1);
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((DressUpPresenter) v0).getAttentionList(v1);
    }

    public void z2(java.util.List p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1, int p2, boolean p3) {
        a.a(this, p0, p1, p2, p3);
    }

    // === Inner / Anonymous Class: GiveGoodsAttentionFragment$a ===
    // Source file: SourceFile
    public final class GiveGoodsAttentionFragment$a {
        private GiveGoodsAttentionFragment$a() {
            super();
        }

        public GiveGoodsAttentionFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.shopping.fragment.GiveGoodsAttentionFragment a() {
            GiveGoodsAttentionFragment v0 = new GiveGoodsAttentionFragment();
            return v0;
        }

    }
}
