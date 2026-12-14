package com.kiyo.mobile.room.dialog.audioPk;

import com.kiyo.mobile.R;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.audioPk.AudioPkInviteFriendsAdapter;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkInviteFriendsListDialog;
import com.kiyo.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.kiyo.mobile.utils.h;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInviteFriendEntity;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import h9.r;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(AudioPkPresenter.class)
public final class AudioPkInviteFriendsListDialog extends BaseMvpListStatusDialogFragment<AudioPkInviteFriendsAdapter, fa.b, AudioPkPresenter> implements fa.b {
    private AppCompatImageView n;
    private View o;
    private final v p = new v();
    static final /* synthetic */ j[] r = {u.f(new MutablePropertyReference1Impl(AudioPkInviteFriendsListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/audioPk/AudioPkInviteFriendsListDialogDelegate;", 0))};
    public static final a q = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkInviteFriendsListDialog a() {
            return new AudioPkInviteFriendsListDialog();
        }

        private a() {
        }
    }

    private final r m6() {
        return (r) this.p.a(this, r[0]);
    }

    public static final q o6(final AudioPkInviteFriendsListDialog audioPkInviteFriendsListDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.q
            public final Object invoke(Object obj) {
                return AudioPkInviteFriendsListDialog.p6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q p6(AudioPkInviteFriendsListDialog audioPkInviteFriendsListDialog, View view) {
        audioPkInviteFriendsListDialog.dismiss();
        r rVarM6 = audioPkInviteFriendsListDialog.m6();
        if (rVarM6 != null) {
            rVarM6.w0();
        }
        return q.a;
    }

    public static final void q6(AudioPkInviteFriendsListDialog audioPkInviteFriendsListDialog, View view) {
        audioPkInviteFriendsListDialog.dismiss();
    }

    private final void r6(r rVar) {
        this.p.b(this, r[0], rVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_audio_pk_invite_friends_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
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
        getMvpPresenter().h(W5());
    }

    @Override // fa.b
    public void Z1(AudioPkInviteFriendEntity audioPkInviteFriendEntity) {
        r rVarM6;
        if (audioPkInviteFriendEntity == null || (rVarM6 = m6()) == null) {
            return;
        }
        rVarM6.g4(audioPkInviteFriendEntity);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        AppCompatImageView appCompatImageView = this.n;
        if (appCompatImageView != null) {
            com.tongdaxing.erban.libcommon.ext.b.k(appCompatImageView, new l() { // from class: h9.o
                public final Object invoke(Object obj) {
                    return AudioPkInviteFriendsListDialog.o6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
                }
            });
        }
        View view = this.o;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: h9.p
                public final void onClick(View view2) {
                    AudioPkInviteFriendsListDialog.q6(this.a, view2);
                }
            });
        }
        ((AudioPkInviteFriendsAdapter) this.i).setOnItemClickListener(this);
        ((AudioPkInviteFriendsAdapter) this.i).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        kotlin.jvm.internal.r.h(view, "view");
        this.o = view.findViewById(R.id.blank_close);
        this.n = view.findViewById(R.id.btn_back);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().h(W5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().h(W5());
    }

    @Override // fa.b
    public void h1(List list) {
        R5(list);
    }

    public final void l6(r rVar) {
        r6(rVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public AudioPkInviteFriendsAdapter X5() {
        return new AudioPkInviteFriendsAdapter();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkMatchSuccess() {
        dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AudioPkInviteFriendEntity audioPkInviteFriendEntity = (AudioPkInviteFriendEntity) (baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null);
        if (audioPkInviteFriendEntity == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.textInvitePk) {
            if (numValueOf != null && numValueOf.intValue() == R.id.itemRoot) {
                h.c(this.d, audioPkInviteFriendEntity.getUid());
                return;
            }
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        String strValueOf = String.valueOf(currentRoomInfo != null ? Long.valueOf(currentRoomInfo.getRoomId()) : null);
        if (strValueOf.length() == 0) {
            return;
        }
        getMvpPresenter().e(audioPkInviteFriendEntity, strValueOf);
    }
}