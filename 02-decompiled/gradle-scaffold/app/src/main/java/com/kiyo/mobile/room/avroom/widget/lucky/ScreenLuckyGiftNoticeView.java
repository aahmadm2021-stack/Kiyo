package com.kiyo.mobile.room.avroom.widget.lucky;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.opensource.svgaplayer.e;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.k;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class ScreenLuckyGiftNoticeView extends com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView {
    private final kotlin.f s;
    private final kotlin.f t;
    private final kotlin.f u;

    public ScreenLuckyGiftNoticeView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public ScreenLuckyGiftNoticeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        f p0 = g.a(LazyThreadSafetyMode.NONE, ScreenLuckyGiftNoticeView$imageView2$2.INSTANCE);
        this.s = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, ScreenLuckyGiftNoticeView$roundPic$2.INSTANCE);
        this.t = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, ScreenLuckyGiftNoticeView$_builder$2.INSTANCE);
        this.u = p0;
    }

    public ScreenLuckyGiftNoticeView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void O(com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p0, android.view.View p1) {
        ScreenLuckyGiftNoticeView.P(p0, p1);
    }

    private static final void P(com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p0, android.view.View p1) {
        t.f(p0, "$attachment");
        AvRoomDataManager p1 = AvRoomDataManager.get();
        RoomInfo p1 = p1.getCurrentRoomInfo();
        if (p1 != 0) {
            long v0 = p1.getUid();
            long v2 = p0.getRoomUid();
            if (Double.compare(v0, v2) != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                AvRoomDataManager p1 = AvRoomDataManager.get();
                long v0 = p0.getRoomUid();
                int v2 = p0.getRoomType();
                String p0 = p0.getAvatar();
                p1.skipRoom(v0, v1, v2, p0);
            }
        }
    }

    private final void Q(String p0, com.opensource.svgaplayer.SVGAVideoEntity p1) {
        d v0 = new d(p1);
        e p1 = v0.c();
        k$a.e.c(p0);
        i$a p0 = this.getImageView2();
        k$a.e.b(p0);
        l$b p0 = this.getRoundPic();
        k$a.e.d(p0);
        String p0 = k$a.e.a();
        p1.m(p0, "img_15");
        TextPaint v4 = new TextPaint();
        v4.setColor(-1);
        v4.setTextSize(1099956224);
        v4.setTypeface(Typeface.DEFAULT_BOLD);
        SpannableStringBuilder v3 = this.get_builder();
        new StaticLayout().<init>(v3, v4, 2147483647, Layout$Alignment.ALIGN_NORMAL, 1065353216, 0, 0);
        p1.n(new StaticLayout(), "img_60");
        this.setLoops(1);
        this.setImageDrawable(v0);
        this.setClearsAfterStop(1);
        this.w();
    }

    private final h9.i$a getImageView2() {
        Object v0 = this.s.getValue();
        return ((i$a) v0);
    }

    private final h9.l$b getRoundPic() {
        Object v0 = this.t.getValue();
        return ((l$b) v0);
    }

    private final android.text.SpannableStringBuilder get_builder() {
        Object v0 = this.u.getValue();
        return ((SpannableStringBuilder) v0);
    }

    private final void setupShowLuckyGiftView(com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p0) {
        SpannableStringBuilder v0 = this.get_builder();
        v0.clear();
        Context v0 = this.getContext();
        Resources v0 = v0.getResources();
        String v0 = v0.getString(R.string.currency_return_notice);
        t.e(v0, "getString(...)");
        SpannableStringBuilder v2 = this.get_builder();
        v2.append(v0);
        SpannableStringBuilder v2 = this.get_builder();
        int v0 = v0.length();
        this.N(v2, 0, v0, R.color.white);
        String v0 = p0.getNick();
        String v0 = StringUtils.ellipsize(v0, 6);
        SpannableStringBuilder v5 = v2.append(v0);
        v5.append(" ");
        String v5 = v2.toString();
        int v5 = v5.length();
        int v0 = v0.length();
        String v7 = v2.toString();
        int v7 = v7.length();
        this.N(v2, ((v5 - v0) - 1), v7, R.color.color_FFFFF600);
        String v5 = p0.getGiftName();
        Context v7 = this.getContext();
        Resources v7 = v7.getResources();
        new Object[][1][0] = v5;
        String v0 = v7.getString(R.string.send_gift_to_win, new Object[][1]);
        t.e(v0, "getString(...)");
        v2.append(v0);
        String v3 = v2.toString();
        int v3 = v3.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.N(v2, (v3 - v0), v0, R.color.white);
        double v9 = p0.getProportion();
        String v0 = String.valueOf(v9, v10);
        SpannableStringBuilder v3 = v2.append(" ");
        SpannableStringBuilder v3 = v3.append(v0);
        v3.append(" ");
        String v3 = v2.toString();
        int v3 = v3.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.N(v2, ((v3 - v0) + -2), v0, R.color.color_FFFFF600);
        Context v0 = this.getContext();
        Resources v0 = v0.getResources();
        String v0 = v0.getString(R.string.double_return_currency);
        t.e(v0, "getString(...)");
        v2.append(v0);
        String v3 = v2.toString();
        int v3 = v3.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.N(v2, (v3 - v0), v0, R.color.white);
        double v9 = p0.getOutputGold();
        String p0 = String.valueOf(v9, v10);
        SpannableStringBuilder v0 = v2.append(" ");
        SpannableStringBuilder v0 = v0.append(p0);
        v0.append(" ");
        String v0 = v2.toString();
        int v0 = v0.length();
        int p0 = p0.length();
        String p0 = v2.toString();
        int p0 = p0.length();
        this.N(v2, ((v0 - p0) + -2), p0, R.color.color_FFFFF600);
        Context p0 = this.getContext();
        Resources p0 = p0.getResources();
        String p0 = p0.getString(R.string.gold);
        t.e(p0, "getString(...)");
        v2.append(p0);
        String v0 = v2.toString();
        int v0 = v0.length();
        int p0 = p0.length();
        String p0 = v2.toString();
        int p0 = p0.length();
        this.N(v2, (v0 - p0), p0, R.color.white);
    }

    public void I(com.opensource.svgaplayer.SVGAVideoEntity p0, com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p1) {
        t.f(p0, "videoItem");
        t.f(p1, "noticeInfo");
        this.setupShowLuckyGiftView(p1);
        String p1 = p1.getAvatar();
        t.e(p1, "getAvatar(...)");
        this.Q(p1, p0);
    }

    public void M(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        t.f(p0, "roomEvent");
        int v0 = p0.getEvent();
        if (v0 == 85) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        if (0 != 0) {
            ChatRoomMessage p0 = 0.getChatRoomMessage();
            if (p0 != 0) {
                IMCustomAttachment p0 = p0.getAttachment();
            } else {
            }
            if ((0 instanceof LuckyGiftAttachment) != 0) {
            } else {
            }
            if (0 != 0) {
                double v4 = 0.getProportion();
                if (Double.compare(v4, 0) > 0) {
                }
                if (1 != 0) {
                }
                if (0 != 0) {
                    boolean p0 = this.K();
                    if (p0 == 0) {
                        LinkedList p0 = this.getGiftVoInfo();
                        boolean p0 = p0.isEmpty();
                        if ((p0 ^ 1) != 0) {
                        } else {
                            LinkedList p0 = this.getGiftVoInfo();
                            p0.add(0);
                            this.J();
                        } else {
                            LinkedList p0 = this.getGiftVoInfo();
                            p0.add(0);
                        }
                        l p0 = new l(0);
                        this.setOnClickListener(p0);
                    }
                }
            }
        }
    }

}