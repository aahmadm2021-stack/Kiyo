package com.kiyo.mobile.room.layoutmanager;

import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public class NoBugGridLayoutManager extends androidx.recyclerview.widget.GridLayoutManager {
    public NoBugGridLayoutManager(android.content.Context p0, int p1, int p2, boolean p3) {
        t.f(p0, "context");
        super(p0, p1, p2, p3);
    }

    public NoBugGridLayoutManager(android.content.Context p0, int p1, int p2, boolean p3, int p4, kotlin.jvm.internal.o p5) {
        if ((p4 & 4) != 0) {
        }
        if ((p4 & 8) != 0) {
        }
        super(p0, p1, 1, 0);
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