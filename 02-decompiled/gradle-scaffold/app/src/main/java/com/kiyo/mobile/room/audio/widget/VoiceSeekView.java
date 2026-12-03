package com.kiyo.mobile.room.audio.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetVoiceSeekViewBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class VoiceSeekView extends androidx.constraintlayout.widget.ConstraintLayout implements android.widget.SeekBar$OnSeekBarChangeListener {
    private com.tongdaxing.erban.databinding.LayoutWidgetVoiceSeekViewBinding a;

    public VoiceSeekView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VoiceSeekView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        Context p0 = this.getContext();
        LayoutInflater p0 = LayoutInflater.from(p0);
        ViewDataBinding p0 = g.h(p0, R.layout.layout_widget_voice_seek_view, this, 1);
        t.e(p0, "inflate(...)");
        this.a = ((LayoutWidgetVoiceSeekViewBinding) p0);
        if (((LayoutWidgetVoiceSeekViewBinding) p0) != 0) {
            if (((LayoutWidgetVoiceSeekViewBinding) p0).musicVoiceSeek != 0) {
                ((LayoutWidgetVoiceSeekViewBinding) p0).musicVoiceSeek.setOnSeekBarChangeListener(this);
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
            if (this.a.voiceSeek != 0) {
                this.a.voiceSeek.setOnSeekBarChangeListener(this);
            }
        }
        if (this.a != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            IBaseCore p2 = CoreManager.getCore(IPlayerCore.class);
            int p2 = ((IPlayerCore) p2).getCurrentRecordingVolume();
            0.setProgress(p2);
        }
        if (this.a != 0) {
        }
        VoiceSeekView$1 p0 = new VoiceSeekView$1(this);
        c.l(this.a.viewBackground, p0);
    }

    public VoiceSeekView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        if (this.a != 0) {
            if (this.a.musicVoiceSeek != 0) {
                this.a.musicVoiceSeek.setOnSeekBarChangeListener(0);
            }
        }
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

    public void onProgressChanged(android.widget.SeekBar p0, int p1, boolean p2) {
        t.f(p0, "seekBar");
        if (this.a != 0) {
        } else {
        }
        if (p0 == 0) {
            IBaseCore p0 = CoreManager.getCore(IPlayerCore.class);
            ((IPlayerCore) p0).seekVolume(p1);
            if (this.a != 0) {
            }
            if (this.a.musicVoiceNumber == 0) {
            } else {
                StringBuilder p0 = new StringBuilder();
                p0.append(p1);
                p0.append("%");
                String p0 = p0.toString();
                this.a.musicVoiceNumber.setText(p0);
                IBaseCore p0 = CoreManager.getCore(IPlayerCore.class);
                ((IPlayerCore) p0).seekRecordingVolume(p1);
                if (this.a != 0) {
                }
                if (this.a.voiceNumber == 0) {
                } else {
                    StringBuilder p0 = new StringBuilder();
                    p0.append(p1);
                    p0.append("%");
                    String p0 = p0.toString();
                    this.a.voiceNumber.setText(p0);
                }
            }
        }
    }

    public void onStartTrackingTouch(android.widget.SeekBar p0) {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p0) {
        return;
    }

}