package com.kiyo.mobile.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import c9.a;
import com.kiyo.mobile.R;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class PrettyIDView extends androidx.appcompat.widget.AppCompatTextView {
    private int a;
    private int b;
    private boolean c;

    public PrettyIDView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        this.a = -16777216;
        this.b = -1;
        if (p1 != 0) {
            TypedArray p0 = p0.obtainStyledAttributes(p1, a.M1);
            t.e(p0, "obtainStyledAttributes(...)");
            int p1 = p0.getColor(2, -16777216);
            this.a = p1;
            int v0 = p0.getColor(0, -1);
            this.b = v0;
            boolean p1 = p0.getBoolean(1, 0);
            this.c = p1;
            p0.recycle();
        }
    }

    public final void h(Long p0, boolean p1, Integer p2) {
        if (p1 != 0) {
            if (p2 != 0) {
                if (this.c != 0) {
                    int v3 = p2.intValue();
                    if (v3 >= 0) {
                        if (v3 < 10) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                            if (10 <= v3) {
                                if (v3 < 13) {
                                } else {
                                }
                                if (0 != 0) {
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_1);
                                } else {
                                if (13 <= v3) {
                                if (v3 >= 16) { /* -> :cond_51 */ }
                                } else {
                                }
                                if (0 != 0) {
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_2);
                                } else {
                                if (16 > v3) { /* -> :cond_64 */ }
                                if (v3 >= 19) { /* -> :cond_64 */ }
                                if (0 == 0) { /* -> :cond_70 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_3);
                                if (19 > v3) { /* -> :cond_77 */ }
                                if (v3 >= 21) { /* -> :cond_77 */ }
                                if (0 == 0) { /* -> :cond_83 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_4);
                                if (21 > v3) { /* -> :cond_8a */ }
                                if (v3 >= 24) { /* -> :cond_8a */ }
                                if (0 == 0) { /* -> :cond_96 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_5);
                                if (24 > v3) { /* -> :cond_9d */ }
                                if (v3 >= 30) { /* -> :cond_9d */ }
                                if (0 == 0) { /* -> :cond_a9 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_6);
                                if (30 > v3) { /* -> :cond_b0 */ }
                                if (v3 >= 38) { /* -> :cond_b0 */ }
                                if (0 == 0) { /* -> :cond_bc */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_7);
                                if (38 > v3) { /* -> :cond_c3 */ }
                                if (v3 >= 44) { /* -> :cond_c3 */ }
                                if (0 == 0) { /* -> :cond_cf */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_8);
                                if (44 > v3) { /* -> :cond_d6 */ }
                                if (v3 >= 52) { /* -> :cond_d6 */ }
                                if (0 == 0) { /* -> :cond_e2 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_9);
                                if (52 > v3) { /* -> :cond_e9 */ }
                                if (v3 >= 59) { /* -> :cond_e9 */ }
                                if (0 == 0) { /* -> :cond_f5 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_10);
                                if (59 > v3) { /* -> :cond_fa */ }
                                if (v3 >= 71) { /* -> :cond_fa */ }
                                if (0 == 0) { /* -> :cond_107 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_11);
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_small_level_12);
                                int v3 = p2.intValue();
                                if (v3 < 0) { /* -> :cond_11b */ }
                                if (v3 >= 0) { /* -> :cond_11b */ }
                                if (0 == 0) { /* -> :cond_121 */ }
                                if (0 > v3) { /* -> :cond_128 */ }
                                if (v3 >= 0) { /* -> :cond_128 */ }
                                if (0 == 0) { /* -> :cond_134 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_1);
                                if (0 > v3) { /* -> :cond_13b */ }
                                if (v3 >= 0) { /* -> :cond_13b */ }
                                if (0 == 0) { /* -> :cond_147 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_2);
                                if (0 > v3) { /* -> :cond_14e */ }
                                if (v3 >= 0) { /* -> :cond_14e */ }
                                if (0 == 0) { /* -> :cond_15a */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_3);
                                if (0 > v3) { /* -> :cond_161 */ }
                                if (v3 >= 0) { /* -> :cond_161 */ }
                                if (0 == 0) { /* -> :cond_16d */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_4);
                                if (0 > v3) { /* -> :cond_174 */ }
                                if (v3 >= 0) { /* -> :cond_174 */ }
                                if (0 == 0) { /* -> :cond_180 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_5);
                                if (0 > v3) { /* -> :cond_187 */ }
                                if (v3 >= 0) { /* -> :cond_187 */ }
                                if (0 == 0) { /* -> :cond_193 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_6);
                                if (0 > v3) { /* -> :cond_19a */ }
                                if (v3 >= 0) { /* -> :cond_19a */ }
                                if (0 == 0) { /* -> :cond_1a5 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_7);
                                if (0 > v3) { /* -> :cond_1ac */ }
                                if (v3 >= 0) { /* -> :cond_1ac */ }
                                if (0 == 0) { /* -> :cond_1b7 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_8);
                                if (0 > v3) { /* -> :cond_1be */ }
                                if (v3 >= 0) { /* -> :cond_1be */ }
                                if (0 == 0) { /* -> :cond_1c9 */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_9);
                                if (0 > v3) { /* -> :cond_1d0 */ }
                                if (v3 >= 59) { /* -> :cond_1d0 */ }
                                if (0 == 0) { /* -> :cond_1db */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_10);
                                if (59 > v3) { /* -> :cond_1e0 */ }
                                if (v3 >= 71) { /* -> :cond_1e0 */ }
                                if (0 == 0) { /* -> :cond_1ec */ }
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_11);
                                Integer v3 = Integer.valueOf(R.drawable.pretty_id_level_12);
                                }
                                }
                                if (0 != 0) {
                                int v2 = 0.intValue();
                                if (p0 != 0) {
                                long v3 = p0.longValue();
                                String v3 = String.valueOf(v3, 71);
                                this.setText(v3);
                                }
                                this.setBackgroundResource(v2);
                                this.setTextColor(this.b);
                                }
                                if (v.a == 0) {
                                if (p0 != 0) {
                                long v2 = p0.longValue();
                                StringBuilder v4 = new StringBuilder();
                                v4.append("ID:");
                                v4.append(v2, v3);
                                String v2 = v4.toString();
                                this.setText(v2);
                                }
                                this.setBackgroundResource(0);
                                this.setPadding(0, 0, 0, 0);
                                this.setTextColor(this.a);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

}