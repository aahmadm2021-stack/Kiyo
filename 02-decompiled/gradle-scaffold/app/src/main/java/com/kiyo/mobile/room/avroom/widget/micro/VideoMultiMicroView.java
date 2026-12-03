package com.kiyo.mobile.room.avroom.widget.micro;

import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import c6.a;
import com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager;
import com.arasthel.spannedgridlayoutmanager.d;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.o;
import com.tongdaxing.erban.libcommon.ext.RxUtilsKt;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RtcVolumeInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class VideoMultiMicroView extends com.kiyo.mobile.room.avroom.widget.micro.m {
    public static final com.kiyo.mobile.room.avroom.widget.micro.VideoMultiMicroView$a i;
    private androidx.recyclerview.widget.RecyclerView d;
    private final io.reactivex.disposables.a e;
    private final kotlin.f f;
    private int g;
    private c6.a h;

    static {
        VideoMultiMicroView$a v0 = new VideoMultiMicroView$a(0);
        VideoMultiMicroView.i = v0;
    }

    public VideoMultiMicroView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VideoMultiMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        a p1 = new a();
        this.e = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, VideoMultiMicroView$videoOwnerMicroViewSparseArray$2.INSTANCE);
        this.f = p1;
        this.g = 4;
        RecyclerView p1 = new RecyclerView(p0);
        SpannedGridLayoutManager p2 = new SpannedGridLayoutManager(SpannedGridLayoutManager$Orientation.VERTICAL, 12);
        VideoMultiMicroView$1$1$1 v1 = new VideoMultiMicroView$1$1$1(this);
        SpannedGridLayoutManager$b v0 = new SpannedGridLayoutManager$b(v1);
        p2.t(v0);
        p1.setLayoutManager(p2);
        int p0 = DisplayUtils.getScreenWidth(p0);
        ViewGroup$LayoutParams p2 = new ViewGroup$LayoutParams(-1, p0);
        p1.setLayoutParams(p2);
        RecyclerView$ItemAnimator p0 = p1.getItemAnimator();
        if ((p0 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        p1.setOverScrollMode(2);
        p1.setHasFixedSize(1);
        this.d = p1;
        int p0 = View.generateViewId();
        p1.setId(p0);
        this.addView(this.d);
    }

    public VideoMultiMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void d(mb.l p0, Object p1) {
        VideoMultiMicroView.n(p0, p1);
    }

    public static void e(mb.l p0, Object p1) {
        VideoMultiMicroView.m(p0, p1);
    }

    public static final com.arasthel.spannedgridlayoutmanager.d f(com.kiyo.mobile.room.avroom.widget.micro.VideoMultiMicroView p0, int p1) {
        d p0 = p0.h(p1);
        return p0;
    }

    public static final void g(com.kiyo.mobile.room.avroom.widget.micro.VideoMultiMicroView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.p(p1);
    }

    private final c6.a getMultiVideoMicroAdapter() {
        if (this.h == 0) {
            SparseArray v2 = this.getVideoOwnerMicroViewSparseArray();
            a v0 = new a(this.g, v2);
            o v1 = this.getOnMicroItemClickListener();
            v0.m(v1);
            this.h = v0;
        } else {
            if (v0 != 0) {
                o v1 = this.getOnMicroItemClickListener();
                v0.m(v1);
            }
        }
        return this.h;
    }

    // Signature: ()Landroid/util/SparseArray<Lcom/kiyo/mobile/room/avroom/widget/micro/n;>;
    private final android.util.SparseArray getVideoOwnerMicroViewSparseArray() {
        Object v0 = this.f.getValue();
        return ((SparseArray) v0);
    }

    private final androidx.recyclerview.widget.RecyclerView getViewContainer() {
        return this.d;
    }

    private final com.arasthel.spannedgridlayoutmanager.d h(int p0) {
        if (this.g != 4) {
            if (this.g != 6) {
                if (this.g != 9) {
                    d p0 = new d(6, 6);
                } else {
                    d p0 = new d(4, 4);
                    if (p0 == 0) {
                        d p0 = new d(8, 8);
                    } else {
                        d p0 = new d(4, 4);
                        d p0 = new d(6, 6);
                    }
                }
                return p0;
            }
        }
    }

    private final void i() {
        SparseArray v0 = this.getVideoOwnerMicroViewSparseArray();
        int v0 = v0.size();
        if (0 < v0) {
            SparseArray v4 = this.getVideoOwnerMicroViewSparseArray();
            Object v4 = v4.valueAt(0);
            if (((n) v4) != 0) {
            } else {
            }
            StringBuilder v6 = new StringBuilder();
            v6.append("VideoMultiMicroView clearAllMicroItemView : videoMicroItemView != null : ");
            v6.append(0);
            v6.append(" ; index : ");
            v6.append(0);
            String v5 = v6.toString();
            LogUtil.d("room_log ---> IM", v5);
            if (((n) v4) != 0) {
                ((n) v4).k();
            }
            // loop back -> :goto_a
        }
        LogUtil.d("room_log ---> IM", "VideoMultiMicroView clearAllMicroItemView");
        SparseArray v0 = this.getVideoOwnerMicroViewSparseArray();
        v0.clear();
    }

    private final void j(int p0) {
        SparseArray v0 = this.getVideoOwnerMicroViewSparseArray();
        Object v0 = v0.get(p0);
        if (((n) v0) != 0) {
            ((n) v0).k();
            SparseArray v0 = this.getVideoOwnerMicroViewSparseArray();
            v0.remove(p0);
        }
    }

    private final void k(int p0, String p1, int p2) {
        StringBuilder v0 = new StringBuilder();
        v0.append("VideoMultiMicroView refreshMicroView createVideoOwnerMicroView : micPosition : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        n v0 = new n(p0, p1, p2);
        SparseArray p1 = this.getVideoOwnerMicroViewSparseArray();
        p1.put(p0, v0);
    }

    private static final void m(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private static final void n(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void p(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                int v0 = 0.getEvent();
                if (v0 != 13) {
                    if (v0 != 41) {
                        if (v0 != 66) {
                            if (v0 != 108) {
                                if (v0 != 110) {
                                } else {
                                a p0 = this.getMultiVideoMicroAdapter();
                                if (p0 != 0) {
                                p0.g();
                                Bundle p0 = p0.getRenderBundle();
                                t.e(p0, "getRenderBundle(...)");
                                this.s(p0);
                                RoomInfo p0 = p0.getRoomInfo();
                                this.t(p0);
                                List p0 = p0.getMicPositionList();
                                if (p0 == 0) { /* -> :cond_64 */ }
                                t.c(p0);
                                boolean v0 = ((Collection) p0).isEmpty();
                                if ((v0 ^ 108) == 0) { /* -> :cond_5f */ }
                                if (p0 == 0) { /* -> :cond_64 */ }
                                this.r(p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void r(java.util.List p0) {
        RecyclerView v0 = this.getViewContainer();
        if (v0 != 0) {
            int v0 = v0.getChildCount();
        } else {
        }
        AvRoomDataManager v2 = AvRoomDataManager.get();
        IBaseCore v3 = CoreManager.getCore(IAuthCore.class);
        long v3 = ((IAuthCore) v3).getCurrentUid();
        int v2 = v2.getMicPosition(v3, v4);
        Iterator p0 = p0.iterator();
        boolean v3 = p0.hasNext();
        if (v3 != 0) {
            Object v3 = p0.next();
            AvRoomDataManager v4 = AvRoomDataManager.get();
            RoomMicInfo v5 = ((RtcVolumeInfo) v3).getRoomMicInfo();
            int v5 = v5.getPosition();
            int v4 = v4.getMicroViewPositionByMicPosition(v5);
            if (v4 > 0) {
                // loop back -> :goto_25
            }
            RecyclerView v5 = this.getViewContainer();
            if (v5 != 0) {
                View v4 = v5.getChildAt(v4);
                if (v4 != 0) {
                    View v4 = v4.findViewById(R.id.iv_micro_dynamic);
                } else {
                }
                RoomMicInfo v5 = ((RtcVolumeInfo) v3).getRoomMicInfo();
                int v5 = v5.getPosition();
                if (v2 == v5) {
                    RtcEngineManager v5 = RtcEngineManager.get();
                    boolean v5 = v5.isMute();
                    if (v5 != 0) {
                        if (0 == 0) {
                            // loop back -> :goto_25
                        }
                        0.setVisibility(8);
                        // loop back -> :goto_25
                    }
                }
                RoomMicInfo v5 = ((RtcVolumeInfo) v3).getRoomMicInfo();
                boolean v5 = v5.isMicMute();
                if (v5 != 0) {
                    if (0 != 0) {
                        Drawable v6 = 0.getDrawable();
                    }
                    if (v6 == 0) {
                    } else {
                        v6.setLevel(10000);
                    }
                    if (0 == 0) {
                        // loop back -> :goto_25
                    }
                    0.setVisibility(8);
                    // loop back -> :goto_25
                }
                int v5 = 10000.getVolume();
                if (v5 >= 25) {
                } else {
                    int v7 = 10000.getVolume();
                }
                if (0 != 0) {
                    Drawable v6 = 0.getDrawable();
                }
                if (v6 == 0) {
                } else {
                    v6.setLevel(((((v7 * 6000) * 4) / 100) + 4000));
                }
                if (0 == 0) {
                    // loop back -> :goto_25
                }
                0.setVisibility(0);
                // loop back -> :goto_25
            }
        }
    }

    private final void s(android.os.Bundle p0) {
        int v0 = p0.getInt("KEY_FRAME_TYPE", 1);
        int v2 = p0.getInt("KEY_RENDER_RESOURCE", 1);
        if (v0 != 1) {
            if (v2 == 1) {
            } else {
                long v4 = p0.getLong("KEY_UID", 0, v3);
                Long p0 = Long.valueOf(v4, v5);
                long v4 = p0.longValue();
                if (Double.compare(v4, 0) == 0) {
                } else {
                }
                if (0 == 0) {
                } else {
                }
                if (0 != 0) {
                    long v4 = 0.longValue();
                    StringBuilder p0 = new StringBuilder();
                    p0.append("targetUid : ");
                    p0.append(v4, v5);
                    String p0 = p0.toString();
                    LogUtil.d("VideoMultiMicroView", p0);
                    AvRoomDataManager p0 = AvRoomDataManager.get();
                    String v6 = String.valueOf(v4, v5);
                    RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByAccount(v6);
                    if (p0 != 0) {
                        if (p0.mRoomMicInfo != 0) {
                            if (p0.mChatRoomMember != 0) {
                                t.c(p0.mChatRoomMember);
                                String v6 = p0.mChatRoomMember.getAccount();
                                String v7 = String.valueOf(v4, v5);
                                boolean v6 = t.a(v6, v7);
                                if (v6 != 0) {
                                }
                            }
                        }
                        if (1 != 0) {
                        }
                        if (p0 != 0) {
                            StringBuilder p0 = new StringBuilder();
                            p0.append("getRoomQueueMemberInfoByAccount : ");
                            p0.append(v4, v5);
                            String p0 = p0.toString();
                            LogUtil.d("VideoMultiMicroView", p0);
                            SparseArray p0 = this.getVideoOwnerMicroViewSparseArray();
                            int v0 = p0.mRoomMicInfo.getPosition();
                            Object p0 = p0.get(v0);
                            if (((n) p0) == 0) {
                            } else {
                                ((n) p0).o(1);
                            }
                            int p0 = p0.mRoomMicInfo.getPosition();
                            this.b(p0);
                        }
                    }
                }
            }
        }
    }

    private final void t(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        if (p0 != 0) {
            if (this.g == 6) {
                int v0 = p0.getSeats();
                RecyclerView v1 = this.getViewContainer();
                if (v1 != 0) {
                    int v1 = v1.getChildCount();
                } else {
                }
                if (v0 == 1) {
                    return;
                }
            }
            RecyclerView v0 = this.getViewContainer();
            if (v0 != 0) {
                int v3 = p0.getSeats();
                int v0 = v0.getChildCount();
                if (v3 == v0) {
                } else {
                }
                if (0 != 0) {
                    return;
                }
                RtcEngineManager v0 = RtcEngineManager.get();
                int v1 = p0.getType();
                int v2 = p0.getSeats();
                v0.onMultiSeatsChanged(v1, v2);
                int p0 = p0.getSeats();
                this.l(p0);
            }
        }
    }

    private final void v(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("VideoMultiMicroView refreshVideoOwnerMicroViewSparseArray -- realMicPosition : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(p0);
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                boolean v2 = 0.mRoomMicInfo.isVideoMedia();
                this.w(0, p0, v2);
            }
        }
        if (v.a == 0) {
            LogUtil.d("room_log ---> IM", "VideoMultiMicroView refreshVideoOwnerMicroViewSparseArray -- queue invalid");
            this.j(p0);
        }
    }

    private final void w(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1, boolean p2) {
        t.c(p0.mChatRoomMember);
        String p0 = p0.mChatRoomMember.getAccount();
        SparseArray v1 = this.getVideoOwnerMicroViewSparseArray();
        Object v1 = v1.get(p1);
        if (((n) v1) != 0) {
            t.c(p0);
            boolean v3 = ((n) v1).b(p0);
            if (v3 != 0) {
                LogUtil.d("room_log ---> IM", "VideoMultiMicroView refreshVideoOwnerMicroViewSparseArray -- isVideoMedia -- isNotSameUserInfo");
                this.j(p1);
                this.k(p1, p0, (p2 ^ 1));
            } else {
                AvRoomDataManager v3 = AvRoomDataManager.get();
                boolean v3 = v3.isOwner(p0);
                if (v3 != 0) {
                    if ("VideoMultiMicroView refreshVideoOwnerMicroViewSparseArray -- isVideoMedia -- isNotSameUserInfo" != 0) {
                        boolean v5 = ((n) v1).c();
                        if (v5 != 0) {
                            ((n) v1).n(0);
                            boolean v6 = ((n) v1).c();
                            StringBuilder v7 = new StringBuilder();
                            v7.append("muteLocalVideoStream --> renderModeProcess -- isVideoMedia : ");
                            v7.append("VideoMultiMicroView refreshVideoOwnerMicroViewSparseArray -- isVideoMedia -- isNotSameUserInfo");
                            v7.append(" ; isRenderModeByAudio : ");
                            v7.append(v6);
                            v7.append(".");
                            String p2 = v7.toString();
                            LogUtil.i("room_log ---> IM", p2);
                            ((n) v1).g(0);
                            boolean v5 = ((n) v1).d();
                            if (v5 != 0) {
                                ((n) v1).n(1);
                                boolean v6 = ((n) v1).d();
                                StringBuilder v7 = new StringBuilder();
                                v7.append("muteLocalVideoStream --> renderModeProcess -- isVideoMedia : ");
                                v7.append(p2);
                                v7.append(" ; isRenderModeByVideo : ");
                                v7.append(v6);
                                v7.append(".");
                                String p2 = v7.toString();
                                LogUtil.i("room_log ---> IM", p2);
                                ((n) v1).g(1);
                            }
                        }
                        if (0 == 0) {
                            LogUtil.d("room_log ---> IM", "VideoMultiMicroView refreshVideoOwnerMicroViewSparseArray -- isVideoMedia -- microView null");
                            t.c(p0);
                            this.k(p1, p0, (p2 ^ 1));
                        }
                    }
                }
            }
        }
    }

    public void b(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("VideoMultiMicroView refreshMicroView : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        if (p0 == -2) {
            if (0 < this.g) {
                AvRoomDataManager v2 = AvRoomDataManager.get();
                int v2 = v2.getMicPositionByMicroViewPosition(0);
                this.v(v2);
                // loop back -> :goto_1d
            }
            a p0 = this.getMultiVideoMicroAdapter();
            if (p0 != 0) {
                p0.notifyItemRangeChanged(0, this.g, "all");
                this.v(p0);
                AvRoomDataManager v0 = AvRoomDataManager.get();
                int p0 = v0.getMicroViewPositionByMicPosition(p0);
                a v0 = this.getMultiVideoMicroAdapter();
                if (v0 != 0) {
                    v0.notifyItemChanged(p0, "item");
                }
            }
        }
    }

    public void c() {
        this.e.d();
        this.i();
    }

    public final void l(int p0) {
        this.g = p0;
        if (this.d == 0) {
        } else {
            a v1 = this.getMultiVideoMicroAdapter();
            this.d.setAdapter(v1);
        }
        this.i();
        if (0 < p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("VideoMultiMicroView initSeatsCount -- index : ");
            v1.append(0);
            String v1 = v1.toString();
            LogUtil.d("room_log ---> IM", v1);
            AvRoomDataManager v1 = AvRoomDataManager.get();
            int v1 = v1.getMicPositionByMicroViewPosition(0);
            this.v(v1);
            // loop back -> :goto_12
        }
        a v0 = this.getMultiVideoMicroAdapter();
        if (v0 != 0) {
            v0.f(p0);
        }
    }

    public final void o() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
            if (v0.mRoomMicInfo != 0) {
                if (v0.mChatRoomMember != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    SparseArray v1 = this.getVideoOwnerMicroViewSparseArray();
                    int v0 = 0.mRoomMicInfo.getPosition();
                    Object v0 = v1.get(v0);
                    if (((n) v0) != 0) {
                        ((n) v0).h();
                    }
                }
            }
        }
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getAgoraChatRoomEventProcessor();
        VideoMultiMicroView$onAttachedToWindow$1 v1 = new VideoMultiMicroView$onAttachedToWindow$1(this);
        u v2 = new u(v1);
        b v0 = v0.m(v2);
        t.e(v0, "subscribe(...)");
        RxUtilsKt.e(v0, this.e);
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        VideoMultiMicroView$onAttachedToWindow$2 v2 = new VideoMultiMicroView$onAttachedToWindow$2(this);
        v v3 = new v(v2);
        b v0 = v0.m(v3);
        t.e(v0, "subscribe(...)");
        RxUtilsKt.e(v0, this.e);
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        this.c();
        this.onDetachedFromWindow();
    }

    public final void q() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
            if (v0.mRoomMicInfo != 0) {
                if (v0.mChatRoomMember != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    SparseArray v1 = this.getVideoOwnerMicroViewSparseArray();
                    int v0 = 0.mRoomMicInfo.getPosition();
                    Object v0 = v1.get(v0);
                    if (((n) v0) != 0) {
                        ((n) v0).i();
                    }
                }
            }
        }
    }

    public final void u() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
            if (v0.mRoomMicInfo != 0) {
                if (v0.mChatRoomMember != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    int v0 = 0.mRoomMicInfo.getPosition();
                    this.b(v0);
                }
            }
        }
    }

    public final void x() {
        RtcEngineManager v0 = RtcEngineManager.get();
        v0.switchCameraFacing();
    }

    // === Inner / Anonymous Class: VideoMultiMicroView$a ===
    // Source file: SourceFile
    public final class VideoMultiMicroView$a {
        private VideoMultiMicroView$a() {
            super();
        }

        public VideoMultiMicroView$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
