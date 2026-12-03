package com.kiyo.mobile.room.avroom.widget.micro;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetRoomGameMicroBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import h9.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class GameRoomMicroView extends com.kiyo.mobile.room.avroom.widget.micro.m {
    private final com.tongdaxing.erban.databinding.LayoutWidgetRoomGameMicroBinding d;

    public GameRoomMicroView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GameRoomMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetRoomGameMicroBinding p0 = LayoutWidgetRoomGameMicroBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.d = p0;
    }

    public GameRoomMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void d(boolean p0) {
        c.o(this.d.viewFlipper, p0);
    }

    public void c() {
        this.d.viewFlipper.clearAnimation();
        this.d.viewFlipper.removeAllViews();
    }

    // Signature: (Ljava/util/List<Ljava/lang/String;>;)V
    public final void setupGameRoomMicroView(java.util.List p0) {
        if (p0 != 0) {
            boolean v2 = ((Collection) p0).isEmpty();
            if ((v2 ^ 1) != 0) {
                Context v2 = this.getContext();
                boolean v2 = UIUtils.checkContextUsable(v2);
                if (v2 != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    this.d(1);
                    Iterator v0 = 0.iterator();
                    boolean v2 = v0.hasNext();
                    if (v2 != 0) {
                        Object v2 = v0.next();
                        Context v4 = this.getContext();
                        LayoutInflater v4 = LayoutInflater.from(v4);
                        View v4 = v4.inflate(R.layout.layout_widget_room_game_background, this, 0);
                        View v5 = v4.findViewById(R.id.iv_avatar_background);
                        h.n(((AppCompatImageView) v5), ((String) v2));
                        this.d.viewFlipper.addView(v4);
                        // loop back -> :goto_29
                    }
                    int p0 = 0.size();
                    if (p0 > 1) {
                        this.d.viewFlipper.startFlipping();
                    } else {
                        this.d.viewFlipper.stopFlipping();
                    }
                }
                if (v.a == 0) {
                    this.d.viewFlipper.clearAnimation();
                    this.d.viewFlipper.stopFlipping();
                    this.d(0);
                }
            }
        }
    }

}