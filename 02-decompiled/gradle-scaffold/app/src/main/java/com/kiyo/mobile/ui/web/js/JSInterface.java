package com.kiyo.mobile.ui.web.js;

import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.core.content.a;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.d0;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.kiyo.JniUtils;
import com.juxiao.library_utils.DeviceUuidFactory;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.BaseWebViewActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.dialog.j;
import com.kiyo.mobile.utils.j;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.JsResponseInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.avd.SimulatorCheckUtil;
import com.tongdaxing.xchat_framework.util.util.SignUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VersionUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import h9.h;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import w4.a;

// Source file: SourceFile
public class JSInterface {
    private static final String d;
    private final android.webkit.WebView a;
    private final com.kiyo.mobile.ui.web.activity.BaseWebViewActivity b;
    private int c;

    static {
        return;
    }

    public JSInterface(android.webkit.WebView p0, com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public static void a(com.kiyo.mobile.ui.web.js.JSInterface p0, android.view.View p1) {
        p0.p(p1);
    }

    public static void b(com.kiyo.mobile.ui.web.js.JSInterface p0, String p1) {
        p0.n(p1);
    }

    public static void c(com.kiyo.mobile.ui.web.js.JSInterface p0, boolean p1) {
        p0.r(p1);
    }

    public static void d(com.kiyo.mobile.ui.web.js.JSInterface p0, int p1) {
        p0.o(p1);
    }

    public static void e(String p0) {
        JSInterface.k(p0);
    }

    public static void f(com.kiyo.mobile.ui.web.js.JSInterface p0) {
        p0.j();
    }

    public static void g(String p0) {
        JSInterface.l(p0);
    }

    public static void h(com.kiyo.mobile.ui.web.js.JSInterface p0, String p1) {
        p0.q(p1);
    }

    public static void i(String p0) {
        JSInterface.m(p0);
    }

    private void j() {
        if (this.a != 0) {
            this.a.destroy();
        }
    }

    private static void k(String p0) {
        return;
    }

    private static void l(String p0) {
        return;
    }

    private static void m(String p0) {
        return;
    }

    private void n(String p0) {
        AppToolBar v0 = ((CommonWebViewActivity) this.b).J2();
        int p0 = Color.parseColor(p0);
        v0.setBackgroundColor(p0);
    }

    private void o(int p0) {
        AppToolBar v0 = ((CommonWebViewActivity) this.b).J2();
        if (p0 == 2) {
        } else {
        }
        v0.setLeftImgRes(R.drawable.arrow_left_white);
        int p0 = a.getColor(this.b, R.color.white);
        v0.setTitleColor(p0);
    }

    private void p(android.view.View p0) {
        if (this.a != 0) {
            this.a.loadUrl("javascript:onNavigationBarRightItemDidClicked()");
        }
    }

    private void q(String p0) {
        if (this.b != 0) {
            boolean v0 = this.b.isFinishing();
            if (v0 == 0) {
                boolean v0 = this.b.isDestroyed();
                if (v0 != 0) {
                } else {
                    AppToolBar v0 = ((CommonWebViewActivity) this.b).J2();
                    if (v0 != 0) {
                        boolean v0 = StringUtils.isEmpty(p0);
                        if (v0 != 0) {
                        } else {
                            Json p0 = Json.parse(p0);
                            Json p0 = p0.json("data");
                            if (p0 != 0) {
                                boolean v1 = p0.has("imageUrl");
                                if (v1 == 0) {
                                } else {
                                String p0 = p0.str("imageUrl");
                                boolean v0 = StringUtils.isEmpty(p0);
                                if (v0 != 0) {
                                return;
                                }
                                AppToolBar v0 = ((CommonWebViewActivity) this.b).J2();
                                ImageView v0 = v0.getIvRight();
                                ViewGroup$LayoutParams v1 = v0.getLayoutParams();
                                int v2 = DisplayUtils.dip2px(this.b, 1108082688);
                                ((RelativeLayout$LayoutParams) v1).width = v2;
                                ((RelativeLayout$LayoutParams) v1).height = v2;
                                v0.setLayoutParams(((RelativeLayout$LayoutParams) v1));
                                v0.setVisibility(0);
                                k v1 = new k(this);
                                v0.setOnClickListener(v1);
                                h.n(v0, p0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void r(boolean p0) {
        if (this.b != 0) {
            AppToolBar v0 = this.b.J2();
            if (v0 != 0) {
                AppToolBar v0 = this.b.J2();
                if (p0 != 0) {
                } else {
                }
                v0.setRightImageBtnVisibility(8);
            }
        }
    }

    private android.util.ArrayMap s(java.util.Map p0) {
        ArrayMap v0 = new ArrayMap();
        if (p0 != 0) {
            Set p0 = p0.entrySet();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                Object v2 = ((Map$Entry) v1).getKey();
                Object v1 = ((Map$Entry) v1).getValue();
                String v1 = v1.toString();
                v0.put(((String) v2), v1);
                // loop back -> :goto_f
            }
        }
        return v0;
    }

    @JavascriptInterface
    public String buildRequest(String p0) {
        try {
            String p0 = JniUtils.b(this.b, p0);
            StringBuilder v0 = new StringBuilder();
            v0.append("buildRequest:");
            v0.append(p0);
            String v0 = v0.toString();
            LogUtil.e(v0);
        }
        return p0;
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @JavascriptInterface
    public void closeWin() {
        if (this.b != 0) {
            g v1 = new g(this);
            this.b.runOnUiThread(v1);
            this.b.finish();
        }
    }

    @JavascriptInterface
    public String encryptSignKey(String p0) {
        boolean v0 = StringUtils.isEmpty(p0);
        if (v0 != 0) {
            return "";
        }
        try {
            String v0 = JniUtils.getDk(this.b);
            String p0 = p0.concat(v0);
            String p0 = SignUtils.getSign(p0);
            StringBuilder v0 = new StringBuilder();
            v0.append("encryptSignKey : ");
            v0.append(p0);
            String v0 = v0.toString();
            LogUtil.d(v0);
        }
        return p0;
        catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @JavascriptInterface
    public String extractResponse(String p0) {
        try {
            String p0 = JniUtils.a(this.b, p0);
        }
        return p0;
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @JavascriptInterface
    public String getAppVersion() {
        Application v0 = d0.a();
        String v0 = VersionUtil.getLocalName(v0);
        String v0 = String.valueOf(v0);
        return v0;
    }

    @JavascriptInterface
    public String getArea() {
        String v0 = a.a.b();
        return v0;
    }

    @JavascriptInterface
    public String getCommonParams() {
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        String v0 = v0.toString();
        return v0;
    }

    @JavascriptInterface
    public String getDeviceId() {
        Application v0 = d0.a();
        String v0 = DeviceUuidFactory.getDeviceId(v0);
        return v0;
    }

    @JavascriptInterface
    public String getDeviceIsSimulator() {
        String v0 = SimulatorCheckUtil.getCurrSimulatorEnv();
        boolean v0 = StringUtils.isNotEmpty(v0);
        if (v0 != 0) {
        } else {
        }
        return "0";
    }

    @JavascriptInterface
    public String getLanguage() {
        String v0 = a.a.a();
        return v0;
    }

    @JavascriptInterface
    public String getPosition() {
        String v0 = String.valueOf(this.c);
        return v0;
    }

    @JavascriptInterface
    public String getTicket() {
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        String v0 = ((IAuthCore) v0).getTicket();
        return v0;
    }

    @JavascriptInterface
    public String getUid() {
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        long v0 = ((IAuthCore) v0).getCurrentUid();
        String v0 = String.valueOf(v0, v1);
        return v0;
    }

    @JavascriptInterface
    public String getUserPhoneNumber() {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
        if (v0 != 0) {
            String v1 = v0.getPhone();
            boolean v1 = TextUtils.isEmpty(v1);
            if (v1 == 0) {
                String v1 = v0.getPhone();
                long v2 = v0.getErbanNo();
                String v2 = String.valueOf(v2, v3);
                boolean v1 = v1.equals(v2);
                if (v1 == 0) {
                    String v0 = v0.getPhone();
                    return v0;
                }
            }
        }
        return "";
    }

    @JavascriptInterface
    public void httpRequest(int p0, String p1, String p2, String p3) {
        try {
            Map p2 = JsonParser.toMap(p2);
            ArrayMap p2 = this.s(p2);
            Map p3 = JsonParser.toMap(p3);
            ArrayMap p3 = this.s(p3);
        }
        ArrayMap p3 = CommonParamUtil.getDefaultParam(p3);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        String v2 = String.valueOf(v2, v3);
        p3.put("uid", v2);
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        String v1 = ((IAuthCore) v1).getTicket();
        p3.put("ticket", v1);
        String v1 = UriProvider.JAVA_WEB_URL.concat(p1);
        if (p0 == 1) {
            OkHttpManager p0 = OkHttpManager.getInstance();
            JSInterface$1 v0 = new JSInterface$1(this, p1);
            p0.doPostRequest(v1, p2, p3, v0);
        } else {
            OkHttpManager p0 = OkHttpManager.getInstance();
            JSInterface$2 v0 = new JSInterface$2(this, p1);
            p0.getRequest(v1, p2, p3, v0);
        }
        return;
        catch (Exception e) {
            e.printStackTrace();
            String p0 = e.getMessage();
            this.t(p1, v0, "", p0);
        }
    }

    @JavascriptInterface
    public void openChargePage() {
        if (this.b == 0) {
            return;
        }
        WalletActivity.a2(this.b);
    }

    @JavascriptInterface
    public void openChargePage(String p0) {
        if (this.b != 0) {
            boolean v0 = TextUtils.isEmpty(p0);
            if (v0 != 0) {
            } else {
                try {
                    Json p0 = Json.parse(p0);
                    String v0 = p0.str("productId");
                    boolean p0 = p0.boo("arouse");
                    if (p0 != 0) {
                        boolean p0 = StringUtils.isNotEmpty(v0);
                        if (p0 != 0) {
                            this.b.A3(v0);
                        } else {
                            LogUtil.d(JSInterface.d, "openChargePage startFromWeb");
                            WalletActivity.d2(this.b);
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                            return;
                            StringBuilder v1 = new StringBuilder();
                            v1.append("openChargePage >> data error : ");
                            v1.append(e);
                            String p0 = v1.toString();
                            LogUtil.d(JSInterface.d, p0);
                        }
                    }
                }
            }
        }
    }

    @JavascriptInterface
    public void openPersonPage(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("openPersonPage：");
        v1.append(p0);
        String v1 = v1.toString();
        LogUtil.i(JSInterface.d, v1);
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 == 0) {
            try {
                long v0 = Long.parseLong(p0);
                j.c(this.b, v0, v1);
            }
            catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    @JavascriptInterface
    public void openRoom(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("openRoom：");
        v1.append(p0);
        String v1 = v1.toString();
        LogUtil.i(JSInterface.d, v1);
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 == 0) {
            try {
                long v0 = Long.parseLong(p0);
                p.j(this.b, v0, v1, 6);
            }
            catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    @JavascriptInterface
    public void openSharePage() {
        if ((this.b instanceof CommonWebViewActivity) != 0) {
            j v0 = new j(this.b);
            v0.i(((CommonWebViewActivity) this.b));
            v0.show();
        }
    }

    @JavascriptInterface
    public void requestImageChooser() {
        if (this.b != 0) {
            this.b.p3();
        }
    }

    @JavascriptInterface
    public void saveImageToAlbums(String p0) {
        String[] p0 = p0.split(",");
        if (p0.length < 2) {
            return;
        }
        if (this.b == 0) {
            return;
        }
        byte[] p0 = Base64.decode(p0[1], 2);
        Bitmap p0 = BitmapFactory.decodeByteArray(p0, 0, p0.length);
        try {
            ContentResolver v0 = this.b.getContentResolver();
            ContentValues v2 = new ContentValues();
            Uri v0 = v0.insert(MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v2);
            ContentResolver v1 = this.b.getContentResolver();
            OutputStream v0 = v1.openOutputStream(v0);
            p0.compress(Bitmap$CompressFormat.JPEG, 100, v0);
            ToastUtils.u(R.string.save_success);
        }
        catch (Exception e) {
            e.printStackTrace();
            ToastUtils.u(R.string.picture_save_fail);
        }
    }

    @JavascriptInterface
    public void setupNavigationBarBackgroundColor(String p0) {
        try {
            JSONObject v0 = new JSONObject(p0);
            String p0 = v0.getString("color");
            if ((this.b instanceof CommonWebViewActivity) != 0) {
                AppToolBar v0 = ((CommonWebViewActivity) this.b).J2();
                if (v0 != 0) {
                    i v1 = new i(this, p0);
                    this.b.runOnUiThread(v1);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @JavascriptInterface
    public void setupNavigationBarItemStyle(String p0) {
        try {
            JSONObject v0 = new JSONObject(p0);
            int p0 = v0.getInt("style");
            if ((this.b instanceof CommonWebViewActivity) != 0) {
                AppToolBar v0 = ((CommonWebViewActivity) this.b).J2();
                if (v0 != 0) {
                    d v1 = new d(this, p0);
                    this.b.runOnUiThread(v1);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @JavascriptInterface
    public void setupNavigationBarRightItem(String p0) {
        if ((this.b instanceof CommonWebViewActivity) != 0) {
            boolean v0 = this.b.isFinishing();
            if (v0 == 0) {
                boolean v0 = this.b.isDestroyed();
                if (v0 != 0) {
                } else {
                    f v1 = new f(this, p0);
                    this.b.runOnUiThread(v1);
                }
            }
        }
    }

    @JavascriptInterface
    public void showShareButton(boolean p0) {
        if ((this.b instanceof CommonWebViewActivity) != 0) {
            AppToolBar v0 = this.b.J2();
            if (v0 != 0) {
                h v1 = new h(this, p0);
                this.b.runOnUiThread(v1);
            }
        }
    }

    @JavascriptInterface
    public void skipRoomFrame(String p0) {
        try {
            boolean v0 = StringUtils.isEmpty(p0);
            if (v0 == 0) {
                boolean v0 = UIUtils.checkActivityValid(this.b);
                if (v0 == 0) {
                } else {
                    Json p0 = Json.parse(p0);
                    long v2 = p0.num_l("roomUid");
                    int v4 = p0.num("roomType");
                    int v6 = p0.num("gameType");
                    String v5 = p0.str("avatar");
                    if (Double.compare(v2, -1) != 0) {
                        if (v4 == -1) {
                        } else {
                            p.l(this.b, v2, v3, v4, v5, v6);
                        }
                    } else {
                        return;
                        catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    @JavascriptInterface
    public void skipToEditPersonalInfo() {
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        long v1 = ((IAuthCore) v1).getCurrentUid();
        j.d(this.b, v1, v2);
    }

    @JavascriptInterface
    public void skipToHome() {
        MainActivity.V1(this.b, 0);
    }

    @JavascriptInterface
    public void skipToSetting() {
        j.b(this.b);
    }

    public void t(String p0, boolean p1, String p2, String p3) {
        JsResponseInfo v0 = new JsResponseInfo();
        v0.setUrlController(p0);
        v0.setRequestError(p1);
        v0.setBodyString(p2);
        v0.setErrorMsg(p3);
        String p0 = JsonParser.toJson(v0);
        StringBuilder p2 = new StringBuilder();
        p2.append("onHttpResponse(");
        p2.append(p0);
        p2.append(")");
        String p0 = p2.toString();
        c p2 = new c();
        this.a.evaluateJavascript(p0, p2);
    }

    public void u(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("onImageChooserResult('");
        v1.append(p0);
        v1.append("')");
        String p0 = v1.toString();
        e v1 = new e();
        this.a.evaluateJavascript(p0, v1);
    }

    public void v() {
        j v1 = new j();
        this.a.evaluateJavascript("onWebViewWillAppear()", v1);
    }

    public void w(int p0) {
        this.c = p0;
    }

    // === Inner / Anonymous Class: JSInterface$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Ljava/lang/String;>;
    class JSInterface$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final String a;
        final com.kiyo.mobile.ui.web.js.JSInterface b;

        JSInterface$1(com.kiyo.mobile.ui.web.js.JSInterface p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void a(String p0) {
            this.b.t(this.a, 0, p0, "");
        }

        public void onError(Exception p0) {
            String p0 = p0.getMessage();
            this.b.t(this.a, 1, "", p0);
        }

        public void onResponse(Object p0) {
            this.a(((String) p0));
        }

    }

    // === Inner / Anonymous Class: JSInterface$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Ljava/lang/String;>;
    class JSInterface$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final String a;
        final com.kiyo.mobile.ui.web.js.JSInterface b;

        JSInterface$2(com.kiyo.mobile.ui.web.js.JSInterface p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void a(String p0) {
            this.b.t(this.a, 0, p0, "");
        }

        public void onError(Exception p0) {
            String p0 = p0.getMessage();
            this.b.t(this.a, 1, "", p0);
        }

        public void onResponse(Object p0) {
            this.a(((String) p0));
        }

    }
}
