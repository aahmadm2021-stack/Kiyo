package com.kiyo.mobile.room.avroom.adapter.video;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import kotlin.v;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class VideoRoomOnlineUserAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;

    public VideoRoomOnlineUserAdapter() {
        super(0);
        this.addItemType(0, R.layout.list_item_online_user_normal);
        this.addItemType(1, R.layout.list_item_online_user_normal);
        this.addItemType(2, R.layout.list_item_online_user_normal_title);
        this.addItemType(3, R.layout.list_item_online_user_vip_title);
        this.addItemType(4, R.layout.list_item_online_user_vip_empty);
        this.addItemType(5, R.layout.list_item_online_user_normal_empty);
    }

    private final int i(int p0) {
        if (p0 > 0) {
            if (p0 > 5) {
            } else {
                if (p0 != 1) {
                    if (p0 != 2) {
                        if (p0 != 3) {
                            if (p0 != 4) {
                                if (p0 != 5) {
                                return 0;
                                }
                                return R.drawable.bitmap_online_vip_member5;
                            }
                            return R.drawable.bitmap_online_vip_member4;
                        }
                        return R.drawable.bitmap_online_vip_member3;
                    }
                    return R.drawable.bitmap_online_vip_member2;
                }
                return R.drawable.bitmap_online_vip_member1;
            }
        }
        return 0;
    }

    private final void k(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        int v0 = p1.getGender();
        if (v0 == 1) {
        } else {
        }
        p0.setImageResource(R.id.iv_sex, R.mipmap.ic_ranking_female);
        String v2 = p1.getNick();
        p0.setText(R.id.tv_nick, v2);
        View v0 = p0.getView(R.id.iv_avatar);
        String v2 = p1.getAvatar();
        int v4 = p1.getGender();
        h.g(((ImageView) v0), v2, 1, 100, v4);
        View v0 = p0.getView(R.id.iv_user_level);
        String v2 = p1.getVideoRoomExperLevelPic();
        if (v2 == 0) {
            String v2 = p1.getExperLevelPic();
        }
        if (v2 != 0) {
            int v4 = v2.length();
            if (v4 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                ((RecycledImageView) v0).setImageDrawable(0);
                c.i(((RecycledImageView) v0));
            } else {
                c.n(((RecycledImageView) v0));
                h.n(((RecycledImageView) v0), v2);
            }
            View v0 = p0.getView(R.id.iv_vip_level);
            View v2 = p0.getView(R.id.iv_vip_level_bg);
            VipDetailInfo v4 = p1.getVip();
            if (v4 != 0) {
                t.c(v4);
                String v9 = v4.getVipPic();
                boolean v9 = StringUtils.isNotEmpty(v9);
                if (v9 != 0) {
                } else {
                }
                if (0 != 0) {
                    int v4 = 0.getVipGrade();
                    int v4 = this.i(v4);
                    if (v4 == 0) {
                        ((RecycledImageView) v2).setImageResource(0);
                        f.c(((SVGAImageView) v0), "");
                        ((RecycledImageView) v2).setVisibility(8);
                        BaseViewHolder v4 = p0.setGone(R.id.view_divider, 1);
                    } else {
                        ((RecycledImageView) v2).setVisibility(0);
                        ((RecycledImageView) v2).setImageResource(v4);
                    }
                    if (v.a == 0) {
                        ((RecycledImageView) v2).setImageResource(0);
                        f.c(((SVGAImageView) v0), "");
                        ((RecycledImageView) v2).setVisibility(8);
                        p0.setGone(R.id.view_divider, 1);
                    }
                    View v0 = p0.getView(R.id.iv_headwear);
                    String v2 = p1.getHeadwearUrl();
                    if (v2 != 0) {
                        int v2 = v2.length();
                        if (v2 == 0) {
                        } else {
                        }
                    }
                    if (0 != 0) {
                        ((RecycledImageView) v0).setVisibility(8);
                        ((RecycledImageView) v0).setImageDrawable(0);
                    } else {
                        ((RecycledImageView) v0).setVisibility(0);
                        String v1 = p1.getHeadwearUrl();
                        h.F(((RecycledImageView) v0), v1);
                    }
                    View p0 = p0.getView(R.id.iv_manager_flag);
                    boolean p1 = p1.isManager();
                    c.o(p0, p1);
                }
            }
        }
    }

    private final void l(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        this.d = 1;
        String v2 = this.mContext.getString(R.string.online_audience_count);
        t.e(v2, "getString(...)");
        int p1 = p1.getMemberCount();
        Integer p1 = Integer.valueOf(p1);
        new Object[][1][0] = p1;
        Object[] p1 = Arrays.copyOf(new Object[][1], 1);
        String p1 = String.format(Locale.US, v2, p1);
        t.e(p1, "format(locale, format, *args)");
        p0.setText(R.id.tv_count, p1);
    }

    private final void m(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        this.c = 1;
        int[] v1 = new int[]{R.id.tv_become_vip};
        p0.addOnClickListener(v1);
        String v2 = this.mContext.getString(R.string.online_vip_count);
        t.e(v2, "getString(...)");
        int p1 = p1.getMemberCount();
        Integer p1 = Integer.valueOf(p1);
        new Object[][1][0] = p1;
        Object[] p1 = Arrays.copyOf(new Object[][1], 1);
        String p1 = String.format(Locale.US, v2, p1);
        t.e(p1, "format(locale, format, *args)");
        p0.setText(R.id.tv_count, p1);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((IMChatRoomMember) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 2) {
                        if (v0 != 3) {
                            if (v0 != 4) {
                                if (v0 != 5) {
                                } else {
                                this.b = 1;
                                this.a = 1;
                                this.m(5, p1);
                                this.l(5, p1);
                                this.k(5, p1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final int h() {
        List v0 = this.getData();
        boolean v0 = a.a(v0);
        if (v0 != 0) {
            return 0;
        }
        List v0 = this.getData();
        int v0 = v0.size();
        if (this.a != 0) {
        }
        if (this.c != 0) {
        }
        if (this.d != 0) {
        }
        if (this.b != 0) {
        }
        return ((((v0 + -1) + -1) + -1) + -1);
    }

    public void j(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "holder");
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
                    if (((IMChatRoomMember) v0) != 0) {
                        View v0 = p0.getView(R.id.iv_vip_level);
                        if (((SVGAImageView) v0) != 0) {
                            t.c(((SVGAImageView) v0));
                            SVGAExtKt.loadByListValue(((SVGAImageView) v0), 0, 0);
                            ((SVGAImageView) v0).k();
                            ((SVGAImageView) v0).B();
                            ((SVGAImageView) v0).clearAnimation();
                            ((SVGAImageView) v0).setVideoItem(0);
                        }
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

    public final void n() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.onViewAttachedToWindow(((BaseViewHolder) p0));
    }

    public void onViewAttachedToWindow(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "holder");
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
                    if (((IMChatRoomMember) v0) != 0) {
                        VipDetailInfo v1 = ((IMChatRoomMember) v0).getVip();
                        if (v1 != 0) {
                            t.c(v1);
                            View v2 = p0.getView(R.id.iv_vip_level);
                            int v6 = v1.getVipGrade();
                            int v6 = this.i(v6);
                            if (v6 != 0) {
                                String v6 = v1.getVggUrl();
                                if (v6 != 0) {
                                int v6 = v6.length();
                                if (v6 == 0) {
                                } else {
                                } else {
                                }
                                if (1 == 0) {
                                String v1 = v1.getDecryptVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) v2), v1, 1);
                                } else {
                                String v3 = v1.getVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) v2), v3, 0);
                                ((SVGAImageView) v2).setTag(0);
                                String v1 = v1.getVipPic();
                                f.f(((SVGAImageView) v2), v1);
                                String v1 = v1.getVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) v2), v1, 0);
                                }
                                View p0 = p0.getView(R.id.svga_wear);
                                String p0 = ((IMChatRoomMember) v0).getHeadwearVggUrl();
                                boolean p0 = StringUtils.isNotEmpty(p0);
                                if (p0 != 0) {
                                List v6 = ((IMChatRoomMember) v0).getHeadwearCustomize();
                                String p0 = ((IMChatRoomMember) v0).getHeadwearVggUrl();
                                String v7 = DESUtils.DESAndBase64DecryptByCar(p0);
                                SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v6, v7, 1, 0, 8, 0);
                                } else {
                                String p0 = ((IMChatRoomMember) v0).getHeadwearVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) p0), p0, 0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onViewDetachedFromWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.j(((BaseViewHolder) p0));
    }

}