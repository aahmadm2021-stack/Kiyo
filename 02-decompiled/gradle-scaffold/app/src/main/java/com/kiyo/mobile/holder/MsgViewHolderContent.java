package com.kiyo.mobile.holder;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;

// Source file: SourceFile
public class MsgViewHolderContent extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase implements android.view.View$OnClickListener {
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView bg;
    private android.widget.LinearLayout container;
    private androidx.appcompat.widget.AppCompatTextView desc;
    private androidx.appcompat.widget.AppCompatTextView title;

    public MsgViewHolderContent(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        String v1 = ((NoticeAttachment) v0).getPicUrl();
        boolean v1 = StringUtils.isEmpty(v1);
        if (v1 == 0) {
            this.bg.setVisibility(0);
            String v2 = ((NoticeAttachment) v0).getPicUrl();
            h.n(this.bg, v2);
        } else {
            this.bg.setVisibility(8);
        }
        String v2 = ((NoticeAttachment) v0).getTitle();
        this.title.setText(v2);
        String v0 = ((NoticeAttachment) v0).getDesc();
        this.desc.setText(v0);
        this.container.setOnClickListener(this);
    }

    protected int getContentResId() {
        return R.layout.layout_msg_view_holder_content;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.bg_image);
        this.bg = ((RecycledImageView) v0);
        View v0 = this.findViewById(R.id.title);
        this.title = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.desc);
        this.desc = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.layout);
        this.container = ((LinearLayout) v0);
    }

    public void onClick(android.view.View p0) {
        MsgAttachment p0 = this.message.getAttachment();
        String v0 = ((NoticeAttachment) p0).getWebUrl();
        boolean v0 = StringUtils.isEmpty(v0);
        if (v0 == 0) {
            String p0 = ((NoticeAttachment) p0).getWebUrl();
            CommonWebViewActivity.start(this.context, p0);
        }
    }

}