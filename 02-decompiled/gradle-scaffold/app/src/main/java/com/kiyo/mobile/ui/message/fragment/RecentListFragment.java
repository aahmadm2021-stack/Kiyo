package com.kiyo.mobile.ui.message.fragment;

import com.kiyo.mobile.base.fragment.BaseFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.recent.RecentContactsCallback;
import com.netease.nim.uikit.recent.RecentContactsFragment;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_core.bean.im.RedPacketAttachment;
import com.tongdaxing.xchat_core.bean.redpacket.RedPacketInfoV2;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Domain Role Signals: redpacket
 */

public class RecentListFragment extends BaseFragment {
    private RecentContactsFragment g;

    class a implements RecentContactsCallback {
        a() {
        }

        @Override // com.netease.nim.uikit.recent.RecentContactsCallback
        public String getDigestOfAttachment(RecentContact recentContact, MsgAttachment msgAttachment) {
            if (!(msgAttachment instanceof CustomAttachment)) {
                if (!(msgAttachment instanceof AudioAttachment)) {
                    return null;
                }
                return "[" + RecentListFragment.this.getString(R.string.msg_type_audio) + "]";
            }
            CustomAttachment customAttachment = (CustomAttachment) msgAttachment;
            if (customAttachment.getFirst() == 6) {
                return RecentListFragment.this.getString(R.string.ta_online_tip);
            }
            if (customAttachment.getFirst() == 3) {
                return "[" + RecentListFragment.this.getString(R.string.gift) + "]";
            }
            if (customAttachment.getFirst() == 10) {
                return ((NoticeAttachment) msgAttachment).getTitle();
            }
            if (customAttachment.getFirst() == 11) {
                RedPacketInfoV2 redPacketInfo = ((RedPacketAttachment) msgAttachment).getRedPacketInfo();
                if (redPacketInfo == null) {
                    return "[" + RecentListFragment.this.getString(R.string.msg_you_receive_red_package) + "]";
                }
                return "[" + RecentListFragment.this.getString(R.string.msg_you_receive) + redPacketInfo.getPacketName() + RecentListFragment.this.getString(R.string.msg_red_package) + "]";
            }
            if (customAttachment.getFirst() == 13) {
                return "[" + RecentListFragment.this.getString(R.string.msg_you_get_lucky) + "]";
            }
            if (customAttachment.getFirst() == 157) {
                return "[" + RecentListFragment.this.getString(R.string.room_invite) + "]";
            }
            if (customAttachment.getFirst() != 158) {
                return null;
            }
            return "[" + ((BaseFragment) RecentListFragment.this).c.getString(R.string.invite_guild_msg) + "]";
        }

        @Override // com.netease.nim.uikit.recent.RecentContactsCallback
        public String getDigestOfTipMsg(RecentContact recentContact) {
            return null;
        }

        @Override // com.netease.nim.uikit.recent.RecentContactsCallback
        public void onItemClick(RecentContact recentContact) {
            if (((BaseFragment) RecentListFragment.this).c != null && (((BaseFragment) RecentListFragment.this).c instanceof RoomPersonalChatDialog)) {
                ((BaseFragment) RecentListFragment.this).c.H1(recentContact.getContactId());
            } else if (recentContact.getSessionType() == SessionTypeEnum.Team) {
                NimUIKit.startTeamSession(((BaseFragment) RecentListFragment.this).c, recentContact.getContactId());
            } else if (recentContact.getSessionType() == SessionTypeEnum.P2P) {
                NimUIKit.startP2PSession(((BaseFragment) RecentListFragment.this).c, recentContact.getContactId());
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseFragment
    public int getRootLayoutId() {
        return R.layout.fragment_recent_list;
    }

    public void initiate() {
        this.g.setCallback(new a());
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public void onCurrentUserInfoUpdate(UserInfo userInfo) {
        this.g.requestMessages();
    }

    public void onFindViews() {
        this.g = new RecentContactsFragment();
        getChildFragmentManager().o().s(R.id.recent_container, this.g).j();
    }

    public void onSetListener() {
    }
}