package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.adpater.RankListItemGameAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupItemBinding;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/home/fragment/rank/base/LazyGameItemFragment<Lcom/kiyo/mobile/ui/home/adpater/RankListItemGameAdapter;>;
public final class GameListGroupItemFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment {
    public static final com.kiyo.mobile.ui.home.fragment.rank.game.GameListGroupItemFragment$a j;
    private long g;
    private long h;
    private com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupItemBinding i;

    static {
        GameListGroupItemFragment$a v0 = new GameListGroupItemFragment$a(0);
        GameListGroupItemFragment.j = v0;
    }

    public GameListGroupItemFragment() {
        super();
        this.g = -1;
        this.h = -1;
    }

    public void L2(long p0) {
        if (Double.compare(this.g, 0) >= 0) {
            if (Double.compare(this.h, 0) < 0) {
            } else {
                this.g = (this.g - ((long) 1000));
                if (this.i == 0) {
                    t.x("_binding");
                }
                String v0 = TimeUtils.secondToTime(this.g, v1);
                new Object[][1][0] = v0;
                String p1 = this.getString(R.string.rank_list_item_countdown, new Object[][1]);
                0.tvCountdown.setText(p1);
            }
        }
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeGameListGroupItemBinding p0 = FragmentRankContributeGameListGroupItemBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.i = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter b4() {
        RankListItemGameAdapter v0 = this.o4();
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView c4() {
        if (this.i == 0) {
            t.x("_binding");
        }
        t.e(0.rvBaseList, "rvBaseList");
        return 0.rvBaseList;
    }

    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout d4() {
        if (this.i == 0) {
            t.x("_binding");
        }
        t.e(0.srlBaseRefresh, "srlBaseRefresh");
        return 0.srlBaseRefresh;
    }

    public void e4(com.tongdaxing.xchat_core.bean.rank.RankInfo p0) {
        this.e4(p0);
        if (p0 == 0) {
            this.g = 0;
            this.h = 0;
        } else {
            long v0 = p0.getCountdown();
            this.g = v0;
            long v0 = p0.getNow();
            this.h = v0;
        }
        if (this.i == 0) {
            t.x("_binding");
        }
        String v3 = TimeUtils.secondToTime(this.g, v4);
        new Object[][1][0] = v3;
        String v2 = this.getString(R.string.rank_list_item_countdown, new Object[][1]);
        0.tvCountdown.setText(v2);
        BaseQuickAdapter v0 = this.h4();
        if (p0 != 0) {
            List v1 = p0.getRankVoList();
        }
        ((RankListItemGameAdapter) v0).setNewData(v1);
    }

    public com.kiyo.mobile.ui.home.adpater.RankListItemGameAdapter o4() {
        RankListItemGameAdapter v0 = new RankListItemGameAdapter();
        return v0;
    }

    // === Inner / Anonymous Class: GameListGroupItemFragment$a ===
    // Source file: SourceFile
    public final class GameListGroupItemFragment$a {
        private GameListGroupItemFragment$a() {
            super();
        }

        public GameListGroupItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.game.GameListGroupItemFragment a() {
            GameListGroupItemFragment v0 = new GameListGroupItemFragment();
            return v0;
        }

    }
}
