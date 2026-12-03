package com.kiyo.mobile.holder;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.uinfo.UserService;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.nimlib.sdk.uinfo.model.UserInfo;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.im.nim.SysMsgNewFansAttachment;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;

// Source file: SourceFile
public class MsgViewHolderNewFans extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase implements android.view.View$OnClickListener {
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView avatar;
    private android.view.View container;
    private androidx.appcompat.widget.AppCompatTextView nick;

    public MsgViewHolderNewFans(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        if (((SysMsgNewFansAttachment) v0) != 0) {
            String v1 = ((SysMsgNewFansAttachment) v0).getNick();
            boolean v1 = StringUtils.isEmpty(v1);
            if (v1 == 0) {
                String v2 = ((SysMsgNewFansAttachment) v0).getNick();
                this.nick.setText(v2);
                String v0 = ((SysMsgNewFansAttachment) v0).getAvatar();
                h.e(this.avatar, v0);
            } else {
                Object v1 = NIMClient.getService(UserService.class);
                long v2 = v0.getUid();
                String v0 = String.valueOf(v2, v3);
                NimUserInfo v0 = ((UserService) v1).getUserInfo(v0);
                if (v0 != 0) {
                    String v2 = v0.getName();
                    this.nick.setText(v2);
                    String v0 = v0.getAvatar();
                    h.e(this.avatar, v0);
                }
            }
            this.container.setOnClickListener(this);
        }
    }

    protected int getContentResId() {
        return R.layout.layout_msg_view_holder_new_fans;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.avatar);
        this.avatar = ((RecycledImageView) v0);
        View v0 = this.findViewById(R.id.tv_nick);
        this.nick = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.cl_container);
        this.container = v0;
    }

    public void onClick(android.view.View p0) {
        MsgAttachment p0 = this.message.getAttachment();
        if (((SysMsgNewFansAttachment) p0) != 0) {
            long v0 = ((SysMsgNewFansAttachment) p0).getUid();
            if (Double.compare(v0, 0) != 0) {
                long v1 = ((SysMsgNewFansAttachment) p0).getUid();
                UserInfoActivity.H3(this.context, v1, 0);
            }
        }
    }

}