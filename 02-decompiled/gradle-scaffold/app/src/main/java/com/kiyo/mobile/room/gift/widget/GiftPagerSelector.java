package com.kiyo.mobile.room.gift.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.Spanned;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import c9.a;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.b0;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.gift.adapter.c;
import com.kiyo.mobile.room.gift.constants.GiftRvModel;
import com.kiyo.mobile.room.gift.constants.GiftType;
import com.kiyo.mobile.room.gift.constants.a;
import com.kiyo.mobile.room.gift.constants.b;
import com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment;
import com.kiyo.mobile.ui.me.bills.activity.BillsActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.databinding.DialogBottomGiftRvBinding;
import com.tongdaxing.erban.libcommon.ext.RxUtilsKt;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import dagger.hilt.android.internal.managers.f;
import h9.h;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import ka.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import wa.s;

// Source file: SourceFile
public final class GiftPagerSelector extends androidx.constraintlayout.widget.ConstraintLayout implements android.view.View$OnClickListener, com.kiyo.mobile.room.gift.widget.d {
    static final kotlin.reflect.j[] w;
    private final com.tongdaxing.erban.databinding.DialogBottomGiftRvBinding a;
    private final kotlin.f b;
    private int c;
    private boolean d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private int j;
    private int k;
    private long l;
    private final int m;
    private long n;
    private final com.tongdaxing.erban.libcommon.ext.n o;
    private final kotlin.f p;
    private android.view.animation.Animation q;
    private android.view.animation.Animation r;
    private final kotlin.f s;
    private androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback t;
    private com.kiyo.mobile.room.gift.adapter.c u;
    private android.os.CountDownTimer v;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(GiftPagerSelector.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/gift/widget/GiftPagerSelectorDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        GiftPagerSelector.w = new j[][1];
    }

    public GiftPagerSelector(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GiftPagerSelector(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p2 = LayoutInflater.from(p0);
        DialogBottomGiftRvBinding p2 = DialogBottomGiftRvBinding.inflate(p2, this, 1);
        t.e(p2, "inflate(...)");
        this.a = p2;
        f p2 = g.a(LazyThreadSafetyMode.NONE, GiftPagerSelector$_compositeDisposable$2.INSTANCE);
        this.b = p2;
        this.c = 6;
        this.f = 1;
        this.g = 1;
        int v2 = GiftType.Normal.getValue();
        this.j = v2;
        this.k = 1;
        this.m = 300;
        n v0 = new n();
        this.o = v0;
        GiftPagerSelector$tabItems$2 v0 = new GiftPagerSelector$tabItems$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.p = v0;
        GiftPagerSelector$giftNumberEasyPopup$2 v0 = new GiftPagerSelector$giftNumberEasyPopup$2(p0, this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.s = v0;
        TypedArray p0 = p0.obtainStyledAttributes(p1, a.s0);
        t.e(p0, "obtainStyledAttributes(...)");
        int p1 = p0.getInt(0, 6);
        this.c = p1;
        p0.recycle();
        this.v();
        GiftPagerSelector$d p0 = new GiftPagerSelector$d(this);
        this.v = p0;
    }

    public GiftPagerSelector(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void A(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("onViewPagerSelected : position : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.d("GiftFragmentStateAdapter", v0);
        this.a.giftTabView.a(p0);
        List v0 = this.getTabItems();
        int v0 = v0.size();
        if (p0 == v0) {
        } else {
            List v0 = this.getTabItems();
            Object v0 = v0.get(p0);
            int v0 = ((TabInfo) v0).getId();
            GiftType v0 = b.a(v0);
        }
        a.a.d(v0);
        a.a.e(0);
        this.j = p0;
        GiftRvPagerFragment p0 = this.getCurrentFragment();
        if (p0 != 0) {
            p0.T3(1, 1);
        }
        this.C();
    }

    private final void B() {
        this.E();
        this.F();
        this.G();
        this.a.avatarRvList.setupGiftAvatarView(this.c);
    }

    private final void C() {
        GiftRvPagerFragment v0 = this.getCurrentFragment();
        if (v0 != 0) {
            GiftInfo v1 = v0.R3();
            if (v1 == 0) {
                GiftType v1 = a.a.a();
                if (v1 == GiftType.Lucky) {
                    String v0 = b0.b(R.string.lucky_gift_default_tips);
                    t.e(v0, "getString(...)");
                    String v1 = b0.b(R.string.record);
                    t.e(v1, "getString(...)");
                    this.I(R.mipmap.ic_gift_title_lucky_gift, v0, v1);
                } else {
                    GiftType v0 = v0.a();
                    if (v0 == GiftType.Vip) {
                        String v0 = b0.b(R.string.gift_title_become_vip);
                        t.e(v0, "getString(...)");
                        String v1 = b0.b(R.string.become_vip);
                        t.e(v1, "getString(...)");
                        this.I(R.mipmap.ic_gift_title_become_vip, v0, v1);
                    } else {
                        this.t();
                        boolean v8 = v1.isLuckyGift();
                        if (v8 == 0) {
                            int v8 = v1.getGiftType();
                            if (v8 == 10) {
                            } else {
                                this.t();
                            } else {
                                boolean v8 = v1.isLuckyGift();
                                if (v8 != 0) {
                                }
                                boolean v6 = v1.isLuckyGift();
                                if (v6 != 0) {
                                String v0 = v1.getLuckyGiftTips();
                                } else {
                                String v0 = v0.getString(R.string.gift_title_become_vip);
                                }
                                t.c(v0);
                                boolean v1 = v1.isLuckyGift();
                                if (v1 != 0) {
                                }
                                String v1 = b0.b(R.string.record);
                                t.e(v1, "getString(...)");
                                this.I(R.mipmap.ic_gift_title_lucky_gift, v0, v1);
                            }
                        }
                    }
                }
            }
        }
    }

    private final void E() {
        if (this.u != 0) {
            boolean v0 = this.u.A();
            if (v0 == 1) {
            } else {
            }
            if (0 != 0) {
                List v3 = this.getTabItems();
                int v3 = v3.size();
                if (this.j == v3) {
                } else {
                }
                if (0 != 0) {
                    a.a.e(0);
                }
                GiftRvPagerFragment v3 = this.getCurrentFragment();
                if (v3 != 0) {
                    if (0 != 0) {
                        v3.U3(1);
                    } else {
                        v3.T3(0, 1);
                    }
                }
            }
        }
    }

    private final void F() {
        IBaseCore v0 = CoreManager.getCore(IPayCore.class);
        ((IPayCore) v0).getWalletInfo();
    }

    private final void G() {
        this.J(0, 0);
        ArrayMap v1 = CommonParamUtil.getDefaultParam();
        IBaseCore v3 = CoreManager.getCore(IAuthCore.class);
        long v3 = ((IAuthCore) v3).getCurrentUid();
        String v3 = String.valueOf(v3, v4);
        v1.put("uid", v3);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        String v2 = ((IAuthCore) v2).getTicket();
        v1.put("ticket", v2);
        RxNetHelper v2 = RxNetHelper.Companion.get();
        Object v2 = v2.create(ServerApi.class);
        t.c(v1);
        s v1 = ((ServerApi) v2).getUserExperInfo(v1);
        s v4 = RxUtilsKt.m(v1, 0, 1, 0);
        GiftPagerSelector$refreshUserExperInfo$1 v5 = new GiftPagerSelector$refreshUserExperInfo$1(this);
        b v0 = RxUtilsKt.h(v4, v5, GiftPagerSelector$refreshUserExperInfo$2.INSTANCE, 0, 0, 12, 0);
        a v1 = this.get_compositeDisposable();
        RxUtilsKt.e(v0, v1);
    }

    private final void H() {
        GiftRvPagerFragment v0 = this.getCurrentFragment();
        if (v0 != 0) {
            GiftInfo v3 = v0.R3();
            if (v3 != 0) {
                int v0 = v3.getGiftType();
                if (v0 == 3) {
                    int v0 = v3.getUserGiftPurseNum();
                    if (v0 < this.k) {
                        ToastUtils.u(R.string.mystery_gift_count);
                        return;
                    }
                }
                c v2 = this.get_delegate();
                if (v2 != 0) {
                    if (Double.compare(this.l, 0) > 0) {
                        int v0 = v3.getGiftId();
                        this.i = v0;
                        this.N();
                        int v0 = v3.getGiftId();
                        String v1 = v3.getGiftName();
                        StringBuilder v8 = new StringBuilder();
                        v8.append("giftId : ");
                        v8.append(v0);
                        v8.append("; giftName : ");
                        v8.append(v1);
                        v8.append("; comboCount : ");
                        v8.append(this.f, v5);
                        v8.append(" ; comboFrequencyCount : ");
                        v8.append(this.g, v7);
                        String v0 = v8.toString();
                        LogUtil.i("GiftPagerSelector", v0);
                        v2.f1(v3, 0, this.l, this.g, this.k, this.e, "giftId : ", this.f, v11, this.g, v13);
                    } else {
                        boolean v0 = this.a.avatarRvList.m();
                        if (v0 != 0) {
                            List v4 = GiftRvModel.f();
                            boolean v0 = v4.isEmpty();
                            if (v0 != 0) {
                                ToastUtils.r(R.string.room_gift_send_no_member_selected);
                                return;
                            }
                            int v0 = v3.getGiftId();
                            this.i = v0;
                            this.N();
                            v2.f1(v3, v4, 0, this.g, this.k, this.e, "giftId : ", this.f, v11, this.g, v13);
                        } else {
                            ToastUtils.u(R.string.no_people_on_mic);
                        }
                    }
                }
            }
        }
        if (v.a == 0) {
            ToastUtils.u(R.string.please_select_gift);
        }
    }

    private final void I(int p0, String p1, String p2) {
        this.a.tvGiftOperate.setText(p2);
        f.b(this.a.ivTitle, p0);
        this.a.tvGiftTips.setText(p1);
        c.n(this.a.groupTitle);
    }

    private final void J(int p0, boolean p1) {
        this.a.levelProgressBar.setProgressCompat(p0, p1);
        this.a.levelProgressBar.setSecondaryProgress(p0);
        this.a.levelProgressBar.setMax(100);
    }

    private final void M() {
        a v0 = this.getGiftNumberEasyPopup();
        v0.K(this.a.giftNumberText, 1, 0, 50, 10);
    }

    private final void N() {
        int v0 = this.a.giftDialogAmountLayout.getVisibility();
        if (v0 != 8) {
            this.u();
        }
        this.a.llGiftTimeTick.setVisibility(0);
        if (this.v != 0) {
            this.v.cancel();
        }
        if (this.v != 0) {
            this.v.start();
        }
        if (Double.compare(this.e, 0) != 0) {
            if (this.i != this.h) {
            } else {
                this.f = (this.f + ((long) this.k));
                this.g = (this.g + 1);
            } else {
                this.h = this.i;
                this.f = ((long) this.k);
                this.g = 1;
                long v0 = System.currentTimeMillis();
                this.e = v0;
            }
        }
    }

    private final void O() {
        if (this.c == 3) {
        } else {
        }
        c.o(this.a.avatarRvList, 0);
    }

    private final void P(int p0) {
        this.k = p0;
        a p0 = this.getGiftNumberEasyPopup();
        p0.t();
        String v0 = String.valueOf(this.k);
        this.a.giftNumberText.setText(v0);
    }

    private final com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment getCurrentFragment() {
        if (this.u != 0) {
            GiftRvPagerFragment v0 = this.u.y(this.j);
        } else {
        }
        return 0;
    }

    private final ka.a getGiftNumberEasyPopup() {
        Object v0 = this.s.getValue();
        return ((a) v0);
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/TabInfo;>;
    private final java.util.List getTabItems() {
        Object v0 = this.p.getValue();
        return ((List) v0);
    }

    private final io.reactivex.disposables.a get_compositeDisposable() {
        Object v0 = this.b.getValue();
        return ((a) v0);
    }

    private final com.kiyo.mobile.room.gift.widget.c get_delegate() {
        Object v0 = this.o.a(this, GiftPagerSelector.w[0]);
        return ((c) v0);
    }

    public static boolean k(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, android.view.View p1, android.view.MotionEvent p2) {
        boolean p0 = GiftPagerSelector.x(p0, p1, p2);
        return p0;
    }

    public static final com.tongdaxing.erban.databinding.DialogBottomGiftRvBinding l(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0) {
        return p0.a;
    }

    public static final boolean m(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0) {
        boolean p0 = p0.z();
        return p0;
    }

    public static final void n(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, int p1) {
        p0.A(p1);
    }

    public static final void o(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, int p1, boolean p2) {
        p0.J(p1, p2);
    }

    private final void r(boolean p0, boolean p1) {
        if (p1 != 0) {
            if (p0 != 0) {
                if (this.q == 0) {
                    Context v3 = this.getContext();
                    Animation v3 = AnimationUtils.loadAnimation(v3, R.anim.anim_bottom_in);
                    GiftPagerSelector$a v4 = new GiftPagerSelector$a(this, p0);
                    v3.setAnimationListener(v4);
                    v3.setDuration(360, v2);
                    t.e(v3, "apply(...)");
                    this.q = v3;
                }
                c.o(this.a.giftDialogAmountLayout, p0);
                if (this.q == 0) {
                    t.x("_enterAnim");
                } else {
                }
                this.a.giftDialogAmountLayout.startAnimation("_enterAnim");
            } else {
                if (this.r == 0) {
                    Context v3 = this.getContext();
                    Animation v3 = AnimationUtils.loadAnimation(v3, R.anim.anim_bottom_out);
                    GiftPagerSelector$b v4 = new GiftPagerSelector$b(this, this.a.giftDialogAmountLayout);
                    v3.setAnimationListener(v4);
                    v3.setDuration(360, v2);
                    t.e(v3, "_enterAnim");
                    this.r = v3;
                }
                if (this.r == 0) {
                    t.x("_exitAnim");
                } else {
                }
                this.a.giftDialogAmountLayout.startAnimation("_exitAnim");
                c.o(this.a.giftDialogAmountLayout, this.a.giftDialogAmountLayout);
                this.a.viewEmpty.setClickable(this.a.giftDialogAmountLayout);
            }
        }
    }

    static void s(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, boolean p1, boolean p2, int p3, Object p4) {
        if ((p3 & 2) != 0) {
        }
        p0.r(p1, 1);
    }

    private final void set_delegate(com.kiyo.mobile.room.gift.widget.c p0) {
        this.o.b(this, GiftPagerSelector.w[0], p0);
    }

    private final void t() {
        c.i(this.a.groupTitle);
        this.a.ivTitle.setImageDrawable(0);
        this.a.tvGiftTips.setText("");
    }

    private final void v() {
        GiftPagerSelector$c v0 = new GiftPagerSelector$c(this);
        this.t = v0;
        Context v1 = this.getContext();
        Context v1 = f.a(v1);
        t.d(v1, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        List v2 = this.getTabItems();
        boolean v3 = this.z();
        c v0 = new c(((FragmentActivity) v1), v2, v3);
        this.u = v0;
        if (this.t != 0) {
            this.a.viewPager2.registerOnPageChangeCallback(this.t);
        }
        this.a.viewPager2.setAdapter(this.u);
        this.a.viewPager2.setOffscreenPageLimit(1);
    }

    private final void w() {
        if (this.d != 0) {
            LogUtil.d("GiftPagerSelector", "initiate");
            return;
        }
        this.d = 1;
        this.a.giftTabView.set_delegate(this);
        List v1 = this.getTabItems();
        this.a.giftTabView.setNewData(v1);
        this.a.btnSend.setOnClickListener(this);
        this.a.textGold.setOnClickListener(this);
        this.a.tvTopUp.setOnClickListener(this);
        this.a.giftNumberText.setOnClickListener(this);
        this.a.viewEmpty.setOnClickListener(this);
        this.a.tvGiftOperate.setOnClickListener(this);
        this.a.groupMultiTips.setOnClickListener(this);
        this.a.tvReward.setOnClickListener(this);
        this.a.tvExperLevel.setOnClickListener(this);
        this.a.tvExperDesc.setOnClickListener(this);
        this.a.ivPackage.setOnClickListener(this);
        this.a.tvMultiNick.setOnClickListener(this);
        this.a.ivMultiAvatar.setOnClickListener(this);
        this.O();
        this.a.llGiftTimeTick.setOnClickListener(this);
        b v1 = new b(this);
        this.a.llGiftTimeTick.setOnTouchListener(v1);
    }

    private static final boolean x(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, android.view.View p1, android.view.MotionEvent p2) {
        t.f(p0, "this$0");
        int v0 = p2.getAction();
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 3) {
                } else {
                    ViewPropertyAnimator p1 = p1.animate();
                    ViewPropertyAnimator p1 = p1.scaleX(1065353216);
                    ViewPropertyAnimator p1 = p1.scaleY(1065353216);
                    ViewPropertyAnimator p1 = p1.setDuration(200, 3);
                    p1.start();
                    ViewPropertyAnimator p1 = p1.animate();
                    ViewPropertyAnimator p1 = p1.scaleX(1061997773);
                    ViewPropertyAnimator p1 = p1.scaleY(1061997773);
                    ViewPropertyAnimator p1 = p1.setDuration(100, 3);
                    p1.start();
                }
                boolean p0 = p0.onTouchEvent(p2);
                return p0;
            }
        }
    }

    private final boolean z() {
        if (this.c == 6) {
        } else {
        }
        return 0;
    }

    public final void K(android.util.SparseArray p0, long p1) {
        t.f(p0, "mMicQueueMemberMap");
        this.w();
        c.i(this.a.groupMultiTips);
        this.l = 0;
        GiftRvModel.h(p0, p1, p2);
        this.B();
    }

    public final void L() {
        GiftPagerSelector.s(this, 1, 0, 2, 0);
        this.q();
    }

    public void e(com.tongdaxing.xchat_core.bean.home.TabInfo p0, int p1) {
        t.f(p0, "tabInfo");
        this.a.viewPager2.setCurrentItem(p1);
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    public void onClick(android.view.View p0) {
        if (p0 != 0) {
            int p0 = p0.getId();
            Integer p0 = Integer.valueOf(p0);
        } else {
        }
        if (0 == 0) {
        } else {
            int v1 = 0.intValue();
            if (v1 == R.id.number_1) {
                this.P(1);
            } else {
                if (0 == 0) {
                } else {
                    int v1 = 0.intValue();
                    if (v1 == R.id.number_10) {
                        this.P(10);
                    } else {
                        if (10 == 0) {
                        } else {
                            int v1 = 10.intValue();
                            if (v1 == R.id.number_38) {
                                this.P(38);
                            } else {
                                if (38 == 0) {
                                } else {
                                int v1 = 38.intValue();
                                if (v1 == R.id.number_66) {
                                this.P(66);
                                } else {
                                if (66 != 0) { /* -> :cond_5a */ }
                                int v1 = 66.intValue();
                                if (v1 != R.id.number_188) { /* -> :cond_6a */ }
                                this.P(188);
                                if (188 != 0) { /* -> :cond_6d */ }
                                int v1 = 188.intValue();
                                if (v1 != R.id.number_520) { /* -> :cond_7d */ }
                                this.P(520);
                                if (520 != 0) { /* -> :cond_80 */ }
                                int v1 = 520.intValue();
                                if (v1 != R.id.number_1314) { /* -> :cond_90 */ }
                                this.P(1314);
                                if (1314 != 0) { /* -> :cond_93 */ }
                                int v1 = 1314.intValue();
                                if (v1 != R.id.btn_send) { /* -> :cond_a1 */ }
                                this.H();
                                if (1314 != 0) { /* -> :cond_a4 */ }
                                int v1 = 1314.intValue();
                                if (v1 != R.id.llGiftTimeTick) { /* -> :cond_cc */ }
                                long v0 = System.currentTimeMillis();
                                if (Double.compare((v0 - this.n), ((long) this.m)) <= 0) { /* -> :cond_1ed */ }
                                this.n = v0;
                                long v0 = System.currentTimeMillis();
                                TimeUtils.getDateTimeString(v0, v1, "yyyy-MM-dd HH:mm:ss");
                                this.H();
                                if ("yyyy-MM-dd HH:mm:ss" != 0) { /* -> :cond_cf */ }
                                int v1 = "yyyy-MM-dd HH:mm:ss".intValue();
                                if (v1 != R.id.gift_number_text) { /* -> :cond_dd */ }
                                this.M();
                                if ("yyyy-MM-dd HH:mm:ss" != 0) { /* -> :cond_e1 */ }
                                int v2 = "yyyy-MM-dd HH:mm:ss".intValue();
                                if (v2 != R.id.text_gold) { /* -> :cond_ec */ }
                                if ("yyyy-MM-dd HH:mm:ss" != 0) { /* -> :cond_ef */ }
                                int v2 = "yyyy-MM-dd HH:mm:ss".intValue();
                                if (v2 != R.id.tv_top_up) { /* -> :cond_f9 */ }
                                // loop back -> :goto_ea
                                if (0 == 0) { /* -> :cond_10f */ }
                                Context v0 = this.getContext();
                                t.e(v0, "getContext(...)");
                                WalletActivity.n.a(v0);
                                this.r(0, 0);
                                if (WalletActivity.n != 0) { /* -> :cond_112 */ }
                                int v2 = WalletActivity.n.intValue();
                                if (v2 != R.id.view_empty) { /* -> :cond_120 */ }
                                this.u();
                                if (WalletActivity.n != 0) { /* -> :cond_123 */ }
                                int v2 = WalletActivity.n.intValue();
                                if (v2 != R.id.iv_multi_avatar) { /* -> :cond_12e */ }
                                if (WalletActivity.n != 0) { /* -> :cond_131 */ }
                                int v2 = WalletActivity.n.intValue();
                                if (v2 != R.id.tv_multi_nick) { /* -> :cond_13b */ }
                                // loop back -> :goto_12c
                                if (0 == 0) { /* -> :cond_14e */ }
                                c p0 = this.get_delegate();
                                if (p0 == 0) { /* -> :cond_149 */ }
                                p0.R2(this.l, 0);
                                this.u();
                                if (p0 != 0) { /* -> :cond_151 */ }
                                int v2 = p0.intValue();
                                if (v2 != R.id.tv_reward) { /* -> :cond_16d */ }
                                Context v0 = this.getContext();
                                t.e(v0, "getContext(...)");
                                CommonWebViewActivity.x.b(v0, BaseUrl.USER_UPGRADE_REWARD);
                                this.r(0, 0);
                                if (CommonWebViewActivity.x != 0) { /* -> :cond_170 */ }
                                int v2 = CommonWebViewActivity.x.intValue();
                                if (v2 != R.id.iv_package) { /* -> :cond_189 */ }
                                List v0 = this.getTabItems();
                                int v0 = v0.size();
                                this.a.viewPager2.setCurrentItem(v0);
                                if (this.a.viewPager2 != 0) { /* -> :cond_18c */ }
                                int v2 = this.a.viewPager2.intValue();
                                if (v2 != R.id.tv_gift_operate) { /* -> :cond_1be */ }
                                int v2 = GiftType.Lucky.getValue();
                                if (this.j != v2) { /* -> :cond_1ac */ }
                                Context v2 = this.getContext();
                                t.e(v2, "getContext(...)");
                                BillsActivity.c.a(v2, v0);
                                Context v0 = this.getContext();
                                t.e(v0, "getContext(...)");
                                CommonWebViewActivity.x.b(v0, BaseUrl.VIP_PRIVILEGE);
                                this.r(0, 0);
                                if (CommonWebViewActivity.x != 0) { /* -> :cond_1c1 */ }
                                int v2 = CommonWebViewActivity.x.intValue();
                                if (v2 != R.id.tv_exper_desc) { /* -> :cond_1cb */ }
                                if (CommonWebViewActivity.x != 0) { /* -> :cond_1ce */ }
                                int p0 = CommonWebViewActivity.x.intValue();
                                if (p0 != R.id.tv_exper_level) { /* -> :cond_1d8 */ }
                                if (0 == 0) { /* -> :cond_1ed */ }
                                Context v0 = this.getContext();
                                t.e(v0, "getContext(...)");
                                CommonWebViewActivity.x.a(v0, 2, BaseUrl.MY_LEVEL);
                                this.r(0, 0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        a v0 = this.get_compositeDisposable();
        boolean v1 = v0.isDisposed();
        if (v1 == 0) {
        } else {
        }
        if (0 != 0) {
            0.dispose();
        }
        if (this.t != 0) {
            this.a.viewPager2.unregisterOnPageChangeCallback(this.t);
        }
        this.a.llGiftTimeTick.setOnTouchListener(0);
        this.t = 0;
        if (this.q != 0) {
            if (this.q == 0) {
                t.x("_enterAnim");
            }
            0.setAnimationListener(0);
            if (this.q == 0) {
                t.x("_enterAnim");
            }
            0.setInterpolator(0);
            if (this.q == 0) {
                t.x("_enterAnim");
            }
            0.cancel();
        }
        if (this.r != 0) {
            if (this.r == 0) {
                t.x("_exitAnim");
            }
            0.setAnimationListener(0);
            if (this.r == 0) {
                t.x("_exitAnim");
            }
            0.setInterpolator(0);
            if (this.r == 0) {
                t.x("_exitAnim");
            }
            0.cancel();
        }
        CoreManager.removeClient(this);
        if (this.d != 0) {
            LogUtil.d("GiftPagerSelector", "initiated, so do clear.");
            if (this.u != 0) {
                this.u.B();
            }
            this.u = 0;
        } else {
            LogUtil.d("GiftPagerSelector", "not initiate, so don't do clear.");
        }
        this.d = 0;
        if (this.v != 0) {
            this.v.cancel();
        }
        this.v = 0;
        a.c();
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/pay/IPayCoreClient;")
    public final void onGetWalletInfo(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0) {
        if (p0 != 0) {
            Context v2 = this.getContext();
            Resources v2 = v2.getResources();
            String v2 = v2.getString(R.string.gold_num_text_mantissa_0);
            t.e(v2, "getString(...)");
            Double p0 = Double.valueOf(p0.goldNum, v6);
            new Object[][1][0] = p0;
            Object[] p0 = Arrays.copyOf(new Object[][1], 1);
            String p0 = String.format(Locale.US, v2, p0);
            t.e(p0, "format(locale, format, *args)");
            this.a.textGold.setText(p0);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/pay/IPayCoreClient;")
    public final void onWalletInfoUpdate(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0) {
        if (p0 != 0) {
            Context v2 = this.getContext();
            Resources v2 = v2.getResources();
            String v2 = v2.getString(R.string.gold_num_text_mantissa_0);
            t.e(v2, "getString(...)");
            Double p0 = Double.valueOf(p0.goldNum, v6);
            new Object[][1][0] = p0;
            Object[] p0 = Arrays.copyOf(new Object[][1], 1);
            String p0 = String.format(Locale.US, v2, p0);
            t.e(p0, "format(locale, format, *args)");
            this.a.textGold.setText(p0);
        }
    }

    public final void p(com.kiyo.mobile.room.gift.widget.c p0) {
        this.set_delegate(p0);
    }

    public final void q() {
        c.i(this.a.llGiftTimeTick);
        if (this.v != 0) {
            this.v.cancel();
        }
        this.e = 0;
        this.f = 1;
        this.i = 0;
        this.h = 0;
        this.g = 1;
    }

    public final void setupView(long p0) {
        this.w();
        c.i(this.a.groupMultiTips);
        GiftRvModel.i(p0, p1);
        this.l = p0;
        this.B();
    }

    public final void setupView(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        t.f(p0, "imChatRoomMember");
        this.w();
        Context v2 = this.getContext();
        String v2 = v2.getString(R.string.multi_room_gift_tips);
        t.e(v2, "getString(...)");
        String v5 = p0.getNick();
        new Object[][1][0] = v5;
        Object[] v3 = Arrays.copyOf(new Object[][1], 1);
        String v1 = String.format(Locale.US, v2, v3);
        t.e(v1, "format(locale, format, *args)");
        Spanned v1 = Html.fromHtml(v1);
        this.a.tvMultiNick.setText(v1);
        String v2 = p0.getAvatar();
        int v5 = p0.getGender();
        h.h(this.a.ivMultiAvatar, v2, 1, 0, v5, 4, 0);
        String p0 = p0.getAccount();
        t.e(p0, "getAccount(...)");
        long v0 = Long.parseLong(p0);
        this.l = v0;
        GiftRvModel.i(v0, this.a.ivMultiAvatar);
        this.B();
    }

    public final void u() {
        GiftPagerSelector.s(this, 0, 0, 2, 0);
    }

    public final boolean y() {
        if (this.d != 0) {
            int v0 = this.a.giftDialogAmountLayout.getVisibility();
            if (v0 == 0) {
            }
        }
        return 1;
    }

    // === Inner / Anonymous Class: GiftPagerSelector$a ===
    // Source file: SourceFile
    public final class GiftPagerSelector$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.gift.widget.GiftPagerSelector a;
        final boolean b;

        GiftPagerSelector$a(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, boolean p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            DialogBottomGiftRvBinding p0 = GiftPagerSelector.l(this.a);
            p0.viewEmpty.setClickable(this.b);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            DialogBottomGiftRvBinding p0 = GiftPagerSelector.l(this.a);
            c.o(p0.giftDialogAmountLayout, this.b);
        }

    }

    // === Inner / Anonymous Class: GiftPagerSelector$b ===
    // Source file: SourceFile
    public final class GiftPagerSelector$b implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.gift.widget.GiftPagerSelector a;
        final boolean b;

        GiftPagerSelector$b(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0, boolean p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            DialogBottomGiftRvBinding p0 = GiftPagerSelector.l(this.a);
            p0.viewEmpty.setClickable(this.b);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            DialogBottomGiftRvBinding p0 = GiftPagerSelector.l(this.a);
            c.o(p0.giftDialogAmountLayout, this.b);
        }

    }

    // === Inner / Anonymous Class: GiftPagerSelector$c ===
    // Source file: SourceFile
    public final class GiftPagerSelector$c extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
        final com.kiyo.mobile.room.gift.widget.GiftPagerSelector a;

        GiftPagerSelector$c(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0) {
            this.a = p0;
            super();
        }

        public void onPageSelected(int p0) {
            GiftPagerSelector.n(this.a, p0);
        }

    }

    // === Inner / Anonymous Class: GiftPagerSelector$d ===
    // Source file: SourceFile
    public final class GiftPagerSelector$d extends android.os.CountDownTimer {
        final com.kiyo.mobile.room.gift.widget.GiftPagerSelector a;

        GiftPagerSelector$d(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0) {
            this.a = p0;
            super(5000, v1, 100, v3);
        }

        public void onFinish() {
            this.a.q();
        }

        public void onTick(long p0) {
            DialogBottomGiftRvBinding v0 = GiftPagerSelector.l(this.a);
            String p0 = String.valueOf((p0 / ((long) 100)), p1);
            v0.tvTimeTick.setText(p0);
        }

    }
}
