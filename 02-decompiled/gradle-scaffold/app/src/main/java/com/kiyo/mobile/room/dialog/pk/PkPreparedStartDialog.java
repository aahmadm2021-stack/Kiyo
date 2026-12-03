package com.kiyo.mobile.room.dialog.pk;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/pk/PkItemInfoAdapter;Lcom/kiyo/mobile/room/presenter/video/c;Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;>;Lcom/kiyo/mobile/room/presenter/video/c;
@b("Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;")
public final class PkPreparedStartDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.c {
    public static final com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog$a q;
    static final kotlin.reflect.j[] r;
    private androidx.appcompat.widget.AppCompatTextView m;
    private com.juxiao.androidx.widget.DrawableTextView n;
    private com.juxiao.androidx.widget.DrawableTextView o;
    private final com.tongdaxing.erban.libcommon.ext.n p;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPreparedStartDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPreparedStartDialog.r = new j[][1];
        PkPreparedStartDialog$a v0 = new PkPreparedStartDialog$a(0);
        PkPreparedStartDialog.q = v0;
    }

    public PkPreparedStartDialog() {
        super();
        n v0 = new n();
        this.p = v0;
    }

    private final void A4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.p.b(this, PkPreparedStartDialog.r[0], p0);
    }

    public static void t4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        PkPreparedStartDialog.z4(p0, p1);
    }

    public static final com.kiyo.mobile.room.avroom.widget.pk.a u4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0) {
        a p0 = p0.w4();
        return p0;
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.a w4() {
        Object v0 = this.p.a(this, PkPreparedStartDialog.r[0]);
        return ((a) v0);
    }

    private final void y4(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        i v0 = this.getDialogManager();
        String v3 = p0.getNick();
        new Object[][1][0] = v3;
        String v2 = this.getString(R.string.pk_prepared_start_invite_tips, new Object[][1]);
        d v3 = new d(this, p0);
        v0.x(v2, 1, v3);
    }

    private static final void z4(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "this$0");
        t.f(p1, "$homeRoom");
        a v0 = p0.w4();
        if (v0 != 0) {
            v0.l2(p1);
        }
        p0.dismiss();
    }

    public void D1(java.util.List p0, long p1, long p2) {
        b.b(this, p0, p1, p2, p3, p4);
    }

    public void K(java.util.List p0) {
        b.c(this, p0);
    }

    public void S(java.util.List p0) {
        b.e(this, p0);
    }

    protected int W3() {
        return R.layout.dialog_layout_pk_prepared_start;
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

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        PkItemInfoAdapter v0 = this.x4();
        return v0;
    }

    public void j(java.util.ArrayList p0) {
        this.c4(p0);
    }

    protected void j4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((PkViewPresenter) v0).d(v1);
    }

    protected void l4() {
        if (this.m != 0) {
            PkPreparedStartDialog$b v1 = new PkPreparedStartDialog$b(this);
            this.m.setOnClickListener(v1);
        }
        if (this.n != 0) {
            PkPreparedStartDialog$c v1 = new PkPreparedStartDialog$c(this);
            this.n.setOnClickListener(v1);
        }
        if (this.o != 0) {
            PkPreparedStartDialog$d v1 = new PkPreparedStartDialog$d(this);
            this.o.setOnClickListener(v1);
        }
        ((PkItemInfoAdapter) this.h).setOnItemClickListener(this);
        ((PkItemInfoAdapter) this.h).setOnItemChildClickListener(this);
    }

    protected void m4(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.tv_rule);
        this.m = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.tv_pk_random);
        this.n = ((DrawableTextView) v0);
        View p0 = p0.findViewById(R.id.tv_pk_friends);
        this.o = ((DrawableTextView) p0);
    }

    protected void o4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((PkViewPresenter) v0).d(v1);
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        a v0 = this.w4();
        if (v0 != 0) {
            v0.u0();
        }
        this.A4(0);
        this.onDismiss(p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.n4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((PkItemInfoAdapter) this.h).getData();
        t.c(p0);
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p2 >= 0) {
                int v0 = p0.size();
                if (p2 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((HomeRoom) p0) != 0) {
                        if (p1 != 0) {
                            int p1 = p1.getId();
                            Integer v0 = Integer.valueOf(p1);
                        }
                        if (v0 == 0) {
                        } else {
                            int p1 = v0.intValue();
                            if (p1 == R.id.tv_search) {
                                a p0 = this.w4();
                                if (p0 != 0) {
                                p0.Z0();
                                }
                                this.dismiss();
                            } else {
                                if (v0 == 0) {
                                } else {
                                int p1 = v0.intValue();
                                if (p1 == R.id.tv_invite_pk) {
                                this.y4(p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        this.onItemClick(p0, p1, p2);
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
                        if (((HomeRoom) p0).itemType != 1) {
                        } else {
                        }
                        if (0 != 0) {
                        }
                        if (((HomeRoom) p0) != 0) {
                            t.e(this.d, "mContext");
                            long v0 = ((HomeRoom) p0).getUid();
                            UserInfoActivity.l.a(this.d, v0, 0);
                        }
                    }
                }
            }
        }
    }

    public void p4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((PkViewPresenter) v0).d(v1);
    }

    public final void v4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.A4(p0);
    }

    public void x(java.util.List p0) {
        b.a(this, p0);
    }

    protected com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter x4() {
        PkItemInfoAdapter v0 = new PkItemInfoAdapter(0, 1, 0);
        return v0;
    }

    // === Inner / Anonymous Class: PkPreparedStartDialog$a ===
    // Source file: SourceFile
    public final class PkPreparedStartDialog$a {
        private PkPreparedStartDialog$a() {
            super();
        }

        public PkPreparedStartDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog a() {
            PkPreparedStartDialog v0 = new PkPreparedStartDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkPreparedStartDialog$b ===
    // Source file: SourceFile
    public final class PkPreparedStartDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog a;

        PkPreparedStartDialog$b(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPreparedStartDialog.u4(this.a);
            if (p0 != 0) {
                p0.X();
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: PkPreparedStartDialog$c ===
    // Source file: SourceFile
    public final class PkPreparedStartDialog$c extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog a;

        PkPreparedStartDialog$c(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPreparedStartDialog.u4(this.a);
            if (p0 != 0) {
                p0.A();
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: PkPreparedStartDialog$d ===
    // Source file: SourceFile
    public final class PkPreparedStartDialog$d extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog a;

        PkPreparedStartDialog$d(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPreparedStartDialog.u4(this.a);
            if (p0 != 0) {
                p0.k0();
            }
            this.a.dismiss();
        }

    }
}
