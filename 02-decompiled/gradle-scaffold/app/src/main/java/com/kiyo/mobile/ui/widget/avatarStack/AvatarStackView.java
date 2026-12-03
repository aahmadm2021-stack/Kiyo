package com.kiyo.mobile.ui.widget.avatarStack;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import fb.a;
import io.reactivex.disposables.b;
import java.util.Collection;
import kotlin.jvm.internal.t;
import wa.m;
import wa.r;
import wa.s;
import ya.a;

// Source file: SourceFile
public final class AvatarStackView extends androidx.recyclerview.widget.RecyclerView {
    private com.kiyo.mobile.ui.widget.avatarStack.AvatarStackAdapter a;

    public AvatarStackView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public AvatarStackView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        a p1 = new a(this);
        this.setOnTouchListener(p1);
        LinearLayoutManager p1 = new LinearLayoutManager(p0, 0, 0);
        this.setLayoutManager(p1);
        RecyclerView$ItemAnimator p0 = this.getItemAnimator();
        if (p0 != 0) {
            if ((p0 instanceof DefaultItemAnimator) != 0) {
            } else {
            }
            if (0 == 0) {
            } else {
                0.setSupportsChangeAnimations(0);
            }
        }
        AvatarStackAdapter p0 = new AvatarStackAdapter();
        this.a = p0;
        this.setAdapter(p0);
        this.setHasFixedSize(1);
    }

    public AvatarStackView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void a(com.kiyo.mobile.ui.widget.avatarStack.AvatarStackView p0, java.util.List p1) {
        AvatarStackView.d(p0, p1);
    }

    public static boolean b(com.kiyo.mobile.ui.widget.avatarStack.AvatarStackView p0, android.view.View p1, android.view.MotionEvent p2) {
        boolean p0 = AvatarStackView.c(p0, p1, p2);
        return p0;
    }

    private static final boolean c(com.kiyo.mobile.ui.widget.avatarStack.AvatarStackView p0, android.view.View p1, android.view.MotionEvent p2) {
        t.f(p0, "this$0");
        ViewParent p0 = p0.getParent();
        if ((p0 instanceof ViewGroup) != 0) {
        } else {
        }
        if (0 != 0) {
            boolean p0 = 0.onTouchEvent(p2);
        } else {
        }
        return 0;
    }

    private static final void d(com.kiyo.mobile.ui.widget.avatarStack.AvatarStackView p0, java.util.List p1) {
        t.f(p0, "this$0");
        if (p0.a != 0) {
            p0.a.setNewData(p1);
        }
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;>;)V
    public final void setupAvatarStackView(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                if (this.a != 0) {
                    this.a.setNewData(0);
                }
            } else {
                m p0 = m.j(((Iterable) this.a));
                m p0 = p0.y(3, v3);
                r v0 = a.b();
                m p0 = p0.x(v0);
                s p0 = p0.C();
                r v0 = a.c();
                s p0 = p0.e(v0);
                b v0 = new b(this);
                p0.f(v0);
            }
            this.setVisibility(8);
        }
    }

}