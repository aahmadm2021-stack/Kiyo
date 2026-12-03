package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.tongdaxing.erban.databinding.LayoutWidgetLevelLabelsBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class LevelLabelsView extends android.widget.LinearLayout {
    private final com.tongdaxing.erban.databinding.LayoutWidgetLevelLabelsBinding a;

    public LevelLabelsView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LevelLabelsView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetLevelLabelsBinding p0 = LayoutWidgetLevelLabelsBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
        this.setOrientation(0);
    }

    public LevelLabelsView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    protected void onDetachedFromWindow() {
        f.g(this.a.ivUserLevel);
        f.g(this.a.ivExperLevel);
        f.g(this.a.ivCharmLevel);
        this.onDetachedFromWindow();
    }

    public final void setupLevelLabelsView(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            this.setVisibility(0);
            String v1 = p0.getVideoRoomExperLevelPic();
            f.c(this.a.ivUserLevel, v1);
            String v1 = p0.getExperLevelPic();
            f.c(this.a.ivExperLevel, v1);
            String p0 = p0.getCharmLevelPic();
            f.c(this.a.ivCharmLevel, p0);
        } else {
            f.d(this.a.ivExperLevel, 0, 1, 0);
            f.d(this.a.ivCharmLevel, 0, 1, 0);
            f.d(this.a.ivUserLevel, 0, 1, 0);
            this.setVisibility(8);
        }
    }

}