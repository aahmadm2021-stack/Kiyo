package com.kiyo.mobile.room.avroom.widget.dialog;

import com.blankj.utilcode.util.b0;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import java.util.ArrayList;
import java.util.List;

// Source file: SourceFile
public class l {
    public l() {
        super();
    }

    private int b() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isVideoLiveRoom();
            if (v0 != 0) {
                return R.mipmap.icon_room_reversal_open;
            }
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
                if (v0.mRoomMicInfo == 0) {
                } else {
                    boolean v0 = v0.mRoomMicInfo.isVideoMedia();
                    if (v0 != 0) {
                    } else {
                    }
                    return R.mipmap.icon_room_reversal_close;
                }
            }
        }
        return R.mipmap.icon_room_reversal_close;
    }

    private int d() {
        boolean v0 = DemoCache.readRoomPublicGiftInfo();
        if (v0 != 0) {
        } else {
        }
        return R.mipmap.ic_room_gift_message_mute;
    }

    private int e() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
                if (v0.mRoomMicInfo == 0) {
                } else {
                    boolean v0 = v0.mRoomMicInfo.isVideoMedia();
                    if (v0 != 0) {
                    }
                }
            }
        }
        return R.mipmap.ic_room_video_open;
    }

    private void f(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        if (v0 != 0) {
            RtcEngineManager v0 = RtcEngineManager.get();
            boolean v0 = v0.isMute();
            if (v0 != 0) {
                p0.setImgRes(R.mipmap.icon_room_sound_off);
            } else {
                p0.setImgRes(R.mipmap.icon_room_sound_on);
                AvRoomDataManager v0 = AvRoomDataManager.get();
                RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
                if (v0 != 0) {
                    if (v0.mRoomMicInfo != 0) {
                        if (v0.mChatRoomMember == 0) {
                        } else {
                            boolean v0 = v0.mRoomMicInfo.isMicMute();
                            if (v0 == 0) {
                                RtcEngineManager v0 = RtcEngineManager.get();
                                boolean v0 = v0.isMute();
                                if (v0 != 0) {
                                } else {
                                p0.setImgRes(R.mipmap.icon_room_sound_on);
                                } else {
                                p0.setImgRes(R.mipmap.icon_room_sound_off);
                                RtcEngineManager v0 = RtcEngineManager.get();
                                boolean v0 = v0.isMute();
                                if (v0 != 0) {
                                p0.setImgRes(R.mipmap.icon_room_sound_off);
                                } else {
                                p0.setImgRes(R.mipmap.icon_room_sound_on);
                                }
                                }
                                String v0 = b0.b(R.string.mute);
                                p0.setTitle(v0);
                            }
                        }
                    }
                }
            }
        }
    }

    public com.tongdaxing.xchat_core.bean.room.RoomFunctionBean a(com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum p0) {
        RoomFunctionBean v0 = new RoomFunctionBean();
        v0.setFunctionType(p0);
        int p0 = p0.ordinal();
        switch (l$a.a[p0]) {
            case 1: /* branch -> @0x148 */ break;
            case 2: /* branch -> @0x137 */ break;
            case 3: /* branch -> @0x126 */ break;
            case 4: /* branch -> @0x115 */ break;
            case 5: /* branch -> @0x104 */ break;
            case 6: /* branch -> @0xf3 */ break;
            case 7: /* branch -> @0xe2 */ break;
            case 8: /* branch -> @0xd0 */ break;
            case 9: /* branch -> @0xbe */ break;
            case 10: /* branch -> @0xab */ break;
            case 11: /* branch -> @0xa6 */ break;
            case 12: /* branch -> @0x94 */ break;
            case 13: /* branch -> @0x82 */ break;
            case 14: /* branch -> @0x5c */ break;
            case 15: /* branch -> @0x4a */ break;
            case 16: /* branch -> @0x37 */ break;
            case 17: /* branch -> @0x25 */ break;
        }
        v0.setImgRes(R.drawable.ic_quit_room);
        String p0 = b0.b(R.string.quit_room_member);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_photo);
        String p0 = b0.b(R.string.room_photo);
        v0.setTitle(p0);
        int p0 = this.d();
        v0.setImgRes(p0);
        String p0 = b0.b(R.string.room_public_gift_info);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.icon_room_beauty);
        String p0 = b0.b(R.string.live_beauty);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_private_chat);
        String p0 = b0.b(R.string.private_chat);
        v0.setTitle(p0);
        IBaseCore p0 = CoreManager.getCore(IIMMessageCore.class);
        int p0 = ((IIMMessageCore) p0).queryUnreadMsg();
        if (p0 > 0) {
        } else {
        }
        v0.setTagEnable(0);
        v0.setImgRes(R.mipmap.icon_room_mirroring_on);
        String p0 = b0.b(R.string.open_mirror);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.icon_room_admission_ticket);
        String p0 = b0.b(R.string.room_admission_ticket);
        v0.setTitle(p0);
        this.f(v0);
        int p0 = this.b();
        v0.setImgRes(p0);
        String p0 = b0.b(R.string.camera_flip);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.icon_room_speak);
        String p0 = b0.b(R.string.send_text);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_feedback);
        String p0 = b0.b(R.string.setting_feedback);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_share);
        String p0 = b0.b(R.string.share_text);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_setting);
        String p0 = b0.b(R.string.room_setting);
        v0.setTitle(p0);
        v0.setImgRes(R.drawable.ic_room_minimize);
        String p0 = b0.b(R.string.minimize_text);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_play_music);
        String p0 = b0.b(R.string.music_play);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_report);
        String p0 = b0.b(R.string.dialog_user_info_report_text);
        v0.setTitle(p0);
        v0.setImgRes(R.mipmap.ic_room_hang_up);
        String p0 = b0.b(R.string.hang_up);
        v0.setTitle(p0);
        int p0 = this.e();
        v0.setImgRes(p0);
        String p0 = b0.b(R.string.video);
        v0.setTitle(p0);
        return v0;
    }

    public com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum[] c(int p0) {
        ArrayList v0 = new ArrayList();
        switch (p0) {
            case 0: /* branch -> @0xe3 */ break;
            case 1: /* branch -> @0xe3 */ break;
            case 2: /* branch -> @0xce */ break;
            case 3: /* branch -> @0xb9 */ break;
            case 4: /* branch -> @0x86 */ break;
            case 5: /* branch -> @0x52 */ break;
            case 6: /* branch -> @0x1e */ break;
        }
        v0.add(RoomFunctionEnum.ROOM_REPORT);
        v0.add(RoomFunctionEnum.ROOM_MINIMIZE);
        v0.add(RoomFunctionEnum.ROOM_SHARE);
        v0.add(RoomFunctionEnum.ROOM_QUIT);
        v0.add(RoomFunctionEnum.ROOM_SETTING);
        v0.add(RoomFunctionEnum.ROOM_VIDEO);
        v0.add(RoomFunctionEnum.ROOM_REVERSAL);
        v0.add(RoomFunctionEnum.ROOM_SOUND);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.checkOwnerOnMicroByVideoMedia();
        if (p0 != 0) {
            v0.add(RoomFunctionEnum.ROOM_BEAUTY);
        }
        v0.add(RoomFunctionEnum.ROOM_DOWN_MIC);
        v0.add(RoomFunctionEnum.ROOM_PRIVATE_CHAT);
        v0.add(RoomFunctionEnum.ROOM_FEEDBACK);
        v0.add(RoomFunctionEnum.ROOM_VIDEO);
        v0.add(RoomFunctionEnum.ROOM_REVERSAL);
        v0.add(RoomFunctionEnum.ROOM_SOUND);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.checkOwnerOnMicroByVideoMedia();
        if (p0 != 0) {
            v0.add(RoomFunctionEnum.ROOM_BEAUTY);
        }
        v0.add(RoomFunctionEnum.ROOM_PLAY_MUSIC);
        v0.add(RoomFunctionEnum.ROOM_PRIVATE_CHAT);
        v0.add(RoomFunctionEnum.ROOM_SHARE);
        v0.add(RoomFunctionEnum.ROOM_FEEDBACK);
        v0.add(RoomFunctionEnum.ROOM_PRIVATE_CHAT);
        v0.add(RoomFunctionEnum.ROOM_REVERSAL);
        v0.add(RoomFunctionEnum.ROOM_SOUND);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.isOwnerOnMic();
        if (p0 != 0) {
            v0.add(RoomFunctionEnum.ROOM_BEAUTY);
        }
        v0.add(RoomFunctionEnum.ROOM_TICKET);
        v0.add(RoomFunctionEnum.ROOM_PLAY_MUSIC);
        v0.add(RoomFunctionEnum.ROOM_SHARE);
        v0.add(RoomFunctionEnum.ROOM_FEEDBACK);
        v0.add(RoomFunctionEnum.ROOM_SETTING);
        v0.add(RoomFunctionEnum.ROOM_PRIVATE_CHAT);
        v0.add(RoomFunctionEnum.ROOM_SHARE);
        v0.add(RoomFunctionEnum.ROOM_FEEDBACK);
        v0.add(RoomFunctionEnum.ROOM_SETTING);
        v0.add(RoomFunctionEnum.ROOM_PRIVATE_CHAT);
        v0.add(RoomFunctionEnum.ROOM_FEEDBACK);
        v0.add(RoomFunctionEnum.ROOM_PUBLIC_GIFT_INFO);
        v0.add(RoomFunctionEnum.ROOM_SETTING);
        v0.add(RoomFunctionEnum.ROOM_PRIVATE_CHAT);
        v0.add(RoomFunctionEnum.ROOM_PLAY_MUSIC);
        v0.add(RoomFunctionEnum.ROOM_FEEDBACK);
        v0.add(RoomFunctionEnum.ROOM_PUBLIC_GIFT_INFO);
        v0.add(RoomFunctionEnum.ROOM_PHOTO);
        Object[] p0 = v0.toArray(new RoomFunctionEnum[][0]);
        return ((RoomFunctionEnum[]) p0);
    }

    // === Inner / Anonymous Class: l$a ===
    // Source file: SourceFile
    abstract class l$a {
        static final int[] a;

        static {
            RoomFunctionEnum[] v0 = RoomFunctionEnum.values();
            l$a.a = new int[][v0.length];
            try {
                int v1 = RoomFunctionEnum.ROOM_VIDEO.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = RoomFunctionEnum.ROOM_DOWN_MIC.ordinal();
                    l$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = RoomFunctionEnum.ROOM_REPORT.ordinal();
                        l$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = RoomFunctionEnum.ROOM_PLAY_MUSIC.ordinal();
                            l$a.a[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v1 = RoomFunctionEnum.ROOM_MINIMIZE.ordinal();
                                l$a.a[v1] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v1 = RoomFunctionEnum.ROOM_SETTING.ordinal();
                                    l$a.a[v1] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_SHARE.ordinal();
                                    l$a.a[v1] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_FEEDBACK.ordinal();
                                    l$a.a[v1] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_SPEAK.ordinal();
                                    l$a.a[v1] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_REVERSAL.ordinal();
                                    l$a.a[v1] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_SOUND.ordinal();
                                    l$a.a[v1] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_TICKET.ordinal();
                                    l$a.a[v1] = 12;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_MIRRORING.ordinal();
                                    l$a.a[v1] = 13;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PRIVATE_CHAT.ordinal();
                                    l$a.a[v1] = 14;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_BEAUTY.ordinal();
                                    l$a.a[v1] = 15;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PUBLIC_GIFT_INFO.ordinal();
                                    l$a.a[v1] = 16;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PHOTO.ordinal();
                                    l$a.a[v1] = 17;
                                    }
                                    catch (NoSuchFieldError e) {
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}
