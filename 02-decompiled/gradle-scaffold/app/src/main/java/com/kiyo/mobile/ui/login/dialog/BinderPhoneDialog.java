package com.kiyo.mobile.ui.login.dialog;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.login.activity.BinderPhoneActivity;
import com.kiyo.mobile.ui.login.dialog.BinderPhoneDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogLayoutBinderPhoneBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.BinderPhoneNoticeInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 * Key Role Branches:
 *   - L79 [Self vs Other]: if (binderPhoneNoticeInfo.getUid() != currentUid) {
 */

public final class BinderPhoneDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    static final /* synthetic */ j[] d = {u.i(new PropertyReference1Impl(BinderPhoneDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutBinderPhoneBinding;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final BinderPhoneDialog a() {
            return new BinderPhoneDialog();
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogLayoutBinderPhoneBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutBinderPhoneBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutBinderPhoneBinding");
        }
    }

    private final DialogLayoutBinderPhoneBinding R5() {
        return (DialogLayoutBinderPhoneBinding) this.b.c(this, d[0]);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    public static final void S5(BinderPhoneDialog binderPhoneDialog, View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = DemoCache.readBinderPhoneNoticeInfo();
        long currentUid = CoreManager.getCore(IAuthCore.class).getCurrentUid();
        BinderPhoneNoticeInfo binderPhoneNoticeInfo = (BinderPhoneNoticeInfo) objectRef.element;
        if (binderPhoneNoticeInfo == null) {
            BinderPhoneNoticeInfo binderPhoneNoticeInfo2 = new BinderPhoneNoticeInfo();
            binderPhoneNoticeInfo2.setUid(currentUid);
            binderPhoneNoticeInfo2.setNotHintTime(1);
            binderPhoneNoticeInfo2.setLastTime(System.currentTimeMillis());
            objectRef.element = binderPhoneNoticeInfo2;
        } else {
            if (binderPhoneNoticeInfo.getUid() != currentUid) { // [ROLE: Self vs Other]
                binderPhoneNoticeInfo = null;
            }
            if (binderPhoneNoticeInfo != null) {
                if (binderPhoneNoticeInfo.getNotHintTime() >= 3) {
                    binderPhoneNoticeInfo.setNotHintTime(1);
                } else {
                    binderPhoneNoticeInfo.setNotHintTime(binderPhoneNoticeInfo.getNotHintTime() + 1);
                }
                binderPhoneNoticeInfo.setLastTime(System.currentTimeMillis());
            } else {
                BinderPhoneNoticeInfo binderPhoneNoticeInfo3 = new BinderPhoneNoticeInfo();
                binderPhoneNoticeInfo3.setUid(currentUid);
                binderPhoneNoticeInfo3.setNotHintTime(1);
                binderPhoneNoticeInfo3.setLastTime(System.currentTimeMillis());
                objectRef.element = binderPhoneNoticeInfo3;
            }
        }
        DemoCache.saveBinderPhoneNoticeInfo((BinderPhoneNoticeInfo) objectRef.element);
        binderPhoneDialog.dismiss();
    }

    public static final void T5(BinderPhoneDialog binderPhoneDialog, View view) {
        BinderPhoneActivity.a aVar = BinderPhoneActivity.l;
        Context context = ((BaseCustomDialogFragment) binderPhoneDialog).a;
        r.g(context, "mContext");
        BinderPhoneActivity.a.b(aVar, context, 0, 2, null);
        binderPhoneDialog.dismiss();
    }

    protected int J5() {
        return R.layout.dialog_layout_binder_phone;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        R5().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: cb.a
            public final void onClick(View view) {
                BinderPhoneDialog.S5(this.a, view);
            }
        });
        R5().btnOk.setOnClickListener(new View.OnClickListener() { // from class: cb.b
            public final void onClick(View view) {
                BinderPhoneDialog.T5(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    protected void initiate() {
        h.K(R5().bgReward, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_medal_773), getResources().getDimensionPixelOffset(R.dimen.dp_60), getResources().getDimensionPixelOffset(R.dimen.dp_60));
    }
}