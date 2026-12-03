package com.kiyo.mobile.ui.me.bills.adapter;

import android.view.View;
import androidx.core.content.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/kiyo/mobile/ui/me/bills/adapter/BillFilterPopupItemAdapter$a;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class BillFilterPopupItemAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private int a;

    public BillFilterPopupItemAdapter() {
        super(R.layout.layout_item_bill_filter);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((BillFilterPopupItemAdapter$a) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.kiyo.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter$a p1) {
        t.f(p0, "helper");
        t.f(p1, "item");
        int v0 = p1.a();
        if (v0 != 0) {
            BaseViewHolder v0 = p0.setGone(R.id.iv, 1);
            int v4 = p1.a();
            v0.setImageResource(R.id.iv, v4);
        } else {
            p0.setGone(R.id.iv, 0);
        }
        int p1 = p1.b();
        BaseViewHolder p1 = p0.setText(R.id.tv, p1);
        int v4 = p0.getAdapterPosition();
        if (this.a == v4) {
            int v3 = a.getColor(this.mContext, R.color.mm_theme);
        } else {
            int v3 = a.getColor(this.mContext, R.color.color_333333);
        }
        p1.setTextColor(R.id.tv, v3);
        View p1 = p0.getView(R.id.dtv_bg);
        int p0 = p0.getAdapterPosition();
        if (this.a == p0) {
        } else {
        }
        p1.setSelected(0);
    }

    public final void h(int p0) {
        this.a = p0;
        this.notifyItemChanged(this.a);
        this.notifyItemChanged(p0);
    }

    // === Inner / Anonymous Class: BillFilterPopupItemAdapter$a ===
    // Source file: SourceFile
    public final class BillFilterPopupItemAdapter$a {
        private int a;
        private int b;
        private int c;

        public BillFilterPopupItemAdapter$a(int p0, int p1, int p2) {
            super();
            this.a = p0;
            this.b = p1;
            this.c = p2;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.a;
        }

        public boolean equals(Object p0) {
            if (this == p0) {
                return 1;
            }
            if ((p0 instanceof BillFilterPopupItemAdapter$a) == 0) {
                return 0;
            }
            if (this.a != ((BillFilterPopupItemAdapter$a) p0).a) {
                return 0;
            }
            if (this.b != ((BillFilterPopupItemAdapter$a) p0).b) {
                return 0;
            }
            if (this.c != ((BillFilterPopupItemAdapter$a) p0).c) {
                return 0;
            }
            return 1;
        }

        public int hashCode() {
            return ((((this.a * 31) + this.b) * 31) + this.c);
        }

        public String toString() {
            StringBuilder v3 = new StringBuilder();
            v3.append("FilterItemBean(value=");
            v3.append(this.a);
            v3.append(", stringRes=");
            v3.append(this.b);
            v3.append(", imageRes=");
            v3.append(this.c);
            v3.append(")");
            String v0 = v3.toString();
            return v0;
        }

    }
}
