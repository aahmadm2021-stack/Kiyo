package com.kiyo.mobile.room.avroom.widget.pk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
@SuppressLint({"ClickableViewAccessibility"})
public final class PkProgressView extends android.widget.FrameLayout {
    private androidx.appcompat.widget.AppCompatSeekBar a;
    private androidx.appcompat.widget.AppCompatTextView b;
    private androidx.appcompat.widget.AppCompatTextView c;

    public PkProgressView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkProgressView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        p1.inflate(R.layout.layout_widget_video_pk_progress, this, 1);
        View p1 = this.findViewById(R.id.seekBar);
        n p2 = new n();
        ((AppCompatSeekBar) p1).setOnTouchListener(p2);
        ((AppCompatSeekBar) p1).setProgress(50);
        this.a = ((AppCompatSeekBar) p1);
        View p1 = this.findViewById(R.id.tv_owner_value);
        String v1 = p0.getString(R.string.pk_progress_owner_tip);
        t.e(v1, "getString(...)");
        Double v4 = Double.valueOf(0, v5);
        new Object[][1][0] = v4;
        Object[] v3 = Arrays.copyOf(new Object[][1], 1);
        String v1 = String.format(Locale.US, v1, v3);
        t.e(v1, "format(locale, format, *args)");
        ((AppCompatTextView) p1).setText(v1);
        this.b = ((AppCompatTextView) p1);
        View p1 = this.findViewById(R.id.tv_guest_value);
        String p0 = p0.getString(R.string.pk_progress_guest_tip);
        t.e(p0, "getString(...)");
        new Object[][1][0] = v4;
        Object[] v0 = Arrays.copyOf(new Object[][1], 1);
        String p0 = String.format(Locale.US, p0, v0);
        t.e(p0, "format(locale, format, *args)");
        ((AppCompatTextView) p1).setText(p0);
        this.c = ((AppCompatTextView) p1);
    }

    public PkProgressView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static boolean a(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = PkProgressView.b(p0, p1);
        return p0;
    }

    private static final boolean b(android.view.View p0, android.view.MotionEvent p1) {
        return 1;
    }

    public static void d(com.kiyo.mobile.room.avroom.widget.pk.PkProgressView p0, boolean p1, com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p2, int p3, Object p4) {
        if ((p3 & 2) != 0) {
        }
        p0.c(p1, 0);
    }

    public final void c(boolean p0, com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p1) {
        Double v6 = Double.valueOf(0, v5);
        if (p0 != 0) {
            this.setVisibility(0);
            if (this.a == 0) {
            } else {
                if (p1 != 0) {
                    int v2 = p1.conversionPercentage();
                }
                this.a.setProgress(v2);
            }
            if (this.b == 0) {
            } else {
                Context v6 = this.getContext();
                String v1 = v6.getString(R.string.pk_progress_owner_tip);
                t.e(v1, "getString(...)");
                if (p1 != 0) {
                    double v10 = p1.getDiamondNum();
                } else {
                }
                Double v10 = Double.valueOf(0, v11);
                new Object[][1][0] = v10;
                Object[] v6 = Arrays.copyOf(new Object[][1], 1);
                String v1 = String.format(Locale.US, v1, v6);
                t.e(v1, "format(locale, format, *args)");
                this.b.setText(v1);
            }
            if (this.c == 0) {
            } else {
                Context v2 = this.getContext();
                String v0 = v2.getString(R.string.pk_progress_guest_tip);
                t.e(v0, "getString(...)");
                if (p1 != 0) {
                    double v4 = p1.getOtherDiamondNum();
                }
                Double p1 = Double.valueOf(v4, v5);
                new Object[][1][0] = p1;
                Object[] p1 = Arrays.copyOf(new Object[][1], 1);
                String p1 = String.format(Locale.US, v0, p1);
                t.e(p1, "format(locale, format, *args)");
                this.c.setText(p1);
                if (this.a == 0) {
                } else {
                    this.a.setProgress(new Object[][1]);
                }
                this.setVisibility(8);
                if (this.b == 0) {
                } else {
                    Context v2 = this.getContext();
                    String v1 = v2.getString(Locale.US);
                    t.e(v1, "getString(...)");
                    new Object[][1][0] = v6;
                    Object[] v2 = Arrays.copyOf(new Object[][1], 1);
                    String p1 = String.format(Locale.US, v1, v2);
                    t.e(p1, "format(locale, format, *args)");
                    this.b.setText(p1);
                }
                if (this.c == 0) {
                } else {
                    Context v1 = this.getContext();
                    String v0 = v1.getString(v0);
                    t.e(v0, "getString(...)");
                    new Object[][1][0] = v6;
                    Object[] v1 = Arrays.copyOf(new Object[][1], 1);
                    String p1 = String.format(Locale.US, v0, v1);
                    t.e(p1, "format(locale, format, *args)");
                    this.c.setText(p1);
                }
            }
        }
    }

}