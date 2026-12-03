package com.onesignal;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import org.json.JSONObject;

// Source file: SourceFile
@TargetApi(19)
class WebViewManager extends com.onesignal.ActivityLifecycleHandler$ActivityAvailableListener {
    private static final int IN_APP_MESSAGE_INIT_DELAY;
    private static final int MARGIN_PX_SIZE;
    private static final String TAG;
    protected static com.onesignal.WebViewManager lastInstance;
    private android.app.Activity activity;
    private boolean closing;
    private String currentActivityName;
    private boolean dismissFired;
    private Integer lastPageHeight;
    private com.onesignal.OSInAppMessageInternal message;
    private com.onesignal.OSInAppMessageContent messageContent;
    private com.onesignal.InAppMessageView messageView;
    private final Object messageViewSyncLock;
    private com.onesignal.OSWebView webView;

    static {
        int v0 = OSViewUtils.dpToPx(24);
        WebViewManager.MARGIN_PX_SIZE = v0;
        WebViewManager.lastInstance = 0;
    }

    protected WebViewManager(com.onesignal.OSInAppMessageInternal p0, android.app.Activity p1, com.onesignal.OSInAppMessageContent p2) {
        super();
        WebViewManager$1 v0 = new WebViewManager$1(this);
        this.messageViewSyncLock = v0;
        this.currentActivityName = 0;
        this.lastPageHeight = 0;
        this.dismissFired = 0;
        this.closing = 0;
        this.message = p0;
        this.activity = p1;
        this.messageContent = p2;
    }

    static void access$000(android.app.Activity p0, com.onesignal.OSInAppMessageInternal p1, com.onesignal.OSInAppMessageContent p2) {
        WebViewManager.initInAppMessage(p0, p1, p2);
    }

    static void access$100(com.onesignal.WebViewManager p0, android.app.Activity p1, String p2, boolean p3) {
        p0.setupWebView(p1, p2, p3);
    }

    static void access$1000(com.onesignal.WebViewManager p0, android.app.Activity p1) {
        p0.setWebViewToMaxSize(p1);
    }

    static void access$1100(com.onesignal.WebViewManager p0) {
        p0.updateSafeAreaInsets();
    }

    static void access$1200(com.onesignal.WebViewManager p0, Integer p1) {
        p0.showMessageView(p1);
    }

    static void access$1300(com.onesignal.WebViewManager p0) {
        p0.removeActivityListener();
    }

    static boolean access$1402(com.onesignal.WebViewManager p0, boolean p1) {
        p0.dismissFired = p1;
        return p1;
    }

    static void access$1500(com.onesignal.WebViewManager p0, com.onesignal.InAppMessageView p1) {
        p0.setMessageView(p1);
    }

    static com.onesignal.InAppMessageView access$200(com.onesignal.WebViewManager p0) {
        return p0.messageView;
    }

    static com.onesignal.OSInAppMessageContent access$300(com.onesignal.WebViewManager p0) {
        return p0.messageContent;
    }

    static void access$400(com.onesignal.WebViewManager p0, boolean p1) {
        p0.createNewInAppMessageView(p1);
    }

    static android.app.Activity access$500(com.onesignal.WebViewManager p0) {
        return p0.activity;
    }

    static int access$600(com.onesignal.WebViewManager p0, android.app.Activity p1, org.json.JSONObject p2) {
        int p0 = p0.pageRectToViewHeight(p1, p2);
        return p0;
    }

    static boolean access$700(com.onesignal.WebViewManager p0) {
        return p0.closing;
    }

    static boolean access$702(com.onesignal.WebViewManager p0, boolean p1) {
        p0.closing = p1;
        return p1;
    }

    static com.onesignal.OSInAppMessageInternal access$800(com.onesignal.WebViewManager p0) {
        return p0.message;
    }

    static com.onesignal.OSWebView access$900(com.onesignal.WebViewManager p0) {
        return p0.webView;
    }

    private void blurryRenderingWebViewForKitKatWorkAround(android.webkit.WebView p0) {
        return;
    }

    private void calculateHeightAndShowWebViewAfterNewActivity() {
        if (this.messageView == 0) {
            return;
        }
        WebViewManager$Position v0 = this.messageView.getDisplayPosition();
        if (v0 == WebViewManager$Position.FULL_SCREEN) {
            boolean v0 = this.messageContent.isFullBleed();
            if (v0 == 0) {
                this.showMessageView(0);
                return;
            }
        }
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "In app message new activity, calculate height and show ");
        WebViewManager$6 v1 = new WebViewManager$6(this);
        OSViewUtils.decorViewReady(this.activity, v1);
    }

    private void createNewInAppMessageView(boolean p0) {
        int v0 = this.messageContent.getPageHeight();
        Integer v0 = Integer.valueOf(v0);
        this.lastPageHeight = v0;
        InAppMessageView v0 = new InAppMessageView(this.webView, this.messageContent, p0);
        this.setMessageView(v0);
        WebViewManager$8 v0 = new WebViewManager$8(this);
        this.messageView.setMessageController(v0);
        ActivityLifecycleHandler p0 = ActivityLifecycleListener.getActivityLifecycleHandler();
        if (p0 != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append(WebViewManager.TAG);
            v0.append(this.message.messageId);
            String v0 = v0.toString();
            p0.addActivityAvailableListener(v0, this);
        }
    }

    static void dismissCurrentInAppMessage() {
        StringBuilder v1 = new StringBuilder();
        v1.append("WebViewManager IAM dismissAndAwaitNextMessage lastInstance: ");
        v1.append(WebViewManager.lastInstance);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        if (WebViewManager.lastInstance != 0) {
            WebViewManager.lastInstance.dismissAndAwaitNextMessage(0);
        }
    }

    private static void enableWebViewRemoteDebugging() {
        boolean v0 = OneSignal.atLogLevel(OneSignal$LOG_LEVEL.DEBUG);
        if (v0 != 0) {
            WebView.setWebContentsDebuggingEnabled(1);
        }
    }

    private int getWebViewMaxSizeX(android.app.Activity p0) {
        boolean v0 = this.messageContent.isFullBleed();
        if (v0 != 0) {
            int p0 = OSViewUtils.getFullbleedWindowWidth(p0);
            return p0;
        }
        int p0 = OSViewUtils.getWindowWidth(p0);
        return (p0 - (WebViewManager.MARGIN_PX_SIZE * 2));
    }

    private int getWebViewMaxSizeY(android.app.Activity p0) {
        boolean v0 = this.messageContent.isFullBleed();
        if (v0 != 0) {
        } else {
        }
        int p0 = OSViewUtils.getWindowHeight(p0);
        return (p0 - (WebViewManager.MARGIN_PX_SIZE * 2));
    }

    private static void initInAppMessage(android.app.Activity p0, com.onesignal.OSInAppMessageInternal p1, com.onesignal.OSInAppMessageContent p2) {
        boolean v0 = p2.isFullBleed();
        if (v0 != 0) {
            WebViewManager.setContentSafeAreaInsets(p2, p0);
        }
        try {
            String v0 = p2.getContentHtml();
            byte[] v0 = v0.getBytes("UTF-8");
            String v0 = Base64.encodeToString(v0, 2);
            WebViewManager v1 = new WebViewManager(p1, p0, p2);
            WebViewManager.lastInstance = v1;
            WebViewManager$4 p1 = new WebViewManager$4(v1, p0, v0, p2);
            OSUtils.runOnMainUIThread(p1);
        }
        catch (UnsupportedEncodingException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Catch on initInAppMessage: ", e);
            e.printStackTrace();
        }
    }

    private int pageRectToViewHeight(android.app.Activity p0, org.json.JSONObject p1) {
        try {
            JSONObject p1 = p1.getJSONObject("rect");
            int p1 = p1.getInt("height");
            int p1 = OSViewUtils.dpToPx(p1);
            StringBuilder v1 = new StringBuilder();
            v1.append("getPageHeightData:pxHeight: ");
            v1.append(p1);
            String v1 = v1.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
            int p0 = this.getWebViewMaxSizeY(p0);
            if (p1 > p0) {
                StringBuilder p1 = new StringBuilder();
                p1.append("getPageHeightData:pxHeight is over screen max: ");
                p1.append(p0);
                String p1 = p1.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p1);
            }
        }
        return p0;
        catch (JSONException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "pageRectToViewHeight could not get page height", e);
            return -1;
        }
    }

    private void removeActivityListener() {
        ActivityLifecycleHandler v0 = ActivityLifecycleListener.getActivityLifecycleHandler();
        if (v0 != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append(WebViewManager.TAG);
            v1.append(this.message.messageId);
            String v1 = v1.toString();
            v0.removeActivityAvailableListener(v1);
        }
    }

    private static void setContentSafeAreaInsets(com.onesignal.OSInAppMessageContent p0, android.app.Activity p1) {
        String v0 = p0.getContentHtml();
        int[] p1 = OSViewUtils.getCutoutAndStatusBarInsets(p1);
        Integer v3 = Integer.valueOf(p1[0]);
        new Object[][4][0] = v3;
        Integer v4 = Integer.valueOf(p1[1]);
        new Object[][4][1] = v4;
        Integer v5 = Integer.valueOf(p1[2]);
        new Object[][4][2] = v5;
        Integer p1 = Integer.valueOf(p1[3]);
        new Object[][4][3] = p1;
        String p1 = String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", new Object[][4]);
        new Object[][1][0] = p1;
        String p1 = String.format("\n\n<script>\n    setSafeAreaInsets(%s);\n</script>", new Object[][1]);
        StringBuilder v1 = new StringBuilder();
        v1.append(v0);
        v1.append(p1);
        String p1 = v1.toString();
        p0.setContentHtml(p1);
    }

    private void setMessageView(com.onesignal.InAppMessageView p0) {
        synchronized (this.messageViewSyncLock) {
            try {
                this.messageView = p0;
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private void setWebViewToMaxSize(android.app.Activity p0) {
        int v1 = this.getWebViewMaxSizeX(p0);
        int p0 = this.getWebViewMaxSizeY(p0);
        this.webView.layout(0, 0, v1, p0);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    private void setupWebView(android.app.Activity p0, String p1, boolean p2) {
        WebViewManager.enableWebViewRemoteDebugging();
        OSWebView v0 = new OSWebView(p0);
        this.webView = v0;
        v0.setOverScrollMode(2);
        this.webView.setVerticalScrollBarEnabled(0);
        this.webView.setHorizontalScrollBarEnabled(0);
        WebSettings v0 = this.webView.getSettings();
        v0.setJavaScriptEnabled(1);
        WebViewManager$OSJavaScriptInterface v2 = new WebViewManager$OSJavaScriptInterface(this);
        this.webView.addJavascriptInterface(v2, "OSAndroid");
        if (p2 != 0) {
            this.webView.setSystemUiVisibility(3074);
            if (Build$VERSION.SDK_INT >= 30) {
                this.webView.setFitsSystemWindows(0);
            }
        }
        this.blurryRenderingWebViewForKitKatWorkAround(this.webView);
        WebViewManager$7 p2 = new WebViewManager$7(this, p0, p1);
        OSViewUtils.decorViewReady(p0, p2);
    }

    static void showMessageContent(com.onesignal.OSInAppMessageInternal p0, com.onesignal.OSInAppMessageContent p1) {
        Activity v0 = OneSignal.getCurrentActivity();
        StringBuilder v2 = new StringBuilder();
        v2.append("in app message showMessageContent on currentActivity: ");
        v2.append(v0);
        String v2 = v2.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v2);
        if (v0 != 0) {
            if (WebViewManager.lastInstance != 0) {
                if (p0.isPreview != 0) {
                    WebViewManager$2 v2 = new WebViewManager$2(v0, p0, p1);
                    WebViewManager.lastInstance.dismissAndAwaitNextMessage(v2);
                } else {
                    WebViewManager.initInAppMessage(v0, p0, p1);
                }
                return;
                Looper.prepare();
                Handler v0 = new Handler();
                WebViewManager$3 v1 = new WebViewManager$3(p0, p1);
                v0.postDelayed(v1, 200, p1);
            }
        }
    }

    private void showMessageView(Integer p0) {
        synchronized (this.messageViewSyncLock) {
            try {
                if (this.messageView == 0) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "No messageView found to update a with a new height.");
                    return;
                }
                StringBuilder v2 = new StringBuilder();
                v2.append("In app message, showing first one with height: ");
                v2.append(OneSignal$LOG_LEVEL.WARN);
                String v2 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v2);
                this.messageView.setWebView(this.webView);
                if (OneSignal$LOG_LEVEL.WARN != 0) {
                    this.lastPageHeight = OneSignal$LOG_LEVEL.WARN;
                    int p0 = OneSignal$LOG_LEVEL.WARN.intValue();
                    this.messageView.updateHeight(p0);
                }
                this.messageView.showView(this.activity);
                this.messageView.checkIfShouldDismiss();
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private void updateSafeAreaInsets() {
        WebViewManager$5 v0 = new WebViewManager$5(this);
        OSUtils.runOnMainUIThread(v0);
    }

    void available(android.app.Activity p0) {
        this.activity = p0;
        String p0 = p0.getLocalClassName();
        this.currentActivityName = p0;
        StringBuilder v1 = new StringBuilder();
        v1.append("In app message activity available currentActivityName: ");
        v1.append(this.currentActivityName);
        v1.append(" lastActivityName: ");
        v1.append(this.currentActivityName);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        if (this.currentActivityName == 0) {
            this.showMessageView(0);
        } else {
            boolean p0 = this.currentActivityName.equals(this.currentActivityName);
            if (p0 == 0) {
                if (this.closing == 0) {
                    if (this.messageView != 0) {
                        this.messageView.removeAllViews();
                    }
                    this.showMessageView(this.lastPageHeight);
                    this.calculateHeightAndShowWebViewAfterNewActivity();
                }
            }
        }
    }

    protected void dismissAndAwaitNextMessage(com.onesignal.WebViewManager$OneSignalGenericCallback p0) {
        if (this.messageView != 0) {
            if (this.dismissFired != 0) {
            } else {
                if (this.message != 0) {
                    if (this.messageView != 0) {
                        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
                        v0.onMessageWillDismiss(this.message);
                    }
                }
                WebViewManager$9 v1 = new WebViewManager$9(this, p0);
                this.messageView.dismissAndAwaitNextMessage(v1);
                this.dismissFired = 1;
                return;
            }
        }
        if (1 != 0) {
            1.onComplete();
        }
    }

    void stopped(android.app.Activity p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("In app message activity stopped, cleaning views, currentActivityName: ");
        v1.append(this.currentActivityName);
        v1.append("\nactivity: ");
        v1.append(this.activity);
        v1.append("\nmessageView: ");
        v1.append(this.messageView);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        if (this.messageView != 0) {
            String p0 = p0.getLocalClassName();
            boolean p0 = p0.equals(this.currentActivityName);
            if (p0 != 0) {
                this.messageView.removeAllViews();
            }
        }
    }

    // === Inner / Anonymous Class: WebViewManager$1 ===
    // Source file: SourceFile
    class WebViewManager$1 {
        final com.onesignal.WebViewManager this$0;

        WebViewManager$1(com.onesignal.WebViewManager p0) {
            this.this$0 = p0;
            super();
        }

    }

    // === Inner / Anonymous Class: WebViewManager$10 ===
    // Source file: SourceFile
    class WebViewManager$10 {
        static final int[] $SwitchMap$com$onesignal$WebViewManager$Position;

        static {
            WebViewManager$Position[] v0 = WebViewManager$Position.values();
            WebViewManager$10.$SwitchMap$com$onesignal$WebViewManager$Position = new int[][v0.length];
            try {
                int v1 = WebViewManager$Position.TOP_BANNER.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = WebViewManager$Position.BOTTOM_BANNER.ordinal();
                    WebViewManager$10.$SwitchMap$com$onesignal$WebViewManager$Position[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                }
            }
        }

    }

    // === Inner / Anonymous Class: WebViewManager$2 ===
    // Source file: SourceFile
    class WebViewManager$2 implements com.onesignal.WebViewManager$OneSignalGenericCallback {
        final com.onesignal.OSInAppMessageContent val$content;
        final android.app.Activity val$currentActivity;
        final com.onesignal.OSInAppMessageInternal val$message;

        WebViewManager$2(android.app.Activity p0, com.onesignal.OSInAppMessageInternal p1, com.onesignal.OSInAppMessageContent p2) {
            this.val$currentActivity = p0;
            this.val$message = p1;
            this.val$content = p2;
            super();
        }

        public void onComplete() {
            WebViewManager.lastInstance = 0;
            WebViewManager.access$000(this.val$currentActivity, this.val$message, this.val$content);
        }

    }

    // === Inner / Anonymous Class: WebViewManager$3 ===
    // Source file: SourceFile
    class WebViewManager$3 implements Runnable {
        final com.onesignal.OSInAppMessageContent val$content;
        final com.onesignal.OSInAppMessageInternal val$message;

        WebViewManager$3(com.onesignal.OSInAppMessageInternal p0, com.onesignal.OSInAppMessageContent p1) {
            this.val$message = p0;
            this.val$content = p1;
            super();
        }

        public void run() {
            WebViewManager.showMessageContent(this.val$message, this.val$content);
        }

    }

    // === Inner / Anonymous Class: WebViewManager$4 ===
    // Source file: SourceFile
    class WebViewManager$4 implements Runnable {
        final String val$base64Str;
        final com.onesignal.OSInAppMessageContent val$content;
        final android.app.Activity val$currentActivity;
        final com.onesignal.WebViewManager val$webViewManager;

        WebViewManager$4(com.onesignal.WebViewManager p0, android.app.Activity p1, String p2, com.onesignal.OSInAppMessageContent p3) {
            this.val$webViewManager = p0;
            this.val$currentActivity = p1;
            this.val$base64Str = p2;
            this.val$content = p3;
            super();
        }

        public void run() {
            try {
                boolean v3 = this.val$content.isFullBleed();
                WebViewManager.access$100(this.val$webViewManager, this.val$currentActivity, this.val$base64Str, v3);
            }
            catch (Exception e) {
                String v1 = e.getMessage();
                if (v1 != 0) {
                    String v1 = e.getMessage();
                    boolean v1 = v1.contains("No WebView installed");
                    if (v1 != 0) {
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error setting up WebView: ", e);
                        return;
                    }
                }
                throw e;
            }
        }

    }

    // === Inner / Anonymous Class: WebViewManager$5 ===
    // Source file: SourceFile
    class WebViewManager$5 implements Runnable {
        final com.onesignal.WebViewManager this$0;

        WebViewManager$5(com.onesignal.WebViewManager p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            Activity v0 = WebViewManager.access$500(this.this$0);
            int[] v0 = OSViewUtils.getCutoutAndStatusBarInsets(v0);
            Integer v3 = Integer.valueOf(v0[0]);
            new Object[][4][0] = v3;
            Integer v4 = Integer.valueOf(v0[1]);
            new Object[][4][1] = v4;
            Integer v5 = Integer.valueOf(v0[2]);
            new Object[][4][2] = v5;
            Integer v0 = Integer.valueOf(v0[3]);
            new Object[][4][3] = v0;
            String v0 = String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", new Object[][4]);
            new Object[][1][0] = v0;
            String v0 = String.format("setSafeAreaInsets(%s)", new Object[][1]);
            OSWebView v1 = WebViewManager.access$900(this.this$0);
            v1.evaluateJavascript(v0, 0);
        }

    }

    // === Inner / Anonymous Class: WebViewManager$6 ===
    // Source file: SourceFile
    class WebViewManager$6 implements Runnable {
        final com.onesignal.WebViewManager this$0;

        WebViewManager$6(com.onesignal.WebViewManager p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            Activity v1 = WebViewManager.access$500(this.this$0);
            WebViewManager.access$1000(this.this$0, v1);
            OSInAppMessageContent v0 = WebViewManager.access$300(this.this$0);
            boolean v0 = v0.isFullBleed();
            if (v0 != 0) {
                WebViewManager.access$1100(this.this$0);
            }
            OSWebView v0 = WebViewManager.access$900(this.this$0);
            WebViewManager$6$1 v1 = new WebViewManager$6$1(this);
            v0.evaluateJavascript("getPageMetaData()", v1);
        }

    }

    // === Inner / Anonymous Class: WebViewManager$6$1 ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Object;Landroid/webkit/ValueCallback<Ljava/lang/String;>;
    class WebViewManager$6$1 implements android.webkit.ValueCallback {
        final com.onesignal.WebViewManager$6 this$1;

        WebViewManager$6$1(com.onesignal.WebViewManager$6 p0) {
            this.this$1 = p0;
            super();
        }

        public void onReceiveValue(Object p0) {
            this.onReceiveValue(((String) p0));
        }

        public void onReceiveValue(String p0) {
            try {
                Activity v1 = WebViewManager.access$500(this.this$1.this$0);
                JSONObject v2 = new JSONObject(p0);
                int p0 = WebViewManager.access$600(this.this$1.this$0, v1, v2);
                Integer p0 = Integer.valueOf(p0);
                WebViewManager.access$1200(this.this$1.this$0, p0);
            }
            catch (JSONException e) {
                e.printStackTrace();
            }
        }

    }

    // === Inner / Anonymous Class: WebViewManager$7 ===
    // Source file: SourceFile
    class WebViewManager$7 implements Runnable {
        final com.onesignal.WebViewManager this$0;
        final String val$base64Message;
        final android.app.Activity val$currentActivity;

        WebViewManager$7(com.onesignal.WebViewManager p0, android.app.Activity p1, String p2) {
            this.this$0 = p0;
            this.val$currentActivity = p1;
            this.val$base64Message = p2;
            super();
        }

        public void run() {
            WebViewManager.access$1000(this.this$0, this.val$currentActivity);
            OSWebView v0 = WebViewManager.access$900(this.this$0);
            v0.loadData(this.val$base64Message, "text/html; charset=utf-8", "base64");
        }

    }

    // === Inner / Anonymous Class: WebViewManager$8 ===
    // Source file: SourceFile
    class WebViewManager$8 implements com.onesignal.InAppMessageView$InAppMessageViewListener {
        final com.onesignal.WebViewManager this$0;

        WebViewManager$8(com.onesignal.WebViewManager p0) {
            this.this$0 = p0;
            super();
        }

        public void onMessageWasDismissed() {
            OSInAppMessageController v0 = OneSignal.getInAppMessageController();
            OSInAppMessageInternal v1 = WebViewManager.access$800(this.this$0);
            v0.messageWasDismissed(v1);
            WebViewManager.access$1300(this.this$0);
        }

        public void onMessageWasShown() {
            OSInAppMessageController v0 = OneSignal.getInAppMessageController();
            OSInAppMessageInternal v1 = WebViewManager.access$800(this.this$0);
            v0.onMessageWasShown(v1);
        }

        public void onMessageWillDismiss() {
            OSInAppMessageController v0 = OneSignal.getInAppMessageController();
            OSInAppMessageInternal v1 = WebViewManager.access$800(this.this$0);
            v0.onMessageWillDismiss(v1);
        }

    }

    // === Inner / Anonymous Class: WebViewManager$9 ===
    // Source file: SourceFile
    class WebViewManager$9 implements com.onesignal.WebViewManager$OneSignalGenericCallback {
        final com.onesignal.WebViewManager this$0;
        final com.onesignal.WebViewManager$OneSignalGenericCallback val$callback;

        WebViewManager$9(com.onesignal.WebViewManager p0, com.onesignal.WebViewManager$OneSignalGenericCallback p1) {
            this.this$0 = p0;
            this.val$callback = p1;
            super();
        }

        public void onComplete() {
            WebViewManager.access$1402(this.this$0, 0);
            WebViewManager.access$1500(this.this$0, 0);
            if (this.val$callback != 0) {
                this.val$callback.onComplete();
            }
        }

    }

    // === Inner / Anonymous Class: WebViewManager$OneSignalGenericCallback ===
    // Source file: SourceFile
    abstract interface WebViewManager$OneSignalGenericCallback {
        public abstract void onComplete();

    }

    // === Inner / Anonymous Class: WebViewManager$OSJavaScriptInterface ===
    // Source file: SourceFile
    class WebViewManager$OSJavaScriptInterface {
        static final String EVENT_TYPE_ACTION_TAKEN;
        static final String EVENT_TYPE_KEY;
        static final String EVENT_TYPE_PAGE_CHANGE;
        static final String EVENT_TYPE_RENDERING_COMPLETE;
        static final String EVENT_TYPE_RESIZE;
        static final String GET_PAGE_META_DATA_JS_FUNCTION;
        static final String IAM_DISPLAY_LOCATION_KEY;
        static final String IAM_DRAG_TO_DISMISS_DISABLED_KEY;
        static final String IAM_PAGE_META_DATA_KEY;
        static final String JS_OBJ_NAME;
        static final String SAFE_AREA_JS_OBJECT;
        static final String SET_SAFE_AREA_INSETS_JS_FUNCTION;
        static final String SET_SAFE_AREA_INSETS_SCRIPT;
        final com.onesignal.WebViewManager this$0;

        WebViewManager$OSJavaScriptInterface(com.onesignal.WebViewManager p0) {
            this.this$0 = p0;
            super();
        }

        private com.onesignal.WebViewManager$Position getDisplayLocation(org.json.JSONObject p0) {
            try {
                boolean v2 = p0.has("displayLocation");
                if (v2 != 0) {
                    Object v2 = p0.get("displayLocation");
                    boolean v2 = v2.equals("");
                    if (v2 == 0) {
                        String p0 = p0.optString("displayLocation", "FULL_SCREEN");
                        String p0 = p0.toUpperCase();
                        WebViewManager$Position p0 = WebViewManager$Position.valueOf(p0);
                    }
                    catch (JSONException e) {
                        e.printStackTrace();
                        return p0;
                    }
                }
            }
        }

        private boolean getDragToDismissDisabled(org.json.JSONObject p0) {
            try {
                boolean p0 = p0.getBoolean("dragToDismissDisabled");
            }
            return p0;
            catch (JSONException e) {
                return 0;
            }
        }

        private int getPageHeightData(org.json.JSONObject p0) {
            try {
                Activity v1 = WebViewManager.access$500(this.this$0);
                JSONObject p0 = p0.getJSONObject("pageMetaData");
                int p0 = WebViewManager.access$600(this.this$0, v1, p0);
            }
            return p0;
            catch (JSONException e) {
                return -1;
            }
        }

        private void handleActionTaken(org.json.JSONObject p0) {
            JSONObject p0 = p0.getJSONObject("body");
            String v0 = p0.optString("id", 0);
            boolean v3 = p0.getBoolean("close");
            WebViewManager.access$702(this.this$0, v3);
            OSInAppMessageInternal v2 = WebViewManager.access$800(this.this$0);
            if (v2.isPreview != 0) {
                OSInAppMessageController v0 = OneSignal.getInAppMessageController();
                OSInAppMessageInternal v2 = WebViewManager.access$800(this.this$0);
                v0.onMessageActionOccurredOnPreview(v2, p0);
            } else {
                if (v0 != 0) {
                    OSInAppMessageController v0 = OneSignal.getInAppMessageController();
                    OSInAppMessageInternal v2 = WebViewManager.access$800(this.this$0);
                    v0.onMessageActionOccurredOnMessage(v2, p0);
                }
            }
            boolean p0 = WebViewManager.access$700(this.this$0);
            if (p0 != 0) {
                this.this$0.dismissAndAwaitNextMessage(0);
            }
        }

        private void handlePageChange(org.json.JSONObject p0) {
            OSInAppMessageController v0 = OneSignal.getInAppMessageController();
            OSInAppMessageInternal v1 = WebViewManager.access$800(this.this$0);
            v0.onPageChanged(v1, p0);
        }

        private void handleRenderComplete(org.json.JSONObject p0) {
            WebViewManager$Position v0 = this.getDisplayLocation(p0);
            if (v0 == WebViewManager$Position.FULL_SCREEN) {
            } else {
                int v1 = this.getPageHeightData(p0);
            }
            boolean p0 = this.getDragToDismissDisabled(p0);
            OSInAppMessageContent v2 = WebViewManager.access$300(this.this$0);
            v2.setDisplayLocation(v0);
            OSInAppMessageContent v0 = WebViewManager.access$300(this.this$0);
            v0.setPageHeight(v1);
            WebViewManager.access$400(this.this$0, p0);
        }

        @JavascriptInterface
        public void postMessage(String p0) {
            try {
                StringBuilder v1 = new StringBuilder();
                v1.append("OSJavaScriptInterface:postMessage: ");
                v1.append(p0);
                String v1 = v1.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
                JSONObject v0 = new JSONObject(p0);
                String p0 = v0.getString("type");
                int v1 = p0.hashCode();
                switch (v1) {
                    case -1484226720: /* branch -> @0x49 */ break;
                    case -934437708: /* branch -> @0x3f */ break;
                    case 42998156: /* branch -> @0x35 */ break;
                    case 1851145598: /* branch -> @0x2b */ break;
                }
                boolean p0 = p0.equals("action_taken");
                if (p0 != 0) {
                    boolean p0 = 1.equals("rendering_complete");
                    if (p0 != 0) {
                        boolean p0 = 0.equals("resize");
                        if (p0 != 0) {
                            boolean p0 = 2.equals("page_change");
                            if (p0 != 0) {
                            } else {
                            }
                            if (-1 != 0) {
                                if (-1 != 1) {
                                    if (-1 != 3) {
                                    } else {
                                    this.handlePageChange(v0);
                                    InAppMessageView p0 = WebViewManager.access$200(this.this$0);
                                    boolean p0 = p0.isDragging();
                                    if (p0 == 0) {
                                    this.handleActionTaken(v0);
                                    this.handleRenderComplete(v0);
                                    }
                                    catch (JSONException e) {
                                    e.printStackTrace();
                                    return;
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: WebViewManager$Position ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/WebViewManager$Position;>;
    final enum WebViewManager$Position {
        private static final com.onesignal.WebViewManager$Position[] $VALUES;
        public static final com.onesignal.WebViewManager$Position BOTTOM_BANNER;
        public static final com.onesignal.WebViewManager$Position CENTER_MODAL;
        public static final com.onesignal.WebViewManager$Position FULL_SCREEN;
        public static final com.onesignal.WebViewManager$Position TOP_BANNER;

        static {
            WebViewManager$Position v0 = new WebViewManager$Position("TOP_BANNER", 0);
            WebViewManager$Position.TOP_BANNER = v0;
            WebViewManager$Position v1 = new WebViewManager$Position("BOTTOM_BANNER", 1);
            WebViewManager$Position.BOTTOM_BANNER = v1;
            WebViewManager$Position v3 = new WebViewManager$Position("CENTER_MODAL", 2);
            WebViewManager$Position.CENTER_MODAL = v3;
            WebViewManager$Position v5 = new WebViewManager$Position("FULL_SCREEN", 3);
            WebViewManager$Position.FULL_SCREEN = v5;
            new WebViewManager$Position[][4][0] = v0;
            new WebViewManager$Position[][4][1] = v1;
            new WebViewManager$Position[][4][2] = v3;
            new WebViewManager$Position[][4][3] = v5;
            WebViewManager$Position.$VALUES = new WebViewManager$Position[][4];
        }

        // Signature: ()V
        private WebViewManager$Position(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.WebViewManager$Position valueOf(String p0) {
            Enum p0 = Enum.valueOf(WebViewManager$Position.class, p0);
            return ((WebViewManager$Position) p0);
        }

        public static com.onesignal.WebViewManager$Position[] values() {
            Object v0 = WebViewManager$Position.$VALUES.clone();
            return ((WebViewManager$Position[]) v0);
        }

        boolean isBanner() {
            int v1 = this.ordinal();
            if (WebViewManager$10.$SwitchMap$com$onesignal$WebViewManager$Position[v1] != 1) {
                if (WebViewManager$10.$SwitchMap$com$onesignal$WebViewManager$Position[v1] != 2) {
                    return 0;
                }
            }
            return 1;
        }

    }
}
