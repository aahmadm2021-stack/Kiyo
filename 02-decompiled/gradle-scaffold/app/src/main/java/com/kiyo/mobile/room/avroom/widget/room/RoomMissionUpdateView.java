package com.kiyo.mobile.room.avroom.widget.room;

import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.jvm.internal.t;
import w4.a;

// Source file: SourceFile
public final class RoomMissionUpdateView extends com.opensource.svgaplayer.SVGAImageView implements com.opensource.svgaplayer.b {
    private int o;
    private String p;
    private boolean q;

    public RoomMissionUpdateView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RoomMissionUpdateView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.p = "";
        this.setClearsAfterDetached(1);
        this.setClearsAfterStop(1);
        this.setCallback(this);
    }

    public RoomMissionUpdateView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final void D(com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView p0) {
        p0.F();
    }

    public static final void E(com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView p0, boolean p1) {
        p0.q = p1;
    }

    private final void F() {
        if (this.o > 0) {
            this.q = 1;
            this.setVisibility(0);
            RoomMissionUpdateView$a v1 = new RoomMissionUpdateView$a(this);
            SVGAParserManager.decodeFromAssets$default(this.p, v1, 0, 4, 0);
            this.o = (this.o + -1);
        } else {
            this.q = v1;
        }
    }

    private final String getLocalAssertSvga() {
        String v0 = a.a.a();
        boolean v0 = t.a(v0, "ar");
        if (v0 != 0) {
            return "roomLevel/star_level_up_ar.svga";
        }
        return "roomLevel/star_level_up_en.svga";
    }

    public final void G() {
        String v0 = this.getLocalAssertSvga();
        this.p = v0;
        boolean v0 = StringUtils.isEmpty(v0);
        if (v0 != 0) {
            return;
        }
        this.o = (this.o + 1);
        boolean v0 = this.n();
        if (v0 == 0) {
            if (this.q == 0) {
                this.F();
            }
        }
    }

    public void a() {
        this.B();
        this.clearAnimation();
        this.q = 0;
        if (this.o > 0) {
            boolean v0 = this.n();
            if (v0 == 0) {
                this.F();
                this.setVisibility(8);
            }
        }
    }

    public void b(int p0, double p1) {
        return;
    }

    public void c() {
        return;
    }

    protected void onDetachedFromWindow() {
        this.k();
        this.setCallback(0);
        this.setVideoItem(0);
        this.B();
        this.clearAnimation();
        this.o = 0;
        this.q = 0;
        this.onDetachedFromWindow();
    }

    public void onPause() {
        return;
    }

    // === Inner / Anonymous Class: RoomMissionUpdateView$a ===
    // Source file: SourceFile
    public final class RoomMissionUpdateView$a implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView a;

        RoomMissionUpdateView$a(com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            this.a.setVideoItem(p0);
            this.a.w();
        }

        public void onError() {
            RoomMissionUpdateView.E(this.a, 0);
            boolean v0 = this.a.n();
            if (v0 == 0) {
                RoomMissionUpdateView.D(this.a);
            }
        }

    }
}
