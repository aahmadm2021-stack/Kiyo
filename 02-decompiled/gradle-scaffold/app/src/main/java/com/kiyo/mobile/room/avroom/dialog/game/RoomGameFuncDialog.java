package com.kiyo.mobile.room.avroom.dialog.game;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d0;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.h0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.func.RoomFuncListAdapter;
import com.kiyo.mobile.room.presenter.game.GamePresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.luck.picture.lib.config.FileSizeUnit;
import com.tongdaxing.erban.databinding.DialogRoomGameFuncBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.game.GameCocosConfigBean;
import com.tongdaxing.xchat_core.bean.room.game.GameSeasonInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineStart;

@lf.b(GamePresenter.class)
public final class RoomGameFuncDialog extends BaseMvpStatusDialogFragment<ha.b, GamePresenter> implements ha.b, BaseQuickAdapter.OnItemClickListener {
    private List i;
    private GameSeasonInfo j;
    private int m;
    private CountDownTimer n;
    private float o;
    static final /* synthetic */ kotlin.reflect.j[] r = {u.i(new PropertyReference1Impl(RoomGameFuncDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogRoomGameFuncBinding;", 0)), u.f(new MutablePropertyReference1Impl(RoomGameFuncDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/game/RoomGameFuncDialogDelegate;", 0))};
    public static final a q = new a(null);
    private final com.tongdaxing.erban.libcommon.ext.e g = new com.tongdaxing.erban.libcommon.ext.e(new c(this));
    private final v h = new v();
    private final kotlin.f k = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.room.avroom.dialog.game.d
        public final Object invoke() {
            return RoomGameFuncDialog.n6(this.a);
        }
    });
    private String l = "";
    private boolean p = true;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomGameFuncDialog a() {
            return new RoomGameFuncDialog();
        }

        private a() {
        }
    }

    public static final class b extends CountDownTimer {
        b(long j) {
            super(j, 1000L);
        }

        public void onFinish() {
            if (RoomGameFuncDialog.this.isAdded()) {
                RoomGameFuncDialog.this.c6();
            }
        }

        public void onTick(long j) {
            if (RoomGameFuncDialog.this.isAdded()) {
                RoomGameFuncDialog.this.e6().tvTime.setText("1.2x EXP " + TimeUtils.secToTime((int) (j / ((long) FileSizeUnit.ACCURATE_KB))));
            }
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
            Object objInvoke = DialogRoomGameFuncBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogRoomGameFuncBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogRoomGameFuncBinding");
        }
    }

    private final RoomFuncListAdapter d6() {
        return (RoomFuncListAdapter) this.k.getValue();
    }

    public final DialogRoomGameFuncBinding e6() {
        return this.g.c(this, r[0]);
    }

    public final l f6() {
        return (l) this.h.a(this, r[1]);
    }

    public static final void g6(RoomGameFuncDialog roomGameFuncDialog, View view) {
        roomGameFuncDialog.dismiss();
    }

    public static final void h6(RoomGameFuncDialog roomGameFuncDialog) {
        roomGameFuncDialog.m = roomGameFuncDialog.e6().bgProgress.getWidth() - com.juxiao.androidx.widget.f.a(h0.a(), 2.0f);
    }

    public static final kotlin.q i6(final RoomGameFuncDialog roomGameFuncDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.i
            public final Object invoke(Object obj) {
                return RoomGameFuncDialog.j6(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q j6(RoomGameFuncDialog roomGameFuncDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = roomGameFuncDialog.d;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getGameSeasonUrl());
        return kotlin.q.a;
    }

    public static final kotlin.q k6(final RoomGameFuncDialog roomGameFuncDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.j
            public final Object invoke(Object obj) {
                return RoomGameFuncDialog.l6(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q l6(RoomGameFuncDialog roomGameFuncDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = roomGameFuncDialog.d;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getGameSeasonUrl());
        return kotlin.q.a;
    }

    public static final RoomGameFuncDialog m6() {
        return q.a();
    }

    public static final RoomFuncListAdapter n6(RoomGameFuncDialog roomGameFuncDialog) {
        RoomFuncListAdapter roomFuncListAdapter = new RoomFuncListAdapter();
        roomFuncListAdapter.setOnItemClickListener(roomGameFuncDialog);
        return roomFuncListAdapter;
    }

    private final void q6(l lVar) {
        this.h.b(this, r[1], lVar);
    }

    @Override // ha.b
    public void F2(GameSeasonInfo gameSeasonInfo) {
        if (gameSeasonInfo == null) {
            dismiss();
            return;
        }
        this.j = gameSeasonInfo;
        e6().tvProgress.setText(gameSeasonInfo.getExp());
        e6().tvLevel.setText("Lv." + gameSeasonInfo.getLevel());
        this.o = gameSeasonInfo.getProcessPersent();
        if (gameSeasonInfo.getSpeedUpTimestamp() > 0) {
            p6(true);
            b bVar = new b(gameSeasonInfo.getSpeedUpTimestamp());
            this.n = bVar;
            bVar.start();
            com.tongdaxing.erban.libcommon.ext.b.l(e6().tvTime);
        } else {
            c6();
        }
        String medalUrl2 = gameSeasonInfo.getMedalUrl2();
        kotlin.jvm.internal.r.g(medalUrl2, "getMedalUrl2(...)");
        if (medalUrl2.length() > 0) {
            of.h.K(e6().levelIcon, gameSeasonInfo.getMedalUrl2(), com.juxiao.androidx.widget.f.a(h0.a(), 65.0f), com.juxiao.androidx.widget.f.a(h0.a(), 67.0f));
        } else {
            e6().levelIcon.setImageResource(0);
        }
        e6().levelIconNew.setVisibility(gameSeasonInfo.isRedPot() ? 0 : 8);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        Context context = this.d;
        kotlin.jvm.internal.r.g(context, "mContext");
        String strA = com.juxiao.androidx.international.utils.b.a(context);
        this.l = strA;
        if (StringUtils.isEmpty(strA)) {
            this.l = LanguageUtils.i();
        }
        d6().h(this.l);
        RecyclerView recyclerView = e6().roomMoreG;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        recyclerView.setAdapter(d6());
        recyclerView.setHasFixedSize(true);
        e6().blankClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.dialog.game.e
            public final void onClick(View view2) {
                RoomGameFuncDialog.g6(this.a, view2);
            }
        });
        e6().bgProgress.post(new Runnable() { // from class: com.kiyo.mobile.room.avroom.dialog.game.f
            public final void run() {
                RoomGameFuncDialog.h6(this.a);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(e6().btnRule, new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.g
            public final Object invoke(Object obj) {
                return RoomGameFuncDialog.i6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(e6().levelIcon, new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.h
            public final Object invoke(Object obj) {
                return RoomGameFuncDialog.k6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        getMvpPresenter().b(String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_room_game_func;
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

    public final void b6(l lVar) {
        q6(lVar);
    }

    public final void c6() {
        CountDownTimer countDownTimer = this.n;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.n = null;
        com.tongdaxing.erban.libcommon.ext.b.h(e6().tvTime);
        p6(false);
    }

    public final void o6(List list) {
        kotlin.jvm.internal.r.h(list, "gameConfigBeans");
        this.i = list;
        RoomFuncListAdapter roomFuncListAdapterD6 = d6();
        List list2 = this.i;
        if (list2 == null) {
            kotlin.jvm.internal.r.z("data");
            list2 = null;
        }
        roomFuncListAdapterD6.setNewData(list2);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        CountDownTimer countDownTimer = this.n;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.n = null;
        super.onDestroyView();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        GameCocosConfigBean gameCocosConfigBean;
        l lVarF6;
        if (tf.a.a(d6().getData()) || (gameCocosConfigBean = (GameCocosConfigBean) d6().getData().get(i)) == null) {
            return;
        }
        if (gameCocosConfigBean.getShowType() == 2) {
            int gameMark = gameCocosConfigBean.getGameMark();
            if (gameMark == 1) {
                l lVarF7 = f6();
                if (lVarF7 != null) {
                    lVarF7.f1();
                }
            } else if (gameMark == 6) {
                l lVarF8 = f6();
                if (lVarF8 != null) {
                    lVarF8.e2();
                }
            } else if (gameMark == 9) {
                l lVarF9 = f6();
                if (lVarF9 != null) {
                    lVarF9.O3();
                }
            } else if (gameMark == 13 && (lVarF6 = f6()) != null) {
                lVarF6.c3();
            }
        } else {
            String skipUrl = gameCocosConfigBean.getSkipUrl();
            if (skipUrl == null || skipUrl.length() == 0) {
                LogUtil.i(((AbstractMvpDialogFragment) this).a, gameCocosConfigBean.getGameName() + " skipUrl is isNullOrEmpty");
                return;
            }
            kotlinx.coroutines.h.d(d0.a(this), (kotlin.coroutines.i) null, (CoroutineStart) null, new RoomGameFuncDialog$onItemClick$1$1(gameCocosConfigBean, this, null), 3, (Object) null);
        }
        FirebaseStatisticManager.onFirebaseEvent("click_room_game_" + gameCocosConfigBean.getGameMark());
        dismiss();
    }

    public void onResume() {
        super.onResume();
        if (this.p) {
            this.p = false;
        } else {
            K5();
        }
    }

    public final void p6(boolean z) {
        int iA;
        int i = (int) (this.m * this.o);
        int iA2 = com.juxiao.androidx.widget.f.a(h0.a(), 13.0f);
        RecycledImageView recycledImageView = e6().bgProgressBar;
        recycledImageView.getLayoutParams().width = i;
        if (i < 15) {
            com.tongdaxing.erban.libcommon.ext.b.h(recycledImageView);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.l(recycledImageView);
        }
        int i2 = i + iA2;
        if (z) {
            iA = i2 - com.juxiao.androidx.widget.f.a(h0.a(), 32.0f);
            if (iA < com.juxiao.androidx.widget.f.a(h0.a(), 1.0f)) {
                iA = com.juxiao.androidx.widget.f.a(h0.a(), 1.0f);
            }
            com.tongdaxing.erban.libcommon.ext.b.h(e6().icProressCircle);
            com.tongdaxing.erban.libcommon.ext.b.l(e6().icProressFire);
        } else {
            int iA3 = i2 - com.juxiao.androidx.widget.f.a(h0.a(), 17.0f);
            if (iA3 > iA2) {
                iA2 = iA3;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(e6().icProressCircle);
            com.tongdaxing.erban.libcommon.ext.b.h(e6().icProressFire);
            iA = iA2;
        }
        e6().blankStart.getLayoutParams().width = iA;
    }
}