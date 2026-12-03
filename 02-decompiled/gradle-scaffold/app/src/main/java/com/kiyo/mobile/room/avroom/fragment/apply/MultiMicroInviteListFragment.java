package com.kiyo.mobile.room.avroom.fragment.apply;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiRoomInviteAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;
import v9.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/avroom/adapter/multi/MultiRoomInviteAdapter;Lcom/tongdaxing/xchat_core/room/view/IRoomInviteView;Lcom/tongdaxing/xchat_core/room/presenter/RoomInvitePresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomInviteView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomInvitePresenter;")
public final class MultiMicroInviteListFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.tongdaxing.xchat_core.room.view.IRoomInviteView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment$a h;
    private int g;

    static {
        MultiMicroInviteListFragment$a v0 = new MultiMicroInviteListFragment$a(0);
        MultiMicroInviteListFragment.h = v0;
    }

    public MultiMicroInviteListFragment() {
        super();
        this.g = -2;
    }

    private final void m4(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, int p1) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        String v1 = p0.getAccount();
        boolean v0 = v0.isOnMic(v1);
        if (v0 != 0) {
            String p0 = this.getString(R.string.user_already_on_micro);
            this.toast(p0);
            return;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            if (this.g != -2) {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                boolean v1 = v1.isHaveMemberOnMultiVideoRoomMicroPosition(this.g);
                if (v1 == 0) {
                } else {
                    AbstractMvpPresenter v1 = this.getMvpPresenter();
                    ((RoomInvitePresenter) v1).notifyUserOperator(p0, this.g, v0, p1);
                } else {
                    AvRoomDataManager v1 = AvRoomDataManager.get();
                    int v1 = v1.findMultiMicroFreePosition();
                    Integer v1 = Integer.valueOf(v1);
                    int v2 = v1.intValue();
                    if (v2 != -2147483648) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        int v1 = 0.intValue();
                        AbstractMvpPresenter v2 = this.getMvpPresenter();
                        ((RoomInvitePresenter) v2).notifyUserOperator(p0, v1, v0, p1);
                    }
                    if (v.a == 0) {
                        String p0 = this.getString(R.string.no_empty_mic);
                        this.toast(p0);
                    }
                }
            }
        }
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        MultiRoomInviteAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        ((MultiRoomInviteAdapter) this.c).setOnItemChildClickListener(this);
    }

    public void h4(boolean p0) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((RoomInvitePresenter) p0).requestChatMemberByPage(0);
        } else {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            if (this.c != 0) {
                List v1 = ((MultiRoomInviteAdapter) this.c).getData();
                boolean v1 = a.a(v1);
                if (v1 != 0) {
                } else {
                    List v0 = ((MultiRoomInviteAdapter) this.c).getData();
                    int v0 = v0.size();
                }
            }
            ((RoomInvitePresenter) p0).requestChatMemberByPage((v0 + 1));
        }
    }

    protected com.kiyo.mobile.room.avroom.adapter.multi.MultiRoomInviteAdapter l4() {
        MultiRoomInviteAdapter v0 = new MultiRoomInviteAdapter();
        return v0;
    }

    public void onGetVideoRoomMembersListResult(java.util.List p0, int p1) {
        a.a(this, p0, p1);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            int v0 = p0.getInt("INVITE_MICRO_POSITION", -2);
        }
        this.g = v0;
    }

    public void onInviteUserUpMicroStateChanged(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, int p1) {
        t.f(p0, "imChatRoomMember");
        if (((MultiRoomInviteAdapter) this.c) != 0) {
            ((MultiRoomInviteAdapter) this.c).i(p0, p1);
        }
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((MultiRoomInviteAdapter) this.c).getData();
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
                    if (((IMChatRoomMember) p0) != 0) {
                        this.m4(((IMChatRoomMember) p0), p2);
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomInvitePresenter) v0).requestChatMemberByPage(0);
    }

    public void onRequestMemberListResult(java.util.List p0) {
        String v0 = this.getString(R.string.invite_mic_no_people);
        this.S3(p0, v0);
    }

    // === Inner / Anonymous Class: MultiMicroInviteListFragment$a ===
    // Source file: SourceFile
    public final class MultiMicroInviteListFragment$a {
        private MultiMicroInviteListFragment$a() {
            super();
        }

        public MultiMicroInviteListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public static com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment b(com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment$a p0, int p1, int p2, Object p3) {
            if ((p2 & 1) != 0) {
            }
            MultiMicroInviteListFragment p0 = p0.a(-2);
            return p0;
        }

        public final com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment a(int p0) {
            MultiMicroInviteListFragment v0 = new MultiMicroInviteListFragment();
            Bundle v1 = new Bundle();
            v1.putInt("INVITE_MICRO_POSITION", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
