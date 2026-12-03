package com.kiyo.mobile.room.dialog.pk;

import android.os.Handler;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.kiyo.mobile.room.avroom.widget.pk.a;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.room.presenter.video.b;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import e9.b;
import j9.c;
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
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/pk/PkItemInfoAdapter;Lcom/kiyo/mobile/room/presenter/video/c;Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;>;Lcom/kiyo/mobile/room/presenter/video/c;
@b("Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;")
public final class PkPreparedStartSearchDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.c {
    public static final com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog$a q;
    static final kotlin.reflect.j[] r;
    private androidx.appcompat.widget.AppCompatEditText m;
    private androidx.appcompat.widget.AppCompatTextView n;
    private final com.tongdaxing.erban.libcommon.ext.n o;
    private final kotlin.f p;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPreparedStartSearchDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPreparedStartSearchDialog.r = new j[][1];
        PkPreparedStartSearchDialog$a v0 = new PkPreparedStartSearchDialog$a(0);
        PkPreparedStartSearchDialog.q = v0;
    }

    public PkPreparedStartSearchDialog() {
        super();
        n v0 = new n();
        this.o = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, PkPreparedStartSearchDialog$delayHandler$2.INSTANCE);
        this.p = v0;
    }

    private static final boolean B4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3) {
        t.f(p0, "this$0");
        if (p2 == 3) {
            p0.f.setRefreshing(1);
            AbstractMvpPresenter v0 = p0.getMvpPresenter();
            if (p0.m != 0) {
                Editable v1 = p0.m.getText();
                if (v1 != 0) {
                    String v1 = v1.toString();
                    if (v1 == 0) {
                    }
                    ((PkViewPresenter) v0).f("");
                    if (p0.m != 0) {
                        p0.Q3(p0.m);
                    }
                    if (p2 == 3) {
                    } else {
                    }
                    return 0;
                }
            }
        }
    }

    private static final void C4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "this$0");
        t.f(p1, "$it");
        a v0 = p0.z4();
        if (v0 != 0) {
            v0.l2(p1);
        }
        p0.dismiss();
    }

    private final void D4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.o.b(this, PkPreparedStartSearchDialog.r[0], p0);
    }

    public static void t4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        PkPreparedStartSearchDialog.C4(p0, p1);
    }

    public static boolean u4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3) {
        boolean p0 = PkPreparedStartSearchDialog.B4(p0, p1, p2, p3);
        return p0;
    }

    public static final androidx.appcompat.widget.AppCompatEditText v4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0) {
        return p0.m;
    }

    public static final com.kiyo.mobile.room.avroom.widget.pk.a w4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0) {
        a p0 = p0.z4();
        return p0;
    }

    private final android.os.Handler y4() {
        Object v0 = this.p.getValue();
        return ((Handler) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.a z4() {
        Object v0 = this.o.a(this, PkPreparedStartSearchDialog.r[0]);
        return ((a) v0);
    }

    protected com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter A4() {
        PkItemInfoAdapter v0 = new PkItemInfoAdapter(1);
        return v0;
    }

    public void D1(java.util.List p0, long p1, long p2) {
        b.b(this, p0, p1, p2, p3, p4);
    }

    public void K(java.util.List p0) {
        b.c(this, p0);
    }

    public void S(java.util.List p0) {
        this.c4(p0);
    }

    protected void V3() {
        return;
    }

    protected int W3() {
        return R.layout.dialog_layout_pk_prepared_start_search;
    }

    protected int X3() {
        return 80;
    }

    protected boolean Z3() {
        return 1;
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public boolean f4() {
        return 0;
    }

    public boolean g4() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        PkItemInfoAdapter v0 = this.A4();
        return v0;
    }

    public void j(java.util.ArrayList p0) {
        b.d(this, p0);
    }

    protected void l4() {
        if (this.m != 0) {
            f v1 = new f(this);
            this.m.setOnEditorActionListener(v1);
        }
        if (this.n != 0) {
            PkPreparedStartSearchDialog$b v1 = new PkPreparedStartSearchDialog$b(this);
            this.n.setOnClickListener(v1);
        }
        ((PkItemInfoAdapter) this.h).setOnItemClickListener(this);
        ((PkItemInfoAdapter) this.h).setOnItemChildClickListener(this);
    }

    protected void m4(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.input_edit);
        this.m = ((AppCompatEditText) v0);
        View p0 = p0.findViewById(R.id.tv_cancel);
        this.n = ((AppCompatTextView) p0);
    }

    public void onDestroyView() {
        Handler v0 = this.y4();
        v0.removeCallbacksAndMessages(0);
        this.onDestroyView();
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.n4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((PkItemInfoAdapter) this.h).getData();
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
                    if (((HomeRoom) p0) != 0) {
                        i p1 = this.getDialogManager();
                        String v2 = ((HomeRoom) p0).getNick();
                        new Object[][1][0] = v2;
                        String p2 = this.getString(R.string.pk_prepared_start_invite_tips, new Object[][1]);
                        e v1 = new e(this, ((HomeRoom) p0));
                        p1.x(p2, 1, v1);
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.n4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((PkItemInfoAdapter) this.h).getData();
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
                    if (((HomeRoom) p0) != 0) {
                        t.e(this.d, "mContext");
                        long v0 = ((HomeRoom) p0).getUid();
                        UserInfoActivity.l.a(this.d, v0, v1);
                    }
                }
            }
        }
    }

    public void x(java.util.List p0) {
        b.a(this, p0);
    }

    public final void x4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.D4(p0);
    }

    // === Inner / Anonymous Class: PkPreparedStartSearchDialog$a ===
    // Source file: SourceFile
    public final class PkPreparedStartSearchDialog$a {
        private PkPreparedStartSearchDialog$a() {
            super();
        }

        public PkPreparedStartSearchDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog a() {
            PkPreparedStartSearchDialog v0 = new PkPreparedStartSearchDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkPreparedStartSearchDialog$b ===
    // Source file: SourceFile
    public final class PkPreparedStartSearchDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog a;

        PkPreparedStartSearchDialog$b(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPreparedStartSearchDialog.w4(this.a);
            if (p0 != 0) {
                p0.S0();
            }
            AppCompatEditText p0 = PkPreparedStartSearchDialog.v4(this.a);
            if (p0 != 0) {
                this.a.Q3(p0);
            }
            this.a.dismiss();
        }

    }
}
