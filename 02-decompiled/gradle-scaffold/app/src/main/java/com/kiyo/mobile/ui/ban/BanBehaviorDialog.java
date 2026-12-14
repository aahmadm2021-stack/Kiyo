package com.kiyo.mobile.ui.ban;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.ban.BanBehaviorDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogBanBehaviorBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.BanUserReasonEnum;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.io.Serializable;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class BanBehaviorDialog extends BaseCustomDialogFragment {
    private boolean b;
    private BlockInfo c;
    private final e d = new e(new b(this));
    private ja.b e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(BanBehaviorDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogBanBehaviorBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final BanBehaviorDialog a(boolean z, BlockInfo blockInfo) {
            r.h(blockInfo, "blockInfo");
            BanBehaviorDialog banBehaviorDialog = new BanBehaviorDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isMyself", z);
            bundle.putSerializable("block_data", blockInfo);
            banBehaviorDialog.setArguments(bundle);
            return banBehaviorDialog;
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
            Object objInvoke = DialogBanBehaviorBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogBanBehaviorBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogBanBehaviorBinding");
        }
    }

    private final DialogBanBehaviorBinding S5() {
        return this.d.c(this, g[0]);
    }

    public static final BanBehaviorDialog T5(boolean z, BlockInfo blockInfo) {
        return f.a(z, blockInfo);
    }

    public static final void U5(BanBehaviorDialog banBehaviorDialog, View view) {
        ja.b bVar = banBehaviorDialog.e;
        if (bVar != null) {
            bVar.onClick();
        }
        banBehaviorDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("block_data") : null;
        this.c = serializable instanceof BlockInfo ? (BlockInfo) serializable : null;
        this.b = bundle != null ? bundle.getBoolean("isMyself", false) : false;
    }

    protected void G5(View view) {
    }

    protected int J5() {
        return R.layout.dialog_ban_behavior;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        S5().btnOk.setOnClickListener(new View.OnClickListener() { // from class: ja.a
            public final void onClick(View view) {
                BanBehaviorDialog.U5(this.a, view);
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

    public final void Q5(ja.b bVar) {
        this.e = bVar;
    }

    public final String R5(int i) {
        int i2;
        if (i != 6) {
            i2 = i != 7 ? 0 : R.string.ban_type_public_chat_err_hint_myself;
        } else {
            i2 = this.b ? R.string.ban_type_upmic_err_hint_myself : R.string.ban_type_upmic_err_hint_other;
        }
        if (i2 <= 0) {
            return "";
        }
        String string = getString(i2);
        r.e(string);
        return string;
    }

    public final void V5(androidx.fragment.app.u uVar) {
        r.h(uVar, "fragmentManager");
        try {
            super.show(uVar, BanBehaviorDialog.class.getSimpleName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initiate() {
        BlockInfo blockInfo = this.c;
        if (blockInfo != null) {
            S5().message.setText(R5(blockInfo.getBlockType()));
            BanUserReasonEnum banUserReasonEnum = BanUserReasonEnum.Companion.getBanUserReasonEnum(String.valueOf(blockInfo.getReason()));
            int title = banUserReasonEnum != null ? banUserReasonEnum.getTitle() : 0;
            S5().reason.setText(title > 0 ? ((BaseCustomDialogFragment) this).a.getString(title) : "");
            long blockEndTimeStamp = blockInfo.getBlockEndTimeStamp() - System.currentTimeMillis();
            S5().time.setText(blockEndTimeStamp > 86400000 ? TimeUtils.secondToDHM(blockEndTimeStamp) : TimeUtils.secondToTime(blockEndTimeStamp));
        }
    }
}