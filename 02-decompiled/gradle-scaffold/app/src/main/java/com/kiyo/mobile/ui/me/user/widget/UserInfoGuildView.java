package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tongdaxing.erban.databinding.LayoutWidgetUserInfoGuildBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import h9.h;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class UserInfoGuildView extends androidx.constraintlayout.widget.ConstraintLayout {
    private final com.tongdaxing.erban.databinding.LayoutWidgetUserInfoGuildBinding a;

    public UserInfoGuildView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public UserInfoGuildView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetUserInfoGuildBinding p0 = LayoutWidgetUserInfoGuildBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
    }

    public UserInfoGuildView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void k(com.tongdaxing.xchat_core.bean.user.LaborInfo p0, boolean p1) {
        if (p0 != 0) {
            if (p1 == 0) {
                int v1 = p0.getStatus();
                if (v1 != 2) {
                    int v1 = p0.getStatus();
                    if (v1 != 4) {
                        int v1 = p0.getAuthStatus();
                        if (v1 == 2) {
                        } else {
                        } else {
                        }
                        if (1 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            c.n(this);
                            long v1 = 0.getId();
                            StringBuilder v3 = new StringBuilder();
                            v3.append("ID:");
                            v3.append(v1, 2);
                            String v1 = v3.toString();
                            this.a.tvGuildId.setText(v1);
                            String v1 = 0.getName();
                            this.a.tvGuildName.setText(v1);
                            String v2 = 0.getAvatar();
                            h.h(this.a.ivGuildHead, v2, 0, 0, 0, 14, 0);
                            f.h(this.a.ivGuildArrow, p1);
                        }
                        if (v.a == 0) {
                            c.i(this);
                        }
                    }
                }
            }
        }
    }

}