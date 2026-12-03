package com.kiyo.mobile.room.avroom.adapter.message;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.Html;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b6.a;
import b6.c;
import b6.d;
import b6.e;
import com.blankj.utilcode.util.d0;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.widget.EmojiTextView;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.attachmsg.RoomQueueMsgAttachment;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.im.CustomFullServiceAttachment;
import com.tongdaxing.xchat_core.bean.im.FaceAttachment;
import com.tongdaxing.xchat_core.bean.im.GiftAttachment;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.ImageAttachment;
import com.tongdaxing.xchat_core.bean.im.LotteryBoxAttachment;
import com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomCoupleUpMicroAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomHtmlTextAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomRuleAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomTipAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomTurntableAttachment;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.ninepatch.NinePatchBitmapLoader;
import com.tongdaxing.xchat_core.room.face.FaceInfo;
import com.tongdaxing.xchat_core.room.face.FaceReceiveInfo;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import h9.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import m9.a;
import w4.a;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/ChatRoomMessage;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class MessageAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    private final long a;
    private final long b;
    private final long c;
    private android.widget.FrameLayout d;
    private android.view.View e;
    private long f;
    private boolean g;
    private boolean h;
    private final java.util.concurrent.ConcurrentLinkedQueue i;
    private com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter$b j;
    private final int k;
    private final int l;
    private final int m;
    private int n;
    private int o;
    private boolean p;
    private boolean q;
    private final Runnable r;
    private final Runnable s;

    public MessageAdapter() {
        super(0);
        this.a = 1000;
        this.b = 5000;
        this.c = 20;
        this.f = -1;
        this.g = 0;
        this.h = 0;
        ConcurrentLinkedQueue v1 = new ConcurrentLinkedQueue();
        this.i = v1;
        Application v1 = d0.a();
        int v1 = DisplayUtils.dip2px(v1, 1114112000);
        this.k = v1;
        Application v1 = d0.a();
        int v1 = DisplayUtils.dip2px(v1, 1090519040);
        this.l = v1;
        Application v1 = d0.a();
        int v1 = DisplayUtils.dip2px(v1, 1084227584);
        this.m = v1;
        this.n = 0;
        this.o = 0;
        this.q = 0;
        MessageAdapter$a v1 = new MessageAdapter$a(this);
        this.r = v1;
        e v1 = new e(this);
        this.s = v1;
        this.addItemType(0, R.layout.list_item_chatrrom_msg);
        this.addItemType(1, R.layout.list_item_chatrrom_msg_with_medal);
        this.addItemType(2, R.layout.list_item_chatrrom_image_with_medal);
    }

    private void A(com.juxiao.androidx.widget.EmojiTextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        IMCustomAttachment p1 = p1.getAttachment();
        if (p1 == 0) {
            return;
        }
        List p1 = ((CustomFullServiceAttachment) p1).getFullService();
        this.w(p0, p1);
    }

    private void B(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0, com.juxiao.androidx.widget.EmojiTextView p1) {
        LuckyBagInfo p0 = p0.getLuckyBagInfo();
        if (p0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            long v1 = p0.getUid();
            boolean v0 = v0.isOwner(v1, v2);
            if (v0 != 0) {
            } else {
                String p0 = p0.getNick();
            } else {
                Resources p0 = this.mContext.getResources();
                String p0 = p0.getString(R.string.room_me);
            }
            SpannableStringBuilder v0 = new SpannableStringBuilder("");
            SpannableStringBuilder v1 = v0.append(p0);
            v1.append(": ");
            String v1 = v0.toString();
            int v1 = v1.length();
            int p0 = p0.length();
            String p0 = v0.toString();
            int p0 = p0.length();
            this.U(v0, ((v1 - p0) + -2), p0, R.color.color_FFFFF600);
            String p0 = this.mContext.getString(R.string.create_lucky_bag_tips);
            v0.append(p0);
            String v1 = v0.toString();
            int v1 = v1.length();
            int p0 = p0.length();
            String p0 = v0.toString();
            int p0 = p0.length();
            this.U(v0, (v1 - p0), p0, R.color.white);
            p1.setText(v0);
        }
    }

    private void C(com.tongdaxing.xchat_core.bean.im.RoomHtmlTextAttachment p0, com.juxiao.androidx.widget.EmojiTextView p1) {
        if (p0 == 0) {
            return;
        }
        String p0 = p0.getHtml();
        Spanned p0 = Html.fromHtml(p0);
        p1.setText(p0);
    }

    private void D(android.text.SpannableStringBuilder p0, String p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        p0.append("label_placeholder");
        String v0 = p0.toString();
        int v0 = v0.length();
        String v1 = p0.toString();
        int v1 = v1.length();
        ImageSpan p1 = a.a.e(this.mContext, p1, p2, 1101004800, 1101004800);
        p0.setSpan(p1, (v0 + -17), v1, 33);
    }

    private void E(android.text.SpannableStringBuilder p0, String p1, String p2, com.juxiao.androidx.widget.EmojiTextView p3) {
        boolean v0 = TextUtils.isEmpty(p1);
        if (v0 == 0) {
            p0.append("level_placeholder");
            ImageSpan p1 = a.a.e(this.mContext, p1, p3, 1101529088, 1101529088);
            String v0 = p0.toString();
            int v0 = v0.length();
            String v3 = p0.toString();
            int v3 = v3.length();
            p0.setSpan(p1, (v0 + -17), v3, 33);
        }
        boolean p1 = TextUtils.isEmpty(p2);
        if (p1 == 0) {
            p0.append(" ");
            p0.append("level_placeholder");
            ImageSpan p1 = a.a.e(this.mContext, p2, p3, 1101529088, 1101529088);
            String p2 = p0.toString();
            int p2 = p2.length();
            String p3 = p0.toString();
            int p3 = p3.length();
            p0.setSpan(p1, (p2 + -17), p3, 33);
        }
        p0.append(" ");
    }

    private void F(com.tongdaxing.xchat_core.bean.im.LotteryBoxAttachment p0, com.juxiao.androidx.widget.EmojiTextView p1) {
        String v0 = p0.getNick();
        Resources v1 = this.mContext.getResources();
        String v1 = v1.getString(R.string.wow_congratulations_to);
        SpannableStringBuilder v2 = new SpannableStringBuilder(v1);
        int v1 = v1.length();
        this.U(v2, 0, v1, R.color.white);
        SpannableStringBuilder v1 = v2.append(" ");
        v1.append(v0);
        String v1 = v2.toString();
        int v1 = v1.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.U(v2, (v1 - v0), v0, R.color.color_FFFFF600);
        Resources v0 = this.mContext.getResources();
        String v0 = v0.getString(R.string.play_bean_got);
        v2.append(v0);
        String v1 = v2.toString();
        int v1 = v1.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.U(v2, (v1 - v0), v0, R.color.white);
        StringBuilder v0 = new StringBuilder();
        String v1 = p0.getGiftName();
        v0.append(v1);
        v0.append(" (");
        int v1 = p0.getGoldPrice();
        v0.append(v1);
        v0.append(")");
        String v0 = v0.toString();
        v2.append(v0);
        String v1 = v2.toString();
        int v1 = v1.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.U(v2, (v1 - v0), v0, R.color.color_FFFFF600);
        StringBuilder v0 = new StringBuilder();
        v0.append(" X ");
        int v1 = p0.getCount();
        v0.append(v1);
        String v0 = v0.toString();
        v2.append(v0);
        String v1 = v2.toString();
        int v1 = v1.length();
        int v0 = v0.length();
        String v0 = v2.toString();
        int v0 = v0.length();
        this.U(v2, (v1 - v0), v0, R.color.white);
        p1.setText(v2);
        boolean v0 = p0.isFull();
        if (v0 != 0) {
            p1.setBackgroundResource(R.drawable.ic_msg_bg_full_red);
        } else {
            int p0 = R.drawable.ic_msg_bg_full_red.getGoldPrice();
            if (p0 >= 1000) {
                p1.setBackgroundResource(R.drawable.ic_msg_bg_full_green);
            } else {
                p1.setBackgroundResource(R.drawable.bg_live_msg_default);
            }
        }
    }

    private void G(com.tongdaxing.xchat_core.bean.im.IMCustomAttachment p0, com.juxiao.androidx.widget.EmojiTextView p1) {
        String v0 = ((LuckyGiftAttachment) p0).getNick();
        StringBuilder v1 = new StringBuilder();
        double v2 = ((LuckyGiftAttachment) p0).getProportion();
        v1.append(((int) v2));
        v1.append(" ");
        Resources v2 = this.mContext.getResources();
        String v2 = v2.getString(R.string.times);
        v1.append(v2);
        String v1 = v1.toString();
        Resources v2 = this.mContext.getResources();
        String v2 = v2.getString(R.string.wow_congratulations_to);
        SpannableStringBuilder v3 = new SpannableStringBuilder(v2);
        int v2 = v2.length();
        this.U(v3, 0, v2, R.color.white);
        SpannableStringBuilder v2 = v3.append(" ");
        SpannableStringBuilder v2 = v2.append(v0);
        v2.append(" ");
        String v2 = v3.toString();
        int v2 = v2.length();
        int v0 = v0.length();
        String v0 = v3.toString();
        int v0 = v0.length();
        this.U(v3, ((v2 - v0) + -2), v0, R.color.color_FFFFF600);
        Resources v0 = this.mContext.getResources();
        String v0 = v0.getString(R.string.for_getting);
        SpannableStringBuilder v2 = v3.append(" ");
        SpannableStringBuilder v2 = v2.append(v0);
        v2.append(" ");
        String v2 = v3.toString();
        int v2 = v2.length();
        int v0 = v0.length();
        String v0 = v3.toString();
        int v0 = v0.length();
        this.U(v3, ((v2 - v0) + -2), v0, R.color.white);
        SpannableStringBuilder v0 = v3.append(" ");
        SpannableStringBuilder v0 = v0.append(v1);
        v0.append(" ");
        String p0 = v3.toString();
        int p0 = p0.length();
        int v0 = v1.length();
        String v0 = v3.toString();
        int v0 = v0.length();
        this.U(v3, ((p0 - v0) + -2), v0, R.color.color_FFFFF600);
        Resources p0 = this.mContext.getResources();
        String p0 = p0.getString(R.string.coins_back_in_lucky_gift_event);
        v3.append(p0);
        String v0 = v3.toString();
        int v0 = v0.length();
        int p0 = p0.length();
        String p0 = v3.toString();
        int p0 = p0.length();
        this.U(v3, (v0 - p0), p0, R.color.white);
        p1.setBackgroundResource(R.mipmap.ic_msg_bg_full_lucky_purple);
        p1.setText(v3);
    }

    private void H(android.text.SpannableStringBuilder p0, String p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        p0.append("medal_placeholder");
        String v0 = p0.toString();
        int v0 = v0.length();
        String v1 = p0.toString();
        int v1 = v1.length();
        ImageSpan p1 = a.a.e(this.mContext, p1, p2, 1101004800, 1101004800);
        p0.setSpan(p1, (v0 + -17), v1, 33);
        p0.append(" ");
    }

    private void I(com.juxiao.androidx.widget.EmojiTextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        IMCustomAttachment v0 = p1.getAttachment();
        IMChatRoomMember p1 = p1.getImChatRoomMember();
        SpannableStringBuilder v1 = new SpannableStringBuilder();
        if (p1 != 0) {
            int v2 = p1.getVideoRoomExperLevel();
            if (v2 < 5) {
                int v2 = p1.getExperLevel();
                if (v2 < 5) {
                    String v2 = p1.getIsNewUserPic();
                    this.P(v1, v2, p0);
                }
            }
            String v2 = p1.getVideoRoomExperLevelPic();
            String p1 = p1.getExperLevelPic();
            this.E(v1, v2, p1, p0);
        }
        List p1 = ((FaceAttachment) v0).getFaceReceiveInfos();
        int v2 = p1.size();
        if (0 < v2) {
            Object v2 = p1.get(0);
            IBaseCore v3 = CoreManager.getCore(IFaceCore.class);
            int v4 = ((FaceReceiveInfo) v2).getFaceId();
            FaceInfo v3 = ((IFaceCore) v3).findFaceInfoById(v4);
            List v4 = ((FaceReceiveInfo) v2).getResultIndexes();
            int v4 = v4.size();
            if (v4 > 0) {
                if (v3 == 0) {
                } else {
                    AvRoomDataManager v4 = AvRoomDataManager.get();
                    long v5 = ((FaceReceiveInfo) v2).getUid();
                    boolean v4 = v4.isOwner(v5, v6);
                    if (v4 != 0) {
                        Resources v4 = this.mContext.getResources();
                        String v4 = v4.getString(R.string.room_me);
                    } else {
                        StringBuilder v4 = new StringBuilder();
                        String v5 = ((FaceReceiveInfo) v2).getNick();
                        v4.append(v5);
                        v4.append("：");
                        String v4 = v4.toString();
                    }
                    v1.append(v4);
                    List v2 = ((FaceReceiveInfo) v2).getResultIndexes();
                    Iterator v2 = v2.iterator();
                    boolean v5 = v2.hasNext();
                    if (v5 != 0) {
                        Object v5 = v2.next();
                        String v6 = v1.toString();
                        int v6 = v6.length();
                        int v7 = v4.length();
                        String v7 = v1.toString();
                        int v7 = v7.length();
                        this.U(v1, (v6 - v7), v7, R.color.color_FFFFF600);
                        int v5 = ((Integer) v5).intValue();
                        String v5 = v3.getFacePath(v5);
                        this.D(v1, v5, p0);
                        // loop back -> :goto_9a
                    }
                }
            }
            // loop back -> :goto_35
        }
        p0.setText(v1);
    }

    private void J(com.juxiao.androidx.widget.EmojiTextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        IMCustomAttachment v0 = p1.getAttachment();
        GiftReceiveInfo v1 = ((GiftAttachment) v0).getGiftReceiveInfo();
        IMChatRoomMember p1 = p1.getImChatRoomMember();
        if (v1 == 0) {
            return;
        }
        GiftInfo v1 = v1.getGiftInfo();
        if (v1 == 0) {
            return;
        }
        GiftReceiveInfo v2 = ((GiftAttachment) v0).getGiftReceiveInfo();
        String v2 = v2.getNick();
        GiftReceiveInfo v3 = ((GiftAttachment) v0).getGiftReceiveInfo();
        String v3 = v3.getTargetNick();
        boolean v4 = TextUtils.isEmpty(v2);
        if (v4 == 0) {
            int v4 = v2.length();
            if (v4 > 6) {
                StringBuilder v4 = new StringBuilder();
                String v2 = v2.substring(0, 6);
                v4.append(v2);
                v4.append("... ");
                String v2 = v4.toString();
            }
        }
        SpannableStringBuilder v4 = new SpannableStringBuilder();
        if (p1 != 0) {
            int v8 = p1.getVideoRoomExperLevel();
            if (v8 < 5) {
                int v8 = p1.getExperLevel();
                if (v8 < 5) {
                    String v8 = p1.getIsNewUserPic();
                    this.P(v4, v8, p0);
                }
            }
            String v8 = p1.getVideoRoomExperLevelPic();
            String p1 = p1.getExperLevelPic();
            this.E(v4, v8, p1, p0);
        }
        v4.append(v2);
        String p1 = v4.toString();
        int p1 = p1.length();
        int v2 = v2.length();
        String v2 = v4.toString();
        int v2 = v2.length();
        this.U(v4, (p1 - v2), v2, R.color.color_FFFFF600);
        StringBuilder p1 = new StringBuilder();
        p1.append(" ");
        Resources v9 = this.mContext.getResources();
        String v9 = v9.getString(R.string.room_send_to);
        p1.append(v9);
        p1.append(" ");
        String p1 = p1.toString();
        v4.append(p1);
        String v9 = v4.toString();
        int v9 = v9.length();
        int p1 = p1.length();
        String p1 = v4.toString();
        int p1 = p1.length();
        this.U(v4, (v9 - p1), p1, R.color.white);
        boolean p1 = TextUtils.isEmpty(v3);
        if (p1 == 0) {
            int p1 = v3.length();
            if (p1 > 6) {
                StringBuilder p1 = new StringBuilder();
                String v2 = v3.substring(0, 6);
                p1.append(v2);
                p1.append("... ");
                String p1 = p1.toString();
            } else {
                StringBuilder p1 = new StringBuilder();
                p1.append(v3);
                p1.append(v2);
                String p1 = p1.toString();
            }
            v4.append(p1);
            String v2 = v4.toString();
            int v2 = v2.length();
            int p1 = p1.length();
            String p1 = v4.toString();
            int p1 = p1.length();
            this.U(v4, (v2 - p1), p1, R.color.color_FFFFF600);
            String p1 = v1.getGiftUrl();
            this.D(v4, p1, p0);
            StringBuilder p1 = new StringBuilder();
            p1.append(" X ");
            GiftReceiveInfo v0 = ((GiftAttachment) v0).getGiftReceiveInfo();
            int v0 = v0.getGiftNum();
            p1.append(v0);
            String p1 = p1.toString();
            v4.append(p1);
            String v0 = v4.toString();
            int v0 = v0.length();
            int p1 = p1.length();
            String p1 = v4.toString();
            int p1 = p1.length();
            this.U(v4, (v0 - p1), p1, R.color.white);
            p0.setText(v4);
        }
    }

    private void K(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0, com.juxiao.androidx.widget.EmojiTextView p1, com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p2) {
        IMCustomAttachment v0 = p0.getAttachment();
        IMChatRoomMember p0 = p0.getImChatRoomMember();
        if (p0 == 0) {
            Resources v2 = this.mContext.getResources();
            String v1 = v2.getString(R.string.room_me);
        } else {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            String v3 = p0.getAccount();
            boolean v2 = v2.isOwner(v3);
            if (v2 != 0) {
                Resources v2 = this.mContext.getResources();
                String v1 = v2.getString(v1);
            } else {
                String v1 = p0.getNick();
            }
        }
        SpannableStringBuilder v2 = new SpannableStringBuilder("");
        this.Q(v2, p1, v1);
        if (p0 != 0) {
            int v1 = p0.getVideoRoomExperLevel();
            if (v1 < 5) {
                int v1 = p0.getExperLevel();
                if (v1 < 5) {
                    String v1 = p0.getIsNewUserPic();
                    this.P(v2, v1, p1);
                }
            }
            String v1 = p0.getVideoRoomExperLevelPic();
            String v3 = p0.getExperLevelPic();
            this.E(v2, v1, v3, p1);
            VipDetailInfo v1 = p0.getVip();
            this.Z(v2, v1, p1);
            List p0 = p0.getWears();
            this.a0(v2, p0, p1);
        }
        p1.setText(v2);
        if (p2 != 0) {
            String p0 = ((ImageAttachment) v0).getImage();
            h.n(p2, p0);
        }
    }

    private void L(com.juxiao.androidx.widget.EmojiTextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        IMCustomAttachment v0 = p1.getAttachment();
        GiftReceiveInfo v1 = ((GiftAttachment) v0).getGiftReceiveInfo();
        IMChatRoomMember p1 = p1.getImChatRoomMember();
        if (v1 == 0) {
            return;
        }
        GiftInfo v1 = v1.getGiftInfo();
        if (v1 == 0) {
            return;
        }
        GiftReceiveInfo v2 = ((GiftAttachment) v0).getGiftReceiveInfo();
        String v2 = v2.getNick();
        boolean v3 = TextUtils.isEmpty(v2);
        if (v3 == 0) {
            int v3 = v2.length();
            if (v3 > 6) {
                StringBuilder v3 = new StringBuilder();
                String v2 = v2.substring(0, 6);
                v3.append(v2);
                v3.append("... ");
                String v2 = v3.toString();
            }
        }
        SpannableStringBuilder v3 = new SpannableStringBuilder("");
        if (p1 != 0) {
            int v4 = p1.getVideoRoomExperLevel();
            if (v4 < 5) {
                int v4 = p1.getExperLevel();
                if (v4 < 5) {
                    String v4 = p1.getIsNewUserPic();
                    this.P(v3, v4, p0);
                }
            }
            String v4 = p1.getVideoRoomExperLevelPic();
            String p1 = p1.getExperLevelPic();
            this.E(v3, v4, p1, p0);
        }
        v3.append(v2);
        String p1 = v3.toString();
        int p1 = p1.length();
        int v2 = v2.length();
        String v2 = v3.toString();
        int v2 = v2.length();
        this.U(v3, (p1 - v2), v2, R.color.color_FFFFF600);
        StringBuilder p1 = new StringBuilder();
        p1.append(" ");
        Resources v4 = this.mContext.getResources();
        String v4 = v4.getString(R.string.room_send_to);
        p1.append(v4);
        p1.append(" ");
        Resources v4 = this.mContext.getResources();
        String v4 = v4.getString(R.string.multi_user);
        p1.append(v4);
        p1.append(" ");
        String p1 = p1.toString();
        v3.append(p1);
        String v2 = v3.toString();
        int v2 = v2.length();
        int p1 = p1.length();
        String p1 = v3.toString();
        int p1 = p1.length();
        this.U(v3, (v2 - p1), p1, R.color.white);
        String p1 = v1.getGiftUrl();
        this.D(v3, p1, p0);
        StringBuilder p1 = new StringBuilder();
        p1.append(" X ");
        GiftReceiveInfo v0 = ((GiftAttachment) v0).getGiftReceiveInfo();
        int v0 = v0.getGiftNum();
        p1.append(v0);
        String p1 = p1.toString();
        v3.append(p1);
        String v0 = v3.toString();
        int v0 = v0.length();
        int p1 = p1.length();
        String p1 = v3.toString();
        int p1 = p1.length();
        this.U(v3, (v0 - p1), p1, R.color.white);
        p0.setText(v3);
    }

    private void M(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0, android.widget.TextView p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        IMChatRoomMember p0 = p0.getImChatRoomMember();
        if (p0 == 0) {
            return;
        }
        String v0 = p0.getCarName();
        StringBuilder v1 = new StringBuilder();
        String v2 = p0.getNick();
        v1.append(v2);
        v1.append("");
        String v1 = v1.toString();
        SpannableStringBuilder v2 = new SpannableStringBuilder();
        p1.setText(v1);
        boolean v1 = TextUtils.isEmpty(v0);
        if (v1 != 0) {
            int v1 = a.getColor(this.mContext, R.color.white);
            p1.setTextColor(v1);
        } else {
            int v1 = a.getColor(this.mContext, R.color.color_FFFFF600);
            p1.setTextColor(v1);
        }
        v2.append(" ");
        int v1 = p0.getVideoRoomExperLevel();
        if (v1 < 5) {
            int v1 = p0.getExperLevel();
            if (v1 < 5) {
                String v1 = p0.getIsNewUserPic();
                this.P(v2, v1, p2);
            }
        }
        String v1 = p0.getVideoRoomExperLevelPic();
        String p0 = p0.getExperLevelPic();
        this.E(v2, v1, p0, p2);
        boolean p0 = TextUtils.isEmpty(v0);
        if (p0 == 0) {
            Resources p0 = this.mContext.getResources();
            String p0 = p0.getString(R.string.live_msg_is_coming_by);
            v2.append(p0);
            String v1 = v2.toString();
            int v1 = v1.length();
            int p0 = p0.length();
            String p0 = v2.toString();
            int p0 = p0.length();
            this.U(v2, (v1 - p0), p0, R.color.white);
            v2.append(" ");
            StringBuilder p0 = new StringBuilder();
            p0.append("[");
            p0.append(v0);
            p0.append("]");
            String p0 = p0.toString();
            v2.append(p0);
            String v0 = v2.toString();
            int v0 = v0.length();
            int p0 = p0.length();
            String p0 = v2.toString();
            int p0 = p0.length();
            this.U(v2, (v0 - p0), p0, R.color.color_FFFFF600);
            Resources p0 = this.mContext.getResources();
            String p0 = p0.getString(R.string.live_msg_is_coming_by_end);
            boolean v0 = TextUtils.isEmpty(p0);
            if (v0 == 0) {
                v2.append(" ");
                v2.append(p0);
                String p1 = v2.toString();
                int p1 = p1.length();
                int p0 = p0.length();
                String p0 = v2.toString();
                int p0 = p0.length();
                this.U(v2, (p1 - p0), p0, R.color.white);
                Resources p0 = this.mContext.getResources();
                String p0 = p0.getString(R.string.live_msg_is_coming);
                v2.append(p0);
                String p0 = v2.toString();
                int p0 = p0.length();
                this.U(v2, 0, p0, R.color.white);
            }
            p2.setText(v2);
        }
    }

    private void N(com.juxiao.androidx.widget.EmojiTextView p0, com.tongdaxing.xchat_core.bean.im.RoomTipAttachment p1, com.tongdaxing.xchat_core.bean.IMChatRoomMember p2) {
        SpannableStringBuilder v0 = new SpannableStringBuilder();
        if (p1 != 0) {
            if (p2 == 0) {
            } else {
                String v1 = p2.getNick();
                boolean v1 = StringUtils.isEmpty(v1);
                if (v1 != 0) {
                    return;
                }
                String v1 = p2.getNick();
                v0.append(v1);
                String v2 = v0.toString();
                int v2 = v2.length();
                int v1 = v1.length();
                String v1 = v0.toString();
                int v1 = v1.length();
                this.U(v0, (v2 - v1), v1, R.color.color_FFFFF600);
                v0.append(" ");
                int v1 = p2.getVideoRoomExperLevel();
                if (v1 < 5) {
                    int v1 = p2.getExperLevel();
                    if (v1 < 5) {
                        String v1 = p2.getIsNewUserPic();
                        this.P(v0, v1, p0);
                    }
                }
                String v1 = p2.getVideoRoomExperLevelPic();
                String p2 = p2.getExperLevelPic();
                this.E(v0, v1, p2, p0);
                int p2 = p1.getSecond();
                if (p2 == 21) {
                    Resources p1 = this.mContext.getResources();
                    String p1 = p1.getString(R.string.room_shared);
                } else {
                    int p1 = p1.getSecond();
                    if (p1 == 22) {
                        Resources p1 = this.mContext.getResources();
                        String p1 = p1.getString(R.string.room_attention_owner);
                    } else {
                    }
                }
                v0.append("");
                String p2 = v0.toString();
                int p2 = p2.length();
                int p1 = "".length();
                String p1 = v0.toString();
                int p1 = p1.length();
                this.U(v0, (p2 - p1), p1, R.color.white);
                p0.setText(v0);
            }
        }
    }

    private void O(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0, com.juxiao.androidx.widget.EmojiTextView p1, android.widget.TextView p2) {
        IMChatRoomMember v0 = p0.getImChatRoomMember();
        if (v0 == 0) {
            Resources v2 = this.mContext.getResources();
            String v1 = v2.getString(R.string.room_me);
        } else {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            String v3 = v0.getAccount();
            boolean v2 = v2.isOwner(v3);
            if (v2 != 0) {
                Resources v2 = this.mContext.getResources();
                String v1 = v2.getString(v1);
            } else {
                String v1 = v0.getNick();
            }
        }
        SpannableStringBuilder v2 = new SpannableStringBuilder("");
        this.Q(v2, p1, v1);
        if (v0 != 0) {
            int v1 = v0.getVideoRoomExperLevel();
            if (v1 < 5) {
                int v1 = v0.getExperLevel();
                if (v1 < 5) {
                    String v1 = v0.getIsNewUserPic();
                    this.P(v2, v1, p1);
                }
            }
            String v1 = v0.getVideoRoomExperLevelPic();
            String v4 = v0.getExperLevelPic();
            this.E(v2, v1, v4, p1);
            VipDetailInfo v1 = v0.getVip();
            this.Z(v2, v1, p1);
            List v1 = v0.getWears();
            this.a0(v2, v1, p1);
        }
        if (p2 != 0) {
            SpannableStringBuilder v6 = new SpannableStringBuilder("");
            boolean v3 = p0.isAitRoomMsg();
            if (v3 != 0) {
                this.y(v6, p0);
            } else {
                String v3 = p0.getContent();
                v6.append(v3);
                String v3 = v6.toString();
                int v3 = v3.length();
                String p0 = p0.getContent();
                int p0 = p0.length();
                String p0 = v6.toString();
                int p0 = p0.length();
                this.U(v6, (v3 - p0), p0, R.color.white);
            }
            if (v0 == 0) {
            } else {
                String v1 = v0.getChatBgUrl();
            }
            boolean p0 = TextUtils.isEmpty(v1);
            if (p0 != 0) {
                p2.setBackgroundResource(R.drawable.bg_live_msg_default);
            } else {
                NinePatchBitmapLoader p0 = NinePatchBitmapLoader.getInstance();
                String v0 = v0.getChatBgUrl();
                p0.doLoadNinePatch(p2, v0, R.drawable.bg_live_msg_default);
            }
            p2.setText(v6);
        } else {
            boolean p2 = p0.isAitRoomMsg();
            if (p2 != 0) {
                this.y(v2, p0);
            } else {
                String p2 = p0.getContent();
                v2.append(p2);
                String p2 = v2.toString();
                int p2 = p2.length();
                String p0 = p0.getContent();
                int p0 = p0.length();
                String p0 = v2.toString();
                int p0 = p0.length();
                this.U(v2, (p2 - p0), p0, R.color.white);
            }
            if (v0 == 0) {
            } else {
                String v1 = v0.getChatBgUrl();
            }
            boolean p0 = TextUtils.isEmpty(v1);
            if (p0 != 0) {
                p1.setBackgroundResource(R.drawable.bg_live_msg_default);
            } else {
                NinePatchBitmapLoader p0 = NinePatchBitmapLoader.getInstance();
                String p2 = v0.getChatBgUrl();
                p0.doLoadNinePatch(p1, p2, R.drawable.bg_live_msg_default);
            }
        }
        p1.setText(v2);
    }

    private void P(android.text.SpannableStringBuilder p0, String p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        if (p1 != 0) {
            p0.append("level_placeholder");
            ImageSpan p1 = a.a.e(this.mContext, p1, p2, 1109917696, 1099956224);
            String p2 = p0.toString();
            int p2 = p2.length();
            String v0 = p0.toString();
            int v0 = v0.length();
            p0.setSpan(p1, (p2 + -17), v0, 33);
        }
    }

    private void Q(android.text.SpannableStringBuilder p0, android.widget.TextView p1, String p2) {
        if (this.n == 0) {
            TextPaint v0 = p1.getPaint();
            float v0 = Layout.getDesiredWidth("...", 0, 3, v0);
            this.n = ((int) v0);
        }
        RecyclerView v0 = this.getRecyclerView();
        int v0 = v0.getWidth();
        StringBuilder v4 = new StringBuilder();
        v4.append(p2);
        v4.append(" ");
        String v4 = v4.toString();
        int v6 = p2.length();
        TextPaint v7 = p1.getPaint();
        float v4 = Layout.getDesiredWidth(v4, 0, (v6 + 1), v7);
        if (Double.compare(v4, ((float) (v0 - this.k))) > 0) {
            StringBuilder v5 = new StringBuilder(p2);
            int p2 = p2.length();
            int p2 = Math.max(3, ((int) (((float) (p2 * (v0 - this.k))) / v4)));
            v5.subSequence(0, p2);
            int p2 = v5.length();
            TextPaint v4 = p1.getPaint();
            float p2 = Layout.getDesiredWidth(v5, 0, p2, v4);
            if (Double.compare(p2, ((float) ((v0 - this.k) - this.n))) > 0) {
                int p2 = v5.length();
                if (p2 > 3) {
                    int p2 = v5.length();
                    v5.deleteCharAt((p2 + -1));
                    // loop back -> :goto_56
                }
            }
            v5.append("...");
            p0.append(v5);
        } else {
            boolean p1 = TextUtils.isEmpty((p2 + -1));
            if (p1 != 0) {
            }
            SpannableStringBuilder p1 = p0.append("");
            p1.append(v5);
        }
        String p1 = p0.toString();
        int p1 = p1.length();
        this.U(p0, 0, p1, R.color.color_FFFFF600);
    }

    private void U(android.text.SpannableStringBuilder p0, int p1, int p2, int p3) {
        int p3 = a.getColor(this.mContext, p3);
        ForegroundColorSpan v0 = new ForegroundColorSpan(p3);
        p0.setSpan(v0, p1, p2, 33);
    }

    private void V(android.text.SpannableStringBuilder p0, int p1, int p2, String p3) {
        if (p3 != 0) {
        } else {
        }
        int p3 = Color.parseColor("#FFFFFF");
        ForegroundColorSpan v0 = new ForegroundColorSpan(p3);
        p0.setSpan(v0, p1, p2, 33);
    }

    private void W(int p0, com.tongdaxing.xchat_core.bean.attachmsg.RoomQueueMsgAttachment p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        String p1 = p1.getUid();
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner(p1);
        if (v0 != 0) {
            Resources p1 = this.mContext.getResources();
            String p1 = p1.getString(R.string.room_owner_text);
        } else {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean p1 = v0.isRoomAdmin(p1);
            if (p1 != 0) {
                Resources p1 = this.mContext.getResources();
                String p1 = p1.getString(R.string.room_manager);
            } else {
            }
        }
        String v0 = this.mContext.getString(R.string.room_sys_message);
        SpannableStringBuilder v2 = new SpannableStringBuilder(v0);
        int v0 = v0.length();
        this.U(v2, 0, v0, R.color.white_alpha_54);
        v2.append("");
        int v0 = v2.length();
        int p1 = "".length();
        int p1 = v2.length();
        this.U(v2, (v0 - p1), p1, R.color.white);
        if (p0 == 155) {
            String v1 = this.mContext.getString(R.string.blocked_small_gifts_effects);
        } else {
            if (this.mContext == 156) {
                String v1 = this.mContext.getString(R.string.turn_on_small_gifts_effects);
            } else {
                if (this.mContext == 154) {
                    String v1 = this.mContext.getString(R.string.closed_the_chat_room);
                } else {
                    if (this.mContext == 153) {
                        String v1 = this.mContext.getString(R.string.open_the_chat_room);
                    }
                }
            }
        }
        v2.append(v1);
        int p0 = v2.length();
        int p1 = v1.length();
        int p1 = v2.length();
        this.U(v2, (p0 - p1), p1, R.color.white_alpha_54);
        p2.setText(v2);
    }

    private void X(android.widget.TextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        IMCustomAttachment p1 = p1.getAttachment();
        if (((RoomTurntableAttachment) p1) != 0) {
            TurntableDetails v0 = ((RoomTurntableAttachment) p1).getTurntableDetails();
            if (v0 == 0) {
            } else {
                Context v0 = p0.getContext();
                TurntableDetails v2 = ((RoomTurntableAttachment) p1).getTurntableDetails();
                String v2 = v2.getNick();
                new Object[][2][0] = v2;
                TurntableDetails p1 = ((RoomTurntableAttachment) p1).getTurntableDetails();
                int p1 = p1.getGold();
                String p1 = String.valueOf(p1);
                new Object[][2][1] = p1;
                String p1 = v0.getString(R.string.turntable_win_tip2, new Object[][2]);
                Spanned p1 = Html.fromHtml(p1);
                p0.setText(p1);
            }
        }
    }

    private void Y(android.widget.TextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1, int p2) {
        IMCustomAttachment p1 = p1.getAttachment();
        Resources v0 = this.mContext.getResources();
        int v0 = v0.getColor(R.color.color_FFC261);
        p0.setTextColor(v0);
        if (p2 == 100022) {
            StringBuilder p2 = new StringBuilder();
            p2.append("<font color='#9FA4AD'>");
            Context v0 = p0.getContext();
            String v0 = v0.getString(R.string.room_sys_message);
            p2.append(v0);
            p2.append("</font>");
            Context v0 = p0.getContext();
            TurntableDetails p1 = ((RoomTurntableAttachment) p1).getTurntableDetails();
            String p1 = p1.getNick();
            new Object[][1][0] = p1;
            String p1 = v0.getString(R.string.turntable_create, new Object[][1]);
            p2.append(p1);
            String p1 = p2.toString();
            Spanned p1 = Html.fromHtml(p1);
            p0.setText(p1);
        } else {
            if (p2 == 100025) {
                TurntableDetails p2 = p1.getTurntableDetails();
                boolean p2 = p2.isActive();
                if (p2 != 0) {
                    StringBuilder p2 = new StringBuilder();
                    p2.append("<font color='#9FA4AD'>");
                    Context v0 = p0.getContext();
                    String v0 = v0.getString(R.string.room_sys_message);
                    p2.append(v0);
                    p2.append("</font>");
                    Context v0 = p0.getContext();
                    TurntableDetails p1 = p1.getTurntableDetails();
                    String p1 = p1.getNick();
                    new Object[][new Object[][1]][0] = p1;
                    String p1 = v0.getString(R.string.turntable_close_tip, new Object[][new Object[][1]]);
                    p2.append(p1);
                    String p1 = p2.toString();
                    Spanned p1 = Html.fromHtml(p1);
                } else {
                    StringBuilder p1 = new StringBuilder();
                    p1.append("<font color='#9FA4AD'>");
                    Context p2 = p0.getContext();
                    String p2 = p2.getString(R.string.room_sys_message);
                    p1.append(p2);
                    p1.append("</font>");
                    Context p2 = p0.getContext();
                    String p2 = p2.getString(R.string.turntable_close_tip_a);
                    p1.append(p2);
                    String p1 = p1.toString();
                    Spanned p1 = Html.fromHtml(p1);
                }
                p0.setText(p1);
            } else {
                StringBuilder p2 = new StringBuilder();
                p2.append("<font color='#9FA4AD'>");
                Context v0 = p0.getContext();
                String v0 = v0.getString(R.string.room_sys_message);
                p2.append(v0);
                p2.append("</font>");
                Context v0 = p0.getContext();
                TurntableDetails v4 = p1.getTurntableDetails();
                String v4 = v4.getNick();
                new Object[][2][0] = v4;
                StringBuilder v1 = new StringBuilder();
                v1.append("");
                TurntableDetails p1 = p1.getTurntableDetails();
                int p1 = p1.getPond();
                v1.append(p1);
                String p1 = v1.toString();
                new Object[][2][new Object[][new Object[][1]]] = p1;
                String p1 = v0.getString(R.string.turntable_win_tip, new Object[][2]);
                p2.append(p1);
                String p1 = p2.toString();
                Spanned p1 = Html.fromHtml(p1);
                p0.setText(p1);
            }
        }
    }

    private void Z(android.text.SpannableStringBuilder p0, com.tongdaxing.xchat_core.bean.user.VipDetailInfo p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        if (p1 != 0) {
            String v0 = p1.getVipPic();
            boolean v0 = TextUtils.isEmpty(v0);
            if (v0 != 0) {
            } else {
                p0.append("vip_placeholder");
                String v3 = p1.getVipPic();
                ImageSpan p1 = a.a.e(this.mContext, v3, p2, 1101004800, 1101004800);
                String p2 = p0.toString();
                int p2 = p2.length();
                String v0 = p0.toString();
                int v0 = v0.length();
                p0.setSpan(p1, (p2 + -15), v0, 33);
                p0.append(" ");
            }
        }
    }

    private void a0(android.text.SpannableStringBuilder p0, java.util.List p1, com.juxiao.androidx.widget.EmojiTextView p2) {
        boolean v0 = a.a(p1);
        if (v0 != 0) {
            return;
        }
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            boolean v1 = TextUtils.isEmpty(((String) v0));
            if (v1 != 0) { /* -> :cond_b */ }
            this.H(p0, ((String) v0), p2);
            // loop back -> :goto_b
        }
    }

    private void b0() {
        if (this.e == 0) {
            View v0 = View.inflate(this.mContext, R.layout.layout_live_join_msg, 0);
            this.e = v0;
            View v0 = v0.findViewById(R.id.fl_join);
            c v2 = new c(this);
            v0.setOnClickListener(v2);
            View v0 = this.e.findViewById(R.id.fl_fiexd_view);
            this.d = ((FrameLayout) v0);
            this.r();
        } else {
            int v0 = ((FrameLayout) v0).getVisibility();
            if (v0 == 8) {
                this.c0();
            }
        }
        int v0 = this.getFooterLayoutCount();
        if (v0 == 0) {
            this.addFooterView(this.e);
        } else {
            int v0 = this.e.getVisibility();
            if (v0 == 8) {
                this.e.setVisibility(0);
            }
        }
    }

    private void c0() {
        if (this.g == 0) {
            return;
        }
        if (this.d != 0) {
            int v0 = this.d.getHeight();
            if (v0 == 0) {
            } else {
                if (Double.compare(this.f, 0) < 0) {
                    return;
                }
                if (this.q != 0) {
                    return;
                }
                RecyclerView v0 = this.getRecyclerView();
                int v0 = v0.getHeight();
                if (v0 == 0) {
                    return;
                }
                RecyclerView v0 = this.getRecyclerView();
                RecyclerView$LayoutManager v0 = v0.getLayoutManager();
                int v0 = ((LinearLayoutManager) v0).findFirstCompletelyVisibleItemPosition();
                if (v0 > 0) {
                    ViewGroup$LayoutParams v0 = this.d.getLayoutParams();
                    v0.height = 0;
                    this.d.setLayoutParams(v0);
                    this.q = 1;
                    return;
                }
                ViewGroup$LayoutParams v0 = this.d.getLayoutParams();
                int v1 = this.p();
                v0.height = v1;
                this.d.setLayoutParams(v0);
            }
        }
    }

    public static void g(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0, android.view.View p1) {
        p0.v(p1);
    }

    public static void h(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0) {
        p0.t();
    }

    public static void i(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0, com.chad.library.adapter.base.BaseViewHolder p1) {
        p0.u(p1);
    }

    static android.view.View j(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0) {
        return p0.e;
    }

    static void k(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0, long p1) {
        p0.f = p1;
    }

    static void l(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0, boolean p1) {
        p0.h = p1;
    }

    private void m(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0) {
        if (this.g == 0) {
            return;
        }
        if (this.p == 0) {
            return;
        }
        if (this.mContext == 0) {
            return;
        }
        if (this.h != 0) {
            this.n(p0);
            return;
        }
        this.h = 1;
        IMChatRoomMember v0 = p0.getImChatRoomMember();
        if (v0 != 0) {
            IMChatRoomMember v0 = p0.getImChatRoomMember();
            long v0 = v0.getLongAccount();
            this.f = v0;
        }
        this.b0();
        this.e.setVisibility(0);
        View v0 = this.e.findViewById(R.id.tv_name);
        View v1 = this.e.findViewById(R.id.tv_content);
        this.M(p0, ((TextView) v0), ((EmojiTextView) v1));
        this.e.removeCallbacks(this.r);
        this.e.postDelayed(this.r, 5000, R.id.tv_content);
        this.e.postDelayed(this.s, 1000, R.id.tv_content);
    }

    private void n(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0) {
        int v0 = this.i.size();
        if (Double.compare(((long) v0), 20) > 0) {
            this.i.poll();
        }
        this.i.add(p0);
    }

    private int p() {
        if (this.e != 0) {
            ViewParent v0 = this.e.getParent();
            if (v0 == 0) {
            } else {
                ViewParent v0 = this.e.getParent();
                int v0 = ((ViewGroup) v0).getTop();
                RecyclerView v2 = this.getRecyclerView();
                int v2 = v2.getHeight();
                Resources v0 = this.mContext.getResources();
                int v0 = v0.getDimensionPixelOffset(R.dimen.dp_36);
                int v0 = Math.max(0, ((v2 - v0) - v0));
                return v0;
            }
        }
        return 0;
    }

    private void q() {
        if (this.e == 0) {
            return;
        }
        ViewGroup$LayoutParams v0 = this.e.getLayoutParams();
        if (v0 == 0) {
            return;
        }
        this.e.setVisibility(8);
    }

    private void r() {
        RecyclerView v0 = this.getRecyclerView();
        RecyclerView$LayoutManager v0 = v0.getLayoutManager();
        int v0 = ((LinearLayoutManager) v0).findLastVisibleItemPosition();
        RecyclerView v1 = this.getRecyclerView();
        RecyclerView$ViewHolder v0 = v1.findViewHolderForAdapterPosition(v0);
        if (v0 != 0) {
            if (v0.itemView == 0) {
            } else {
                int v0 = v0.itemView.getBottom();
                RecyclerView v1 = this.getRecyclerView();
                int v1 = v1.getHeight();
                Resources v0 = this.mContext.getResources();
                int v0 = v0.getDimensionPixelOffset(R.dimen.dp_36);
                ViewGroup$LayoutParams v0 = this.d.getLayoutParams();
                int v1 = Math.max(0, (((v1 - v0) - v0) - this.m));
                v0.height = v1;
                this.d.setLayoutParams(v0);
            }
        }
    }

    private boolean s() {
        String v0 = a$c.b();
        String v2 = a.a.a();
        boolean v0 = v0.equals(v2);
        if (v0 == 0) {
            String v1 = a.a.a();
            boolean v0 = "zh".equals(v1);
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    private void t() {
        this.h = 0;
        Object v0 = this.i.poll();
        if (((ChatRoomMessage) v0) != 0) {
            this.m(((ChatRoomMessage) v0));
        }
    }

    private void u(com.chad.library.adapter.base.BaseViewHolder p0) {
        LinearLayout v1 = this.getFooterLayout();
        if (p0.itemView == v1) {
            return;
        }
        int v0 = this.d.getHeight();
        int p0 = p0.itemView.getHeight();
        Resources p0 = this.mContext.getResources();
        int p0 = p0.getDimensionPixelOffset(R.dimen.dp_10);
        ViewGroup$LayoutParams p0 = this.d.getLayoutParams();
        int v0 = Math.max(0, ((v0 - p0) - p0));
        p0.height = v0;
        this.d.setLayoutParams(p0);
    }

    private void v(android.view.View p0) {
        if (Double.compare(this.f, 0) > 0) {
            if (this.j != 0) {
                this.j.a(this.f, v1);
            }
        }
    }

    private void w(com.juxiao.androidx.widget.EmojiTextView p0, java.util.List p1) {
        boolean v0 = a.a(p1);
        if (v0 != 0) {
            return;
        }
        try {
            Application v0 = d0.a();
            boolean v0 = f.a(v0);
            SpannableStringBuilder v1 = new SpannableStringBuilder();
            Iterator p1 = p1.iterator();
            boolean v2 = p1.hasNext();
            if (v2 != 0) {
                Object v2 = p1.next();
            }
            if (v0 != 0) {
                try {
                } else {
                    boolean v4 = this.s();
                    if (v4 != 0) {
                    } else {
                        StringBuilder v4 = new StringBuilder();
                        v4.append("string_");
                        String v5 = a.a.a();
                        v4.append(v5);
                        String v4 = v4.toString();
                    }
                }
                String v4 = ((Json) v2).str(v4, "");
                boolean v5 = StringUtils.isEmpty(v4);
                if (v5 != 0) {
                    String v4 = ((Json) v2).str("string");
                }
                v1.append(v4);
                int v3 = v1.length();
                int v4 = v4.length();
                int v4 = v1.length();
                String v2 = ((Json) v2).str("color", "#FFFFFF");
                this.V(v1, (v3 - v4), v4, v2);
                // loop back -> :goto_18
            }
            p0.setText(v1);
        }
        catch (Exception e) {
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void x(android.text.SpannableStringBuilder p0, int p1, int p2) {
        int v1 = a.getColor(this.mContext, R.color.color_ffffc824);
        ForegroundColorSpan v0 = new ForegroundColorSpan(v1);
        p0.setSpan(v0, p1, p2, 33);
    }

    private void y(android.text.SpannableStringBuilder p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        String v0 = p1.getContent();
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        String v2 = p1.getAitAccount();
        long v2 = JavaUtil.str2long(v2);
        boolean v1 = ((IAuthCore) v1).isMySelf(v2, v3);
        if (v1 != 0) {
            String v2 = p1.getAitNick();
            StringBuilder v3 = new StringBuilder();
            v3.append("@");
            Resources v4 = this.mContext.getResources();
            String v4 = v4.getString(R.string.ait_me);
            v3.append(v4);
            String v3 = v3.toString();
            String v0 = v0.replace(v2, v3);
        }
        p0.append(v0);
        String v2 = p0.toString();
        int v2 = v2.length();
        int v0 = v0.length();
        int v0 = p1.getAitIndex();
        if (v1 != 0) {
        } else {
            String p1 = (((v2 - v0) + v0) + 3).getAitNick();
            int p1 = p1.length();
        }
        this.x(p0, ((v2 - v0) + v0), (p1 + ((v2 - v0) + v0)));
        String v0 = p0.toString();
        int v0 = v0.length();
        this.U(p0, (p1 + ((v2 - v0) + v0)), v0, R.color.white);
    }

    private void z(com.juxiao.androidx.widget.EmojiTextView p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        IMCustomAttachment p1 = p1.getAttachment();
        String v2 = ((RoomCoupleUpMicroAttachment) p1).getOwnerNick();
        new Object[][2][0] = v2;
        String p1 = ((RoomCoupleUpMicroAttachment) p1).getTargetNick();
        new Object[][2][1] = p1;
        String p1 = this.mContext.getString(R.string.room_message_cp_up_mic, new Object[][2]);
        Spanned p1 = Html.fromHtml(p1);
        p0.setText(p1);
    }

    public void R(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter$b p0) {
        this.j = p0;
    }

    public void S(boolean p0) {
        this.p = p0;
        if (p0 != 0) {
            this.notifyDataSetChanged();
        } else {
            this.q();
        }
    }

    public void T(boolean p0) {
        this.g = p0;
    }

    public void addData(java.util.Collection p0) {
        int v0 = this.mData.size();
        if (v0 == 0) {
        } else {
        }
        Iterator p0 = p0.iterator();
        boolean v3 = p0.hasNext();
        if (v3 != 0) {
            Object v3 = p0.next();
            String v4 = ((ChatRoomMessage) v3).getRoute();
            boolean v4 = "chatRoomMemberIn".equalsIgnoreCase(v4);
            if (v4 != 0) {
                this.m(((ChatRoomMessage) v3));
                // loop back -> :goto_11
            }
            this.mData.add(((ChatRoomMessage) v3));
            // loop back -> :goto_11
        }
        try {
            int p0 = this.mData.size();
            if (p0 > 200) {
                List v3 = this.mData.subList(0, 66);
                ArrayList p0 = new ArrayList(v3);
                this.mData.removeAll(p0);
                int p0 = p0.size();
                this.notifyItemRangeRemoved(0, p0);
            }
            catch (Exception e) {
                e.printStackTrace();
                StringBuilder v3 = new StringBuilder();
                v3.append(" add data limit fail = ");
                String p0 = e.getMessage();
                v3.append(p0);
                String p0 = v3.toString();
                LogUtil.w("messageView", p0);
                if (this.p == 0) {
                    return;
                }
                if (0 != 0) {
                    if (this.e != 0) {
                        ViewParent v0 = this.e.getParent();
                        if (v0 != 0) {
                            this.e.setVisibility(4);
                        }
                    }
                    this.notifyDataSetChanged();
                } else {
                    if ((0 + 1) > 0) {
                        if (this.e != 0) {
                            ViewParent v0 = this.e.getParent();
                            if (v0 != 0) {
                                int v0 = this.e.getVisibility();
                                if (v0 == 4) {
                                this.h = 0;
                                this.q();
                                }
                            }
                        }
                        int p0 = this.mData.size();
                        int v0 = this.getHeaderLayoutCount();
                        this.notifyItemRangeInserted(((p0 - (0 + 1)) + v0), (0 + 1));
                    }
                }
            }
        }
    }

    public void bindToRecyclerView(androidx.recyclerview.widget.RecyclerView p0) {
        this.bindToRecyclerView(p0);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.o(p0, ((ChatRoomMessage) p1));
    }

    public void d0(int p0) {
        if (p0 == this.o) {
            return;
        }
        this.o = p0;
        this.c0();
    }

    protected void o(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.ChatRoomMessage p1) {
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.tv_content);
        ((EmojiTextView) v0).setText("");
        ((EmojiTextView) v0).setTextColor(-1);
        View v1 = p0.getView(R.id.tv_text);
        View v3 = p0.getView(R.id.iv_image);
        int[] v2 = new int[]{R.id.iv_image};
        p0.addOnClickListener(v2);
        int p0 = p1.getItemType();
        if (p0 != 0) {
            if (p0 != 1) {
            } else {
                ((TextView) v1).setBackgroundResource(R.drawable.bg_live_msg_default);
                c.k(((TextView) v1), this.l);
                ((EmojiTextView) v0).setBackgroundResource(R.drawable.bg_live_msg_default);
                c.k(((EmojiTextView) v0), this.l);
            }
            String v2 = p1.getRoute();
            boolean p0 = "ChatRoomTip".equalsIgnoreCase(v2);
            if (p0 != 0) {
                Resources p0 = this.mContext.getResources();
                int p0 = p0.getColor(R.color.color_FFC261);
                ((EmojiTextView) v0).setTextColor(p0);
                String p0 = p1.getContent();
                ((EmojiTextView) v0).setText(p0);
            } else {
                String v2 = p1.getRoute();
                boolean p0 = "sendTextReport".equalsIgnoreCase(v2);
                if (p0 != 0) {
                    this.O(p1, ((EmojiTextView) v0), R.color.color_FFC261);
                } else {
                    String v1 = p1.getRoute();
                    boolean p0 = "chatRoomMemberIn".equalsIgnoreCase(v1);
                    if (p0 != 0) {
                    } else {
                        String v1 = p1.getRoute();
                        boolean p0 = "roomLuckyBagCreate".equalsIgnoreCase(v1);
                        if (p0 != 0) {
                            this.B(p1, ((EmojiTextView) v0));
                        } else {
                            String v1 = p1.getRoute();
                            boolean p0 = "sendMessageReport".equalsIgnoreCase(v1);
                            if (p0 != 0) {
                                IMCustomAttachment p0 = p1.getAttachment();
                                int v1 = p0.getFirst();
                                if (v1 == 2) {
                                int v1 = p0.getSecond();
                                if (v1 != 21) {
                                int v1 = p0.getSecond();
                                if (v1 != 22) { /* -> :cond_1b5 */ }
                                }
                                IMChatRoomMember p1 = p1.getImChatRoomMember();
                                this.N(((EmojiTextView) v0), ((RoomTipAttachment) p0), p1);
                                } else {
                                int v1 = ((RoomTipAttachment) p0).getFirst();
                                if (v1 == 3) {
                                this.J(((EmojiTextView) v0), p1);
                                } else {
                                int v1 = ((RoomTipAttachment) p0).getFirst();
                                if (v1 != 12) { /* -> :cond_ec */ }
                                this.L(((EmojiTextView) v0), p1);
                                int v1 = ((RoomTipAttachment) p0).getFirst();
                                if (v1 != 9) { /* -> :cond_f9 */ }
                                this.I(((EmojiTextView) v0), p1);
                                int v1 = ((RoomTipAttachment) p0).getFirst();
                                if (v1 != 16) { /* -> :cond_108 */ }
                                this.F(((LotteryBoxAttachment) ((RoomTipAttachment) p0)), ((EmojiTextView) v0));
                                int v1 = ((LotteryBoxAttachment) ((RoomTipAttachment) p0)).getFirst();
                                if (v1 != 4) { /* -> :cond_12e */ }
                                if ((((LotteryBoxAttachment) ((RoomTipAttachment) p0)) instanceof RoomRuleAttachment) == 0) { /* -> :cond_1b5 */ }
                                Resources p1 = this.mContext.getResources();
                                int p1 = p1.getColor(R.color.color_FFFFF600);
                                ((EmojiTextView) v0).setTextColor(p1);
                                String p0 = ((RoomRuleAttachment) ((LotteryBoxAttachment) ((RoomTipAttachment) p0))).getRule();
                                ((EmojiTextView) v0).setText(p0);
                                int v1 = p0.getFirst();
                                if (v1 != 8) { /* -> :cond_141 */ }
                                int p1 = p0.getSecond();
                                this.W(p1, ((RoomQueueMsgAttachment) p0), ((EmojiTextView) v0));
                                int v1 = ((RoomQueueMsgAttachment) p0).getFirst();
                                if (v1 != 34) { /* -> :cond_153 */ }
                                int v1 = ((RoomQueueMsgAttachment) p0).getSecond();
                                if (v1 != 1) { /* -> :cond_153 */ }
                                this.G(((RoomQueueMsgAttachment) p0), ((EmojiTextView) v0));
                                int v1 = ((RoomQueueMsgAttachment) p0).getFirst();
                                if (v1 != 10000) { /* -> :cond_161 */ }
                                this.C(((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)), ((EmojiTextView) v0));
                                int v1 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (v1 != 36) { /* -> :cond_16d */ }
                                this.A(((EmojiTextView) v0), p1);
                                int v1 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (v1 != 37) { /* -> :cond_179 */ }
                                this.z(((EmojiTextView) v0), p1);
                                int v1 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (v1 != 74) { /* -> :cond_185 */ }
                                this.K(p1, ((EmojiTextView) v0), ((RecycledImageView) v3));
                                int v1 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (v1 == 100022) { /* -> :cond_1ae */ }
                                int v1 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (v1 == 100025) { /* -> :cond_1ae */ }
                                int v1 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (v1 != 100027) { /* -> :cond_1a1 */ }
                                int p0 = ((RoomHtmlTextAttachment) ((RoomQueueMsgAttachment) p0)).getFirst();
                                if (p0 != 100028) { /* -> :cond_1b5 */ }
                                this.X(((EmojiTextView) v0), p1);
                                int p0 = p0.getFirst();
                                this.Y(((EmojiTextView) v0), p1, p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView p0) {
        if (this.e != 0) {
            this.e.removeCallbacks(this.r);
        }
        this.i.clear();
        a.a.a();
        this.onDetachedFromRecyclerView(p0);
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.onViewAttachedToWindow(((BaseViewHolder) p0));
    }

    public void onViewAttachedToWindow(com.chad.library.adapter.base.BaseViewHolder p0) {
        this.onViewAttachedToWindow(p0);
        if (this.g == 0) {
            return;
        }
        if (this.d != 0) {
            int v0 = this.getFooterLayoutCount();
            if (v0 == 0) {
            } else {
                if (Double.compare(this.f, 0) < 0) {
                    return;
                }
                d v1 = new d(this, p0);
                p0.itemView.post(v1);
            }
        }
    }

    // === Inner / Anonymous Class: MessageAdapter$a ===
    // Source file: SourceFile
    class MessageAdapter$a implements Runnable {
        final com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter a;

        MessageAdapter$a(com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter p0) {
            this.a = p0;
            super();
        }

        public void run() {
            View v0 = MessageAdapter.j(this.a);
            if (v0 != 0) {
                View v0 = MessageAdapter.j(this.a);
                ViewParent v0 = v0.getParent();
                if (v0 != 0) {
                    MessageAdapter.k(this.a, -1, v2);
                    MessageAdapter.l(this.a, 0);
                    View v0 = MessageAdapter.j(this.a);
                    v0.setVisibility(4);
                }
            }
        }

    }

    // === Inner / Anonymous Class: MessageAdapter$b ===
    // Source file: SourceFile
    public abstract interface MessageAdapter$b {
        public abstract void a(long p0);

    }
}
