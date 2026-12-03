package com.kiyo.mobile.room.avroom.widget.enter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tongdaxing.erban.databinding.LayoutWidgetLoadTransitionBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import h9.h;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import kotlin.jvm.internal.t;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class LoadTransitionView extends androidx.constraintlayout.widget.ConstraintLayout {
    private final com.tongdaxing.erban.databinding.LayoutWidgetLoadTransitionBinding a;
    private io.reactivex.disposables.b b;

    public LoadTransitionView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LoadTransitionView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetLoadTransitionBinding p0 = LayoutWidgetLoadTransitionBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
    }

    public LoadTransitionView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void k(mb.l p0, Object p1) {
        LoadTransitionView.m(p0, p1);
    }

    public static final void l(com.kiyo.mobile.room.avroom.widget.enter.LoadTransitionView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.n(p1);
    }

    private static final void m(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void n(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 0) {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                boolean v0 = v0.hasNoMemberInPk();
                if (v0 != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    int v0 = 0.getEvent();
                    if (v0 != 1) {
                        if (v0 != 4) {
                            if (v0 != 41) {
                                if (v0 != 6) {
                                if (v0 != 7) {
                                } else {
                                int p0 = p0.getMicPosition();
                                if (p0 != -1) { /* -> :cond_5f */ }
                                Context p0 = this.getContext();
                                t.e(p0, "getContext(...)");
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                boolean v0 = v0.isRoomOwnerBackground();
                                this.r(p0, v0);
                                Context p0 = this.getContext();
                                t.e(p0, "getContext(...)");
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                boolean v0 = v0.isRoomOwnerBackground();
                                this.r(p0, v0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void p(com.kiyo.mobile.room.avroom.widget.enter.LoadTransitionView p0, android.content.Context p1, boolean p2, String p3, int p4, Object p5) {
        if ((p4 & 2) != 0) {
        }
        if ((p4 & 4) != 0) {
        }
        p0.o(p1, 1, "");
    }

    private final void r(android.content.Context p0, boolean p1) {
        boolean p0 = UIUtils.isValidContext(p0);
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p1 != 0) {
                AvRoomDataManager p1 = AvRoomDataManager.get();
                RoomInfo p1 = p1.getCurrentRoomInfo();
                if (p1 != 0) {
                    String v3 = p1.getAvatar();
                    h.K(this.a.ivAvatar, v3);
                    0.setVisibility(0);
                } else {
                }
                if (0 == 0) {
                    0.setVisibility(8);
                    this.a.ivAvatar.setImageDrawable(0);
                    0.setVisibility(8);
                    this.a.ivAvatar.setImageDrawable(0);
                }
            }
        }
    }

    public final void o(android.content.Context p0, boolean p1, String p2) {
        t.f(p0, "context");
        boolean p0 = UIUtils.isValidContext(p0);
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p1 != 0) {
                int p0 = 0.getVisibility();
                if (p0 == 0) {
                    return;
                }
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomInfo p0 = p0.getCurrentRoomInfo();
                if (p0 == 0) {
                    boolean p1 = StringUtils.isNotEmpty(p2);
                    if (p1 != 0) {
                    } else {
                        c.i(0);
                        0.setImageDrawable(0);
                    } else {
                        if (p0 != 0) {
                            String p2 = p0.getAvatar();
                        }
                        h.K(0, p2);
                        c.n(0);
                        int p0 = 0.getVisibility();
                        if (p0 == 8) {
                            return;
                        }
                        c.i(0);
                        0.setImageDrawable(0);
                    }
                }
            }
        }
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        LoadTransitionView$onAttachedToWindow$1 v1 = new LoadTransitionView$onAttachedToWindow$1(this);
        d v2 = new d(v1);
        b v0 = v0.m(v2);
        this.b = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.b != 0) {
            boolean v2 = this.b.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.b = 0;
        this.a.ivAvatarPaid.setImageDrawable(0);
        this.a.ivAvatarTransition.setImageDrawable(0);
        this.a.ivAvatar.setImageDrawable(0);
        this.onDetachedFromWindow();
    }

    public final void q(android.content.Context p0, boolean p1) {
        t.f(p0, "context");
        boolean p0 = UIUtils.isValidContext(p0);
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p1 != 0) {
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomInfo p0 = p0.getCurrentRoomInfo();
                if (p0 != 0) {
                    String p1 = p0.getAvatar();
                    h.K(0, p1);
                    c.n(0);
                } else {
                }
                if (0 == 0) {
                    c.i(0);
                    0.setImageDrawable(0);
                    c.i(0);
                    0.setImageDrawable(0);
                }
            }
        }
    }

    public final void setupOwnerTransition(android.content.Context p0) {
        t.f(p0, "context");
        LoadTransitionView.p(this, p0, 0, 0, 6, 0);
    }

}