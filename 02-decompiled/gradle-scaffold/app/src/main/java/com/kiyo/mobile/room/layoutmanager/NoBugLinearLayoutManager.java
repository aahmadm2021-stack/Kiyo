package com.kiyo.mobile.room.layoutmanager;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public class NoBugLinearLayoutManager extends androidx.recyclerview.widget.LinearLayoutManager {
    public NoBugLinearLayoutManager(android.content.Context p0) {
        t.f(p0, "context");
        this.<init>(p0, 0, 0, 6, 0);
    }

    public NoBugLinearLayoutManager(android.content.Context p0, int p1, boolean p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
    }

    public NoBugLinearLayoutManager(android.content.Context p0, int p1, boolean p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 1, 0);
    }

    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        try {
            this.onLayoutChildren(p0, p1);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

}