package com.kiyo.mobile.ui.message.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.recent.RecentContactsFragment;
import com.netease.nim.uikit.recent.a;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_core.bean.im.RedPacketAttachment;
import com.tongdaxing.xchat_core.bean.redpacket.RedPacketInfoV2;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;

// Source file: SourceFile
public class RecentListFragment extends com.kiyo.mobile.base.fragment.BaseFragment {
    private com.netease.nim.uikit.recent.RecentContactsFragment g;

    public RecentListFragment() {
        super();
    }

    static android.content.Context Q3(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
        return p0.c;
    }

    static android.content.Context R3(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
        return p0.c;
    }

    static android.content.Context S3(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
        return p0.c;
    }

    static android.content.Context T3(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
        return p0.c;
    }

    static android.content.Context U3(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
        return p0.c;
    }

    static android.content.Context V3(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
        return p0.c;
    }

    public int getRootLayoutId() {
        return R.layout.fragment_recent_list;
    }

    public void initiate() {
        RecentListFragment$a v1 = new RecentListFragment$a(this);
        this.g.setCallback(v1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        this.g.requestMessages();
    }

    public void onFindViews() {
        RecentContactsFragment v0 = new RecentContactsFragment();
        this.g = v0;
        FragmentManager v0 = this.getChildFragmentManager();
        z v0 = v0.q();
        z v0 = v0.s(R.id.recent_container, this.g);
        v0.j();
    }

    public void onSetListener() {
        return;
    }

    // === Inner / Anonymous Class: RecentListFragment$a ===
    // Source file: SourceFile
    class RecentListFragment$a implements com.netease.nim.uikit.recent.RecentContactsCallback {
        final com.kiyo.mobile.ui.message.fragment.RecentListFragment a;

        RecentListFragment$a(com.kiyo.mobile.ui.message.fragment.RecentListFragment p0) {
            this.a = p0;
            super();
        }

        public String getDigestOfAttachment(com.netease.nimlib.sdk.msg.model.RecentContact p0, com.netease.nimlib.sdk.msg.attachment.MsgAttachment p1) {
            if ((p1 instanceof CustomAttachment) != 0) {
                int v2 = ((CustomAttachment) p1).getFirst();
                if (v2 == 6) {
                    String p0 = this.a.getString(R.string.ta_online_tip);
                    return p0;
                }
                int v2 = p0.getFirst();
                if (v2 == 3) {
                    StringBuilder p0 = new StringBuilder();
                    p0.append("[");
                    String p1 = this.a.getString(R.string.gift);
                    p0.append(p1);
                    p0.append("]");
                    String p0 = p0.toString();
                    return p0;
                }
                int v2 = p0.getFirst();
                if (v2 == 10) {
                    String p0 = ((NoticeAttachment) p1).getTitle();
                    return p0;
                }
                int v2 = p0.getFirst();
                if (v2 == 11) {
                    RedPacketInfoV2 p0 = ((RedPacketAttachment) ((NoticeAttachment) p1)).getRedPacketInfo();
                    if (p0 == 0) {
                        StringBuilder p0 = new StringBuilder();
                        p0.append(R.string.gift);
                        String p1 = this.a.getString(R.string.msg_you_receive_red_package);
                        p0.append(p1);
                        p0.append("]");
                        String p0 = p0.toString();
                        return p0;
                    }
                    StringBuilder p1 = new StringBuilder();
                    p1.append(R.string.msg_you_receive_red_package);
                    String v1 = this.a.getString(R.string.msg_you_receive);
                    p1.append(v1);
                    String p0 = p0.getPacketName();
                    p1.append(p0);
                    String p0 = this.a.getString(R.string.msg_red_package);
                    p1.append(p0);
                    p1.append("]");
                    String p0 = p1.toString();
                    return p0;
                }
                int p1 = p0.getFirst();
                if (p1 == 13) {
                    StringBuilder p0 = new StringBuilder();
                    p0.append(R.string.msg_red_package);
                    String p1 = this.a.getString(R.string.msg_you_get_lucky);
                    p0.append(p1);
                    p0.append("]");
                    String p0 = p0.toString();
                    return p0;
                }
                int p1 = p0.getFirst();
                if (p1 == 157) {
                    StringBuilder p0 = new StringBuilder();
                    p0.append(R.string.msg_you_get_lucky);
                    String p1 = this.a.getString(R.string.room_invite);
                    p0.append(p1);
                    p0.append("]");
                    String p0 = p0.toString();
                    return p0;
                }
                int p0 = p0.getFirst();
                if (p0 == 158) {
                    StringBuilder p0 = new StringBuilder();
                    p0.append(R.string.room_invite);
                    Context p1 = RecentListFragment.V3(this.a);
                    String p1 = p1.getString(R.string.invite_guild_msg);
                    p0.append(p1);
                    p0.append("]");
                    String p0 = p0.toString();
                    return p0;
                    if ((p1 instanceof AudioAttachment) != 0) {
                        StringBuilder p0 = new StringBuilder();
                        p0.append(R.string.invite_guild_msg);
                        String p1 = this.a.getString(R.string.msg_type_audio);
                        p0.append(p1);
                        p0.append("]");
                        String p0 = p0.toString();
                        return p0;
                    }
                }
                return 0;
            }
        }

        public String getDigestOfTipMsg(com.netease.nimlib.sdk.msg.model.RecentContact p0) {
            return 0;
        }

        public void onItemClick(com.netease.nimlib.sdk.msg.model.RecentContact p0) {
            Context v0 = RecentListFragment.Q3(this.a);
            if (v0 != 0) {
                Context v0 = RecentListFragment.R3(this.a);
                if ((v0 instanceof RoomPersonalChatDialog) != 0) {
                    Context v0 = RecentListFragment.S3(this.a);
                    String p0 = p0.getContactId();
                    ((RoomPersonalChatDialog) v0).E1(p0);
                } else {
                    SessionTypeEnum v0 = p0.getSessionType();
                    if (v0 == SessionTypeEnum.Team) {
                        Context v0 = RecentListFragment.T3(this.a);
                        String p0 = p0.getContactId();
                        NimUIKit.startTeamSession(v0, p0);
                    } else {
                        SessionTypeEnum v0 = p0.getSessionType();
                        if (v0 == SessionTypeEnum.P2P) {
                            Context v0 = RecentListFragment.U3(this.a);
                            String p0 = p0.getContactId();
                            NimUIKit.startP2PSession(v0, p0);
                        }
                    }
                }
            }
        }

        public void onRecentContactsLoaded() {
            a.c(this);
        }

        public void onUnreadCountChange(int p0) {
            a.d(this, p0);
        }

    }
}
