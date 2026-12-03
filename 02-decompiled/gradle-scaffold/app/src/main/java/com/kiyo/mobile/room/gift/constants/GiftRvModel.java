package com.kiyo.mobile.room.gift.constants;

import android.text.TextUtils;
import android.util.SparseArray;
import com.blankj.utilcode.util.b0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.room.MicMemberInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class GiftRvModel {
    public static final com.kiyo.mobile.room.gift.constants.GiftRvModel a;
    private static com.tongdaxing.xchat_core.bean.room.MicMemberInfo b;
    private static final kotlin.f c;
    private static final kotlin.f d;

    static {
        GiftRvModel v0 = new GiftRvModel();
        GiftRvModel.a = v0;
        f v1 = g.a(LazyThreadSafetyMode.NONE, GiftRvModel$targetUids$2.INSTANCE);
        GiftRvModel.c = v1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, GiftRvModel$micMemberInfoList$2.INSTANCE);
        GiftRvModel.d = v0;
    }

    private GiftRvModel() {
        super();
    }

    private final boolean a() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        return 0;
    }

    public static final com.tongdaxing.xchat_core.bean.room.MicMemberInfo c() {
        return GiftRvModel.b;
    }

    private final java.util.List d() {
        Object v0 = GiftRvModel.d.getValue();
        return ((List) v0);
    }

    public static final java.util.List e() {
        List v0 = GiftRvModel.a.d();
        return v0;
    }

    public static final java.util.List f() {
        List v1 = GiftRvModel.a.g();
        v1.clear();
        List v1 = GiftRvModel.a.d();
        if (((Collection) v1) != 0) {
            boolean v1 = ((Collection) v1).isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                List v0 = GiftRvModel.a.g();
                return v0;
            }
            List v0 = v0.d();
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                boolean v2 = ((MicMemberInfo) v1).isSelect();
                if (v2 == 0) { /* -> :cond_2a */ }
                List v2 = GiftRvModel.a.g();
                long v3 = ((MicMemberInfo) v1).getUid();
                Long v1 = Long.valueOf(v3, v4);
                v2.add(v1);
                // loop back -> :goto_2a
            }
            List v0 = GiftRvModel.a.g();
            return v0;
        }
    }

    private final java.util.List g() {
        Object v0 = GiftRvModel.c.getValue();
        return ((List) v0);
    }

    public static final java.util.List h(android.util.SparseArray p0, long p1) {
        t.f(p0, "mMicQueueMemberMap");
        List v1 = GiftRvModel.a.d();
        v1.clear();
        GiftRvModel.b = 0;
        boolean v2 = GiftRvModel.a.a();
        if (v2 == 0) {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            UserInfo v2 = v2.getRoomOwnerUserInfo();
            MicMemberInfo v6 = new MicMemberInfo();
            v6.setRoomOwner(1);
            v6.setMicPosition(-1);
            if (v2 != 0) {
                long v7 = v2.getUid();
                v6.setUid(v7, v8);
                String v1 = v2.getNick();
                v6.setNick(v1);
                String v1 = v2.getAvatar();
                v6.setAvatar(v1);
            }
            if (v.a == 0) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                IMChatRoomMember v1 = v1.getRoomOwnerDefaultMemberInfo();
                if (v1 != 0) {
                    String v7 = v1.getNick();
                    if (v7 == 0) {
                    }
                    v6.setNick("");
                    if (v1 != 0) {
                        String v7 = v1.getAvatar();
                        if (v7 == 0) {
                        } else {
                        }
                    }
                    v6.setAvatar(v7);
                    if (v1 != 0) {
                        String v1 = v1.getAccount();
                        if (v1 != 0) {
                            t.c(v1);
                            long v1 = Long.parseLong(v1);
                        } else {
                        }
                        v6.setUid(0, v7);
                        List v0 = GiftRvModel.a.d();
                        v0.add(v6);
                        int v0 = p0.size();
                        if (0 < v0) {
                            int v2 = p0.keyAt(0);
                            Object v2 = p0.get(v2);
                            if (((RoomQueueInfo) v2).mChatRoomMember != 0) {
                                String v6 = ((RoomQueueInfo) v2).mChatRoomMember.getAccount();
                                boolean v6 = TextUtils.isEmpty(v6);
                                if (v6 == 0) {
                                String v6 = ((RoomQueueInfo) v2).mChatRoomMember.getNick();
                                boolean v6 = TextUtils.isEmpty(v6);
                                if (v6 == 0) {
                                String v6 = ((RoomQueueInfo) v2).mChatRoomMember.getAvatar();
                                boolean v6 = TextUtils.isEmpty(v6);
                                if (v6 == 0) { /* -> :cond_bc */ }
                                AvRoomDataManager v6 = AvRoomDataManager.get();
                                String v7 = ((RoomQueueInfo) v2).mChatRoomMember.getAccount();
                                boolean v6 = v6.isOwner(v7);
                                if (v6 == 0) { /* -> :cond_cb */ }
                                String v6 = ((RoomQueueInfo) v2).mChatRoomMember.getAccount();
                                StringBuilder v7 = new StringBuilder();
                                v7.append("account : ");
                                v7.append(v6);
                                String v6 = v7.toString();
                                LogUtil.d("checkHasOwner", v6);
                                MicMemberInfo v6 = new MicMemberInfo();
                                if (Double.compare(p1, 0) == 0) { /* -> :cond_fe */ }
                                String v7 = String.valueOf(p1, p2);
                                String v8 = ((RoomQueueInfo) v2).mChatRoomMember.getAccount();
                                boolean v7 = t.a(v7, v8);
                                if (v7 == 0) { /* -> :cond_fe */ }
                                GiftRvModel.b = v6;
                                AvRoomDataManager v7 = AvRoomDataManager.get();
                                String v8 = ((RoomQueueInfo) v2).mChatRoomMember.getAccount();
                                boolean v7 = v7.isRoomOwner(v8);
                                if (v7 == 0) { /* -> :cond_10f */ }
                                v6.setRoomOwner(1);
                                String v7 = ((RoomQueueInfo) v2).mChatRoomMember.getNick();
                                v6.setNick(v7);
                                String v7 = ((RoomQueueInfo) v2).mChatRoomMember.getAvatar();
                                v6.setAvatar(v7);
                                int v7 = p0.keyAt(0);
                                v6.setMicPosition(v7);
                                String v2 = ((RoomQueueInfo) v2).mChatRoomMember.getAccount();
                                t.e(v2, "getAccount(...)");
                                long v7 = Long.parseLong(v2);
                                v6.setUid(v7, v8);
                                List v2 = GiftRvModel.a.d();
                                v2.add(v6);
                                }
                                }
                            }
                            // loop back -> :goto_8c
                        }
                        List p0 = GiftRvModel.a.d();
                        return p0;
                    }
                }
            }
        }
    }

    public static final void i(long p0) {
        List p0 = GiftRvModel.a.d();
        p0.clear();
        GiftRvModel.b = 0;
    }

    public final java.util.ArrayList b(boolean p0) {
        ArrayList p0 = new ArrayList();
        int v1 = GiftType.Normal.getValue();
        String v2 = b0.b(R.string.gift_item_title_normal);
        TabInfo v0 = new TabInfo(v1, v2);
        p0.add(v0);
        int v1 = GiftType.Lucky.getValue();
        String v2 = b0.b(R.string.gift_item_title_lucky);
        TabInfo v0 = new TabInfo(v1, v2);
        p0.add(v0);
        int v1 = GiftType.Custom.getValue();
        String v2 = b0.b(R.string.room_custom_gift);
        TabInfo v0 = new TabInfo(v1, v2);
        p0.add(v0);
        int v1 = GiftType.CP.getValue();
        String v2 = b0.b(R.string.gift_item_title_cp);
        TabInfo v0 = new TabInfo(v1, v2);
        p0.add(v0);
        int v1 = GiftType.Country.getValue();
        String v2 = b0.b(R.string.room_gift_country);
        TabInfo v0 = new TabInfo(v1, v2);
        p0.add(v0);
        int v1 = GiftType.Vip.getValue();
        String v2 = b0.b(R.string.gift_item_title_vip);
        TabInfo v0 = new TabInfo(v1, v2);
        p0.add(v0);
        return p0;
    }

}