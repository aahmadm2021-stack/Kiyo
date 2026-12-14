package de;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.core.text.p;
import com.netease.nim.uikit.robot.parser.elements.base.ElementTag;
import java.util.Locale;

public class a implements ViewTreeObserver.OnGlobalLayoutListener {
    private int A0;
    private int[] B;
    protected Context B0;
    private int[] C;
    private int[] D;
    private int[] E;
    private int[] F;
    private GradientDrawable G;
    private GradientDrawable H;
    private GradientDrawable I;
    private GradientDrawable J;
    private GradientDrawable K;
    private Drawable L;
    private Drawable M;
    private Drawable N;
    private Drawable O;
    private Drawable P;
    private float R;
    private float S;
    protected View S0;
    private float T;
    private ee.a V;
    private int W;
    private int X;
    private int Y;
    private int Z;
    private boolean b0;
    private int c0;
    private Drawable d0;
    private int e0;
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private Drawable v0;
    private Drawable w0;
    private StateListDrawable y0;
    protected final int a = 0;
    protected final int b = -1;
    protected int c = 1;
    protected int d = 2;
    protected int e = 3;
    private float k = -1.0f;
    private float l = -1.0f;
    private int m = -1;
    private int n = -1;
    private int o = -1;
    private int p = -1;
    private int q = -1;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    private int w = 0;
    private int x = 0;
    private int y = 0;
    private int z = 0;
    private int A = 0;
    private int Q = 0;
    private GradientDrawable.Orientation U = GradientDrawable.Orientation.TOP_BOTTOM;
    private boolean a0 = true;
    private final int f0 = 1;
    private final int g0 = 2;
    private final int u0 = 3;
    private int[][] x0 = new int[6][];
    private float[] z0 = new float[8];
    private boolean C0 = false;
    private boolean D0 = false;
    private boolean E0 = false;
    private boolean F0 = false;
    private boolean G0 = false;
    private boolean H0 = false;
    private boolean I0 = false;
    private boolean J0 = false;
    private boolean K0 = false;
    private boolean L0 = false;
    private boolean M0 = false;
    private boolean N0 = false;
    private boolean O0 = false;
    private boolean P0 = false;
    private boolean Q0 = false;
    private boolean R0 = false;
    protected ce.a T0 = new ce.a();
    private boolean U0 = false;

    class ViewOnAttachStateChangeListenerC٠٠٦٤a implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC٠٠٦٤a() {
        }

        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(a.this);
        }

        public void onViewDetachedFromWindow(View view) {
            view.getViewTreeObserver().removeGlobalOnLayoutListener(a.this);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class b implements ce.b.a {
        b() {
        }

        @Override // ce.b.a
        public Path a(int i, int i2) {
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, i, i2), a.this.z0, Path.Direction.CCW);
            return path;
        }
    }

    public a(Context context, View view, AttributeSet attributeSet) {
        this.S0 = view;
        this.B0 = context;
        this.A0 = ViewConfiguration.get(context).getScaledTouchSlop();
        h(context, attributeSet);
        b();
    }

    private void b() {
        View view = this.S0;
        if (view == null) {
            return;
        }
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC٠٠٦٤a());
    }

    private Drawable d(boolean z, int i) {
        if (!l()) {
            return this.y0;
        }
        Object[] objArrG = g(z, i);
        RippleDrawable rippleDrawable = (RippleDrawable) objArrG[0];
        if (((Boolean) objArrG[1]).booleanValue()) {
            return rippleDrawable;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_enabled}};
        Drawable drawable = this.N;
        if (drawable == null) {
            stateListDrawable.addState(iArr[0], this.I);
        } else {
            stateListDrawable.addState(iArr[0], drawable);
        }
        Drawable drawable2 = this.O;
        if (drawable2 == null) {
            stateListDrawable.addState(iArr[1], this.J);
        } else {
            stateListDrawable.addState(iArr[1], drawable2);
        }
        Drawable drawable3 = this.P;
        if (drawable3 == null) {
            stateListDrawable.addState(iArr[2], this.K);
        } else {
            stateListDrawable.addState(iArr[2], drawable3);
        }
        stateListDrawable.addState(iArr[3], rippleDrawable);
        return stateListDrawable;
    }

    private Object[] e(TypedArray typedArray, int i) {
        Drawable drawable;
        int i2 = this.c;
        int color = 0;
        int resourceId = typedArray.getResourceId(i, 0);
        int[] iArr = null;
        if (resourceId != 0) {
            String resourceTypeName = this.B0.getResources().getResourceTypeName(resourceId);
            if ("array".equals(resourceTypeName)) {
                i2 = this.d;
                CharSequence[] stringArray = this.B0.getResources().getStringArray(resourceId);
                int[] intArray = this.B0.getResources().getIntArray(resourceId);
                int iMin = Math.min(intArray.length, stringArray.length);
                int[] iArr2 = new int[iMin];
                for (int i3 = 0; i3 < iMin; i3++) {
                    CharSequence charSequence = stringArray[i3];
                    int color2 = intArray[i3];
                    if (!TextUtils.isEmpty(charSequence)) {
                        color2 = Color.parseColor(charSequence);
                    }
                    iArr2[i3] = color2;
                }
                drawable = null;
                iArr = iArr2;
            } else if (ElementTag.ELEMENT_ATTRIBUTE_COLOR.equals(resourceTypeName)) {
                color = typedArray.getColor(i, 0);
                i2 = this.c;
            } else if ("mipmap".equals(resourceTypeName) || "drawable".equals(resourceTypeName)) {
                i2 = this.e;
                drawable = typedArray.getDrawable(i);
            }
            return new Object[]{Integer.valueOf(i2), Integer.valueOf(color), iArr, drawable};
        }
        color = typedArray.getColor(i, 0);
        i2 = this.c;
        drawable = null;
        return new Object[]{Integer.valueOf(i2), Integer.valueOf(color), iArr, drawable};
    }

    private GradientDrawable.Orientation f(TypedArray typedArray) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BL_TR;
        switch (typedArray.getInt(be.a.j0, 0)) {
            case 0:
                return GradientDrawable.Orientation.TOP_BOTTOM;
            case 1:
                return GradientDrawable.Orientation.TR_BL;
            case 2:
                return GradientDrawable.Orientation.RIGHT_LEFT;
            case 3:
                return GradientDrawable.Orientation.BR_TL;
            case 4:
                return GradientDrawable.Orientation.BOTTOM_TOP;
            case 5:
            default:
                return orientation;
            case 6:
                return GradientDrawable.Orientation.LEFT_RIGHT;
            case 7:
                return GradientDrawable.Orientation.TL_BR;
        }
    }

    private Object[] g(boolean z, int i) {
        GradientDrawable gradientDrawable;
        Drawable shapeDrawable = null;
        if (z) {
            gradientDrawable = this.L;
            if (gradientDrawable == null) {
                gradientDrawable = this.G;
            }
        } else {
            gradientDrawable = null;
        }
        int i2 = this.e0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    shapeDrawable = this.d0;
                }
            } else if (z) {
                Drawable drawable = this.L;
                shapeDrawable = drawable != null ? drawable : new ShapeDrawable(new RoundRectShape(this.z0, (RectF) null, (float[]) null));
            } else {
                shapeDrawable = new ShapeDrawable(new RectShape());
            }
        }
        return new Object[]{new fe.b(gradientDrawable, shapeDrawable).a(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i, i, i, i})), Boolean.valueOf(gradientDrawable == null && shapeDrawable == null)};
    }

    private void h(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            u();
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.S0.getContext().obtainStyledAttributes(attributeSet, be.a.I);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.b0, -1);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.e0, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.f0, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.c0, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.d0, 0);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.U, -1);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.T, -1);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.W, -1);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.X, -1);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.Z, -1);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.V, -1);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.Y, -1);
        this.r = typedArrayObtainStyledAttributes.getColor(be.a.P, 0);
        this.s = typedArrayObtainStyledAttributes.getColor(be.a.Q, 0);
        this.t = typedArrayObtainStyledAttributes.getColor(be.a.S, 0);
        this.u = typedArrayObtainStyledAttributes.getColor(be.a.O, 0);
        this.v = typedArrayObtainStyledAttributes.getColor(be.a.R, 0);
        Object[] objArrE = e(typedArrayObtainStyledAttributes, be.a.K);
        this.w = ((Integer) objArrE[1]).intValue();
        this.B = (int[]) objArrE[2];
        this.L = (Drawable) objArrE[3];
        Object[] objArrE2 = e(typedArrayObtainStyledAttributes, be.a.L);
        this.x = ((Integer) objArrE2[1]).intValue();
        this.C = (int[]) objArrE2[2];
        this.M = (Drawable) objArrE2[3];
        Object[] objArrE3 = e(typedArrayObtainStyledAttributes, be.a.N);
        this.y = ((Integer) objArrE3[1]).intValue();
        this.D = (int[]) objArrE3[2];
        this.N = (Drawable) objArrE3[3];
        Object[] objArrE4 = e(typedArrayObtainStyledAttributes, be.a.J);
        this.z = ((Integer) objArrE4[1]).intValue();
        this.E = (int[]) objArrE4[2];
        this.O = (Drawable) objArrE4[3];
        Object[] objArrE5 = e(typedArrayObtainStyledAttributes, be.a.M);
        this.A = ((Integer) objArrE5[1]).intValue();
        this.F = (int[]) objArrE5[2];
        this.P = (Drawable) objArrE5[3];
        this.Q = typedArrayObtainStyledAttributes.getInt(be.a.l0, 0);
        this.U = f(typedArrayObtainStyledAttributes);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.k0, -1);
        this.S = typedArrayObtainStyledAttributes.getFloat(be.a.h0, 0.5f);
        this.T = typedArrayObtainStyledAttributes.getFloat(be.a.i0, 0.5f);
        this.a0 = typedArrayObtainStyledAttributes.getBoolean(be.a.g0, true);
        this.b0 = typedArrayObtainStyledAttributes.getBoolean(be.a.m0, false);
        this.c0 = typedArrayObtainStyledAttributes.getColor(be.a.n0, -65536);
        this.d0 = typedArrayObtainStyledAttributes.getDrawable(be.a.o0);
        this.e0 = typedArrayObtainStyledAttributes.getInt(be.a.p0, 2);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.r0, 0);
        this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.s0, 0);
        this.Y = typedArrayObtainStyledAttributes.getColor(be.a.q0, -7829368);
        this.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.t0, -1);
        this.U0 = typedArrayObtainStyledAttributes.getBoolean(be.a.a0, false);
        typedArrayObtainStyledAttributes.recycle();
        u();
    }

    private void i() {
        this.T0.e(this.S0, this.U0, new b());
    }

    protected static boolean k() {
        return p.a(Locale.getDefault()) == 1;
    }

    private boolean l() {
        return this.b0;
    }

    private void n() {
        boolean z = (!(this.w == 0 && this.y == 0 && this.x == 0 && this.z == 0 && this.A == 0) || !(this.B == null && this.D == null && this.C == null && this.E == null && this.F == null) || !(this.L == null && this.M == null && this.N == null && this.O == null && this.P == null)) || ((this.f > (-1.0f) ? 1 : (this.f == (-1.0f) ? 0 : -1)) != 0 || (this.g > 0.0f ? 1 : (this.g == 0.0f ? 0 : -1)) != 0 || (this.h > 0.0f ? 1 : (this.h == 0.0f ? 0 : -1)) != 0 || (this.i > 0.0f ? 1 : (this.i == 0.0f ? 0 : -1)) != 0 || (this.j > 0.0f ? 1 : (this.j == 0.0f ? 0 : -1)) != 0) || ((this.k > (-1.0f) ? 1 : (this.k == (-1.0f) ? 0 : -1)) != 0 || (this.l > (-1.0f) ? 1 : (this.l == (-1.0f) ? 0 : -1)) != 0 || this.m != -1 || this.n != -1 || this.o != -1 || this.p != -1 || this.q != -1 || this.r != 0 || this.s != 0 || this.t != 0 || this.u != 0 || this.v != 0);
        if (z || x() || w()) {
            this.w0 = d(z, this.c0);
            if (x()) {
                if (this.V == null) {
                    this.V = new ee.a();
                }
                this.V.c(this.Y, this.Z, this.W, this.X, this.z0);
                int iAbs = this.Z + Math.abs(this.W);
                int iAbs2 = this.Z + Math.abs(this.W);
                int iAbs3 = this.Z + Math.abs(this.X);
                int iAbs4 = this.Z + Math.abs(this.X);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.V, this.w0});
                layerDrawable.setLayerInset(1, iAbs, iAbs3, iAbs2, iAbs4);
                this.w0 = layerDrawable;
            }
        } else {
            this.w0 = this.v0;
        }
        this.S0.setBackground(this.w0);
    }

    private void o() {
        this.G.setStroke(this.m, this.r, this.k, this.l);
        this.H.setStroke(this.n, this.s, this.k, this.l);
        this.I.setStroke(this.o, this.t, this.k, this.l);
        this.J.setStroke(this.p, this.u, this.k, this.l);
        this.K.setStroke(this.q, this.v, this.k, this.l);
    }

    private GradientDrawable p(GradientDrawable gradientDrawable, int[] iArr) {
        if (gradientDrawable == null) {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.setOrientation(this.U);
        gradientDrawable.setColors(iArr);
        return gradientDrawable;
    }

    private void q() {
        this.G.setGradientType(this.Q);
        this.G.setGradientRadius(this.R);
        this.G.setGradientCenter(this.S, this.T);
        this.H.setGradientType(this.Q);
        this.H.setGradientRadius(this.R);
        this.H.setGradientCenter(this.S, this.T);
        this.I.setGradientType(this.Q);
        this.I.setGradientRadius(this.R);
        this.I.setGradientCenter(this.S, this.T);
        this.J.setGradientType(this.Q);
        this.J.setGradientRadius(this.R);
        this.J.setGradientCenter(this.S, this.T);
        this.K.setGradientType(this.Q);
        this.K.setGradientRadius(this.R);
        this.K.setGradientCenter(this.S, this.T);
    }

    private void s() {
        float f = this.f;
        if (f >= 0.0f) {
            float[] fArr = this.z0;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
        } else {
            boolean zK = k();
            float[] fArr2 = this.z0;
            fArr2[0] = zK ? this.h : this.g;
            fArr2[1] = zK ? this.h : this.g;
            fArr2[2] = zK ? this.g : this.h;
            fArr2[3] = zK ? this.g : this.h;
            fArr2[4] = zK ? this.i : this.j;
            fArr2[5] = zK ? this.i : this.j;
            fArr2[6] = zK ? this.j : this.i;
            fArr2[7] = zK ? this.j : this.i;
        }
        this.G.setCornerRadii(this.z0);
        this.H.setCornerRadii(this.z0);
        this.I.setCornerRadii(this.z0);
        this.J.setCornerRadii(this.z0);
        this.K.setCornerRadii(this.z0);
    }

    private void t() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.y0 = stateListDrawable;
        Drawable drawable = this.N;
        if (drawable == null) {
            stateListDrawable.addState(this.x0[0], this.I);
        } else {
            stateListDrawable.addState(this.x0[0], drawable);
        }
        Drawable drawable2 = this.M;
        if (drawable2 == null) {
            this.y0.addState(this.x0[1], this.H);
        } else {
            this.y0.addState(this.x0[1], drawable2);
        }
        Drawable drawable3 = this.M;
        if (drawable3 == null) {
            this.y0.addState(this.x0[2], this.H);
        } else {
            this.y0.addState(this.x0[2], drawable3);
        }
        Drawable drawable4 = this.O;
        if (drawable4 == null) {
            this.y0.addState(this.x0[3], this.J);
        } else {
            this.y0.addState(this.x0[3], drawable4);
        }
        Drawable drawable5 = this.P;
        if (drawable5 == null) {
            this.y0.addState(this.x0[4], this.K);
        } else {
            this.y0.addState(this.x0[4], drawable5);
        }
        Drawable drawable6 = this.L;
        if (drawable6 == null) {
            this.y0.addState(this.x0[5], this.G);
        } else {
            this.y0.addState(this.x0[5], drawable6);
        }
    }

    private void u() {
        if (this.S0.isEnabled()) {
            this.S0.setEnabled(this.a0);
        }
        this.G = new GradientDrawable();
        this.H = new GradientDrawable();
        this.I = new GradientDrawable();
        this.J = new GradientDrawable();
        this.K = new GradientDrawable();
        this.v0 = this.S0.getBackground();
        this.y0 = new StateListDrawable();
        int[][] iArr = this.x0;
        iArr[0] = new int[]{-16842910};
        iArr[1] = new int[]{R.attr.state_focused};
        iArr[2] = new int[]{R.attr.state_pressed};
        iArr[3] = new int[]{R.attr.state_checked};
        iArr[4] = new int[]{R.attr.state_selected};
        iArr[5] = new int[]{R.attr.state_enabled};
        v(true);
        q();
        t();
        o();
        s();
        n();
    }

    private void v(boolean z) {
        if (z) {
            this.C0 = (this.x == 0 && this.C == null) ? false : true;
            this.E0 = (this.y == 0 && this.D == null) ? false : true;
            this.G0 = (this.z == 0 && this.E == null) ? false : true;
            this.H0 = (this.A == 0 && this.F == null) ? false : true;
            this.D0 = this.M != null;
            this.F0 = this.N != null;
            this.I0 = this.O != null;
            this.J0 = this.P != null;
            this.K0 = this.s != 0;
            this.L0 = this.t != 0;
            this.M0 = this.u != 0;
            this.N0 = this.v != 0;
            this.O0 = this.n != -1;
            this.P0 = this.o != -1;
            this.Q0 = this.p != -1;
            this.R0 = this.q != -1;
        }
        if (!this.C0) {
            this.x = this.w;
            this.C = this.B;
        }
        if (!this.D0) {
            this.M = this.L;
        }
        if (!this.E0) {
            this.y = this.w;
            this.D = this.B;
        }
        if (!this.F0) {
            this.N = this.L;
        }
        if (!this.G0) {
            this.z = this.w;
            this.E = this.B;
        }
        if (!this.H0) {
            this.A = this.w;
            this.F = this.B;
        }
        if (!this.I0) {
            this.O = this.L;
        }
        if (!this.J0) {
            this.P = this.L;
        }
        int[] iArr = this.B;
        if (iArr == null || iArr.length <= 0) {
            this.G.setColor(this.w);
        } else {
            this.G = p(this.G, iArr);
        }
        int[] iArr2 = this.C;
        if (iArr2 == null || iArr2.length <= 0) {
            this.H.setColor(this.x);
        } else {
            this.H = p(this.H, iArr2);
        }
        int[] iArr3 = this.D;
        if (iArr3 == null || iArr3.length <= 0) {
            this.I.setColor(this.y);
        } else {
            this.I = p(this.I, iArr3);
        }
        int[] iArr4 = this.E;
        if (iArr4 == null || iArr4.length <= 0) {
            this.J.setColor(this.z);
        } else {
            this.J = p(this.J, iArr4);
        }
        int[] iArr5 = this.F;
        if (iArr5 == null || iArr5.length <= 0) {
            this.K.setColor(this.A);
        } else {
            this.K = p(this.K, iArr5);
        }
        if (!this.O0) {
            this.n = this.m;
        }
        if (!this.P0) {
            this.o = this.m;
        }
        if (!this.Q0) {
            this.p = this.m;
        }
        if (!this.R0) {
            this.q = this.m;
        }
        if (!this.K0) {
            this.s = this.r;
        }
        if (!this.L0) {
            this.t = this.r;
        }
        if (!this.M0) {
            this.u = this.r;
        }
        if (this.N0) {
            return;
        }
        this.v = this.r;
    }

    public void c(Canvas canvas) {
        this.T0.c(canvas);
    }

    protected boolean j(int i, int i2) {
        if (i < 0 - this.A0) {
            return true;
        }
        int width = this.S0.getWidth();
        int i3 = this.A0;
        return i >= width + i3 || i2 < 0 - i3 || i2 >= this.S0.getHeight() + this.A0;
    }

    public void m(boolean z, int i, int i2, int i3, int i4) {
        this.T0.f(z, i, i2, i3, i4);
    }

    public void onGlobalLayout() {
        this.S0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (this.R <= 0.0f) {
            r(Math.min(this.S0.getWidth(), this.S0.getHeight()) / 2.0f);
        }
        i();
    }

    public a r(float f) {
        this.R = f;
        q();
        n();
        return this;
    }

    public boolean w() {
        return this.b0;
    }

    public boolean x() {
        return this.Z >= 0;
    }
}