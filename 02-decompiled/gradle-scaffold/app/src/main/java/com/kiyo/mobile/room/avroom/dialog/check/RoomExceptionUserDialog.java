package com.kiyo.mobile.room.avroom.dialog.check;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import java.util.ArrayList;
import kotlin.collections.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import nc.c;
import of.h;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 */

public final class RoomExceptionUserDialog extends BaseCustomDialogFragment {
    public static final a e = new a(null);
    private ArrayList b;
    private long c;
    private b d;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomExceptionUserDialog a(long j, ArrayList arrayList) {
            r.h(arrayList, "users");
            RoomExceptionUserDialog roomExceptionUserDialog = new RoomExceptionUserDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("bundle_room_id", j);
            bundle.putParcelableArrayList("bundle_users", arrayList);
            roomExceptionUserDialog.setArguments(bundle);
            return roomExceptionUserDialog;
        }

        private a() {
        }
    }

    private static final class b extends BaseQuickAdapter {
        public b() {
            super(R.layout.item_room_exception_user);
        }

        public void convert(BaseViewHolder baseViewHolder, UserInfo userInfo) {
            r.h(baseViewHolder, "helper");
            if (userInfo == null) {
                return;
            }
            h.i(baseViewHolder.getView(R.id.iv_head), userInfo.getAvatar(), true, 100, userInfo.getGender());
            baseViewHolder.setText(R.id.tv_name, userInfo.getNick());
            baseViewHolder.setText(R.id.tv_id, String.valueOf(userInfo.getErbanNo()));
        }
    }

    public static final void R5(RoomExceptionUserDialog roomExceptionUserDialog, View view) {
        roomExceptionUserDialog.dismiss();
    }

    public static final void S5(RoomExceptionUserDialog roomExceptionUserDialog, View view) {
        roomExceptionUserDialog.T5();
    }

    private final void T5() {
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        r.g(defaultParam, "getDefaultParam(...)");
        StringBuilder sb2 = new StringBuilder();
        ArrayList<UserInfo> arrayList = this.b;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
            for (UserInfo userInfo : arrayList) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                    sb2.append(userInfo.getUid());
                } else {
                    sb2.append(userInfo.getUid());
                }
                arrayList2.add(sb2);
            }
        }
        defaultParam.put("roomId", String.valueOf(this.c));
        defaultParam.put("kuids", sb2.toString());
        defaultParam.put("uid", String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()));
        defaultParam.put("ticket", CoreManager.getCore(IAuthCore.class).getTicket());
        OkHttpManager.getInstance().doPostRequest(UriProvider.upLoadExceptionUser(), defaultParam, new HttpRequestCallBack<Object>() { // from class: com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog$kickAll$2
            public void onFailure(int i, String str) {
                ToastUtils.v(str, new Object[0]);
            }

            public void onSuccess(String str, Object obj) {
                ToastUtils.u(R.string.room_anomaly_kicked_out);
                this.a.dismiss();
            }
        });
    }

    protected void E5(Bundle bundle) {
        super.E5(bundle);
        if (bundle != null) {
            this.b = bundle.getParcelableArrayList("bundle_users");
            this.c = bundle.getLong("bundle_room_id");
        }
    }

    protected void G5(View view) {
        Resources resources;
        Resources resources2;
        super.G5(view);
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            dismissAllowingStateLoss();
        }
        if (view != null) {
            view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: t7.c
                public final void onClick(View view2) {
                    RoomExceptionUserDialog.R5(this.a, view2);
                }
            });
            view.findViewById(R.id.bt_confirm).setOnClickListener(new View.OnClickListener() { // from class: t7.d
                public final void onClick(View view2) {
                    RoomExceptionUserDialog.S5(this.a, view2);
                }
            });
            RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_user);
            Context context = getContext();
            Context context2 = getContext();
            int dimensionPixelSize = 0;
            c cVar = new c(context, 1, (context2 == null || (resources2 = context2.getResources()) == null) ? 0 : resources2.getDimensionPixelSize(R.dimen.dp_1), R.color.color_F6F6F6);
            Context context3 = getContext();
            if (context3 != null && (resources = context3.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dp_64);
            }
            cVar.a(dimensionPixelSize);
            recyclerViewFindViewById.addItemDecoration(cVar);
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
            b bVar = new b();
            this.d = bVar;
            recyclerViewFindViewById.setAdapter(bVar);
            b bVar2 = this.d;
            if (bVar2 != null) {
                bVar2.setNewData(this.b);
            }
        }
    }

    protected int J5() {
        return R.layout.layout_dialog_room_exception_user;
    }

    protected int K5() {
        return 17;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}