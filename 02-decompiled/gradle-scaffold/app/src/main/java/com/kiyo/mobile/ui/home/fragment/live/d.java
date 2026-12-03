package com.kiyo.mobile.ui.home.fragment.live;

// Source file: SourceFile
public final class d implements com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener {
    public final com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment a;

    public d(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0) {
        super();
        this.a = p0;
    }

    public final void onOffsetChanged(com.google.android.material.appbar.AppBarLayout p0, int p1) {
        LiveSubPagerFragment.T3(this.a, p0, p1);
    }

}