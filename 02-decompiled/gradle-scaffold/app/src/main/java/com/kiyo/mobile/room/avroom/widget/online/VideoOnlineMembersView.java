package com.kiyo.mobile.room.avroom.widget.online;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.room.avroom.adapter.set.AudioOnlineMemberAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.databinding.LayoutWidgetOnlineMemberBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class VideoOnlineMembersView extends android.widget.RelativeLayout implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView$b g;
    static final kotlin.reflect.j[] h;
    private final com.tongdaxing.erban.databinding.LayoutWidgetOnlineMemberBinding a;
    private final kotlin.f b;
    private boolean c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private com.kiyo.mobile.room.avroom.adapter.set.AudioOnlineMemberAdapter e;
    private io.reactivex.disposables.b f;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(VideoOnlineMembersView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/online/VideoOnlineMembersViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        VideoOnlineMembersView.h = new j[][1];
        VideoOnlineMembersView$b v0 = new VideoOnlineMembersView$b(0);
        VideoOnlineMembersView.g = v0;
    }

    public VideoOnlineMembersView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VideoOnlineMembersView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetOnlineMemberBinding p1 = LayoutWidgetOnlineMemberBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.a = p1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, VideoOnlineMembersView$_onlineList$2.INSTANCE);
        this.b = v0;
        n v0 = new n();
        this.d = v0;
        AudioOnlineMemberAdapter v0 = new AudioOnlineMemberAdapter();
        v0.setOnItemClickListener(this);
        this.e = v0;
        b v1 = new b(this);
        p1.tvRoomNum.setOnClickListener(v1);
        VideoOnlineMembersView$3$1 v0 = new VideoOnlineMembersView$3$1(p0);
        p1.rvOnlineCount.setLayoutManager(v0);
        RecyclerView$ItemAnimator p0 = p1.rvOnlineCount.getItemAnimator();
        if ((p0 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        VideoOnlineMembersView$a p0 = new VideoOnlineMembersView$a(this);
        p1.rvOnlineCount.addOnScrollListener(p0);
        p1.rvOnlineCount.setAdapter(this.e);
        p1.rvOnlineCount.setHasFixedSize(1);
    }

    public VideoOnlineMembersView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void a(mb.l p0, Object p1) {
        VideoOnlineMembersView.i(p0, p1);
    }

    public static void b(com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView p0, android.view.View p1) {
        VideoOnlineMembersView.c(p0, p1);
    }

    private static final void c(com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView p0, android.view.View p1) {
        t.f(p0, "this$0");
        c p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.n0(0);
        }
    }

    public static final void d(com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.j(p1);
    }

    public static final void e(com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView p0, boolean p1) {
        p0.c = p1;
    }

    private final com.kiyo.mobile.room.avroom.widget.online.c get_delegate() {
        Object v0 = this.d.a(this, VideoOnlineMembersView.h[0]);
        return ((c) v0);
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;>;
    private final java.util.List get_onlineList() {
        Object v0 = this.b.getValue();
        return ((List) v0);
    }

    private static final void i(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void j(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 == 0) {
            return;
        }
        int v0 = p0.getEvent();
        if (v0 != 34) {
            if (v0 != 35) {
                if (v0 != 115) {
                } else {
                    ChatRoomMessage p0 = p0.getChatRoomMessage();
                    this.setupOnlineMembers(p0);
                }
            }
        }
    }

    private final void k() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        List v0 = v0.getOnlineMemberList();
        if (((Collection) v0) != 0) {
            boolean v1 = ((Collection) v0).isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            int v1 = v0.size();
            if (v1 > 3) {
                List v0 = v0.subList(0, 3);
            }
            int v1 = v0.size();
            List v4 = this.get_onlineList();
            int v4 = v4.size();
            if (v1 != v4) {
            } else {
                List v1 = this.get_onlineList();
                int v1 = v1.size();
                if (0 < v1) {
                    List v5 = this.get_onlineList();
                    Object v5 = v5.get(0);
                    String v5 = ((IMChatRoomMember) v5).toString();
                    Object v6 = v0.get(0);
                    String v6 = ((IMChatRoomMember) v6).toString();
                    boolean v5 = v5.equals(v6);
                    if (v5 == 0) {
                    }
                    // loop back -> :goto_3f
                }
            }
            if (0 == 0) {
                List v1 = this.get_onlineList();
                v1.clear();
                List v1 = this.get_onlineList();
                v1.addAll(((Collection) v0));
                if (this.e != 0) {
                    List v1 = this.get_onlineList();
                    this.e.setNewData(v1);
                }
            }
        }
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.online.c p0) {
        this.d.b(this, VideoOnlineMembersView.h[0], p0);
    }

    private final void setupOnlineMembers(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0) {
        if (p0 != 0) {
            IMChatRoomMember p0 = p0.getImChatRoomMember();
            if (p0 == 0) {
            } else {
                int p0 = p0.getOnlineNum();
                String p0 = String.valueOf(p0);
                this.a.tvRoomNum.setText(p0);
                this.k();
            }
        }
    }

    public final void f(com.kiyo.mobile.room.avroom.widget.online.c p0) {
        this.set_delegate(p0);
    }

    public final void g(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        int p0 = p0.getOnlineNum();
        String p0 = String.valueOf(p0);
        this.a.tvRoomNum.setText(p0);
        this.k();
    }

    public final boolean h() {
        return this.c;
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        VideoOnlineMembersView$onAttachedToWindow$1 v1 = new VideoOnlineMembersView$onAttachedToWindow$1(this);
        a v2 = new a(v1);
        b v0 = v0.m(v2);
        this.f = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        this.a.rvOnlineCount.clearOnScrollListeners();
        if (this.e != 0) {
            this.e.setOnItemClickListener(0);
            List v0 = this.e.getData();
            v0.clear();
        }
        if (this.f != 0) {
            boolean v2 = this.f.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.f = 0;
        this.onDetachedFromWindow();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        if (this.e != 0) {
            List p0 = this.e.getData();
            if (p0 != 0) {
                if (p2 >= 0) {
                    int p1 = p0.size();
                    if (p2 < p1) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        c p1 = this.get_delegate();
                        if (p1 != 0) {
                            Object p0 = 0.get(p2);
                            p1.n0(((IMChatRoomMember) p0));
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: VideoOnlineMembersView$3$1 ===
    // Source file: SourceFile
    public final class VideoOnlineMembersView$3$1 extends com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager {
        VideoOnlineMembersView$3$1(android.content.Context p0) {
            super(p0, 0, 0);
        }

        public boolean canScrollVertically() {
            return 0;
        }

    }

    // === Inner / Anonymous Class: VideoOnlineMembersView$a ===
    // Source file: SourceFile
    public final class VideoOnlineMembersView$a extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
        final com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView a;

        VideoOnlineMembersView$a(com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView p0) {
            this.a = p0;
            super();
        }

        public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView p0, int p1) {
            t.f(p0, "recyclerView");
            if (p1 != 0) {
            } else {
            }
            VideoOnlineMembersView.e(this.a, 0);
        }

    }

    // === Inner / Anonymous Class: VideoOnlineMembersView$b ===
    // Source file: SourceFile
    public final class VideoOnlineMembersView$b {
        private VideoOnlineMembersView$b() {
            super();
        }

        public VideoOnlineMembersView$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
