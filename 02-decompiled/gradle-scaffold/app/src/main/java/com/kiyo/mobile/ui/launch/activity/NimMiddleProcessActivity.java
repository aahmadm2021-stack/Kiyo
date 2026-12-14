package com.kiyo.mobile.ui.launch.activity;

import android.content.Intent;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.other.o;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.databinding.LayoutTransparentBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.bean.im.OpenRoomNotiAttachment;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.y;

public final class NimMiddleProcessActivity extends BaseMvvmActivity<LayoutTransparentBinding> {
    public static final a a = new a((k) null);

    private final void e1() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT") : null;
        List list = y.l(serializableExtra) ? (List) serializableExtra : null;
        if (list == null || tf.a.a(list)) {
            return;
        }
        IMMessage iMMessage = (IMMessage) list.get(list.size() - 1);
        if (iMMessage.getMsgType() != MsgTypeEnum.custom) {
            i1(iMMessage);
        } else {
            if (iMMessage.getAttachment() == null || !(iMMessage.getAttachment() instanceof CustomAttachment)) {
                return;
            }
            MsgAttachment attachment = iMMessage.getAttachment();
            r.f(attachment, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.CustomAttachment");
            f1((CustomAttachment) attachment);
        }
    }

    private final void f1(CustomAttachment customAttachment) {
        if (customAttachment.getFirst() != 6) {
            LogUtil.d("NimMiddleProcessActivity", "parseCustomAttachment >> first : " + customAttachment.getFirst());
            return;
        }
        OpenRoomNotiAttachment openRoomNotiAttachment = null;
        OpenRoomNotiAttachment openRoomNotiAttachment2 = customAttachment instanceof OpenRoomNotiAttachment ? (OpenRoomNotiAttachment) customAttachment : null;
        if (openRoomNotiAttachment2 != null) {
            if (openRoomNotiAttachment2.getUid() > 0 && openRoomNotiAttachment2.getRoomType() > 0) {
                openRoomNotiAttachment = openRoomNotiAttachment2;
            }
            if (openRoomNotiAttachment != null) {
                o.m(this, openRoomNotiAttachment.getUid(), openRoomNotiAttachment.getRoomType(), (String) null, 0, false, 56, (Object) null);
            }
        }
    }

    private final void g1(IMMessage iMMessage) {
        NimUIKit.startP2PSession(this, iMMessage.getSessionId());
    }

    private final void i1(IMMessage iMMessage) {
        SessionTypeEnum sessionType = iMMessage.getSessionType();
        int i2 = sessionType == null ? -1 : b.a[sessionType.ordinal()];
        if (i2 == 1) {
            g1(iMMessage);
            return;
        }
        if (i2 == 2) {
            NimUIKit.startTeamSession(this, iMMessage.getSessionId());
            return;
        }
        LogUtil.d("NimMiddleProcessActivity", "parseNormalSession >> sessionType : " + iMMessage.getSessionType());
    }

    public Class getBindingClass() {
        return LayoutTransparentBinding.class;
    }

    public void initiate() {
        e1();
        finish();
    }
}