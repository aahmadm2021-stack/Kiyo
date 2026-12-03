package com.kiyo.mobile.holder;

import android.content.Context;
import android.content.res.Resources;
import android.util.ArrayMap;
import android.view.View;
import android.widget.TextView;
import androidx.collection.a;
import androidx.collection.g;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.R;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.session.panl.CheckUserBlacklistListener;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.im.NewUserWelfareAttachment;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import java.util.Map;

// Source file: SourceFile
public class MsgViewHolderNewUserWelfare extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase {
    private android.widget.TextView tvCarName;
    private android.widget.TextView tvContent;
    private android.widget.TextView tvStatus;

    public MsgViewHolderNewUserWelfare(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    static android.content.Context access$000(com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare p0) {
        return p0.context;
    }

    public static void f(com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare p0, android.view.View p1) {
        p0.lambda$bindContentView$0(p1);
    }

    static void g(com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare p0, boolean p1) {
        p0.refreshView(p1);
    }

    private void getCar() {
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        String v2 = String.valueOf(v2, v3);
        v0.put("uid", v2);
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        String v1 = ((IAuthCore) v1).getTicket();
        v0.put("ticket", v1);
        OkHttpManager v1 = OkHttpManager.getInstance();
        String v2 = UriProvider.getNewUserWelfare();
        MsgViewHolderNewUserWelfare$1 v3 = new MsgViewHolderNewUserWelfare$1(this);
        v1.getRequest(v2, v0, v3);
    }

    static void h(com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare p0, boolean p1) {
        p0.updateLocalState(p1);
    }

    private void lambda$bindContentView$0(android.view.View p0) {
        this.getCar();
    }

    private void refreshView(boolean p0) {
        if (p0 != 0) {
            this.tvStatus.setSelected(1);
            this.tvStatus.setTextColor(-5723992);
            Resources v0 = this.context.getResources();
            String v0 = v0.getString(R.string.already_received);
            this.tvStatus.setText(v0);
        } else {
            this.tvStatus.setSelected(0);
            this.tvStatus.setTextColor(-1);
            Resources v0 = this.context.getResources();
            String v0 = v0.getString(R.string.receive);
            this.tvStatus.setText(v0);
        }
    }

    private void updateLocalState(boolean p0) {
        a v0 = new a();
        Boolean p0 = Boolean.valueOf(p0);
        v0.put("status", p0);
        this.message.setLocalExtension(v0);
        Object p0 = NIMClient.getService(MsgService.class);
        ((MsgService) p0).updateIMMessage(this.message);
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        if (((NewUserWelfareAttachment) v0) == 0) {
            return;
        }
        String v2 = ((NewUserWelfareAttachment) v0).getMessage();
        this.tvContent.setText(v2);
        String v0 = ((NewUserWelfareAttachment) v0).getGiftCarName();
        this.tvCarName.setText(v0);
        Map v0 = this.message.getLocalExtension();
        if (v0 != 0) {
            boolean v2 = v0.containsKey("status");
            if (v2 != 0) {
                Object v0 = v0.get("status");
                boolean v0 = ((Boolean) v0).booleanValue();
                if (v0 != 0) {
                } else {
                }
                this.refreshView(0);
                e v1 = new e(this);
                this.tvStatus.setOnClickListener(v1);
            }
        }
    }

    protected int getContentResId() {
        return R.layout.layout_msg_view_holder_new_user_welfare;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.tv_content);
        this.tvContent = ((TextView) v0);
        View v0 = this.findViewById(R.id.tv_car_name);
        this.tvCarName = ((TextView) v0);
        View v0 = this.findViewById(R.id.tv_status);
        this.tvStatus = ((TextView) v0);
    }

    // === Inner / Anonymous Class: MsgViewHolderNewUserWelfare$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class MsgViewHolderNewUserWelfare$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare this$0;

        MsgViewHolderNewUserWelfare$1(com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            ToastUtils.s(p1);
            if (p0 == 1456) {
                MsgViewHolderNewUserWelfare.g(this.this$0, 1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            MsgViewHolderNewUserWelfare.h(this.this$0, 1);
            MsgViewHolderNewUserWelfare.g(this.this$0, 1);
            CheckUserBlacklistListener p0 = NimUIKit.getCheckUserBlacklistListener();
            if (p0 != 0) {
                CheckUserBlacklistListener p0 = NimUIKit.getCheckUserBlacklistListener();
                Context p1 = MsgViewHolderNewUserWelfare.access$000(this.this$0);
                String p1 = p1.getString(R.string.thanks_for_you);
                p0.onTxtOperationResult(p1);
            }
        }

    }
}
