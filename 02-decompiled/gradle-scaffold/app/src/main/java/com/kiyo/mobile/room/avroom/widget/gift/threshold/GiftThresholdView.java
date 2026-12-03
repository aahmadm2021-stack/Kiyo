package com.kiyo.mobile.room.avroom.widget.gift.threshold;

import android.view.View;
import android.widget.ImageView;
import com.kiyo.mobile.room.avroom.widget.pk.q;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.AbstractCollection;
import java.util.LinkedList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;

// Source file: SourceFile
public final class GiftThresholdView extends com.opensource.svgaplayer.SVGAImageView {
    private boolean o;
    private com.kiyo.mobile.room.avroom.widget.pk.q p;
    private final kotlin.f q;

    public GiftThresholdView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GiftThresholdView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        f p0 = g.a(LazyThreadSafetyMode.NONE, GiftThresholdView$gifts$2.INSTANCE);
        this.q = p0;
        this.setClearsAfterStop(1);
        GiftThresholdView$a p1 = new GiftThresholdView$a(this);
        this.p = p1;
        this.setCallback(p1);
        this.setLoops(1);
    }

    public GiftThresholdView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final void D(com.kiyo.mobile.room.avroom.widget.gift.threshold.GiftThresholdView p0) {
        p0.H();
    }

    public static final void E(com.kiyo.mobile.room.avroom.widget.gift.threshold.GiftThresholdView p0, boolean p1) {
        p0.o = p1;
    }

    private final String F(long p0) {
        if (Double.compare(p0, 10) == 0) {
        } else {
            if (Double.compare("giftCount/10.svga", 66) == 0) {
            } else {
                if (Double.compare("giftCount/66.svga", 99) == 0) {
                } else {
                    if (Double.compare("giftCount/99.svga", 188) == 0) {
                    } else {
                        if (Double.compare("giftCount/188.svga", 520) == 0) {
                        } else {
                            if (Double.compare("giftCount/520.svga", 1314) == 0) {
                            } else {
                            }
                        }
                    }
                }
            }
        }
        return "";
    }

    private final void G() {
        if (this.o == 0) {
            LinkedList v0 = this.getGifts();
            boolean v0 = v0.isEmpty();
            if (v0 != 0) {
            } else {
                LinkedList v0 = this.getGifts();
                Object v0 = v0.removeFirst();
                long v0 = ((GiftReceiveInfo) v0).getComboFrequencyCount();
                String v0 = this.F(v0, v1);
                int v1 = v0.length();
                if (v1 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    GiftThresholdView$b v1 = new GiftThresholdView$b(this);
                    SVGAParserManager.decodeFromAssets$default(0, v1, 0, 4, 0);
                }
                if (v.a == 0) {
                    this.o = 0;
                }
            }
        }
    }

    private final void H() {
        this.B();
        this.clearAnimation();
        this.o = 0;
        this.setVisibility(8);
        LinkedList v0 = this.getGifts();
        boolean v0 = a.b(v0);
        if (v0 != 0) {
            this.G();
        }
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/gift/GiftReceiveInfo;>;
    private final java.util.LinkedList getGifts() {
        Object v0 = this.q.getValue();
        return ((LinkedList) v0);
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        this.p = 0;
        this.setCallback(0);
        LinkedList v0 = this.getGifts();
        v0.clear();
        this.H();
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/gift/IGiftCoreClient;")
    public final void onReceiveGiftMsg(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        if (p0 != 0) {
            boolean v0 = p0.showGiftEffect();
            if (v0 != 0) {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                boolean v0 = v0.isVideoLiveRoom();
                if (v0 == 0) {
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    boolean v0 = v0.isMultiVideoRoom();
                    if (v0 != 0) {
                        int v0 = p0.getGiftNum();
                        if (v0 == 1) {
                            long v2 = p0.getComboFrequencyCount();
                            if (Double.compare(v2, 10) != 0) {
                                long v2 = p0.getComboFrequencyCount();
                                if (Double.compare(v2, 66) != 0) {
                                long v2 = p0.getComboFrequencyCount();
                                if (Double.compare(v2, 99) != 0) {
                                long v2 = p0.getComboFrequencyCount();
                                if (Double.compare(v2, 188) == 0) { /* -> :cond_61 */ }
                                long v2 = p0.getComboFrequencyCount();
                                if (Double.compare(v2, 520) == 0) { /* -> :cond_61 */ }
                                long v2 = p0.getComboFrequencyCount();
                                if (Double.compare(v2, 1314) != 0) { /* -> :cond_60 */ }
                                }
                                }
                            }
                            if (0 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                                LinkedList v0 = this.getGifts();
                                0.setRoomId("");
                                v0.add(0);
                                try {
                                this.G();
                                }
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

    // === Inner / Anonymous Class: GiftThresholdView$a ===
    // Source file: SourceFile
    public final class GiftThresholdView$a extends com.kiyo.mobile.room.avroom.widget.pk.q {
        final com.kiyo.mobile.room.avroom.widget.gift.threshold.GiftThresholdView a;

        GiftThresholdView$a(com.kiyo.mobile.room.avroom.widget.gift.threshold.GiftThresholdView p0) {
            this.a = p0;
            super();
        }

        public void a() {
            GiftThresholdView.D(this.a);
        }

    }

    // === Inner / Anonymous Class: GiftThresholdView$b ===
    // Source file: SourceFile
    public final class GiftThresholdView$b implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.gift.threshold.GiftThresholdView a;

        GiftThresholdView$b(com.kiyo.mobile.room.avroom.widget.gift.threshold.GiftThresholdView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            d v0 = new d(p0);
            this.a.setImageDrawable(v0);
            this.a.setVisibility(0);
            this.a.w();
            GiftThresholdView.E(this.a, 1);
        }

        public void onError() {
            return;
        }

    }
}
