package com.kiyo.mobile.room.dialog.audioPk;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.e0;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.audioPk.AudioPkRankListInDialogAdapter;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment;
import com.kiyo.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentAudioPkCreatePkDialogBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkRankInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkRankItemBean;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import ih.g;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;
import vh.l;

@lf.b(AudioPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L168 [Self vs Other]: if (roomEvent != null && AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L542 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomAdmin() || AvRoomDataManager.get().isRoomOwner()) {
 */
public final class AudioPkCreatePkDialogFragment extends BaseMvpStatusDialogFragment<fa.b, AudioPkPresenter> implements fa.b {
    private LinearLayoutManager g;
    private final e h = new e(new c(this));
    private final String i;
    private boolean j;
    private AudioPkRankListInDialogAdapter k;
    private final v l;
    private AudioPkRankItemBean m;
    private boolean n;
    static final /* synthetic */ j[] p = {u.i(new PropertyReference1Impl(AudioPkCreatePkDialogFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentAudioPkCreatePkDialogBinding;", 0)), u.f(new MutablePropertyReference1Impl(AudioPkCreatePkDialogFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/audioPk/AudioPkAudioPkCreatePkDialogDelegate;", 0))};
    public static final a o = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkCreatePkDialogFragment a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("needAutomaticMatch", z);
            AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment = new AudioPkCreatePkDialogFragment();
            audioPkCreatePkDialogFragment.setArguments(bundle);
            return audioPkCreatePkDialogFragment;
        }

        private a() {
        }
    }

    public static final class b extends RecyclerView.ItemDecoration {
        b() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            r.h(rect, "outRect");
            r.h(view, "view");
            r.h(recyclerView, "parent");
            r.h(state, "state");
            rect.set(0, 0, 0, c0.a(11.0f));
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ Fragment a;

        public c(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = FragmentAudioPkCreatePkDialogBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (FragmentAudioPkCreatePkDialogBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.FragmentAudioPkCreatePkDialogBinding");
        }
    }

    public AudioPkCreatePkDialogFragment() {
        RoomInfo currentRoomInfo;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        this.i = String.valueOf((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? null : Long.valueOf(currentRoomInfo.getRoomId()));
        this.l = new v();
    }

    private final void A6(AudioPkRankInfo audioPkRankInfo) {
        Boolean inMatching = audioPkRankInfo.getInMatching();
        Boolean inPk = audioPkRankInfo.getInPk();
        Boolean bool = Boolean.TRUE;
        if (r.c(inMatching, bool) && r.c(inPk, bool)) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.STARTING);
        } else if (r.c(inMatching, bool)) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
        } else {
            AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
            if (audioPkHelper.isStarting() || audioPkHelper.isMatching()) {
                audioPkHelper.onEnterRoomSuccessInitState();
            }
        }
        z6();
        j6();
        e6();
    }

    private final void B6() {
        this.g = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = k6().roomPkRankRecyclerView;
        RecyclerView.LayoutManager layoutManager = this.g;
        if (layoutManager == null) {
            r.z("linearLayoutManager");
            layoutManager = null;
        }
        recyclerView.setLayoutManager(layoutManager);
        this.k = new AudioPkRankListInDialogAdapter();
        k6().roomPkRankRecyclerView.addItemDecoration(new b());
        k6().roomPkRankRecyclerView.setAdapter(this.k);
        AudioPkRankListInDialogAdapter audioPkRankListInDialogAdapter = this.k;
        if (audioPkRankListInDialogAdapter != null) {
            audioPkRankListInDialogAdapter.setEmptyView(R.layout.fragment_no_data, k6().roomPkRankRecyclerView);
        }
    }

    private final void C6() {
        h6("2");
    }

    public static final q D6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() != 12 && roomEvent.getEvent() != 11) {
                roomEvent = null;
            }
            if (roomEvent != null && AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                audioPkCreatePkDialogFragment.i6();
            }
        }
        return q.a;
    }

    public static final void E6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void F6() {
        k6().textMatch.setText(e0.b(R.string.audio_room_pk_match));
        com.tongdaxing.erban.libcommon.ext.b.h(k6().textClickCancelMatch);
        com.tongdaxing.erban.libcommon.ext.b.l(k6().imagePkTouzi);
        com.tongdaxing.erban.libcommon.ext.b.h(k6().svgaPkTouzi);
    }

    private final void G6() {
        k6().textMatch.setText(e0.b(R.string.audio_room_pk_matching));
        com.tongdaxing.erban.libcommon.ext.b.l(k6().textClickCancelMatch);
        com.tongdaxing.erban.libcommon.ext.b.h(k6().imagePkTouzi);
        com.tongdaxing.erban.libcommon.ext.b.l(k6().svgaPkTouzi);
    }

    private final void H6() {
        k6().textMatch.setText(e0.b(R.string.audio_room_pk_starting));
        com.tongdaxing.erban.libcommon.ext.b.h(k6().textClickCancelMatch);
        com.tongdaxing.erban.libcommon.ext.b.l(k6().imagePkTouzi);
        com.tongdaxing.erban.libcommon.ext.b.h(k6().svgaPkTouzi);
    }

    private final void I6(h9.a aVar) {
        this.l.b(this, p[1], aVar);
    }

    private final void J6(boolean z, AudioPkRankInfo audioPkRankInfo) {
        k6().textTitleSeason.setText(getString(R.string.audio_room_pk_season, new Object[]{z ? audioPkRankInfo.getTitle() : audioPkRankInfo.getLastTitle()}));
        k6().textCurrentWeek.setText(getString(R.string.audio_room_pk_season, new Object[]{audioPkRankInfo.getTitle()}));
        k6().textLastWeek.setText(getString(R.string.audio_room_pk_season, new Object[]{audioPkRankInfo.getLastTitle()}));
    }

    private final void e6() {
        if (this.n) {
            this.n = false;
            if (this.j) {
                AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
                if (audioPkHelper.isStarting()) {
                    ToastUtils.r(R.string.audio_room_pk_starting);
                    return;
                }
                AudioPKStateEnum state = audioPkHelper.getState();
                AudioPKStateEnum audioPKStateEnum = AudioPKStateEnum.START_MATCH;
                if (state == audioPKStateEnum || audioPkHelper.isMatching()) {
                    return;
                }
                audioPkHelper.updateState(audioPKStateEnum);
                getMvpPresenter().c(this.i);
            }
        }
    }

    private final void g6(AudioPkRankItemBean audioPkRankItemBean) {
        String str;
        this.m = audioPkRankItemBean;
        ConstraintLayout constraintLayout = k6().layoutMinePkInfo.getRoot();
        r.g(constraintLayout, "getRoot(...)");
        constraintLayout.setVisibility(audioPkRankItemBean != null ? 0 : 8);
        if (audioPkRankItemBean == null) {
            return;
        }
        h.j(k6().layoutMinePkInfo.imageAvatar, audioPkRankItemBean.getAvatar(), true, 0, 0, 12, (Object) null);
        TextView textView = k6().layoutMinePkInfo.textNickName;
        CharSequence nick = audioPkRankItemBean.getNick();
        if (nick == null) {
            nick = "";
        }
        textView.setText(nick);
        String rank = audioPkRankItemBean.getRank();
        int i = rank != null ? Integer.parseInt(rank) : 0;
        TextView textView2 = k6().layoutMinePkInfo.textRankNumber;
        String totalNum = audioPkRankItemBean.getTotalNum();
        textView2.setText(getString(R.string.audio_room_pk_rank_score, new Object[]{totalNum != null ? totalNum : ""}));
        String string = getString(R.string.audio_room_pk_house_rank);
        if (i > 99 || i == 0) {
            str = " 99+";
        } else {
            str = " " + i;
        }
        k6().layoutMinePkInfo.textRoomRank.setText(string + str);
    }

    private final void h6(String str) {
        RoomInfo currentRoomInfo;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        getMvpPresenter().g(String.valueOf((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? null : Long.valueOf(currentRoomInfo.getRoomId())), str);
    }

    private final void j6() {
        this.j = true;
    }

    private final FragmentAudioPkCreatePkDialogBinding k6() {
        return this.h.c(this, p[0]);
    }

    private final h9.a l6() {
        return (h9.a) this.l.a(this, p[1]);
    }

    private final void m6() {
        FragmentAudioPkCreatePkDialogBinding fragmentAudioPkCreatePkDialogBindingK6 = k6();
        Group group = fragmentAudioPkCreatePkDialogBindingK6.gExpandDate;
        r.g(group, "gExpandDate");
        if (group.getVisibility() == 0) {
            fragmentAudioPkCreatePkDialogBindingK6.gExpandDate.setVisibility(8);
            fragmentAudioPkCreatePkDialogBindingK6.imageArrow.animate().rotation(0.0f).start();
        }
    }

    private final void n6() {
        k6().spaceView.setOnClickListener(new View.OnClickListener() { // from class: h9.g
            public final void onClick(View view) {
                AudioPkCreatePkDialogFragment.o6(this.a, view);
            }
        });
        k6().textLastWeek.setOnClickListener(new View.OnClickListener() { // from class: h9.h
            public final void onClick(View view) {
                AudioPkCreatePkDialogFragment.p6(this.a, view);
            }
        });
        k6().textCurrentWeek.setOnClickListener(new View.OnClickListener() { // from class: h9.i
            public final void onClick(View view) {
                AudioPkCreatePkDialogFragment.r6(this.a, view);
            }
        });
        k6().imagePKRule.setOnClickListener(new View.OnClickListener() { // from class: h9.j
            public final void onClick(View view) {
                AudioPkCreatePkDialogFragment.s6(this.a, view);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(k6().textTitleSeason, new l() { // from class: h9.k
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.t6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(k6().layoutAutoMatch, new l() { // from class: h9.l
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.v6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(k6().layoutFindFriend, new l() { // from class: h9.m
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.x6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        k6().layoutMinePkInfo.bg.setOnClickListener(new View.OnClickListener() { // from class: h9.n
            public final void onClick(View view) {
                AudioPkCreatePkDialogFragment.q6(this.a, view);
            }
        });
    }

    public static final void o6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        audioPkCreatePkDialogFragment.dismissAllowingStateLoss();
    }

    public static final void p6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        audioPkCreatePkDialogFragment.h6("7");
    }

    public static final void q6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        AudioPkRankItemBean audioPkRankItemBean = audioPkCreatePkDialogFragment.m;
        if (audioPkRankItemBean != null) {
            Number numberValueOf = Long.valueOf(audioPkRankItemBean.getUid());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                com.kiyo.mobile.utils.h.c(audioPkCreatePkDialogFragment.d, numberValueOf.longValue());
            }
        }
    }

    public static final void r6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        audioPkCreatePkDialogFragment.h6("2");
    }

    public static final void s6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = audioPkCreatePkDialogFragment.d;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getAudioPkRuleUrl());
        FirebaseStatisticManager.onFirebaseEvent("click_PK_rule1");
    }

    public static final q t6(final AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.c
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.u6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q u6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        if (audioPkCreatePkDialogFragment.k6().gExpandDate.getVisibility() == 0) {
            audioPkCreatePkDialogFragment.m6();
        } else {
            audioPkCreatePkDialogFragment.k6().gExpandDate.setVisibility(0);
            Context context = audioPkCreatePkDialogFragment.d;
            r.g(context, "mContext");
            if (com.juxiao.androidx.international.utils.a.a(context)) {
                audioPkCreatePkDialogFragment.k6().imageArrow.animate().rotation(-90.0f).start();
            } else {
                audioPkCreatePkDialogFragment.k6().imageArrow.animate().rotation(90.0f).start();
            }
        }
        return q.a;
    }

    public static final q v6(final AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.e
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.w6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q w6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        if (!audioPkCreatePkDialogFragment.j) {
            return q.a;
        }
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.isStarting()) {
            ToastUtils.r(R.string.audio_room_pk_starting);
            return q.a;
        }
        AudioPKStateEnum state = audioPkHelper.getState();
        AudioPKStateEnum audioPKStateEnum = AudioPKStateEnum.START_MATCH;
        if (state == audioPKStateEnum) {
            return q.a;
        }
        if (audioPkHelper.isMatching()) {
            audioPkCreatePkDialogFragment.getMvpPresenter().b(audioPkCreatePkDialogFragment.i);
        } else {
            audioPkHelper.updateState(audioPKStateEnum);
            audioPkCreatePkDialogFragment.getMvpPresenter().c(audioPkCreatePkDialogFragment.i);
        }
        return q.a;
    }

    public static final q x6(final AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.d
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.y6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q y6(AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragment, View view) {
        if (!audioPkCreatePkDialogFragment.j) {
            return q.a;
        }
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.isStarting()) {
            ToastUtils.r(R.string.audio_room_pk_starting);
            return q.a;
        }
        if (audioPkHelper.isMatching()) {
            ToastUtils.r(R.string.audio_room_pk_matching);
            return q.a;
        }
        audioPkCreatePkDialogFragment.dismiss();
        h9.a aVarL6 = audioPkCreatePkDialogFragment.l6();
        if (aVarL6 != null) {
            aVarL6.h2();
        }
        return q.a;
    }

    private final void z6() {
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.isStarting()) {
            H6();
        } else if (audioPkHelper.isMatching()) {
            G6();
        } else {
            F6();
        }
    }

    @Override // fa.b
    public void C2(int i) {
        if (i == 10123) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
            G6();
        } else {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.NONE);
            F6();
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        this.n = bundle.getBoolean("needAutomaticMatch", false);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
        if (getActivity() == null) {
            return;
        }
        i6();
        B6();
        z6();
        C6();
        n6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.fragment_audio_pk_create_pk_dialog;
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

    @Override // fa.b
    public void X0(String str, AudioPkRankInfo audioPkRankInfo) {
        if (audioPkRankInfo != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                A6(audioPkRankInfo);
                g6(audioPkRankInfo.getSelf());
                J6(r.c("2", str), audioPkRankInfo);
                m6();
                AudioPkRankListInDialogAdapter audioPkRankListInDialogAdapter = this.k;
                if (audioPkRankListInDialogAdapter != null) {
                    audioPkRankListInDialogAdapter.setNewData(audioPkRankInfo.getRankList());
                }
            }
        }
    }

    public final void f6(h9.a aVar) {
        I6(aVar);
    }

    public final void i6() {
        if (AvRoomDataManager.get().isRoomAdmin() || AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            com.tongdaxing.erban.libcommon.ext.b.l(k6().gAutomatch);
            com.tongdaxing.erban.libcommon.ext.b.l(k6().gFindFriend);
            z6();
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(k6().gAutomatch);
            com.tongdaxing.erban.libcommon.ext.b.h(k6().imagePkTouzi);
            com.tongdaxing.erban.libcommon.ext.b.h(k6().svgaPkTouzi);
            com.tongdaxing.erban.libcommon.ext.b.h(k6().textClickCancelMatch);
            com.tongdaxing.erban.libcommon.ext.b.h(k6().gFindFriend);
        }
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkMatchSuccess() {
        dismissAllowingStateLoss();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkStatusUpdate() {
        z6();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkUpdateAutoMatch() {
        z6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: h9.b
            public final Object invoke(Object obj) {
                return AudioPkCreatePkDialogFragment.D6(this.a, (RoomEvent) obj);
            }
        };
        addDisposable(chatRoomEventObservable.t(new g() { // from class: h9.f
            public final void accept(Object obj) {
                AudioPkCreatePkDialogFragment.E6(lVar, obj);
            }
        }));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // fa.b
    public void p5() {
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
        G6();
    }

    @Override // fa.b
    public void z4() {
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.CANCEL_MATCH);
        F6();
    }
}