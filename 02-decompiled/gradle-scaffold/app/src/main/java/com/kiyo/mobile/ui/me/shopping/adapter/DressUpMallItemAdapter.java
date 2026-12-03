package com.kiyo.mobile.ui.me.shopping.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/DressUpInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class DressUpMallItemAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private final int a;
    private final boolean b;
    private int c;
    private int d;
    private com.tongdaxing.xchat_core.bean.user.DressUpInfo e;

    public DressUpMallItemAdapter(int p0, boolean p1) {
        super(R.layout.fragment_dress_up_mall_list_item);
        this.a = p0;
        this.b = p1;
        this.c = -1;
        this.d = -2;
    }

    private final int g(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        if (this.a == 0) {
            boolean p0 = p0.isAllowPurse();
            if (p0 != 0) {
            } else {
                boolean p0 = R.string.dress_mall_activity_headwear.isAllowPurse();
                if (p0 != 0) {
                } else {
                }
            }
            return R.string.dress_mall_activity_car;
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((DressUpInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int[] v3 = new int[]{R.id.play, R.id.bt_renew, R.id.tv_car_type};
            p0.addOnClickListener(v3);
            int v3 = p1.getGoldPrice();
            String v3 = String.valueOf(v3);
            p0.setText(R.id.tv_car_price, v3);
            if (this.a == 1) {
            } else {
            }
            p0.setGone(R.id.play, 0);
            if (this.a == 0) {
                String v0 = p1.getHeadwearName();
            } else {
                String v0 = p1.getCarName();
            }
            p0.setText(R.id.tv_car_name, v0);
            int v3 = p0.getAdapterPosition();
            if (this.c == v3) {
                if (this.b == 0) {
                } else {
                }
                p0.setBackgroundRes(R.id.tv_select, R.drawable.icon_shop_item_normal_bg);
                int v7 = p1.getIsPurse();
                if (v7 != 0) {
                    if (this.b == 0) {
                    } else {
                        String v7 = p1.getDaysRemaining();
                    } else {
                        String v7 = p1.getEffectiveTime();
                    }
                    new Object[][1][0] = v7;
                    String v0 = this.mContext.getString(R.string.tv_car_dealine_time, new Object[][1]);
                    p0.setText(R.id.tv_car_time, v0);
                    View v0 = p0.getView(R.id.title_tab_tv);
                    boolean v3 = p1.isAllowPurse();
                    if (v3 != 0) {
                        int v3 = p1.getLeftLevel();
                        if (v3 == 0) {
                            ((AppCompatTextView) v0).setVisibility(8);
                            ((AppCompatTextView) v0).setBackgroundResource(0);
                        } else {
                            ((AppCompatTextView) v0).setVisibility(0);
                            ((AppCompatTextView) v0).setBackgroundResource(R.drawable.shape_shop_car_item_level);
                            ((AppCompatTextView) v0).setVisibility(0);
                            ((AppCompatTextView) v0).setBackgroundResource(R.drawable.shape_shop_car_item_activity);
                        }
                        int v7 = this.g(p1);
                        String v3 = this.mContext.getString(v7);
                        ((AppCompatTextView) v0).setText(v3);
                        View v0 = p0.getView(R.id.iv_car_style);
                        if (this.a == 0) {
                            String v3 = p1.getVggUrl();
                            boolean v3 = StringUtils.isNotEmpty(v3);
                            if (v3 != 0) {
                                String v3 = p1.getPicUrl();
                                f.a(((RecycledImageView) v0), v3, 0);
                            } else {
                                String v3 = p1.getPicUrl();
                                f.a(((RecycledImageView) v0), v3, 1);
                            }
                            View v0 = p0.getView(R.id.svga_wear);
                            if (this.a == 0) {
                                String v3 = p1.getVggUrl();
                                boolean v3 = StringUtils.isNotEmpty(v3);
                                if (v3 != 0) {
                                String v3 = p1.getVggUrl();
                                String v3 = DESUtils.DESAndBase64DecryptByCar(v3);
                                SVGAExtKt.loadByListValue(p0, ((SVGAImageView) v0), v3, 1);
                                } else {
                                String v3 = p1.getVggUrl();
                                SVGAExtKt.loadByListValue(p0, ((SVGAImageView) v0), v3, 0);
                                }
                                p0.setGone(R.id.bt_renew, this.b);
                                p0.setGone(R.id.tv_car_price, (this.b ^ 1));
                                p0.setVisible(R.id.car_name_line_view, (this.b ^ 1));
                                boolean v0 = p1.isPurchased();
                                if (v0 == 0) {
                                boolean v0 = p1.isPurchasedAndWear();
                                if (v0 != 0) {
                                if (this.b == 0) { /* -> :cond_137 */ }
                                } else {
                                }
                                p0.setGone(R.id.tv_car_type, 0);
                                boolean v0 = p1.isPurchased();
                                if (v0 == 0) {
                                boolean p1 = p1.isPurchasedAndWear();
                                if (p1 == 0) { /* -> :cond_156 */ }
                                }
                                int v0 = p0.getAdapterPosition();
                                if (this.d == v0) {
                                } else {
                                }
                                p0.setImageResource(R.id.tv_car_type, R.drawable.ic_shop_option_arrow_normal);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final int i() {
        if (this.d == -2) {
            return -2;
        }
        if (this.d == -1) {
            if (this.e == 0) {
            } else {
                List v0 = this.getData();
                t.c(v0);
                boolean v3 = ((Collection) v0).isEmpty();
                if ((v3 ^ 1) != 0) {
                    if (this.d >= 0) {
                        int v5 = v0.size();
                        if (this.d < v5) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            Object v0 = 0.get(this.d);
                        } else {
                        }
                        if (this.e == 0) {
                            if (this.a == 1) {
                                if (0 == 0) { /* -> :cond_f */ }
                                int v1 = 0.getCarId();
                            } else {
                                if (0 == 0) { /* -> :cond_f */ }
                                int v1 = 0.getHeadwearId();
                                if (this.a == 1) {
                                if (this.e != 0) {
                                int v3 = this.e.getCarId();
                                Integer v3 = Integer.valueOf(v3);
                                } else {
                                }
                                if (0 != 0) {
                                int v4 = 0.getCarId();
                                Integer v5 = Integer.valueOf(v4);
                                }
                                boolean v3 = t.a(0, v5);
                                if (v3 != 0) {
                                } else {
                                if (0 == 0) { /* -> :cond_f */ }
                                int v1 = 0.getCarId();
                                if (v3 == 0) { /* -> :cond_8b */ }
                                int v3 = v3.getHeadwearId();
                                Integer v3 = Integer.valueOf(v3);
                                if (0 == 0) { /* -> :cond_96 */ }
                                int v4 = 0.getHeadwearId();
                                Integer v5 = Integer.valueOf(v4);
                                boolean v3 = t.a(v5, v5);
                                if (v3 == 0) { /* -> :cond_9d */ }
                                if (0 == 0) { /* -> :cond_f */ }
                                int v1 = 0.getHeadwearId();
                                }
                                return v1;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final int j() {
        return this.c;
    }

    public final void k(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0, int p1, boolean p2) {
        t.f(p0, "dressUpInfo");
        boolean v0 = p0.isPurchasedAndWear();
        if (v0 != 0) {
            if (p2 != 0) {
                this.d = p1;
                this.e = p0;
            } else {
                if (this.c == -1) {
                    this.c = p1;
                }
                if (this.d == -2) {
                    this.d = p1;
                    this.e = p0;
                }
            }
        }
    }

    public final void l(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0, int p1) {
        t.f(p0, "item");
        List p0 = this.getData();
        if (p1 != this.c) {
            t.c(p0);
            boolean v0 = ((Collection) p0).isEmpty();
            if ((v0 ^ 1) != 0) {
                if (p1 >= 0) {
                    int v0 = p0.size();
                    if (p1 < v0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        Object p0 = 0.get(p1);
                        if (((DressUpInfo) p0) != 0) {
                            this.c = p1;
                            int p0 = this.getItemCount();
                            this.notifyItemRangeChanged(0, p0);
                        }
                    }
                }
            }
        }
    }

    public final void m(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0, int p1) {
        t.f(p0, "item");
        List p0 = this.getData();
        t.c(p0);
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p1 >= 0) {
                int v0 = p0.size();
                if (p1 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p1);
                    if (((DressUpInfo) p0) != 0) {
                        if (p1 == this.d) {
                            this.d = -1;
                        } else {
                            this.d = p1;
                            this.c = p1;
                        }
                        int p0 = this.getItemCount();
                        this.notifyItemRangeChanged(0, p0);
                    }
                }
            }
        }
    }

    public void n(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "helper");
        this.onViewDetachedFromWindow(p0);
        int v0 = p0.getAdapterPosition();
        List v1 = this.getData();
        t.c(v1);
        boolean v2 = ((Collection) v1).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (v0 >= 0) {
                int v2 = v1.size();
                if (v0 < v2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(v0);
                    if (((DressUpInfo) v0) != 0) {
                        View p0 = p0.getView(R.id.svga_wear);
                        if (((SVGAImageView) p0) != 0) {
                            t.c(((SVGAImageView) p0));
                            SVGAExtKt.loadByListValue(((SVGAImageView) p0), 0, 0);
                            ((SVGAImageView) p0).k();
                            ((SVGAImageView) p0).B();
                            ((SVGAImageView) p0).clearAnimation();
                            ((SVGAImageView) p0).setVideoItem(0);
                        }
                    }
                }
            }
        }
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.onViewAttachedToWindow(((BaseViewHolder) p0));
    }

    public void onViewAttachedToWindow(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "helper");
        this.onViewAttachedToWindow(p0);
        int v0 = p0.getAdapterPosition();
        List v1 = this.getData();
        t.c(v1);
        boolean v2 = ((Collection) v1).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (v0 >= 0) {
                int v2 = v1.size();
                if (v0 < v2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(v0);
                    if (((DressUpInfo) v0) != 0) {
                        View p0 = p0.getView(R.id.svga_wear);
                        if (this.a == 0) {
                            String v1 = ((DressUpInfo) v0).getVggUrl();
                            boolean v1 = StringUtils.isNotEmpty(v1);
                            if (v1 != 0) {
                                String v0 = ((DressUpInfo) v0).getVggUrl();
                                String v0 = DESUtils.DESAndBase64DecryptByCar(v0);
                                SVGAExtKt.loadByListValue(this, ((SVGAImageView) p0), v0, 1);
                            } else {
                                String v0 = v0.getVggUrl();
                                SVGAExtKt.loadByListValue(this, ((SVGAImageView) p0), v0, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onViewDetachedFromWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.n(((BaseViewHolder) p0));
    }

}