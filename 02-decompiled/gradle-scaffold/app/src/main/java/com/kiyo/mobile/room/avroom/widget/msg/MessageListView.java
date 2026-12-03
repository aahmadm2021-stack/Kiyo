package com.kiyo.mobile.room.avroom.widget.msg;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.im.CustomFullServiceAttachment;
import com.tongdaxing.xchat_core.bean.im.GiftAttachment;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.ImageAttachment;
import com.tongdaxing.xchat_core.bean.im.LotteryBoxAttachment;
import com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomTipAttachment;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.text.k;
import m9.b;
import z7.c;

// Source file: SourceFile
public final class MessageListView extends android.widget.FrameLayout implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    static final kotlin.reflect.j[] l;
    private int a;
    private boolean b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private java.util.List d;
    private boolean e;
    private final kotlin.f f;
    private final kotlin.f g;
    private final kotlin.f h;
    private final kotlin.f i;
    private final kotlin.f j;
    private int k;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MessageListView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/msg/MessageListViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        MessageListView.l = new j[][1];
    }

    public MessageListView(android.content.Context p0, int p1, android.util.AttributeSet p2, int p3) {
        t.f(p0, "context");
        super(p0, p2, p3);
        this.a = p1;
        n p1 = new n();
        this.c = p1;
        ArrayList p1 = new ArrayList();
        this.d = p1;
        MessageListView$_messageAdapter$2 p1 = new MessageListView$_messageAdapter$2(this);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.f = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, MessageListView$_tempMessages$2.INSTANCE);
        this.g = p1;
        MessageListView$_scrollSpeedLayoutManager$2 p1 = new MessageListView$_scrollSpeedLayoutManager$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.h = p1;
        MessageListView$_messageListView$2 p1 = new MessageListView$_messageListView$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.i = p1;
        MessageListView$_tvBottomTip$2 p1 = new MessageListView$_tvBottomTip$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.j = p1;
        RecyclerView p1 = this.get_messageListView();
        FrameLayout$LayoutParams p2 = new FrameLayout$LayoutParams(-1, -1);
        p1.setLayoutParams(p2);
        p1.setOverScrollMode(2);
        p1.setHorizontalScrollBarEnabled(0);
        ScrollSpeedLinearLayoutManger p3 = this.get_scrollSpeedLayoutManager();
        p1.setLayoutManager(p3);
        ScrollSpeedLinearLayoutManger v0 = this.get_scrollSpeedLayoutManager();
        int v0 = v0.getOrientation();
        Resources v1 = p0.getResources();
        int v1 = v1.getDimensionPixelSize(R.dimen.dp_5);
        c p3 = new c(p0, v0, v1, R.color.transparent);
        p1.addItemDecoration(p3);
        MessageAdapter p1 = this.get_messageAdapter();
        RecyclerView p3 = this.get_messageListView();
        p1.bindToRecyclerView(p3);
        RecyclerView p1 = this.get_messageListView();
        this.addView(p1);
        AppCompatTextView p1 = this.get_tvBottomTip();
        int v0 = Dimens.INSTANCE.getMargin();
        int v1 = DisplayUtils.dip2px(p0, 1106247680);
        FrameLayout$LayoutParams p3 = new FrameLayout$LayoutParams(v0, v1);
        p3.gravity = 81;
        p3.bottomMargin = 0;
        p1.setBackgroundResource(R.drawable.shape_white_r_20);
        p1.setGravity(17);
        String p0 = p0.getString(R.string.message_view_bottom_tip);
        p1.setText(p0);
        Resources p0 = p1.getResources();
        int p0 = p0.getColor(R.color.color_theme);
        p1.setTextColor(p0);
        p1.setLayoutParams(p3);
        p1.setVisibility(8);
        AppCompatTextView p0 = this.get_tvBottomTip();
        this.addView(p0);
        this.j();
        RecyclerView p0 = this.get_messageListView();
        MessageListView$a p1 = new MessageListView$a(this);
        p0.addOnScrollListener(p1);
        AppCompatTextView p0 = this.get_tvBottomTip();
        e p1 = new e(this);
        p0.setOnClickListener(p1);
    }

    public MessageListView(android.content.Context p0, int p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.o p5) {
        if ((p4 & 2) != 0) {
        }
        if ((p4 & 4) != 0) {
        }
        if ((p4 & 8) != 0) {
        }
        super(p0, 0, 0, 0);
    }

    public static void a(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0, android.view.View p1) {
        MessageListView.b(p0, p1);
    }

    private static final void b(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0, android.view.View p1) {
        t.f(p0, "this$0");
        AppCompatTextView p1 = p0.get_tvBottomTip();
        p1.setVisibility(8);
        ScrollSpeedLinearLayoutManger p1 = p0.get_scrollSpeedLayoutManager();
        MessageAdapter p0 = p0.get_messageAdapter();
        int p0 = p0.getItemCount();
        p1.scrollToPositionWithOffset((p0 + -1), 0);
    }

    public static final boolean c(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0) {
        return p0.b;
    }

    public static final com.kiyo.mobile.room.avroom.widget.msg.g d(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0) {
        g p0 = p0.get_delegate();
        return p0;
    }

    public static final com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter e(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0) {
        MessageAdapter p0 = p0.get_messageAdapter();
        return p0;
    }

    public static final com.kiyo.mobile.room.avroom.widget.msg.ScrollSpeedLinearLayoutManger f(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0) {
        ScrollSpeedLinearLayoutManger p0 = p0.get_scrollSpeedLayoutManager();
        return p0;
    }

    public static final androidx.appcompat.widget.AppCompatTextView g(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0) {
        AppCompatTextView p0 = p0.get_tvBottomTip();
        return p0;
    }

    private final com.kiyo.mobile.room.avroom.widget.msg.g get_delegate() {
        Object v0 = this.c.a(this, MessageListView.l[0]);
        return ((g) v0);
    }

    private final com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter get_messageAdapter() {
        Object v0 = this.f.getValue();
        return ((MessageAdapter) v0);
    }

    private final androidx.recyclerview.widget.RecyclerView get_messageListView() {
        Object v0 = this.i.getValue();
        return ((RecyclerView) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.msg.ScrollSpeedLinearLayoutManger get_scrollSpeedLayoutManager() {
        Object v0 = this.h.getValue();
        return ((ScrollSpeedLinearLayoutManger) v0);
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/ChatRoomMessage;>;
    private final java.util.List get_tempMessages() {
        Object v0 = this.g.getValue();
        return ((List) v0);
    }

    private final androidx.appcompat.widget.AppCompatTextView get_tvBottomTip() {
        Object v0 = this.j.getValue();
        return ((AppCompatTextView) v0);
    }

    public static final void h(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0, boolean p1) {
        p0.b = p1;
    }

    private final void j() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        List v0 = v0.getMessages();
        if (((Collection) v0) != 0) {
            boolean v1 = ((Collection) v0).isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                MessageAdapter v0 = this.get_messageAdapter();
                v0.setNewData(0);
            } else {
                List v1 = this.k(v0);
                MessageAdapter v3 = this.get_messageAdapter();
                v3.addData(((Collection) v1));
                if (this.e != 0) {
                    RecyclerView v1 = this.get_messageListView();
                    int v0 = v0.size();
                    v1.scrollToPosition((v0 - 1));
                }
            }
        }
    }

    private final java.util.List k(java.util.List p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 == 0) {
            List p0 = s.j();
            return p0;
        }
        Object v1 = b.a("KEY_PLANT_BEAN_MSG", Boolean.TRUE);
        t.d(v1, "null cannot be cast to non-null type kotlin.Boolean");
        boolean v1 = ((Boolean) v1).booleanValue();
        LinkedList v2 = new LinkedList();
        Iterator p0 = p0.iterator();
        boolean v3 = p0.hasNext();
        if (v3 != 0) {
            Object v3 = p0.next();
            IMCustomAttachment v4 = ((ChatRoomMessage) v3).getAttachment();
            if (v4 != 0) {
                int v10 = v4.getFirst();
                if (v10 == 15) {
                    // loop back -> :goto_2b
                }
                int v10 = v4.getFirst();
                if (v10 == 16) {
                    if (v1 == 0) {
                        AvRoomDataManager v10 = AvRoomDataManager.get();
                        long v11 = ((LotteryBoxAttachment) v4).getUid();
                        boolean v10 = v10.isOwner(v11, v12);
                        if (v10 == 0) {
                            // loop back -> :goto_2b
                        }
                    }
                }
                boolean v10 = v0.isClosedPublicChatSwitch();
                if (v10 != 0) {
                    int v10 = v4.getFirst();
                    if (v10 == 3) { /* -> :cond_2b */ }
                    int v10 = v4.getFirst();
                    if (v10 == 12) { /* -> :cond_2b */ }
                    int v10 = v4.getFirst();
                    if (v10 == 74) { /* -> :cond_2b */ }
                    String v10 = ((ChatRoomMessage) v3).getRoute();
                    boolean v10 = k.s("sendTextReport", v10, 1);
                    if (v10 != 0) {
                        // loop back -> :goto_2b
                    }
                }
                boolean v10 = v0.isAudioLiveRoom();
                if (v10 != 0) {
                    boolean v10 = DemoCache.readRoomPublicGiftInfo();
                    if (v10 == 0) {
                        int v10 = v4.getFirst();
                        if (v10 == 3) { /* -> :cond_2b */ }
                        int v4 = v4.getFirst();
                        if (v4 == 12) {
                            // loop back -> :goto_2b
                        }
                    }
                }
            }
            String v4 = ((ChatRoomMessage) v3).getRoute();
            boolean v4 = k.s("sendMessageReport", v4, 1);
            if (v4 != 0) {
                IMCustomAttachment v4 = ((ChatRoomMessage) v3).getAttachment();
                int v4 = v4.getFirst();
                if (v4 == 74) {
                    IMCustomAttachment v11 = ((ChatRoomMessage) v3).getAttachment();
                    t.d(v11, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.ImageAttachment");
                    String v11 = ((ImageAttachment) v11).getImage();
                    t.e(v11, "getImage(...)");
                    this.d.add(v11);
                }
            }
            if (this.a != 0) {
                if (this.a != 1) {
                    if (this.a != 2) {
                        // loop back -> :goto_2b
                    }
                    String v4 = ((ChatRoomMessage) v3).getRoute();
                    boolean v4 = k.s("sendMessageReport", v4, 1);
                    if (v4 == 0) { /* -> :cond_2b */ }
                    IMCustomAttachment v4 = ((ChatRoomMessage) v3).getAttachment();
                    if (v4 == 0) { /* -> :cond_2b */ }
                    int v5 = v4.getFirst();
                    if (v5 != 3) {
                        int v4 = v4.getFirst();
                        if (v4 != 12) { /* -> :cond_2b */ }
                    }
                    v2.add(((ChatRoomMessage) v3));
                    // loop back -> :goto_2b
                }
                String v4 = ((ChatRoomMessage) v3).getRoute();
                boolean v4 = k.s(v5, v4, 1);
                if (v4 != 0) {
                    v2.add(((ChatRoomMessage) v3));
                }
                String v4 = ((ChatRoomMessage) v3).getRoute();
                boolean v4 = k.s("sendMessageReport", v4, 1);
                if (v4 == 0) { /* -> :cond_2b */ }
                IMCustomAttachment v4 = ((ChatRoomMessage) v3).getAttachment();
                int v4 = v4.getFirst();
                if (v4 != 74) { /* -> :cond_2b */ }
                v2.add(((ChatRoomMessage) v3));
                // loop back -> :goto_2b
            }
            v2.add(((ChatRoomMessage) v3));
            // loop back -> :goto_2b
        }
        return v2;
    }

    private final void l(java.util.List p0) {
        ScrollSpeedLinearLayoutManger v0 = this.get_scrollSpeedLayoutManager();
        int v0 = v0.findLastVisibleItemPosition();
        if (v0 != -1) {
            MessageAdapter v1 = this.get_messageAdapter();
            int v1 = v1.getItemCount();
            if (v0 == (v1 - 1)) {
            } else {
            } else {
            }
            List p0 = this.k(p0);
            if (((Collection) p0) != 0) {
                boolean v1 = ((Collection) p0).isEmpty();
                if (v1 != 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    MessageAdapter v1 = this.get_messageAdapter();
                    v1.addData(((Collection) p0));
                    if (this.e != 0) {
                        if (1 != 0) {
                            this.b = 0;
                            AppCompatTextView p0 = this.get_tvBottomTip();
                            c.i(p0);
                            ScrollSpeedLinearLayoutManger p0 = this.get_scrollSpeedLayoutManager();
                            MessageAdapter v0 = this.get_messageAdapter();
                            int v0 = v0.getItemCount();
                            p0.scrollToPositionWithOffset((v0 - 1), 0);
                        } else {
                            this.b = 1;
                            AppCompatTextView p0 = this.get_tvBottomTip();
                            c.n(p0);
                        }
                    }
                }
            }
        }
    }

    private final void n(int p0) {
        MessageAdapter v0 = this.get_messageAdapter();
        List v0 = v0.getData();
        Object p0 = v0.get(p0);
        IMCustomAttachment p0 = ((ChatRoomMessage) p0).getAttachment();
        t.d(p0, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.ImageAttachment");
        String p0 = ((ImageAttachment) p0).getImage();
        g v0 = this.get_delegate();
        if (v0 != 0) {
            int p0 = this.d.indexOf(p0);
            v0.i(this.d, p0);
        }
    }

    private final void o(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0) {
        String v0 = p0.getRoute();
        boolean v0 = t.a(v0, "sendMessageReport");
        if (v0 != 0) {
            IMCustomAttachment p0 = p0.getAttachment();
            int v0 = p0.getFirst();
            if (v0 != 1) {
                if (v0 != 2) {
                    if (v0 != 3) {
                        if (v0 != 12) {
                            if (v0 != 16) {
                                if (v0 != 36) {
                                if (v0 != 74) {
                                } else {
                                if ((p0 instanceof ImageAttachment) == 0) { /* -> :cond_38 */ }
                                if (((ImageAttachment) p0) == 0) { /* -> :cond_65 */ }
                                long v3 = ((ImageAttachment) p0).getUid();
                                t.d(p0, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.CustomFullServiceAttachment");
                                String v0 = ((CustomFullServiceAttachment) p0).getUrl();
                                if (v0 == 0) { /* -> :cond_55 */ }
                                int v4 = v0.length();
                                if (v4 != 0) { /* -> :cond_54 */ }
                                if (0 == 0) { /* -> :cond_5c */ }
                                long v3 = ((CustomFullServiceAttachment) p0).getLongUid();
                                g p0 = this.get_delegate();
                                if (p0 == 0) { /* -> :cond_65 */ }
                                p0.g(v0);
                                }
                                if ((p0 instanceof LotteryBoxAttachment) != 0) {
                                }
                                if (((LotteryBoxAttachment) p0) == 0) { /* -> :cond_65 */ }
                                long v3 = ((LotteryBoxAttachment) p0).getUid();
                                if ((p0 instanceof GiftAttachment) != 0) {
                                }
                                if (((GiftAttachment) p0) == 0) { /* -> :cond_65 */ }
                                GiftReceiveInfo p0 = ((GiftAttachment) p0).getGiftReceiveInfo();
                                if (p0 == 0) { /* -> :cond_65 */ }
                                long v3 = p0.getUid();
                                if ((p0 instanceof RoomTipAttachment) != 0) {
                                }
                                if (((RoomTipAttachment) p0) == 0) { /* -> :cond_65 */ }
                                long v3 = ((RoomTipAttachment) p0).getUid();
                                int v0 = p0.getSecond();
                                if (v0 != v3) { /* -> :cond_65 */ }
                                if ((p0 instanceof LuckyGiftAttachment) != 0) {
                                }
                                if (((LuckyGiftAttachment) p0) == 0) { /* -> :cond_65 */ }
                                long v3 = ((LuckyGiftAttachment) p0).getUid();
                                IMChatRoomMember p0 = p0.getImChatRoomMember();
                                if (p0 == 0) { /* -> :cond_65 */ }
                                long v3 = p0.getLongAccount();
                                if (Double.compare(v3, 0) <= 0) {
                                StringBuilder p0 = new StringBuilder();
                                p0.append("onItemClick --> parseItemClick : account : ");
                                p0.append(v3, ((LuckyGiftAttachment) p0));
                                String p0 = p0.toString();
                                LogUtil.d("MessageView", p0);
                                return;
                                }
                                StringBuilder p0 = new StringBuilder();
                                p0.append("onItemClick --> parseItemClick : account : ");
                                p0.append(v3, ((LuckyGiftAttachment) p0));
                                String p0 = p0.toString();
                                LogUtil.d("MessageView", p0);
                                g p0 = this.get_delegate();
                                if (p0 != 0) {
                                p0.b(v3, ((LuckyGiftAttachment) p0));
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.msg.g p0) {
        this.c.b(this, MessageListView.l[0], p0);
    }

    public final int getFilterType() {
        return this.a;
    }

    public final void i(com.kiyo.mobile.room.avroom.widget.msg.g p0) {
        t.f(p0, "_delegate");
        this.set_delegate(p0);
    }

    public final void m(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            this.l(p0);
        }
    }

    protected void onDetachedFromWindow() {
        RecyclerView v0 = this.get_messageListView();
        v0.clearOnScrollListeners();
        RecyclerView v0 = this.get_messageListView();
        v0.setAdapter(0);
        this.onDetachedFromWindow();
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        MessageAdapter p0 = this.get_messageAdapter();
        List p0 = p0.getData();
        t.c(p0);
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p2 >= 0) {
                int v0 = p0.size();
                if (p2 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((ChatRoomMessage) p0) != 0) {
                        if (p1 != 0) {
                            int p0 = p1.getId();
                            if (p0 == R.id.iv_image) {
                            } else {
                            }
                            if (0 != 0) {
                                this.n(p2);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        MessageAdapter p0 = this.get_messageAdapter();
        List p0 = p0.getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((ChatRoomMessage) p0) != 0) {
                        this.o(((ChatRoomMessage) p0));
                    }
                }
            }
        }
    }

    protected void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        this.onLayout(p0, p1, p2, p3, p4);
        MessageAdapter p0 = this.get_messageAdapter();
        int p1 = this.getHeight();
        p0.d0(p1);
        if (this.k != 0) {
            int p1 = this.getHeight();
            if (this.k != p1) {
                this.q();
            }
        }
        int p0 = this.getHeight();
        this.k = p0;
    }

    public final void p(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            ChatRoomMessage p0 = p0.getChatRoomMessage();
        } else {
        }
        if (0 == 0) {
            return;
        }
        List v0 = this.get_tempMessages();
        v0.clear();
        List v0 = this.get_tempMessages();
        v0.add(0);
        List p0 = this.get_tempMessages();
        this.l(p0);
    }

    public final void q() {
        if (this.e == 0) {
            return;
        }
        AppCompatTextView v0 = this.get_tvBottomTip();
        c.i(v0);
        this.b = 0;
        ScrollSpeedLinearLayoutManger v1 = this.get_scrollSpeedLayoutManager();
        MessageAdapter v2 = this.get_messageAdapter();
        int v2 = v2.getItemCount();
        v1.scrollToPositionWithOffset((v2 + -1), 0);
    }

    public final void setFilterType(int p0) {
        this.a = p0;
    }

    public final void setShow(boolean p0) {
        MessageAdapter v0 = this.get_messageAdapter();
        v0.S(p0);
        if (this.e != p0) {
            if (p0 != 0) {
                this.e = p0;
                this.q();
            } else {
                this.e = p0;
            }
        }
    }

    // === Inner / Anonymous Class: MessageListView$a ===
    // Source file: SourceFile
    public final class MessageListView$a extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
        final com.kiyo.mobile.room.avroom.widget.msg.MessageListView a;

        MessageListView$a(com.kiyo.mobile.room.avroom.widget.msg.MessageListView p0) {
            this.a = p0;
            super();
        }

        public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView p0, int p1) {
            t.f(p0, "recyclerView");
            this.onScrollStateChanged(p0, p1);
            boolean p0 = MessageListView.c(this.a);
            if (p0 != 0) {
                if (p1 == 1) {
                    MessageListView.h(this.a, 0);
                    MessageAdapter p0 = MessageListView.e(this.a);
                    p0.notifyDataSetChanged();
                }
            }
            if (p1 == 0) {
                ScrollSpeedLinearLayoutManger p0 = MessageListView.f(this.a);
                int p0 = p0.findLastVisibleItemPosition();
                MessageAdapter p1 = MessageListView.e(this.a);
                int p1 = p1.getItemCount();
                if (p0 == (p1 - 1)) {
                    AppCompatTextView p0 = MessageListView.g(this.a);
                    c.i(p0);
                }
            }
        }

    }
}
