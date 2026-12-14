package com.kiyo.mobile.room.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ThreadUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.func.RoomBannerAdapter;
import com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.soundcloud.android.crop.Crop;
import com.tongdaxing.erban.databinding.DialogLayoutRoomBannerBinding;
import com.tongdaxing.erban.libcommon.net.DomainManager;
import com.tongdaxing.xchat_core.bean.redpacket.ActionDialogInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.PropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Domain Role Signals: redpacket
 */

public final class RoomBannerDialog extends WebViewStatusDialog {
    private final String n = "RoomBannerDialog";
    private final com.tongdaxing.erban.libcommon.ext.e o = new com.tongdaxing.erban.libcommon.ext.e(new c(this));
    private final kotlin.f p = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.room.dialog.b
        public final Object invoke() {
            return RoomBannerDialog.h6();
        }
    });
    private List q;
    private int r;
    private int s;
    private int t;
    private int u;
    private float v;
    private boolean w;
    private int x;
    static final /* synthetic */ kotlin.reflect.j[] z = {kotlin.jvm.internal.u.i(new PropertyReference1Impl(RoomBannerDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomBannerBinding;", 0))};
    public static final a y = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomBannerDialog a(List list, int i) {
            RoomBannerDialog roomBannerDialog = new RoomBannerDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", (Serializable) list);
            bundle.putInt("index", i);
            roomBannerDialog.setArguments(bundle);
            return roomBannerDialog;
        }

        private a() {
        }
    }

    public static final class b extends WebViewClient {

        public static final class a implements com.tongdaxing.erban.libcommon.net.d {
            final /* synthetic */ RoomBannerDialog a;

            a(RoomBannerDialog roomBannerDialog) {
                this.a = roomBannerDialog;
            }

            public static final void b(boolean z, RoomBannerDialog roomBannerDialog) {
                Iterable iterable;
                if (!z || (iterable = roomBannerDialog.q) == null) {
                    return;
                }
                if (iterable.size() <= 0) {
                    iterable = null;
                }
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        ((ActionDialogInfo) it.next()).updateSkipUrl();
                    }
                    Object obj = iterable.get(roomBannerDialog.x);
                    ActionDialogInfo actionDialogInfo = (ActionDialogInfo) (((ActionDialogInfo) obj).getSkipType() == 3 ? obj : null);
                    if (actionDialogInfo != null) {
                        String skipUrl = actionDialogInfo.getSkipUrl();
                        roomBannerDialog.f = skipUrl;
                        roomBannerDialog.e.loadUrl(skipUrl);
                    }
                }
            }

            public void refreshResult(final boolean z) {
                final RoomBannerDialog roomBannerDialog = this.a;
                ThreadUtils.f(new Runnable() { // from class: com.kiyo.mobile.room.dialog.j
                    public final void run() {
                        RoomBannerDialog.b.a.b(z, roomBannerDialog);
                    }
                });
            }
        }

        b() {
        }

        public void onPageFinished(WebView webView, String str) {
            kotlin.jvm.internal.r.h(webView, "view");
            kotlin.jvm.internal.r.h(str, "url");
            super.onPageFinished(webView, str);
            RoomBannerDialog.this.hideStatus();
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            kotlin.jvm.internal.r.h(webView, "view");
            kotlin.jvm.internal.r.h(str, "url");
            super.onPageStarted(webView, str, bitmap);
            RoomBannerDialog.this.showLoading();
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            kotlin.jvm.internal.r.h(webResourceError, Crop.Extra.ERROR);
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceError.getErrorCode() == -2 && ((WebViewStatusDialog) RoomBannerDialog.this).l && NetworkUtils.isNetworkStrictlyAvailable(((BaseStatusDialogFragment) RoomBannerDialog.this).a)) {
                DomainManager.c.a().j(3, new a(RoomBannerDialog.this));
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            kotlin.jvm.internal.r.h(webView, "view");
            kotlin.jvm.internal.r.h(sslErrorHandler, "handler");
            kotlin.jvm.internal.r.h(sslError, Crop.Extra.ERROR);
            RoomBannerDialog.this.R5(webView, sslErrorHandler, sslError);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebView webView2;
            kotlin.jvm.internal.r.h(webView, "view");
            kotlin.jvm.internal.r.h(renderProcessGoneDetail, "detail");
            if (Build.VERSION.SDK_INT < 26 || (webView2 = RoomBannerDialog.this.e) == null || !kotlin.jvm.internal.r.c(webView2, webView)) {
                return false;
            }
            ViewGroup parent = RoomBannerDialog.this.e.getParent();
            kotlin.jvm.internal.r.f(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            parent.removeView(RoomBannerDialog.this.e);
            RoomBannerDialog.this.e.destroy();
            return true;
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
            Object objInvoke = DialogLayoutRoomBannerBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutRoomBannerBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutRoomBannerBinding");
        }
    }

    public final void R5(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        LogUtil.d(this.n, sslError.toString());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(this.a);
        aVar.setMessage(R.string.notification_error_ssl_cert_invalid);
        aVar.setPositiveButton(webView.getContext().getResources().getString(R.string.continue_to), new DialogInterface.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.h
            public final void onClick(DialogInterface dialogInterface, int i) {
                RoomBannerDialog.l6(sslErrorHandler, dialogInterface, i);
            }
        });
        aVar.setNegativeButton(webView.getContext().getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.i
            public final void onClick(DialogInterface dialogInterface, int i) {
                RoomBannerDialog.m6(sslErrorHandler, dialogInterface, i);
            }
        });
        androidx.appcompat.app.c cVarCreate = aVar.create();
        kotlin.jvm.internal.r.g(cVarCreate, "create(...)");
        if (checkActivityValid()) {
            cVarCreate.show();
        }
    }

    public static final RoomBannerAdapter h6() {
        return new RoomBannerAdapter();
    }

    private final boolean i6(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.v = motionEvent.getY();
                ConstraintLayout.b layoutParams = k6().icon.getLayoutParams();
                kotlin.jvm.internal.r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                this.w = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin == this.t;
            } else {
                if (action == 1) {
                    this.v = 0.0f;
                    return false;
                }
                if (action == 2) {
                    ConstraintLayout.b layoutParams2 = k6().icon.getLayoutParams();
                    kotlin.jvm.internal.r.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.b bVar = layoutParams2;
                    float y2 = motionEvent.getY() - this.v;
                    if (y2 > 80.0f && this.w) {
                        dismiss();
                        return false;
                    }
                    int i = (int) (((ViewGroup.MarginLayoutParams) bVar).topMargin + y2);
                    int i2 = this.u;
                    if (i <= i2 || i >= (i2 = this.t)) {
                        i = i2;
                    }
                    ((ViewGroup.MarginLayoutParams) bVar).topMargin = i;
                    k6().icon.setLayoutParams(bVar);
                }
            }
        }
        return true;
    }

    private final RoomBannerAdapter j6() {
        return (RoomBannerAdapter) this.p.getValue();
    }

    private final DialogLayoutRoomBannerBinding k6() {
        return (DialogLayoutRoomBannerBinding) this.o.c(this, z[0]);
    }

    public static final void l6(SslErrorHandler sslErrorHandler, DialogInterface dialogInterface, int i) {
        sslErrorHandler.proceed();
    }

    public static final void m6(SslErrorHandler sslErrorHandler, DialogInterface dialogInterface, int i) {
        sslErrorHandler.cancel();
    }

    private final void n6() {
        this.e.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setUseWideViewPort(true);
        this.e.getSettings().setTextZoom(100);
        this.e.addJavascriptInterface(new com.kiyo.mobile.ui.web.js.b(this.e, this), "androidJsObj");
        this.e.setWebViewClient(new b());
        this.e.setWebChromeClient(new WebChromeClient());
        this.e.getSettings().setUserAgentString(this.e.getSettings().getUserAgentString() + "yumengAppAndroid");
    }

    public static final RoomBannerDialog o6(List list, int i) {
        return y.a(list, i);
    }

    private final void p6(int i) {
        ActionDialogInfo actionDialogInfo;
        List list = this.q;
        if (list != null) {
            String skipUrl = null;
            if (list.size() <= i) {
                list = null;
            }
            if (list != null) {
                this.x = i;
                j6().g(this.x);
                ActionDialogInfo actionDialogInfo2 = (ActionDialogInfo) list.get(this.x);
                if (actionDialogInfo2.getSkipType() == 3) {
                    com.tongdaxing.erban.libcommon.ext.b.l(k6().webview);
                    com.tongdaxing.erban.libcommon.ext.b.h(k6().gEnterRoom);
                    of.h.y(k6().pic, 0);
                    com.tongdaxing.erban.libcommon.ext.b.h(k6().pic);
                    List list2 = this.q;
                    if (list2 != null && (actionDialogInfo = (ActionDialogInfo) list2.get(this.x)) != null) {
                        skipUrl = actionDialogInfo.getSkipUrl();
                    }
                    this.f = skipUrl;
                    LogUtil.d(this.n, "webUrl:" + skipUrl);
                    this.e.loadUrl(this.f);
                    return;
                }
                if (actionDialogInfo2.getSkipType() == 1 || actionDialogInfo2.getSkipType() == 4) {
                    hideStatus();
                    this.e.loadUrl("about:blank");
                    com.tongdaxing.erban.libcommon.ext.b.h(k6().webview);
                    com.tongdaxing.erban.libcommon.ext.b.h(k6().gEnterRoom);
                    com.tongdaxing.erban.libcommon.ext.b.l(k6().pic);
                    of.h.G(k6().pic, actionDialogInfo2.getAlertWinPic());
                    return;
                }
                hideStatus();
                this.e.loadUrl("about:blank");
                com.tongdaxing.erban.libcommon.ext.b.h(k6().webview);
                com.tongdaxing.erban.libcommon.ext.b.l(k6().gEnterRoom);
                com.tongdaxing.erban.libcommon.ext.b.l(k6().pic);
                of.h.G(k6().pic, actionDialogInfo2.getAlertWinPic());
            }
        }
    }

    public static final void q6(RoomBannerDialog roomBannerDialog, View view) {
        roomBannerDialog.dismiss();
    }

    public static final void r6(RoomBannerDialog roomBannerDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        roomBannerDialog.p6(i);
    }

    public static final void s6(RoomBannerDialog roomBannerDialog, View view) {
        List list = roomBannerDialog.q;
        if (list != null) {
            int size = list.size();
            int i = roomBannerDialog.x;
            if (size <= i) {
                list = null;
            }
            if (list != null) {
                ActionDialogInfo actionDialogInfo = (ActionDialogInfo) list.get(i);
                if (actionDialogInfo.getSkipType() == 2) {
                    roomBannerDialog.dismiss();
                    Context context = roomBannerDialog.a;
                    kotlin.jvm.internal.r.g(context, "mContext");
                    com.kiyo.mobile.room.avroom.other.o.m(context, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 3, null, 0, false, 56, null);
                    return;
                }
                if (actionDialogInfo.getSkipType() == 5) {
                    roomBannerDialog.dismiss();
                    Context context2 = roomBannerDialog.a;
                    kotlin.jvm.internal.r.g(context2, "mContext");
                    com.kiyo.mobile.room.avroom.other.o.m(context2, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 6, null, 0, false, 56, null);
                    return;
                }
                if (actionDialogInfo.getSkipType() == 6) {
                    roomBannerDialog.dismiss();
                    Context context3 = roomBannerDialog.a;
                    kotlin.jvm.internal.r.g(context3, "mContext");
                    com.kiyo.mobile.room.avroom.other.o.m(context3, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 8, null, 0, false, 56, null);
                }
            }
        }
    }

    public static final boolean t6(RoomBannerDialog roomBannerDialog, View view, MotionEvent motionEvent) {
        return roomBannerDialog.i6(view, motionEvent);
    }

    public static final boolean u6(RoomBannerDialog roomBannerDialog, View view, MotionEvent motionEvent) {
        return roomBannerDialog.i6(view, motionEvent);
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void D5(Bundle bundle) {
        if (bundle != null) {
            this.q = bundle.getParcelableArrayList("data");
            this.x = bundle.getInt("index");
        }
        List list = this.q;
        if (list != null) {
            if (list.size() <= 0) {
                list = null;
            }
            if (list != null) {
                return;
            }
        }
        dismiss();
        kotlin.q qVar = kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00aa  */
    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void E5(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        Dimens dimens = Dimens.INSTANCE;
        this.r = dimens.getScreenWidth();
        int screenHeight = dimens.getScreenHeight();
        this.s = screenHeight;
        this.t = ((int) (((double) screenHeight) * 0.33d)) - com.juxiao.androidx.widget.f.a(this.a, 93.0f);
        ConstraintLayout.b layoutParams = k6().icon.getLayoutParams();
        kotlin.jvm.internal.r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).topMargin = this.t;
        k6().icon.setLayoutParams(bVar);
        RecyclerView recyclerView = k6().rvModel;
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_8), 0, false));
        recyclerView.setAdapter(j6());
        this.e = k6().webview;
        Iterable iterable = this.q;
        if (iterable == null) {
            dismiss();
        } else {
            if (iterable.size() <= 0) {
                iterable = null;
            }
            if (iterable != null) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((ActionDialogInfo) it.next()).dealUrl();
                }
                j6().setNewData(iterable);
                if (this.x > iterable.size()) {
                    this.x = 0;
                }
                p6(this.x);
            } else {
                dismiss();
            }
        }
        n6();
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected int G5() {
        return R.layout.dialog_layout_room_banner;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected int H5() {
        return 80;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void I5() {
        k6().blankClick.setOnTouchListener(new View.OnTouchListener() { // from class: com.kiyo.mobile.room.dialog.c
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RoomBannerDialog.t6(this.a, view, motionEvent);
            }
        });
        k6().rvModel.setOnTouchListener(new View.OnTouchListener() { // from class: com.kiyo.mobile.room.dialog.d
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RoomBannerDialog.u6(this.a, view, motionEvent);
            }
        });
        k6().rvModel.requestDisallowInterceptTouchEvent(true);
        k6().blank.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.e
            public final void onClick(View view) {
                RoomBannerDialog.q6(this.a, view);
            }
        });
        j6().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.kiyo.mobile.room.dialog.f
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RoomBannerDialog.r6(this.a, baseQuickAdapter, view, i);
            }
        });
        k6().btnEnterRoom.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.g
            public final void onClick(View view) {
                RoomBannerDialog.s6(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected boolean J5() {
        return true;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void L5(Window window) {
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }
}