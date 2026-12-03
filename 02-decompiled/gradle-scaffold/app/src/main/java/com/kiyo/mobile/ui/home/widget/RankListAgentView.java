package com.kiyo.mobile.ui.home.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.databinding.LayoutWidgetRankListAgentBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import j9.c;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class RankListAgentView extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.tongdaxing.erban.databinding.LayoutWidgetRankListAgentBinding a;
    private long b;
    private long c;

    public RankListAgentView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RankListAgentView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetRankListAgentBinding p0 = LayoutWidgetRankListAgentBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
        this.b = -1;
        this.c = -1;
    }

    public RankListAgentView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void l(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0, androidx.appcompat.widget.AppCompatTextView p1, androidx.appcompat.widget.AppCompatTextView p2, com.kiyo.mobile.ui.home.widget.DynamicView p3, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p4) {
        String v1 = p4.getAvatar();
        int v4 = p4.getGender();
        h.h(p0, v1, 1, 0, v4, 4, 0);
        String v0 = p4.getNick();
        p1.setText(v0);
        boolean p1 = p4.isRoomOpenFlag();
        p3.setupDynamicView(p1);
        RankListAgentView$a p1 = new RankListAgentView$a(p4, this);
        p0.setOnClickListener(p1);
        if (p2 == 0) {
        } else {
            double p0 = p4.getDistance();
            String p0 = StringUtils.transformToK(p0, p1);
            p2.setText(p0);
        }
    }

    public final void k(long p0) {
        if (Double.compare(this.b, 0) >= 0) {
            if (Double.compare(this.c, 0) < 0) {
            } else {
                this.b = (this.b - ((long) 1000));
                Context p1 = this.getContext();
                String v1 = TimeUtils.secondToTime(this.b, this.c);
                new Object[][1][0] = v1;
                String p1 = p1.getString(R.string.rank_list_item_countdown, new Object[][1]);
                this.a.tvCountdown.setText(p1);
            }
        }
    }

    public final void m(java.util.List p0, long p1, long p2) {
        if (p0 != 0) {
            boolean v1 = ((Collection) p0).isEmpty();
            if ((v1 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                int v0 = 0.size();
                if (v0 != 1) {
                    if (v0 != 2) {
                        c.n(this.a.groupFirst);
                        c.n(this.a.groupSecond);
                        c.n(this.a.groupThree);
                        t.e(this.a.ivFirstAvatar, "ivFirstAvatar");
                        t.e(this.a.tvFirstNick, "tvFirstNick");
                        t.e(this.a.dvOnLiveFirst, "dvOnLiveFirst");
                        Object v0 = 0.get(0);
                        this.l(this.a.ivFirstAvatar, this.a.tvFirstNick, 0, this.a.dvOnLiveFirst, ((RankItemInfo) v0));
                        t.e(this.a.ivSecondAvatar, "ivSecondAvatar");
                        t.e(this.a.tvSecondNick, "tvSecondNick");
                        t.e(this.a.dvOnLiveSecond, "dvOnLiveSecond");
                        Object v0 = 0.get(1);
                        this.l(this.a.ivSecondAvatar, this.a.tvSecondNick, this.a.dtSecondDiamondCount, this.a.dvOnLiveSecond, ((RankItemInfo) v0));
                        t.e(this.a.ivThreeAvatar, "ivThreeAvatar");
                        t.e(this.a.tvThreeNick, "tvThreeNick");
                        t.e(this.a.dvOnLiveThree, "dvOnLiveThree");
                        Object v0 = 0.get(2);
                        this.l(this.a.ivThreeAvatar, this.a.tvThreeNick, this.a.dtThreeDiamondCount, this.a.dvOnLiveThree, ((RankItemInfo) v0));
                    } else {
                        c.n(this.a.groupFirst);
                        c.n(this.a.groupSecond);
                        c.j(this.a.groupThree);
                        t.e(this.a.ivFirstAvatar, this.a.dtThreeDiamondCount);
                        t.e(this.a.tvFirstNick, this.a.tvThreeNick);
                        t.e(this.a.dvOnLiveFirst, this.a.ivThreeAvatar);
                        Object v0 = 0.get(0);
                        this.l(this.a.ivFirstAvatar, this.a.tvFirstNick, 0, this.a.dvOnLiveFirst, ((RankItemInfo) v0));
                        t.e(this.a.ivSecondAvatar, "ivSecondAvatar");
                        t.e(this.a.tvSecondNick, "tvSecondNick");
                        t.e(this.a.dvOnLiveSecond, "dvOnLiveSecond");
                        Object v0 = 0.get(1);
                        this.l(this.a.ivSecondAvatar, this.a.tvSecondNick, this.a.dtSecondDiamondCount, this.a.dvOnLiveSecond, ((RankItemInfo) v0));
                        c.n(this.a.groupFirst);
                        c.j(this.a.groupSecond);
                        c.j(this.a.groupThree);
                        t.e(this.a.ivFirstAvatar, this.a.dtSecondDiamondCount);
                        t.e(this.a.tvFirstNick, this.a.tvSecondNick);
                        t.e(this.a.dvOnLiveFirst, this.a.ivSecondAvatar);
                        Object v0 = 0.get(0);
                        this.l(this.a.ivFirstAvatar, this.a.tvFirstNick, 0, this.a.dvOnLiveFirst, ((RankItemInfo) v0));
                    }
                    if (v.a == 0) {
                        c.j(this.a.groupFirst);
                        c.j(this.a.groupSecond);
                        c.j(this.a.groupThree);
                    }
                    this.b = p1;
                    this.c = p3;
                    Context v1 = this.getContext();
                    String v3 = TimeUtils.secondToTime(this.b, this.a.dvOnLiveFirst);
                    new Object[][1][0] = v3;
                    String v1 = v1.getString(R.string.rank_list_item_countdown, new Object[][1]);
                    this.a.tvCountdown.setText(v1);
                }
            }
        }
    }

    // === Inner / Anonymous Class: RankListAgentView$a ===
    // Source file: SourceFile
    public final class RankListAgentView$a extends j9.c {
        final com.tongdaxing.xchat_core.bean.rank.RankItemInfo a;
        final com.kiyo.mobile.ui.home.widget.RankListAgentView b;

        RankListAgentView$a(com.tongdaxing.xchat_core.bean.rank.RankItemInfo p0, com.kiyo.mobile.ui.home.widget.RankListAgentView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void singleClick(android.view.View p0) {
            boolean p0 = this.a.isRoomOpenFlag();
            if (p0 != 0) {
                Context v1 = this.b.getContext();
                t.e(v1, "getContext(...)");
                long v2 = this.a.getUid();
                int v4 = this.a.getLivingRoomType();
                String v5 = this.a.getAvatar();
                p.n(v1, v2, v3, v4, v5, 0, 0, 48, 0);
            } else {
                Context v1 = this.b.getContext();
                t.e(v1, "getContext(...)");
                long v2 = this.a.getUid();
                UserInfoActivity.l.a(v1, v2, v3);
            }
        }

    }
}
