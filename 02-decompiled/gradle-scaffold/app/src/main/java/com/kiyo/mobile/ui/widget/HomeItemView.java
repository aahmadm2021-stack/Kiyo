package com.kiyo.mobile.ui.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.j;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetHomeItemBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import h9.h;
import kotlin.jvm.internal.t;
import kotlin.v;
import m2.k;

// Source file: SourceFile
public final class HomeItemView extends android.widget.FrameLayout {
    private final com.tongdaxing.erban.databinding.LayoutWidgetHomeItemBinding a;

    public HomeItemView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public HomeItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        View p0 = p0.inflate(R.layout.layout_widget_home_item, this, 1);
        LayoutWidgetHomeItemBinding p0 = LayoutWidgetHomeItemBinding.bind(p0);
        t.e(p0, "bind(...)");
        this.a = p0;
    }

    public HomeItemView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final int a(int p0) {
        switch (p0) {
            case 1: /* branch -> @0x19 */ break;
            case 2: /* branch -> @0x15 */ break;
            case 3: /* branch -> @0x11 */ break;
            case 4: /* branch -> @0xd */ break;
            case 5: /* branch -> @0x9 */ break;
            case 6: /* branch -> @0x5 */ break;
        }
        return R.mipmap.ic_fishing;
    }

    private final void setRoomGameTypeBadge(int p0) {
        if (p0 > 0) {
            if (p0 > 6) {
            } else {
                int p0 = this.a(p0);
                if (p0 == 0) {
                    c.i(this.a.ivGameBadge);
                    this.a.ivGameBadge.setImageDrawable(0);
                } else {
                    c.n(this.a.ivGameBadge);
                    this.a.ivGameBadge.setImageResource(p0);
                    c.i(this.a.ivGameBadge);
                    this.a.ivGameBadge.setImageDrawable(0);
                }
            }
        }
    }

    public final void b(com.tongdaxing.xchat_core.bean.home.HomeRoom p0, com.bumptech.glide.j p1) {
        t.f(p0, "homeRoom");
        t.f(p1, "glideRequest");
        try {
            p1.I0(this.a.avatarBgIv);
        }
        catch (Exception e) {
            e.printStackTrace();
            String p1 = p0.getRoomLvIcon();
            if (p1 != 0) {
                int v3 = p1.length();
                if (v3 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    c.n(this.a.ivLevel);
                    Object p1 = h.n(this.a.ivLevel, 0);
                    if (p1 == 0) {
                        c.i(this.a.ivLevel);
                    }
                    String p1 = p0.getAnchorMissionLvIcon();
                    if (p1 != 0) {
                        int v3 = p1.length();
                        if (v3 > 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            c.n(this.a.icAnchorMissionLv);
                            Object p1 = h.n(this.a.icAnchorMissionLv, 0);
                            if (p1 == 0) {
                                c.i(this.a.icAnchorMissionLv);
                            }
                            boolean v3 = p0.isIsPkRunning();
                            c.o(this.a.ivPk, v3);
                            int v4 = p0.getOnlineNum();
                            String v4 = String.valueOf(v4);
                            this.a.countTv.setText(v4);
                            int p1 = p0.getType();
                            if (p1 != 3) {
                                if (p1 != 6) {
                                c.i(this.a.rlTag);
                                } else {
                                c.n(this.a.rlTag);
                                this.a.ivRoomTag.setImageResource(R.mipmap.ic_home_item_live);
                                c.n(this.a.rlTag);
                                this.a.ivRoomTag.setImageResource(R.mipmap.ic_home_item_audio);
                                }
                                String v3 = p0.getNick();
                                if (v3 != 0) {
                                } else {
                                String v3 = p0.getTitle();
                                }
                                this.a.tvUserNick.setText(v3);
                                String v3 = p0.getTitle();
                                this.a.tvUserTitle.setText(v3);
                                this.a.tvUserTitle.setSelected(1);
                                CountryInfo p0 = p0.getCountryInfo();
                                if (p0 != 0) {
                                String p0 = p0.getCountryIcon();
                                } else {
                                }
                                if (0 != 0) {
                                int v3 = 0.length();
                                if (v3 == 0) {
                                }
                                if (1 != 0) {
                                c.i(this.a.ivNationalFlag);
                                this.a.ivNationalFlag.setImageDrawable(0);
                                } else {
                                c.n(this.a.ivNationalFlag);
                                h.G(this.a.ivNationalFlag, 0, R.dimen.dp_2, 28);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void setBorder(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                        this.a.ivBorder.setImageResource(0);
                    } else {
                        this.a.ivBorder.setImageResource(R.mipmap.ic_room_border4);
                        this.a.ivBorder.setImageResource(R.mipmap.ic_room_border3);
                        this.a.ivBorder.setImageResource(R.mipmap.ic_room_border2);
                        this.a.ivBorder.setImageResource(R.mipmap.ic_room_border1);
                    }
                }
            }
        }
    }

}