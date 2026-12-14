package com.kiyo.mobile.room.avroom.widget.dialog;

import com.kiyo.mobile.R;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogRoomFunctionBinding;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

public final class RoomFunctionDialog extends BaseCustomDialogFragment {
    static final /* synthetic */ kotlin.reflect.j[] h = {kotlin.jvm.internal.u.f(new MutablePropertyReference1Impl(RoomFunctionDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/dialog/RoomFunctionDialogDelegate;", 0)), kotlin.jvm.internal.u.i(new PropertyReference1Impl(RoomFunctionDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogRoomFunctionBinding;", 0))};
    private int b = -1;
    private final com.tongdaxing.erban.libcommon.ext.v c = new com.tongdaxing.erban.libcommon.ext.v();
    private final kotlin.f d;
    private final kotlin.f e;
    private final kotlin.f f;
    private final com.tongdaxing.erban.libcommon.ext.e g;

    public static final class a extends RecyclerView.ItemDecoration {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            kotlin.jvm.internal.r.h(rect, "outRect");
            kotlin.jvm.internal.r.h(view, "view");
            kotlin.jvm.internal.r.h(recyclerView, "parent");
            kotlin.jvm.internal.r.h(state, "state");
            super.getItemOffsets(rect, view, recyclerView, state);
            int i = this.a;
            rect.top = i;
            rect.bottom = i;
        }
    }

    public static final class b extends RecyclerView.ItemDecoration {
        final /* synthetic */ int a;

        b(int i) {
            this.a = i;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            kotlin.jvm.internal.r.h(rect, "outRect");
            kotlin.jvm.internal.r.h(view, "view");
            kotlin.jvm.internal.r.h(recyclerView, "parent");
            kotlin.jvm.internal.r.h(state, "state");
            super.getItemOffsets(rect, view, recyclerView, state);
            int i = this.a;
            rect.top = i;
            rect.bottom = i;
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ Fragment a;

        public c(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            kotlin.jvm.internal.r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogRoomFunctionBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogRoomFunctionBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogRoomFunctionBinding");
        }
    }

    public RoomFunctionDialog() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.t
            public final Object invoke() {
                return RoomFunctionDialog.X5();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.e = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.u
            public final Object invoke() {
                return RoomFunctionDialog.V5();
            }
        });
        this.f = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.v
            public final Object invoke() {
                return RoomFunctionDialog.W5();
            }
        });
        this.g = new com.tongdaxing.erban.libcommon.ext.e(new c(this));
    }

    public static final RoomFunctionAdapter V5() {
        return new RoomFunctionAdapter();
    }

    public static final RoomFunctionAdapter W5() {
        return new RoomFunctionAdapter();
    }

    public static final x X5() {
        return new x();
    }

    private final RoomFunctionAdapter Z5() {
        return (RoomFunctionAdapter) this.e.getValue();
    }

    private final DialogRoomFunctionBinding a6() {
        return this.g.c(this, h[1]);
    }

    private final w b6() {
        return (w) this.c.a(this, h[0]);
    }

    private final RoomFunctionAdapter c6() {
        return (RoomFunctionAdapter) this.f.getValue();
    }

    private final x d6() {
        return (x) this.d.getValue();
    }

    public static final void f6(RoomFunctionDialog roomFunctionDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomFunctionBean roomFunctionBean;
        List data = roomFunctionDialog.Z5().getData();
        kotlin.jvm.internal.r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomFunctionBean = (RoomFunctionBean) data.get(i)) == null) {
            return;
        }
        w wVarB6 = roomFunctionDialog.b6();
        if (wVarB6 != null) {
            wVarB6.B2(roomFunctionBean);
        }
        roomFunctionDialog.dismiss();
    }

    public static final void g6(RoomFunctionDialog roomFunctionDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomFunctionBean roomFunctionBean;
        List data = roomFunctionDialog.c6().getData();
        kotlin.jvm.internal.r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomFunctionBean = (RoomFunctionBean) data.get(i)) == null) {
            return;
        }
        w wVarB6 = roomFunctionDialog.b6();
        if (wVarB6 != null) {
            wVarB6.B2(roomFunctionBean);
        }
        roomFunctionDialog.dismiss();
    }

    public static final void h6(RoomFunctionDialog roomFunctionDialog, View view) {
        roomFunctionDialog.dismiss();
    }

    private final void i6(w wVar) {
        this.c.b(this, h[0], wVar);
    }

    protected void E5(Bundle bundle) {
    }

    protected void G5(View view) {
        kotlin.jvm.internal.r.h(view, "view");
        int iA = com.juxiao.androidx.widget.f.a(getContext(), 10.0f);
        a6().rvBase.addItemDecoration(new a(iA));
        a6().rvFun.addItemDecoration(new b(iA));
        a6().rvBase.setAdapter(Z5());
        a6().rvFun.setAdapter(c6());
    }

    protected int J5() {
        return R.layout.dialog_room_function;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        Z5().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.q
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RoomFunctionDialog.f6(this.a, baseQuickAdapter, view, i);
            }
        });
        c6().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.r
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RoomFunctionDialog.g6(this.a, baseQuickAdapter, view, i);
            }
        });
        a6().viewBlankClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.s
            public final void onClick(View view) {
                RoomFunctionDialog.h6(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void Y5(w wVar) {
        i6(wVar);
    }

    public final void e6(int i) {
        this.b = i;
    }

    protected void initiate() {
        RoomFunctionEnum[] roomFunctionEnumArrD = d6().d(this.b);
        if (roomFunctionEnumArrD == null || roomFunctionEnumArrD.length == 0) {
            dismiss();
        }
        kotlin.jvm.internal.r.e(roomFunctionEnumArrD);
        ArrayList arrayList = new ArrayList(roomFunctionEnumArrD.length);
        for (RoomFunctionEnum roomFunctionEnum : roomFunctionEnumArrD) {
            arrayList.add(d6().a(roomFunctionEnum));
        }
        Z5().setNewData(arrayList);
        RoomFunctionEnum[] roomFunctionEnumArrC = d6().c(this.b);
        if (roomFunctionEnumArrC == null || roomFunctionEnumArrC.length == 0) {
            com.tongdaxing.erban.libcommon.ext.b.h(a6().gFun);
            return;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(a6().gFun);
        ArrayList arrayList2 = new ArrayList(roomFunctionEnumArrC.length);
        for (RoomFunctionEnum roomFunctionEnum2 : roomFunctionEnumArrC) {
            arrayList2.add(d6().a(roomFunctionEnum2));
        }
        c6().setNewData(arrayList2);
    }
}