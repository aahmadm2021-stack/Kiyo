package com.kiyo.mobile.ui.widget.minimize;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.d0;
import com.kiyo.mobile.presenter.init.IInitView;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.presenter.frame.b;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.t;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class MiniViewActivityLifecycleCallbacks implements android.app.Application$ActivityLifecycleCallbacks {
    public static final com.kiyo.mobile.ui.widget.minimize.MiniViewActivityLifecycleCallbacks$a c;
    private static java.lang.ref.WeakReference d;
    private java.lang.ref.WeakReference a;
    private com.kiyo.mobile.ui.widget.minimize.MinimizeView b;

    static {
        MiniViewActivityLifecycleCallbacks$a v0 = new MiniViewActivityLifecycleCallbacks$a(0);
        MiniViewActivityLifecycleCallbacks.c = v0;
    }

    public MiniViewActivityLifecycleCallbacks() {
        super();
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        MiniViewActivityLifecycleCallbacks$1 v1 = new MiniViewActivityLifecycleCallbacks$1(this);
        a v2 = new a(v1);
        v0.m(v2);
    }

    public static void a(mb.l p0, Object p1) {
        MiniViewActivityLifecycleCallbacks.b(p0, p1);
    }

    private static final void b(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    public static final java.lang.ref.WeakReference c() {
        return MiniViewActivityLifecycleCallbacks.d;
    }

    public static final void d(com.kiyo.mobile.ui.widget.minimize.MiniViewActivityLifecycleCallbacks p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.f(p1);
    }

    private final void e(android.widget.FrameLayout p0) {
        if (p0 == 0) {
            return;
        }
        if (this.a != 0) {
            Object v0 = this.a.get();
        } else {
        }
        if (0 == p0) {
            c.n(this.b);
            return;
        }
        if (this.b == 0) {
            Application v2 = d0.a();
            t.e(v2, "getApp(...)");
            new MinimizeView().<init>(v2, 0, 0, 6, 0);
            this.b = new MinimizeView();
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomInfo v0 = v0.getCurrentRoomInfo();
            if (v0 != 0) {
                if (this.b != 0) {
                    this.b.setTempRoomState(v0);
                    if (this.a != 0) {
                        Object v0 = this.a.get();
                        if (((ViewGroup) v0) != 0) {
                            ((ViewGroup) v0).removeView(this.b);
                        }
                    }
                }
            }
            WeakReference v0 = new WeakReference(this.b);
            this.a = v0;
            this.b.addView(this.b);
        }
    }

    private final void f(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 0) {
            } else {
            }
            if (0 == 0) {
            } else {
            }
            if (0 != 0) {
                int v0 = 0.getEvent();
                if (v0 != 1) {
                    if (v0 != 2) {
                        if (v0 != 32) {
                            if (v0 != 33) {
                                if (v0 != 124) {
                                } else {
                                if (this.b != 0) {
                                this.b.f();
                                }
                                if (MiniViewActivityLifecycleCallbacks.d != 0) {
                                Object p0 = MiniViewActivityLifecycleCallbacks.d.get();
                                if (((Activity) p0) == 0) { /* -> :cond_ab */ }
                                t.c(((Activity) p0));
                                FrameLayout p0 = ActivityExtKt.getDecorView(((Activity) p0));
                                this.g(p0);
                                RoomInfo p0 = p0.getRoomInfo();
                                if (MiniViewActivityLifecycleCallbacks.d == 0) { /* -> :cond_57 */ }
                                Object v0 = MiniViewActivityLifecycleCallbacks.d.get();
                                if ((((Activity) v0) instanceof RoomFrameActivity) == 0) { /* -> :cond_66 */ }
                                if (this.b == 0) { /* -> :cond_65 */ }
                                t.c(p0);
                                this.b.setTempRoomState(p0);
                                return;
                                int v0 = p0.getType();
                                if (v0 != 3) { /* -> :cond_8e */ }
                                if (MiniViewActivityLifecycleCallbacks.d == 0) { /* -> :cond_83 */ }
                                Object v0 = MiniViewActivityLifecycleCallbacks.d.get();
                                if (((Activity) v0) == 0) { /* -> :cond_83 */ }
                                t.c(((Activity) v0));
                                FrameLayout v0 = ActivityExtKt.getDecorView(((Activity) v0));
                                this.e(v0);
                                if (this.b == 0) { /* -> :cond_ab */ }
                                t.c(p0);
                                this.b.i(p0);
                                if (this.b == 0) { /* -> :cond_95 */ }
                                this.b.f();
                                if (MiniViewActivityLifecycleCallbacks.d == 0) { /* -> :cond_ab */ }
                                Object p0 = MiniViewActivityLifecycleCallbacks.d.get();
                                if (((Activity) p0) == 0) { /* -> :cond_ab */ }
                                t.c(((Activity) p0));
                                FrameLayout p0 = ActivityExtKt.getDecorView(((Activity) p0));
                                this.g(p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void g(android.widget.FrameLayout p0) {
        if (p0 == 0) {
            return;
        }
        if (this.b != 0) {
            ViewParent v0 = this.b.getParent();
        } else {
        }
        boolean v0 = t.a(0, p0);
        if (v0 != 0) {
            p0.removeView(this.b);
            if (this.a != 0) {
                this.a.clear();
            }
            this.a = 0;
        }
    }

    public void onActivityCreated(android.app.Activity p0, android.os.Bundle p1) {
        t.f(p0, "activity");
    }

    public void onActivityDestroyed(android.app.Activity p0) {
        t.f(p0, "activity");
        FrameLayout p0 = ActivityExtKt.getDecorView(p0);
        if (p0 != 0) {
            this.g(p0);
        }
    }

    public void onActivityPaused(android.app.Activity p0) {
        t.f(p0, "activity");
    }

    public void onActivityResumed(android.app.Activity p0) {
        t.f(p0, "activity");
        if (MiniViewActivityLifecycleCallbacks.d != 0) {
            Object v0 = MiniViewActivityLifecycleCallbacks.d.get();
        } else {
        }
        boolean v0 = t.a(0, p0);
        if (v0 == 0) {
            WeakReference v0 = new WeakReference(p0);
            MiniViewActivityLifecycleCallbacks.d = v0;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomInfo v0 = v0.getCurrentRoomInfo();
            if (v0 != 0) {
                boolean v0 = v0.isAudioLiveRoom();
                if (v0 == 1) {
                }
            }
            if (1 != 0) {
                IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
                boolean v0 = ((IAuthCore) v0).isLogin();
                if (v0 != 0) {
                    if ((p0 instanceof b) == 0) {
                        if ((p0 instanceof ILoginMvpView) == 0) {
                            if ((p0 instanceof IInitView) == 0) {
                                if ((p0 instanceof RoomPersonalChatDialog) == 0) {
                                if ((p0 instanceof RoomChoosePhotoActivity) != 0) {
                                } else {
                                FrameLayout p0 = ActivityExtKt.getDecorView(p0);
                                if (p0 == 0) { /* -> :cond_6a */ }
                                this.e(p0);
                                return;
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.a != 0) {
            Object v0 = this.a.get();
            if (((ViewGroup) v0) != 0) {
                FrameLayout p0 = ActivityExtKt.getDecorView(p0);
                boolean p0 = t.a(p0, this.a);
                if (p0 != 0) {
                }
                if (((ViewGroup) v0) != 0) {
                    ((ViewGroup) v0).removeView(this.b);
                }
            }
        }
    }

    public void onActivitySaveInstanceState(android.app.Activity p0, android.os.Bundle p1) {
        t.f(p0, "activity");
        t.f(p1, "outState");
    }

    public void onActivityStarted(android.app.Activity p0) {
        t.f(p0, "activity");
    }

    public void onActivityStopped(android.app.Activity p0) {
        t.f(p0, "activity");
    }

    // === Inner / Anonymous Class: MiniViewActivityLifecycleCallbacks$a ===
    // Source file: SourceFile
    public final class MiniViewActivityLifecycleCallbacks$a {
        private MiniViewActivityLifecycleCallbacks$a() {
            super();
        }

        public MiniViewActivityLifecycleCallbacks$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final java.lang.ref.WeakReference a() {
            WeakReference v0 = MiniViewActivityLifecycleCallbacks.c();
            return v0;
        }

    }
}
