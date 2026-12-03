package com.kiyo.mobile.room.gift.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.blankj.utilcode.util.g;
import com.blankj.utilcode.util.z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.gift.adapter.GiftAvatarAdapter;
import com.kiyo.mobile.room.gift.constants.GiftRvModel;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.databinding.LayoutWidgetGiftAvatarBinding;
import com.tongdaxing.xchat_core.bean.room.MicMemberInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class GiftAvatarView extends androidx.constraintlayout.widget.ConstraintLayout implements com.kiyo.mobile.room.gift.adapter.b {
    private com.tongdaxing.erban.databinding.LayoutWidgetGiftAvatarBinding a;
    private com.kiyo.mobile.room.gift.adapter.GiftAvatarAdapter b;

    public GiftAvatarView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GiftAvatarView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetGiftAvatarBinding p1 = LayoutWidgetGiftAvatarBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.a = p1;
        GiftAvatarAdapter p1 = new GiftAvatarAdapter();
        p1.n(this);
        this.b = p1;
        NoBugLinearLayoutManager v0 = new NoBugLinearLayoutManager(p0, 0, 0);
        this.a.avatarList.setLayoutManager(v0);
        RecyclerView$ItemAnimator p0 = this.a.avatarList.getItemAnimator();
        if ((p0 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        this.a.avatarList.setAdapter(this.b);
        this.a.avatarList.setHasFixedSize(1);
        a p1 = new a(this);
        this.a.tvGiftAll.setOnClickListener(p1);
    }

    public GiftAvatarView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void k(com.kiyo.mobile.room.gift.widget.GiftAvatarView p0, android.view.View p1) {
        GiftAvatarView.l(p0, p1);
    }

    private static final void l(com.kiyo.mobile.room.gift.widget.GiftAvatarView p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.a.tvGiftAll.setEnabled(0);
        boolean p1 = p0.a.cbGiftAll.isSelected();
        p0.a.cbGiftAll.setSelected((p1 ^ 1));
        boolean v2 = p0.a.cbGiftAll.isSelected();
        p0.n(v2);
        if (p0.b != 0) {
            List v2 = p0.b.getData();
        } else {
        }
        if (((Collection) 0) != 0) {
            boolean v3 = ((Collection) 0).isEmpty();
            if (v3 != 0) {
            }
            if (1 == 0) {
                Iterator v0 = 0.iterator();
                boolean v2 = v0.hasNext();
                if (v2 != 0) {
                    Object v2 = v0.next();
                    ((MicMemberInfo) v2).setSelect((p1 ^ 1));
                    // loop back -> :goto_45
                }
            }
            if (p0.b != 0) {
                p0.b.l((p1 ^ 1));
            }
            if (p0.b != 0) {
                p0.b.k();
            }
            p0.a.tvGiftAll.setEnabled(1);
        }
    }

    private final void n(boolean p0) {
        if (p0 != 0) {
            int v0 = z.a(1065353216);
            this.a.tvGiftAll.setStrokeWidth(((float) v0));
            int v0 = g.a(R.color.color_FF412403);
            this.a.cbGiftAll.setTextColor(v0);
        } else {
            int v0 = z.a(0);
            this.a.tvGiftAll.setStrokeWidth(((float) v0));
            int v0 = g.a(R.color.color_FFA16C2F);
            this.a.cbGiftAll.setTextColor(v0);
        }
    }

    public void a(boolean p0, int p1) {
        this.a.cbGiftAll.setSelected(p0);
        boolean p0 = this.a.cbGiftAll.isSelected();
        this.n(p0);
    }

    public final boolean m() {
        if (this.b != 0) {
            List v0 = this.b.getData();
            if (v0 != 0) {
                boolean v0 = ((Collection) v0).isEmpty();
            } else {
            }
            return 0;
        }
    }

    protected void onDetachedFromWindow() {
        if (this.b != 0) {
            List v0 = this.b.getData();
            if (v0 != 0) {
                v0.clear();
            }
        }
        this.b = 0;
        this.onDetachedFromWindow();
    }

    public final void setupGiftAvatarView(int p0) {
        List v0 = GiftRvModel.e();
        if (((Collection) v0) != 0) {
            boolean v1 = ((Collection) v0).isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.setVisibility(8);
                return;
            }
            if (p0 != 3) {
                return;
            }
            this.setVisibility(0);
            this.a.cbGiftAll.setSelected(0);
            boolean p0 = this.a.cbGiftAll.isSelected();
            this.n(p0);
            MicMemberInfo p0 = GiftRvModel.c();
            if (p0 != 0) {
                int p0 = v0.indexOf(p0);
                if (p0 >= 0) {
                    if (this.b != 0) {
                        this.b.m(1);
                    }
                    Object p0 = v0.get(p0);
                    ((MicMemberInfo) p0).setSelect(1);
                } else {
                    LogUtil.d("GiftRvSelector", "init: default mic member info not in mic member info list");
                    Object p0 = v0.get(0);
                    ((MicMemberInfo) p0).setSelect(1);
                    if (this.b != 0) {
                        this.b.m(1);
                    }
                }
                int p0 = v0.size();
                if (p0 == 1) {
                    this.a.groupCheck.setVisibility(8);
                } else {
                    this.a.groupCheck.setVisibility(0);
                }
                if (this.b != 0) {
                    this.b.setNewData(v0);
                }
            }
        }
    }

}