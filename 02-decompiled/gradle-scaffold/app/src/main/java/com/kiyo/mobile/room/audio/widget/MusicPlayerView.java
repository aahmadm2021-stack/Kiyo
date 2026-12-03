package com.kiyo.mobile.room.audio.widget;

import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity;
import com.tongdaxing.erban.databinding.LayoutWidgetMusicPlayerViewBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class MusicPlayerView extends androidx.constraintlayout.widget.ConstraintLayout implements android.widget.SeekBar$OnSeekBarChangeListener {
    private com.tongdaxing.erban.databinding.LayoutWidgetMusicPlayerViewBinding a;
    private final kotlin.f b;
    private final kotlin.f c;

    public MusicPlayerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MusicPlayerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        MusicPlayerView$boxEnterAnim$2 p1 = new MusicPlayerView$boxEnterAnim$2(this, p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.b = p1;
        MusicPlayerView$boxExitAnim$2 p1 = new MusicPlayerView$boxExitAnim$2(this, p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.c = p1;
        Context p1 = this.getContext();
        LayoutInflater p1 = LayoutInflater.from(p1);
        ViewDataBinding p1 = g.h(p1, R.layout.layout_widget_music_player_view, this, 1);
        t.e(p1, "inflate(...)");
        this.a = ((LayoutWidgetMusicPlayerViewBinding) p1);
        if (((LayoutWidgetMusicPlayerViewBinding) p1) != 0) {
            if (((LayoutWidgetMusicPlayerViewBinding) p1).voiceSeek != 0) {
                ((LayoutWidgetMusicPlayerViewBinding) p1).voiceSeek.setOnSeekBarChangeListener(this);
            }
        }
        if (this.a != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
            int v0 = ((IPlayerCore) v0).getCurrentVolume();
            0.setProgress(v0);
        }
        if (this.a != 0) {
        } else {
        }
        MusicPlayerView$1 v0 = new MusicPlayerView$1(this);
        c.l(0, v0);
        if (this.a != 0) {
        } else {
        }
        MusicPlayerView$2 v0 = new MusicPlayerView$2(this);
        c.l(0, v0);
        if (this.a != 0) {
        } else {
        }
        MusicPlayerView$3 v0 = new MusicPlayerView$3(p0);
        c.l(0, v0);
        if (this.a != 0) {
        } else {
        }
        MusicPlayerView$4 p1 = new MusicPlayerView$4(this);
        c.l(0, p1);
        if (this.a != 0) {
        } else {
        }
        MusicPlayerView$5 p1 = new MusicPlayerView$5(this);
        c.l(0, p1);
        if (this.a != 0) {
        }
        MusicPlayerView$6 p0 = new MusicPlayerView$6(this);
        c.l(this.a.musicPlayPrevious, p0);
    }

    public MusicPlayerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final android.animation.ObjectAnimator getBoxEnterAnim() {
        Object v0 = this.b.getValue();
        return ((ObjectAnimator) v0);
    }

    private final android.animation.ObjectAnimator getBoxExitAnim() {
        Object v0 = this.c.getValue();
        return ((ObjectAnimator) v0);
    }

    public static final void k(com.kiyo.mobile.room.audio.widget.MusicPlayerView p0) {
        p0.o();
    }

    public static final void l(com.kiyo.mobile.room.audio.widget.MusicPlayerView p0) {
        p0.p();
    }

    public static final void m(com.kiyo.mobile.room.audio.widget.MusicPlayerView p0) {
        p0.q();
    }

    public static final void n(com.kiyo.mobile.room.audio.widget.MusicPlayerView p0) {
        p0.t();
    }

    private final void o() {
        IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
        List v1 = ((IPlayerCore) v1).getPlayerListMusicInfos();
        if (v1 != 0) {
            boolean v3 = ((Collection) v1).isEmpty();
            if ((v3 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
                int v0 = ((IPlayerCore) v0).playNext();
                if (v0 < 0) {
                    if (v0 == -3) {
                    } else {
                    }
                    ToastUtils.r(R.string.music_play_failed_text);
                }
            }
        }
        if (v.a == 0) {
            Context v1 = this.getContext();
            t.e(v1, "getContext(...)");
            MusicPlayerListActivity.o.a(v1);
        }
    }

    private final void p() {
        IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
        List v1 = ((IPlayerCore) v1).getPlayerListMusicInfos();
        if (v1 != 0) {
            boolean v2 = ((Collection) v1).isEmpty();
            if ((v2 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
                int v1 = ((IPlayerCore) v1).getState();
                if (v1 != 1) {
                    if (v1 != 2) {
                        IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
                        int v0 = ((IPlayerCore) v0).playNext();
                        if (v0 < 0) {
                            if (v0 == -3) {
                            } else {
                            }
                            ToastUtils.r(R.string.music_play_failed_text);
                        } else {
                            LogUtil.d("MusicPlayerWidgetView", "");
                            IBaseCore v0 = CoreManager.getCore("MusicPlayerWidgetView");
                            ((IPlayerCore) v0).play(0);
                            IBaseCore v0 = CoreManager.getCore(((IPlayerCore) v0));
                            ((IPlayerCore) v0).pause();
                            Context v1 = this.getContext();
                            t.e(v1, "getContext(...)");
                            MusicPlayerListActivity.o.a(v1);
                        }
                    }
                }
            }
        }
    }

    private final void q() {
        IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
        List v1 = ((IPlayerCore) v1).getPlayerListMusicInfos();
        if (v1 != 0) {
            boolean v3 = ((Collection) v1).isEmpty();
            if ((v3 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
                int v0 = ((IPlayerCore) v0).playPrevious();
                if (v0 < 0) {
                    if (v0 == -3) {
                    } else {
                    }
                    ToastUtils.r(R.string.music_play_failed_text);
                }
            }
        }
        if (v.a == 0) {
            Context v1 = this.getContext();
            t.e(v1, "getContext(...)");
            MusicPlayerListActivity.o.a(v1);
        }
    }

    private final void r() {
        IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
        LocalMusicInfo v0 = ((IPlayerCore) v0).getCurrent();
        this.setupMusicPlayerView(v0);
    }

    private final void setupMusicPlayerView(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        if (p0 != 0) {
            if (this.a != 0) {
            } else {
            }
            if (0 == 0) {
            } else {
                String p0 = p0.getSongName();
                0.setText(p0);
            }
            IBaseCore p0 = CoreManager.getCore(IPlayerCore.class);
            int p0 = ((IPlayerCore) p0).getState();
            if (this.a != 0) {
                if (this.a.musicPlayPause != 0) {
                    if (p0 == 1) {
                    } else {
                    }
                    this.a.musicPlayPause.setImageResource(R.drawable.icon_music_pause_small);
                } else {
                }
                if (0 == 0) {
                    if (this.a != 0) {
                    }
                    if (this.a.tvMusicName == 0) {
                    } else {
                        Context p0 = this.getContext();
                        String p0 = p0.getString(R.string.music_no_play);
                        this.a.tvMusicName.setText(p0);
                    }
                    if (this.a != 0) {
                        if (this.a.musicPlayPause != 0) {
                            this.a.musicPlayPause.setImageResource(R.drawable.icon_music_pause_small);
                        }
                    }
                }
            }
        }
    }

    private final void t() {
        ObjectAnimator v0 = this.getBoxExitAnim();
        v0.start();
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onCurrentMusicUpdate(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        this.r();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        if (this.a != 0) {
            if (this.a.voiceSeek != 0) {
                this.a.voiceSeek.setOnSeekBarChangeListener(0);
            }
        }
        if (this.a != 0) {
            this.a.unbind();
        }
        this.a = 0;
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onMusicPause(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        this.r();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onMusicPlaying(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        this.r();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onMusicStop() {
        this.r();
    }

    public void onProgressChanged(android.widget.SeekBar p0, int p1, boolean p2) {
        IBaseCore p0 = CoreManager.getCore(IPlayerCore.class);
        ((IPlayerCore) p0).seekVolume(p1);
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/player/bean/LocalMusicInfo;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onRefreshPlayerList(java.util.List p0) {
        if (p0 != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if ((v0 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                Object p0 = 0.get(0);
                this.setupMusicPlayerView(((LocalMusicInfo) p0));
            }
        }
    }

    public void onStartTrackingTouch(android.widget.SeekBar p0) {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p0) {
        return;
    }

    public final void s() {
        ObjectAnimator v0 = this.getBoxEnterAnim();
        v0.start();
        this.r();
    }

    public final void u() {
        if (this.a != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
            int v1 = ((IPlayerCore) v1).getCurrentVolume();
            0.setProgress(v1);
        }
    }

    // === Inner / Anonymous Class: MusicPlayerView$boxEnterAnim$2$a ===
    // Source file: SourceFile
    public final class MusicPlayerView$boxEnterAnim$2$a extends android.animation.AnimatorListenerAdapter {
        final com.kiyo.mobile.room.audio.widget.MusicPlayerView a;

        MusicPlayerView$boxEnterAnim$2$a(com.kiyo.mobile.room.audio.widget.MusicPlayerView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationStart(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.a.setVisibility(0);
        }

    }

    // === Inner / Anonymous Class: MusicPlayerView$boxExitAnim$2$a ===
    // Source file: SourceFile
    public final class MusicPlayerView$boxExitAnim$2$a extends android.animation.AnimatorListenerAdapter {
        final com.kiyo.mobile.room.audio.widget.MusicPlayerView a;

        MusicPlayerView$boxExitAnim$2$a(com.kiyo.mobile.room.audio.widget.MusicPlayerView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.onAnimationEnd(p0);
            this.a.setVisibility(8);
        }

    }
}
