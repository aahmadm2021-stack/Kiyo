package com.kiyo.mobile.room.avroom.widget.room;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetRoomTicketsDetailBinding;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class RoomTicketsDetailView extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.tongdaxing.erban.databinding.LayoutWidgetRoomTicketsDetailBinding a;

    public RoomTicketsDetailView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RoomTicketsDetailView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        Context p0 = this.getContext();
        LayoutInflater p0 = LayoutInflater.from(p0);
        ViewDataBinding p0 = g.h(p0, R.layout.layout_widget_room_tickets_detail, this, 1);
        t.e(p0, "inflate(...)");
        this.a = ((LayoutWidgetRoomTicketsDetailBinding) p0);
        this.setBackgroundResource(R.mipmap.ic_room_tickets_bg);
    }

    public RoomTicketsDetailView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void k(int p0, boolean p1) {
        if (this.a != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            Context v2 = this.getContext();
            Integer p0 = Integer.valueOf(p0);
            new Object[][1][0] = p0;
            String p0 = v2.getString(R.string.tickets_total, new Object[][1]);
            0.setText(p0);
        }
        if (p1 != 0) {
        } else {
        }
        this.setVisibility(8);
    }

    protected void onDetachedFromWindow() {
        this.setBackgroundResource(0);
        if (this.a != 0) {
            this.a.unbind();
        }
        this.a = 0;
        this.onDetachedFromWindow();
    }

}