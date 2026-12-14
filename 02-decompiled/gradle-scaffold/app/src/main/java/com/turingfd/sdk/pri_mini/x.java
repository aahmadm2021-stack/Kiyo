package com.turingfd.sdk.pri_mini;

import android.content.Context;

public class x implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0.a b;

    public x(d0.a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    public void run() {
        Context context;
        synchronized (l4.class) {
            context = l4.a;
        }
        if (!d.d(context)) {
            return;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.b.a;
            if (i >= strArr.length) {
                return;
            }
            try {
                c0.a aVar = new c0.a(strArr[i]);
                int i2 = this.a;
                if (i2 > 0) {
                    aVar.d = i2;
                }
                if (i2 > 0) {
                    aVar.e = i2;
                }
                c0 c0Var = new c0(aVar);
                e0.a(c0Var, c0Var.b, c0Var.d);
                this.b.b = i;
                return;
            } catch (Throwable unused) {
                i++;
            }
        }
    }
}