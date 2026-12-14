package com.kiyo.mobile.room.dialog.roomModel;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.roomModel.RoomModelRenewalAdapter;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelRenewalDialog;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.DialogRoomModelRenewalBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelRenewalInfo;
import java.util.Arrays;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.q;
import kotlin.reflect.j;
import n9.c1;

public final class RoomModelRenewalDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private final f c = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: n9.z0
        public final Object invoke() {
            return RoomModelRenewalDialog.V5();
        }
    });
    private RoomModelItemInfo d;
    private c1 e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(RoomModelRenewalDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogRoomModelRenewalBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModelRenewalDialog a(RoomModelItemInfo roomModelItemInfo) {
            r.h(roomModelItemInfo, "roomModel");
            RoomModelRenewalDialog roomModelRenewalDialog = new RoomModelRenewalDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", roomModelItemInfo);
            roomModelRenewalDialog.setArguments(bundle);
            return roomModelRenewalDialog;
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
            Object objInvoke = DialogRoomModelRenewalBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogRoomModelRenewalBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogRoomModelRenewalBinding");
        }
    }

    private final DialogRoomModelRenewalBinding T5() {
        return (DialogRoomModelRenewalBinding) this.b.c(this, g[0]);
    }

    private final RoomModelRenewalAdapter U5() {
        return (RoomModelRenewalAdapter) this.c.getValue();
    }

    public static final RoomModelRenewalAdapter V5() {
        return new RoomModelRenewalAdapter();
    }

    public static final void W5(RoomModelRenewalDialog roomModelRenewalDialog, View view) {
        roomModelRenewalDialog.dismiss();
    }

    public static final void X5(RoomModelRenewalDialog roomModelRenewalDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        roomModelRenewalDialog.U5().g(i);
        c1 c1Var = roomModelRenewalDialog.e;
        if (c1Var != null) {
            c1Var.X2((RoomModelRenewalInfo) roomModelRenewalDialog.U5().getData().get(i));
        }
        roomModelRenewalDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            RoomModelItemInfo serializable = bundle.getSerializable("data");
            this.d = serializable instanceof RoomModelItemInfo ? serializable : null;
        }
        if (this.d == null) {
            dismiss();
            q qVar = q.a;
        }
    }

    protected void G5(View view) {
        RoomModelItemInfo roomModelItemInfo = this.d;
        if (roomModelItemInfo == null) {
            dismiss();
            return;
        }
        TextView textView = T5().tvTip;
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = ((BaseCustomDialogFragment) this).a.getString(R.string.room_model_renewal_tip);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{roomModelItemInfo.name}, 1));
        r.g(str, "format(...)");
        textView.setText(Html.fromHtml(str));
        RecyclerView recyclerView = T5().rv;
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_6), 0, false));
        recyclerView.setAdapter(U5());
        U5().setNewData(roomModelItemInfo.roomModelRenewalInfos);
    }

    protected int J5() {
        return R.layout.dialog_room_model_renewal;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        T5().btnClose.setOnClickListener(new View.OnClickListener() { // from class: n9.a1
            public final void onClick(View view) {
                RoomModelRenewalDialog.W5(this.a, view);
            }
        });
        U5().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: n9.b1
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RoomModelRenewalDialog.X5(this.a, baseQuickAdapter, view, i);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void S5(c1 c1Var) {
        this.e = c1Var;
    }

    protected void initiate() {
    }
}