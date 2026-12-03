package com.github.chrisbanes.photoview;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import k4.k;

// Source file: SourceFile
public class PhotoView extends androidx.appcompat.widget.AppCompatImageView {
    private k4.k a;
    private android.widget.ImageView$ScaleType b;

    public PhotoView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1, 0);
    }

    public PhotoView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        super(p0, p1, p2);
        this.init();
    }

    private void init() {
        k v0 = new k(this);
        this.a = v0;
        this.setScaleType(ImageView$ScaleType.MATRIX);
        if (this.b != 0) {
            this.setScaleType(this.b);
            this.b = 0;
        }
    }

    public k4.k getAttacher() {
        return this.a;
    }

    public android.graphics.RectF getDisplayRect() {
        RectF v0 = this.a.B();
        return v0;
    }

    public android.graphics.Matrix getImageMatrix() {
        Matrix v0 = this.a.E();
        return v0;
    }

    public float getMaximumScale() {
        float v0 = this.a.H();
        return v0;
    }

    public float getMediumScale() {
        float v0 = this.a.I();
        return v0;
    }

    public float getMinimumScale() {
        float v0 = this.a.J();
        return v0;
    }

    public float getScale() {
        float v0 = this.a.K();
        return v0;
    }

    public android.widget.ImageView$ScaleType getScaleType() {
        ImageView$ScaleType v0 = this.a.L();
        return v0;
    }

    public void setAllowParentInterceptOnEdge(boolean p0) {
        this.a.O(p0);
    }

    protected boolean setFrame(int p0, int p1, int p2, int p3) {
        boolean p0 = this.setFrame(p0, p1, p2, p3);
        if (p0 != 0) {
            this.a.l0();
        }
        return p0;
    }

    public void setImageDrawable(android.graphics.drawable.Drawable p0) {
        this.setImageDrawable(p0);
        if (this.a != 0) {
            this.a.l0();
        }
    }

    public void setImageResource(int p0) {
        this.setImageResource(p0);
        if (this.a != 0) {
            this.a.l0();
        }
    }

    public void setImageURI(android.net.Uri p0) {
        this.setImageURI(p0);
        if (this.a != 0) {
            this.a.l0();
        }
    }

    public void setMaximumScale(float p0) {
        this.a.Q(p0);
    }

    public void setMediumScale(float p0) {
        this.a.R(p0);
    }

    public void setMinimumScale(float p0) {
        this.a.S(p0);
    }

    public void setOnClickListener(android.view.View$OnClickListener p0) {
        this.a.T(p0);
    }

    public void setOnDoubleTapListener(android.view.GestureDetector$OnDoubleTapListener p0) {
        this.a.U(p0);
    }

    public void setOnLongClickListener(android.view.View$OnLongClickListener p0) {
        this.a.V(p0);
    }

    public void setOnMatrixChangeListener(k4.d p0) {
        this.a.W(p0);
    }

    public void setOnOutsidePhotoTapListener(k4.e p0) {
        this.a.X(p0);
    }

    public void setOnPhotoTapListener(k4.f p0) {
        this.a.Y(p0);
    }

    public void setOnScaleChangeListener(k4.g p0) {
        this.a.Z(p0);
    }

    public void setOnSingleFlingListener(k4.h p0) {
        this.a.a0(p0);
    }

    public void setOnViewDragListener(k4.i p0) {
        this.a.b0(p0);
    }

    public void setOnViewTapListener(k4.j p0) {
        this.a.c0(p0);
    }

    public void setRotationBy(float p0) {
        this.a.d0(p0);
    }

    public void setRotationTo(float p0) {
        this.a.e0(p0);
    }

    public void setScale(float p0) {
        this.a.f0(p0);
    }

    public void setScaleType(android.widget.ImageView$ScaleType p0) {
        if (this.a == 0) {
            this.b = p0;
        } else {
            this.a.i0(p0);
        }
    }

    public void setZoomTransitionDuration(int p0) {
        this.a.j0(p0);
    }

    public void setZoomable(boolean p0) {
        this.a.k0(p0);
    }

}