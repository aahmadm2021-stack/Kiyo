package com.kiyo.mobile.room.avroom.widget.redpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class LuckyBagTypeView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.RadioGroup a;
    private android.widget.RadioButton b;
    private android.widget.RadioButton c;
    private android.widget.RadioButton d;
    private android.widget.RadioButton e;
    private String f;
    private java.util.List g;
    private final String h;
    private com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView$a i;

    public LuckyBagTypeView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LuckyBagTypeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.f = "";
        ArrayList p1 = new ArrayList();
        this.g = p1;
        this.h = "LuckyBagTypeView";
        LayoutInflater p0 = LayoutInflater.from(p0);
        p0.inflate(R.layout.layout_widget_lucky_bag_type, this, 1);
        View p0 = this.findViewById(R.id.rgp);
        t.e(p0, "findViewById(...)");
        this.a = ((RadioGroup) p0);
        f p2 = new f(this);
        ((RadioGroup) p0).setOnCheckedChangeListener(p2);
        View p0 = this.findViewById(R.id.rb_first);
        t.e(p0, "findViewById(...)");
        this.b = ((RadioButton) p0);
        View p0 = this.findViewById(R.id.rb_second);
        t.e(p0, "findViewById(...)");
        this.c = ((RadioButton) p0);
        View p0 = this.findViewById(R.id.rb_third);
        t.e(p0, "findViewById(...)");
        this.d = ((RadioButton) p0);
        View p0 = this.findViewById(R.id.rb_four);
        t.e(p0, "findViewById(...)");
        this.e = ((RadioButton) p0);
    }

    public LuckyBagTypeView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView p0, android.widget.RadioGroup p1, int p2) {
        LuckyBagTypeView.l(p0, p1, p2);
    }

    private static final void l(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView p0, android.widget.RadioGroup p1, int p2) {
        t.f(p0, "this$0");
        p0.m(p2);
    }

    private final void m(int p0) {
        if (((Collection) this.g) != 0) {
            boolean v0 = ((Collection) this.g).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            switch (p0) {
                case 2131297667: /* branch -> @0x3c */ break;
                case 2131297668: /* branch -> @0x30 */ break;
                case 2131297670: /* branch -> @0x25 */ break;
                case 2131297675: /* branch -> @0x19 */ break;
            }
            Object p0 = this.g.get(2);
            this.f = ((String) p0);
            Object p0 = this.g.get(1);
            this.f = ((String) p0);
            Object p0 = this.g.get(3);
            this.f = ((String) p0);
            Object p0 = this.g.get(0);
            this.f = ((String) p0);
            StringBuilder v1 = new StringBuilder();
            v1.append("selectData >> ");
            v1.append(this.f);
            String v0 = v1.toString();
            LogUtil.d(this.h, v0);
            if (this.i != 0) {
                this.i.a(this.f);
            }
            return;
        }
    }

    public final String getSelectData() {
        return this.f;
    }

    public final void setOnItemSelectListener(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagTypeView$a p0) {
        t.f(p0, "listener");
        this.i = p0;
    }

    // Signature: (Ljava/util/List<Ljava/lang/String;>;)V
    public final void setupLuckyBagTypeView(java.util.List p0) {
        if (p0 != 0) {
            int v0 = p0.size();
            if (v0 < 4) {
                return;
            }
            Object v1 = p0.get(0);
            this.f = ((String) v1);
            Iterator v1 = p0.iterator();
            boolean v2 = v1.hasNext();
            if (v2 != 0) {
                Object v3 = v1.next();
                StringBuilder v5 = new StringBuilder();
                v5.append("index = ");
                v5.append(0);
                v5.append(" ; value = ");
                v5.append(((String) v3));
                String v5 = v5.toString();
                LogUtil.d(this.h, v5);
                if (0 != 0) {
                    if (0 != 1) {
                        if (0 != 2) {
                            if (0 != 3) {
                            } else {
                                this.e.setText(((String) v3));
                                this.d.setText(((String) v3));
                                this.c.setText(((String) v3));
                                this.b.setText(((String) v3));
                            }
                            // loop back -> :goto_17
                            this.g = p0;
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: LuckyBagTypeView$a ===
    // Source file: SourceFile
    public abstract interface LuckyBagTypeView$a {
        public abstract void a(String p0);

    }
}
