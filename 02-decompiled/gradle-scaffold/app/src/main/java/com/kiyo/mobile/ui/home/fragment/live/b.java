package com.kiyo.mobile.ui.home.fragment.live;

// Source file: SourceFile
public final class b implements Runnable {
    public final com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment a;

    public b(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0) {
        super();
        this.a = p0;
    }

    public final void run() {
        LiveSubPagerFragment.S3(this.a);
    }

}