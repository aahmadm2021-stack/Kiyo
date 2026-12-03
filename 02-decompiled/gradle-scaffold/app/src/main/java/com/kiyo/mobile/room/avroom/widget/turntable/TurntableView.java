package com.kiyo.mobile.room.avroom.widget.turntable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableUserInfo;
import h9.h;
import java.util.List;
import m2.c;
import m9.a;

// Source file: SourceFile
public class TurntableView extends android.view.View implements Runnable {
    private Thread a;
    private boolean b;
    private String[] c;
    private int[] d;
    private android.graphics.Bitmap[] e;
    private android.graphics.Bitmap f;
    private int g;
    private android.graphics.RectF h;
    private int i;
    private int j;
    private android.graphics.Paint k;
    private android.graphics.Paint l;
    private double m;
    private volatile float n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private android.graphics.Canvas s;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails t;
    private com.kiyo.mobile.room.avroom.widget.turntable.TurntableView$c u;
    private com.kiyo.mobile.room.avroom.widget.turntable.TurntableView$a v;
    private final android.graphics.Bitmap w;
    private final android.graphics.Bitmap x;
    private final float y;
    private android.graphics.Paint z;

    public TurntableView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
        String[] p0 = new String[]{"单反相机", "IPAD", "恭喜发财", "IPHONE", "妹子一只", "恭喜发财"};
        this.c = p0;
        int p1 = Color.parseColor("#9B1BFE");
        new int[][10][0] = p1;
        int p1 = Color.parseColor("#FF1979");
        new int[][10][1] = p1;
        int p1 = Color.parseColor("#FFEC3C");
        new int[][10][2] = p1;
        int p1 = Color.parseColor("#365AFF");
        new int[][10][3] = p1;
        int p1 = Color.parseColor("#FF4A33");
        new int[][10][4] = p1;
        int p1 = Color.parseColor("#FE7100");
        new int[][10][5] = p1;
        int p1 = Color.parseColor("#FEA200");
        new int[][10][6] = p1;
        int p1 = Color.parseColor("#6DF11D");
        new int[][10][7] = p1;
        int p1 = Color.parseColor("#02EAEE");
        new int[][10][8] = p1;
        int p1 = Color.parseColor("#02B6FD");
        new int[][10][9] = p1;
        this.d = new int[][10];
        this.g = 0;
        RectF p0 = new RectF();
        this.h = p0;
        this.n = 1132920832;
        this.r = 0;
        Resources p0 = this.getResources();
        Bitmap p0 = BitmapFactory.decodeResource(p0, R.mipmap.ic_game_turntable_pic_00);
        this.w = p0;
        Resources p0 = this.getResources();
        Bitmap p0 = BitmapFactory.decodeResource(p0, R.mipmap.ic_game_turntable_pic_01);
        this.x = p0;
        Resources p0 = this.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        float p0 = TypedValue.applyDimension(2, 1101004800, p0);
        this.y = p0;
        Paint p1 = new Paint(1);
        this.z = p1;
        this.setFocusable(1);
        this.setFocusableInTouchMode(1);
        this.setKeepScreenOn(1);
        Paint p1 = new Paint();
        this.k = p1;
        p1.setAntiAlias(1);
        this.k.setDither(1);
        Paint p1 = new Paint();
        this.l = p1;
        p1.setColor(-1);
        this.l.setTextSize(p0);
        this.e = new Bitmap[][this.g];
        if (0 < this.g) {
            Context p0 = this.getContext();
            List p1 = this.t.getParticipate();
            Object p1 = p1.get(0);
            String p1 = ((TurntableUserInfo) p1).getAvatar();
            TurntableView$b v1 = new TurntableView$b(this, 0);
            h.q(p0, p1, v1);
            // loop back -> :goto_e5
        }
        Resources p0 = this.getResources();
        Bitmap p0 = BitmapFactory.decodeResource(p0, R.drawable.nim_avatar_default);
        this.f = p0;
    }

    static android.graphics.Bitmap[] a(com.kiyo.mobile.room.avroom.widget.turntable.TurntableView p0) {
        return p0.e;
    }

    private void b() {
        if (this.r == 40) {
            this.r = 0;
        }
        if (this.r < 20) {
            int v5 = this.getMeasuredWidth();
            int v6 = this.getMeasuredWidth();
            Rect v3 = new Rect(0, 0, v5, v6);
            this.s.drawBitmap(this.w, 0, v3, 0);
        } else {
            if (this.s < this.w) {
                int v5 = this.getMeasuredWidth();
                int v6 = this.getMeasuredWidth();
                Rect v3 = new Rect(0, 0, v5, v6);
                this.s.drawBitmap(this.x, 0, v3, 0);
            }
        }
        this.r = (this.r + 1);
    }

    private void c(float p0, int p1) {
        double v9 = Math.cos(((double) ((float) (((double) (((float) ((360 / this.g) / 2)) + p0)) * 0x3f91df46a2529d39L))), v8);
        double v7 = Math.sin(((double) ((float) (((double) (((float) ((360 / this.g) / 2)) + p0)) * 0x3f91df46a2529d39L))), v8);
        Rect v2 = new Rect((((int) (((double) this.p) + (((double) (this.i / 3)) * v9))) - ((this.i / 6) / 2)), (((int) (((double) this.p) + (((double) (this.i / 3)) * v7))) - ((this.i / 6) / 2)), (((int) (((double) this.p) + (((double) (this.i / 3)) * v9))) + ((this.i / 6) / 2)), (((int) (((double) this.p) + (((double) (this.i / 3)) * v7))) + ((this.i / 6) / 2)));
        PaintFlagsDrawFilter v0 = new PaintFlagsDrawFilter(0, 3);
        this.s.setDrawFilter(v0);
        if (this.e[p1] != 0) {
            this.s.drawBitmap(this.e[p1], 0, v2, this.z);
        } else {
            this.s.drawBitmap(this.f, 0, v2, this.z);
        }
    }

    private void f(android.graphics.Canvas p0) {
        if (p0 != 0) {
            try {
                RectF v0 = new RectF(((float) this.q), ((float) this.q), ((float) (this.i + this.q)), ((float) (this.i + this.q)));
                this.h = v0;
                if (this.g == 0) {
                    this.k.setColor(-65550);
                    p0.drawArc(this.h, 0, 1135869952, 1, this.k);
                } else {
                    if (0 < this.g) {
                        if (0 < this.d.length) {
                            this.k.setColor(this.d[0]);
                        } else {
                            this.k.setColor(this.d[0][(0 % this.d[0].length)]);
                        }
                        p0.drawArc(this.h, this.n, (1135869952 / ((float) this.g)), 1, this.k);
                        this.c(this.n, 0);
                        // loop back -> :goto_37
                    }
                }
                this.b();
                this.n = ((float) (((double) this.n) + this.m));
                if (this.o != 0) {
                    this.m = (this.m - 1073741824);
                    if (Double.compare((this.m - 1073741824), 1072693248) <= 0) {
                        if (this.u != 0) {
                            this.u.C3();
                        }
                    }
                }
                if (Double.compare(this.m, 1072693248) <= 0) {
                    this.m = 0;
                    this.o = 0;
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void d() {
        this.n = 1132920832;
        this.o = 1;
    }

    public void e(int p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("luckyStart ");
        v1.append(p0);
        v1.append(" 偏移");
        v1.append((1135869952 - (((float) (p0 + 1)) * ((float) (360 / this.g)))));
        double v4 = Math.sqrt(((double) ((((1135869952 - (((float) (p0 + 1)) * ((float) (360 / this.g)))) + 1144258560) * 1098907648) + 1082130432)), v5);
        if ((((int) (((float) (v4 - 1073741824)) / 1073741824)) % 2) != 0) {
        }
        double v0 = Math.sqrt(((double) ((((((float) (360 / this.g)) + (1135869952 - (((float) (p0 + 1)) * ((float) (360 / this.g))))) + 1144258560) * 1098907648) + 1082130432)), 1098907648);
        if ((((int) (((float) (v0 - 1073741824)) / 1073741824)) % 2) != 0) {
        }
        double v0 = Math.random();
        if (Double.compare(v0, 0x3fc999999999999aL) < 0) {
        }
        if (Double.compare(0x3fc999999999999aL, 0x3fe999999999999aL) > 0) {
        }
        this.m = ((double) ((float) (((double) ((((float) (v4 - 1073741824)) / 1073741824) + 1065353216)) + (0x3fe999999999999aL * ((double) (((((float) (v0 - 1073741824)) / 1073741824) - 1065353216) - ((((float) (v4 - 1073741824)) / 1073741824) + 1065353216)))))));
        StringBuilder v0 = new StringBuilder();
        v0.append("变量 v1 = ");
        v0.append(((((float) (v4 - 1073741824)) / 1073741824) + 1065353216));
        v0.append(" v2 = ");
        v0.append(((((float) (v0 - 1073741824)) / 1073741824) - 1065353216));
        this.d();
    }

    public void g() {
        this.m = 1078198272;
        this.o = 0;
    }

    protected void onAttachedToWindow() {
        this.onAttachedToWindow();
        TurntableView$a v0 = new TurntableView$a(this);
        this.v = v0;
        this.b = 1;
        Thread v0 = new Thread(this);
        this.a = v0;
        v0.start();
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        this.b = 0;
        if (this.v != 0) {
            this.v.removeCallbacks(0);
            this.v = 0;
        }
    }

    protected void onDraw(android.graphics.Canvas p0) {
        this.onDraw(p0);
        this.s = p0;
        this.f(p0);
    }

    protected void onMeasure(int p0, int p1) {
        this.onMeasure(p0, p1);
        int p0 = this.getMeasuredWidth();
        int p1 = this.getMeasuredHeight();
        int p0 = Math.min(p0, p1);
        Context p1 = this.getContext();
        int p1 = DisplayUtils.dip2px(p1, 1110704128);
        this.q = p1;
        Context p1 = this.getContext();
        int p1 = DisplayUtils.dip2px(p1, 1073741824);
        this.j = p1;
        this.i = (p0 - (this.q * 2));
        this.p = (p0 / 2);
        this.setMeasuredDimension(p0, p0);
    }

    public void run() {
        if (this.b != 0) {
            if (this.v != 0) {
                this.v.sendEmptyMessage(1);
            }
            try {
                Thread.sleep(20, 1);
            }
            // loop back -> :goto_0
            catch (InterruptedException e) {
                e.printStackTrace();
                // loop back -> :goto_0
            }
        }
    }

    public void setDetails(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        this.t = p0;
        this.n = 1132920832;
        List v0 = p0.getParticipate();
        boolean v0 = a.a(v0);
        if (v0 == 0) {
            List v0 = p0.getParticipate();
            int v0 = v0.size();
            this.g = v0;
            this.e = new Bitmap[][v0];
            if (0 < this.g) {
                Context v0 = this.getContext();
                List v2 = p0.getParticipate();
                Object v2 = v2.get(0);
                String v2 = ((TurntableUserInfo) v2).getAvatar();
                TurntableView$b v3 = new TurntableView$b(this, 0);
                h.q(v0, v2, v3);
                // loop back -> :goto_1f
                this.g = (0 + 1);
            }
        }
    }

    public void setTurntableViewListener(com.kiyo.mobile.room.avroom.widget.turntable.TurntableView$c p0) {
        this.u = p0;
    }

    // === Inner / Anonymous Class: TurntableView$a ===
    // Source file: SourceFile
    public class TurntableView$a extends android.os.Handler {
        final com.kiyo.mobile.room.avroom.widget.turntable.TurntableView a;

        public TurntableView$a(com.kiyo.mobile.room.avroom.widget.turntable.TurntableView p0) {
            this.a = p0;
            super();
        }

        public void handleMessage(android.os.Message p0) {
            this.handleMessage(p0);
            this.a.invalidate();
        }

    }

    // === Inner / Anonymous Class: TurntableView$b ===
    // Source file: SourceFile
    class TurntableView$b extends m2.c {
        private final int d;
        final com.kiyo.mobile.room.avroom.widget.turntable.TurntableView e;

        public TurntableView$b(com.kiyo.mobile.room.avroom.widget.turntable.TurntableView p0, int p1) {
            this.e = p0;
            super();
            this.d = p1;
        }

        public void b(android.graphics.Bitmap p0, n2.d p1) {
            Bitmap[] v0 = TurntableView.a(this.e);
            if (this.d < v0.length) {
                Bitmap[] p1 = TurntableView.a(this.e);
                p1[this.d] = p0;
            }
        }

        public void g(Object p0, n2.d p1) {
            this.b(((Bitmap) p0), p1);
        }

        public void j(android.graphics.drawable.Drawable p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: TurntableView$c ===
    // Source file: SourceFile
    public abstract interface TurntableView$c {
        public abstract void C3();

    }
}
