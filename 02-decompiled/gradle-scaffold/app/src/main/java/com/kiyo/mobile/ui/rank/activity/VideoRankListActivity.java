package com.kiyo.mobile.ui.rank.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.juxiao.androidx.international.widget.viewpager.c;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.ui.rank.activity.VideoRankListActivity;
import com.kiyo.mobile.ui.rank.fragment.VideoRankListItemFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(RankingListPresenter.class)
public final class VideoRankListActivity extends BaseMvpActivity<IRankingListView, RankingListPresenter> implements IRankingListView, dc.b.InterfaceC٠٠٦٣b {
    public static final a h = new a(null);
    private AppToolBar a;
    private MagicIndicator b;
    private c c;
    private long d;
    private long e;
    private final f f;
    private final f g;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, long j, long j2) {
            r.h(context, "context");
            Intent intent = new Intent(context, VideoRankListActivity.class);
            intent.putExtra("uid", j);
            intent.putExtra("queryUid", j2);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public VideoRankListActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = g.a(lazyThreadSafetyMode, new vh.a() { // from class: cc.c
            public final Object invoke() {
                return VideoRankListActivity.w1(this.a);
            }
        });
        this.g = g.a(lazyThreadSafetyMode, new vh.a() { // from class: cc.d
            public final Object invoke() {
                return VideoRankListActivity.l1(this.a);
            }
        });
    }

    public static final ArrayList l1(VideoRankListActivity videoRankListActivity) {
        ArrayList arrayList = new ArrayList(3);
        VideoRankListItemFragment.a aVar = VideoRankListItemFragment.k;
        arrayList.add(aVar.a(1, 1, videoRankListActivity.d, videoRankListActivity.e));
        arrayList.add(aVar.a(1, 2, videoRankListActivity.d, videoRankListActivity.e));
        arrayList.add(aVar.a(1, 3, videoRankListActivity.d, videoRankListActivity.e));
        return arrayList;
    }

    private final List m1() {
        return (List) this.g.getValue();
    }

    private final List n1() {
        return (List) this.f.getValue();
    }

    private final void parseIntent() {
        Intent intent = getIntent();
        this.d = intent != null ? intent.getLongExtra("uid", 0L) : 0L;
        Intent intent2 = getIntent();
        this.e = intent2 != null ? intent2.getLongExtra("queryUid", 0L) : 0L;
    }

    private final void r1() {
        rc.b bVar = new rc.b(this);
        dc.b bVar2 = new dc.b(this, n1());
        bVar2.j(this);
        bVar.setAdapter(bVar2);
        bVar.setAdjustMode(true);
        MagicIndicator magicIndicatorFindViewById = findViewById(R.id.indicator);
        magicIndicatorFindViewById.setNavigator(bVar);
        this.b = magicIndicatorFindViewById;
        c cVarFindViewById = findViewById(R.id.viewpager);
        cVarFindViewById.setAdapter(new v6.a(getSupportFragmentManager(), m1()));
        cVarFindViewById.setOffscreenPageLimit(n1().size());
        this.c = cVarFindViewById;
        LinearLayout titleContainer = bVar.getTitleContainer();
        if (titleContainer != null) {
            titleContainer.setShowDividers(2);
        }
        oc.c.a(this.b, this.c);
        AppToolBar appToolBarFindViewById = findViewById(R.id.toolbar);
        this.a = appToolBarFindViewById;
        back(appToolBarFindViewById);
    }

    public static final void s1(Context context, long j, long j2) {
        h.a(context, j, j2);
    }

    public static final ArrayList w1(VideoRankListActivity videoRankListActivity) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new TabInfo(1, videoRankListActivity.getString(R.string.daily)));
        arrayList.add(new TabInfo(2, videoRankListActivity.getString(R.string.weekly)));
        arrayList.add(new TabInfo(3, videoRankListActivity.getString(R.string.totally)));
        return arrayList;
    }

    @Override // dc.b.InterfaceC٠٠٦٣b
    public void a(int i) {
        c cVar = this.c;
        if (cVar != null) {
            cVar.setCurrentItem(i);
        }
    }

    public boolean blackStatusBar() {
        return false;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_rank_list);
        parseIntent();
        r1();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}