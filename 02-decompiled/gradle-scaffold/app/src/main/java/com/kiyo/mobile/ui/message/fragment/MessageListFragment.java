package com.kiyo.mobile.ui.message.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.h0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.message.PrivateChatListPresenter;
import com.kiyo.mobile.presenter.message.PrivateChatListView;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.message.activity.MessageSettingActivity;
import com.kiyo.mobile.ui.message.adapter.PrivateChatListAdapter;
import com.kiyo.mobile.ui.widget.theme.ThemeView;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.badger.Badger;
import com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.erban.databinding.FragmentNimRecentContactsBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginCore;
import com.tongdaxing.xchat_core.nim.cache.FriendDataCache;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoObservable;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.r;
import kotlin.q;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z0;
import vh.p;

@lf.b(PrivateChatListPresenter.class)
public final class MessageListFragment extends BaseMvpFragment<PrivateChatListView, PrivateChatListPresenter> implements PrivateChatListView, BaseQuickAdapter.OnItemClickListener, UserInfoObservable.UserInfoObserver, BaseQuickAdapter.OnItemLongClickListener {
    public static final a j = new a(null);
    private final kotlin.f a;
    private final kotlin.f b;
    private FragmentNimRecentContactsBinding c;
    private boolean d;
    private final Comparator e;
    private final Observer f;
    private final Observer g;
    private final b h;
    private final Observer i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public static /* synthetic */ MessageListFragment b(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return aVar.a(z);
        }

        public final MessageListFragment a(boolean z) {
            MessageListFragment messageListFragment = new MessageListFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_PREVIEW", z);
            messageListFragment.setArguments(bundle);
            return messageListFragment;
        }

        private a() {
        }
    }

    public static final class b implements FriendDataCache.FriendDataChangedObserver {
        b() {
        }

        public void onAddUserToBlackList(List list) {
            MessageListFragment.this.refreshMessages(false);
        }

        public void onAddedOrUpdatedFriends(List list) {
            MessageListFragment.this.refreshMessages(false);
        }

        public void onDeletedFriends(List list) {
            MessageListFragment.this.refreshMessages(false);
        }

        public void onRemoveUserFromBlackList(List list) {
            MessageListFragment.this.refreshMessages(false);
        }
    }

    @kotlin.coroutines.jvm.internal.d(c = "com.kiyo.mobile.ui.message.fragment.MessageListFragment$requestMessages$1", f = "MessageListFragment.kt", l = {286}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        @kotlin.coroutines.jvm.internal.d(c = "com.kiyo.mobile.ui.message.fragment.MessageListFragment$requestMessages$1$1", f = "MessageListFragment.kt", l = {}, m = "invokeSuspend")
        static final class C٠٠٢٠1 extends SuspendLambda implements p {
            final /* synthetic */ List<RecentContact> $result;
            int label;
            final /* synthetic */ MessageListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C٠٠٢٠1(MessageListFragment messageListFragment, List<RecentContact> list, kotlin.coroutines.e<? super C٠٠٢٠1> eVar) {
                super(2, eVar);
                this.this$0 = messageListFragment;
                this.$result = list;
            }

            public final kotlin.coroutines.e<q> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C٠٠٢٠1(this.this$0, this.$result, eVar);
            }

            public final Object invokeSuspend(Object obj) throws IllegalStateException {
                kotlin.coroutines.intrinsics.a.f();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.k.b(obj);
                this.this$0.Y5().clear();
                List<RecentContact> list = this.$result;
                if (list != null && !list.isEmpty()) {
                    kotlin.coroutines.jvm.internal.a.a(this.this$0.Y5().addAll(this.$result));
                }
                this.this$0.refreshMessages(true);
                return q.a;
            }

            public final Object invoke(n0 n0Var, kotlin.coroutines.e<? super q> eVar) {
                return create(n0Var, eVar).invokeSuspend(q.a);
            }
        }

        AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        public final kotlin.coroutines.e<q> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return MessageListFragment.this.new AnonymousClass1(eVar);
        }

        public final Object invokeSuspend(Object obj) throws IllegalStateException {
            Object objF = kotlin.coroutines.intrinsics.a.f();
            int i = this.label;
            if (i == 0) {
                kotlin.k.b(obj);
                List listQueryRecentContactsBlock = ((MsgService) NIMClient.getService(MsgService.class)).queryRecentContactsBlock();
                c2 c2VarC = z0.c();
                C٠٠٢٠1 r3 = new C٠٠٢٠1(MessageListFragment.this, listQueryRecentContactsBlock, null);
                this.label = 1;
                if (kotlinx.coroutines.h.g(c2VarC, r3, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.k.b(obj);
            }
            return q.a;
        }

        public final Object invoke(n0 n0Var, kotlin.coroutines.e<? super q> eVar) {
            return create(n0Var, eVar).invokeSuspend(q.a);
        }
    }

    public MessageListFragment() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.ui.message.fragment.d
            public final Object invoke() {
                return MessageListFragment.R5();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.b = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.ui.message.fragment.e
            public final Object invoke() {
                return MessageListFragment.O5(this.a);
            }
        });
        this.e = new Comparator() { // from class: com.kiyo.mobile.ui.message.fragment.f
            public final int compare(Object obj, Object obj2) {
                return MessageListFragment.P5((RecentContact) obj, (RecentContact) obj2);
            }
        };
        this.f = new g(this);
        this.g = new h(this);
        this.h = new b();
        this.i = new i(this);
    }

    public static final PrivateChatListAdapter O5(MessageListFragment messageListFragment) {
        return new PrivateChatListAdapter(messageListFragment.Y5());
    }

    public static final int P5(RecentContact recentContact, RecentContact recentContact2) {
        long tag = (recentContact != null ? recentContact.getTag() : 0L) - (recentContact2 != null ? recentContact2.getTag() : 0L);
        if (tag != 0) {
            return tag > 0 ? -1 : 1;
        }
        long time = (recentContact != null ? recentContact.getTime() : 0L) - (recentContact2 != null ? recentContact2.getTime() : 0L);
        if (time == 0) {
            return 0;
        }
        return time > 0 ? -1 : 1;
    }

    public static final void Q5(MessageListFragment messageListFragment, RecentContact recentContact) {
        if (recentContact == null) {
            messageListFragment.Y5().clear();
            messageListFragment.refreshMessages(true);
            return;
        }
        Iterator it = messageListFragment.Y5().iterator();
        r.g(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            r.g(next, "next(...)");
            RecentContact recentContact2 = (RecentContact) next;
            if (TextUtils.equals(recentContact2.getContactId(), recentContact.getContactId()) && recentContact2.getSessionType() == recentContact.getSessionType()) {
                messageListFragment.Y5().remove(recentContact2);
                messageListFragment.refreshMessages(true);
                return;
            }
        }
    }

    public static final ArrayList R5() {
        return new ArrayList(0);
    }

    public static final void S5(MessageListFragment messageListFragment, List list) {
        r.e(list);
        messageListFragment.onRecentContactChanged(list);
    }

    public static final void T5(MessageListFragment messageListFragment, IMMessage iMMessage) {
        String uuid = iMMessage.getUuid();
        r.g(uuid, "getUuid(...)");
        int itemIndex = messageListFragment.getItemIndex(uuid);
        if (itemIndex < 0 || itemIndex >= messageListFragment.Y5().size()) {
            return;
        }
        Object obj = messageListFragment.Y5().get(itemIndex);
        r.g(obj, "get(...)");
        ((RecentContact) obj).setMsgStatus(iMMessage.getStatus());
        messageListFragment.refreshViewHolderByIndex(itemIndex);
    }

    private final void W5() {
        MsgService msgService = (MsgService) NIMClient.getService(MsgService.class);
        Iterator it = Y5().iterator();
        r.g(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            r.g(next, "next(...)");
            RecentContact recentContact = (RecentContact) next;
            if (!RobotChecker.isRobotUid(recentContact.getContactId())) {
                msgService.clearUnreadCount(recentContact.getContactId(), recentContact.getSessionType());
                msgService.deleteRecentContact2(recentContact.getContactId(), recentContact.getSessionType());
                msgService.clearChattingHistory(recentContact.getContactId(), recentContact.getSessionType());
            }
        }
        ArrayList arrayListY5 = Y5();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListY5) {
            if (RobotChecker.isRobotUid(((RecentContact) obj).getContactId())) {
                arrayList.add(obj);
            }
        }
        Y5().clear();
        Y5().addAll(arrayList);
        X5().setNewData(Y5());
    }

    private final PrivateChatListAdapter X5() {
        return (PrivateChatListAdapter) this.b.getValue();
    }

    public final ArrayList Y5() {
        return (ArrayList) this.a.getValue();
    }

    public static final void Z5(MessageListFragment messageListFragment, View view) {
        messageListFragment.startActivity(new Intent(messageListFragment.getContext(), MessageSettingActivity.class));
    }

    public static final void a6(final MessageListFragment messageListFragment, View view) {
        messageListFragment.getDialogManager().z(messageListFragment.getString(R.string.message_clear_all), true, new vf.g.c() { // from class: com.kiyo.mobile.ui.message.fragment.b
            public final void a() {
                MessageListFragment.b6(this.a);
            }
        });
    }

    private final void addTag(RecentContact recentContact, long j2) {
        recentContact.setTag(j2 | recentContact.getTag());
    }

    public static final void b6(MessageListFragment messageListFragment) {
        messageListFragment.W5();
        messageListFragment.toast(R.string.message_clear_success);
    }

    static /* synthetic */ void c6(MessageListFragment messageListFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        messageListFragment.registerObservers(z);
    }

    public static final void d6(MessageListFragment messageListFragment, int i, RecentContact recentContact) {
        MsgService msgService = (MsgService) NIMClient.getService(MsgService.class);
        msgService.clearUnreadCount(recentContact.getContactId(), recentContact.getSessionType());
        msgService.deleteRecentContact2(recentContact.getContactId(), recentContact.getSessionType());
        msgService.clearChattingHistory(recentContact.getContactId(), recentContact.getSessionType());
        PrivateChatListAdapter privateChatListAdapterX5 = messageListFragment.X5();
        List data = privateChatListAdapterX5.getData();
        r.g(data, "getData(...)");
        if (data.isEmpty() || i < 0 || i >= privateChatListAdapterX5.getData().size()) {
            privateChatListAdapterX5 = null;
        }
        if (privateChatListAdapterX5 != null) {
            privateChatListAdapterX5.remove(i);
        }
        if (messageListFragment.isAdded()) {
            messageListFragment.refreshMessages(true);
        }
    }

    public static final void e6(MessageListFragment messageListFragment, RecentContact recentContact) {
        if (messageListFragment.isTagSet(recentContact, 1L)) {
            messageListFragment.removeTag(recentContact, 1L);
        } else {
            messageListFragment.addTag(recentContact, 1L);
        }
        ((MsgService) NIMClient.getService(MsgService.class)).updateRecent(recentContact);
        messageListFragment.refreshMessages(false);
    }

    private final void f6(RecentContact recentContact) {
        if (recentContact.getSessionType() == SessionTypeEnum.Team) {
            Context context = this.mContext;
            r.g(context, "mContext");
            NimUIKit.startTeamSession(context, recentContact.getContactId());
        } else if (recentContact.getSessionType() == SessionTypeEnum.P2P) {
            Context context2 = this.mContext;
            r.g(context2, "mContext");
            NimUIKit.startP2PSession(context2, recentContact.getContactId());
        }
    }

    private final int getItemIndex(String str) {
        Iterator it = Y5().iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (TextUtils.equals(((RecentContact) it.next()).getRecentMessageId(), str)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    private final boolean isTagSet(RecentContact recentContact, long j2) {
        return (recentContact.getTag() & j2) == j2;
    }

    private final void onRecentContactChanged(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RecentContact recentContact = (RecentContact) it.next();
            Iterator it2 = Y5().iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                int i2 = i + 1;
                RecentContact recentContact2 = (RecentContact) it2.next();
                if (r.c(recentContact.getContactId(), recentContact2.getContactId()) && recentContact.getSessionType() == recentContact2.getSessionType()) {
                    break;
                } else {
                    i = i2;
                }
            }
            if (i >= 0) {
                Y5().remove(i);
            }
            Y5().add(recentContact);
        }
        refreshMessages(true);
    }

    public final void refreshMessages(boolean z) {
        sortRecentContacts(Y5());
        X5().setNewData(Y5());
        ArrayList arrayListY5 = Y5();
        if (arrayListY5 == null || arrayListY5.isEmpty()) {
            showNoData(R.drawable.icon_message_list_empty, getString(R.string.no_recent_message));
        } else {
            hideStatus();
        }
        if (z) {
            Iterator it = Y5().iterator();
            r.g(it, "iterator(...)");
            int unreadCount = 0;
            while (it.hasNext()) {
                Object next = it.next();
                r.g(next, "next(...)");
                unreadCount += ((RecentContact) next).getUnreadCount();
            }
            Badger.updateBadgerCount(unreadCount);
        }
    }

    private final void refreshViewHolderByIndex(int i) {
        X5().notifyItemChanged(i);
    }

    private final void registerObservers(boolean z) {
        if (z) {
            CoreManager.addClient(this);
        } else {
            CoreManager.removeClient(this);
        }
        MsgServiceObserve msgServiceObserve = (MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class);
        msgServiceObserve.observeRecentContact(this.i, z);
        msgServiceObserve.observeMsgStatus(this.f, z);
        msgServiceObserve.observeRecentContactDeleted(this.g, z);
        FriendDataCache.getInstance().registerFriendDataChangedObserver(this.h, z);
        if (z) {
            UserInfoHelper.registerObserver(this);
        } else {
            UserInfoHelper.unregisterObserver(this);
        }
    }

    private final void removeTag(RecentContact recentContact, long j2) {
        recentContact.setTag((~j2) & recentContact.getTag());
    }

    private final void requestMessages() {
        if (Y5().isEmpty()) {
            showLoading();
            AccountInfo currentAccountInfo = DemoCache.readCurrentAccountInfo();
            r.g(currentAccountInfo, "readCurrentAccountInfo(...)");
            if (NIMClient.getStatus() != StatusCode.LOGINED || !r.c(NIMClient.getCurrentAccount(), String.valueOf(currentAccountInfo.getUid()))) {
                CoreManager.getCore(INetEaseLoginCore.class).login(String.valueOf(currentAccountInfo.getUid()), String.valueOf(currentAccountInfo.getNetEaseToken()));
                return;
            }
            c0 viewLifecycleOwner = getViewLifecycleOwner();
            r.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.h.d(d0.a(viewLifecycleOwner), z0.b(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
        }
    }

    private final void showLongClickMenu(final RecentContact recentContact, final int i) {
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.mContext);
        customAlertDialog.setTitle(UserInfoHelper.getUserTitleName(recentContact.getContactId(), recentContact.getSessionType()));
        customAlertDialog.addItem(getString(R.string.main_msg_list_delete_chatting), new CustomAlertDialog.onSeparateItemClickListener() { // from class: com.kiyo.mobile.ui.message.fragment.j
            @Override // com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog.onSeparateItemClickListener
            public final void onClick() {
                MessageListFragment.d6(this.a, i, recentContact);
            }
        });
        customAlertDialog.addItem(getString(isTagSet(recentContact, 1L) ? R.string.main_msg_list_clear_sticky_on_top : R.string.main_msg_list_sticky_on_top), new CustomAlertDialog.onSeparateItemClickListener() { // from class: com.kiyo.mobile.ui.message.fragment.k
            @Override // com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog.onSeparateItemClickListener
            public final void onClick() {
                MessageListFragment.e6(this.a, recentContact);
            }
        });
        customAlertDialog.show();
    }

    private final void sortRecentContacts(List list) {
        if (list.isEmpty()) {
            return;
        }
        Collections.sort(list, this.e);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBindingInflate = FragmentNimRecentContactsBinding.inflate(layoutInflater, viewGroup, false);
        this.c = fragmentNimRecentContactsBindingInflate;
        View root = fragmentNimRecentContactsBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_nim_recent_contacts;
    }

    public void initiate() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        RecyclerView recyclerView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.c;
        ConstraintLayout.b bVar = (ConstraintLayout.b) ((fragmentNimRecentContactsBinding == null || (appCompatTextView2 = fragmentNimRecentContactsBinding.tvTitle) == null) ? null : appCompatTextView2.getLayoutParams());
        if (bVar != null) {
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = com.juxiao.androidx.widget.f.f(h0.a());
        }
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding2 = this.c;
        if (fragmentNimRecentContactsBinding2 != null && (appCompatTextView = fragmentNimRecentContactsBinding2.tvTitle) != null) {
            appCompatTextView.setLayoutParams(bVar);
        }
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding3 = this.c;
        if (fragmentNimRecentContactsBinding3 != null && (recyclerView = fragmentNimRecentContactsBinding3.recyclerView) != null) {
            Context context = this.mContext;
            r.g(context, "mContext");
            recyclerView.setLayoutManager(new NoBugLinearLayoutManager(context, 0, false, 6, null));
            DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
            DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
            if (defaultItemAnimator != null) {
                defaultItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(X5());
        }
        if (!this.d) {
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding4 = this.c;
            if (fragmentNimRecentContactsBinding4 != null && (appCompatImageView2 = fragmentNimRecentContactsBinding4.ivMsgClean) != null) {
                appCompatImageView2.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.message.fragment.a
                    public final void onClick(View view) {
                        MessageListFragment.a6(this.a, view);
                    }
                });
            }
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding5 = this.c;
            if (fragmentNimRecentContactsBinding5 != null && (appCompatImageView = fragmentNimRecentContactsBinding5.ivMsgSet) != null) {
                appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.message.fragment.c
                    public final void onClick(View view) {
                        MessageListFragment.Z5(this.a, view);
                    }
                });
            }
            X5().setOnItemLongClickListener(this);
            X5().setOnItemClickListener(this);
        }
        c6(this, false, 1, null);
    }

    @Override // com.kiyo.mobile.presenter.message.PrivateChatListView
    public void onCheckBlacklist(boolean z, RecentContact recentContact) {
        if (z) {
            toast(getString(R.string.already_on_blacklist));
        } else if (recentContact != null) {
            f6(recentContact);
        }
    }

    @Override // com.kiyo.mobile.presenter.message.PrivateChatListView
    public void onCheckBlacklistFailed(String str) {
        toast(str);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        this.c = null;
        registerObservers(false);
        super.onDestroyView();
    }

    public void onFindViews() {
        ThemeView themeView;
        super.onFindViews();
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.c;
        if (fragmentNimRecentContactsBinding == null || (themeView = fragmentNimRecentContactsBinding.themeHead) == null) {
            return;
        }
        themeView.setPreview(this.d);
    }

    public void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        if (z) {
            return;
        }
        requestMessages();
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onImLoginSuccess(LoginInfo loginInfo) {
        requestMessages();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.d = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecentContact recentContact;
        List data = X5().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recentContact = (RecentContact) data.get(i)) == null) {
            return;
        }
        f6(recentContact);
    }

    public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecentContact recentContact;
        List data = X5().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recentContact = (RecentContact) data.get(i)) == null) {
            return false;
        }
        showLongClickMenu(recentContact, i);
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        super.onLazyLoadData();
        requestMessages();
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        requestMessages();
    }

    public void onUserInfoChanged(List list) {
        refreshMessages(false);
    }
}