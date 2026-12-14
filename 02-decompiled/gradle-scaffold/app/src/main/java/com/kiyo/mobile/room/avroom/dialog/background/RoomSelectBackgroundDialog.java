package com.kiyo.mobile.room.avroom.dialog.background;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.kiyo.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.kiyo.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.kiyo.mobile.room.presenter.audio.c;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import s7.i;

@b(CustomRoomBackgroundPresenter.class)
public final class RoomSelectBackgroundDialog extends BaseMvpListStatusDialogFragment<RoomSelectBackgroundAdapter, c, CustomRoomBackgroundPresenter> implements c {
    public static final a v = new a(null);
    private long n;
    private String o = "0";
    private ChatSelectBackgroundInfo p;
    private DrawableTextView q;
    private DrawableTextView r;
    private ImageView s;
    private View t;
    private i u;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomSelectBackgroundDialog a(long j, String str) {
            r.h(str, "backPic");
            RoomSelectBackgroundDialog roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("roomId", j);
            bundle.putString("BACK_PIC_INDEX", str);
            roomSelectBackgroundDialog.setArguments(bundle);
            return roomSelectBackgroundDialog;
        }

        private a() {
        }
    }

    public static final void o6(RoomSelectBackgroundDialog roomSelectBackgroundDialog, View view) {
        CustomRoomBackgroundActivity.a aVar = CustomRoomBackgroundActivity.f;
        Context context = roomSelectBackgroundDialog.d;
        r.g(context, "mContext");
        aVar.a(context, roomSelectBackgroundDialog.n);
    }

    public static final void p6(RoomSelectBackgroundDialog roomSelectBackgroundDialog, View view) {
        i iVar;
        ChatSelectBackgroundInfo chatSelectBackgroundInfo = roomSelectBackgroundDialog.p;
        if (chatSelectBackgroundInfo != null && (iVar = roomSelectBackgroundDialog.u) != null) {
            String str = chatSelectBackgroundInfo.id;
            r.g(str, "id");
            String str2 = chatSelectBackgroundInfo.picUrl;
            r.g(str2, "picUrl");
            iVar.a(str, str2);
        }
        roomSelectBackgroundDialog.dismiss();
    }

    public static final void q6(RoomSelectBackgroundDialog roomSelectBackgroundDialog, View view) {
        roomSelectBackgroundDialog.dismiss();
    }

    public static final void r6(RoomSelectBackgroundDialog roomSelectBackgroundDialog, View view) {
        roomSelectBackgroundDialog.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        this.n = bundle.getLong("roomId", 0L);
        String string = bundle.getString("BACK_PIC_INDEX", "0");
        r.g(string, "getString(...)");
        this.o = string;
        if (this.n <= 0) {
            dismiss();
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
        super.G5(view, bundle);
        this.q = view.findViewById(R.id.tv_custom);
        this.r = view.findViewById(R.id.tv_save);
        this.s = view.findViewById(R.id.iv_close);
        this.t = view.findViewById(R.id.blank_close);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_room_seelct_background;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        super.N5();
        View view = this.q;
        View view2 = null;
        if (view == null) {
            r.z("tvCustom");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: s7.e
            public final void onClick(View view3) {
                RoomSelectBackgroundDialog.o6(this.a, view3);
            }
        });
        View view3 = this.r;
        if (view3 == null) {
            r.z("tvSave");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: s7.f
            public final void onClick(View view4) {
                RoomSelectBackgroundDialog.p6(this.a, view4);
            }
        });
        View view4 = this.s;
        if (view4 == null) {
            r.z("ivClose");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: s7.g
            public final void onClick(View view5) {
                RoomSelectBackgroundDialog.q6(this.a, view5);
            }
        });
        View view5 = this.t;
        if (view5 == null) {
            r.z("blankClose");
        } else {
            view2 = view5;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: s7.h
            public final void onClick(View view6) {
                RoomSelectBackgroundDialog.r6(this.a, view6);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        getMvpPresenter().d(this.n, true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected RecyclerView.LayoutManager Z5() {
        Context context = this.d;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 3, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.room.presenter.audio.c
    public void a4(List list) {
        R5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        this.i.setOnItemClickListener(this);
        this.i.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().d(this.n, true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().d(this.n, true);
    }

    public final void m6(i iVar) {
        this.u = iVar;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public RoomSelectBackgroundAdapter X5() {
        return new RoomSelectBackgroundAdapter(this.o);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo;
        if (c6()) {
            return;
        }
        List data = this.i.getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatSelectBackgroundInfo = (ChatSelectBackgroundInfo) data.get(i)) == null) {
            return;
        }
        if (chatSelectBackgroundInfo.getItemType() == 0) {
            this.p = chatSelectBackgroundInfo;
            this.i.o(chatSelectBackgroundInfo);
        } else {
            CustomRoomBackgroundActivity.a aVar = CustomRoomBackgroundActivity.f;
            Context context = this.d;
            r.g(context, "mContext");
            aVar.a(context, this.n);
        }
    }
}