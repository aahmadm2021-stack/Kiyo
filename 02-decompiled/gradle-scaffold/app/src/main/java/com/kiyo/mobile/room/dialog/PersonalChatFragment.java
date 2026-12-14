package com.kiyo.mobile.room.dialog;

import com.kiyo.mobile.R;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.presenter.IPersonalChatView;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.netease.nim.uikit.router.Router;
import com.netease.nim.uikit.session.SessionCustomization;
import com.netease.nim.uikit.session.actions.ImageAction;
import com.netease.nim.uikit.session.actions.SendGiftAction;
import com.netease.nim.uikit.session.activity.PersonalChatDelegate;
import com.netease.nim.uikit.session.constant.Extras;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.FragmentPrivateChatBinding;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.LetterInfo;
import com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;

@lf.b(PersonalChatPresenter.class)
public final class PersonalChatFragment extends BaseMvpFragment<IPersonalChatView, PersonalChatPresenter> implements IPersonalChatView, PersonalChatDelegate {
    public static final a i = new a(null);
    private MessageFragment a;
    private SessionCustomization b;
    private String c = "";
    private UserInfo d;
    private long e;
    private LaborInfo f;
    private IMMessage g;
    private FragmentPrivateChatBinding h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final PersonalChatFragment a() {
            return new PersonalChatFragment();
        }

        private a() {
        }
    }

    private final void E5() {
        UserInfo userInfo = this.d;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null) {
                getMvpPresenter().getLaborCenterInfo(this.e);
                return;
            }
        }
        getMvpPresenter().getLaborCenterAnchorInfo(this.e);
    }

    public static final void F5(PersonalChatFragment personalChatFragment, View view) {
        personalChatFragment.getMvpPresenter().praiseByUid(personalChatFragment.c);
    }

    private final void G5() {
        String userTitleName = UserInfoHelper.getUserTitleName(this.c, SessionTypeEnum.P2P);
        RoomPersonalChatDialog roomPersonalChatDialog = this.mContext;
        RoomPersonalChatDialog roomPersonalChatDialog2 = roomPersonalChatDialog instanceof RoomPersonalChatDialog ? roomPersonalChatDialog : null;
        if (roomPersonalChatDialog2 != null) {
            roomPersonalChatDialog2.B1(userTitleName);
        }
    }

    @Override // com.netease.nim.uikit.presenter.IPersonalChatView
    public void checkUserOperationResult(boolean z, String str) {
        MessageFragment messageFragment = this.a;
        if (messageFragment != null) {
            messageFragment.setDisableSend(z, str);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.r.h(layoutInflater, "inflater");
        FragmentPrivateChatBinding fragmentPrivateChatBindingInflate = FragmentPrivateChatBinding.inflate(layoutInflater, viewGroup, false);
        this.h = fragmentPrivateChatBindingInflate;
        View root = fragmentPrivateChatBindingInflate.getRoot();
        kotlin.jvm.internal.r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_private_chat;
    }

    public void initiate() {
        this.e = CoreManager.getCore(IAuthCore.class).getCurrentUid();
        if (CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(this.e) == null) {
            CoreManager.getCore(IUserCore.class).requestUserInfo(this.e);
        } else {
            E5();
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new ImageAction());
        arrayList.add(new SendGiftAction());
        SessionCustomization sessionCustomization = new SessionCustomization();
        sessionCustomization.actions = arrayList;
        sessionCustomization.withSticker = true;
        this.b = sessionCustomization;
        arguments.putSerializable(Extras.EXTRA_CUSTOMIZATION, sessionCustomization);
        arguments.putSerializable("type", SessionTypeEnum.P2P);
        MessageFragment messageFragment = new MessageFragment();
        messageFragment.setArguments(arguments);
        messageFragment.setContainerId(R.id.fl_room_msg_container);
        this.a = messageFragment;
        androidx.fragment.app.e0 e0VarO = getChildFragmentManager().o();
        kotlin.jvm.internal.r.g(e0VarO, "beginTransaction(...)");
        MessageFragment messageFragment2 = this.a;
        kotlin.jvm.internal.r.e(messageFragment2);
        e0VarO.s(R.id.fl_room_msg_container, messageFragment2).j();
        G5();
        if (!RobotChecker.isRobotUid(this.c)) {
            getMvpPresenter().checkAttentionByUid(this.c);
        }
        NimUIKit.INSTANCE.set_delegate(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 10002 && i3 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("phoneNumber");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String str = stringExtra;
            int intExtra = intent.getIntExtra("tagId", 0);
            IMMessage iMMessage = this.g;
            if (iMMessage != null) {
                AgencyInviteAttachment attachment = iMMessage.getAttachment();
                kotlin.jvm.internal.r.f(attachment, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment");
                AgencyInviteAttachment agencyInviteAttachment = attachment;
                PersonalChatPresenter mvpPresenter = getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.joinAgency(agencyInviteAttachment.getLaborUnionId(), str, intExtra, iMMessage);
                }
            }
        }
        super.onActivityResult(i2, i3, intent);
        MessageFragment messageFragment = this.a;
        if (messageFragment != null) {
            messageFragment.onActivityResult(i2, i3, intent);
        }
        SessionCustomization sessionCustomization = this.b;
        if (sessionCustomization != null) {
            sessionCustomization.onActivityResult(getActivity(), i2, i3, intent);
        }
    }

    @Override // com.netease.nim.uikit.presenter.IPersonalChatView
    public void onGetAttentionByUidState(NimAttentionInfo nimAttentionInfo) {
        kotlin.jvm.internal.r.h(nimAttentionInfo, "attentionInfo");
        FragmentPrivateChatBinding fragmentPrivateChatBinding = null;
        if (nimAttentionInfo.isLike()) {
            FragmentPrivateChatBinding fragmentPrivateChatBinding2 = this.h;
            if (fragmentPrivateChatBinding2 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentPrivateChatBinding2 = null;
            }
            fragmentPrivateChatBinding2.groupAttention.setVisibility(8);
            FragmentPrivateChatBinding fragmentPrivateChatBinding3 = this.h;
            if (fragmentPrivateChatBinding3 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentPrivateChatBinding3 = null;
            }
            SVGAExtKt.release$default(fragmentPrivateChatBinding3.svgaWave, false, 1, (Object) null);
            return;
        }
        FragmentPrivateChatBinding fragmentPrivateChatBinding4 = this.h;
        if (fragmentPrivateChatBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentPrivateChatBinding4 = null;
        }
        fragmentPrivateChatBinding4.groupAttention.setVisibility(0);
        if (nimAttentionInfo.isOnline()) {
            FragmentPrivateChatBinding fragmentPrivateChatBinding5 = this.h;
            if (fragmentPrivateChatBinding5 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                fragmentPrivateChatBinding = fragmentPrivateChatBinding5;
            }
            SVGAImageView.q(fragmentPrivateChatBinding.svgaWave, "onlineState/microredwave.svga", (com.opensource.svgaplayer.d) null, (vh.l) null, (vh.l) null, 14, (Object) null);
            return;
        }
        FragmentPrivateChatBinding fragmentPrivateChatBinding6 = this.h;
        if (fragmentPrivateChatBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentPrivateChatBinding6 = null;
        }
        FragmentPrivateChatBinding fragmentPrivateChatBinding7 = fragmentPrivateChatBinding6.svgaWave;
        fragmentPrivateChatBinding = fragmentPrivateChatBinding7.m() ? fragmentPrivateChatBinding7 : null;
        if (fragmentPrivateChatBinding != null) {
            fragmentPrivateChatBinding.M();
            fragmentPrivateChatBinding.L(50.0d, false);
        }
    }

    @Override // com.netease.nim.uikit.presenter.IPersonalChatView
    public void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        this.f = laborInfo;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        String string;
        String str = "";
        if (bundle != null && (string = bundle.getString(Extras.EXTRA_ACCOUNT, "")) != null) {
            str = string;
        }
        this.c = str;
    }

    @Override // com.netease.nim.uikit.presenter.IPersonalChatView
    public void onPraiseByUidResult() {
        FragmentPrivateChatBinding fragmentPrivateChatBinding = this.h;
        FragmentPrivateChatBinding fragmentPrivateChatBinding2 = null;
        if (fragmentPrivateChatBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentPrivateChatBinding = null;
        }
        fragmentPrivateChatBinding.groupAttention.setVisibility(8);
        FragmentPrivateChatBinding fragmentPrivateChatBinding3 = this.h;
        if (fragmentPrivateChatBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            fragmentPrivateChatBinding2 = fragmentPrivateChatBinding3;
        }
        SVGAImageView sVGAImageView = fragmentPrivateChatBinding2.svgaWave;
        sVGAImageView.M();
        sVGAImageView.j();
        getMvpPresenter().checkUserOperation(this.c);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null && userInfo.getUid() == this.e) {
            this.d = userInfo;
            E5();
        }
    }

    public void onResume() {
        super.onResume();
        getMvpPresenter().checkUserOperation(this.c);
    }

    public void onSetListener() {
        FragmentPrivateChatBinding fragmentPrivateChatBinding = this.h;
        if (fragmentPrivateChatBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentPrivateChatBinding = null;
        }
        fragmentPrivateChatBinding.tvAttention.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.a
            public final void onClick(View view) {
                PersonalChatFragment.F5(this.a, view);
            }
        });
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateCLickTranslate(IMMessage iMMessage, String str) {
        kotlin.jvm.internal.r.h(iMMessage, DualStackEventExtension.KEY_MESSAGE);
        kotlin.jvm.internal.r.h(str, "content");
        getMvpPresenter().getGoogleTranslate(iMMessage, str);
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateCheckSendImage(int i2) {
        getMvpPresenter().checkMessageImagePermission(i2, this.c);
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateClickThankLetter(LetterInfo letterInfo) {
        kotlin.jvm.internal.r.h(letterInfo, "letterInfo");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Router.showLetterDetailDialog(activity, letterInfo);
        }
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateEnterAgency(long j) {
        Context context = this.mContext;
        kotlin.jvm.internal.r.g(context, "mContext");
        Router.startCommonWebViewActivity(context, BaseUrl.getAnchorAuthenticationUrl());
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateInputPanel(View view, String str) {
        getMvpPresenter().getCheckBlacklist(view, str);
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateInviteAgencySelected(long j, String str, IMMessage iMMessage) {
        kotlin.jvm.internal.r.h(str, "laborUnionName");
        kotlin.jvm.internal.r.h(iMMessage, Extras.EXTRA_ANCHOR);
        LaborInfo laborInfo = this.f;
        if (laborInfo != null) {
            if (laborInfo.getId() == j) {
                getMvpPresenter().updateIMMessage(iMMessage, 1);
                return;
            } else {
                getMvpPresenter().updateIMMessage(iMMessage, 2);
                return;
            }
        }
        Activity activity = getActivity();
        if (activity != null) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                activity = null;
            }
            if (activity != null) {
                this.g = iMMessage;
                Router.startJoinAgencyActivity(activity, str);
            }
        }
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateSendGift() {
        Long lT;
        String str = this.c;
        long jLongValue = (str == null || (lT = kotlin.text.q.t(str)) == null) ? 0L : lT.longValue();
        if (jLongValue > 0) {
            Context context = this.mContext;
            kotlin.jvm.internal.r.g(context, "mContext");
            Router.startSendGiftActivity(context, jLongValue);
        }
    }

    @Override // com.netease.nim.uikit.session.activity.PersonalChatDelegate
    public void personalChatDelegateTextOperation(View view, String str, String str2) {
        getMvpPresenter().checkUserOperation(view, str, str2, "send_text");
    }

    @Override // com.netease.nim.uikit.presenter.IPersonalChatView
    public void refreshLocalMessageList() {
        MessageFragment messageFragment = this.a;
        if (messageFragment != null) {
            messageFragment.refreshMessageList();
        }
    }
}