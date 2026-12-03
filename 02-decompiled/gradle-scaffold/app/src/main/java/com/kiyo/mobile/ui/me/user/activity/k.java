package com.kiyo.mobile.ui.me.user.activity;

import com.tongdaxing.xchat_core.state.StateEvent;

// Source file: SourceFile
public abstract class k {
    public static final int[] a;

    static {
        StateEvent[] v0 = StateEvent.values();
        int v1 = StateEvent.ShowLoading.ordinal();
        new int[][v0.length][v1] = 1;
        int v1 = StateEvent.DismissLoading.ordinal();
        new int[][v0.length][v1] = 2;
        int v1 = StateEvent.DismissLoadingWithFinish.ordinal();
        new int[][v0.length][v1] = 3;
        int v1 = StateEvent.Toast.ordinal();
        new int[][v0.length][v1] = 4;
        int v1 = StateEvent.Finish.ordinal();
        new int[][v0.length][v1] = 5;
        int v1 = StateEvent.None.ordinal();
        new int[][v0.length][v1] = 6;
        k.a = new int[][v0.length];
    }

}