package com.kiyo.mobile.ui.home.adpater;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.x;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class d extends androidx.fragment.app.x {
    private final java.util.List h;

    public d(androidx.fragment.app.FragmentManager p0, java.util.List p1) {
        t.f(p0, "fragmentManager");
        t.f(p1, "tabs");
        super(p0);
        this.h = p1;
    }

    public androidx.fragment.app.Fragment a(int p0) {
        Object p0 = this.h.get(p0);
        return ((Fragment) p0);
    }

    public int getCount() {
        int v0 = this.h.size();
        return v0;
    }

}