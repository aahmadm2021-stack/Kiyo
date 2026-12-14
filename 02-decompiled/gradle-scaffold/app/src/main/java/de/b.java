package de;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import fe.c;

public class b extends a {
    private Drawable A1;
    private Drawable B1;
    private Drawable C1;
    private Drawable D1;
    private Drawable E1;
    private Drawable F1;
    private Drawable G1;
    private Drawable H1;
    private Drawable I1;
    private Drawable J1;
    protected int K1;
    protected int L1;
    protected int M1;
    protected int N1;
    protected int O1;
    protected ColorStateList P1;
    protected int[][] Q1;
    private String R1;
    private boolean S1;
    protected boolean T1;
    protected boolean U1;
    private Drawable V0;
    protected boolean V1;
    private Drawable W0;
    protected boolean W1;
    private Drawable X0;
    protected int X1;
    private Drawable Y0;
    protected int Y1;
    private Drawable Z0;
    protected int Z1;
    private Drawable a1;
    protected int a2;
    private int b1;
    private String b2;
    private int c1;
    private String c2;
    private int d1;
    private int e1;
    private int f1;
    private int g1;
    private int h1;
    private int i1;
    private int j1;
    private int k1;
    private int l1;
    private Drawable m1;
    private Drawable n1;
    private Drawable o1;
    private Drawable p1;
    private Drawable q1;
    private Drawable r1;
    private Drawable s1;
    private Drawable t1;
    private Drawable u1;
    private Drawable v1;
    private Drawable w1;
    private Drawable x1;
    private Drawable y1;
    private Drawable z1;

    public b(Context context, TextView textView, AttributeSet attributeSet) {
        super(context, textView, attributeSet);
        this.V0 = null;
        this.m1 = null;
        this.s1 = null;
        this.y1 = null;
        this.E1 = null;
        this.K1 = 0;
        this.L1 = 0;
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = 0;
        this.Q1 = new int[6][];
        this.S1 = false;
        this.T1 = false;
        this.U1 = false;
        this.V1 = false;
        this.W1 = false;
        h(context, attributeSet);
    }

    private void D(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.f1, this.e1);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.h1, this.g1);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.j1, this.i1);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.l1, this.k1);
        }
        boolean zK = a.k();
        TextView textView = this.S0;
        Drawable drawable5 = zK ? drawable2 : drawable;
        if (!zK) {
            drawable = drawable2;
        }
        textView.setCompoundDrawables(drawable5, drawable3, drawable, drawable4);
    }

    private void F() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        if (this.e1 == 0 && this.f1 == 0 && (drawable5 = this.m1) != null) {
            this.f1 = drawable5.getIntrinsicWidth();
            this.e1 = this.m1.getIntrinsicHeight();
        }
        if (this.g1 == 0 && this.h1 == 0 && (drawable4 = this.E1) != null) {
            this.h1 = drawable4.getIntrinsicWidth();
            this.g1 = this.E1.getIntrinsicHeight();
        }
        if (this.i1 == 0 && this.j1 == 0 && (drawable3 = this.s1) != null) {
            this.j1 = drawable3.getIntrinsicWidth();
            this.i1 = this.s1.getIntrinsicHeight();
        }
        if (this.k1 == 0 && this.l1 == 0 && (drawable2 = this.y1) != null) {
            this.l1 = drawable2.getIntrinsicWidth();
            this.k1 = this.y1.getIntrinsicHeight();
        }
        if (this.b1 == 0 && this.c1 == 0 && (drawable = this.V0) != null) {
            this.c1 = drawable.getIntrinsicWidth();
            this.b1 = this.V0.getIntrinsicHeight();
        }
        if (B()) {
            I(this.V0, this.c1, this.b1, this.d1);
        } else {
            D(this.m1, this.E1, this.s1, this.y1);
        }
    }

    private void G() {
        TextView textView;
        if (!this.S1 || (textView = this.S0) == null || textView.getWidth() == 0) {
            return;
        }
        int compoundDrawablePadding = this.S0.getCompoundDrawablePadding();
        int i = this.m1 != null ? compoundDrawablePadding : 0;
        if (this.E1 != null) {
            i += compoundDrawablePadding;
        }
        int i2 = i;
        int i3 = this.s1 != null ? compoundDrawablePadding : 0;
        if (this.y1 != null) {
            i3 += compoundDrawablePadding;
        }
        int i4 = i3;
        int i5 = this.f1 + this.h1;
        int i10 = this.i1 + this.k1;
        int width = ((int) ((this.S0.getWidth() - (this.X1 + this.Y1)) - ((c.a().c((TextView) this.S0, i5, this.X1, this.Y1, i2) + i5) + i2))) / 2;
        if (width < 0) {
            width = 0;
        }
        int height = ((int) ((this.S0.getHeight() - (this.Z1 + this.a2)) - ((c.a().b((TextView) this.S0, i10, this.Z1, this.a2, i4) + i10) + i4))) / 2;
        int i11 = height >= 0 ? height : 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.S0.getWidth());
        sb2.append(this.S0.getHeight());
        sb2.append(width);
        sb2.append(this.X1);
        sb2.append(i11);
        sb2.append(this.Z1);
        sb2.append(width);
        sb2.append(this.Y1);
        sb2.append(i11);
        sb2.append(this.a2);
        String string = sb2.toString();
        if (string.equals(this.c2)) {
            return;
        }
        this.c2 = string;
        this.S0.setPadding(this.X1 + width, this.Z1 + i11, width + this.Y1, i11 + this.a2);
    }

    private void I(Drawable drawable, int i, int i2, int i3) {
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
        if (a.k()) {
            TextView textView = this.S0;
            Drawable drawable2 = i3 == 3 ? drawable : null;
            Drawable drawable3 = i3 == 2 ? drawable : null;
            Drawable drawable4 = i3 == 1 ? drawable : null;
            if (i3 != 4) {
                drawable = null;
            }
            textView.setCompoundDrawables(drawable2, drawable3, drawable4, drawable);
            return;
        }
        TextView textView2 = this.S0;
        Drawable drawable5 = i3 == 1 ? drawable : null;
        Drawable drawable6 = i3 == 2 ? drawable : null;
        Drawable drawable7 = i3 == 3 ? drawable : null;
        if (i3 != 4) {
            drawable = null;
        }
        textView2.setCompoundDrawables(drawable5, drawable6, drawable7, drawable);
    }

    private void J() {
        TextView textView;
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.S1 || (textView = this.S0) == null || textView.getWidth() == 0) {
            return;
        }
        int compoundDrawablePadding = this.S0.getCompoundDrawablePadding();
        int i5 = this.c1;
        int i10 = this.b1;
        int i11 = this.d1;
        if (i11 == 1 || i11 == 3) {
            i = 0;
            i2 = 0;
        } else {
            i2 = compoundDrawablePadding;
            i = i10;
        }
        if (i11 == 2 || i11 == 4) {
            i3 = 0;
            i4 = 0;
        } else {
            i4 = compoundDrawablePadding;
            i3 = i5;
        }
        int width = ((int) ((this.S0.getWidth() - (this.X1 + this.Y1)) - ((c.a().c((TextView) this.S0, i3, this.X1, this.Y1, i4) + i3) + i4))) / 2;
        if (width < 0) {
            width = 0;
        }
        int height = ((int) ((this.S0.getHeight() - (this.Z1 + this.a2)) - ((c.a().b((TextView) this.S0, i, this.Z1, this.a2, i2) + i) + i2))) / 2;
        int i12 = height >= 0 ? height : 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.S0.getWidth());
        sb2.append(this.S0.getHeight());
        sb2.append(width);
        sb2.append(this.X1);
        sb2.append(i12);
        sb2.append(this.Z1);
        sb2.append(width);
        sb2.append(this.Y1);
        sb2.append(i12);
        sb2.append(this.a2);
        String string = sb2.toString();
        if (string.equals(this.b2)) {
            return;
        }
        this.b2 = string;
        this.S0.setPadding(this.X1 + width, this.Z1 + i12, width + this.Y1, i12 + this.a2);
    }

    private void L() {
        if (TextUtils.isEmpty(this.R1)) {
            return;
        }
        this.S0.setTypeface(Typeface.createFromAsset(this.B0.getAssets(), this.R1));
    }

    private void h(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            u();
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, be.a.C0);
        this.n1 = z(context, typedArrayObtainStyledAttributes, be.a.U0);
        this.o1 = z(context, typedArrayObtainStyledAttributes, be.a.Y0);
        this.p1 = z(context, typedArrayObtainStyledAttributes, be.a.l1);
        this.q1 = z(context, typedArrayObtainStyledAttributes, be.a.c1);
        this.r1 = z(context, typedArrayObtainStyledAttributes, be.a.K0);
        this.F1 = z(context, typedArrayObtainStyledAttributes, be.a.V0);
        this.G1 = z(context, typedArrayObtainStyledAttributes, be.a.Z0);
        this.H1 = z(context, typedArrayObtainStyledAttributes, be.a.m1);
        this.I1 = z(context, typedArrayObtainStyledAttributes, be.a.d1);
        this.J1 = z(context, typedArrayObtainStyledAttributes, be.a.L0);
        this.t1 = z(context, typedArrayObtainStyledAttributes, be.a.W0);
        this.u1 = z(context, typedArrayObtainStyledAttributes, be.a.a1);
        this.v1 = z(context, typedArrayObtainStyledAttributes, be.a.n1);
        this.w1 = z(context, typedArrayObtainStyledAttributes, be.a.e1);
        this.x1 = z(context, typedArrayObtainStyledAttributes, be.a.M0);
        this.z1 = z(context, typedArrayObtainStyledAttributes, be.a.T0);
        this.A1 = z(context, typedArrayObtainStyledAttributes, be.a.X0);
        this.B1 = z(context, typedArrayObtainStyledAttributes, be.a.k1);
        this.C1 = z(context, typedArrayObtainStyledAttributes, be.a.b1);
        this.D1 = z(context, typedArrayObtainStyledAttributes, be.a.J0);
        Drawable drawableZ = z(context, typedArrayObtainStyledAttributes, be.a.F0);
        Drawable drawableZ2 = z(context, typedArrayObtainStyledAttributes, be.a.G0);
        Drawable drawableZ3 = z(context, typedArrayObtainStyledAttributes, be.a.D0);
        Drawable drawableZ4 = z(context, typedArrayObtainStyledAttributes, be.a.E0);
        Drawable drawableZ5 = z(context, typedArrayObtainStyledAttributes, be.a.H0);
        Drawable drawableZ6 = z(context, typedArrayObtainStyledAttributes, be.a.I0);
        this.W0 = z(context, typedArrayObtainStyledAttributes, be.a.g1);
        this.X0 = z(context, typedArrayObtainStyledAttributes, be.a.h1);
        this.Y0 = z(context, typedArrayObtainStyledAttributes, be.a.j1);
        this.Z0 = z(context, typedArrayObtainStyledAttributes, be.a.i1);
        this.a1 = z(context, typedArrayObtainStyledAttributes, be.a.f1);
        if (a.k()) {
            if (drawableZ6 != null) {
                drawableZ = drawableZ6;
            }
            if (drawableZ5 != null) {
                drawableZ2 = drawableZ5;
            }
        } else {
            if (drawableZ5 != null) {
                drawableZ = drawableZ5;
            }
            if (drawableZ6 != null) {
                drawableZ2 = drawableZ6;
            }
        }
        if (drawableZ != null) {
            this.n1 = drawableZ;
        }
        if (drawableZ2 != null) {
            this.F1 = drawableZ2;
        }
        if (drawableZ3 != null) {
            this.t1 = drawableZ3;
        }
        if (drawableZ4 != null) {
            this.z1 = drawableZ4;
        }
        this.f1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.q1, 0);
        this.e1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.Q0, 0);
        this.h1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.r1, 0);
        this.g1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.R0, 0);
        this.l1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.p1, 0);
        this.k1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.P0, 0);
        this.j1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.s1, 0);
        this.i1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.S0, 0);
        this.c1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.o1, 0);
        this.b1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(be.a.O0, 0);
        this.d1 = typedArrayObtainStyledAttributes.getInt(be.a.N0, 1);
        this.K1 = typedArrayObtainStyledAttributes.getColor(be.a.v1, this.S0.getCurrentTextColor());
        this.L1 = typedArrayObtainStyledAttributes.getColor(be.a.w1, 0);
        this.M1 = typedArrayObtainStyledAttributes.getColor(be.a.y1, 0);
        this.N1 = typedArrayObtainStyledAttributes.getColor(be.a.x1, 0);
        this.O1 = typedArrayObtainStyledAttributes.getColor(be.a.u1, 0);
        this.R1 = typedArrayObtainStyledAttributes.getString(be.a.z1);
        this.S1 = typedArrayObtainStyledAttributes.getBoolean(be.a.t1, false);
        typedArrayObtainStyledAttributes.recycle();
        u();
    }

    private void u() {
        if (!this.S0.isEnabled()) {
            this.V0 = this.Y0;
            this.m1 = this.p1;
            this.E1 = this.H1;
            this.s1 = this.v1;
            this.y1 = this.B1;
        } else if (this.S0.isSelected()) {
            this.V0 = this.Z0;
            this.m1 = this.q1;
            this.E1 = this.I1;
            this.s1 = this.w1;
            this.y1 = this.C1;
        } else if (A()) {
            this.V0 = this.a1;
            this.m1 = this.r1;
            this.E1 = this.J1;
            this.s1 = this.x1;
            this.y1 = this.D1;
        } else {
            this.V0 = this.W0;
            this.m1 = this.n1;
            this.E1 = this.F1;
            this.s1 = this.t1;
            this.y1 = this.z1;
        }
        int[][] iArr = this.Q1;
        iArr[0] = new int[]{-16842910};
        iArr[1] = new int[]{R.attr.state_focused};
        iArr[2] = new int[]{R.attr.state_pressed};
        iArr[3] = new int[]{R.attr.state_checked};
        iArr[4] = new int[]{R.attr.state_selected};
        iArr[5] = new int[]{R.attr.state_enabled};
        v(true);
        K();
        F();
        L();
    }

    private void v(boolean z) {
        if (z) {
            this.T1 = this.L1 != 0;
            this.U1 = this.M1 != 0;
            this.V1 = this.N1 != 0;
            this.W1 = this.O1 != 0;
        }
        if (!this.T1) {
            this.L1 = this.K1;
        }
        if (!this.U1) {
            this.M1 = this.K1;
        }
        if (!this.V1) {
            this.N1 = this.K1;
        }
        if (this.W1) {
            return;
        }
        this.O1 = this.K1;
    }

    private Drawable z(Context context, TypedArray typedArray, int i) {
        return typedArray.getDrawable(i);
    }

    protected boolean A() {
        return false;
    }

    protected boolean B() {
        return (this.W0 == null && this.X0 == null && this.Y0 == null && this.Z0 == null && this.a1 == null) ? false : true;
    }

    public void C(MotionEvent motionEvent) {
        if (!this.S0.isEnabled() || A() || this.S0.isSelected()) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            Drawable drawable = this.o1;
            if (drawable != null) {
                this.m1 = drawable;
            }
            Drawable drawable2 = this.G1;
            if (drawable2 != null) {
                this.E1 = drawable2;
            }
            Drawable drawable3 = this.u1;
            if (drawable3 != null) {
                this.s1 = drawable3;
            }
            Drawable drawable4 = this.A1;
            if (drawable4 != null) {
                this.y1 = drawable4;
            }
            Drawable drawable5 = this.X0;
            if (drawable5 != null) {
                this.V0 = drawable5;
            }
            F();
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (j((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    this.m1 = this.n1;
                    this.E1 = this.F1;
                    this.s1 = this.t1;
                    this.y1 = this.z1;
                    this.V0 = this.W0;
                    F();
                    return;
                }
                return;
            }
            if (action != 3) {
                return;
            }
        }
        this.m1 = this.n1;
        this.E1 = this.F1;
        this.s1 = this.t1;
        this.y1 = this.z1;
        this.V0 = this.W0;
        F();
    }

    public void E(boolean z) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        if (z || (drawable = this.p1) == null) {
            drawable = this.n1;
        }
        this.m1 = drawable;
        if (z || (drawable2 = this.H1) == null) {
            drawable2 = this.F1;
        }
        this.E1 = drawable2;
        if (z || (drawable3 = this.v1) == null) {
            drawable3 = this.t1;
        }
        this.s1 = drawable3;
        if (z || (drawable4 = this.B1) == null) {
            drawable4 = this.z1;
        }
        this.y1 = drawable4;
        if (z || (drawable5 = this.Y0) == null) {
            drawable5 = this.W0;
        }
        this.V0 = drawable5;
        F();
    }

    public void H(boolean z) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        if (this.S0.isEnabled()) {
            if (!z || (drawable = this.q1) == null) {
                drawable = this.n1;
            }
            this.m1 = drawable;
            if (!z || (drawable2 = this.I1) == null) {
                drawable2 = this.F1;
            }
            this.E1 = drawable2;
            if (!z || (drawable3 = this.w1) == null) {
                drawable3 = this.t1;
            }
            this.s1 = drawable3;
            if (!z || (drawable4 = this.C1) == null) {
                drawable4 = this.z1;
            }
            this.y1 = drawable4;
            if (!z || (drawable5 = this.Z0) == null) {
                drawable5 = this.W0;
            }
            this.V0 = drawable5;
            F();
        }
    }

    protected void K() {
        int i = this.M1;
        int i2 = this.L1;
        ColorStateList colorStateList = new ColorStateList(this.Q1, new int[]{i, i2, i2, this.O1, this.N1, this.K1});
        this.P1 = colorStateList;
        this.S0.setTextColor(colorStateList);
    }

    @Override // de.a
    public void onGlobalLayout() {
        super.onGlobalLayout();
        this.X1 = this.S0.getPaddingLeft();
        this.Y1 = this.S0.getPaddingRight();
        this.Z1 = this.S0.getPaddingTop();
        this.a2 = this.S0.getPaddingBottom();
    }

    public void y() {
        if (B()) {
            J();
        } else {
            G();
        }
    }
}