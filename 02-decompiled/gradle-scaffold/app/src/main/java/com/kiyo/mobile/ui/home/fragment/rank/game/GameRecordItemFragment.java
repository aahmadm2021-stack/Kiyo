package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.ui.home.adpater.RankListItemRecordAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupRecordBinding;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import java.util.Collection;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/home/fragment/rank/base/LazyGameItemFragment<Lcom/kiyo/mobile/ui/home/adpater/RankListItemRecordAdapter;>;
public final class GameRecordItemFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment {
    public static final com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordItemFragment$a h;
    private com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupRecordBinding g;

    static {
        GameRecordItemFragment$a v0 = new GameRecordItemFragment$a(0);
        GameRecordItemFragment.h = v0;
    }

    public GameRecordItemFragment() {
        super();
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeGameListGroupRecordBinding p0 = FragmentRankContributeGameListGroupRecordBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.g = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter b4() {
        RankListItemRecordAdapter v0 = this.o4();
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView c4() {
        if (this.g == 0) {
            t.x("_binding");
        }
        t.e(0.rvBaseList, "rvBaseList");
        return 0.rvBaseList;
    }

    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout d4() {
        if (this.g == 0) {
            t.x("_binding");
        }
        t.e(0.srlBaseRefresh, "srlBaseRefresh");
        return 0.srlBaseRefresh;
    }

    public void e4(com.tongdaxing.xchat_core.bean.rank.RankInfo p0) {
        this.e4(p0);
        if (p0 != 0) {
            List v0 = p0.getRankVoList();
        } else {
        }
        if (((Collection) 0) != 0) {
            boolean v1 = ((Collection) 0).isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                Object v1 = s.L(0);
                ((RankItemInfo) v1).setItemType(1);
            }
            BaseQuickAdapter v1 = this.h4();
            if (p0 != 0) {
                String p0 = p0.getGameBreakTypePicUrl();
                if (p0 == 0) {
                }
                ((RankListItemRecordAdapter) v1).j("");
                BaseQuickAdapter p0 = this.h4();
                ((RankListItemRecordAdapter) p0).setNewData(0);
            }
        }
    }

    public com.kiyo.mobile.ui.home.adpater.RankListItemRecordAdapter o4() {
        RankListItemRecordAdapter v0 = new RankListItemRecordAdapter();
        return v0;
    }

    // === Inner / Anonymous Class: GameRecordItemFragment$a ===
    // Source file: SourceFile
    public final class GameRecordItemFragment$a {
        private GameRecordItemFragment$a() {
            super();
        }

        public GameRecordItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordItemFragment a() {
            GameRecordItemFragment v0 = new GameRecordItemFragment();
            return v0;
        }

    }
}
