package com.kiyo.mobile.room.avroom.holder;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.avroom.widget.micro.n;
import com.kiyo.mobile.room.avroom.widget.multi.MultiContributeView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.room.VideoMultiDiamondInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class MultiVideoNormalMicroViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder implements android.view.View$OnClickListener, com.kiyo.mobile.room.avroom.widget.multi.a {
    public static final com.kiyo.mobile.room.avroom.holder.MultiVideoNormalMicroViewHolder$a f;
    static final kotlin.reflect.j[] g;
    private final com.tongdaxing.erban.databinding.MultiNormalMicroItemBinding a;
    private final android.util.SparseArray b;
    private com.tongdaxing.xchat_core.bean.RoomQueueInfo c;
    private int d;
    private final com.tongdaxing.erban.libcommon.ext.n e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MultiVideoNormalMicroViewHolder.class, "onMultiMicroItemClickListener", "getOnMultiMicroItemClickListener()Lcom/kiyo/mobile/room/avroom/other/OnMicroItemClickListener;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        MultiVideoNormalMicroViewHolder.g = new j[][1];
        MultiVideoNormalMicroViewHolder$a v0 = new MultiVideoNormalMicroViewHolder$a(0);
        MultiVideoNormalMicroViewHolder.f = v0;
    }

    public MultiVideoNormalMicroViewHolder(com.tongdaxing.erban.databinding.MultiNormalMicroItemBinding p0, android.util.SparseArray p1) {
        t.f(p0, "_binding");
        View v0 = p0.getRoot();
        super(v0);
        this.a = p0;
        this.b = p1;
        this.d = -2;
        n p1 = new n();
        this.e = p1;
        p0.rvContribute.b(this);
        MultiVideoNormalMicroViewHolder$1 v0 = new MultiVideoNormalMicroViewHolder$1(this);
        c.l(p0.videoContainer, v0);
        p0.lockImage.setOnClickListener(this);
        p0.upImage.setOnClickListener(this);
        MultiVideoNormalMicroViewHolder$2 v0 = new MultiVideoNormalMicroViewHolder$2(this);
        c.l(p0.ivAvatar, v0);
        MultiVideoNormalMicroViewHolder$3 p1 = new MultiVideoNormalMicroViewHolder$3(this);
        c.l(p0.tvNick, p1);
    }

    public static final void b(com.kiyo.mobile.room.avroom.holder.MultiVideoNormalMicroViewHolder p0) {
        p0.g();
    }

    private final com.kiyo.mobile.room.avroom.other.o f() {
        Object v0 = this.e.a(this, MultiVideoNormalMicroViewHolder.g[0]);
        return ((o) v0);
    }

    private final void g() {
        if (this.c != 0) {
            if (this.d > -2) {
                if (this.d > 7) {
                } else {
                    o v0 = this.f();
                    if (v0 != 0) {
                        if (this.c != 0) {
                        } else {
                        }
                        v0.a0(this.d, 0);
                    }
                }
            }
        }
    }

    private final void h(com.tongdaxing.xchat_core.bean.RoomMicInfo p0, boolean p1) {
        if (p0 == 0) {
            this.a.ivCloseMicroState.setVisibility(0);
            this.a.ivMicroDynamic.setVisibility(8);
        } else {
            if (p1 != 0) {
                boolean p0 = this.a.ivMicroDynamic.isMicMute();
                if (p0 != 0) {
                    this.a.ivCloseMicroState.setVisibility(0);
                    this.a.ivMicroDynamic.setVisibility(8);
                } else {
                    RtcEngineManager p1 = RtcEngineManager.get();
                    boolean p1 = p1.isMute();
                    if (p1 != 0) {
                    } else {
                    }
                    this.a.ivCloseMicroState.setVisibility(8);
                    RtcEngineManager p1 = RtcEngineManager.get();
                    boolean p1 = p1.isMute();
                    if (p1 != 0) {
                    } else {
                    }
                    this.a.ivMicroDynamic.setVisibility(0);
                    boolean v2 = this.a.ivMicroDynamic.isMicMute();
                    if (v2 != 0) {
                    } else {
                    }
                    this.a.ivCloseMicroState.setVisibility(0);
                    boolean p0 = this.a.ivMicroDynamic.isMicMute();
                    if (p0 != 0) {
                    } else {
                    }
                    this.a.ivMicroDynamic.setVisibility(0);
                }
            }
        }
    }

    private final void i(com.tongdaxing.xchat_core.bean.RoomMicInfo p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        if (p0 == 0) {
            return;
        }
        boolean v1 = p0.isBackgroundState();
        c.o(this.a.groupBackground, v1);
        boolean v0 = p0.isBackgroundState();
        if (v0 != 0) {
            String v3 = p1.getAvatar();
            h.z(this.a.ivAvatarBackground, v3, 0, 2, 0);
        } else {
            this.a.ivAvatarBackground.setImageDrawable(0);
        }
        LogUtil.d("room_log ---> IM", "renderSurfaceState");
        if (this.b != 0) {
            int v3 = p0.getPosition();
            Object v0 = this.b.get(v3);
            if (((n) v0) != 0) {
                int v3 = this.a.videoContainer.getChildCount();
                StringBuilder v4 = new StringBuilder();
                v4.append("renderSurfaceState count ");
                v4.append(v3);
                String v3 = v4.toString();
                LogUtil.d("room_log ---> IM", v3);
                String v3 = p1.getAccount();
                t.e(v3, "getAccount(...)");
                boolean v3 = ((n) v0).e(v3);
                if (v3 != 0) {
                    int v3 = p0.getPosition();
                    StringBuilder v5 = new StringBuilder();
                    v5.append("renderSurfaceState >> isRenderRtcStarted >> position : ");
                    v5.append(v3);
                    String v3 = v5.toString();
                    LogUtil.d("room_log ---> IM", v3);
                    AvRoomDataManager v1 = AvRoomDataManager.get();
                    String v3 = p1.getAccount();
                    boolean v1 = v1.isOwner(v3);
                    if (v1 != 0) {
                        boolean p0 = p0.isAudioMedia();
                        this.o(p1, p0);
                    } else {
                        boolean p0 = p0.isAudioMedia();
                        if (p0 != 0) {
                        } else {
                            boolean p0 = ((n) v0).f();
                            if (p0 == 0) {
                                // loop back -> :goto_a1
                            }
                        }
                        this.o(p1, 1);
                        int v3 = p0.getPosition();
                        StringBuilder v5 = new StringBuilder();
                        v5.append("renderSurfaceState >> refreshView00 >> position : ");
                        v5.append(v3);
                        String v3 = v5.toString();
                        LogUtil.d(v1, v3);
                        AvRoomDataManager v1 = AvRoomDataManager.get();
                        String v3 = p1.getAccount();
                        boolean v1 = v1.isOwner(v3);
                        if (v1 != 0) {
                            boolean v2 = p0.isAudioMedia();
                        } else {
                            boolean p0 = ((n) v0).f();
                            if (p0 == 0) {
                            }
                        }
                        this.o(p1, 1);
                        ((n) v0).p(this.a.videoContainer);
                        ((n) v0).j();
                    }
                }
            }
        }
    }

    private final void j(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("setDefault -- micPosition : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.i("room_log ---> IM", v0);
        this.a.upImage.setVisibility(0);
        this.a.lockImage.setVisibility(8);
        this.a.groupLoading.setVisibility(8);
        this.a.groupInfo.setVisibility(8);
        this.a.dtStrike.setVisibility(8);
        this.a.ivMicroDynamic.setVisibility(8);
        this.a.ivCloseMicroState.setVisibility(8);
        this.a.groupBackground.setVisibility(8);
        this.a.ivAvatarBackground.setImageDrawable(0);
        this.a.videoContainer.removeAllViews();
        f.a(this.a.ivHeadwear, "", 0);
        SVGAExtKt.loadByListValue(this.a.svgaWear, "", 0);
        this.d(0, p0);
        if (p0 == -2) {
            this.a.dtHostTab.setVisibility(8);
            this.a.dtGuestTab.setVisibility(8);
            return;
        }
        if (this.a.dtGuestTab == -1) {
            this.a.dtHostTab.setVisibility(0);
            this.a.dtGuestTab.setVisibility(8);
        } else {
            this.a.dtHostTab.setVisibility(8);
            this.a.dtGuestTab.setVisibility(0);
            String p0 = String.valueOf((this.a.dtGuestTab + 2));
            this.a.dtGuestTab.setText(p0);
        }
    }

    private final void l(com.kiyo.mobile.room.avroom.other.o p0) {
        this.e.b(this, MultiVideoNormalMicroViewHolder.g[0], p0);
    }

    private final void m(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("roomMicInfo : ");
        v1.append(p0.mRoomMicInfo);
        v1.append(" ; micPosition : ");
        v1.append(p1);
        String v1 = v1.toString();
        LogUtil.d("room_log ---> IM", v1);
        boolean v2 = p0.mRoomMicInfo.isMicLock();
        if (v2 != 0) {
        } else {
        }
        this.a.upImage.setVisibility(0);
        boolean v0 = p0.mRoomMicInfo.isMicLock();
        if (v0 != 0) {
        } else {
        }
        this.a.lockImage.setVisibility(8);
        c.i(this.a.groupLoading);
        c.i(this.a.groupInfo);
        this.a.dtStrike.setVisibility(8);
        this.a.ivMicroDynamic.setVisibility(8);
        this.a.ivCloseMicroState.setVisibility(8);
        this.a.groupBackground.setVisibility(8);
        this.a.ivAvatarBackground.setImageDrawable(0);
        this.a.videoContainer.removeAllViews();
        f.a(this.a.ivHeadwear, "", 0);
        SVGAExtKt.loadByListValue(this.a.svgaWear, "", 0);
        this.d(p0, p1);
        if (p1 == -2) {
            this.a.dtHostTab.setVisibility(8);
            this.a.dtGuestTab.setVisibility(8);
            return;
        }
        t.e(this.a.rvContribute, "rvContribute");
        MultiContributeView.c(this.a.rvContribute, 0, 1, 0);
        if (p1 == -1) {
            this.a.dtHostTab.setVisibility(0);
            this.a.dtGuestTab.setVisibility(8);
        } else {
            this.a.dtHostTab.setVisibility(8);
            this.a.dtGuestTab.setVisibility(0);
            String p1 = String.valueOf((p1 + 2));
            this.a.dtGuestTab.setText(p1);
        }
    }

    private final void n(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("setQueueMemberInfo : ");
        v0.append(p0);
        v0.append(" ; micPosition : ");
        v0.append(p1);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        t.c(p0.mChatRoomMember);
        this.i(p0.mRoomMicInfo, p0.mChatRoomMember);
        this.a.upImage.setVisibility(8);
        this.a.lockImage.setVisibility(8);
        this.a.groupInfo.setVisibility(0);
        String v5 = p0.mChatRoomMember.getNick();
        this.a.tvNick.setText(v5);
        this.a.tvDiamondCount.setText("0");
        if (p1 == -1) {
        } else {
        }
        this.a.dtStrike.setVisibility(8);
        if (p1 == -1) {
            this.a.dtHostTab.setVisibility(0);
            this.a.dtGuestTab.setVisibility(8);
        } else {
            this.a.dtHostTab.setVisibility(8);
            this.a.dtGuestTab.setVisibility(0);
            String v3 = String.valueOf((p1 + 2));
            this.a.dtGuestTab.setText(v3);
        }
        AvRoomDataManager v2 = AvRoomDataManager.get();
        String v1 = p0.mChatRoomMember.getAccount();
        boolean v1 = v2.isOwner(v1);
        this.h(p0.mRoomMicInfo, v1);
        this.d(p0, p1);
    }

    private final void o(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, boolean p1) {
        if (p1 != 0) {
        } else {
        }
        this.a.groupLoading.setVisibility(8);
        if (p1 != 0) {
            String v5 = p0.getAvatar();
            h.h(this.a.ivAvatar, v5, 1, 0, 0, 12, 0);
        } else {
            this.a.ivAvatar.setImageDrawable(0);
        }
        if (p1 != 0) {
            String v4 = p0.getAvatar();
            h.z(this.a.ivAvatarTransition, v4, 0, 2, 0);
        } else {
            this.a.ivAvatarTransition.setImageDrawable(0);
        }
        if (p1 != 0) {
            String p1 = p0.getHeadwearVggUrl();
            boolean p1 = StringUtils.isNotEmpty(p1);
            if (p1 != 0) {
                List v4 = p0.getHeadwearCustomize();
                String p1 = p0.getHeadwearVggUrl();
                String v5 = DESUtils.DESAndBase64DecryptByCar(p1);
                SVGAExtKt.loadValueWithDynamic$default(this.a.svgaWear, v4, v5, 1, 0, 8, 0);
                String p0 = p0.getHeadwearUrl();
                f.a(this.a.ivHeadwear, p0, 0);
                this.a.ivHeadwear.setVisibility(8);
            } else {
                String v3 = this.a.ivHeadwear.getHeadwearVggUrl();
                SVGAExtKt.loadByListValue(this.a.svgaWear, v3, 0);
                String p0 = this.a.ivHeadwear.getHeadwearUrl();
                f.a(this.a.ivHeadwear, p0, 1);
                this.a.svgaWear.setVisibility(8);
                this.a.svgaWear.setVideoItem(0);
                String v3 = this.a.svgaWear.getHeadwearVggUrl();
                SVGAExtKt.loadByListValue(this.a.svgaWear, v3, 1);
                String p0 = this.a.svgaWear.getHeadwearUrl();
                f.a(this.a.ivHeadwear, p0, 1);
                this.a.ivHeadwear.setVisibility(8);
                this.a.svgaWear.setVisibility(8);
                this.a.svgaWear.setVideoItem(0);
            }
        }
    }

    public void a(com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p0) {
        t.f(p0, "pkContributeInfo");
        o v0 = this.f();
        if (v0 != 0) {
            if (this.c != 0) {
            } else {
            }
            v0.M(p0, 0);
        }
    }

    public final void c(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        this.d = p1;
        StringBuilder v0 = new StringBuilder();
        v0.append("MultiVideoNormalMicroViewHolder >> bind >> micPosition : ");
        v0.append(p1);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        this.c = p0;
        if (p0 == 0) {
            this.j(p1);
            return;
        }
        if (p0.mChatRoomMember != 0) {
            this.n(p0, p1);
        } else {
            if (p0.mRoomMicInfo != 0) {
                this.m(p0, p1);
            } else {
                this.j(p1);
            }
        }
    }

    public final void d(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("multiDiamonds.. >> micPosition : ");
        v0.append(p1);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        this.d = p1;
        this.c = p0;
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p0.mRoomMicInfo == 0) {
            } else {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                t.c(p0.mChatRoomMember);
                String p0 = p0.mChatRoomMember.getAccount();
                VideoMultiDiamondInfo p0 = v0.getVideoMultiDiamonds(p0);
                if (p0 != 0) {
                    List p1 = p0.getSenders();
                }
                this.a.rvContribute.setupMultiContributeView(p1);
                if (p0 != 0) {
                    String p0 = p0.transformDiamondNum();
                    if (p0 != 0) {
                    }
                }
                this.a.tvDiamondCount.setText(p0);
                this.a.tvDiamondCount.setVisibility(0);
            } else {
                t.e(this.a.rvContribute, "rvContribute");
                MultiContributeView.c(this.a.rvContribute, 0, 1, 0);
                this.a.tvDiamondCount.setVisibility(8);
                this.a.tvDiamondCount.setText(p0);
            }
        }
    }

    public final void e() {
        this.c = 0;
        this.j(this.d);
    }

    public final void k(com.kiyo.mobile.room.avroom.other.o p0) {
        this.l(p0);
    }

    public void onClick(android.view.View p0) {
        if (this.c != 0) {
            if (this.d > -2) {
                if (this.d > 7) {
                } else {
                    if (p0 != 0) {
                        int v2 = p0.getId();
                        if (v2 == R.id.up_image) {
                        } else {
                        }
                        if (0 != 0) {
                            o p0 = this.f();
                            if (p0 != 0) {
                                if (this.d == -1) {
                                } else {
                                }
                                if (0 == 0) {
                                }
                                if (p0 != 0) {
                                p0.b3(this.d);
                                if (p0 != 0) {
                                int p0 = p0.getId();
                                if (p0 != R.id.lock_image) { /* -> :cond_43 */ }
                                } else {
                                }
                                if (0 != 0) {
                                o p0 = this.f();
                                if (p0 == 0) { /* -> :cond_5a */ }
                                if (this.d != -1) { /* -> :cond_51 */ }
                                if (0 != 0) { /* -> :cond_55 */ }
                                if (p0 == 0) { /* -> :cond_5a */ }
                                p0.r1(this.d);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: MultiVideoNormalMicroViewHolder$a ===
    // Source file: SourceFile
    public final class MultiVideoNormalMicroViewHolder$a {
        private MultiVideoNormalMicroViewHolder$a() {
            super();
        }

        public MultiVideoNormalMicroViewHolder$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
