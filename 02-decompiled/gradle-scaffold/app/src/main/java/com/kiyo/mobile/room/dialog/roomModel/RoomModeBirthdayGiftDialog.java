package com.kiyo.mobile.room.dialog.roomModel;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.roomModel.RoomModelBirthdayGiftAdapter;
import com.kiyo.mobile.room.dialog.roomModel.RoomModeBirthdayGiftDialog;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.tongdaxing.erban.databinding.DialogAudioBirthdayBoxGiftBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelBirthdayAwardInfo;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class RoomModeBirthdayGiftDialog extends BaseCustomDialogFragment {
    private final e b = new e(new c(this));
    private final f c = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: n9.b
        public final Object invoke() {
            return RoomModeBirthdayGiftDialog.V5();
        }
    });
    private RoomModelBirthdayAwardInfo d;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(RoomModeBirthdayGiftDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioBirthdayBoxGiftBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModeBirthdayGiftDialog a(RoomModelBirthdayAwardInfo roomModelBirthdayAwardInfo) {
            RoomModeBirthdayGiftDialog roomModeBirthdayGiftDialog = new RoomModeBirthdayGiftDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", roomModelBirthdayAwardInfo);
            roomModeBirthdayGiftDialog.setArguments(bundle);
            return roomModeBirthdayGiftDialog;
        }

        private a() {
        }
    }

    public static final class b implements ff.a {
        b() {
        }

        @Override // ff.a
        public void a() {
            RoomModeBirthdayGiftDialog.this.Y5();
        }

        @Override // ff.a
        public void b() {
        }

        @Override // ff.a
        public void c(int i, String str) {
            RoomModeBirthdayGiftDialog.this.Y5();
        }

        @Override // ff.a
        public void d() {
        }

        @Override // ff.a
        public void e(int i, com.tencent.qgame.animplayer.a aVar) {
        }

        @Override // ff.a
        public boolean f(com.tencent.qgame.animplayer.a aVar) {
            return ff.a.C٠٠٦٦a.a(this, aVar);
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ Fragment a;

        public c(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogAudioBirthdayBoxGiftBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioBirthdayBoxGiftBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioBirthdayBoxGiftBinding");
        }
    }

    private final DialogAudioBirthdayBoxGiftBinding T5() {
        return (DialogAudioBirthdayBoxGiftBinding) this.b.c(this, f[0]);
    }

    private final RoomModelBirthdayGiftAdapter U5() {
        return (RoomModelBirthdayGiftAdapter) this.c.getValue();
    }

    public static final RoomModelBirthdayGiftAdapter V5() {
        return new RoomModelBirthdayGiftAdapter();
    }

    public static final void W5(RoomModeBirthdayGiftDialog roomModeBirthdayGiftDialog, View view) {
        roomModeBirthdayGiftDialog.dismiss();
    }

    public static final void X5(RoomModeBirthdayGiftDialog roomModeBirthdayGiftDialog, View view) {
        roomModeBirthdayGiftDialog.dismiss();
        DressUpMallActivity.a aVar = DressUpMallActivity.j;
        Context context = ((BaseCustomDialogFragment) roomModeBirthdayGiftDialog).a;
        r.g(context, "mContext");
        aVar.a(context);
    }

    public static final void Z5(RoomModeBirthdayGiftDialog roomModeBirthdayGiftDialog) {
        if (roomModeBirthdayGiftDialog.H5()) {
            RoomModelBirthdayAwardInfo roomModelBirthdayAwardInfo = roomModeBirthdayGiftDialog.d;
            if (roomModelBirthdayAwardInfo == null) {
                roomModeBirthdayGiftDialog.dismiss();
            } else {
                com.tongdaxing.erban.libcommon.ext.b.l(roomModeBirthdayGiftDialog.T5().box);
                roomModeBirthdayGiftDialog.U5().setNewData(roomModelBirthdayAwardInfo.getAwards());
            }
        }
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            RoomModelBirthdayAwardInfo serializable = bundle.getSerializable("data");
            this.d = serializable instanceof RoomModelBirthdayAwardInfo ? serializable : null;
        }
    }

    protected void G5(View view) {
        AssetManager assets;
        RecyclerView recyclerView = T5().listForReward;
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(context) { // from class: com.kiyo.mobile.room.dialog.roomModel.RoomModeBirthdayGiftDialog$initiateView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 3, 0, false, 12, null);
                r.e(context);
            }

            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        });
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(U5());
        recyclerView.setHasFixedSize(true);
        Context context2 = getContext();
        if (context2 == null || (assets = context2.getAssets()) == null) {
            Y5();
        } else {
            T5().vap.l(assets, "roomMode/birthday_gift_open.mp4");
        }
    }

    protected int J5() {
        return R.layout.dialog_audio_birthday_box_gift;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        T5().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: n9.c
            public final void onClick(View view) {
                RoomModeBirthdayGiftDialog.W5(this.a, view);
            }
        });
        T5().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: n9.d
            public final void onClick(View view) {
                RoomModeBirthdayGiftDialog.X5(this.a, view);
            }
        });
        T5().vap.setAnimListener(new b());
    }

    protected boolean M5() {
        return true;
    }

    public final void Y5() {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: n9.a
            public final void run() {
                RoomModeBirthdayGiftDialog.Z5(this.a);
            }
        });
    }

    public void onDestroyView() {
        T5().vap.o();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}