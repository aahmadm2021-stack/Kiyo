package com.onesignal;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import androidx.core.widget.i;

// Source file: SourceFile
class InAppMessageView {
    private static final int ACTIVITY_BACKGROUND_COLOR_EMPTY;
    private static final int ACTIVITY_BACKGROUND_COLOR_FULL;
    private static final int ACTIVITY_FINISH_AFTER_DISMISS_DELAY_MS;
    private static final int ACTIVITY_INIT_DELAY;
    private static final int DRAG_THRESHOLD_PX_SIZE;
    private static final int IN_APP_BACKGROUND_ANIMATION_DURATION_MS;
    private static final int IN_APP_BANNER_ANIMATION_DURATION_MS;
    private static final int IN_APP_CENTER_ANIMATION_DURATION_MS;
    private static final String IN_APP_MESSAGE_CARD_VIEW_TAG;
    private android.app.Activity currentActivity;
    private boolean disableDragDismiss;
    private double displayDuration;
    private com.onesignal.WebViewManager$Position displayLocation;
    private com.onesignal.DraggableRelativeLayout draggableRelativeLayout;
    private final android.os.Handler handler;
    private boolean hasBackground;
    private boolean isDragging;
    private int marginPxSizeBottom;
    private int marginPxSizeLeft;
    private int marginPxSizeRight;
    private int marginPxSizeTop;
    private com.onesignal.OSInAppMessageContent messageContent;
    private com.onesignal.InAppMessageView$InAppMessageViewListener messageController;
    private int pageHeight;
    private int pageWidth;
    private android.widget.RelativeLayout parentRelativeLayout;
    private android.widget.PopupWindow popupWindow;
    private Runnable scheduleDismissRunnable;
    private boolean shouldDismissWhenActive;
    private android.webkit.WebView webView;

    static {
        int v0 = Color.parseColor("#00000000");
        InAppMessageView.ACTIVITY_BACKGROUND_COLOR_EMPTY = v0;
        int v0 = Color.parseColor("#BB000000");
        InAppMessageView.ACTIVITY_BACKGROUND_COLOR_FULL = v0;
        int v0 = OSViewUtils.dpToPx(4);
        InAppMessageView.DRAG_THRESHOLD_PX_SIZE = v0;
    }

    InAppMessageView(android.webkit.WebView p0, com.onesignal.OSInAppMessageContent p1, boolean p2) {
        super();
        Handler v0 = new Handler();
        this.handler = v0;
        int v1 = OSViewUtils.dpToPx(24);
        this.marginPxSizeLeft = v1;
        int v1 = OSViewUtils.dpToPx(24);
        this.marginPxSizeRight = v1;
        int v1 = OSViewUtils.dpToPx(24);
        this.marginPxSizeTop = v1;
        int v0 = OSViewUtils.dpToPx(24);
        this.marginPxSizeBottom = v0;
        this.shouldDismissWhenActive = 0;
        this.isDragging = 0;
        this.disableDragDismiss = 0;
        this.webView = p0;
        WebViewManager$Position p0 = p1.getDisplayLocation();
        this.displayLocation = p0;
        int p0 = p1.getPageHeight();
        this.pageHeight = p0;
        this.pageWidth = -1;
        Double p0 = p1.getDisplayDuration();
        if (p0 == 0) {
        } else {
            Double p0 = p1.getDisplayDuration();
            double v0 = p0.doubleValue();
        }
        this.displayDuration = v0;
        boolean p0 = this.displayLocation.isBanner();
        this.hasBackground = (p0 ^ 1);
        this.disableDragDismiss = p2;
        this.messageContent = p1;
        this.setMarginsFromContent(p1);
    }

    static android.webkit.WebView access$000(com.onesignal.InAppMessageView p0) {
        return p0.webView;
    }

    static com.onesignal.DraggableRelativeLayout access$100(com.onesignal.InAppMessageView p0) {
        return p0.draggableRelativeLayout;
    }

    static com.onesignal.InAppMessageView$InAppMessageViewListener access$1000(com.onesignal.InAppMessageView p0) {
        return p0.messageController;
    }

    static void access$1100(com.onesignal.InAppMessageView p0, com.onesignal.WebViewManager$Position p1, android.view.View p2, android.view.View p3) {
        p0.animateInAppMessage(p1, p2, p3);
    }

    static void access$1200(com.onesignal.InAppMessageView p0) {
        p0.startDismissTimerIfNeeded();
    }

    static void access$1300(com.onesignal.InAppMessageView p0, com.onesignal.WebViewManager$OneSignalGenericCallback p1) {
        p0.finishAfterDelay(p1);
    }

    static boolean access$1402(com.onesignal.InAppMessageView p0, boolean p1) {
        p0.isDragging = p1;
        return p1;
    }

    static Runnable access$1502(com.onesignal.InAppMessageView p0, Runnable p1) {
        p0.scheduleDismissRunnable = p1;
        return p1;
    }

    static boolean access$1602(com.onesignal.InAppMessageView p0, boolean p1) {
        p0.shouldDismissWhenActive = p1;
        return p1;
    }

    static void access$1700(com.onesignal.InAppMessageView p0, android.app.Activity p1) {
        p0.delayShowUntilAvailable(p1);
    }

    static boolean access$1800(com.onesignal.InAppMessageView p0) {
        return p0.hasBackground;
    }

    static void access$1900(com.onesignal.InAppMessageView p0, android.view.View p1, com.onesignal.WebViewManager$OneSignalGenericCallback p2) {
        p0.animateAndDismissLayout(p1, p2);
    }

    static com.onesignal.WebViewManager$Position access$200(com.onesignal.InAppMessageView p0) {
        return p0.displayLocation;
    }

    static void access$2000(com.onesignal.InAppMessageView p0) {
        p0.cleanupViewsAfterDismiss();
    }

    static boolean access$300(com.onesignal.InAppMessageView p0) {
        return p0.disableDragDismiss;
    }

    static com.onesignal.DraggableRelativeLayout$Params access$400(com.onesignal.InAppMessageView p0, int p1, com.onesignal.WebViewManager$Position p2, boolean p3) {
        DraggableRelativeLayout$Params p0 = p0.createDraggableLayoutParams(p1, p2, p3);
        return p0;
    }

    static android.app.Activity access$500(com.onesignal.InAppMessageView p0) {
        return p0.currentActivity;
    }

    static void access$600(com.onesignal.InAppMessageView p0, android.content.Context p1, android.widget.RelativeLayout$LayoutParams p2, com.onesignal.DraggableRelativeLayout$Params p3) {
        p0.setUpDraggableLayout(p1, p2, p3);
    }

    static void access$700(com.onesignal.InAppMessageView p0, android.content.Context p1) {
        p0.setUpParentRelativeLayout(p1);
    }

    static android.widget.RelativeLayout access$800(com.onesignal.InAppMessageView p0) {
        return p0.parentRelativeLayout;
    }

    static void access$900(com.onesignal.InAppMessageView p0, android.widget.RelativeLayout p1) {
        p0.createPopupWindow(p1);
    }

    private void animateAndDismissLayout(android.view.View p0, com.onesignal.WebViewManager$OneSignalGenericCallback p1) {
        InAppMessageView$8 v5 = new InAppMessageView$8(this, p1);
        ValueAnimator p0 = this.animateBackgroundColor(p0, 400, InAppMessageView.ACTIVITY_BACKGROUND_COLOR_FULL, InAppMessageView.ACTIVITY_BACKGROUND_COLOR_EMPTY, v5);
        p0.start();
    }

    private android.animation.ValueAnimator animateBackgroundColor(android.view.View p0, int p1, int p2, int p3, android.animation.Animator$AnimatorListener p4) {
        ValueAnimator p0 = OneSignalAnimate.animateViewColor(p0, p1, p2, p3, p4);
        return p0;
    }

    private void animateBottom(android.view.View p0, int p1, android.view.animation.Animation$AnimationListener p2) {
        OneSignalBounceInterpolator v4 = new OneSignalBounceInterpolator(0x3fb999999999999aL, v6, 1075838976, v8);
        Animation p0 = OneSignalAnimate.animateViewByTranslation(p0, ((float) (p1 + this.marginPxSizeBottom)), 0, 1000, v4, p2);
        p0.start();
    }

    private void animateCenter(android.view.View p0, android.view.View p1, android.view.animation.Animation$AnimationListener p2, android.animation.Animator$AnimatorListener p3) {
        OneSignalBounceInterpolator v0 = new OneSignalBounceInterpolator(0x3fb999999999999aL, v2, 1075838976, v4);
        Animation p0 = OneSignalAnimate.animateViewSmallToLarge(p0, 1000, v0, p2);
        ValueAnimator p1 = this.animateBackgroundColor(p1, 400, InAppMessageView.ACTIVITY_BACKGROUND_COLOR_EMPTY, InAppMessageView.ACTIVITY_BACKGROUND_COLOR_FULL, p3);
        p0.start();
        p1.start();
    }

    private void animateInAppMessage(com.onesignal.WebViewManager$Position p0, android.view.View p1, android.view.View p2) {
        View v0 = p1.findViewWithTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
        Animation$AnimationListener v1 = this.createAnimationListener(((CardView) v0));
        int p0 = p0.ordinal();
        if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[p0] != 1) {
            if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[p0] != 2) {
                if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[p0] != 3) {
                    if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[p0] != 4) {
                    } else {
                        this.animateCenter(p1, p2, v1, 0);
                        int p0 = this.webView.getHeight();
                        this.animateBottom(4, p0, v1);
                        int p0 = this.webView.getHeight();
                        this.animateTop(4, p0, v1);
                    }
                }
            }
        }
    }

    private void animateTop(android.view.View p0, int p1, android.view.animation.Animation$AnimationListener p2) {
        OneSignalBounceInterpolator v4 = new OneSignalBounceInterpolator(0x3fb999999999999aL, v6, 1075838976, v8);
        Animation p0 = OneSignalAnimate.animateViewByTranslation(p0, ((float) ((-p1) - this.marginPxSizeTop)), 0, 1000, v4, p2);
        p0.start();
    }

    private void cleanupViewsAfterDismiss() {
        this.removeAllViews();
        if (this.messageController != 0) {
            this.messageController.onMessageWasDismissed();
        }
    }

    private android.view.animation.Animation$AnimationListener createAnimationListener(androidx.cardview.widget.CardView p0) {
        InAppMessageView$7 v0 = new InAppMessageView$7(this, p0);
        return v0;
    }

    private androidx.cardview.widget.CardView createCardView(android.content.Context p0) {
        CardView v0 = new CardView(p0);
        if (this.displayLocation == WebViewManager$Position.FULL_SCREEN) {
        } else {
        }
        RelativeLayout$LayoutParams v1 = new RelativeLayout$LayoutParams(-1, -2);
        v1.addRule(13);
        v0.setLayoutParams(v1);
        if (Build$VERSION.SDK_INT == 23) {
            v0.setCardElevation(0);
        } else {
            int p0 = OSViewUtils.dpToPx(5);
            v0.setCardElevation(((float) p0));
        }
        int p0 = OSViewUtils.dpToPx(8);
        v0.setRadius(((float) p0));
        v0.setClipChildren(0);
        v0.setClipToPadding(0);
        v0.setPreventCornerOverlap(0);
        v0.setCardBackgroundColor(0);
        return v0;
    }

    private com.onesignal.DraggableRelativeLayout$Params createDraggableLayoutParams(int p0, com.onesignal.WebViewManager$Position p1, boolean p2) {
        DraggableRelativeLayout$Params v0 = new DraggableRelativeLayout$Params();
        v0.maxXPos = this.marginPxSizeRight;
        v0.maxYPos = this.marginPxSizeTop;
        v0.draggingDisabled = p2;
        v0.messageHeight = p0;
        int p2 = this.getDisplayYSize();
        v0.height = p2;
        int v1 = p1.ordinal();
        if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] != 1) {
            if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] != 2) {
                if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] != 3) {
                    if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] != 4) {
                    } else {
                        int p0 = this.getDisplayYSize();
                        v0.messageHeight = (p0 - (this.marginPxSizeBottom + this.marginPxSizeTop));
                        int p2 = this.getDisplayYSize();
                        v0.dragThresholdY = (InAppMessageView.DRAG_THRESHOLD_PX_SIZE + ((p2 / 2) - ((p0 - (this.marginPxSizeBottom + this.marginPxSizeTop)) / 2)));
                        v0.maxYPos = ((p2 / 2) - ((p0 - (this.marginPxSizeBottom + this.marginPxSizeTop)) / 2));
                        v0.posY = ((p2 / 2) - ((p0 - (this.marginPxSizeBottom + this.marginPxSizeTop)) / 2));
                        int p2 = this.getDisplayYSize();
                        v0.posY = (p2 - (InAppMessageView.DRAG_THRESHOLD_PX_SIZE + ((p2 / 2) - ((p0 - (this.marginPxSizeBottom + this.marginPxSizeTop)) / 2))));
                        v0.dragThresholdY = (this.marginPxSizeBottom + InAppMessageView.DRAG_THRESHOLD_PX_SIZE);
                        v0.dragThresholdY = (this.marginPxSizeTop - InAppMessageView.DRAG_THRESHOLD_PX_SIZE);
                    }
                    if (p1 == WebViewManager$Position.TOP_BANNER) {
                    }
                    v0.dragDirection = 0;
                    return v0;
                }
            }
        }
    }

    private android.widget.RelativeLayout$LayoutParams createParentRelativeLayoutParams() {
        RelativeLayout$LayoutParams v0 = new RelativeLayout$LayoutParams(this.pageWidth, -1);
        int v2 = this.displayLocation.ordinal();
        if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v2] != 1) {
            if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v2] != 2) {
                if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v2] != 3) {
                    if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v2] != 4) {
                    } else {
                        v0.addRule(13);
                        v0.addRule(12);
                        v0.addRule(14);
                        v0.addRule(10);
                        v0.addRule(14);
                    }
                    return v0;
                }
            }
        }
    }

    private void createPopupWindow(android.widget.RelativeLayout p0) {
        if (this.hasBackground != 0) {
        } else {
        }
        if (this.hasBackground != 0) {
        } else {
        }
        PopupWindow v0 = new PopupWindow(p0, this.pageWidth, -2, 1);
        this.popupWindow = v0;
        ColorDrawable p0 = new ColorDrawable(0);
        v0.setBackgroundDrawable(p0);
        this.popupWindow.setTouchable(1);
        this.popupWindow.setClippingEnabled(0);
        if (this.hasBackground == 0) {
            int v0 = this.displayLocation.ordinal();
            if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v0] != 1) {
                if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v0] != 2) {
                    if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v0] != 3) {
                        if (InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v0] != 4) {
                        }
                    }
                    boolean p0 = this.messageContent.isFullBleed();
                    if (p0 != 0) {
                    } else {
                    }
                    i.b(this.popupWindow, 1003);
                    Window v0 = this.currentActivity.getWindow();
                    View v0 = v0.getDecorView();
                    View v0 = v0.getRootView();
                    this.popupWindow.showAtLocation(v0, 0, 0, 0);
                }
            }
        }
    }

    private void delayShowUntilAvailable(android.app.Activity p0) {
        boolean v0 = OSViewUtils.isActivityFullyReady(p0);
        if (v0 != 0) {
            if (this.parentRelativeLayout == 0) {
                this.showInAppMessageView(p0);
                return;
            }
        }
        Handler v0 = new Handler();
        InAppMessageView$5 v1 = new InAppMessageView$5(this, p0);
        v0.postDelayed(v1, 200, v3);
    }

    private void dereferenceViews() {
        this.parentRelativeLayout = 0;
        this.draggableRelativeLayout = 0;
        this.webView = 0;
    }

    private void finishAfterDelay(com.onesignal.WebViewManager$OneSignalGenericCallback p0) {
        InAppMessageView$6 v0 = new InAppMessageView$6(this, p0);
        OSUtils.runOnMainThreadDelayed(v0, 600);
    }

    private int getDisplayYSize() {
        int v0 = OSViewUtils.getWindowHeight(this.currentActivity);
        return v0;
    }

    private void setMarginsFromContent(com.onesignal.OSInAppMessageContent p0) {
        boolean v0 = p0.getUseHeightMargin();
        if (v0 != 0) {
            int v0 = OSViewUtils.dpToPx(24);
        } else {
        }
        this.marginPxSizeTop = 0;
        boolean v0 = p0.getUseHeightMargin();
        if (v0 != 0) {
            int v0 = OSViewUtils.dpToPx(24);
        } else {
        }
        this.marginPxSizeBottom = 0;
        boolean v0 = p0.getUseWidthMargin();
        if (v0 != 0) {
            int v0 = OSViewUtils.dpToPx(24);
        } else {
        }
        this.marginPxSizeLeft = 0;
        boolean p0 = p0.getUseWidthMargin();
        if (p0 != 0) {
            int v2 = OSViewUtils.dpToPx(24);
        }
        this.marginPxSizeRight = v2;
    }

    private void setUpDraggableLayout(android.content.Context p0, android.widget.RelativeLayout$LayoutParams p1, com.onesignal.DraggableRelativeLayout$Params p2) {
        DraggableRelativeLayout v0 = new DraggableRelativeLayout(p0);
        this.draggableRelativeLayout = v0;
        if (p1 != 0) {
            v0.setLayoutParams(p1);
        }
        this.draggableRelativeLayout.setParams(p2);
        InAppMessageView$3 p2 = new InAppMessageView$3(this);
        this.draggableRelativeLayout.setListener(p2);
        ViewParent p1 = this.webView.getParent();
        if (p1 != 0) {
            ViewParent p1 = this.webView.getParent();
            ((ViewGroup) p1).removeAllViews();
        }
        CardView p0 = this.createCardView(p0);
        p0.setTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
        p0.addView(this.webView);
        this.draggableRelativeLayout.setPadding(this.marginPxSizeLeft, this.marginPxSizeTop, this.marginPxSizeRight, this.marginPxSizeBottom);
        this.draggableRelativeLayout.setClipChildren(0);
        this.draggableRelativeLayout.setClipToPadding(0);
        this.draggableRelativeLayout.addView(p0);
    }

    private void setUpParentRelativeLayout(android.content.Context p0) {
        RelativeLayout v0 = new RelativeLayout(p0);
        this.parentRelativeLayout = v0;
        ColorDrawable p0 = new ColorDrawable(0);
        v0.setBackgroundDrawable(p0);
        this.parentRelativeLayout.setClipChildren(0);
        this.parentRelativeLayout.setClipToPadding(0);
        this.parentRelativeLayout.addView(this.draggableRelativeLayout);
    }

    private void showDraggableView(com.onesignal.WebViewManager$Position p0, android.widget.RelativeLayout$LayoutParams p1, android.widget.RelativeLayout$LayoutParams p2, com.onesignal.DraggableRelativeLayout$Params p3) {
        new InAppMessageView$2().<init>(this, p1, p2, p3, p0);
        OSUtils.runOnMainUIThread(new InAppMessageView$2());
    }

    private void startDismissTimerIfNeeded() {
        if (Double.compare(this.displayDuration, 0) <= 0) {
            return;
        }
        if (this.scheduleDismissRunnable != 0) {
            return;
        }
        InAppMessageView$4 v0 = new InAppMessageView$4(this);
        this.scheduleDismissRunnable = v0;
        this.handler.postDelayed(v0, (((long) this.displayDuration) * 1000), v3);
    }

    void checkIfShouldDismiss() {
        if (this.shouldDismissWhenActive != 0) {
            this.shouldDismissWhenActive = 0;
            this.finishAfterDelay(0);
        }
    }

    void dismissAndAwaitNextMessage(com.onesignal.WebViewManager$OneSignalGenericCallback p0) {
        if (this.draggableRelativeLayout == 0) {
            Throwable v1 = new Throwable();
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "No host presenter to trigger dismiss animation, counting as dismissed already", v1);
            this.dereferenceViews();
            if (p0 != 0) {
                p0.onComplete();
            }
            return;
        }
        OneSignal$LOG_LEVEL.ERROR.dismiss();
        this.finishAfterDelay(p0);
    }

    com.onesignal.WebViewManager$Position getDisplayPosition() {
        return this.displayLocation;
    }

    boolean isDragging() {
        return this.isDragging;
    }

    void removeAllViews() {
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "InAppMessageView removing views");
        if (this.scheduleDismissRunnable != 0) {
            this.handler.removeCallbacks(this.scheduleDismissRunnable);
            this.scheduleDismissRunnable = 0;
        }
        if (this.draggableRelativeLayout != 0) {
            this.draggableRelativeLayout.removeAllViews();
        }
        if (this.popupWindow != 0) {
            this.popupWindow.dismiss();
        }
        this.dereferenceViews();
    }

    void setMessageController(com.onesignal.InAppMessageView$InAppMessageViewListener p0) {
        this.messageController = p0;
    }

    void setWebView(android.webkit.WebView p0) {
        this.webView = p0;
        p0.setBackgroundColor(0);
    }

    void showInAppMessageView(android.app.Activity p0) {
        this.currentActivity = p0;
        RelativeLayout$LayoutParams p0 = new RelativeLayout$LayoutParams(-1, this.pageHeight);
        p0.addRule(13);
        if (this.hasBackground != 0) {
            RelativeLayout$LayoutParams v0 = this.createParentRelativeLayoutParams();
        } else {
        }
        DraggableRelativeLayout$Params v2 = this.createDraggableLayoutParams(this.pageHeight, this.displayLocation, this.disableDragDismiss);
        this.showDraggableView(this.displayLocation, p0, 0, v2);
    }

    void showView(android.app.Activity p0) {
        this.delayShowUntilAvailable(p0);
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("InAppMessageView{currentActivity=");
        v0.append(this.currentActivity);
        v0.append(", pageWidth=");
        v0.append(this.pageWidth);
        v0.append(", pageHeight=");
        v0.append(this.pageHeight);
        v0.append(", displayDuration=");
        v0.append(this.displayDuration, v2);
        v0.append(", hasBackground=");
        v0.append(this.hasBackground);
        v0.append(", shouldDismissWhenActive=");
        v0.append(this.shouldDismissWhenActive);
        v0.append(", isDragging=");
        v0.append(this.isDragging);
        v0.append(", disableDragDismiss=");
        v0.append(this.disableDragDismiss);
        v0.append(", displayLocation=");
        v0.append(this.displayLocation);
        v0.append(", webView=");
        v0.append(this.webView);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    void updateHeight(int p0) {
        this.pageHeight = p0;
        InAppMessageView$1 v0 = new InAppMessageView$1(this, p0);
        OSUtils.runOnMainUIThread(v0);
    }

    // === Inner / Anonymous Class: InAppMessageView$1 ===
    // Source file: SourceFile
    class InAppMessageView$1 implements Runnable {
        final com.onesignal.InAppMessageView this$0;
        final int val$pageHeight;

        InAppMessageView$1(com.onesignal.InAppMessageView p0, int p1) {
            this.this$0 = p0;
            this.val$pageHeight = p1;
            super();
        }

        public void run() {
            WebView v0 = InAppMessageView.access$000(this.this$0);
            if (v0 == 0) {
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.WARN, "WebView height update skipped, new height will be used once it is displayed.");
                return;
            }
            WebView v0 = InAppMessageView.access$000(this.this$0);
            ViewGroup$LayoutParams v0 = v0.getLayoutParams();
            if (v0 == 0) {
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.WARN, "WebView height update skipped because of null layoutParams, new height will be used once it is displayed.");
                return;
            }
            OneSignal$LOG_LEVEL.WARN.height = this.val$pageHeight;
            WebView v1 = InAppMessageView.access$000(this.this$0);
            v1.setLayoutParams(OneSignal$LOG_LEVEL.WARN);
            DraggableRelativeLayout v0 = InAppMessageView.access$100(this.this$0);
            if (v0 != 0) {
                DraggableRelativeLayout v0 = InAppMessageView.access$100(this.this$0);
                WebViewManager$Position v3 = InAppMessageView.access$200(this.this$0);
                boolean v4 = InAppMessageView.access$300(this.this$0);
                DraggableRelativeLayout$Params v1 = InAppMessageView.access$400(this.this$0, this.val$pageHeight, v3, v4);
                v0.setParams(v1);
            }
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$2 ===
    // Source file: SourceFile
    class InAppMessageView$2 implements Runnable {
        final com.onesignal.InAppMessageView this$0;
        final com.onesignal.WebViewManager$Position val$displayLocation;
        final android.widget.RelativeLayout$LayoutParams val$draggableRelativeLayoutParams;
        final android.widget.RelativeLayout$LayoutParams val$relativeLayoutParams;
        final com.onesignal.DraggableRelativeLayout$Params val$webViewLayoutParams;

        InAppMessageView$2(com.onesignal.InAppMessageView p0, android.widget.RelativeLayout$LayoutParams p1, android.widget.RelativeLayout$LayoutParams p2, com.onesignal.DraggableRelativeLayout$Params p3, com.onesignal.WebViewManager$Position p4) {
            this.this$0 = p0;
            this.val$relativeLayoutParams = p1;
            this.val$draggableRelativeLayoutParams = p2;
            this.val$webViewLayoutParams = p3;
            this.val$displayLocation = p4;
            super();
        }

        public void run() {
            WebView v0 = InAppMessageView.access$000(this.this$0);
            if (v0 == 0) {
                return;
            }
            WebView v0 = InAppMessageView.access$000(this.this$0);
            v0.setLayoutParams(this.val$relativeLayoutParams);
            Activity v0 = InAppMessageView.access$500(this.this$0);
            Context v0 = v0.getApplicationContext();
            InAppMessageView.access$600(this.this$0, v0, this.val$draggableRelativeLayoutParams, this.val$webViewLayoutParams);
            InAppMessageView.access$700(this.this$0, v0);
            RelativeLayout v1 = InAppMessageView.access$800(this.this$0);
            InAppMessageView.access$900(this.this$0, v1);
            InAppMessageView$InAppMessageViewListener v0 = InAppMessageView.access$1000(this.this$0);
            if (v0 != 0) {
                DraggableRelativeLayout v2 = InAppMessageView.access$100(this.this$0);
                RelativeLayout v3 = InAppMessageView.access$800(this.this$0);
                InAppMessageView.access$1100(this.this$0, this.val$displayLocation, v2, v3);
            }
            InAppMessageView.access$1200(this.this$0);
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$3 ===
    // Source file: SourceFile
    class InAppMessageView$3 implements com.onesignal.DraggableRelativeLayout$DraggableListener {
        final com.onesignal.InAppMessageView this$0;

        InAppMessageView$3(com.onesignal.InAppMessageView p0) {
            this.this$0 = p0;
            super();
        }

        public void onDismiss() {
            InAppMessageView$InAppMessageViewListener v0 = InAppMessageView.access$1000(this.this$0);
            if (v0 != 0) {
                InAppMessageView$InAppMessageViewListener v0 = InAppMessageView.access$1000(this.this$0);
                v0.onMessageWillDismiss();
            }
            InAppMessageView.access$1300(this.this$0, 0);
        }

        public void onDragEnd() {
            InAppMessageView.access$1402(this.this$0, 0);
        }

        public void onDragStart() {
            InAppMessageView.access$1402(this.this$0, 1);
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$4 ===
    // Source file: SourceFile
    class InAppMessageView$4 implements Runnable {
        final com.onesignal.InAppMessageView this$0;

        InAppMessageView$4(com.onesignal.InAppMessageView p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            InAppMessageView$InAppMessageViewListener v0 = InAppMessageView.access$1000(this.this$0);
            if (v0 != 0) {
                InAppMessageView$InAppMessageViewListener v0 = InAppMessageView.access$1000(this.this$0);
                v0.onMessageWillDismiss();
            }
            Activity v0 = InAppMessageView.access$500(this.this$0);
            if (v0 != 0) {
                this.this$0.dismissAndAwaitNextMessage(0);
                InAppMessageView.access$1502(this.this$0, 0);
            } else {
                InAppMessageView.access$1602(this.this$0, 1);
            }
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$5 ===
    // Source file: SourceFile
    class InAppMessageView$5 implements Runnable {
        final com.onesignal.InAppMessageView this$0;
        final android.app.Activity val$currentActivity;

        InAppMessageView$5(com.onesignal.InAppMessageView p0, android.app.Activity p1) {
            this.this$0 = p0;
            this.val$currentActivity = p1;
            super();
        }

        public void run() {
            InAppMessageView.access$1700(this.this$0, this.val$currentActivity);
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$6 ===
    // Source file: SourceFile
    class InAppMessageView$6 implements Runnable {
        final com.onesignal.InAppMessageView this$0;
        final com.onesignal.WebViewManager$OneSignalGenericCallback val$callback;

        InAppMessageView$6(com.onesignal.InAppMessageView p0, com.onesignal.WebViewManager$OneSignalGenericCallback p1) {
            this.this$0 = p0;
            this.val$callback = p1;
            super();
        }

        public void run() {
            boolean v0 = InAppMessageView.access$1800(this.this$0);
            if (v0 != 0) {
                RelativeLayout v0 = InAppMessageView.access$800(this.this$0);
                if (v0 != 0) {
                    RelativeLayout v1 = InAppMessageView.access$800(this.this$0);
                    InAppMessageView.access$1900(this.this$0, v1, this.val$callback);
                } else {
                    InAppMessageView.access$2000(this.this$0);
                    if (this.val$callback != 0) {
                        this.val$callback.onComplete();
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$7 ===
    // Source file: SourceFile
    class InAppMessageView$7 implements android.view.animation.Animation$AnimationListener {
        final com.onesignal.InAppMessageView this$0;
        final androidx.cardview.widget.CardView val$messageViewCardView;

        InAppMessageView$7(com.onesignal.InAppMessageView p0, androidx.cardview.widget.CardView p1) {
            this.this$0 = p0;
            this.val$messageViewCardView = p1;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            if (Build$VERSION.SDK_INT == 23) {
                int v0 = OSViewUtils.dpToPx(5);
                this.val$messageViewCardView.setCardElevation(((float) v0));
            }
            InAppMessageView$InAppMessageViewListener p0 = InAppMessageView.access$1000(this.this$0);
            if (p0 != 0) {
                InAppMessageView$InAppMessageViewListener p0 = InAppMessageView.access$1000(this.this$0);
                p0.onMessageWasShown();
            }
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$8 ===
    // Source file: SourceFile
    class InAppMessageView$8 extends android.animation.AnimatorListenerAdapter {
        final com.onesignal.InAppMessageView this$0;
        final com.onesignal.WebViewManager$OneSignalGenericCallback val$callback;

        InAppMessageView$8(com.onesignal.InAppMessageView p0, com.onesignal.WebViewManager$OneSignalGenericCallback p1) {
            this.this$0 = p0;
            this.val$callback = p1;
            super();
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            InAppMessageView.access$2000(this.this$0);
            if (this.val$callback != 0) {
                this.val$callback.onComplete();
            }
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$9 ===
    // Source file: SourceFile
    class InAppMessageView$9 {
        static final int[] $SwitchMap$com$onesignal$WebViewManager$Position;

        static {
            WebViewManager$Position[] v0 = WebViewManager$Position.values();
            InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position = new int[][v0.length];
            try {
                int v1 = WebViewManager$Position.TOP_BANNER.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = WebViewManager$Position.BOTTOM_BANNER.ordinal();
                    InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = WebViewManager$Position.CENTER_MODAL.ordinal();
                        InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = WebViewManager$Position.FULL_SCREEN.ordinal();
                            InAppMessageView$9.$SwitchMap$com$onesignal$WebViewManager$Position[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: InAppMessageView$InAppMessageViewListener ===
    // Source file: SourceFile
    abstract interface InAppMessageView$InAppMessageViewListener {
        public abstract void onMessageWasDismissed();

        public abstract void onMessageWasShown();

        public abstract void onMessageWillDismiss();

    }
}
