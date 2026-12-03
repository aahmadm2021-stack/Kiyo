package com.kiyo.mobile.ui.widget.dialog;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.video.MicroApplyListAdapter;
import com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter;
import com.tongdaxing.erban.databinding.DialogMicroApplyListBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import e9.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpDialogFragment<Lcom/kiyo/mobile/room/presenter/video/a;Lcom/kiyo/mobile/room/presenter/video/MicroApplyListPresenter;>;Lcom/kiyo/mobile/room/presenter/video/a;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/room/presenter/video/MicroApplyListPresenter;")
public final class MicroApplyListDialog extends com.kiyo.mobile.base.fragment.BaseMvpDialogFragment implements com.kiyo.mobile.room.presenter.video.a, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog$a o;
    static final kotlin.reflect.j[] p;
    private final com.hi.dhl.binding.databind.b l;
    private final kotlin.f m;
    private androidx.appcompat.widget.AppCompatTextView n;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(MicroApplyListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogMicroApplyListBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        MicroApplyListDialog.p = new j[][1];
        MicroApplyListDialog$a v0 = new MicroApplyListDialog$a(0);
        MicroApplyListDialog.o = v0;
    }

    public MicroApplyListDialog() {
        super();
        new b().<init>(DialogMicroApplyListBinding.class, this, 0, 4, 0);
        this.l = new b();
        f v0 = g.a(LazyThreadSafetyMode.NONE, MicroApplyListDialog$_adapter$2.INSTANCE);
        this.m = v0;
    }

    public static void R3(com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog p0, android.widget.CompoundButton p1, boolean p2) {
        MicroApplyListDialog.W3(p0, p1, p2);
    }

    public static void S3(com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        MicroApplyListDialog.V3(p0, p1);
    }

    private final com.kiyo.mobile.room.avroom.adapter.video.MicroApplyListAdapter T3() {
        Object v0 = this.m.getValue();
        return ((MicroApplyListAdapter) v0);
    }

    private final com.tongdaxing.erban.databinding.DialogMicroApplyListBinding U3() {
        ViewDataBinding v0 = this.l.f(this, MicroApplyListDialog.p[0]);
        return ((DialogMicroApplyListBinding) v0);
    }

    private static final void V3(com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        t.f(p0, "this$0");
        p0.X3(p1);
    }

    private static final void W3(com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog p0, android.widget.CompoundButton p1, boolean p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((MicroApplyListPresenter) p0).f(p2);
    }

    public void B1(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        RoomEvent v1 = new RoomEvent();
        RoomEvent v1 = v1.setEvent(54);
        RoomEvent v1 = v1.setLianMicroAgree(1);
        v0.onNext(v1);
        this.j2(p0);
    }

    public final void X3(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 == 0) {
            return;
        }
        int v0 = p0.getEvent();
        if (v0 != 6) {
            if (v0 != 55) {
                if (v0 != 56) {
                } else {
                    RoomMicroApplyInfo p0 = p0.getRoomMicroApplyInfo();
                    this.j2(p0);
                    AbstractMvpPresenter p0 = this.getMvpPresenter();
                    ((MicroApplyListPresenter) p0).c();
                }
            }
        }
    }

    public void d1(boolean p0) {
        if (this.n == 0) {
        } else {
            if (p0 != 0) {
            } else {
            }
            String v1 = this.getString(R.string.can_not_link_to_micro);
            this.n.setText(v1);
        }
        if (p0 == 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((MicroApplyListPresenter) p0).c();
        }
    }

    public int getRootLayoutId() {
        return R.layout.dialog_micro_apply_list;
    }

    public void initiate() {
        DialogMicroApplyListBinding v0 = this.U3();
        RecyclerView$ItemAnimator v1 = v0.rvApplyList.getItemAnimator();
        if ((v1 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        LinearLayoutManager v1 = new LinearLayoutManager(this.d);
        v0.rvApplyList.setLayoutManager(v1);
        v0.rvApplyList.setHasFixedSize(1);
        MicroApplyListAdapter v1 = this.T3();
        v0.rvApplyList.setAdapter(v1);
        MicroApplyListAdapter v0 = this.T3();
        DialogMicroApplyListBinding v1 = this.U3();
        v0.setEmptyView(R.layout.layout_empty_micro_apply_list, v1.rvApplyList);
        MicroApplyListAdapter v0 = this.T3();
        View v0 = v0.getEmptyView();
        View v0 = v0.findViewById(R.id.tv_micro_apply_default);
        this.n = ((AppCompatTextView) v0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.getIsCanConnectMic();
        DialogMicroApplyListBinding v1 = this.U3();
        v1.switchMicro.setChecked(v0);
        if (this.n == 0) {
        } else {
            if (v0 != 0) {
            } else {
            }
            String v0 = this.getString(R.string.can_not_link_to_micro);
            this.n.setText(v0);
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MicroApplyListPresenter) v0).c();
        IMNetEaseManager v0 = IMNetEaseManager.get();
        a v1 = new a(this);
        v0.subscribeChatRoomEventObservable(v1, this);
    }

    public void j2(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        RoomEvent v1 = new RoomEvent();
        RoomEvent v1 = v1.setEvent(57);
        RoomEvent v1 = v1.setRoomMicroApplyInfo(p0);
        v0.onNext(v1);
        if (p0 == 0) {
            return;
        }
        int v1 = p0.getTotal();
        Integer v1 = Integer.valueOf(v1);
        new Object[][1][0] = v1;
        String v0 = this.getString(R.string.link_to_micro_member_count, new Object[][1]);
        t.e(v0, "getString(...)");
        DialogMicroApplyListBinding v1 = this.U3();
        v1.tvNum.setText(v0);
        MicroApplyListAdapter v0 = this.T3();
        List p0 = p0.getApplyList();
        v0.setNewData(p0);
    }

    public void onDestroyView() {
        MicroApplyListAdapter v0 = this.T3();
        v0.setOnItemChildClickListener(0);
        this.onDestroyView();
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        t.f(p0, "adapter");
        t.f(p1, "view");
        MicroApplyListAdapter p0 = this.T3();
        List p0 = p0.getData();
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
                    if (((MicroApplyInfo) p0) != 0) {
                        int p2 = ((MicroApplyInfo) p0).getItemType();
                        if (p2 != 0) {
                            if (p2 != 1) {
                            } else {
                                int p1 = p1.getId();
                                if (R.id.iv_shut_down == p1) {
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                ((MicroApplyListPresenter) p0).d(0);
                                int p1 = p1.getId();
                                if (p1 != R.id.iv_accept) {
                                if (p1 == R.id.iv_reject) { /* -> :cond_65 */ }
                                AbstractMvpPresenter p1 = this.getMvpPresenter();
                                ((MicroApplyListPresenter) p1).e(((MicroApplyListPresenter) p0));
                                } else {
                                AbstractMvpPresenter p1 = this.getMvpPresenter();
                                ((MicroApplyListPresenter) p1).a(((MicroApplyListPresenter) p0));
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onSetListener() {
        MicroApplyListAdapter v0 = this.T3();
        v0.setOnItemChildClickListener(this);
        DialogMicroApplyListBinding v0 = this.U3();
        b v1 = new b(this);
        v0.switchMicro.setOnCheckedChangeListener(v1);
    }

    // === Inner / Anonymous Class: MicroApplyListDialog$a ===
    // Source file: SourceFile
    public final class MicroApplyListDialog$a {
        private MicroApplyListDialog$a() {
            super();
        }

        public MicroApplyListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog a() {
            MicroApplyListDialog v0 = new MicroApplyListDialog();
            return v0;
        }

    }
}
