package com.kiyo.mobile.holder;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.R;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.im.nim.NimGiftAttachment;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;

// Source file: SourceFile
public class MsgViewHolderGift extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase {
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView avatar;
    private androidx.appcompat.widget.AppCompatTextView giftName;
    private androidx.appcompat.widget.AppCompatTextView number;

    public MsgViewHolderGift(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        IBaseCore v1 = CoreManager.getCore(IGiftCore.class);
        GiftReceiveInfo v2 = ((NimGiftAttachment) v0).getGiftRecieveInfo();
        int v2 = v2.getGiftInfoId();
        GiftInfo v1 = ((IGiftCore) v1).findGiftInfoById(v2);
        if (v1 != 0) {
            String v3 = v1.getGiftUrl();
            h.l(this.avatar, v3);
            StringBuilder v3 = new StringBuilder();
            v3.append("X");
            GiftReceiveInfo v0 = ((NimGiftAttachment) v0).getGiftRecieveInfo();
            int v0 = v0.getGiftNum();
            v3.append(v0);
            String v0 = v3.toString();
            this.number.setText(v0);
            String v1 = v1.getGiftName();
            this.giftName.setText(v1);
        }
    }

    protected int getContentResId() {
        return R.layout.layout_msg_view_holder_gift;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.avatar);
        this.avatar = ((RecycledImageView) v0);
        View v0 = this.findViewById(R.id.gift_number);
        this.number = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.gift_name);
        this.giftName = ((AppCompatTextView) v0);
    }

}