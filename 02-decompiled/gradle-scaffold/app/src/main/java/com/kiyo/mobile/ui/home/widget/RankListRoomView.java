package com.kiyo.mobile.ui.home.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.tongdaxing.erban.databinding.LayoutWidgetRankListRoomBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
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
public final class RankListRoomView extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.tongdaxing.erban.databinding.LayoutWidgetRankListRoomBinding a;
    private long b;
    private long c;

    public RankListRoomView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RankListRoomView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetRankListRoomBinding p0 = LayoutWidgetRankListRoomBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
        this.b = -1;
        this.c = -1;
    }

    public RankListRoomView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void l(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0, com.kiyo.mobile.ui.widget.UserSexView p1, androidx.appcompat.widget.AppCompatTextView p2, com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p3, androidx.appcompat.widget.AppCompatTextView p4, com.kiyo.mobile.ui.home.widget.DynamicView p5, android.widget.TextView p6, androidx.appcompat.widget.AppCompatImageView p7, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p8) {
        t.d(p6, "null cannot be cast to non-null type com.kiyo.mobile.ui.widget.PrettyIDView");
        long v3 = p8.getErbanNo();
        Long v3 = Long.valueOf(v3, v4);
        boolean v4 = p8.isHasPrettyErbanNo();
        int v5 = p8.getNoLevel();
        Integer v5 = Integer.valueOf(v5);
        ((PrettyIDView) p6).h(v3, v4, v5);
        String v7 = p8.getAvatar();
        int v10 = p8.getGender();
        h.h(p0, v7, 1, 0, v10, 4, 0);
        String v2 = p8.getNick();
        p2.setText(v2);
        String v2 = p8.getCountryIcon();
        f.e(p7, v2);
        String v2 = p8.getVideoRoomExperLevelPic();
        boolean v2 = StringUtils.isEmpty(v2);
        if (v2 == 0) {
            String v2 = p8.getVideoRoomExperLevelPic();
            h.n(p3, v2);
            c.n(p3);
        } else {
            c.i(p3);
            p3.setImageDrawable(0);
        }
        boolean v0 = p8.isRoomOpenFlag();
        p5.setupDynamicView(v0);
        RankListRoomView$a v0 = new RankListRoomView$a(p8, this);
        p0.setOnClickListener(v0);
        if (p4 == 0) {
        } else {
            double v3 = p8.getDistance();
            String v0 = StringUtils.transformToK(v3, p0);
            p4.setText(v0);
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

    public final void m(java.util.List p0, long p1, long p2, int p3) {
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
                        t.e(this.a.ivFirstGender, "ivFirstGender");
                        t.e(this.a.tvFirstNick, "tvFirstNick");
                        t.e(this.a.ivFirstMedal, "ivFirstMedal");
                        t.e(this.a.dvOnLiveFirst, "dvOnLiveFirst");
                        t.e(this.a.tvFirstId, "tvFirstId");
                        t.e(this.a.ivFirstNationalFlag, "ivFirstNationalFlag");
                        Object v18 = 0.get(0);
                        this.l(this.a.ivFirstAvatar, this.a.ivFirstGender, this.a.tvFirstNick, this.a.ivFirstMedal, 0, this.a.dvOnLiveFirst, this.a.tvFirstId, this.a.ivFirstNationalFlag, ((RankItemInfo) v18));
                        t.e(this.a.ivSecondAvatar, "ivSecondAvatar");
                        t.e(this.a.ivSecondGender, "ivSecondGender");
                        t.e(this.a.tvSecondNick, "tvSecondNick");
                        t.e(this.a.ivSecondMedal, "ivSecondMedal");
                        t.e(this.a.dvOnLiveSecond, "dvOnLiveSecond");
                        t.e(this.a.tvSecondId, "tvSecondId");
                        t.e(this.a.ivSecondNationalFlag, "ivSecondNationalFlag");
                        Object v9 = 0.get(1);
                        this.l(this.a.ivSecondAvatar, this.a.ivSecondGender, this.a.tvSecondNick, this.a.ivSecondMedal, this.a.dtSecondDiamondCount, this.a.dvOnLiveSecond, this.a.tvSecondId, this.a.ivSecondNationalFlag, ((RankItemInfo) v9));
                        t.e(this.a.ivThreeAvatar, "ivThreeAvatar");
                        t.e(this.a.ivThreeGender, "ivThreeGender");
                        t.e(this.a.tvThreeNick, "tvThreeNick");
                        t.e(this.a.ivThreeMedal, "ivThreeMedal");
                        t.e(this.a.dvOnLiveThree, "dvOnLiveThree");
                        t.e(this.a.tvThreeId, "tvThreeId");
                        t.e(this.a.ivThreeNationalFlag, "ivThreeNationalFlag");
                        Object v0 = 0.get(2);
                        this.l(this.a.ivThreeAvatar, this.a.ivThreeGender, this.a.tvThreeNick, this.a.ivThreeMedal, this.a.dtThreeDiamondCount, this.a.dvOnLiveThree, this.a.tvThreeId, this.a.ivThreeNationalFlag, ((RankItemInfo) v0));
                    } else {
                        c.n(this.a.groupFirst);
                        c.n(this.a.groupSecond);
                        c.j(this.a.groupThree);
                        t.e(this.a.ivFirstAvatar, this.a.tvThreeId);
                        t.e(this.a.ivFirstGender, this.a.dvOnLiveThree);
                        t.e(this.a.tvFirstNick, this.a.dtThreeDiamondCount);
                        t.e(this.a.ivFirstMedal, this.a.ivThreeMedal);
                        t.e(this.a.dvOnLiveFirst, this.a.tvThreeNick);
                        t.e(this.a.tvFirstId, this.a.ivThreeGender);
                        t.e(this.a.ivFirstNationalFlag, this.a.ivThreeAvatar);
                        Object v17 = "dvOnLiveSecond".get(0);
                        this.l(this.a.ivFirstAvatar, this.a.ivFirstGender, this.a.tvFirstNick, this.a.ivFirstMedal, 0, this.a.dvOnLiveFirst, this.a.tvFirstId, this.a.ivFirstNationalFlag, ((RankItemInfo) v17));
                        t.e(this.a.ivSecondAvatar, "ivSecondAvatar");
                        t.e(this.a.ivSecondGender, 0);
                        t.e(this.a.tvSecondNick, "tvSecondNick");
                        t.e(this.a.ivSecondMedal, this.a.ivThreeNationalFlag);
                        t.e(this.a.dvOnLiveSecond, ((RankItemInfo) v0));
                        t.e(this.a.tvSecondId, "tvSecondId");
                        t.e(this.a.ivSecondNationalFlag, "ivSecondNationalFlag");
                        Object v0 = "dvOnLiveSecond".get(1);
                        this.l(this.a.ivSecondAvatar, this.a.ivSecondGender, this.a.tvSecondNick, this.a.ivSecondMedal, this.a.dtSecondDiamondCount, this.a.dvOnLiveSecond, this.a.tvSecondId, this.a.ivSecondNationalFlag, ((RankItemInfo) v0));
                        c.n(this.a.groupFirst);
                        c.j(this.a.groupSecond);
                        c.j(this.a.groupThree);
                        t.e(this.a.ivFirstAvatar, this.a.tvSecondId);
                        t.e(this.a.ivFirstGender, this.a.dvOnLiveSecond);
                        t.e(this.a.tvFirstNick, this.a.dtSecondDiamondCount);
                        t.e(this.a.ivFirstMedal, this.a.ivSecondMedal);
                        t.e(this.a.dvOnLiveFirst, this.a.tvSecondNick);
                        t.e(this.a.tvFirstId, this.a.ivSecondGender);
                        t.e(this.a.ivFirstNationalFlag, this.a.ivSecondAvatar);
                        Object v0 = ((RankItemInfo) v0).get(0);
                        this.l(this.a.ivFirstAvatar, this.a.ivFirstGender, this.a.tvFirstNick, this.a.ivFirstMedal, 0, this.a.dvOnLiveFirst, this.a.tvFirstId, this.a.ivFirstNationalFlag, ((RankItemInfo) v0));
                    }
                    if (v.a == 0) {
                        c.i(this.a.groupFirst);
                        c.i(this.a.groupSecond);
                        c.i(this.a.groupThree);
                    }
                    this.b = p1;
                    this.c = p3;
                    Context v1 = this.getContext();
                    String v3 = TimeUtils.secondToTime(this.b, this.a.ivFirstMedal);
                    new Object[][1][0] = v3;
                    String v1 = v1.getString(R.string.rank_list_item_countdown, new Object[][1]);
                    this.a.tvCountdown.setText(v1);
                }
            }
        }
    }

    // === Inner / Anonymous Class: RankListRoomView$a ===
    // Source file: SourceFile
    public final class RankListRoomView$a extends j9.c {
        final com.tongdaxing.xchat_core.bean.rank.RankItemInfo a;
        final com.kiyo.mobile.ui.home.widget.RankListRoomView b;

        RankListRoomView$a(com.tongdaxing.xchat_core.bean.rank.RankItemInfo p0, com.kiyo.mobile.ui.home.widget.RankListRoomView p1) {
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
