package com.kiyo.mobile.room.avroom.dialog.check;

import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import f6.c;
import f6.d;
import h9.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import z7.c;

// Source file: SourceFile
public final class RoomExceptionUserDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog$a e;
    private java.util.ArrayList b;
    private long c;
    private com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog$b d;

    static {
        RoomExceptionUserDialog$a v0 = new RoomExceptionUserDialog$a(0);
        RoomExceptionUserDialog.e = v0;
    }

    public RoomExceptionUserDialog() {
        super();
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog p0, android.view.View p1) {
        RoomExceptionUserDialog.c4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog p0, android.view.View p1) {
        RoomExceptionUserDialog.d4(p0, p1);
    }

    private static final void c4(com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void d4(com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.e4();
    }

    private final void e4() {
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        t.e(v0, "getDefaultParam(...)");
        StringBuilder v1 = new StringBuilder();
        if (this.b != 0) {
            int v4 = s.t(this.b, 10);
            ArrayList v3 = new ArrayList(v4);
            Iterator v2 = this.b.iterator();
            boolean v4 = v2.hasNext();
            if (v4 != 0) {
                Object v4 = v2.next();
                int v5 = v1.length();
                if (v5 > 0) {
                } else {
                }
                if (0 != 0) {
                    v1.append(",");
                    long v4 = ((UserInfo) v4).getUid();
                    v1.append(v4, ",");
                } else {
                    long v4 = v4.getUid();
                    v1.append(v4, ",");
                }
                v3.add(v1);
                // loop back -> :goto_21
            }
        }
        String v2 = String.valueOf(this.c, v3);
        v0.put("roomId", v2);
        String v1 = v1.toString();
        t.e(v1, "toString(...)");
        v0.put("kuids", v1);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        String v2 = String.valueOf(v2, "roomId");
        v0.put("uid", v2);
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        String v1 = ((IAuthCore) v1).getTicket();
        t.e(v1, "getTicket(...)");
        v0.put("ticket", v1);
        OkHttpManager v1 = OkHttpManager.getInstance();
        String v2 = UriProvider.upLoadExceptionUser();
        RoomExceptionUserDialog$kickAll$2 v3 = new RoomExceptionUserDialog$kickAll$2(this);
        v1.doPostRequest(v2, v0, v3);
    }

    protected void P3(android.os.Bundle p0) {
        this.P3(p0);
        if (p0 != 0) {
            ArrayList v0 = p0.getParcelableArrayList("bundle_users");
            this.b = v0;
            long v0 = p0.getLong("bundle_room_id");
            this.c = v0;
        }
    }

    protected void R3(android.view.View p0) {
        this.R3(p0);
        if (this.b != 0) {
            boolean v0 = this.b.isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.dismissAllowingStateLoss();
            }
            if (p0 != 0) {
                View v0 = p0.findViewById(R.id.iv_close);
                c v3 = new c(this);
                v0.setOnClickListener(v3);
                View v0 = p0.findViewById(R.id.bt_confirm);
                d v3 = new d(this);
                v0.setOnClickListener(v3);
                View p0 = p0.findViewById(R.id.rv_user);
                Context v3 = this.getContext();
                Context v4 = this.getContext();
                if (v4 != 0) {
                    Resources v4 = v4.getResources();
                    if (v4 != 0) {
                        int v4 = v4.getDimensionPixelSize(R.dimen.dp_1);
                    } else {
                    }
                    c v0 = new c(v3, 1, 0, R.color.color_F6F6F6);
                    Context v1 = this.getContext();
                    if (v1 != 0) {
                        Resources v1 = v1.getResources();
                        if (v1 != 0) {
                            int v2 = v1.getDimensionPixelSize(R.dimen.dp_64);
                        }
                    }
                    v0.a(v2);
                    ((RecyclerView) p0).addItemDecoration(v0);
                    Context v1 = this.getContext();
                    LinearLayoutManager v0 = new LinearLayoutManager(v1);
                    ((RecyclerView) p0).setLayoutManager(v0);
                    RoomExceptionUserDialog$b v0 = new RoomExceptionUserDialog$b();
                    this.d = v0;
                    ((RecyclerView) p0).setAdapter(v0);
                    if (this.d != 0) {
                        this.d.setNewData(this.b);
                    }
                }
            }
        }
    }

    protected int U3() {
        return R.layout.layout_dialog_room_exception_user;
    }

    protected int V3() {
        return 17;
    }

    protected boolean X3() {
        return 1;
    }

    // === Inner / Anonymous Class: RoomExceptionUserDialog$a ===
    // Source file: SourceFile
    public final class RoomExceptionUserDialog$a {
        private RoomExceptionUserDialog$a() {
            super();
        }

        public RoomExceptionUserDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog a(long p0, java.util.ArrayList p1) {
            t.f(p2, "users");
            RoomExceptionUserDialog v0 = new RoomExceptionUserDialog();
            Bundle v1 = new Bundle();
            v1.putLong("bundle_room_id", p0, p1);
            v1.putParcelableArrayList("bundle_users", p2);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomExceptionUserDialog$b ===
    // Source file: SourceFile
    final class RoomExceptionUserDialog$b extends com.chad.library.adapter.base.BaseQuickAdapter {
        public RoomExceptionUserDialog$b() {
            super(R.layout.item_room_exception_user);
        }

        public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
            this.g(p0, ((UserInfo) p1));
        }

        protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.UserInfo p1) {
            t.f(p0, "helper");
            if (p1 == 0) {
                return;
            }
            View v0 = p0.getView(R.id.iv_head);
            String v1 = p1.getAvatar();
            int v3 = p1.getGender();
            h.g(((ImageView) v0), v1, 1, 100, v3);
            String v1 = p1.getNick();
            p0.setText(R.id.tv_name, v1);
            long v0 = p1.getErbanNo();
            String p1 = String.valueOf(v0, v1);
            p0.setText(R.id.tv_id, p1);
        }

    }

    // === Inner / Anonymous Class: RoomExceptionUserDialog$kickAll$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class RoomExceptionUserDialog$kickAll$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog a;

        RoomExceptionUserDialog$kickAll$2(com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            ToastUtils.w(p1, new Object[][0]);
        }

        public void onSuccess(String p0, Object p1) {
            ToastUtils.u(R.string.room_anomaly_kicked_out);
            this.a.dismiss();
        }

    }
}
