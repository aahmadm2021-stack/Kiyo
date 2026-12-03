package com.kiyo.mobile.ui.launch.activity;

import android.app.Activity;
import android.content.Intent;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.other.p;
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
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.t;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/base/BaseMvvmActivity<Lcom/tongdaxing/erban/databinding/LayoutTransparentBinding;>;
public final class NimMiddleProcessActivity extends com.tongdaxing.xchat_core.base.BaseMvvmActivity {
    public static final com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity$a a;

    static {
        NimMiddleProcessActivity$a v0 = new NimMiddleProcessActivity$a(0);
        NimMiddleProcessActivity.a = v0;
    }

    public NimMiddleProcessActivity() {
        super();
    }

    private final void i1() {
        Intent v0 = this.getIntent();
        if (v0 != 0) {
            Serializable v0 = v0.getSerializableExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT");
        } else {
        }
        boolean v2 = a0.f(0);
        if (v2 != 0) {
        }
        if (((List) 0) != 0) {
            boolean v0 = a.a(((List) 0));
            if (v0 != 0) {
                return;
            }
            int v0 = ((List) 0).size();
            Object v0 = ((List) 0).get((v0 + -1));
            MsgTypeEnum v1 = ((IMMessage) v0).getMsgType();
            if (v1 == MsgTypeEnum.custom) {
                MsgAttachment v1 = ((IMMessage) v0).getAttachment();
                if (v1 != 0) {
                    MsgAttachment v1 = ((IMMessage) v0).getAttachment();
                    if ((v1 instanceof CustomAttachment) == 0) {
                    } else {
                        MsgAttachment v0 = ((IMMessage) v0).getAttachment();
                        t.d(v0, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.CustomAttachment");
                        this.k1(((CustomAttachment) v0));
                    } else {
                        return;
                        this.n1(((CustomAttachment) v0));
                    }
                }
            }
        }
    }

    private final void k1(com.tongdaxing.xchat_core.bean.im.CustomAttachment p0) {
        int v0 = p0.getFirst();
        if (v0 == 6) {
            if ((p0 instanceof OpenRoomNotiAttachment) != 0) {
            } else {
            }
            if (0 != 0) {
                long v2 = 0.getUid();
                if (Double.compare(v2, 0) > 0) {
                    int v0 = 0.getRoomType();
                    if (v0 > 0) {
                    } else {
                    }
                    if (0 != 0) {
                    }
                    if (0 != 0) {
                        long v3 = 0.getUid();
                        int v5 = 0.getRoomType();
                        String v6 = 0.getAvatar();
                        p.n(this, v3, 0, v5, v6, 0, 0, 48, 0);
                        int p0 = 0.getFirst();
                        StringBuilder v0 = new StringBuilder();
                        v0.append("parseCustomAttachment >> first : ");
                        v0.append(p0);
                        String p0 = v0.toString();
                        LogUtil.d("NimMiddleProcessActivity", p0);
                    }
                }
            }
        }
    }

    private final void l1(com.netease.nimlib.sdk.msg.model.IMMessage p0) {
        String p0 = p0.getSessionId();
        NimUIKit.startP2PSession(this, p0);
    }

    private final void n1(com.netease.nimlib.sdk.msg.model.IMMessage p0) {
        SessionTypeEnum v0 = p0.getSessionType();
        if (v0 == 0) {
        } else {
            int v0 = -1.ordinal();
        }
        if (NimMiddleProcessActivity$b.a[v0] != 1) {
            if (NimMiddleProcessActivity$b.a[v0] != 2) {
                SessionTypeEnum p0 = p0.getSessionType();
                StringBuilder v0 = new StringBuilder();
                v0.append("parseNormalSession >> sessionType : ");
                v0.append(p0);
                String p0 = v0.toString();
                LogUtil.d("NimMiddleProcessActivity", p0);
            } else {
                String p0 = p0.getSessionId();
                NimUIKit.startTeamSession(this, p0);
                this.l1(p0);
            }
        }
    }

    public Class getBindingClass() {
        return LayoutTransparentBinding.class;
    }

    public void initiate() {
        this.i1();
        this.finish();
    }

    // === Inner / Anonymous Class: NimMiddleProcessActivity$a ===
    // Source file: SourceFile
    public final class NimMiddleProcessActivity$a {
        private NimMiddleProcessActivity$a() {
            super();
        }

        public NimMiddleProcessActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: NimMiddleProcessActivity$b ===
    // Source file: SourceFile
    public abstract class NimMiddleProcessActivity$b {
        public static final int[] a;

        static {
            SessionTypeEnum[] v0 = SessionTypeEnum.values();
            try {
                int v1 = SessionTypeEnum.P2P.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = SessionTypeEnum.Team.ordinal();
                    new int[][v0.length][v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    NimMiddleProcessActivity$b.a = new int[][v0.length];
                }
            }
        }

    }
}
