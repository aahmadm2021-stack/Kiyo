package com.kiyo.mobile.room.avroom.fragment.pk;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.kiyo.mobile.room.avroom.widget.pk.a;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.room.presenter.video.b;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import p6.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/avroom/adapter/pk/PkItemInfoAdapter;Lcom/kiyo/mobile/room/presenter/video/c;Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;>;Lcom/kiyo/mobile/room/presenter/video/c;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;")
public final class PkPreparedStartFriendItemFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.room.presenter.video.c, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment$a i;
    static final kotlin.reflect.j[] j;
    private boolean g;
    private final com.tongdaxing.erban.libcommon.ext.n h;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPreparedStartFriendItemFragment.class, "_innerDelegate", "get_innerDelegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPreparedStartFriendItemFragment.j = new j[][1];
        PkPreparedStartFriendItemFragment$a v0 = new PkPreparedStartFriendItemFragment$a(0);
        PkPreparedStartFriendItemFragment.i = v0;
    }

    public PkPreparedStartFriendItemFragment() {
        super();
        n v0 = new n();
        this.h = v0;
    }

    public static void l4(com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        PkPreparedStartFriendItemFragment.o4(p0, p1);
    }

    private static final void o4(com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "this$0");
        t.f(p1, "$it");
        a p0 = p0.m4();
        if (p0 != 0) {
            p0.l2(p1);
        }
    }

    public void D1(java.util.List p0, long p1, long p2) {
        b.b(this, p0, p1, p2, p3, p4);
    }

    public void K(java.util.List p0) {
        this.R3(p0);
    }

    public void S(java.util.List p0) {
        b.e(this, p0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        PkItemInfoAdapter v0 = this.n4();
        return v0;
    }

    protected void Z3() {
        ((PkItemInfoAdapter) this.c).setOnItemChildClickListener(this);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((PkViewPresenter) v0).c(v1, this.g);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((PkViewPresenter) v0).c(v1, this.g);
    }

    public void j(java.util.ArrayList p0) {
        b.d(this, p0);
    }

    public final com.kiyo.mobile.room.avroom.widget.pk.a m4() {
        Object v0 = this.h.a(this, PkPreparedStartFriendItemFragment.j[0]);
        return ((a) v0);
    }

    protected com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter n4() {
        PkItemInfoAdapter v0 = new PkItemInfoAdapter(0, 1, 0);
        return v0;
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            boolean v0 = p0.getBoolean("FRIEND_TYPE", 0);
        }
        this.g = v0;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((PkItemInfoAdapter) this.c).getData();
        t.c(p0);
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p2 >= 0) {
                int v0 = p0.size();
                if (p2 < v0) {
                    if (p1 != 0) {
                        int p1 = p1.getId();
                        if (p1 == R.id.tv_invite_pk) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            Object p0 = 0.get(p2);
                            if (((HomeRoom) p0) != 0) {
                                i p1 = this.getDialogManager();
                                String v0 = ((HomeRoom) p0).getNick();
                                new Object[][1][0] = v0;
                                String p2 = this.getString(R.string.pk_prepared_start_invite_tips, new Object[][1]);
                                a v0 = new a(this, ((HomeRoom) p0));
                                p1.x(p2, 0, v0);
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((PkViewPresenter) v0).c(v1, this.g);
    }

    public final void p4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.h.b(this, PkPreparedStartFriendItemFragment.j[0], p0);
    }

    public void x(java.util.List p0) {
        b.a(this, p0);
    }

    // === Inner / Anonymous Class: PkPreparedStartFriendItemFragment$a ===
    // Source file: SourceFile
    public final class PkPreparedStartFriendItemFragment$a {
        private PkPreparedStartFriendItemFragment$a() {
            super();
        }

        public PkPreparedStartFriendItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment a(boolean p0) {
            PkPreparedStartFriendItemFragment v0 = new PkPreparedStartFriendItemFragment();
            Bundle v1 = new Bundle();
            v1.putBoolean("FRIEND_TYPE", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
