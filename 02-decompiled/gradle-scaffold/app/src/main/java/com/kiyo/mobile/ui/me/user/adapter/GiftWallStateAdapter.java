package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.user.GiftWallInfo;
import h9.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.sequences.g;
import kotlin.sequences.j;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/GiftWallInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class GiftWallStateAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final com.kiyo.mobile.ui.me.user.adapter.GiftWallStateAdapter$a b;
    private int a;

    static {
        GiftWallStateAdapter$a v0 = new GiftWallStateAdapter$a(0);
        GiftWallStateAdapter.b = v0;
    }

    public GiftWallStateAdapter() {
        super(R.layout.activity_gift_wall_state_edit_list_item);
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.GiftWallInfo p1) {
        if (p1 == 0) {
            return;
        }
        boolean v1 = p1.isHiddenGift();
        p0.setGone(R.id.tv_hide_background, v1);
        boolean v1 = p1.isHiddenGift();
        p0.setGone(R.id.iv_lock, v1);
        View v0 = p0.getView(R.id.gift_name_tv);
        boolean v1 = p1.isHiddenGift();
        ((AppCompatTextView) v0).setSelected(v1);
        boolean p1 = p1.isHiddenGift();
        p0.setChecked(R.id.ck_hide_state, p1);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((GiftWallInfo) p1));
    }

    public void convertPayloads(com.chad.library.adapter.base.BaseViewHolder p0, Object p1, java.util.List p2) {
        this.h(p0, ((GiftWallInfo) p1), p2);
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.GiftWallInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.item_pic_iv);
        String v1 = p1.getPicUrl();
        h.l(((ImageView) v0), v1);
        boolean v1 = p1.isHiddenGift();
        p0.setGone(R.id.tv_hide_background, v1);
        boolean v1 = p1.isHiddenGift();
        p0.setGone(R.id.iv_lock, v1);
        View v0 = p0.getView(R.id.gift_name_tv);
        String v1 = p1.getGiftName();
        ((AppCompatTextView) v0).setText(v1);
        boolean v1 = p1.isHiddenGift();
        ((AppCompatTextView) v0).setSelected(v1);
        boolean p1 = p1.isHiddenGift();
        p0.setChecked(R.id.ck_hide_state, p1);
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.GiftWallInfo p1, java.util.List p2) {
        t.f(p0, "helper");
        t.f(p2, "payloads");
        boolean v0 = ((Collection) p2).isEmpty();
        if (v0 != 0) {
            this.g(p0, p1);
        } else {
            Iterator p2 = p2.iterator();
            boolean v0 = p2.hasNext();
            if (v0 != 0) {
                Object v0 = p2.next();
                boolean v0 = t.a(v0, "ITEM_CHANGED");
                if (v0 != 0) {
                    this.i(p0, p1);
                    // loop back -> :goto_1b
                }
                this.g(p0, p1);
                // loop back -> :goto_1b
            }
        }
    }

    public final boolean j() {
        int v1 = this.getItemCount();
        if (this.a == v1) {
        } else {
        }
        return 0;
    }

    public final void k(boolean p0) {
        List v0 = this.getData();
        if (((Collection) v0) != 0) {
            boolean v0 = ((Collection) v0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            List v0 = this.getData();
            Iterator v0 = v0.iterator();
            boolean v2 = v0.hasNext();
            if (v2 != 0) {
                Object v2 = v0.next();
                ((GiftWallInfo) v2).hiddenGiftStateChanged(p0);
                // loop back -> :goto_1e
            }
            if (p0 != 0) {
                int p0 = this.getItemCount();
            } else {
            }
            this.a = 0;
            int p0 = this.getItemCount();
            this.notifyItemRangeChanged(0, p0, "ITEM_CHANGED");
        }
    }

    public final void l(int p0) {
        List v0 = this.getData();
        t.c(v0);
        boolean v1 = ((Collection) v0).isEmpty();
        if ((v1 ^ 1) != 0) {
            if (p0 >= 0) {
                int v1 = v0.size();
                if (p0 < v1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(p0);
                    if (((GiftWallInfo) v0) != 0) {
                        ((GiftWallInfo) v0).hiddenGiftStateChanged();
                        this.notifyItemChanged(p0, "ITEM_CHANGED");
                        boolean p0 = ((GiftWallInfo) v0).isHiddenGift();
                        if (p0 != 0) {
                            this.a = (this.a + 1);
                        } else {
                            this.a = (this.a + -1);
                        }
                    }
                }
            }
        }
    }

    public void setNewData(java.util.List p0) {
        this.setNewData(p0);
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            g p0 = s.D(((Iterable) p0));
            g p0 = j.j(p0, GiftWallStateAdapter$setNewData$1.INSTANCE);
            int p0 = j.h(p0);
            this.a = p0;
        }
    }

    // === Inner / Anonymous Class: GiftWallStateAdapter$a ===
    // Source file: SourceFile
    public final class GiftWallStateAdapter$a {
        private GiftWallStateAdapter$a() {
            super();
        }

        public GiftWallStateAdapter$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
