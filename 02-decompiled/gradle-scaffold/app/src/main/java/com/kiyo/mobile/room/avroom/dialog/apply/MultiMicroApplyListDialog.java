package com.kiyo.mobile.room.avroom.dialog.apply;

import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.d;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import e9.b;
import j9.c;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/multi/MultiMicroApplyAdapter;Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class MultiMicroApplyListDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.e {
    public static final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog$a q;
    private com.juxiao.androidx.widget.DrawableTextView m;
    private com.juxiao.androidx.widget.DrawableTextView n;
    private androidx.constraintlayout.widget.Group o;
    private com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog$b p;

    static {
        MultiMicroApplyListDialog$a v0 = new MultiMicroApplyListDialog$a(0);
        MultiMicroApplyListDialog.q = v0;
    }

    public MultiMicroApplyListDialog() {
        super();
    }

    public void C0() {
        a.q(this);
    }

    public void D3(java.util.List p0) {
        String v0 = this.getString(R.string.no_people_apply_connect);
        this.e4(p0, v0, R.mipmap.ic_multi_video_no_people_apply);
    }

    public void F0(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.r(this, p0);
    }

    public void G2() {
        d.i(this);
    }

    public void J1() {
        d.n(this);
    }

    public void L0(java.util.List p0) {
        a.k(this, p0);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p0) {
        a.h(this, p0);
    }

    public void N(com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p0) {
        a.g(this, p0);
    }

    public void O0() {
        a.c(this);
    }

    public void R1() {
        d.d(this);
    }

    public void S1() {
        a.p(this);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public void U2(com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p0) {
        d.g(this, p0);
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    protected int W3() {
        return R.layout.dialog_layout_multi_micro_apply_list;
    }

    public void X2() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isApplyMicroInMultiVideoRoom();
        if (this.o == 0) {
        } else {
            if (v0 != 0) {
            } else {
            }
            this.o.setVisibility(0);
        }
        this.q4(1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    protected int X3() {
        return 80;
    }

    public void Z(int p0) {
        d.a(this, p0);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    protected boolean Z3() {
        return 1;
    }

    public void b1(java.util.List p0) {
        d.f(this, p0);
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public void c1(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.t(this, p0);
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        a.b(this, p0, p1);
    }

    public void d3() {
        a.m(this);
    }

    public void dismiss() {
        this.dismiss();
        if (this.p != 0) {
            this.p.a();
        }
    }

    public void e2(Long p0) {
        d.k(this, p0);
    }

    public void f0() {
        a.j(this);
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        MultiMicroApplyAdapter v0 = this.t4();
        return v0;
    }

    public void j3(int p0) {
        ((MultiMicroApplyAdapter) this.h).i(p0);
        List p0 = ((MultiMicroApplyAdapter) this.h).getData();
        boolean v0 = p0.isEmpty();
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            String p0 = this.getString(R.string.no_people_apply_connect);
            this.showNoData(R.mipmap.ic_multi_video_no_people_apply, p0);
        }
        if (this.o == 0) {
        } else {
            this.o.setVisibility(0);
        }
    }

    protected void j4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void k(java.util.List p0) {
        d.h(this, p0);
    }

    public void l0() {
        d.j(this);
    }

    public void l3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0) {
        d.w(this, p0);
    }

    protected void l4() {
        if (this.m != 0) {
            MultiMicroApplyListDialog$c v1 = new MultiMicroApplyListDialog$c(this);
            this.m.setOnClickListener(v1);
        }
        if (this.n != 0) {
            MultiMicroApplyListDialog$d v1 = new MultiMicroApplyListDialog$d(this);
            this.n.setOnClickListener(v1);
        }
        ((MultiMicroApplyAdapter) this.h).setOnItemChildClickListener(this);
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.s(this, p0);
    }

    public void m1() {
        d.p(this);
    }

    protected void m4(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.tv_video_living);
        this.m = ((DrawableTextView) v0);
        View v0 = p0.findViewById(R.id.tv_voice_living);
        this.n = ((DrawableTextView) v0);
        View p0 = p0.findViewById(R.id.group_apply);
        this.o = ((Group) p0);
        if (((Group) p0) == 0) {
        } else {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isApplyMicroInMultiVideoRoom();
            if (v0 != 0) {
            } else {
            }
            ((Group) p0).setVisibility(0);
        }
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    protected void o4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void onDestroyView() {
        this.p = 0;
        this.onDestroyView();
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGrabRoomLuckyBagAlreadyReceived() {
        a.b(this);
    }

    public void onGrabRoomLuckyBagReset() {
        a.c(this);
    }

    public void onGrabRoomLuckyBagResult(int p0) {
        a.d(this, p0);
    }

    public void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        a.e(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.n4();
        if (p0 == 0) {
            if (p1 != 0) {
                int p1 = p1.getId();
                if (p1 == R.id.tv_cancel) {
                } else {
                }
                if (0 == 0) {
                } else {
                    List p1 = ((MultiMicroApplyAdapter) this.h).getData();
                    t.c(p1);
                    boolean v1 = ((Collection) p1).isEmpty();
                    if ((v1 ^ 1) != 0) {
                        if (p2 >= 0) {
                            int v1 = p1.size();
                            if (p2 < v1) {
                            } else {
                            }
                            if (0 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                                Object p0 = 0.get(p2);
                                if (((MicroApplyInfo) p0) != 0) {
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) p0).d1(p2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void p(String p0) {
        d.l(this, p0);
    }

    public void p2() {
        d.q(this);
    }

    public void p4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void r(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        d.o(this, p0);
    }

    public void r2(java.util.List p0) {
        d.v(this, p0);
    }

    public void s2(long p0, boolean p1, com.tongdaxing.xchat_core.bean.user.UserInfo p2) {
        a.o(this, p0, p1, p2, p3);
    }

    public void s3() {
        d.m(this);
    }

    protected com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter t4() {
        MultiMicroApplyAdapter v0 = new MultiMicroApplyAdapter(0, 1, 0);
        return v0;
    }

    public void u2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.a(this, p0);
    }

    public final void u4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog$b p0) {
        this.p = p0;
    }

    public void v(long p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        d.e(this, p0, p1, p2);
    }

    public void v0() {
        d.b(this);
    }

    public final void v4() {
        this.q4(1);
        if (this.o == 0) {
        } else {
            this.o.setVisibility(0);
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    // === Inner / Anonymous Class: MultiMicroApplyListDialog$a ===
    // Source file: SourceFile
    public final class MultiMicroApplyListDialog$a {
        private MultiMicroApplyListDialog$a() {
            super();
        }

        public MultiMicroApplyListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog a() {
            MultiMicroApplyListDialog v0 = new MultiMicroApplyListDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: MultiMicroApplyListDialog$b ===
    // Source file: SourceFile
    public abstract interface MultiMicroApplyListDialog$b {
        public abstract void a();

    }

    // === Inner / Anonymous Class: MultiMicroApplyListDialog$c ===
    // Source file: SourceFile
    public final class MultiMicroApplyListDialog$c extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog a;

        MultiMicroApplyListDialog$c(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            AbstractMvpPresenter p0 = this.a.getMvpPresenter();
            ((VideoRoomDetailPresenter) p0).c1(1);
        }

    }

    // === Inner / Anonymous Class: MultiMicroApplyListDialog$d ===
    // Source file: SourceFile
    public final class MultiMicroApplyListDialog$d extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog a;

        MultiMicroApplyListDialog$d(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            AbstractMvpPresenter p0 = this.a.getMvpPresenter();
            ((VideoRoomDetailPresenter) p0).c1(0);
        }

    }
}
