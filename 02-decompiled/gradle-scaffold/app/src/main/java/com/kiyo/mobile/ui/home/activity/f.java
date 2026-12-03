package com.kiyo.mobile.ui.home.activity;

// Source file: SourceFile
public final class f implements android.widget.PopupWindow$OnDismissListener {
    public final com.kiyo.mobile.ui.home.activity.RankListActivity a;

    public f(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
        super();
        this.a = p0;
    }

    public final void onDismiss() {
        RankListActivity$areasEasyPopup$2.a(this.a);
    }

}