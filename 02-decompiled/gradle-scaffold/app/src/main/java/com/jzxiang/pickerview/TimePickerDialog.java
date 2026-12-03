package com.jzxiang.pickerview;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import f5.a;
import f5.b;
import f5.c;
import f5.d;
import f5.e;
import h5.b;
import i5.a;
import java.util.Calendar;
import k5.a;

// Source file: SourceFile
public class TimePickerDialog extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener {
    h5.b a;
    private f5.e b;
    private long c;

    public TimePickerDialog() {
        super();
    }

    static com.jzxiang.pickerview.TimePickerDialog P3(h5.b p0) {
        TimePickerDialog p0 = TimePickerDialog.S3(p0);
        return p0;
    }

    private void R3(h5.b p0) {
        this.a = p0;
    }

    private static com.jzxiang.pickerview.TimePickerDialog S3(h5.b p0) {
        TimePickerDialog v0 = new TimePickerDialog();
        v0.R3(p0);
        return v0;
    }

    android.view.View Q3() {
        Context v0 = this.getContext();
        LayoutInflater v0 = LayoutInflater.from(v0);
        View v0 = v0.inflate(c.a, 0);
        View v1 = v0.findViewById(b.f);
        ((TextView) v1).setOnClickListener(this);
        View v2 = v0.findViewById(b.g);
        ((TextView) v2).setOnClickListener(this);
        View v3 = v0.findViewById(b.h);
        View v4 = v0.findViewById(b.e);
        ((TextView) v3).setText(this.a.e);
        ((TextView) v1).setText(this.a.c);
        ((TextView) v2).setText(this.a.d);
        v4.setBackgroundColor(this.a.b);
        e v1 = new e(v0, this.a);
        this.b = v1;
        return v0;
    }

    void T3() {
        Calendar v0 = Calendar.getInstance();
        v0.clear();
        int v1 = this.b.e();
        v0.set(1, v1);
        int v1 = this.b.d();
        v0.set(2, (v1 - 1));
        int v1 = this.b.a();
        v0.set(5, v1);
        int v1 = this.b.b();
        v0.set(11, v1);
        int v1 = this.b.c();
        v0.set(12, v1);
        long v0 = v0.getTimeInMillis();
        this.c = v0;
        if (this.a.s != 0) {
            this.a.s.w(this, v0, v1);
        }
        this.dismiss();
    }

    public void onClick(android.view.View p0) {
        int p0 = p0.getId();
        if (p0 == b.f) {
            this.dismiss();
        } else {
            if (p0 == b.g) {
                this.T3();
            }
        }
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        FragmentActivity p0 = this.getActivity();
        Window p0 = p0.getWindow();
        p0.setSoftInputMode(3);
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p0) {
        FragmentActivity v0 = this.getActivity();
        Dialog p0 = new Dialog(v0, d.a);
        p0.requestWindowFeature(1);
        p0.setCancelable(1);
        p0.setCanceledOnTouchOutside(1);
        View v0 = this.Q3();
        p0.setContentView(v0);
        return p0;
    }

    public void onResume() {
        this.onResume();
        Resources v0 = this.getResources();
        int v0 = v0.getDimensionPixelSize(a.a);
        Dialog v1 = this.getDialog();
        Window v1 = v1.getWindow();
        v1.setLayout(-1, v0);
        v1.setGravity(80);
    }

    // === Inner / Anonymous Class: TimePickerDialog$a ===
    // Source file: SourceFile
    public class TimePickerDialog$a {
        h5.b a;

        public TimePickerDialog$a() {
            super();
            b v0 = new b();
            this.a = v0;
        }

        public com.jzxiang.pickerview.TimePickerDialog a() {
            TimePickerDialog v0 = TimePickerDialog.P3(this.a);
            return v0;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a b(k5.a p0) {
            this.a.s = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a c(String p0) {
            this.a.c = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a d(long p0) {
            a v1 = new a(p0, p1);
            this.a.r = v1;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a e(boolean p0) {
            this.a.j = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a f(String p0) {
            this.a.m = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a g(long p0) {
            a v1 = new a(p0, p1);
            this.a.q = v1;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a h(long p0) {
            a v1 = new a(p0, p1);
            this.a.p = v1;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a i(String p0) {
            this.a.l = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a j(String p0) {
            this.a.d = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a k(int p0) {
            this.a.b = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a l(String p0) {
            this.a.e = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a m(com.jzxiang.pickerview.data.Type p0) {
            this.a.a = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a n(int p0) {
            this.a.g = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a o(int p0) {
            this.a.h = p0;
            return this;
        }

        public com.jzxiang.pickerview.TimePickerDialog$a p(String p0) {
            this.a.k = p0;
            return this;
        }

    }
}
