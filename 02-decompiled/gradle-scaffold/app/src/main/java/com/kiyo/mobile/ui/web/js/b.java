package com.kiyo.mobile.ui.web.js;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.d0;
import com.juxiao.library_utils.DeviceUuidFactory;
import com.kiyo.mobile.base.fragment.BaseStatusDialogFragment;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.utils.j;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VersionUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import d5.a;
import w4.a;

// Source file: SourceFile
public class b {
    private final com.kiyo.mobile.base.fragment.BaseStatusDialogFragment a;
    private androidx.fragment.app.FragmentActivity b;
    private int c;

    public b(com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog p0) {
        super();
        this.a = p0;
        FragmentActivity p0 = p0.getActivity();
        this.b = p0;
    }

    public static void a() {
        b.b();
    }

    private static void b() {
        CoreManager.notifyClients(IRoomCoreClient.class, "onShowGiftSelector", new Object[][0]);
    }

    @JavascriptInterface
    public String canClose() {
        return "0";
    }

    @JavascriptInterface
    public void closeLoadingView() {
        if (this.a != 0) {
            boolean v0 = this.a.isAdded();
            if (v0 != 0) {
                this.a.hideStatus();
            }
        }
    }

    @JavascriptInterface
    public void closeWin() {
        if (this.a != 0) {
            boolean v0 = this.a.isAdded();
            if (v0 != 0) {
                this.a.dismissAllowingStateLoss();
            }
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
    public String getDeviceId() {
        Application v0 = d0.a();
        String v0 = DeviceUuidFactory.getDeviceId(v0);
        return v0;
    }

    @JavascriptInterface
    public String getDeviceIsSimulator() {
        a v0 = a.b();
        Application v1 = d0.a();
        boolean v0 = v0.a(v1);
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
    public void openChargePage() {
        if (this.b != 0) {
            WalletActivity.a2(this.b);
        }
    }

    @JavascriptInterface
    public void openPersonPage(String p0) {
        if (this.b != 0) {
            boolean v0 = UIUtils.checkActivityValid(this.b);
            if (v0 == 0) {
            } else {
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
        }
    }

    @JavascriptInterface
    public void openRoom(String p0) {
        if (this.b != 0) {
            boolean v0 = UIUtils.checkActivityValid(this.b);
            if (v0 == 0) {
            } else {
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
        }
    }

    @JavascriptInterface
    public void showFullScreenWebView(String p0) {
        if (this.b != 0) {
            boolean v0 = UIUtils.checkActivityValid(this.b);
            if (v0 != 0) {
                boolean v0 = StringUtils.isEmpty(p0);
                if (v0 != 0) {
                } else {
                    CommonWebViewActivity.start(this.b, p0);
                }
            }
        }
    }

    @JavascriptInterface
    public void showGiftDialog() {
        if (this.b != 0) {
            boolean v0 = UIUtils.checkActivityValid(this.b);
            if (v0 == 0) {
            } else {
                if (this.a != 0) {
                    boolean v0 = this.a.isAdded();
                    if (v0 != 0) {
                        this.a.dismissAllowingStateLoss();
                    }
                }
                a v1 = new a();
                this.b.runOnUiThread(v1);
            }
        }
    }

    @JavascriptInterface
    public void showLoadingView() {
        if (this.a != 0) {
            boolean v0 = this.a.isAdded();
            if (v0 != 0) {
                this.a.showLoading();
            }
        }
    }

    @JavascriptInterface
    public void skipRoomFrame(String p0) {
        try {
            boolean v0 = StringUtils.isEmpty(p0);
            if (v0 == 0) {
                if (this.b != 0) {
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
    }

}