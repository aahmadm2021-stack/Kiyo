package com.kiyo.mobile.room.avroom.widget.seat;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.kiyo.mobile.R;
import kotlin.jvm.internal.t;
import v6.a;

// Source file: SourceFile
public final class SeatsView extends android.widget.RadioGroup {
    private int a;
    private android.widget.RadioButton b;

    public SeatsView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        this.a = 4;
        this.setVisibility(4);
        this.setGravity(16);
        this.setOrientation(0);
        LayoutInflater p0 = LayoutInflater.from(p0);
        p0.inflate(R.layout.layout_widget_seats, this, 1);
        View p0 = this.findViewById(R.id.rb_four);
        this.b = ((RadioButton) p0);
        a p0 = new a(this);
        this.setOnCheckedChangeListener(p0);
    }

    public static void a(com.kiyo.mobile.room.avroom.widget.seat.SeatsView p0, android.widget.RadioGroup p1, int p2) {
        SeatsView.b(p0, p1, p2);
    }

    private static final void b(com.kiyo.mobile.room.avroom.widget.seat.SeatsView p0, android.widget.RadioGroup p1, int p2) {
        t.f(p0, "this$0");
        switch (p2) {
            case 2131297668: /* branch -> @0x12 */ break;
            case 2131297669: /* branch -> @0xd */ break;
            case 2131297670: /* branch -> @0x8 */ break;
            case 2131297671: /* branch -> @0x9 */ break;
        }
        p0.a = 6;
        p0.a = 9;
        p0.a = 4;
        return;
    }

    public final void c(int p0) {
        if (p0 == 1) {
        } else {
        }
        this.setVisibility(4);
        if (p0 == 1) {
            if (this.b == 0) {
            } else {
                this.b.setChecked(1);
            }
        }
    }

    public final int getMultiSeatsCount() {
        return this.a;
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        this.setBackgroundResource(0);
    }

}