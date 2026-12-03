package com.kiyo.mobile.ui.message.fragment;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.blankj.utilcode.util.d0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.message.activity.MessageSettingActivity;
import com.kiyo.mobile.ui.message.adapter.PrivateChatListAdapter;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.common.badger.Badger;
import com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog;
import com.netease.nim.uikit.databinding.FragmentNimRecentContactsBinding;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginCore;
import com.tongdaxing.xchat_core.nim.cache.FriendDataCache;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.g;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.t0;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/message/PrivateChatListView;Lcom/kiyo/mobile/presenter/message/PrivateChatListPresenter;>;Lcom/kiyo/mobile/presenter/message/PrivateChatListView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/tongdaxing/xchat_core/nim/uinfo/UserInfoObservable$UserInfoObserver;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemLongClickListener;
@b("Lcom/kiyo/mobile/presenter/message/PrivateChatListPresenter;")
public final class MessageListFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.message.PrivateChatListView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.tongdaxing.xchat_core.nim.uinfo.UserInfoObservable$UserInfoObserver, com.chad.library.adapter.base.BaseQuickAdapter$OnItemLongClickListener {
    public static final com.kiyo.mobile.ui.message.fragment.MessageListFragment$a i;
    private final kotlin.f a;
    private final kotlin.f b;
    private com.netease.nim.uikit.databinding.FragmentNimRecentContactsBinding c;
    private final java.util.Comparator d;
    private final com.netease.nimlib.sdk.Observer e;
    private final com.netease.nimlib.sdk.Observer f;
    private final com.kiyo.mobile.ui.message.fragment.MessageListFragment$b g;
    private final com.netease.nimlib.sdk.Observer h;

    static {
        MessageListFragment$a v0 = new MessageListFragment$a(0);
        MessageListFragment.i = v0;
    }

    public MessageListFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, MessageListFragment$_items$2.INSTANCE);
        this.a = v0;
        MessageListFragment$_adapter$2 v0 = new MessageListFragment$_adapter$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.b = v0;
        e v0 = new e();
        this.d = v0;
        f v0 = new f(this);
        this.e = v0;
        g v0 = new g(this);
        this.f = v0;
        MessageListFragment$b v0 = new MessageListFragment$b(this);
        this.g = v0;
        h v0 = new h(this);
        this.h = v0;
    }

    public static void P3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.IMMessage p1) {
        MessageListFragment.b4(p0, p1);
    }

    public static void Q3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
        MessageListFragment.i4(p0);
    }

    public static void R3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, java.util.List p1) {
        MessageListFragment.a4(p0, p1);
    }

    public static int S3(com.netease.nimlib.sdk.msg.model.RecentContact p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        int p0 = MessageListFragment.Y3(p0, p1);
        return p0;
    }

    public static void T3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, android.view.View p1) {
        MessageListFragment.h4(p0, p1);
    }

    public static void U3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, android.view.View p1) {
        MessageListFragment.j4(p0, p1);
    }

    public static void V3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, int p1, com.netease.nimlib.sdk.msg.model.RecentContact p2) {
        MessageListFragment.l4(p0, p1, p2);
    }

    public static void W3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        MessageListFragment.Z3(p0, p1);
    }

    public static void X3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        MessageListFragment.m4(p0, p1);
    }

    private static final int Y3(com.netease.nimlib.sdk.msg.model.RecentContact p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        if (p0 != 0) {
            long v2 = p0.getTag();
        } else {
        }
        if (p1 != 0) {
            long v4 = p1.getTag();
        } else {
        }
        if (Double.compare((0 - 0), 0) != 0) {
            if (Double.compare((0 - 0), 0) > 0) {
            } else {
                if (p0 != 0) {
                    long v5 = p0.getTime();
                } else {
                }
                if (p1 != 0) {
                    long p0 = p1.getTime();
                } else {
                }
                if (Double.compare((0 - 0), 0) == 0) {
                } else {
                    if (Double.compare((0 - 0), 0) <= 0) { /* -> :cond_1c */ }
                }
            }
            return 0;
        }
    }

    private static final void Z3(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        t.f(p0, "this$0");
        if (p1 == 0) {
            ArrayList p1 = p0.g4();
            p1.clear();
            p0.refreshMessages(1);
        } else {
            ArrayList v1 = p0.g4();
            Iterator v1 = v1.iterator();
            boolean v2 = v1.hasNext();
            if (v2 != 0) {
                Object v2 = v1.next();
                String v3 = ((RecentContact) v2).getContactId();
                String v4 = p1.getContactId();
                boolean v3 = TextUtils.equals(v3, v4);
                if (v3 == 0) { /* -> :cond_1b */ }
                SessionTypeEnum v3 = ((RecentContact) v2).getSessionType();
                SessionTypeEnum v4 = p1.getSessionType();
                if (v3 != v4) { /* -> :cond_1b */ }
                ArrayList p1 = p0.g4();
                p1.remove(((RecentContact) v2));
                p0.refreshMessages(1);
            }
        }
    }

    private static final void a4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, java.util.List p1) {
        t.f(p0, "this$0");
        t.c(p1);
        p0.onRecentContactChanged(p1);
    }

    private final void addTag(com.netease.nimlib.sdk.msg.model.RecentContact p0, long p1) {
        long v0 = p0.getTag();
        p0.setTag((p1 | v0), p2);
    }

    private static final void b4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.IMMessage p1) {
        t.f(p0, "this$0");
        String v0 = p1.getUuid();
        t.e(v0, "getUuid(...)");
        int v0 = p0.getItemIndex(v0);
        if (v0 >= 0) {
            ArrayList v1 = p0.g4();
            int v1 = v1.size();
            if (v0 < v1) {
                ArrayList v1 = p0.g4();
                Object v1 = v1.get(v0);
                t.e(v1, "get(...)");
                MsgStatusEnum p1 = p1.getStatus();
                ((RecentContact) v1).setMsgStatus(p1);
                p0.refreshViewHolderByIndex(v0);
            }
        }
    }

    public static final java.util.ArrayList c4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
        ArrayList p0 = p0.g4();
        return p0;
    }

    public static final void d4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, boolean p1) {
        p0.refreshMessages(p1);
    }

    private final void e4() {
        Object v0 = NIMClient.getService(MsgService.class);
        ArrayList v1 = this.g4();
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            String v3 = ((RecentContact) v2).getContactId();
            boolean v3 = RobotChecker.isRobotUid(v3);
            if (v3 != 0) {
                // loop back -> :goto_10
            }
            String v3 = ((RecentContact) v2).getContactId();
            SessionTypeEnum v4 = ((RecentContact) v2).getSessionType();
            ((MsgService) v0).clearUnreadCount(v3, v4);
            String v3 = ((RecentContact) v2).getContactId();
            SessionTypeEnum v4 = ((RecentContact) v2).getSessionType();
            ((MsgService) v0).deleteRecentContact2(v3, v4);
            String v3 = ((RecentContact) v2).getContactId();
            SessionTypeEnum v2 = ((RecentContact) v2).getSessionType();
            ((MsgService) v0).clearChattingHistory(v3, v2);
            // loop back -> :goto_10
        }
        ArrayList v0 = this.g4();
        ArrayList v1 = new ArrayList();
        Iterator v0 = v0.iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v2 = v0.next();
            String v3 = ((RecentContact) v2).getContactId();
            boolean v3 = RobotChecker.isRobotUid(v3);
            if (v3 == 0) { /* -> :cond_56 */ }
            v1.add(v2);
            // loop back -> :goto_56
        }
        ArrayList v0 = this.g4();
        v0.clear();
        ArrayList v0 = this.g4();
        v0.addAll(v1);
        PrivateChatListAdapter v0 = this.f4();
        ArrayList v1 = this.g4();
        v0.setNewData(v1);
    }

    private final com.kiyo.mobile.ui.message.adapter.PrivateChatListAdapter f4() {
        Object v0 = this.b.getValue();
        return ((PrivateChatListAdapter) v0);
    }

    private final java.util.ArrayList g4() {
        Object v0 = this.a.getValue();
        return ((ArrayList) v0);
    }

    private final int getItemIndex(String p0) {
        ArrayList v0 = this.g4();
        Iterator v0 = v0.iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v3 = v0.next();
            String v3 = ((RecentContact) v3).getRecentMessageId();
            boolean v3 = TextUtils.equals(v3, p0);
            if (v3 != 0) {
                return 0;
            }
            // loop back -> :goto_9
        }
        return -1;
    }

    private static final void h4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        i p1 = p0.getDialogManager();
        String v0 = p0.getString(R.string.message_clear_all);
        i v1 = new i(p0);
        p1.x(v0, 1, v1);
    }

    private static final void i4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
        t.f(p0, "this$0");
        p0.e4();
        p0.toast(R.string.message_clear_success);
    }

    private final boolean isTagSet(com.netease.nimlib.sdk.msg.model.RecentContact p0, long p1) {
        long v0 = p0.getTag();
        if (Double.compare((v0 & p1), p1) == 0) {
        } else {
        }
        return 0;
    }

    private static final void j4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        Context v0 = p0.getContext();
        Intent p1 = new Intent(v0, MessageSettingActivity.class);
        p0.startActivity(p1);
    }

    static void k4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, boolean p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.registerObservers(1);
    }

    private static final void l4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, int p1, com.netease.nimlib.sdk.msg.model.RecentContact p2) {
        t.f(p0, "this$0");
        t.f(p2, "$recent");
        Object v0 = NIMClient.getService(MsgService.class);
        String v1 = p2.getContactId();
        SessionTypeEnum v2 = p2.getSessionType();
        ((MsgService) v0).clearUnreadCount(v1, v2);
        String v1 = p2.getContactId();
        SessionTypeEnum v2 = p2.getSessionType();
        ((MsgService) v0).deleteRecentContact2(v1, v2);
        String v1 = p2.getContactId();
        SessionTypeEnum p2 = p2.getSessionType();
        ((MsgService) v0).clearChattingHistory(v1, p2);
        PrivateChatListAdapter p2 = p0.f4();
        List v0 = p2.getData();
        t.e(v0, "getData(...)");
        boolean v0 = ((Collection) v0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p1 >= 0) {
                List v0 = p2.getData();
                int v0 = v0.size();
                if (p1 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    0.remove(p1);
                }
                boolean p1 = p0.isAdded();
                if (p1 != 0) {
                    p0.refreshMessages(1);
                }
            }
        }
    }

    private static final void m4(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        t.f(p0, "this$0");
        t.f(p1, "$recent");
        boolean v2 = p0.isTagSet(p1, 1, v1);
        if (v2 != 0) {
            p0.removeTag(p1, 1, v1);
        } else {
            p0.addTag(p1, 1, v1);
        }
        Object v0 = NIMClient.getService(MsgService.class);
        ((MsgService) v0).updateRecent(p1);
        p0.refreshMessages(0);
    }

    private final void n4(com.netease.nimlib.sdk.msg.model.RecentContact p0) {
        SessionTypeEnum v0 = p0.getSessionType();
        if (v0 == SessionTypeEnum.Team) {
            t.e(this.mContext, "mContext");
            String p0 = p0.getContactId();
            NimUIKit.startTeamSession(this.mContext, p0);
        } else {
            SessionTypeEnum v0 = p0.getSessionType();
            if (v0 == SessionTypeEnum.P2P) {
                t.e(this.mContext, "mContext");
                String p0 = p0.getContactId();
                NimUIKit.startP2PSession(this.mContext, p0);
            }
        }
    }

    private final void onRecentContactChanged(java.util.List p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            ArrayList v1 = this.g4();
            Iterator v1 = v1.iterator();
            boolean v3 = v1.hasNext();
            if (v3 != 0) {
                Object v4 = v1.next();
                String v5 = ((RecentContact) v0).getContactId();
                String v6 = ((RecentContact) v4).getContactId();
                boolean v5 = t.a(v5, v6);
                if (v5 != 0) {
                    SessionTypeEnum v5 = ((RecentContact) v0).getSessionType();
                    SessionTypeEnum v4 = ((RecentContact) v4).getSessionType();
                    if (v5 == v4) {
                    } else {
                        // loop back -> :goto_19
                    }
                    if (-1 >= 0) {
                        ArrayList v1 = this.g4();
                        v1.remove(-1);
                    }
                    ArrayList v1 = this.g4();
                    v1.add(((RecentContact) v0));
                    // loop back -> :goto_4
                    this.refreshMessages(1);
                }
            }
        }
    }

    private final void refreshMessages(boolean p0) {
        ArrayList v0 = this.g4();
        this.sortRecentContacts(v0);
        PrivateChatListAdapter v0 = this.f4();
        ArrayList v1 = this.g4();
        v0.setNewData(v1);
        ArrayList v0 = this.g4();
        if (v0 != 0) {
            boolean v0 = v0.isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                String v0 = this.getString(R.string.no_recent_message);
                this.showNoData(R.drawable.icon_message_list_empty, v0);
            } else {
                this.hideStatus();
            }
            if (p0 != 0) {
                ArrayList p0 = this.g4();
                Iterator p0 = p0.iterator();
                boolean v0 = p0.hasNext();
                if (v0 != 0) {
                    Object v0 = p0.next();
                    int v0 = ((RecentContact) v0).getUnreadCount();
                    // loop back -> :goto_40
                }
                Badger.updateBadgerCount((0 + v0));
            }
        }
    }

    private final void refreshViewHolderByIndex(int p0) {
        PrivateChatListAdapter v0 = this.f4();
        v0.notifyItemChanged(p0);
    }

    private final void registerObservers(boolean p0) {
        if (p0 != 0) {
            CoreManager.addClient(this);
        } else {
            CoreManager.removeClient(this);
        }
        Object v0 = NIMClient.getService(MsgServiceObserve.class);
        ((MsgServiceObserve) v0).observeRecentContact(this.h, p0);
        ((MsgServiceObserve) v0).observeMsgStatus(this.e, p0);
        ((MsgServiceObserve) v0).observeRecentContactDeleted(this.f, p0);
        FriendDataCache v0 = FriendDataCache.getInstance();
        v0.registerFriendDataChangedObserver(this.g, p0);
        if (p0 != 0) {
            UserInfoHelper.registerObserver(this);
        } else {
            UserInfoHelper.unregisterObserver(this);
        }
    }

    private final void removeTag(com.netease.nimlib.sdk.msg.model.RecentContact p0, long p1) {
        long v0 = p0.getTag();
        p0.setTag(((~p1) & v0), p2);
    }

    private final void requestMessages() {
        ArrayList v0 = this.g4();
        boolean v0 = v0.isEmpty();
        if ((v0 ^ 1) != 0) {
            return;
        }
        AccountInfo v0 = DemoCache.readCurrentAccountInfo();
        t.e(v0, "readCurrentAccountInfo(...)");
        StatusCode v1 = NIMClient.getStatus();
        if (v1 == StatusCode.LOGINED) {
            String v1 = NIMClient.getCurrentAccount();
            long v2 = v0.getUid();
            String v2 = String.valueOf(v2, v3);
            boolean v1 = t.a(v1, v2);
            if (v1 != 0) {
                t v0 = this.getViewLifecycleOwner();
                t.e(v0, "getViewLifecycleOwner(...)");
                n v2 = u.a(v0);
                CoroutineDispatcher v3 = t0.b();
                MessageListFragment$requestMessages$1 v5 = new MessageListFragment$requestMessages$1(this, 0);
                g.d(v2, v3, 0, v5, 2, 0);
            } else {
                IBaseCore v1 = CoreManager.getCore(INetEaseLoginCore.class);
                long v2 = 0.getUid();
                String v2 = String.valueOf(v2, v3);
                String v0 = 0.getNetEaseToken();
                String v0 = String.valueOf(v0);
                ((INetEaseLoginCore) v1).login(v2, v0);
            }
        }
    }

    private final void showLongClickMenu(com.netease.nimlib.sdk.msg.model.RecentContact p0, int p1) {
        CustomAlertDialog v0 = new CustomAlertDialog(this.mContext);
        String v1 = p0.getContactId();
        SessionTypeEnum v2 = p0.getSessionType();
        String v1 = UserInfoHelper.getUserTitleName(v1, v2);
        v0.setTitle(v1);
        String v1 = this.getString(R.string.main_msg_list_delete_chatting);
        a v2 = new a(this, p1, p0);
        v0.addItem(v1, v2);
        boolean p1 = this.isTagSet(p0, 1, v2);
        if (p1 != 0) {
        } else {
        }
        String p1 = this.getString(R.string.main_msg_list_sticky_on_top);
        b v1 = new b(this, p0);
        v0.addItem(p1, v1);
        v0.show();
    }

    private final void sortRecentContacts(java.util.List p0) {
        boolean v0 = p0.isEmpty();
        if (v0 != 0) {
            return;
        }
        Collections.sort(p0, this.d);
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentNimRecentContactsBinding p0 = FragmentNimRecentContactsBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.c = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public int getRootLayoutId() {
        return R.layout.fragment_nim_recent_contacts;
    }

    public void initiate() {
        if (this.c == 0) {
            t.x("_binding");
        }
        View v0 = 0.getRoot();
        Application v3 = d0.a();
        int v3 = DisplayUtils.getStatusBarH(v3);
        v0.setPadding(0, v3, 0, 0);
        if (this.c == 0) {
            t.x("_binding");
        }
        c v3 = new c(this);
        0.ivMsgClean.setOnClickListener(v3);
        if (this.c == 0) {
            t.x("_binding");
        }
        d v3 = new d(this);
        0.ivMsgSet.setOnClickListener(v3);
        if (this.c == 0) {
            t.x("_binding");
        }
        t.e(this.mContext, "mContext");
        new NoBugLinearLayoutManager().<init>(this.mContext, 0, 0, 6, 0);
        0.recyclerView.setLayoutManager(new NoBugLinearLayoutManager());
        RecyclerView$ItemAnimator v1 = 0.recyclerView.getItemAnimator();
        if ((v1 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        0.recyclerView.setHasFixedSize(1);
        PrivateChatListAdapter v3 = this.f4();
        0.recyclerView.setAdapter(v3);
        PrivateChatListAdapter v0 = this.f4();
        v0.setOnItemLongClickListener(this);
        PrivateChatListAdapter v0 = this.f4();
        v0.setOnItemClickListener(this);
        MessageListFragment.k4(this, 0, 1, 0);
    }

    public void onCheckBlacklist(boolean p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        if (p0 != 0) {
            String p0 = this.getString(R.string.already_on_blacklist);
            this.toast(p0);
        } else {
            if (p1 != 0) {
                this.n4(p1);
            }
        }
    }

    public void onCheckBlacklistFailed(String p0) {
        this.toast(p0);
    }

    public void onDestroyView() {
        this.registerObservers(0);
        this.onDestroyView();
    }

    public void onHiddenChanged(boolean p0) {
        this.onHiddenChanged(p0);
        if (p0 == 0) {
            this.requestMessages();
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/login/INetEaseLoginClient;")
    public final void onImLoginSuccess(com.netease.nimlib.sdk.auth.LoginInfo p0) {
        this.requestMessages();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        PrivateChatListAdapter p0 = this.f4();
        List p0 = p0.getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((RecentContact) p0) != 0) {
                        this.n4(((RecentContact) p0));
                    }
                }
            }
        }
    }

    public boolean onItemLongClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        PrivateChatListAdapter p0 = this.f4();
        List p0 = p0.getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((RecentContact) p0) != 0) {
                        this.showLongClickMenu(((RecentContact) p0), p2);
                    }
                }
                return 0;
            }
        }
    }

    protected void onLazyLoadData() {
        this.onLazyLoadData();
        this.requestMessages();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onLogin(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        this.requestMessages();
    }

    public void onUserInfoChanged(java.util.List p0) {
        this.refreshMessages(0);
    }

    // === Inner / Anonymous Class: MessageListFragment$a ===
    // Source file: SourceFile
    public final class MessageListFragment$a {
        private MessageListFragment$a() {
            super();
        }

        public MessageListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.message.fragment.MessageListFragment a() {
            MessageListFragment v0 = new MessageListFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: MessageListFragment$b ===
    // Source file: SourceFile
    public final class MessageListFragment$b implements com.tongdaxing.xchat_core.nim.cache.FriendDataCache$FriendDataChangedObserver {
        final com.kiyo.mobile.ui.message.fragment.MessageListFragment a;

        MessageListFragment$b(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
            this.a = p0;
            super();
        }

        public void onAddUserToBlackList(java.util.List p0) {
            MessageListFragment.d4(this.a, 0);
        }

        public void onAddedOrUpdatedFriends(java.util.List p0) {
            MessageListFragment.d4(this.a, 0);
        }

        public void onDeletedFriends(java.util.List p0) {
            MessageListFragment.d4(this.a, 0);
        }

        public void onRemoveUserFromBlackList(java.util.List p0) {
            MessageListFragment.d4(this.a, 0);
        }

    }
}
