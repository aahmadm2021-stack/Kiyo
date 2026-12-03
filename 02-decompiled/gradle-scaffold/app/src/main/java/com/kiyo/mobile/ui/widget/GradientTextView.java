package com.kiyo.mobile.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import c9.a;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class GradientTextView extends androidx.appcompat.widget.AppCompatTextView {
    private int a;
    private int b;
    private int c;
    private android.graphics.LinearGradient d;

    public GradientTextView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        this.a = -16777216;
        this.b = -16777216;
        if (p1 != 0) {
            TypedArray p0 = p0.obtainStyledAttributes(p1, a.A0);
            t.e(p0, "obtainStyledAttributes(...)");
            int p1 = p0.getColor(2, -16777216);
            this.a = p1;
            int v0 = p0.getColor(0, 0);
            this.b = v0;
            int p1 = p0.getInt(1, 0);
            this.c = p1;
            p0.recycle();
        }
    }

    public final android.graphics.LinearGradient getLinearGradient() {
        if (this.c != 0) {
            if (this.c != 45) {
                if (this.c != 90) {
                    if (this.c != 135) {
                        if (this.c != 180) {
                            if (this.c != 225) {
                                if (this.c != 270) {
                                if (this.c != 315) {
                                int v2 = this.getWidth();
                                new LinearGradient().<init>(0, 0, ((float) v2), 0, this.a, this.b, Shader$TileMode.CLAMP);
                                } else {
                                int v2 = this.getWidth();
                                int v2 = this.getHeight();
                                new LinearGradient().<init>(0, 0, ((float) v2), ((float) v2), this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getHeight();
                                new LinearGradient().<init>(0, 0, 0, ((float) v2), this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getWidth();
                                int v2 = this.getHeight();
                                new LinearGradient().<init>(((float) v2), 0, 0, ((float) v2), this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getWidth();
                                new LinearGradient().<init>(((float) v2), 0, 0, 0, this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getWidth();
                                int v2 = this.getHeight();
                                new LinearGradient().<init>(((float) v2), ((float) v2), 0, 0, this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getHeight();
                                new LinearGradient().<init>(0, ((float) v2), 0, 0, this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getHeight();
                                int v2 = this.getWidth();
                                new LinearGradient().<init>(0, ((float) v2), ((float) v2), 0, this.a, this.b, Shader$TileMode.CLAMP);
                                int v2 = this.getWidth();
                                new LinearGradient().<init>(0, 0, ((float) v2), 0, this.a, this.b, Shader$TileMode.CLAMP);
                                }
                                return new LinearGradient();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void h(int p0, int p1) {
        this.a = p0;
        this.b = p1;
        LinearGradient p0 = this.getLinearGradient();
        this.d = p0;
        this.invalidate();
    }

    protected void onDraw(android.graphics.Canvas p0) {
        if (this.d == 0) {
            LinearGradient v0 = this.getLinearGradient();
            this.d = v0;
        }
        TextPaint v0 = this.getPaint();
        v0.setShader(this.d);
        this.onDraw(p0);
    }

}