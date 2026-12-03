package com.ruffian.library.widget;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import z8.b;

// Source file: SourceFile
// Generic Signature: Landroidx/appcompat/widget/AppCompatTextView;
public class RTextView extends androidx.appcompat.widget.AppCompatTextView {
    private z8.b a;

    public RTextView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
        b v0 = new b(p0, this, p1);
        this.a = v0;
    }

    public z8.a getHelper() {
        b v0 = this.getHelper();
        return v0;
    }

    public z8.b getHelper() {
        return this.a;
    }

    protected void onDraw(android.graphics.Canvas p0) {
        this.onDraw(p0);
        if (this.a != 0) {
            this.a.y();
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (this.a != 0) {
            this.a.C(p0);
        }
        boolean p0 = this.onTouchEvent(p0);
        return p0;
    }

    public void setEnabled(boolean p0) {
        this.setEnabled(p0);
        if (this.a != 0) {
            this.a.E(p0);
        }
    }

    public void setSelected(boolean p0) {
        if (this.a != 0) {
            this.a.H(p0);
        }
        this.setSelected(p0);
    }

}