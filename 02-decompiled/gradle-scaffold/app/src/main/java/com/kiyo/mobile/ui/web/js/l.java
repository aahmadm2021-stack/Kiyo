package com.kiyo.mobile.ui.web.js;

import android.content.Context;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameView;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class l {
    private final com.kiyo.mobile.room.avroom.widget.game.LudoGameView a;

    public l(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0) {
        super();
        this.a = p0;
    }

    @JavascriptInterface
    public final String canClose() {
        return "0";
    }

    @JavascriptInterface
    public final kotlin.v closeLudoGamePage() {
        if (this.a != 0) {
            this.a.u(0);
        } else {
        }
        return 0;
    }

    @JavascriptInterface
    public final kotlin.v closeWin() {
        if (this.a != 0) {
            this.a.u(0);
        } else {
        }
        return 0;
    }

    @JavascriptInterface
    public final String getTicket() {
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        String v0 = ((IAuthCore) v0).getTicket();
        return v0;
    }

    @JavascriptInterface
    public final kotlin.v openPaymentPage() {
        if (this.a != 0) {
            Context v0 = this.a.getContext();
            t.e(v0, "getContext(...)");
            WalletActivity.n.a(v0);
        } else {
        }
        return 0;
    }

}