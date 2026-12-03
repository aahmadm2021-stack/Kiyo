package com.hi.dhl.binding;

import android.app.Fragment;
import kotlin.jvm.internal.t;
import mb.a;

// Source file: SourceFile
public final class d extends android.app.Fragment {
    private mb.a a;

    public d() {
        super();
    }

    public d(mb.a p0) {
        t.f(p0, "destroyed");
        super();
        this.a = p0;
    }

    public void onDestroy() {
        this.onDestroy();
        if (this.a == 0) {
        } else {
            this.a.invoke();
        }
        this.a = 0;
    }

}