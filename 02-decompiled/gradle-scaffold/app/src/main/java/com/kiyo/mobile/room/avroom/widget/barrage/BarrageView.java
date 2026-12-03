package com.kiyo.mobile.room.avroom.widget.barrage;

import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.barrage.BallisticInfo;
import com.tongdaxing.xchat_core.bean.barrage.BarrageInfo;
import h9.h;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import s6.a;

// Source file: SourceFile
public class BarrageView extends android.widget.FrameLayout {
    private static final int[] f;
    private final com.tongdaxing.xchat_core.bean.barrage.BallisticInfo[] a;
    private java.util.Queue b;
    private android.content.Context c;
    private com.kiyo.mobile.room.avroom.widget.barrage.BarrageView$b d;
    private long e;

    static {
        BarrageView.f = new int[][2];
    }

    public BarrageView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
        this.a = new BallisticInfo[][2];
        this.e = 0;
        this.f(p0);
    }

    public static void a(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0, int p1, int p2) {
        p0.g(p1, p2);
    }

    static java.util.Queue b(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0) {
        return p0.b;
    }

    static com.tongdaxing.xchat_core.bean.barrage.BallisticInfo[] c(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0) {
        return p0.a;
    }

    static void d(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0, int p1, com.tongdaxing.xchat_core.bean.barrage.BarrageInfo p2) {
        p0.h(p1, p2);
    }

    private void f(android.content.Context p0) {
        this.c = p0;
        Resources v0 = this.getResources();
        int v0 = v0.getDimensionPixelOffset(R.dimen.barrage_top_margin_176);
        BarrageView.f[0] = v0;
        Resources v0 = this.getResources();
        int v0 = v0.getDimensionPixelOffset(R.dimen.barrage_top_margin_261);
        BarrageView.f[1] = v0;
        if (0 < 2) {
            BallisticInfo v0 = new BallisticInfo();
            v0.setState(0);
            long v2 = System.currentTimeMillis();
            v0.setTime(v2, v3);
            v0.setTopMargin(BarrageView.f[0]);
            this.a[0] = v0;
            // loop back -> :goto_21
        }
        LinkedList p0 = new LinkedList();
        this.b = p0;
        BarrageView$b p0 = new BarrageView$b(this, 0);
        this.d = p0;
    }

    private void g(int p0, int p1) {
        synchronized (this.a) {
            try {
                this.a[p0].setState(0);
            }
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("postDelayed: ");
        v1.append(p1);
        String p1 = v1.toString();
        LogUtil.d("BarrageView", p1);
        Message p1 = new Message();
        p1.what = 1;
        p1.arg1 = p0;
        this.d.sendMessage(p1);
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    private void h(int p0, com.tongdaxing.xchat_core.bean.barrage.BarrageInfo p1) {
        FrameLayout$LayoutParams v0 = new FrameLayout$LayoutParams(-2, -2);
        synchronized (this.a) {
            try {
                int v2 = this.a[p0].getTopMargin();
                v0.topMargin = v2;
            }
        }
        LayoutInflater v1 = LayoutInflater.from(this.c);
        View v1 = v1.inflate(R.layout.view_item_barrage, 0);
        ((FrameLayout) v1).setLayoutParams(v0);
        View v0 = ((FrameLayout) v1).findViewById(R.id.view_name_tv);
        String v2 = p1.getName();
        Rect v3 = new Rect();
        TextPaint v4 = ((TextView) v0).getPaint();
        int v5 = v2.length();
        v4.getTextBounds(v2, 0, v5, v3);
        int v3 = v3.width();
        Resources v4 = this.getResources();
        int v4 = v4.getDimensionPixelOffset(R.dimen.barrage_offset_nick);
        ((TextView) v0).setText(v2);
        View v0 = ((FrameLayout) v1).findViewById(R.id.view_circle_avatar);
        String v2 = p1.getAvatar();
        h.f(((ImageView) v0), v2, 1);
        View v0 = ((FrameLayout) v1).findViewById(R.id.view_message);
        String v2 = p1.getMessage();
        Rect v4 = new Rect();
        TextPaint v5 = ((TextView) v0).getPaint();
        int v7 = v2.length();
        v5.getTextBounds(v2, 0, v7, v4);
        int v2 = v4.width();
        Resources v4 = this.getResources();
        int v4 = v4.getDimensionPixelOffset(R.dimen.barrage_offset);
        String p1 = p1.getMessage();
        ((TextView) v0).setText(p1);
        if ((v3 + v4) > (v2 + v4)) {
        } else {
        }
        int p1 = DisplayUtils.getScreenWidth(this.c);
        int v0 = Math.round((((float) (v2 + v4)) / (((float) p1) / 1163575296)));
        StringBuilder v4 = new StringBuilder();
        v4.append("offsetTime: ");
        v4.append(v0);
        String v4 = v4.toString();
        LogUtil.d("BarrageView", v4);
        if (Double.compare(this.e, 0) == 0) {
            TranslateAnimation v2 = new TranslateAnimation(((float) p1), ((float) (-(v2 + v4))), 0, 0);
            v2.setDuration((((long) v0) + 3500), 0);
            LinearInterpolator p1 = new LinearInterpolator();
            v2.setInterpolator(p1);
            BarrageView$a p1 = new BarrageView$a(this, v0, ((FrameLayout) v1));
            v2.setAnimationListener(p1);
            ((FrameLayout) v1).startAnimation(v2);
            this.addView(((FrameLayout) v1));
        }
        a v1 = new a(this, p0, v0);
        this.d.postDelayed(v1, ((long) (v0 + 200)), 3500);
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    public void e(com.tongdaxing.xchat_core.bean.barrage.BarrageInfo p0) {
        synchronized (this.a) {
            try {
                this.b.add(p0);
                if (0 < 2) {
                    boolean v1 = this.a[0].isState();
                    if (v1 == 0) {
                        Message v1 = new Message();
                        v1.what = 1;
                        v1.arg1 = 0;
                        this.d.sendMessage(v1);
                    } else {
                        // loop back -> :goto_9
                    }
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected void onDetachedFromWindow() {
        if (this.b != 0) {
            this.b.clear();
            this.b = 0;
        }
        if (this.d != 0) {
            this.d.removeCallbacksAndMessages(0);
            this.d = 0;
        }
        this.onDetachedFromWindow();
    }

    public void onWindowFocusChanged(boolean p0) {
        this.onWindowFocusChanged(p0);
    }

    public void setLiveState(long p0) {
        this.e = p0;
    }

    // === Inner / Anonymous Class: BarrageView$a ===
    // Source file: SourceFile
    class BarrageView$a implements android.view.animation.Animation$AnimationListener {
        final int a;
        final android.widget.FrameLayout b;
        final com.kiyo.mobile.room.avroom.widget.barrage.BarrageView c;

        BarrageView$a(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0, int p1, android.widget.FrameLayout p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            this.c.removeView(this.b);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            StringBuilder p0 = new StringBuilder();
            p0.append("onAnimationStart");
            p0.append(this.a);
            String p0 = p0.toString();
            LogUtil.d("BarrageView", p0);
        }

    }

    // === Inner / Anonymous Class: BarrageView$b ===
    // Source file: SourceFile
    class BarrageView$b extends android.os.Handler {
        private final java.lang.ref.WeakReference a;

        private BarrageView$b(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0) {
            Looper v0 = Looper.getMainLooper();
            super(v0);
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        BarrageView$b(com.kiyo.mobile.room.avroom.widget.barrage.BarrageView p0, s6.b p1) {
            super(p0);
        }

        public void handleMessage(android.os.Message p0) {
            this.handleMessage(p0);
            if (p0.what == 1) {
                Object v0 = this.a.get();
                if (((BarrageView) v0) != 0) {
                    Queue v2 = BarrageView.b(((BarrageView) v0));
                    if (v2 != 0) {
                        BallisticInfo[] v2 = BarrageView.c(((BarrageView) v0));
                        if (v2 != 0) {
                            Queue v2 = BarrageView.b(((BarrageView) v0));
                            Object v2 = v2.poll();
                            if (((BarrageInfo) v2) != 0) {
                                BallisticInfo[] v3 = BarrageView.c(((BarrageView) v0));
                                boolean v3 = v3[p0.arg1].isState();
                                if (v3 == 0) {
                                    BallisticInfo[] v3 = BarrageView.c(((BarrageView) v0));
                                    v3[p0.arg1].setState(1);
                                    BarrageView.d(((BarrageView) v0), p0.arg1, ((BarrageInfo) v2));
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}
