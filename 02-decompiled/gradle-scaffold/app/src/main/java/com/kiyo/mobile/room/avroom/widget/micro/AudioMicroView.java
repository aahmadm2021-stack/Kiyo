package com.kiyo.mobile.room.avroom.widget.micro;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import c7.a;
import com.blankj.utilcode.util.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.MicroWaveView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.adapter.set.AudioOnlineMemberAdapter;
import com.kiyo.mobile.room.avroom.holder.a;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.tongdaxing.erban.databinding.LayoutWidgetMultiAudioMicroBinding;
import com.tongdaxing.erban.libcommon.ext.RxUtilsKt;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.im.RoomMatchAttachment;
import com.tongdaxing.xchat_core.bean.room.HourCharmRankInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RtcVolumeInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_core.room.face.FaceReceiveInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import mb.l;
import wa.e;
import wa.s;
import wa.t;
import y5.a;

// Source file: SourceFile
public final class AudioMicroView extends com.kiyo.mobile.room.avroom.widget.micro.m implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    static final kotlin.reflect.j[] j;
    private io.reactivex.disposables.a d;
    private final com.tongdaxing.erban.libcommon.ext.n e;
    private y5.a f;
    private com.kiyo.mobile.room.avroom.adapter.set.AudioOnlineMemberAdapter g;
    private final kotlin.f h;
    private final com.tongdaxing.erban.databinding.LayoutWidgetMultiAudioMicroBinding i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(AudioMicroView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/micro/AudioMicroViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        AudioMicroView.j = new j[][1];
    }

    public AudioMicroView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public AudioMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        a p1 = new a();
        this.d = p1;
        n p1 = new n();
        this.e = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, AudioMicroView$_onlineList$2.INSTANCE);
        this.h = p1;
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetMultiAudioMicroBinding p0 = LayoutWidgetMultiAudioMicroBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.i = p0;
        RecyclerView$ItemAnimator v0 = p0.rvMicroContent.getItemAnimator();
        if ((v0 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        a v0 = this.getAudioMicroViewAdapter();
        p0.rvMicroContent.setAdapter(v0);
        p0.rvMicroContent.setOverScrollMode(2);
        p0.rvMicroContent.setHasFixedSize(1);
        RecyclerView$ItemAnimator v3 = p0.rvOnline.getItemAnimator();
        if ((v3 instanceof DefaultItemAnimator) != 0) {
        }
        if (((DefaultItemAnimator) v3) == 0) {
        } else {
            ((DefaultItemAnimator) v3).setSupportsChangeAnimations(0);
        }
        AudioOnlineMemberAdapter v1 = this.getAudioOnlineMemberAdapter();
        p0.rvOnline.setAdapter(v1);
        p0.rvOnline.setOverScrollMode(2);
        p0.rvOnline.setHasFixedSize(1);
        p0.tvRoomTitle.setSelected(1);
        a p2 = new a(this);
        p0.ivOperate.setOnClickListener(p2);
        c p2 = new c(this);
        p0.ivRoomNotice.setOnClickListener(p2);
        d p2 = new d(this);
        p0.ivRoomShare.setOnClickListener(p2);
        e p2 = new e(this);
        p0.tvContributeNum.setOnClickListener(p2);
        f p2 = new f(this);
        p0.tvHour.setOnClickListener(p2);
        g p2 = new g(this);
        p0.tvOnlineCount.setOnClickListener(p2);
        AudioMicroView$9 p2 = new AudioMicroView$9(this);
        c.l(p0.ivAvatar, p2);
        AudioMicroView$10 p2 = new AudioMicroView$10(this);
        c.l(p0.tvRoomTitle, p2);
        AudioMicroView$11 p2 = new AudioMicroView$11(this);
        c.l(p0.tvInfoContent, p2);
        AudioMicroView$12 p2 = new AudioMicroView$12(this);
        c.l(p0.ivAnchorMissionLv, p2);
        h p1 = new h(p0.ivFollow, this);
        p0.ivFollow.setOnClickListener(p1);
    }

    public AudioMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void A() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 == 0) {
            c.d(this.i.ivFollow);
            return;
        }
        IBaseCore v1 = CoreManager.getCore(IRoomAttentionCore.class);
        if (((IRoomAttentionCore) v1) != 0) {
            long v2 = this.i.ivFollow.getRoomId();
            ((IRoomAttentionCore) v1).roomAttention(v2, v3);
        }
    }

    private final void B(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.e(this.i.rvMicroContent, "rvMicroContent");
        AudioMicroView$a v1 = new AudioMicroView$a(this);
        this.i.rvMicroContent.postDelayed(v1, 300, v3);
        a v0 = this.getAudioMicroViewAdapter();
        if (v0 != 0) {
            int v1 = p0.getSeats();
            v0.e(v1);
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        if (v0 != 0) {
            c.i(this.i.ivFollow);
        } else {
            IBaseCore v0 = CoreManager.getCore(IRoomAttentionCore.class);
            if (((IRoomAttentionCore) v0) != 0) {
                long v1 = p0.getRoomId();
                ((IRoomAttentionCore) v0).checkAttention(v1, 300);
            }
        }
        this.C(p0);
    }

    private final void C(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        int p0 = p0.getOnlineNum();
        String p0 = String.valueOf(p0);
        this.i.tvOnlineCount.setText(p0);
        this.K();
    }

    private static final void D(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1, android.view.View p2) {
        t.f(p0, "$this_with");
        t.f(p1, "this$0");
        c.c(p0);
        p1.A();
    }

    private static final void E(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private static final void F(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void G(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 0) {
            } else {
            }
            if (0 == 0) {
            } else {
            }
            if (0 != 0) {
                int v0 = 0.getEvent();
                if (v0 != 10) {
                    if (v0 != 13) {
                        if (v0 != 65) {
                            if (v0 != 115) {
                                if (v0 != 121) {
                                if (v0 != 123) {
                                if (v0 == 34) { /* -> :cond_38 */ }
                                if (v0 == 35) { /* -> :cond_38 */ }
                                ChatRoomMessage p0 = 0.getChatRoomMessage();
                                this.J(p0);
                                } else {
                                RoomInfo p0 = p0.getRoomInfo();
                                t.e(p0, "getRoomInfo(...)");
                                this.V(p0);
                                if (this.f == 0) { /* -> :cond_a4 */ }
                                this.f.f();
                                RoomInfo p0 = this.f.getRoomInfo();
                                t.e(p0, "getRoomInfo(...)");
                                this.setupHourRankValue(p0);
                                this.K();
                                String p0 = p0.getReceiveSumStr();
                                this.setupContributeValue(p0);
                                List p0 = p0.getMicPositionList();
                                t.e(p0, "getMicPositionList(...)");
                                this.I(p0);
                                RoomInfo v0 = p0.getRoomInfo();
                                String v0 = v0.getReceiveSumStr();
                                this.setupContributeValue(v0);
                                RoomInfo v0 = p0.getRoomInfo();
                                String v0 = v0.getRoomLvSmallIcon();
                                this.setUpRoomLevel(v0);
                                RoomInfo v0 = p0.getRoomInfo();
                                t.e(v0, "getRoomInfo(...)");
                                this.setupHourRankValue(v0);
                                this.S();
                                RoomInfo p0 = p0.getRoomInfo();
                                String p0 = p0.getAnchorMissionLvInRoomIcon();
                                this.setUpAnchorMissionLevel(p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void I(java.util.List p0) {
        int v0 = this.i.rvMicroContent.getChildCount();
        AvRoomDataManager v1 = AvRoomDataManager.get();
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        int v1 = v1.getMicPosition(v2, v3);
        Iterator p0 = p0.iterator();
        boolean v2 = p0.hasNext();
        if (v2 != 0) {
            Object v2 = p0.next();
            RoomMicInfo v3 = ((RtcVolumeInfo) v2).getRoomMicInfo();
            int v3 = v3.getPosition();
            if (v3 == -1) {
            } else {
                if (this.i.waveView >= v0) {
                    // loop back -> :goto_20
                }
                View v3 = this.i.rvMicroContent.getChildAt(this.i.waveView);
                View v3 = v3.findViewById(R.id.wave_view);
            }
            RoomMicInfo v4 = ((RtcVolumeInfo) v2).getRoomMicInfo();
            int v4 = v4.getPosition();
            if (v1 == v4) {
                RtcEngineManager v4 = RtcEngineManager.get();
                boolean v4 = v4.isMute();
                if (v4 != 0) {
                    if (((MicroWaveView) v3) == 0) { /* -> :cond_20 */ }
                    ((MicroWaveView) v3).b();
                    // loop back -> :goto_20
                }
            }
            RoomMicInfo v4 = ((RtcVolumeInfo) v2).getRoomMicInfo();
            boolean v4 = v4.isMicMute();
            if (v4 == 0) {
                int v2 = ((RtcVolumeInfo) v2).getVolume();
                if (v2 <= 0) {
                } else {
                    if (((MicroWaveView) v3) == 0) { /* -> :cond_20 */ }
                    ((MicroWaveView) v3).a();
                    // loop back -> :goto_20
                }
            }
            if (((MicroWaveView) v3) == 0) { /* -> :cond_20 */ }
            ((MicroWaveView) v3).b();
            // loop back -> :goto_20
        }
    }

    private final void J(com.tongdaxing.xchat_core.bean.ChatRoomMessage p0) {
        if (p0 != 0) {
            IMChatRoomMember p0 = p0.getImChatRoomMember();
            if (p0 == 0) {
            } else {
                int p0 = p0.getOnlineNum();
                String p0 = String.valueOf(p0);
                this.i.tvOnlineCount.setText(p0);
                this.K();
            }
        }
    }

    private final void K() {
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
                AudioOnlineMemberAdapter v0 = this.getAudioOnlineMemberAdapter();
                if (v0 != 0) {
                    List v1 = this.get_onlineList();
                    v0.setNewData(v1);
                }
            }
        }
    }

    private final void L(java.util.List p0) {
        j v0 = new j(p0, this);
        s v1 = s.b(v0);
        t.e(v1, "create(...)");
        l v3 = RxUtilsKt.f();
        b p0 = RxUtilsKt.h(v1, AudioMicroView$parseReceiveFace$2.INSTANCE, v3, 0, 0, 12, 0);
        RxUtilsKt.e(p0, this.d);
    }

    private static final void M(java.util.List p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1, wa.t p2) {
        t.f(p0, "$faces");
        t.f(p1, "this$0");
        t.f(p2, "it");
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            AvRoomDataManager v1 = AvRoomDataManager.get();
            long v2 = ((FaceReceiveInfo) v0).getUid();
            int v1 = v1.getMicPosition(v2, v3);
            if (v1 < -1) {
                // loop back -> :goto_13
            }
            if (v1 == -1) {
            } else {
                View v1 = p1.i.rvMicroContent.getChildAt(p1.i.ivFaceFrame);
                View v1 = v1.findViewById(R.id.iv_face_frame);
            }
            if (((AppCompatImageView) v1) == 0) {
                // loop back -> :goto_13
            }
            Context v2 = p1.getContext();
            int v3 = ((AppCompatImageView) v1).getWidth();
            int v4 = ((AppCompatImageView) v1).getHeight();
            AnimationDrawable v0 = a.a(((FaceReceiveInfo) v0), v2, v3, v4);
            if (v0 == 0) {
                // loop back -> :goto_13
            }
            v0.setOneShot(1);
            Pair v2 = new Pair(((AppCompatImageView) v1), v0);
            p2.onSuccess(v2);
            // loop back -> :goto_13
        }
    }

    private final void N(com.tongdaxing.xchat_core.bean.im.RoomMatchAttachment p0) {
        i v0 = new i(p0, this);
        s v1 = s.b(v0);
        t.e(v1, "create(...)");
        l v3 = RxUtilsKt.f();
        b p0 = RxUtilsKt.h(v1, AudioMicroView$parseReceiveMatchFace$2.INSTANCE, v3, 0, 0, 12, 0);
        RxUtilsKt.e(p0, this.d);
    }

    private static final void O(com.tongdaxing.xchat_core.bean.im.RoomMatchAttachment p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1, wa.t p2) {
        t.f(p0, "$faceAttachment");
        t.f(p1, "this$0");
        t.f(p2, "it");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        long v1 = p0.getUid();
        int v0 = v0.getMicPosition(v1, v2);
        if (v0 >= -1) {
            if (v0 == -1) {
            } else {
                View v0 = p1.i.rvMicroContent.getChildAt(p1.i.ivFaceFrame);
                View v0 = v0.findViewById(R.id.iv_face_frame);
            }
            if (((AppCompatImageView) v0) != 0) {
                int[] v1 = p0.getNumArr();
                Context v2 = p1.getContext();
                int v3 = ((AppCompatImageView) v0).getWidth();
                int v4 = ((AppCompatImageView) v0).getHeight();
                boolean v5 = p0.isShowd();
                boolean p0 = p0.isShowd();
                if (p0 != 0) {
                } else {
                }
                AnimationDrawable p0 = a.b(v1, v2, v3, v4, v5, 1000);
                if (p0 != 0) {
                    p0.setOneShot(1);
                    Pair p1 = new Pair(((AppCompatImageView) v0), p0);
                    p2.onSuccess(p1);
                }
            }
        }
    }

    private final void Q(String p0, long p1, String p2, String p3, String p4, int p5, int p6, boolean p7, Integer p8, java.util.List p9) {
        this.i.ivAvatar.k(p0, p5, p4, p7, p10);
        Long v2 = Long.valueOf(p1, p2);
        this.i.tvRoomUid.h(v2, p8, p9);
        if (p3 != 0) {
            int v2 = p3.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                String v2 = b0.b(R.string.app_name);
            } else {
            }
            this.i.tvRoomTitle.setText(p3);
            this.i.waveView.setVipGradle(p6);
        }
    }

    private final void R() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
        } else {
        }
        if (0 == 0) {
            c.n(this.i.ivOnlineState);
        } else {
            c.i(this.i.ivOnlineState);
        }
    }

    private final void S() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            String v0 = v0.getRoomPwd();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                } else {
                    t.e(this.i.tvRoomTitle, "tvRoomTitle");
                    Context v1 = this.getContext();
                    Drawable v1 = a.getDrawable(v1, R.mipmap.ic_audio_room_lock);
                    c.g(this.i.tvRoomTitle, v1);
                } else {
                    t.e(this.i.tvRoomTitle, v1);
                    c.b(this.i.tvRoomTitle);
                }
            }
        }
    }

    private final void T() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        long v0 = v0.getRoomUid();
        IBaseCore v3 = CoreManager.getCore(IUserCore.class);
        UserInfo v3 = ((IUserCore) v3).getCacheUserInfoByUid(v0, v1);
        if (v3 == 0) {
            IBaseCore v2 = CoreManager.getCore(IUserCore.class);
            ((IUserCore) v2).requestUserInfo(v0, v1);
        } else {
            String v4 = v3.getAvatar();
            long v5 = v3.getErbanNo();
            String v7 = v3.getNick();
            String v8 = v3.getHeadwearVggUrl();
            String v9 = v3.getHeadwearUrl();
            VipDetailInfo v0 = v3.getVip();
            if (v0 != 0) {
                int v0 = v0.getVipGrade();
            } else {
            }
            int v11 = v3.getGender();
            boolean v12 = v3.isHasPrettyErbanNo();
            int v0 = v3.getNoLevel();
            Integer v13 = Integer.valueOf(v0);
            List v14 = v3.getHeadwearCustomize();
            this.Q(v4, v5, v6, v7, v8, v9, 0, v11, v12, v13, v14);
        }
    }

    private final void U() {
        LogUtil.d("AudioMicroViewDelegate", "setOnClickListener");
        o v0 = this.get_onMicroItemClickListener();
        if (v0 != 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            RoomQueueInfo v1 = v1.getRoomQueueMemberInfoByMicPosition(-1);
            if (v1 != 0) {
                IMChatRoomMember v1 = v1.getChatRoomMember();
            } else {
            }
            v0.a0(-1, 0);
        }
    }

    private final void V(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        a v0 = this.getAudioMicroViewAdapter();
        if (v0 != 0) {
            int p0 = p0.getSeats();
            v0.e(p0);
        }
        t.e(this.i.rvMicroContent, "rvMicroContent");
        AudioMicroView$b v0 = new AudioMicroView$b(this);
        this.i.rvMicroContent.postDelayed(v0, 300, v2);
    }

    private final void W() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
        } else {
        }
        if (v0 != 0) {
        }
        if (v0.mRoomMicInfo != 0) {
            if (0 == 0) {
            } else {
                String v4 = 0.getAvatar();
                long v5 = 0.getErbanNo();
                String v7 = 0.getNick();
                String v8 = 0.getHeadwearVggUrl();
                String v9 = 0.getHeadwearUrl();
                VipDetailInfo v0 = 0.getVip();
                if (v0 != 0) {
                    int v0 = v0.getVipGrade();
                } else {
                }
                int v11 = 0.getGender();
                boolean v12 = 0.isHasPrettyErbanNo();
                int v0 = 0.getNoLevel();
                Integer v13 = Integer.valueOf(v0);
                List v14 = 0.getHeadwearCustomize();
                this.Q(v4, v5, v6, v7, v8, v9, 0, v11, v12, v13, v14);
            } else {
                this.T();
            }
            this.R();
            this.S();
        }
    }

    public static void d(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        AudioMicroView.p(p0, p1);
    }

    public static void e(mb.l p0, Object p1) {
        AudioMicroView.F(p0, p1);
    }

    public static void f(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        AudioMicroView.t(p0, p1);
    }

    public static void g(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1, android.view.View p2) {
        AudioMicroView.D(p0, p1, p2);
    }

    private final y5.a getAudioMicroViewAdapter() {
        if (this.f == 0) {
            a v0 = new a();
            v0.setHasStableIds(1);
            this.f = v0;
        }
        if (this.f != 0) {
            o v1 = this.get_onMicroItemClickListener();
            this.f.j(v1);
        }
        return this.f;
    }

    private final com.kiyo.mobile.room.avroom.adapter.set.AudioOnlineMemberAdapter getAudioOnlineMemberAdapter() {
        if (this.g == 0) {
            AudioOnlineMemberAdapter v0 = new AudioOnlineMemberAdapter();
            v0.setOnItemClickListener(this);
            this.g = v0;
        }
        return this.g;
    }

    private final com.kiyo.mobile.room.avroom.widget.micro.l get_delegate() {
        Object v0 = this.e.a(this, AudioMicroView.j[0]);
        return ((l) v0);
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;>;
    private final java.util.List get_onlineList() {
        Object v0 = this.h.getValue();
        return ((List) v0);
    }

    public static void h(mb.l p0, Object p1) {
        AudioMicroView.E(p0, p1);
    }

    public static void i(com.tongdaxing.xchat_core.bean.im.RoomMatchAttachment p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1, wa.t p2) {
        AudioMicroView.O(p0, p1, p2);
    }

    public static void j(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        AudioMicroView.o(p0, p1);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        AudioMicroView.s(p0, p1);
    }

    public static void l(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        AudioMicroView.q(p0, p1);
    }

    public static void m(java.util.List p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1, wa.t p2) {
        AudioMicroView.M(p0, p1, p2);
    }

    public static void n(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        AudioMicroView.r(p0, p1);
    }

    private static final void o(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        l p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.s1();
        }
    }

    private static final void p(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        l p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.z();
        }
    }

    private static final void q(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        l p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.v3();
        }
    }

    private static final void r(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        l p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.M2();
        }
    }

    private static final void s(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        l p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.E2();
        }
    }

    private final void setUpAnchorMissionLevel(String p0) {
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                c.n(this.i.ivAnchorMissionLv);
                Object p0 = h.n(this.i.ivAnchorMissionLv, 0);
                if (p0 == 0) {
                    c.i(this.i.ivAnchorMissionLv);
                }
            }
        }
    }

    private final void setUpRoomLevel(String p0) {
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                c.n(this.i.ivRoomLevel);
                Object p0 = h.n(this.i.ivRoomLevel, 0);
                if (p0 == 0) {
                    c.i(this.i.ivRoomLevel);
                }
            }
        }
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.micro.l p0) {
        this.e.b(this, AudioMicroView.j[0], p0);
    }

    private final void setupContributeValue(String p0) {
        if (p0 != 0) {
            int v1 = p0.length();
            if (v1 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
            }
            this.i.tvContributeNum.setText("0.0");
        }
    }

    private final void setupHourRankValue(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        HourCharmRankInfo p0 = p0.getHourCharmRank();
        if (p0 != 0) {
            int p0 = p0.getRank();
        } else {
        }
        if (0 <= 50) {
            if (0 < 0) {
            } else {
                if (0 > 1) {
                    String p0 = String.valueOf(0);
                    this.i.tvHour.setText(p0);
                } else {
                    this.i.tvHour.setText("1");
                    this.i.tvHour.setText("50+");
                }
            }
        }
    }

    private static final void t(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        l p0 = p0.get_delegate();
        if (p0 != 0) {
            l$a.a(p0, 0, 1, 0);
        }
    }

    public static final void u(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0) {
        p0.z();
    }

    public static final com.kiyo.mobile.room.avroom.widget.micro.l v(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0) {
        l p0 = p0.get_delegate();
        return p0;
    }

    public static final void w(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.G(p1);
    }

    public static final void x(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0) {
        p0.U();
    }

    private final void z() {
        int v1 = this.i.rvMicroContent.getChildCount();
        SparseArray v0 = new SparseArray((v1 + 1));
        this.i.ivAvatar.getLocationInWindow(new int[][2]);
        Point v4 = new Point(new int[][2][0], new int[][2][1]);
        v0.put(-1, v4);
        int v3 = this.i.rvMicroContent.getChildCount();
        if (0 < v3) {
            View v6 = this.i.rvMicroContent.getChildAt(0);
            View v6 = v6.findViewById(R.id.avatar);
            ((AppCompatImageView) v6).getLocationInWindow(new int[][2]);
            Point v6 = new Point(new int[][2][0], new int[][2][1]);
            v0.put(0, v6);
            // loop back -> :goto_30
        }
        AvRoomDataManager v1 = AvRoomDataManager.get();
        v1.setMicPoint(v0);
    }

    public void H(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.W();
        this.B(p0);
        this.setupHourRankValue(p0);
        String v0 = p0.getReceiveSumStr();
        this.setupContributeValue(v0);
        String v0 = p0.getRoomLvSmallIcon();
        this.setUpRoomLevel(v0);
        String p0 = p0.getAnchorMissionLvInRoomIcon();
        this.setUpAnchorMissionLevel(p0);
    }

    public void b(int p0) {
        a v0 = this.getAudioMicroViewAdapter();
        if (v0 != 0) {
            if (p0 == -2) {
                this.W();
                int p0 = v0.getItemCount();
                v0.notifyItemRangeChanged(0, p0, "all");
            } else {
                if (p0 == -1) {
                    this.W();
                } else {
                    v0.notifyItemChanged(p0, "item");
                }
            }
        }
    }

    public void c() {
        int v0 = this.i.rvMicroContent.getChildCount();
        if (0 < v0) {
            View v3 = this.i.rvMicroContent.getChildAt(0);
            RecyclerView$ViewHolder v3 = this.i.rvMicroContent.getChildViewHolder(v3);
            if ((v3 instanceof a) != 0) {
            }
            if (((a) v3) != 0) {
                ((a) v3).d();
            }
            // loop back -> :goto_9
        }
        this.i.rvMicroContent.removeAllViews();
        if (this.g == 0) {
        } else {
            this.g.setOnItemClickListener(((a) v3));
        }
        if (this.g != 0) {
            List v0 = this.g.getData();
            if (v0 != 0) {
                v0.clear();
            }
        }
        this.g = ((a) v3);
        this.i.rvOnline.removeAllViews();
        List v0 = this.get_onlineList();
        v0.clear();
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        AudioMicroView$onAttachedToWindow$1 v1 = new AudioMicroView$onAttachedToWindow$1(this);
        k v2 = new k(v1);
        b v0 = v0.m(v2);
        t.e(v0, "subscribe(...)");
        RxUtilsKt.e(v0, this.d);
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getAgoraChatRoomEventProcessor();
        AudioMicroView$onAttachedToWindow$2 v2 = new AudioMicroView$onAttachedToWindow$2(this);
        b v3 = new b(v2);
        b v0 = v0.m(v3);
        t.e(v0, "subscribe(...)");
        RxUtilsKt.e(v0, this.d);
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoom(boolean p0) {
        c.d(this.i.ivFollow);
        if (p0 != 0) {
            c.i(this.i.ivFollow);
        } else {
            c.n(this.i.ivFollow);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoomFaith(String p0) {
        t.f(p0, "error");
        c.d(this.i.ivFollow);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraise(String p0, boolean p1) {
        AvRoomDataManager p1 = AvRoomDataManager.get();
        boolean p0 = p1.isRoomOwner(p0);
        if (p0 != 0) {
            c.n(this.i.ivFollow);
        }
    }

    protected void onDetachedFromWindow() {
        this.d.d();
        CoreManager.removeClient(this);
        this.c();
        this.onDetachedFromWindow();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        AudioOnlineMemberAdapter p0 = this.getAudioOnlineMemberAdapter();
        if (p0 != 0) {
            List p0 = p0.getData();
            if (p0 != 0) {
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
                            if (((IMChatRoomMember) p0) != 0) {
                                l p1 = this.get_delegate();
                                if (p1 != 0) {
                                p1.Y1(((IMChatRoomMember) p0));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraise(String p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean p0 = v0.isRoomOwner(p0);
        if (p0 != 0) {
            c.i(this.i.ivFollow);
        }
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/room/face/FaceReceiveInfo;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/face/IFaceCoreClient;")
    public final void onReceiveFace(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                LogUtil.i("AudioMicroViews", "onReceiveFace, faceReceiveInfos is null or empty.");
                return;
            }
            this.L("AudioMicroViews");
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/face/IFaceCoreClient;")
    public final void onReceiveMatchFace(com.tongdaxing.xchat_core.bean.im.RoomMatchAttachment p0) {
        if (p0 == 0) {
            LogUtil.i("AudioMicroViews", "onReceiveMatchFace, faceAttachment is null.");
            return;
        }
        this.N("AudioMicroViews");
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfo(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            return;
        }
        long v0 = p0.getUid();
        AvRoomDataManager v2 = AvRoomDataManager.get();
        long v2 = v2.getRoomUid();
        if (Double.compare(v0, v2) == 0) {
            this.R();
            String v2 = p0.getAvatar();
            long v3 = p0.getErbanNo();
            String v5 = p0.getNick();
            String v6 = p0.getHeadwearVggUrl();
            String v7 = p0.getHeadwearUrl();
            VipDetailInfo v0 = p0.getVip();
            if (v0 != 0) {
                int v0 = v0.getVipGrade();
            } else {
            }
            int v9 = p0.getGender();
            boolean v10 = p0.isHasPrettyErbanNo();
            int v0 = p0.getNoLevel();
            Integer v11 = Integer.valueOf(v0);
            List v12 = p0.getHeadwearCustomize();
            this.Q(v2, v3, v4, v5, v6, v7, 0, v9, v10, v11, v12);
        }
    }

    public final void y(com.kiyo.mobile.room.avroom.widget.micro.l p0) {
        this.set_delegate(p0);
    }

    // === Inner / Anonymous Class: AudioMicroView$a ===
    // Source file: SourceFile
    public final class AudioMicroView$a implements Runnable {
        final com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView a;

        public AudioMicroView$a(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            AudioMicroView.u(this.a);
        }

    }

    // === Inner / Anonymous Class: AudioMicroView$b ===
    // Source file: SourceFile
    public final class AudioMicroView$b implements Runnable {
        final com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView a;

        public AudioMicroView$b(com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            AudioMicroView.u(this.a);
        }

    }
}
