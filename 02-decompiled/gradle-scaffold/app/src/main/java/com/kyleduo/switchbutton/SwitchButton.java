package com.kyleduo.switchbutton;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.a;

// Source file: SourceFile
public class SwitchButton extends android.widget.CompoundButton {
    private static int[] k0;
    private static int[] l0;
    private android.graphics.RectF A;
    private android.graphics.Paint B;
    private boolean C;
    private boolean D;
    private boolean E;
    private android.animation.ObjectAnimator F;
    private float G;
    private android.graphics.RectF H;
    private float I;
    private float J;
    private float K;
    private int L;
    private int M;
    private android.graphics.Paint N;
    private CharSequence O;
    private CharSequence P;
    private android.text.TextPaint Q;
    private android.text.Layout R;
    private android.text.Layout S;
    private float T;
    private float U;
    private int V;
    private int W;
    private android.graphics.drawable.Drawable a;
    private android.graphics.drawable.Drawable b;
    private android.content.res.ColorStateList c;
    private android.content.res.ColorStateList d;
    private float e;
    private float f;
    private int f0;
    private android.graphics.RectF g;
    private boolean g0;
    private float h;
    private boolean h0;
    private long i;
    private boolean i0;
    private boolean j;
    private android.widget.CompoundButton$OnCheckedChangeListener j0;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private android.graphics.drawable.Drawable u;
    private android.graphics.drawable.Drawable v;
    private android.graphics.RectF w;
    private android.graphics.RectF x;
    private android.graphics.RectF y;
    private android.graphics.RectF z;

    static {
        int[] v0 = new int[]{16842912, 16842910, 16842919};
        SwitchButton.k0 = v0;
        int[] v0 = new int[]{-16842912, 16842910, 16842919};
        SwitchButton.l0 = v0;
    }

    public SwitchButton(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
        this.E = 0;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        this.d(p1);
    }

    private void b() {
        ViewParent v0 = this.getParent();
        if (v0 != 0) {
            v0.requestDisallowInterceptTouchEvent(1);
        }
        this.i0 = 1;
    }

    private int c(double p0) {
        double p0 = Math.ceil(p0, p1);
        return ((int) p0);
    }

    private void d(android.util.AttributeSet p0) {
        Context v2 = this.getContext();
        ViewConfiguration v2 = ViewConfiguration.get(v2);
        int v2 = v2.getScaledTouchSlop();
        this.L = v2;
        int v2 = ViewConfiguration.getPressedStateDuration();
        int v3 = ViewConfiguration.getTapTimeout();
        this.M = (v2 + v3);
        Paint v2 = new Paint(1);
        this.B = v2;
        Paint v2 = new Paint(1);
        this.N = v2;
        v2.setStyle(Paint$Style.STROKE);
        Resources v4 = this.getResources();
        DisplayMetrics v4 = v4.getDisplayMetrics();
        this.N.setStrokeWidth(v4.density);
        TextPaint v2 = this.getPaint();
        this.Q = v2;
        RectF v2 = new RectF();
        this.w = v2;
        RectF v2 = new RectF();
        this.x = v2;
        RectF v2 = new RectF();
        this.y = v2;
        RectF v2 = new RectF();
        this.g = v2;
        RectF v2 = new RectF();
        this.z = v2;
        RectF v2 = new RectF();
        this.A = v2;
        // array init new float[][2] = { 0, 0 };
        ObjectAnimator v2 = ObjectAnimator.ofFloat(this, "progress", new float[][2]);
        ObjectAnimator v2 = v2.setDuration(250, v5);
        this.F = v2;
        AccelerateDecelerateInterpolator v4 = new AccelerateDecelerateInterpolator();
        v2.setInterpolator(v4);
        RectF v2 = new RectF();
        this.H = v2;
        Resources v2 = this.getResources();
        DisplayMetrics v2 = v2.getDisplayMetrics();
        if (p0 == 0) {
        } else {
            Context v5 = this.getContext();
            TypedArray v5 = v5.obtainStyledAttributes(p0, c.u);
        }
        if (v5 != 0) {
            Drawable v11 = v5.getDrawable(c.G);
            ColorStateList v12 = v5.getColorStateList(c.F);
            float v2 = v5.getDimension(c.I, (v2.density * 1073741824));
            float v13 = v5.getDimension(c.K, v2);
            float v14 = v5.getDimension(c.L, v2);
            float v15 = v5.getDimension(c.M, v2);
            float v2 = v5.getDimension(c.J, v2);
            float v4 = v5.getDimension(c.P, 0);
            float v10 = v5.getDimension(c.H, 0);
            float v6 = v5.getDimension(c.N, -1082130432);
            float v7 = v5.getDimension(c.y, -1082130432);
            Drawable v3 = v5.getDrawable(c.x);
            ColorStateList v9 = v5.getColorStateList(c.w);
            float v8 = v5.getFloat(c.O, 1072064102);
            int v2 = v5.getInteger(c.v, 250);
            boolean v3 = v5.getBoolean(c.z, 1);
            int v2 = v5.getColor(c.Q, 0);
            String v3 = v5.getString(c.D);
            String v2 = v5.getString(c.C);
            int v2 = v5.getDimensionPixelSize(c.E, 0);
            int v2 = v5.getDimensionPixelSize(c.B, 0);
            int v2 = v5.getDimensionPixelSize(c.A, 0);
            v5.recycle();
        } else {
        }
        if (p0 == 0) {
        } else {
            Context v3 = this.getContext();
            int[] v14 = new int[]{16842970, 16842981};
            TypedArray v1 = v3.obtainStyledAttributes(0, v14);
        }
        if (v1 != 0) {
            boolean v15 = v1.getBoolean(0, 1);
            boolean v3 = v1.getBoolean(1, v15);
            this.setFocusable(v15);
            this.setClickable(v3);
            v1.recycle();
        } else {
            this.setFocusable(1);
            this.setClickable(1);
        }
        this.O = 0;
        this.P = 0;
        this.V = 0;
        this.W = 0;
        this.f0 = 0;
        this.a = 0;
        this.d = 0;
        if (0 != 0) {
        } else {
        }
        this.C = 0;
        this.k = 0;
        if (0 == 0) {
            TypedValue v1 = new TypedValue();
            Context v2 = this.getContext();
            Resources$Theme v2 = v2.getTheme();
            boolean v2 = v2.resolveAttribute(b.a, v1, 1);
            if (v2 != 0) {
                this.k = v1.data;
            } else {
                this.k = 3309506;
            }
            if (this.C == 0) {
                if (this.d == 0) {
                    ColorStateList v1 = a.b(this.k);
                    this.d = v1;
                    int v1 = v1.getDefaultColor();
                    this.p = v1;
                }
            }
            int v1 = this.c(((double) 0), v2);
            this.l = v1;
            int v1 = this.c(((double) 0), v2);
            this.m = v1;
            this.b = 0;
            this.c = 0;
            if (0 != 0) {
            } else {
            }
            this.D = 0;
            if (0 == 0) {
                if (0 == 0) {
                    ColorStateList v1 = a.a(this.k);
                    this.c = v1;
                    int v1 = v1.getDefaultColor();
                    this.q = v1;
                    int v1 = this.c.getColorForState(SwitchButton.k0, v1);
                    this.r = v1;
                }
            }
            this.g.set(0, 0, 0, 0);
            float v1 = this.g.width();
            if (Double.compare(v1, 0) >= 0) {
                float v14 = Math.max(v2, 1065353216);
            } else {
            }
            this.h = v2;
            this.e = v2;
            this.f = v2;
            this.i = ((long) 250);
            this.j = 1;
            this.F.setDuration(((long) 250), 0);
            boolean v1 = this.isChecked();
            if (v1 != 0) {
                this.setProgress(1065353216);
            }
            return;
        }
    }

    private android.text.Layout e(CharSequence p0) {
        float v0 = Layout.getDesiredWidth(p0, this.Q);
        double v0 = Math.ceil(((double) v0), v1);
        new StaticLayout().<init>(p0, this.Q, ((int) v0), Layout$Alignment.ALIGN_CENTER, 1065353216, 0, 0);
        return new StaticLayout();
    }

    private int f(int p0) {
        int v0 = View$MeasureSpec.getSize(p0);
        int p0 = View$MeasureSpec.getMode(p0);
        if (this.m == 0) {
            if (this.C != 0) {
                int v1 = this.a.getIntrinsicHeight();
                this.m = v1;
            }
        }
        if (p0 == 1073741824) {
            if (this.m != 0) {
                int p0 = this.c(((double) ((((float) this.m) + this.g.top) + this.g.bottom)), this.g.top);
                this.o = p0;
                float p0 = Math.max(((float) p0), this.U);
                int p0 = this.c(((double) p0), this.g.top);
                this.o = p0;
                int v3 = this.getPaddingTop();
                int v3 = this.getPaddingBottom();
                float v3 = Math.min(0, this.g.top);
                float v3 = Math.min(0, this.g.bottom);
                if (Double.compare(((((float) ((p0 + v3) + v3)) - v3) - v3), ((float) v0)) > 0) {
                    this.m = 0;
                }
            }
            if (this.m == 0) {
                int p0 = this.getPaddingTop();
                int v3 = this.getPaddingBottom();
                float v3 = Math.min(0, this.g.top);
                float v1 = Math.min(0, this.g.bottom);
                int p0 = this.c(((double) ((((float) ((v0 - p0) - v3)) + v3) + v1)), this.g.top);
                this.o = p0;
                if (p0 < 0) {
                    this.o = 0;
                    this.m = 0;
                    return v0;
                }
                int p0 = this.c(((double) ((((float) p0) - this.g.top) - this.g.bottom)), this.g.top);
                this.m = p0;
            }
            if (this.m < 0) {
                this.o = 0;
                this.m = 0;
                return v0;
                if (this.m == 0) {
                    Resources p0 = this.getResources();
                    DisplayMetrics p0 = p0.getDisplayMetrics();
                    int p0 = this.c(((double) (p0.density * 1101004800)), this.g.top);
                    this.m = p0;
                }
                int p0 = this.c(((double) ((((float) this.m) + this.g.top) + this.g.bottom)), this.g.top);
                this.o = p0;
                if (p0 < 0) {
                    this.o = 0;
                    this.m = 0;
                    return v0;
                }
                int p0 = this.c(((double) (this.U - ((float) p0))), this.g.bottom);
                if (p0 > 0) {
                    this.o = (this.o + p0);
                    this.m = (this.m + p0);
                }
                int p0 = Math.max(this.m, this.o);
                int v0 = this.getPaddingTop();
                int v1 = this.getPaddingBottom();
                int p0 = Math.max(p0, ((v0 + p0) + v1));
                int v0 = this.getSuggestedMinimumHeight();
                int v0 = Math.max(p0, v0);
            }
            return v0;
        }
    }

    private int g(int p0) {
        int v0 = View$MeasureSpec.getSize(p0);
        int p0 = View$MeasureSpec.getMode(p0);
        if (this.l == 0) {
            if (this.C != 0) {
                int v1 = this.a.getIntrinsicWidth();
                this.l = v1;
            }
        }
        int v1 = this.c(((double) this.T), v2);
        if (Double.compare(this.h, 0) == 0) {
            this.h = 1072064102;
        }
        if (p0 == 1073741824) {
            int p0 = this.getPaddingLeft();
            int v2 = this.getPaddingRight();
            if (this.l != 0) {
                int v2 = this.c(((double) (((float) this.l) * this.h)), v7);
                float v7 = Math.max(this.g.left, this.g.right);
                int v7 = this.c(((double) v7), this.g.left);
                int v6 = Math.max(((this.W + v1) - ((v2 - this.l) + v7)), 0);
                int v6 = this.c(((double) (((this.g.left + ((float) v2)) + this.g.right) + ((float) v6))), (((this.g.left + ((float) v2)) + this.g.right) + ((float) v6)));
                this.n = v6;
                if (v6 < 0) {
                    this.l = 0;
                }
                float v6 = Math.max(this.g.left, 0);
                float v6 = Math.max(this.g.right, 0);
                int v4 = Math.max(((this.W + v1) - ((v2 - this.l) + v7)), 0);
                if (Double.compare((((((float) v2) + v6) + v6) + ((float) v4)), ((float) ((v0 - p0) - v2))) > 0) {
                    this.l = 0;
                }
            }
            if (this.l == 0) {
                int p0 = this.getPaddingLeft();
                int v2 = this.getPaddingRight();
                float v2 = Math.max(this.g.left, 0);
                float v2 = Math.max(this.g.right, 0);
                int p0 = this.c(((double) ((((float) ((v0 - p0) - v2)) - v2) - v2)), 0);
                if (p0 < 0) {
                    this.l = 0;
                    this.n = 0;
                    return v0;
                }
                int v3 = this.c(((double) (((float) p0) / this.h)), ((float) v4));
                this.l = v3;
                int v2 = this.c(((double) ((((float) p0) + this.g.left) + this.g.right)), this.g.right);
                this.n = v2;
                if (v2 < 0) {
                    this.l = 0;
                    this.n = 0;
                    return v0;
                }
                float v2 = Math.max(this.g.left, this.g.right);
                int v2 = this.c(((double) v2), this.g.left);
                if (((v1 + this.W) - ((p0 - this.l) + v2)) > 0) {
                    this.l = (this.l - ((v1 + this.W) - ((p0 - this.l) + v2)));
                }
                if (this.l < 0) {
                    this.l = 0;
                    this.n = 0;
                    return v0;
                    if (this.l == 0) {
                        Resources p0 = this.getResources();
                        DisplayMetrics p0 = p0.getDisplayMetrics();
                        int p0 = this.c(((double) (p0.density * 1101004800)), (((this.g.left + ((float) v2)) + this.g.right) + ((float) v6)));
                        this.l = p0;
                    }
                    if (Double.compare(this.h, this.g.left) == 0) {
                        this.h = this.g.left;
                    }
                    int p0 = this.c(((double) (((float) this.l) * this.h)), (((this.g.left + ((float) v2)) + this.g.right) + ((float) v6)));
                    float v4 = Math.max(this.g.left, this.g.right);
                    int v1 = this.c(((double) (((float) (((v1 + this.W) - ((p0 - this.l) + v2)) + this.W)) - ((((float) (p0 - this.l)) + v4) + ((float) this.V)))), ((((float) (p0 - this.l)) + v4) + ((float) this.V)));
                    int v2 = Math.max(0, v1);
                    int v2 = this.c(((double) (((this.g.left + ((float) p0)) + this.g.right) + ((float) v2))), (((this.g.left + ((float) v2)) + this.g.right) + ((float) v6)));
                    this.n = v2;
                    if (v2 < 0) {
                        this.l = 0;
                        this.n = 0;
                        return v0;
                    }
                    float v0 = Math.max(this.g.left, this.g.left);
                    float v0 = Math.max(this.g.left, this.g.right);
                    int v0 = Math.max(0, v1);
                    int p0 = this.c(((double) (((((float) p0) + v0) + v0) + ((float) v0))), v1);
                    int v0 = this.getPaddingLeft();
                    int v1 = this.getPaddingRight();
                    int v0 = Math.max(p0, ((v0 + p0) + v1));
                }
            }
            return v0;
        }
    }

    private float getProgress() {
        return this.G;
    }

    private boolean getStatusBasedOnPos() {
        float v0 = this.getProgress();
        if (Double.compare(v0, 1056964608) > 0) {
        } else {
        }
        return 0;
    }

    private void j() {
        if (this.l != 0) {
            if (this.m != 0) {
                if (this.n != 0) {
                    if (this.o == 0) {
                    } else {
                        if (Double.compare(this.e, -1082130432) == 0) {
                            int v0 = Math.min(this.l, this.m);
                            this.e = ((float) (v0 / 2));
                        }
                        if (Double.compare(this.f, -1082130432) == 0) {
                            int v0 = Math.min(this.n, this.o);
                            this.f = ((float) (v0 / 2));
                        }
                        int v0 = this.getMeasuredWidth();
                        int v1 = this.getPaddingLeft();
                        int v1 = this.getPaddingRight();
                        int v1 = this.getMeasuredHeight();
                        int v2 = this.getPaddingTop();
                        int v2 = this.getPaddingBottom();
                        float v3 = Math.min(0, this.g.left);
                        float v3 = Math.min(0, this.g.right);
                        int v2 = this.c(((double) ((((float) this.n) - v3) - v3)), v3);
                        float v5 = Math.min(0, this.g.top);
                        float v5 = Math.min(0, this.g.bottom);
                        int v3 = this.c(((double) ((((float) this.o) - v5) - v5)), v6);
                        if (((v1 - v2) - v2) <= v3) {
                            int v1 = this.getPaddingTop();
                            float v3 = Math.max(0, this.g.top);
                        } else {
                            int v6 = this.getPaddingTop();
                            float v7 = Math.max(0, this.g.top);
                        }
                        if (((v0 - v1) - v1) <= this.n) {
                            int v0 = this.getPaddingLeft();
                            float v2 = Math.max(0, this.g.left);
                        } else {
                            int v3 = this.getPaddingLeft();
                            float v6 = Math.max(0, this.g.left);
                        }
                        this.w.set((((float) ((((((float) v0) + v2) - v2) + 1) / 2)) + (((float) v3) + v6)), (((float) ((((((float) v1) + v3) - v3) + 1) / 2)) + (((float) v6) + v7)), (((float) this.l) + (((float) ((((((float) v0) + v2) - v2) + 1) / 2)) + (((float) v3) + v6))), (((float) this.m) + (((float) ((((((float) v1) + v3) - v3) + 1) / 2)) + (((float) v6) + v7))));
                        this.x.set((this.w.left - this.g.left), (this.w.top - this.g.top), (((float) this.n) + (this.w.left - this.g.left)), ((this.w.top - this.g.top) + ((float) this.o)));
                        float v1 = this.w.width();
                        this.y.set(this.w.left, 0, ((this.x.right - this.g.right) - v1), 0);
                        float v0 = this.x.width();
                        float v1 = this.x.height();
                        float v0 = Math.min(v0, v1);
                        float v0 = Math.min((v0 / 1073741824), this.f);
                        this.f = v0;
                        if (this.b != 0) {
                            int v2 = this.c(((double) this.x.right), (((float) this.n) + (this.w.left - this.g.left)));
                            int v6 = this.c(((double) this.x.bottom), (((float) this.n) + (this.w.left - this.g.left)));
                            this.b.setBounds(((int) this.x.left), ((int) this.x.top), v2, v6);
                        }
                        if (this.R != 0) {
                            float v0 = this.x.width();
                            int v3 = this.R.getWidth();
                            float v0 = this.x.height();
                            int v4 = this.R.getHeight();
                            int v4 = this.R.getWidth();
                            int v6 = this.R.getHeight();
                            this.z.set(((this.x.left + (((((v0 + ((float) this.V)) - ((float) this.l)) - this.g.right) - ((float) v3)) / 1073741824)) - ((float) this.f0)), (this.x.top + ((v0 - ((float) v4)) / 1073741824)), (((float) v4) + ((this.x.left + (((((v0 + ((float) this.V)) - ((float) this.l)) - this.g.right) - ((float) v3)) / 1073741824)) - ((float) this.f0))), (((float) v6) + (this.x.top + ((v0 - ((float) v4)) / 1073741824))));
                        }
                        if (this.S != 0) {
                            float v0 = this.x.width();
                            int v3 = this.S.getWidth();
                            int v0 = this.S.getWidth();
                            float v0 = this.x.height();
                            int v4 = this.S.getHeight();
                            int v1 = this.S.getWidth();
                            int v4 = this.S.getHeight();
                            this.A.set((((this.x.right - (((((v0 + ((float) this.V)) - ((float) this.l)) - this.g.left) - ((float) v3)) / 1073741824)) - ((float) v0)) + ((float) this.f0)), (this.x.top + ((v0 - ((float) v4)) / 1073741824)), (((float) v1) + (((this.x.right - (((((v0 + ((float) this.V)) - ((float) this.l)) - this.g.left) - ((float) v3)) / 1073741824)) - ((float) v0)) + ((float) this.f0))), (((float) v4) + (this.x.top + ((v0 - ((float) v4)) / 1073741824))));
                        }
                        this.h0 = 1;
                    }
                }
            }
        }
    }

    private void setDrawableState(android.graphics.drawable.Drawable p0) {
        if (p0 != 0) {
            int[] v0 = this.getDrawableState();
            p0.setState(v0);
            this.invalidate();
        }
    }

    private void setProgress(float p0) {
        if (Double.compare(p0, 1065353216) > 0) {
        } else {
            if (Double.compare(1065353216, 0) < 0) {
                // loop back -> :goto_6
            }
        }
        this.G = 1065353216;
        this.invalidate();
    }

    protected void a(boolean p0) {
        if (this.F == 0) {
            return;
        }
        boolean v0 = this.F.isRunning();
        if (v0 != 0) {
            this.F.cancel();
        }
        this.F.setDuration(this.i, v2);
        if (p0 != 0) {
            new float[][2][0] = this.G;
            new float[][2][1] = 1065353216;
            this.F.setFloatValues(new float[][2]);
        } else {
            new float[][new float[][2]][1065353216] = this.G;
            new float[][new float[][2]][1] = 0;
            this.F.setFloatValues(new float[][new float[][2]]);
        }
        this.F.start();
    }

    protected void drawableStateChanged() {
        this.drawableStateChanged();
        if (this.C == 0) {
            if (this.d != 0) {
                int[] v1 = this.getDrawableState();
                int v0 = this.d.getColorForState(v1, this.p);
                this.p = v0;
            } else {
                this.setDrawableState(this.a);
            }
            boolean v0 = this.isChecked();
            if (v0 != 0) {
            } else {
            }
            ColorStateList v1 = this.getTextColors();
            if (v1 != 0) {
                int v2 = v1.getDefaultColor();
                int v3 = v1.getColorForState(SwitchButton.k0, v2);
                this.s = v3;
                int v1 = v1.getColorForState(SwitchButton.l0, v2);
                this.t = v1;
            }
            if (this.D == 0) {
                if (this.c != 0) {
                    int[] v2 = this.getDrawableState();
                    int v1 = this.c.getColorForState(v2, this.q);
                    this.q = v1;
                    int v0 = this.c.getColorForState(SwitchButton.k0, v1);
                    this.r = v0;
                } else {
                    if ((this.b instanceof StateListDrawable) != 0) {
                        if (this.j != 0) {
                            this.b.setState(v0);
                            Drawable v0 = this.b.getCurrent();
                            Drawable v0 = v0.mutate();
                            this.v = v0;
                        } else {
                            this.v = 0;
                        }
                        this.setDrawableState(this.b);
                        if (this.b != 0) {
                            Drawable v0 = this.b.getCurrent();
                            Drawable v0 = v0.mutate();
                            this.u = v0;
                        }
                    }
                }
            }
        }
    }

    public long getAnimationDuration() {
        return this.i;
    }

    public android.content.res.ColorStateList getBackColor() {
        return this.c;
    }

    public android.graphics.drawable.Drawable getBackDrawable() {
        return this.b;
    }

    public float getBackRadius() {
        return this.f;
    }

    public android.graphics.PointF getBackSizeF() {
        float v1 = this.x.width();
        float v2 = this.x.height();
        PointF v0 = new PointF(v1, v2);
        return v0;
    }

    public CharSequence getTextOff() {
        return this.P;
    }

    public CharSequence getTextOn() {
        return this.O;
    }

    public android.content.res.ColorStateList getThumbColor() {
        return this.d;
    }

    public android.graphics.drawable.Drawable getThumbDrawable() {
        return this.a;
    }

    public float getThumbHeight() {
        return ((float) this.m);
    }

    public android.graphics.RectF getThumbMargin() {
        return this.g;
    }

    public float getThumbRadius() {
        return this.e;
    }

    public float getThumbRangeRatio() {
        return this.h;
    }

    public float getThumbWidth() {
        return ((float) this.l);
    }

    public int getTintColor() {
        return this.k;
    }

    public void h(CharSequence p0, CharSequence p1) {
        this.O = p0;
        this.P = p1;
        this.R = 0;
        this.S = 0;
        this.h0 = 0;
        this.requestLayout();
        this.invalidate();
    }

    public void i(float p0, float p1, float p2, float p3) {
        this.g.set(p0, p1, p2, p3);
        this.h0 = 0;
        this.requestLayout();
    }

    protected void onDraw(android.graphics.Canvas p0) {
        this.onDraw(p0);
        if (this.h0 == 0) {
            this.j();
        }
        if (this.h0 == 0) {
            return;
        }
        if (this.D != 0) {
            if (this.j != 0) {
                if (this.u != 0) {
                    if (this.v != 0) {
                        boolean v0 = this.isChecked();
                        if (v0 != 0) {
                        } else {
                        }
                        boolean v3 = this.isChecked();
                        if (v3 != 0) {
                        } else {
                        }
                        float v4 = this.getProgress();
                        this.v.setAlpha(((int) (v4 * 1132396544)));
                        this.v.draw(p0);
                        this.u.setAlpha((255 - ((int) (v4 * 1132396544))));
                        this.u.draw(p0);
                    } else {
                        this.b.setAlpha(255);
                        this.b.draw(p0);
                        if (this.j != 0) {
                            boolean v0 = this.isChecked();
                            if (v0 != 0) {
                            } else {
                            }
                            boolean v3 = this.isChecked();
                            if (v3 != 0) {
                            } else {
                            }
                            float v4 = this.getProgress();
                            int v5 = Color.alpha(this.r);
                            int v7 = Color.red(this.r);
                            int v8 = Color.green(this.r);
                            int v0 = Color.blue(this.r);
                            this.B.setARGB(((v5 * ((int) (v4 * 1132396544))) / 255), v7, v8, v0);
                            p0.drawRoundRect(this.x, this.f, this.f, this.B);
                            int v4 = Color.alpha(this.q);
                            int v5 = Color.red(this.q);
                            int v6 = Color.green(this.q);
                            int v3 = Color.blue(this.q);
                            this.B.setARGB(((v4 * (255 - ((int) (v4 * 1132396544)))) / 255), v5, v6, v3);
                            p0.drawRoundRect(this.x, this.f, this.f, this.B);
                            this.B.setAlpha(255);
                        } else {
                            this.B.setColor(this.q);
                            p0.drawRoundRect(this.x, this.f, this.f, this.B);
                        }
                    }
                    float v0 = this.getProgress();
                    if (Double.compare(((double) v0), 1071644672) > 0) {
                    } else {
                    }
                    float v3 = this.getProgress();
                    if (Double.compare(((double) v3), 1071644672) > 0) {
                    } else {
                    }
                    if (this.S != 0) {
                        if (this.A != 0) {
                            float v7 = this.getProgress();
                            if (Double.compare(((double) v7), 1072168960) >= 0) {
                                float v7 = this.getProgress();
                            } else {
                                float v7 = this.getProgress();
                                if (Double.compare(((double) v7), 1070596096) < 0) {
                                float v7 = this.getProgress();
                                } else {
                                }
                            }
                            float v7 = this.getProgress();
                            if (Double.compare(((double) v7), 1071644672) > 0) {
                            } else {
                            }
                            int v8 = Color.alpha(this.t);
                            TextPaint v1 = this.S.getPaint();
                            int v2 = Color.red(this.t);
                            int v9 = Color.green(this.t);
                            int v7 = Color.blue(this.t);
                            v1.setARGB(((v8 * ((int) (0 * 1132396544))) / 255), v2, v9, v7);
                            p0.save();
                            p0.translate(this.A.left, this.A.top);
                            this.S.draw(p0);
                            p0.restore();
                        }
                    }
                    this.H.set(this.w);
                    float v2 = this.y.width();
                    this.H.offset((this.G * v2), 0);
                    if (this.C != 0) {
                        int v1 = this.c(((double) this.H.right), ((v8 * ((int) (0 * 1132396544))) / 255));
                        int v4 = this.c(((double) this.H.bottom), ((v8 * ((int) (0 * 1132396544))) / 255));
                        this.a.setBounds(((int) this.H.left), ((int) this.H.top), v1, v4);
                        this.a.draw(p0);
                    } else {
                        this.B.setColor(this.p);
                        p0.drawRoundRect(this.H, this.e, this.e, this.B);
                    }
                    if (this.E != 0) {
                        int v1 = Color.parseColor("#AA0000");
                        this.N.setColor(v1);
                        p0.drawRect(this.x, this.N);
                        int v1 = Color.parseColor("#0000FF");
                        this.N.setColor(v1);
                        p0.drawRect(this.H, this.N);
                        int v1 = Color.parseColor("#000000");
                        this.N.setColor(v1);
                        p0.drawLine(this.y.left, this.w.top, this.y.right, this.w.top, this.N);
                        int v1 = Color.parseColor("#00CC00");
                        this.N.setColor(v1);
                        float v0 = this.getProgress();
                        if (Double.compare(((double) v0), 1071644672) > 0) {
                        } else {
                        }
                        p0.drawRect(this.A, this.N);
                    }
                }
            }
        }
    }

    protected void onMeasure(int p0, int p1) {
        if (this.R == 0) {
            boolean v0 = TextUtils.isEmpty(this.O);
            if (v0 == 0) {
                Layout v0 = this.e(this.O);
                this.R = v0;
            }
        }
        if (this.S == 0) {
            boolean v0 = TextUtils.isEmpty(this.P);
            if (v0 == 0) {
                Layout v0 = this.e(this.P);
                this.S = v0;
            }
        }
        if (this.R != 0) {
            int v0 = this.R.getWidth();
        } else {
        }
        if (this.S != 0) {
            int v2 = this.S.getWidth();
        } else {
        }
        if (Double.compare(0, 0) == 0) {
            if (Double.compare(0, 0) != 0) {
            } else {
                this.T = 0;
            } else {
                float v0 = Math.max(0, 0);
                this.T = v0;
            }
            if (this.R != 0) {
                int v0 = this.R.getHeight();
            } else {
            }
            if (this.S != 0) {
                int v2 = this.S.getHeight();
            } else {
            }
            if (Double.compare(0, 0) == 0) {
                if (Double.compare(0, 0) != 0) {
                } else {
                    this.U = 0;
                } else {
                    float v0 = Math.max(0, 0);
                    this.U = v0;
                }
                int p0 = this.g(p0);
                int p1 = this.f(p1);
                this.setMeasuredDimension(p0, p1);
            }
        }
    }

    public void onRestoreInstanceState(android.os.Parcelable p0) {
        this.h(((SwitchButton$SavedState) p0).onText, ((SwitchButton$SavedState) p0).offText);
        this.g0 = 1;
        Parcelable p0 = ((SwitchButton$SavedState) p0).getSuperState();
        this.onRestoreInstanceState(p0);
        this.g0 = 0;
    }

    public android.os.Parcelable onSaveInstanceState() {
        Parcelable v0 = this.onSaveInstanceState();
        SwitchButton$SavedState v1 = new SwitchButton$SavedState(v0);
        v1.onText = this.O;
        v1.offText = this.P;
        return v1;
    }

    protected void onSizeChanged(int p0, int p1, int p2, int p3) {
        this.onSizeChanged(p0, p1, p2, p3);
        if (p0 == p2) {
            if (p1 != p3) {
                this.j();
            }
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        boolean v0 = this.isEnabled();
        if (v0 != 0) {
            boolean v0 = this.isClickable();
            if (v0 != 0) {
                boolean v0 = this.isFocusable();
                if (v0 != 0) {
                    if (this.h0 == 0) {
                    } else {
                        int v0 = p0.getAction();
                        float v2 = p0.getX();
                        float v3 = p0.getY();
                        if (v0 != 0) {
                            if (v0 != 1) {
                                if (v0 != 2) {
                                if (v0 != 3) {
                                float p0 = p0.getX();
                                float v0 = this.getProgress();
                                float v7 = this.y.width();
                                this.setProgress((v0 + ((p0 - this.K) / v7)));
                                if (this.i0 != 0) { /* -> :cond_8d */ }
                                float v0 = Math.abs((v2 - this.I));
                                if (Double.compare(v0, ((float) (this.L / 3))) > 0) { /* -> :cond_6b */ }
                                float v0 = Math.abs((v3 - this.J));
                                if (Double.compare(v0, ((float) (this.L / 3))) <= 0) { /* -> :cond_8d */ }
                                if (Double.compare((v3 - this.J), 0) == 0) { /* -> :cond_8a */ }
                                float v0 = Math.abs((v2 - this.I));
                                float v5 = Math.abs((v3 - this.J));
                                if (Double.compare(v0, v5) <= 0) { /* -> :cond_7d */ }
                                float v0 = Math.abs((v3 - this.J));
                                float v2 = Math.abs((v2 - this.I));
                                if (Double.compare(v0, v2) <= 0) { /* -> :cond_8d */ }
                                return 0;
                                this.b();
                                this.K = p0;
                                } else {
                                this.i0 = 0;
                                this.setPressed(0);
                                long v5 = p0.getEventTime();
                                long v7 = p0.getDownTime();
                                float v0 = Math.abs(v2);
                                if (Double.compare(v0, ((float) this.L)) >= 0) { /* -> :cond_c0 */ }
                                float v0 = Math.abs((v3 - this.J));
                                if (Double.compare(v0, ((float) this.L)) >= 0) { /* -> :cond_c0 */ }
                                if (Double.compare(((float) (v5 - v7)), ((float) this.M)) >= 0) { /* -> :cond_c0 */ }
                                this.performClick();
                                boolean p0 = this.getStatusBasedOnPos();
                                boolean v0 = this.isChecked();
                                if (p0 == v0) { /* -> :cond_d1 */ }
                                this.playSoundEffect(0);
                                this.setChecked(p0);
                                this.a(p0);
                                float v0 = p0.getX();
                                this.I = v0;
                                float p0 = p0.getY();
                                this.J = p0;
                                this.K = this.I;
                                this.setPressed(1);
                                }
                                return 1;
                                return 0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean performClick() {
        boolean v0 = this.performClick();
        return v0;
    }

    public void setAnimationDuration(long p0) {
        this.i = p0;
    }

    public void setBackColor(android.content.res.ColorStateList p0) {
        this.c = p0;
        if (p0 != 0) {
            this.setBackDrawable(0);
        }
        this.invalidate();
    }

    public void setBackColorRes(int p0) {
        Context v0 = this.getContext();
        ColorStateList p0 = a.getColorStateList(v0, p0);
        this.setBackColor(p0);
    }

    public void setBackDrawable(android.graphics.drawable.Drawable p0) {
        this.b = p0;
        if (p0 != 0) {
        } else {
        }
        this.D = 0;
        this.refreshDrawableState();
        this.h0 = 0;
        this.requestLayout();
        this.invalidate();
    }

    public void setBackDrawableRes(int p0) {
        Context v0 = this.getContext();
        Drawable p0 = a.getDrawable(v0, p0);
        this.setBackDrawable(p0);
    }

    public void setBackRadius(float p0) {
        this.f = p0;
        if (this.D == 0) {
            this.invalidate();
        }
    }

    public void setChecked(boolean p0) {
        boolean v0 = this.isChecked();
        if (v0 != p0) {
            this.a(p0);
        }
        if (this.g0 != 0) {
            this.setCheckedImmediatelyNoEvent(p0);
        } else {
            this.setChecked(p0);
        }
    }

    public void setCheckedImmediately(boolean p0) {
        this.setChecked(p0);
        if (this.F != 0) {
            boolean v0 = this.F.isRunning();
            if (v0 != 0) {
                this.F.cancel();
            }
        }
        if (p0 != 0) {
        } else {
        }
        this.setProgress(0);
        this.invalidate();
    }

    public void setCheckedImmediatelyNoEvent(boolean p0) {
        if (this.j0 == 0) {
            this.setCheckedImmediately(p0);
        } else {
            this.setOnCheckedChangeListener(0);
            this.setCheckedImmediately(p0);
            this.setOnCheckedChangeListener(this.j0);
        }
    }

    public void setCheckedNoEvent(boolean p0) {
        if (this.j0 == 0) {
            this.setChecked(p0);
        } else {
            this.setOnCheckedChangeListener(0);
            this.setChecked(p0);
            this.setOnCheckedChangeListener(this.j0);
        }
    }

    public void setDrawDebugRect(boolean p0) {
        this.E = p0;
        this.invalidate();
    }

    public void setFadeBack(boolean p0) {
        this.j = p0;
    }

    public void setOnCheckedChangeListener(android.widget.CompoundButton$OnCheckedChangeListener p0) {
        this.setOnCheckedChangeListener(p0);
        this.j0 = p0;
    }

    public void setTextAdjust(int p0) {
        this.f0 = p0;
        this.h0 = 0;
        this.requestLayout();
        this.invalidate();
    }

    public void setTextExtra(int p0) {
        this.W = p0;
        this.h0 = 0;
        this.requestLayout();
        this.invalidate();
    }

    public void setTextThumbInset(int p0) {
        this.V = p0;
        this.h0 = 0;
        this.requestLayout();
        this.invalidate();
    }

    public void setThumbColor(android.content.res.ColorStateList p0) {
        this.d = p0;
        if (p0 != 0) {
            this.setThumbDrawable(0);
        }
        this.invalidate();
    }

    public void setThumbColorRes(int p0) {
        Context v0 = this.getContext();
        ColorStateList p0 = a.getColorStateList(v0, p0);
        this.setThumbColor(p0);
    }

    public void setThumbDrawable(android.graphics.drawable.Drawable p0) {
        this.a = p0;
        if (p0 != 0) {
        } else {
        }
        this.C = 0;
        this.refreshDrawableState();
        this.h0 = 0;
        this.requestLayout();
        this.invalidate();
    }

    public void setThumbDrawableRes(int p0) {
        Context v0 = this.getContext();
        Drawable p0 = a.getDrawable(v0, p0);
        this.setThumbDrawable(p0);
    }

    public void setThumbMargin(android.graphics.RectF p0) {
        if (p0 == 0) {
            this.i(0, 0, 0, 0);
        } else {
            this.i(0.left, 0.top, 0.right, 0.bottom);
        }
    }

    public void setThumbRadius(float p0) {
        this.e = p0;
        if (this.C == 0) {
            this.invalidate();
        }
    }

    public void setThumbRangeRatio(float p0) {
        this.h = p0;
        this.h0 = 0;
        this.requestLayout();
    }

    public void setTintColor(int p0) {
        this.k = p0;
        ColorStateList p0 = a.b(p0);
        this.d = p0;
        ColorStateList p0 = a.a(this.k);
        this.c = p0;
        this.D = 0;
        this.C = 0;
        this.refreshDrawableState();
        this.invalidate();
    }

    // === Inner / Anonymous Class: SwitchButton$a ===
    // Source file: SourceFile
    abstract class SwitchButton$a {
    }

    // === Inner / Anonymous Class: SwitchButton$SavedState ===
    // Source file: SourceFile
    class SwitchButton$SavedState extends android.view.View$BaseSavedState {
        public static final android.os.Parcelable$Creator CREATOR;
        CharSequence offText;
        CharSequence onText;

        static {
            SwitchButton$SavedState$a v0 = new SwitchButton$SavedState$a();
            SwitchButton$SavedState.CREATOR = v0;
        }

        private SwitchButton$SavedState(android.os.Parcel p0) {
            super(p0);
            Object v0 = TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(p0);
            this.onText = ((CharSequence) v0);
            Object p0 = TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(p0);
            this.offText = ((CharSequence) p0);
        }

        SwitchButton$SavedState(android.os.Parcel p0, com.kyleduo.switchbutton.SwitchButton$a p1) {
            super(p0);
        }

        SwitchButton$SavedState(android.os.Parcelable p0) {
            super(p0);
        }

        public void writeToParcel(android.os.Parcel p0, int p1) {
            this.writeToParcel(p0, p1);
            TextUtils.writeToParcel(this.onText, p0, p1);
            TextUtils.writeToParcel(this.offText, p0, p1);
        }

    }

    // === Inner / Anonymous Class: SwitchButton$SavedState$a ===
    // Source file: SourceFile
    final class SwitchButton$SavedState$a implements android.os.Parcelable$Creator {
        SwitchButton$SavedState$a() {
            super();
        }

        public com.kyleduo.switchbutton.SwitchButton$SavedState a(android.os.Parcel p0) {
            SwitchButton$SavedState v0 = new SwitchButton$SavedState(p0, 0);
            return v0;
        }

        public com.kyleduo.switchbutton.SwitchButton$SavedState[] b(int p0) {
            return new SwitchButton$SavedState[][p0];
        }

        public Object createFromParcel(android.os.Parcel p0) {
            SwitchButton$SavedState p0 = this.a(p0);
            return p0;
        }

        public Object[] newArray(int p0) {
            SwitchButton$SavedState[] p0 = this.b(p0);
            return p0;
        }

    }
}
