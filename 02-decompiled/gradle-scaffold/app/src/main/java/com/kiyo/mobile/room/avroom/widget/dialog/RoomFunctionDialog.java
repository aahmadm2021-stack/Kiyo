package com.kiyo.mobile.room.avroom.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.DialogRoomFunctionBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class RoomFunctionDialog extends android.app.Dialog implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    static final kotlin.reflect.j[] f;
    private int a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final kotlin.f c;
    private final kotlin.f d;
    private com.tongdaxing.erban.databinding.DialogRoomFunctionBinding e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomFunctionDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/dialog/RoomFunctionDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomFunctionDialog.f = new j[][1];
    }

    public RoomFunctionDialog(android.content.Context p0) {
        t.f(p0, "context");
        super(p0, R.style.GiftBottomSheetDialog);
        this.a = -1;
        n p0 = new n();
        this.b = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, RoomFunctionDialog$_roomFunctionModel$2.INSTANCE);
        this.c = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, RoomFunctionDialog$_adapter$2.INSTANCE);
        this.d = p0;
    }

    public static void a(com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog p0, android.view.View p1) {
        RoomFunctionDialog.g(p0, p1);
    }

    private final com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionAdapter c() {
        Object v0 = this.d.getValue();
        return ((RoomFunctionAdapter) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.dialog.k d() {
        Object v0 = this.b.a(this, RoomFunctionDialog.f[0]);
        return ((k) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.dialog.l e() {
        Object v0 = this.c.getValue();
        return ((l) v0);
    }

    private static final void g(com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private final void i(com.kiyo.mobile.room.avroom.widget.dialog.k p0) {
        this.b.b(this, RoomFunctionDialog.f[0], p0);
    }

    public final void b(com.kiyo.mobile.room.avroom.widget.dialog.k p0) {
        this.i(p0);
    }

    public void dismiss() {
        try {
            this.dismiss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void f() {
        l v0 = this.e();
        RoomFunctionEnum[] v0 = v0.c(this.a);
        if (v0 != 0) {
            if (v0.length == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
        }
        if (0 != 0) {
            return;
        }
        t.c(v0);
        ArrayList v2 = new ArrayList(v0.length);
        if (0 < v0.length) {
            l v5 = this.e();
            RoomFunctionBean v4 = v5.a(v0[0]);
            v2.add(v4);
            // loop back -> :goto_25
        }
        RoomFunctionAdapter v0 = this.c();
        v0.setNewData(v2);
    }

    public final void h(int p0) {
        this.a = p0;
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        DialogRoomFunctionBinding p0 = DialogRoomFunctionBinding.inflate(p0);
        t.c(p0);
        this.e = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Window p0 = this.getWindow();
        if (p0 != 0) {
            p0.setLayout(-1, -2);
            p0.setGravity(80);
        }
        this.setCanceledOnTouchOutside(1);
        Context p0 = this.getContext();
        int p0 = DisplayUtils.dip2px(p0, 1092616192);
        if (this.e == 0) {
            t.x("_binding");
        }
        RoomFunctionDialog$a v3 = new RoomFunctionDialog$a(p0);
        0.rvBottomFunction.addItemDecoration(v3);
        RoomFunctionAdapter p0 = this.c();
        p0.setOnItemClickListener(this);
        if (this.e == 0) {
            t.x("_binding");
        }
        RoomFunctionAdapter v0 = this.c();
        0.rvBottomFunction.setAdapter(v0);
        if (this.e == 0) {
            t.x("_binding");
        } else {
        }
        j v0 = new j(this);
        this.e.dtvQuit.setOnClickListener(v0);
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        RoomFunctionAdapter p0 = this.c();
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
                    if (((RoomFunctionBean) p0) != 0) {
                        k p1 = this.d();
                        if (p1 != 0) {
                            p1.n(((RoomFunctionBean) p0));
                        }
                        this.dismiss();
                    }
                }
            }
        }
    }

    public void show() {
        try {
            this.show();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // === Inner / Anonymous Class: RoomFunctionDialog$a ===
    // Source file: SourceFile
    public final class RoomFunctionDialog$a extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
        final int a;

        RoomFunctionDialog$a(int p0) {
            this.a = p0;
            super();
        }

        public void getItemOffsets(android.graphics.Rect p0, android.view.View p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$State p3) {
            t.f(p0, "outRect");
            t.f(p1, "view");
            t.f(p2, "parent");
            t.f(p3, "state");
            this.getItemOffsets(p0, p1, p2, p3);
            p0.top = this.a;
            p0.bottom = this.a;
        }

    }
}
