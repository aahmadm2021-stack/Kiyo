package com.kiyo.mobile.holder;

import android.view.View;
import android.widget.TextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.tongdaxing.xchat_core.UriProvider;

// Source file: SourceFile
public class MsgViewHolderLottery extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase implements android.view.View$OnClickListener {
    private android.widget.TextView content;

    public MsgViewHolderLottery(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    protected void bindContentView() {
        return;
    }

    protected int getContentResId() {
        return R.layout.layout_msg_view_holder_lottery;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.content);
        this.content = ((TextView) v0);
        ((TextView) v0).setOnClickListener(this);
    }

    public void onClick(android.view.View p0) {
        String v0 = UriProvider.getLotteryActivityPage();
        CommonWebViewActivity.start(this.context, v0);
    }

}