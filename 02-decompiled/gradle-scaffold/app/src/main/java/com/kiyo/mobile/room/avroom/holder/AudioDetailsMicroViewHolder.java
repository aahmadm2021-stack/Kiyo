package com.kiyo.mobile.room.avroom.holder;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import com.juxiao.androidx.widget.MicroWaveView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.avroom.widget.micro.VipMicroWaveView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.room.AudioMultiDiamondInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class AudioDetailsMicroViewHolder extends com.kiyo.mobile.room.avroom.holder.a {
    private final com.tongdaxing.erban.databinding.ListItemGuestMicroBinding b;
    private com.tongdaxing.xchat_core.bean.RoomQueueInfo c;
    private int d;

    public AudioDetailsMicroViewHolder(com.tongdaxing.erban.databinding.ListItemGuestMicroBinding p0) {
        t.f(p0, "_binding");
        View v0 = p0.getRoot();
        t.e(v0, "getRoot(...)");
        super(v0);
        this.b = p0;
        this.d = -2;
        p0.upImage.setOnClickListener(this);
        p0.lockImage.setOnClickListener(this);
        p0.avatar.setOnLongClickListener(this);
    }

    private final void g() {
        SVGAExtKt.loadByListValue(this.b.svgaWear, "", 0);
        f.a(this.b.ivHeadwear, "", 0);
        c.i(this.b.svgaWear);
        c.n(this.b.upImage);
        c.i(this.b.lockImage);
        c.i(this.b.muteImage);
        c.i(this.b.avatar);
        this.b.avatar.setImageDrawable(0);
        c.i(this.b.ivMicGender);
        this.b.tvMicPosition.setText("");
        c.i(this.b.ivHeadwear);
        this.b.ivHeadwear.setImageDrawable(0);
        int v1 = this.getAdapterPosition();
        String v1 = String.valueOf((v1 + 1));
        this.b.nick.setText(v1);
        c.i(this.b.ivNobleFrame);
        c.i(this.b.charmTv);
        this.b.waveView.b();
        this.b.ivFaceFrame.setImageDrawable(0);
        this.b.ivFaceFrame.clearAnimation();
    }

    private final void h(com.tongdaxing.xchat_core.bean.RoomMicInfo p0) {
        c.i(this.b.tvMicPosition);
        c.i(this.b.charmTv);
        this.b.waveView.b();
        this.b.avatar.setImageDrawable(0);
        c.i(this.b.avatar);
        c.i(this.b.ivMicGender);
        int v2 = this.getAdapterPosition();
        String v2 = String.valueOf((v2 + 1));
        this.b.nick.setText(v2);
        SVGAExtKt.loadByListValue(this.b.svgaWear, "", 0);
        f.a(this.b.ivHeadwear, "", 0);
        boolean v2 = p0.isMicLock();
        c.o(this.b.upImage, (v2 ^ 1));
        boolean v2 = p0.isMicLock();
        c.o(this.b.lockImage, v2);
        boolean p0 = p0.isMicMute();
        c.o(this.b.muteImage, p0);
        c.i(this.b.ivNobleFrame);
        c.i(this.b.ivHeadwear);
        c.i(this.b.svgaWear);
        this.b.ivHeadwear.setImageDrawable(0);
    }

    private final void i(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        t.c(p0.mChatRoomMember);
        c.i(this.b.lockImage);
        c.n(this.b.tvMicPosition);
        boolean v2 = p0.mRoomMicInfo.isMicMute();
        if (v2 != 0) {
        } else {
        }
        this.b.muteImage.setVisibility(8);
        c.i(this.b.upImage);
        c.n(this.b.avatar);
        String v4 = p0.mChatRoomMember.getAvatar();
        int v7 = p0.mChatRoomMember.getGender();
        h.g(this.b.avatar, v4, 1, 100, v7);
        AudioDetailsMicroViewHolder$setQueueMemberInfo$1 v4 = new AudioDetailsMicroViewHolder$setQueueMemberInfo$1(this, p1, p0.mChatRoomMember);
        c.l(this.b.avatar, v4);
        String v2 = p0.mChatRoomMember.getHeadwearVggUrl();
        boolean v2 = StringUtils.isNotEmpty(v2);
        if (v2 != 0) {
            String v4 = p0.mChatRoomMember.getHeadwearUrl();
            f.a(this.b.ivHeadwear, v4, 0);
            List v10 = p0.mChatRoomMember.getHeadwearCustomize();
            String v2 = p0.mChatRoomMember.getHeadwearVggUrl();
            String v11 = DESUtils.DESAndBase64DecryptByCar(v2);
            SVGAExtKt.loadValueWithDynamic$default(this.b.svgaWear, v10, v11, 1, 0, 8, 0);
        } else {
            SVGAExtKt.loadByListValue(this.b.svgaWear, "", 0);
            String v4 = p0.mChatRoomMember.getHeadwearUrl();
            f.a(this.b.ivHeadwear, v4, 1);
        }
        int v4 = this.getBindingAdapterPosition();
        String v4 = String.valueOf((v4 + 1));
        this.b.tvMicPosition.setText(v4);
        c.n(this.b.nick);
        c.n(this.b.ivMicGender);
        int v4 = p0.mChatRoomMember.getGender();
        boolean v4 = UserInfo.isMale(v4);
        if (v4 != 0) {
        } else {
        }
        this.b.ivMicGender.setImageResource(R.mipmap.ic_room_female);
        String v4 = p0.mChatRoomMember.getNick();
        this.b.nick.setText(v4);
        VipDetailInfo v4 = p0.mChatRoomMember.getVip();
        if (v4 != 0) {
            String v4 = v4.getVipPic();
        } else {
        }
        f.f(this.b.ivNobleFrame, 0);
        this.c(p0, p1);
        VipDetailInfo v2 = p0.mChatRoomMember.getVip();
        if (v2 != 0) {
            int v5 = v2.getVipGrade();
        }
        this.b.waveView.setVipGradle(v5);
    }

    public void b(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        this.c = p0;
        this.d = p1;
        if (p0 == 0) {
            this.g();
            return;
        }
        if (p0.mChatRoomMember != 0) {
            if (p0.mRoomMicInfo != 0) {
                this.i(p0, p1);
            } else {
                if (p0.mRoomMicInfo != 0) {
                    this.h(p0.mRoomMicInfo);
                } else {
                    this.g();
                }
            }
        }
    }

    public void c(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1) {
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p0.mRoomMicInfo == 0) {
            } else {
                AvRoomDataManager p0 = AvRoomDataManager.get();
                String v0 = 0.getAccount();
                AudioMultiDiamondInfo p0 = p0.getAudioMultiDiamonds(v0);
                if (p0 != 0) {
                    c.n(this.b.charmTv);
                    int v0 = p0.getCharmValue();
                    String v0 = String.valueOf(v0);
                    this.b.charmTv.setText(v0);
                }
                if (p0 == 0) {
                    c.n(this.b.charmTv);
                    this.b.charmTv.setText("0");
                }
                return;
            }
        }
        c.i(this.b.charmTv);
        this.b.charmTv.setText("0");
    }

    public void d() {
        this.d();
        this.g();
    }

    public void onClick(android.view.View p0) {
        if (this.c != 0) {
            if (this.d == -2) {
            } else {
            }
            if (0 == 0) {
            } else {
            }
            if (0 != 0) {
                if (p0 != 0) {
                    int p0 = p0.getId();
                    Integer p0 = Integer.valueOf(p0);
                } else {
                }
                if (0 == 0) {
                } else {
                    int v0 = 0.intValue();
                    if (v0 == R.id.up_image) {
                    } else {
                        if (1 == 0) {
                        } else {
                            int p0 = 1.intValue();
                            if (p0 == R.id.lock_image) {
                                // loop back -> :goto_2d
                            }
                        }
                    }
                    if (0 != 0) {
                        o p0 = this.e();
                        if (p0 != 0) {
                            if (this.d == -1) {
                            }
                            if (1 == 0) {
                            }
                            if (p0 != 0) {
                                p0.b3(this.d);
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean onLongClick(android.view.View p0) {
        o p0 = this.e();
        if (p0 != 0) {
            p0.j0(this.d);
        }
        return 1;
    }

}