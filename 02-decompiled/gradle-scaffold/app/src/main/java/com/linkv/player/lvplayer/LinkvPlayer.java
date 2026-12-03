package com.linkv.player.lvplayer;

import a.c;
import a.i;
import android.os.BaseBundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.linkv.player.IjkMediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

// Source file: SourceFile
public class LinkvPlayer {
    public static String TAG;
    public static com.linkv.player.lvplayer.LinkvConfig linkvCong;
    public static volatile boolean mIsLibLoaded;
    public a.c$c mErrorListener;
    public long mFirstFrameTime;
    public boolean mFirstVideoRender;
    public android.os.Handler mHandler;
    public android.view.SurfaceHolder mHolder;
    public a.c$d mInfoListener;
    public com.linkv.player.IjkMediaPlayer$f mInvokeListener;
    public java.util.concurrent.atomic.AtomicBoolean mIsError;
    public boolean mIsStoped;
    public a.c mMediaPlayer;
    public com.linkv.player.lvplayer.LinkvPlayer$OnErrorListener mOnErrorListener;
    public com.linkv.player.lvplayer.LinkvPlayer$OnPlayEventListener mOnPlayEventListener;
    public com.linkv.player.lvplayer.LinkvPlayer$OnQualityListener mOnQualityListener;
    public com.linkv.player.lvplayer.LinkvPlayer$OnVideoSizeChangedListener mOnVideoSizeChangedListener;
    public a.c$e mPreparedListener;
    public long mPreparedTime;
    public com.linkv.player.lvplayer.PlayQosInfo mQuality;
    public Runnable mRunTimeTick;
    public long mStartTime;
    public boolean mTimerTickStarted;
    public String mUrl;
    public a.c$h mVideoSizeChangeListener;
    public int mlatency;

    static {
        LinkvConfig v0 = new LinkvConfig();
        LinkvPlayer.linkvCong = v0;
        LinkvPlayer.mIsLibLoaded = 0;
    }

    public LinkvPlayer() {
        super();
        this.mMediaPlayer = 0;
        this.mUrl = 0;
        this.mFirstVideoRender = 0;
        this.mIsStoped = 0;
        this.mlatency = 0;
        this.mPreparedTime = 0;
        this.mFirstFrameTime = 0;
        PlayQosInfo v2 = new PlayQosInfo();
        this.mQuality = v2;
        Handler v2 = new Handler();
        this.mHandler = v2;
        this.mHolder = 0;
        this.mOnErrorListener = 0;
        this.mOnPlayEventListener = 0;
        this.mOnVideoSizeChangedListener = 0;
        this.mOnQualityListener = 0;
        AtomicBoolean v0 = new AtomicBoolean(0);
        this.mIsError = v0;
        this.mTimerTickStarted = 0;
        LinkvPlayer$1 v0 = new LinkvPlayer$1(this);
        this.mRunTimeTick = v0;
        LinkvPlayer$2 v0 = new LinkvPlayer$2(this);
        this.mPreparedListener = v0;
        LinkvPlayer$3 v0 = new LinkvPlayer$3(this);
        this.mInfoListener = v0;
        LinkvPlayer$4 v0 = new LinkvPlayer$4(this);
        this.mErrorListener = v0;
        LinkvPlayer$5 v0 = new LinkvPlayer$5(this);
        this.mVideoSizeChangeListener = v0;
        LinkvPlayer$6 v0 = new LinkvPlayer$6(this);
        this.mInvokeListener = v0;
    }

    public static a.c access$000(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mMediaPlayer;
    }

    public static com.linkv.player.lvplayer.LinkvPlayer$OnQualityListener access$100(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mOnQualityListener;
    }

    public static boolean access$1000(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mFirstVideoRender;
    }

    public static boolean access$1002(com.linkv.player.lvplayer.LinkvPlayer p0, boolean p1) {
        p0.mFirstVideoRender = p1;
        return p1;
    }

    public static com.linkv.player.lvplayer.PlayQosInfo access$1100(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mQuality;
    }

    public static com.linkv.player.lvplayer.LinkvPlayer$OnErrorListener access$1200(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mOnErrorListener;
    }

    public static com.linkv.player.lvplayer.LinkvPlayer$OnVideoSizeChangedListener access$1300(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mOnVideoSizeChangedListener;
    }

    public static int access$1402(com.linkv.player.lvplayer.LinkvPlayer p0, int p1) {
        p0.mlatency = p1;
        return p1;
    }

    public static Runnable access$200(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mRunTimeTick;
    }

    public static android.os.Handler access$300(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mHandler;
    }

    public static java.util.concurrent.atomic.AtomicBoolean access$400(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mIsError;
    }

    public static String access$500(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mUrl;
    }

    public static long access$602(com.linkv.player.lvplayer.LinkvPlayer p0, long p1) {
        p0.mPreparedTime = p1;
        return p1;
    }

    public static long access$700(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mStartTime;
    }

    public static com.linkv.player.lvplayer.LinkvPlayer$OnPlayEventListener access$800(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mOnPlayEventListener;
    }

    public static long access$900(com.linkv.player.lvplayer.LinkvPlayer p0) {
        return p0.mFirstFrameTime;
    }

    public static long access$902(com.linkv.player.lvplayer.LinkvPlayer p0, long p1) {
        p0.mFirstFrameTime = p1;
        return p1;
    }

    private void clearListener() {
        this.mOnErrorListener = 0;
        this.mOnPlayEventListener = 0;
        this.mOnVideoSizeChangedListener = 0;
        this.mOnQualityListener = 0;
    }

    private a.c createPlayer() {
        IjkMediaPlayer v0 = new IjkMediaPlayer();
        v0.setOption(4, "mediacodec", 0, v4);
        v0.setOption(4, "opensles", 0, v4);
        v0.setOption(4, "overlay-format", 842225234, v6);
        v0.setOption(4, "framedrop", 0, v4);
        v0.setOption(1, "http-detect-range-support", 0, v4);
        v0.setOption(4, "start-on-prepared", 1, v4);
        v0.setOption(4, "srt_probesize", ((long) LinkvPlayer.linkvCong.probeSize), v6);
        v0.setOption(4, "min_cache_duration", ((long) LinkvPlayer.linkvCong.startCacheDuration), v6);
        v0.setOption(4, "max_cache_duration", ((long) LinkvPlayer.linkvCong.maxCacheDuration), v6);
        v0.setOption(4, "soundtouch", 1, v4);
        return v0;
    }

    public static void initSDK(String p0, android.content.Context p1, Boolean p2) {
        boolean p0 = p2.booleanValue();
        if (p0 != 0) {
            IjkMediaPlayer.mIsInner = 1;
        }
        synchronized (LinkvPlayer.class) {
            try {
            }
            if (LinkvPlayer.mIsLibLoaded == 0) {
                try {
                    System.loadLibrary("linkvPlayer");
                    LinkvPlayer.mIsLibLoaded = 1;
                }
            }
        }
        IjkMediaPlayer.loadLibrariesOnce(0, p1);
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }
    }

    public static void setPlayConfig(com.linkv.player.lvplayer.LinkvConfig p0) {
        LinkvPlayer.linkvCong = p0;
    }

    private void startTimerTick() {
        if (this.mTimerTickStarted == 0) {
            this.mTimerTickStarted = 1;
            this.mHandler.removeCallbacks(this.mRunTimeTick);
            this.mHandler.postDelayed(this.mRunTimeTick, 100, v3);
        }
    }

    private void stopTimerTick() {
        this.mHandler.removeCallbacks(this.mRunTimeTick);
        this.mTimerTickStarted = 0;
    }

    public com.linkv.player.lvplayer.PlayQosInfo getPlayQuality() {
        if (this.mMediaPlayer != 0) {
            float v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoOutputFramesPerSecond();
            this.mQuality.vrndFps = ((double) v2);
            float v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoDecodeFramesPerSecond();
            this.mQuality.vdecFps = ((double) v2);
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getTcpSpeed();
            this.mQuality.vkbps = ((v2 * 8) / 1000);
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getSrtLossrate();
            this.mQuality.pktLostRate = v2;
            this.mQuality.delay = this.mlatency;
            this.mQuality.preparedTime = this.mPreparedTime;
            this.mQuality.firstFrameTime = this.mFirstFrameTime;
            int v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoWidth();
            this.mQuality.width = v2;
            int v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoHeight();
            this.mQuality.height = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getAudioCachedDuration();
            this.mQuality.aCacheTime = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getAudioCachedPackets();
            this.mQuality.aCachePkt = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getAudioPacketSize();
            this.mQuality.aCacheSize = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoCachedDuration();
            this.mQuality.vCacheTime = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoCachedPackets();
            this.mQuality.vCachePkt = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getVideoCachedBytes();
            this.mQuality.vCacheSize = v2;
            long v2 = ((IjkMediaPlayer) this.mMediaPlayer).getSrtPktRecvLossTotal();
            this.mQuality.pktRecvLossTotal = v2;
        }
        return this.mQuality;
    }

    public boolean isPlaying() {
        if (this.mMediaPlayer != 0) {
            boolean v0 = this.mMediaPlayer.isPlaying();
            return v0;
        }
        return 0;
    }

    public void pause() {
        if (this.mMediaPlayer != 0) {
            this.mMediaPlayer.pause();
        }
    }

    public void release() {
        if (this.mMediaPlayer != 0) {
            this.stop();
        }
        this.mHolder = 0;
        this.clearListener();
    }

    public void setDisplay(android.view.SurfaceHolder p0) {
        this.mHolder = p0;
        if (this.mMediaPlayer != 0) {
            this.mMediaPlayer.setDisplay(p0);
        }
    }

    public void setOnErrorListener(com.linkv.player.lvplayer.LinkvPlayer$OnErrorListener p0) {
        this.mOnErrorListener = p0;
    }

    public void setOnQualityListener(com.linkv.player.lvplayer.LinkvPlayer$OnQualityListener p0) {
        this.mOnQualityListener = p0;
    }

    public void setOnVideoSizeChangedListener(com.linkv.player.lvplayer.LinkvPlayer$OnVideoSizeChangedListener p0) {
        this.mOnVideoSizeChangedListener = p0;
    }

    public void setPlayEventListener(com.linkv.player.lvplayer.LinkvPlayer$OnPlayEventListener p0) {
        this.mOnPlayEventListener = p0;
    }

    public void start() {
        if (this.mMediaPlayer != 0) {
            this.mMediaPlayer.start();
        }
    }

    public void start(String p0) {
        this.mPreparedTime = 0;
        this.mFirstFrameTime = 0;
        this.mUrl = p0;
        if (this.mMediaPlayer != 0) {
            this.mQuality.clear();
            this.mMediaPlayer.stop();
            LinkvPlayer$CloseVideoRunnable p0 = new LinkvPlayer$CloseVideoRunnable(this.mMediaPlayer);
            this.mMediaPlayer = 0;
            Thread v0 = new Thread(p0, "closeVideo");
            v0.start();
        }
        long v0 = SystemClock.elapsedRealtime();
        this.mStartTime = v0;
        this.mFirstVideoRender = 0;
        c v0 = this.createPlayer();
        this.mMediaPlayer = v0;
        boolean v0 = this.mIsError.get();
        if (v0 != 0) {
            this.mMediaPlayer.setPlayWithSrt(0, LinkvPlayer.linkvCong.uid);
            this.mIsError.set(0);
        } else {
            this.mMediaPlayer.setPlayWithSrt(LinkvPlayer.linkvCong.useSCDN, LinkvPlayer.linkvCong.uid);
        }
        this.mMediaPlayer.setAudioStreamType(3);
        this.mMediaPlayer.setScreenOnWhilePlaying(1);
        try {
            this.mMediaPlayer.setDataSource(this.mUrl);
        }
        catch (IOException e) {
            e.printStackTrace();
            if (this.mHolder != 0) {
                this.mMediaPlayer.setDisplay(this.mHolder);
            }
            this.mMediaPlayer.setOnErrorListener(this.mErrorListener);
            this.mMediaPlayer.setOnInfoListener(this.mInfoListener);
            this.mMediaPlayer.setOnPreparedListener(this.mPreparedListener);
            this.mMediaPlayer.setOnVideoSizeChangedListener(this.mVideoSizeChangeListener);
            ((IjkMediaPlayer) this.mMediaPlayer).setOnNativeInvokeListener(this.mInvokeListener);
            this.startTimerTick();
            this.mMediaPlayer.prepareAsync();
        }
    }

    public void stop() {
        this.mIsStoped = 1;
        this.mQuality.clear();
        this.stopTimerTick();
        this.mHandler.removeCallbacksAndMessages(0);
        if (this.mMediaPlayer != 0) {
            this.mMediaPlayer.stop();
            LinkvPlayer$CloseVideoRunnable v0 = new LinkvPlayer$CloseVideoRunnable(this.mMediaPlayer);
            Thread v2 = new Thread(v0, "LinkvPlayer stop");
            v2.start();
        }
        this.mMediaPlayer = 0;
    }

    // === Inner / Anonymous Class: LinkvPlayer$1 ===
    // Source file: SourceFile
    public class LinkvPlayer$1 implements Runnable {
        public final com.linkv.player.lvplayer.LinkvPlayer this$0;

        public LinkvPlayer$1(com.linkv.player.lvplayer.LinkvPlayer p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            c v0 = LinkvPlayer.access$000(this.this$0);
            if (v0 != 0) {
                LinkvPlayer$OnQualityListener v0 = LinkvPlayer.access$100(this.this$0);
                if (v0 != 0) {
                    Handler v0 = LinkvPlayer.access$300(this.this$0);
                    Runnable v1 = LinkvPlayer.access$200(this.this$0);
                    v0.postDelayed(v1, 1000, v3);
                    AtomicBoolean v0 = LinkvPlayer.access$400(this.this$0);
                    boolean v0 = v0.get();
                    if (v0 != 0) {
                        String v1 = LinkvPlayer.access$500(this.this$0);
                        this.this$0.start(v1);
                    }
                    c v0 = LinkvPlayer.access$000(this.this$0);
                    boolean v0 = v0.isPlaying();
                    if (v0 != 0) {
                        LinkvPlayer$OnQualityListener v0 = LinkvPlayer.access$100(this.this$0);
                        PlayQosInfo v1 = this.this$0.getPlayQuality();
                        v0.onQulity(v1);
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$2 ===
    // Source file: SourceFile
    public class LinkvPlayer$2 implements a.c$e {
        public final com.linkv.player.lvplayer.LinkvPlayer this$0;

        public LinkvPlayer$2(com.linkv.player.lvplayer.LinkvPlayer p0) {
            this.this$0 = p0;
            super();
        }

        public void onPrepared(a.c p0) {
            long v0 = SystemClock.elapsedRealtime();
            long v2 = LinkvPlayer.access$700(this.this$0);
            LinkvPlayer.access$602(this.this$0, (v0 - v2), v1);
            LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
            if (p0 != 0) {
                LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                p0.onPlayEvent(0);
            }
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$3 ===
    // Source file: SourceFile
    public class LinkvPlayer$3 implements a.c$d {
        public final com.linkv.player.lvplayer.LinkvPlayer this$0;

        public LinkvPlayer$3(com.linkv.player.lvplayer.LinkvPlayer p0) {
            this.this$0 = p0;
            super();
        }

        public boolean onInfo(a.c p0, int p1, int p2) {
            if (p1 != 3) {
                if (p1 != 10002) {
                    if (p1 != 901) {
                        if (p1 != 902) {
                            if (p1 != 10101) {
                                if (p1 != 10102) {
                                    switch (p1) {
                                        case 700: /* branch -> @0x79 */ break;
                                        case 701: /* branch -> @0x55 */ break;
                                        case 702: /* branch -> @0x30 */ break;
                                        case 703: /* branch -> @0x2c */ break;
                                    }
                                    switch (p1) {
                                        case 800: /* branch -> @0x28 */ break;
                                        case 801: /* branch -> @0x24 */ break;
                                        case 802: /* branch -> @0x20 */ break;
                                    }
                                    boolean p0 = LinkvPlayer.access$1000(this.this$0);
                                    if (p0 != 0) {
                                    PlayQosInfo p0 = LinkvPlayer.access$1100(this.this$0);
                                    p0.bufferingEnd();
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    if (p0 != 0) {
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    p0.onPlayEvent(5);
                                    boolean p0 = LinkvPlayer.access$1000(this.this$0);
                                    if (p0 == 0) { /* -> :cond_cb */ }
                                    PlayQosInfo p0 = LinkvPlayer.access$1100(this.this$0);
                                    p0.bufferingStart();
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    if (p0 == 0) { /* -> :cond_cb */ }
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    p0.onPlayEvent(4);
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    if (p0 == 0) { /* -> :cond_cb */ }
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    p0.onPlayEvent(1);
                                    long v1 = SystemClock.elapsedRealtime();
                                    long v3 = LinkvPlayer.access$700(this.this$0);
                                    LinkvPlayer.access$902(this.this$0, (v1 - v3), v2);
                                    LinkvPlayer.access$1002(this.this$0, 1);
                                    LinkvPlayer.access$900(this.this$0);
                                    ((IjkMediaPlayer) p0).getSrtPktRecvLossTotal();
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    if (p0 == 0) { /* -> :cond_cb */ }
                                    LinkvPlayer$OnPlayEventListener p0 = LinkvPlayer.access$800(this.this$0);
                                    p0.onPlayEvent(2);
                                    }
                                    }
                                    return 1;
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$4 ===
    // Source file: SourceFile
    public class LinkvPlayer$4 implements a.c$c {
        public final com.linkv.player.lvplayer.LinkvPlayer this$0;

        public LinkvPlayer$4(com.linkv.player.lvplayer.LinkvPlayer p0) {
            this.this$0 = p0;
            super();
        }

        public boolean onError(a.c p0, int p1, int p2) {
            LinkvPlayer.access$500(this.this$0);
            if (p2 != -94) {
                if (p2 != -93) {
                    if (p2 != -65) {
                        if (p2 != -64) {
                            if (p2 != -55) {
                                if (p2 != -54) {
                                    if (p2 != -49) {
                                    if (p2 != -48) {
                                    if (p2 == -13) { /* -> :cond_80 */ }
                                    if (p2 == -12) { /* -> :cond_88 */ }
                                    if (p2 == -5) { /* -> :cond_7c */ }
                                    if (p2 == -4) { /* -> :cond_78 */ }
                                    if (p2 == -2) { /* -> :cond_90 */ }
                                    if (p2 == -1) { /* -> :cond_74 */ }
                                    switch (p2) {
                                        case -1482175992: /* branch -> @0x70 */ break;
                                        case -1482175736: /* branch -> @0x84 */ break;
                                        case -1414092869: /* branch -> @0x6c */ break;
                                        case -1330794744: /* branch -> @0x68 */ break;
                                        case -1094995529: /* branch -> @0x64 */ break;
                                        case -875574520: /* branch -> @0x70 */ break;
                                        case -858797304: /* branch -> @0x84 */ break;
                                        case -825242872: /* branch -> @0x84 */ break;
                                        case -808465656: /* branch -> @0x90 */ break;
                                        case -541478725: /* branch -> @0x60 */ break;
                                        case -113: /* branch -> @0x8c */ break;
                                        case -110: /* branch -> @0x5c */ break;
                                        case -107: /* branch -> @0x84 */ break;
                                        case -101: /* branch -> @0x5c */ break;
                                        case -99: /* branch -> @0x90 */ break;
                                        case -97: /* branch -> @0x90 */ break;
                                        case -88: /* branch -> @0x84 */ break;
                                        case -57: /* branch -> @0x58 */ break;
                                        case -51: /* branch -> @0x54 */ break;
                                        case -38: /* branch -> @0x84 */ break;
                                        case -32: /* branch -> @0x50 */ break;
                                        case -24: /* branch -> @0x90 */ break;
                                        case -22: /* branch -> @0x4c */ break;
                                        case -9: /* branch -> @0x90 */ break;
                                    }
                                    switch (p2) {
                                        case -105: /* branch -> @0x84 */ break;
                                        case -104: /* branch -> @0x84 */ break;
                                        case -103: /* branch -> @0x84 */ break;
                                    }
                                    switch (p2) {
                                        case -62: /* branch -> @0x48 */ break;
                                        case -61: /* branch -> @0x84 */ break;
                                        case -60: /* branch -> @0x5c */ break;
                                    }
                                    } else {
                                    }
                                    AtomicBoolean p1 = LinkvPlayer.access$400(this.this$0);
                                    p1.set(1);
                                    LinkvPlayer$OnErrorListener p1 = LinkvPlayer.access$1200(this.this$0);
                                    if (p1 != 0) {
                                    LinkvPlayer$OnErrorListener p1 = LinkvPlayer.access$1200(this.this$0);
                                    p1.onError(1001002);
                                    }
                                    return 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$5 ===
    // Source file: SourceFile
    public class LinkvPlayer$5 implements a.c$h {
        public final com.linkv.player.lvplayer.LinkvPlayer this$0;

        public LinkvPlayer$5(com.linkv.player.lvplayer.LinkvPlayer p0) {
            this.this$0 = p0;
            super();
        }

        public void onVideoSizeChanged(a.c p0, int p1, int p2, int p3, int p4) {
            LinkvPlayer$OnVideoSizeChangedListener p0 = LinkvPlayer.access$1300(this.this$0);
            if (p0 != 0) {
                LinkvPlayer$OnVideoSizeChangedListener p0 = LinkvPlayer.access$1300(this.this$0);
                p0.onVideoSizeChanged(p1, p2);
            }
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$6 ===
    // Source file: SourceFile
    public class LinkvPlayer$6 implements com.linkv.player.IjkMediaPlayer$f {
        public final com.linkv.player.lvplayer.LinkvPlayer this$0;

        public LinkvPlayer$6(com.linkv.player.lvplayer.LinkvPlayer p0) {
            this.this$0 = p0;
            super();
        }

        public boolean onNativeInvoke(int p0, android.os.Bundle p1) {
            if (p0 != 74752) {
            } else {
                if (p1 != 0) {
                    String p0 = p1.getString("info");
                    boolean p1 = TextUtils.isEmpty(p0);
                    if (p1 == 0) {
                        try {
                            JSONObject p1 = new JSONObject(p0);
                        }
                        try {
                            long p0 = p1.getLong("et");
                            long v0 = i.f();
                            if (Double.compare(v0, 0) > 0) {
                                if (Double.compare(p0, 0) > 0) {
                                    if (Double.compare((v0 - p0), 100000) < 0) {
                                    if (Double.compare((v0 - p0), 0) > 0) {
                                    LinkvPlayer.access$1402(this.this$0, ((int) (v0 - p0)));
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
                catch (JSONException e) {
                    catch (JSONException e) {
                        return 1;
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$CloseVideoRunnable ===
    // Source file: SourceFile
    public class LinkvPlayer$CloseVideoRunnable implements Runnable {
        public Runnable mCallback;
        public android.os.Handler mHandler;
        public a.c mMediaPlayer;

        public LinkvPlayer$CloseVideoRunnable(a.c p0) {
            super();
            this.mMediaPlayer = p0;
        }

        public void run() {
            this.mMediaPlayer.reset();
            this.mMediaPlayer.release();
            this.mMediaPlayer = 0;
        }

    }

    // === Inner / Anonymous Class: LinkvPlayer$OnErrorListener ===
    // Source file: SourceFile
    public abstract interface LinkvPlayer$OnErrorListener {
        public abstract void onError(int p0);

    }

    // === Inner / Anonymous Class: LinkvPlayer$OnPlayEventListener ===
    // Source file: SourceFile
    public abstract interface LinkvPlayer$OnPlayEventListener {
        public abstract void onPlayEvent(int p0);

    }

    // === Inner / Anonymous Class: LinkvPlayer$OnQualityListener ===
    // Source file: SourceFile
    public abstract interface LinkvPlayer$OnQualityListener {
        public abstract void onQulity(com.linkv.player.lvplayer.PlayQosInfo p0);

    }

    // === Inner / Anonymous Class: LinkvPlayer$OnVideoSizeChangedListener ===
    // Source file: SourceFile
    public abstract interface LinkvPlayer$OnVideoSizeChangedListener {
        public abstract void onVideoSizeChanged(int p0, int p1);

    }
}
