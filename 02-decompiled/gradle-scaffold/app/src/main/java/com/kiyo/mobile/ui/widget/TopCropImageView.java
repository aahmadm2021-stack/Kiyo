package com.kiyo.mobile.ui.widget;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class TopCropImageView extends androidx.appcompat.widget.AppCompatImageView {
    private android.graphics.Matrix a;
    private boolean b;

    public TopCropImageView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        this.b = 0;
        Matrix p0 = new Matrix();
        this.a = p0;
    }

    private final void a(int p0, int p1) {
        if (this.b == 0) {
            return;
        }
        Drawable v0 = this.getDrawable();
        if (v0 == 0) {
            return;
        }
        int v2 = v0.getIntrinsicWidth();
        int v0 = v0.getIntrinsicHeight();
        float p1 = Math.max((((float) p1) / ((float) v0)), (((float) p0) / ((float) v2)));
        this.a.setTranslate((((float) (-v2)) / 1073741824), 0);
        this.a.postScale(p1, p1, 0, 0);
        this.a.postTranslate((((float) p0) / 1073741824), 0);
        this.setImageMatrix(this.a);
    }

    protected boolean setFrame(int p0, int p1, int p2, int p3) {
        boolean v0 = this.setFrame(p0, p1, p2, p3);
        if (v0 != 0) {
            this.b = 1;
            this.a((p2 - p0), (p3 - p1));
        }
        return v0;
    }

    public void setImageDrawable(android.graphics.drawable.Drawable p0) {
        this.setImageDrawable(p0);
        int p0 = this.getWidth();
        int v0 = this.getHeight();
        this.a(p0, v0);
    }

    public void setImageResource(int p0) {
        this.setImageResource(p0);
        int p0 = this.getWidth();
        int v0 = this.getHeight();
        this.a(p0, v0);
    }

    public void setImageURI(android.net.Uri p0) {
        this.setImageURI(p0);
        int p0 = this.getWidth();
        int v0 = this.getHeight();
        this.a(p0, v0);
    }

}