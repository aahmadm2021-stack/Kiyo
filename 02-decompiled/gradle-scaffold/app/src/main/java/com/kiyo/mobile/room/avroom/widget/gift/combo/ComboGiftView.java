package com.kiyo.mobile.room.avroom.widget.gift.combo;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import c9.a;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.pools.SimplePool;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
public final class ComboGiftView extends android.widget.LinearLayout {
    public static final com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView$b f;
    private int a;
    private int b;
    private final kotlin.f c;
    private com.kiyo.mobile.room.avroom.widget.gift.combo.c d;
    private com.kiyo.mobile.room.avroom.widget.gift.combo.d e;

    static {
        ComboGiftView$b v0 = new ComboGiftView$b(0);
        ComboGiftView.f = v0;
    }

    public ComboGiftView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public ComboGiftView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.a = 3;
        this.b = 2000;
        f v1 = g.a(LazyThreadSafetyMode.NONE, ComboGiftView$gifts$2.INSTANCE);
        this.c = v1;
        this.setOrientation(1);
        this.setGravity(17);
        TypedArray p0 = p0.obtainStyledAttributes(p1, a.Q);
        t.e(p0, "obtainStyledAttributes(...)");
        int p1 = p0.getInt(1, 3);
        this.a = p1;
        int p1 = p0.getInt(0, 2000);
        this.b = p1;
        p0.recycle();
        ComboGiftView$a p0 = new ComboGiftView$a(this);
        this.setOnHierarchyChangeListener(p0);
    }

    public ComboGiftView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final void a(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView p0) {
        p0.g();
    }

    public static final com.kiyo.mobile.room.avroom.widget.gift.combo.c b(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView p0) {
        c p0 = p0.getComboInfoTrackPools();
        return p0;
    }

    public static final com.kiyo.mobile.room.avroom.widget.gift.combo.d c(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView p0) {
        d p0 = p0.getComboTrackPools();
        return p0;
    }

    private final void d(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        long v0 = p0.getUid();
        int v2 = p0.getGiftInfoId();
        long v3 = p0.getComboId();
        StringBuilder v5 = new StringBuilder();
        v5.append(v0, v1);
        v5.append("-");
        v5.append(v2);
        v5.append("-");
        v5.append(v3, v4);
        String v0 = v5.toString();
        GiftInfo v1 = p0.getGiftInfo();
        ComboGiftItemView v2 = this.h(v0);
        if (v2 != 0) {
            ComboGiftVoInfo v3 = v2.getComboGiftVoInfo();
            if (v3 != 0) {
                int v4 = p0.getGiftNum();
                v3.setCurrentNum(v4);
                long v4 = p0.getComboCount();
                v3.setComboCount(v4, v5);
                long v4 = p0.getComboFrequencyCount();
                v3.setComboFrequencyCount(v4, v5);
                String v4 = p0.getHeadwearVggUrl();
                v3.setHeadwearVggUrl(v4);
                String v4 = p0.getHeadwearUrl();
                v3.setHeadwearUrl(v4);
                String v4 = p0.getAvatar();
                v3.setAvatar(v4);
                String v4 = p0.getNick();
                v3.setNick(v4);
                Context v5 = v2.getContext();
                String v5 = v5.getString(R.string.multi_room_gift_tips);
                t.e(v5, "getString(...)");
                String v9 = p0.buildTargetNick();
                new Object[][1][0] = v9;
                Object[] v6 = Arrays.copyOf(new Object[][1], 1);
                String v4 = String.format(Locale.US, v5, v6);
                t.e(v4, "format(locale, format, *args)");
                Spanned v4 = Html.fromHtml(v4);
                String v4 = v4.toString();
                v3.setContent(v4);
                int v4 = v1.getGiftId();
                v3.setGiftId(((long) v4), "format(locale, format, *args)");
                String v1 = v1.getGiftUrl();
                v3.setGiftUrl(v1);
                v3.setComboId(v0);
                long v0 = p0.getGiftSendTime();
                v3.setGiftSendTime(v0, v1);
                int v0 = p0.getIgnoreComboCount();
                v3.setIgnoreComboCount(v0);
                boolean p0 = p0.isApiRequest();
                v3.setApiRequest(p0);
            } else {
                ComboGiftVoInfo v3 = this.e(p0, v0);
            }
            v2.x(v3);
        } else {
            int v1 = this.getChildCount();
            if (v1 < this.a) {
                ComboGiftVoInfo p0 = this.e(p0, v0);
                d v0 = this.getComboTrackPools();
                ComboGiftItemView v0 = v0.a();
                if (v0 == 0) {
                    Context v2 = this.getContext();
                    t.e(v2, "getContext(...)");
                    new ComboGiftItemView().<init>(v2, 0, 0, 6, 0);
                } else {
                    new ComboGiftItemView().w();
                }
                this.addView(new ComboGiftItemView());
                new ComboGiftItemView().x(p0);
            } else {
                LinkedList v0 = this.getGifts();
                v0.addLast(p0);
                ComboGiftView$c p0 = new ComboGiftView$c(this);
                this.postDelayed(p0, 200, new ComboGiftItemView());
            }
        }
    }

    private final com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo e(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0, String p1) {
        GiftInfo v0 = p0.getGiftInfo();
        c v1 = this.getComboInfoTrackPools();
        Object v1 = v1.acquire();
        if (((ComboGiftVoInfo) v1) == 0) {
            ComboGiftVoInfo v1 = new ComboGiftVoInfo();
        }
        int v2 = p0.getGiftNum();
        v1.setCurrentNum(v2);
        long v2 = p0.getComboCount();
        v1.setComboCount(v2, v3);
        long v2 = p0.getComboFrequencyCount();
        v1.setComboFrequencyCount(v2, v3);
        String v2 = p0.getHeadwearUrl();
        v1.setHeadwearUrl(v2);
        String v2 = p0.getHeadwearVggUrl();
        v1.setHeadwearVggUrl(v2);
        String v2 = p0.getAvatar();
        v1.setAvatar(v2);
        String v2 = p0.getNick();
        v1.setNick(v2);
        Context v3 = this.getContext();
        String v3 = v3.getString(R.string.multi_room_gift_tips);
        t.e(v3, "getString(...)");
        String p0 = p0.buildTargetNick();
        new Object[][1][0] = p0;
        Object[] p0 = Arrays.copyOf(new Object[][1], 1);
        String p0 = String.format(Locale.US, v3, p0);
        t.e(p0, "format(locale, format, *args)");
        Spanned p0 = Html.fromHtml(p0);
        String p0 = p0.toString();
        v1.setContent(p0);
        int p0 = v0.getGiftId();
        v1.setGiftId(((long) p0), v3);
        String p0 = v0.getGiftUrl();
        v1.setGiftUrl(p0);
        v1.setComboId(p1);
        return v1;
    }

    private final void g() {
        LinkedList v0 = this.getGifts();
        if (v0 != 0) {
            boolean v0 = v0.isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            LinkedList v0 = this.getGifts();
            Object v0 = v0.remove(0);
            t.e(v0, "removeAt(...)");
            this.d(((GiftReceiveInfo) v0));
        }
    }

    private final com.kiyo.mobile.room.avroom.widget.gift.combo.c getComboInfoTrackPools() {
        if (this.d != 0) {
            if (this.d == 0) {
                t.x("_comboInfoTrackPools");
            }
            return 0;
        }
        c v0 = new c();
        this.d = v0;
        return v0;
    }

    private final com.kiyo.mobile.room.avroom.widget.gift.combo.d getComboTrackPools() {
        if (this.e != 0) {
            if (this.e == 0) {
                t.x("_comboTrackPools");
            }
            return 0;
        }
        d v0 = new d();
        this.e = v0;
        return v0;
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/gift/GiftReceiveInfo;>;
    private final java.util.LinkedList getGifts() {
        Object v0 = this.c.getValue();
        return ((LinkedList) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView h(String p0) {
        int v0 = this.getChildCount();
        if (0 < v0) {
            View v3 = this.getChildAt(0);
            if ((v3 instanceof ComboGiftItemView) != 0) {
                ComboGiftVoInfo v4 = ((ComboGiftItemView) v3).getComboGiftVoInfo();
                if (v4 != 0) {
                    String v2 = v4.getComboId();
                }
                boolean v2 = t.a(v2, p0);
                if (v2 != 0) {
                    ComboGiftVoInfo$GiftAnim v2 = v4.getGiftAnim();
                    if (v2 == ComboGiftVoInfo$GiftAnim.LOADING) {
                        return ((ComboGiftItemView) v3);
                    }
                }
            }
            // loop back -> :goto_5
        }
        return v2;
    }

    public final void f() {
        this.setOnHierarchyChangeListener(0);
        if (this.d != 0) {
            if (this.d == 0) {
                t.x("_comboInfoTrackPools");
            }
            0.clear();
        }
        if (this.e != 0) {
            if (this.e == 0) {
                t.x("_comboTrackPools");
            } else {
            }
            "_comboTrackPools".clear();
        }
        this.removeAllViews();
        LinkedList v0 = this.getGifts();
        v0.clear();
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        this.f();
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/gift/IGiftCoreClient;")
    public final void onReceiveGiftMsg(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        if (p0 != 0) {
            GiftInfo v0 = p0.getGiftInfo();
        } else {
        }
        if (0 == 0) {
            return;
        }
        boolean v0 = AudienceConfigManager.interceptGiftEffect(p0);
        if (v0 != 0) {
            return;
        }
        this.d(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/gift/IGiftCoreClient;")
    public final void onReceiveMultiGiftMsg(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        if (p0 != 0) {
            GiftInfo v0 = p0.getGiftInfo();
        } else {
        }
        if (0 == 0) {
            return;
        }
        boolean v0 = AudienceConfigManager.interceptGiftEffect(p0);
        if (v0 != 0) {
            return;
        }
        boolean v0 = p0.showGiftEffect();
        if (v0 == 0) {
            return;
        }
        this.d(p0);
    }

    // === Inner / Anonymous Class: ComboGiftView$a ===
    // Source file: SourceFile
    public final class ComboGiftView$a implements android.view.ViewGroup$OnHierarchyChangeListener {
        final com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView a;

        ComboGiftView$a(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView p0) {
            this.a = p0;
            super();
        }

        public void onChildViewAdded(android.view.View p0, android.view.View p1) {
            return;
        }

        public void onChildViewRemoved(android.view.View p0, android.view.View p1) {
            if ((p1 instanceof ComboGiftItemView) != 0) {
            } else {
            }
            if (0 != 0) {
                try {
                    c v0 = ComboGiftView.b(this.a);
                    ComboGiftVoInfo v1 = 0.getComboGiftVoInfo();
                    v0.release(v1);
                }
                catch (Exception e) {
                    try {
                        d p0 = ComboGiftView.c(this.a);
                        p0.b(0);
                    }
                    catch (Exception e) {
                        0.q();
                        ComboGiftView.a(this.a);
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: ComboGiftView$b ===
    // Source file: SourceFile
    public final class ComboGiftView$b {
        private ComboGiftView$b() {
            super();
        }

        public ComboGiftView$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: ComboGiftView$c ===
    // Source file: SourceFile
    public final class ComboGiftView$c implements Runnable {
        final com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView a;

        public ComboGiftView$c(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftView p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            ComboGiftView.a(this.a);
        }

    }
}
