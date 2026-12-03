package com.kiyo.mobile.room.dialog;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.common.fragment.TFragment;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.netease.nim.uikit.presenter.a;
import com.netease.nim.uikit.router.Router;
import com.netease.nim.uikit.session.SessionCustomization;
import com.netease.nim.uikit.session.actions.ImageAction;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.FragmentPrivateChatBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import e9.b;
import java.util.ArrayList;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/netease/nim/uikit/presenter/IPersonalChatView;Lcom/netease/nim/uikit/presenter/PersonalChatPresenter;>;Lcom/netease/nim/uikit/presenter/IPersonalChatView;Lcom/netease/nim/uikit/session/activity/PersonalChatDelegate;
@b("Lcom/netease/nim/uikit/presenter/PersonalChatPresenter;")
public final class PersonalChatFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.netease.nim.uikit.presenter.IPersonalChatView, com.netease.nim.uikit.session.activity.PersonalChatDelegate {
    public static final com.kiyo.mobile.room.dialog.PersonalChatFragment$a e;
    private com.netease.nim.uikit.session.fragment.MessageFragment a;
    private com.netease.nim.uikit.session.SessionCustomization b;
    private String c;
    private com.tongdaxing.erban.databinding.FragmentPrivateChatBinding d;

    static {
        PersonalChatFragment$a v0 = new PersonalChatFragment$a(0);
        PersonalChatFragment.e = v0;
    }

    public PersonalChatFragment() {
        super();
        this.c = "";
    }

    public static void P3(com.kiyo.mobile.room.dialog.PersonalChatFragment p0, android.view.View p1) {
        PersonalChatFragment.S3(p0, p1);
    }

    public static void Q3(com.kiyo.mobile.room.dialog.PersonalChatFragment p0, long p1, com.netease.nimlib.sdk.msg.model.IMMessage p2) {
        PersonalChatFragment.T3(p0, p1, p2, p3);
    }

    public static final com.tongdaxing.erban.databinding.FragmentPrivateChatBinding R3(com.kiyo.mobile.room.dialog.PersonalChatFragment p0) {
        return p0.d;
    }

    private static final void S3(com.kiyo.mobile.room.dialog.PersonalChatFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p1 = p0.getMvpPresenter();
        ((PersonalChatPresenter) p1).praiseByUid(p0.c);
    }

    private static final void T3(com.kiyo.mobile.room.dialog.PersonalChatFragment p0, long p1, com.netease.nimlib.sdk.msg.model.IMMessage p2) {
        t.f(p0, "this$0");
        t.f(p3, "$anchor");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((PersonalChatPresenter) p0).joinAgency(p1, p2, p3);
    }

    private final void U3() {
        String v0 = UserInfoHelper.getUserTitleName(this.c, SessionTypeEnum.P2P);
        if ((this.mContext instanceof RoomPersonalChatDialog) != 0) {
        } else {
        }
        if (0 != 0) {
            0.w1(v0);
        }
    }

    public void checkUserOperationResult(boolean p0, String p1) {
        if (this.a != 0) {
            this.a.setDisableSend(p0, p1);
        }
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentPrivateChatBinding p0 = FragmentPrivateChatBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public int getRootLayoutId() {
        return R.layout.fragment_private_chat;
    }

    public void initiate() {
        Bundle v0 = this.getArguments();
        if (v0 == 0) {
            Bundle v0 = new Bundle();
        }
        ArrayList v1 = new ArrayList(1);
        ImageAction v3 = new ImageAction();
        v1.add(v3);
        SessionCustomization v3 = new SessionCustomization();
        v3.actions = v1;
        v3.withSticker = 1;
        this.b = v3;
        v0.putSerializable("customization", v3);
        v0.putSerializable("type", SessionTypeEnum.P2P);
        MessageFragment v1 = new MessageFragment();
        v1.setArguments(v0);
        v1.setContainerId(R.id.fl_room_msg_container);
        this.a = v1;
        FragmentManager v1 = this.getChildFragmentManager();
        z v1 = v1.q();
        t.e(v1, "beginTransaction(...)");
        t.c(this.a);
        z v0 = v1.s(R.id.fl_room_msg_container, this.a);
        v0.j();
        this.U3();
        boolean v0 = RobotChecker.isRobotUid(this.c);
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((PersonalChatPresenter) v0).checkAttentionByUid(this.c);
        }
        NimUIKit.INSTANCE.set_delegate(this);
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        this.onActivityResult(p0, p1, p2);
        if (this.a != 0) {
            this.a.onActivityResult(p0, p1, p2);
        }
        if (this.b != 0) {
            FragmentActivity v1 = this.getActivity();
            this.b.onActivityResult(v1, p0, p1, p2);
        }
    }

    public void onGetAttentionByUidState(com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo p0) {
        t.f(p0, "attentionInfo");
        if (this.d == 0) {
            t.x("_binding");
        }
        boolean v2 = p0.isLike();
        if (v2 != 0) {
        } else {
        }
        0.groupAttention.setVisibility(0);
        PersonalChatFragment$b v0 = new PersonalChatFragment$b(this, p0);
        SVGAParserManager.decodeFromAssets$default("onlineState/microredwave.svga", v0, 0, 4, 0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            String p0 = p0.getString("account", "");
        } else {
        }
        if (0 == 0) {
        } else {
        }
        this.c = 0;
    }

    public void onPraiseByUidResult() {
        if (this.d == 0) {
            t.x("_binding");
        }
        0.groupAttention.setVisibility(8);
        if (this.d == 0) {
            t.x("_binding");
        }
        0.svgaWave.setVideoItem(0);
        0.svgaWave.k();
        0.svgaWave.B();
        0.svgaWave.clearAnimation();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PersonalChatPresenter) v0).checkUserOperation(this.c);
    }

    public void onResume() {
        this.onResume();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PersonalChatPresenter) v0).checkUserOperation(this.c);
    }

    public void onSetListener() {
        if (this.d == 0) {
            t.x("_binding");
        }
        e v1 = new e(this);
        0.attentionIv.setOnClickListener(v1);
    }

    public void personalChatDelegateCheckSendImage(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PersonalChatPresenter) v0).checkMessageImagePermission(p0, this.c);
    }

    public void personalChatDelegateEnterAgency(long p0) {
        t.e(this.mContext, "mContext");
        Router.startCommonWebViewActivity(this.mContext, BaseUrl.ANCHOR_AUTHENTICATION);
    }

    public void personalChatDelegateInputPanel(android.view.View p0, String p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PersonalChatPresenter) v0).getCheckBlacklist(p0, p1);
    }

    public void personalChatDelegateInviteAgencySelected(long p0, long p1, com.netease.nimlib.sdk.msg.model.IMMessage p2) {
        t.f(p4, "anchor");
        i p2 = this.getDialogManager();
        String p3 = this.getString(R.string.join_guild_tips);
        f v0 = new f(this, p0, p1, p4);
        p2.x(p3, 1, v0);
    }

    public void personalChatDelegateTextOperation(android.view.View p0, String p1, String p2) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PersonalChatPresenter) v0).checkUserOperation(p0, p1, p2, "send_text");
    }

    public void refreshLocalMessageList() {
        if (this.a != 0) {
            this.a.refreshMessageList();
        }
    }

    public void requestUserInfoResult(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        a.e(this, p0);
    }

    // === Inner / Anonymous Class: PersonalChatFragment$a ===
    // Source file: SourceFile
    public final class PersonalChatFragment$a {
        private PersonalChatFragment$a() {
            super();
        }

        public PersonalChatFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.PersonalChatFragment a() {
            PersonalChatFragment v0 = new PersonalChatFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PersonalChatFragment$b ===
    // Source file: SourceFile
    public final class PersonalChatFragment$b implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.dialog.PersonalChatFragment a;
        final com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo b;

        PersonalChatFragment$b(com.kiyo.mobile.room.dialog.PersonalChatFragment p0, com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            FragmentPrivateChatBinding v0 = PersonalChatFragment.R3(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.svgaWave.setVideoItem(p0);
            boolean p0 = this.b.isOnline();
            if (p0 != 0) {
                boolean p0 = 0.svgaWave.n();
                if (p0 == 0) {
                    0.svgaWave.w();
                    0.svgaWave.B();
                    0.svgaWave.A(1078525952, v2, 0);
                }
            }
        }

        public void onError() {
            return;
        }

    }
}
