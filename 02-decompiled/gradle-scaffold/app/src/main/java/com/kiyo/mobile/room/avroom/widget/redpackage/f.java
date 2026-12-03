package com.kiyo.mobile.room.avroom.widget.redpackage;

// Source file: SourceFile
public final class f implements android.widget.RadioGroup$OnCheckedChangeListener {
    public final com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView a;

    public f(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView p0) {
        super();
        this.a = p0;
    }

    public final void onCheckedChanged(android.widget.RadioGroup p0, int p1) {
        LuckyBagTypeView.k(this.a, p0, p1);
    }

}