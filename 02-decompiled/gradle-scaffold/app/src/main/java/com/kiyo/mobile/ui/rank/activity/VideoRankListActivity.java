package com.kiyo.mobile.ui.rank.activity;

import a8.c;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.rankinglist.a;
import com.kiyo.mobile.ui.rank.adapter.b;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import d8.b;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import n5.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;>;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/ui/rank/adapter/b$b;
@b("Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;")
public final class VideoRankListActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.rankinglist.IRankingListView, com.kiyo.mobile.ui.rank.adapter.b$b {
    public static final com.kiyo.mobile.ui.rank.activity.VideoRankListActivity$a h;
    private com.juxiao.androidx.widget.AppToolBar a;
    private com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator b;
    private com.juxiao.androidx.international.widget.viewpager.RtlViewPager c;
    private long d;
    private long e;
    private final kotlin.f f;
    private final kotlin.f g;

    static {
        VideoRankListActivity$a v0 = new VideoRankListActivity$a(0);
        VideoRankListActivity.h = v0;
    }

    public VideoRankListActivity() {
        super();
        VideoRankListActivity$tabs$2 v1 = new VideoRankListActivity$tabs$2(this);
        f v1 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.f = v1;
        VideoRankListActivity$fragments$2 v1 = new VideoRankListActivity$fragments$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.g = v0;
    }

    public static final long l1(com.kiyo.mobile.ui.rank.activity.VideoRankListActivity p0) {
        return p0.e;
    }

    public static final long n1(com.kiyo.mobile.ui.rank.activity.VideoRankListActivity p0) {
        return p0.d;
    }

    private final java.util.List o1() {
        Object v0 = this.g.getValue();
        return ((List) v0);
    }

    private final java.util.List p1() {
        Object v0 = this.f.getValue();
        return ((List) v0);
    }

    private final void parseIntent() {
        Intent v0 = this.getIntent();
        if (v0 != 0) {
            long v3 = v0.getLongExtra("uid", 0, v2);
        } else {
        }
        this.d = 0;
        Intent v0 = this.getIntent();
        if (v0 != 0) {
            long v1 = v0.getLongExtra("queryUid", 0, v2);
        }
        this.e = v1;
    }

    private final void q1() {
        b v0 = new b(this);
        List v2 = this.p1();
        b v1 = new b(this, v2);
        v1.j(this);
        v0.setAdapter(v1);
        v0.setAdjustMode(1);
        View v1 = this.findViewById(R.id.indicator);
        ((MagicIndicator) v1).setNavigator(v0);
        this.b = ((MagicIndicator) v1);
        View v1 = this.findViewById(R.id.viewpager);
        FragmentManager v3 = this.getSupportFragmentManager();
        List v4 = this.o1();
        a v2 = new a(v3, v4);
        ((RtlViewPager) v1).setAdapter(v2);
        List v2 = this.p1();
        int v2 = v2.size();
        ((RtlViewPager) v1).setOffscreenPageLimit(v2);
        this.c = ((RtlViewPager) v1);
        LinearLayout v0 = v0.getTitleContainer();
        if (v0 == 0) {
        } else {
            v0.setShowDividers(2);
        }
        c.a(this.b, this.c);
        View v0 = this.findViewById(R.id.toolbar);
        this.a = ((AppToolBar) v0);
        this.back(((AppToolBar) v0));
    }

    public static final void r1(android.content.Context p0, long p1, long p2) {
        VideoRankListActivity.h.a(p0, p1, v3, p3, v5);
    }

    public void a(int p0) {
        if (this.c == 0) {
        } else {
            this.c.setCurrentItem(p0);
        }
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3) {
        a.a(this, p0, p1, p2, p3, p4, p5);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.setContentView(R.layout.activity_video_rank_list);
        this.parseIntent();
        this.q1();
    }

    public void onGetAudioRoomRankingListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetRankAreaListResult() {
        a.c(this);
    }

    public void onGetVideoRankListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: VideoRankListActivity$a ===
    // Source file: SourceFile
    public final class VideoRankListActivity$a {
        private VideoRankListActivity$a() {
            super();
        }

        public VideoRankListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1, long p2) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, VideoRankListActivity.class);
            v0.putExtra("uid", p1, p2);
            v0.putExtra("queryUid", p3, p4);
            p0.startActivity(v0);
        }

    }
}
