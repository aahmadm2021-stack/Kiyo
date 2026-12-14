package com.kiyo.mobile.room.avroom.dialog.game;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.presenter.game.GamePresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogGameLevelBinding;
import com.tongdaxing.xchat_core.bean.room.game.GameSeasonInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.u;

@lf.b(GamePresenter.class)
public final class RoomGameLevelDialog extends BaseMvpStatusDialogFragment<ha.b, GamePresenter> implements ha.b {
    private final com.hi.dhl.binding.databind.b g = new com.hi.dhl.binding.databind.b(DialogGameLevelBinding.class, this, (vh.l) null, 4, (kotlin.jvm.internal.k) null);
    private String h = "";
    private String i = "";
    static final /* synthetic */ kotlin.reflect.j[] k = {u.i(new PropertyReference1Impl(RoomGameLevelDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogGameLevelBinding;", 0))};
    public static final a j = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomGameLevelDialog a(String str, String str2) {
            RoomGameLevelDialog roomGameLevelDialog = new RoomGameLevelDialog();
            Bundle bundle = new Bundle();
            bundle.putString("gameInfoUid", str);
            bundle.putString("gameInfoNick", str2);
            roomGameLevelDialog.setArguments(bundle);
            return roomGameLevelDialog;
        }

        private a() {
        }
    }

    private final DialogGameLevelBinding X5() {
        return (DialogGameLevelBinding) this.g.g(this, k[0]);
    }

    public static final void Y5(RoomGameLevelDialog roomGameLevelDialog, View view) {
        roomGameLevelDialog.dismiss();
    }

    public static final void Z5(RoomGameLevelDialog roomGameLevelDialog, View view) {
        roomGameLevelDialog.dismiss();
    }

    public static final kotlin.q a6(final RoomGameLevelDialog roomGameLevelDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.r
            public final Object invoke(Object obj) {
                return RoomGameLevelDialog.b6(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q b6(RoomGameLevelDialog roomGameLevelDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = roomGameLevelDialog.d;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getGameSeasonUrl());
        return kotlin.q.a;
    }

    public static final RoomGameLevelDialog c6(String str, String str2) {
        return j.a(str, str2);
    }

    public static final kotlin.q d6(final RoomGameLevelDialog roomGameLevelDialog, final GameSeasonInfo gameSeasonInfo, SVGAImageView sVGAImageView) {
        kotlin.jvm.internal.r.h(sVGAImageView, "it");
        ThreadUtil.runOnUiThread(new Runnable() { // from class: com.kiyo.mobile.room.avroom.dialog.game.q
            public final void run() {
                RoomGameLevelDialog.e6(this.a, gameSeasonInfo);
            }
        });
        return kotlin.q.a;
    }

    public static final void e6(RoomGameLevelDialog roomGameLevelDialog, GameSeasonInfo gameSeasonInfo) {
        com.tongdaxing.erban.libcommon.ext.f.g(roomGameLevelDialog.X5().svgaMedal);
        com.tongdaxing.erban.libcommon.ext.f.d(roomGameLevelDialog.X5().medal, gameSeasonInfo.getMedalUrl());
    }

    @Override // ha.b
    public void F2(final GameSeasonInfo gameSeasonInfo) {
        if (gameSeasonInfo == null) {
            dismiss();
            return;
        }
        String medalSvgaUrl = gameSeasonInfo.getMedalSvgaUrl();
        if (medalSvgaUrl != null) {
            if (medalSvgaUrl.length() <= 0) {
                medalSvgaUrl = null;
            }
            if (medalSvgaUrl != null) {
                com.tongdaxing.erban.libcommon.ext.b.l(X5().svgaMedal);
                if (SVGAImageView.q(X5().svgaMedal, gameSeasonInfo.getMedalSvgaUrl(), (com.opensource.svgaplayer.d) null, new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.p
                    public final Object invoke(Object obj) {
                        return RoomGameLevelDialog.d6(this.a, gameSeasonInfo, (SVGAImageView) obj);
                    }
                }, (vh.l) null, 10, (Object) null) != null) {
                    return;
                }
            }
        }
        com.tongdaxing.erban.libcommon.ext.f.g(X5().svgaMedal);
        com.tongdaxing.erban.libcommon.ext.f.d(X5().medal, gameSeasonInfo.getMedalUrl());
        kotlin.q qVar = kotlin.q.a;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        kotlin.jvm.internal.r.h(bundle, "arguments");
        String string = bundle.getString("gameInfoUid", "");
        kotlin.jvm.internal.r.g(string, "getString(...)");
        this.h = string;
        String string2 = bundle.getString("gameInfoNick", "");
        kotlin.jvm.internal.r.g(string2, "getString(...)");
        this.i = string2;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        X5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.dialog.game.m
            public final void onClick(View view2) {
                RoomGameLevelDialog.Y5(this.a, view2);
            }
        });
        X5().icClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.dialog.game.n
            public final void onClick(View view2) {
                RoomGameLevelDialog.Z5(this.a, view2);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(X5().icRule, new vh.l() { // from class: com.kiyo.mobile.room.avroom.dialog.game.o
            public final Object invoke(Object obj) {
                return RoomGameLevelDialog.a6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        X5().tvNick.setText(this.i);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        getMvpPresenter().b(this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_game_level;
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

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        com.tongdaxing.erban.libcommon.ext.f.g(X5().svgaMedal);
    }
}