package com.kiyo.mobile.room.avroom.widget.enter;

import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class EnterTransitionView extends com.opensource.svgaplayer.SVGAImageView {
    public EnterTransitionView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public EnterTransitionView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.setClearsAfterDetached(1);
        this.setClearsAfterStop(1);
    }

    public EnterTransitionView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    protected void onDetachedFromWindow() {
        this.k();
        this.setVideoItem(0);
        this.B();
        this.clearAnimation();
        this.onDetachedFromWindow();
    }

    public final void setupEnterTransitionView(boolean p0) {
        if (p0 != 0) {
            this.setVisibility(0);
            EnterTransitionView$a p0 = new EnterTransitionView$a(this);
            SVGAParserManager.decodeFromAssets$default("slaveLoading/slave_enter_room_loading.svga", p0, 0, 4, 0);
        } else {
            this.setVisibility(8);
            this.k();
            this.setVideoItem(0);
            this.B();
            this.clearAnimation();
        }
    }

    // === Inner / Anonymous Class: EnterTransitionView$a ===
    // Source file: SourceFile
    public final class EnterTransitionView$a implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.enter.EnterTransitionView a;

        EnterTransitionView$a(com.kiyo.mobile.room.avroom.widget.enter.EnterTransitionView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            this.a.setVideoItem(p0);
            this.a.w();
        }

        public void onError() {
            return;
        }

    }
}
