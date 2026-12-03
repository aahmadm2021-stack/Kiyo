package com.linkv.player;

import a.a.a.i;
import a.a;
import a.b;
import a.e;
import a.f;
import a.g;
import a.h;
import a.i;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.linkv.player.annotations.AccessedByNative;
import com.linkv.player.annotations.CalledByNative;
import com.linkv.player.misc.IjkTrackInfo;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

// Source file: SourceFile
public final class IjkMediaPlayer extends a.a {
    public static final int FFP_PROPV_DECODER_AVCODEC;
    public static final int FFP_PROPV_DECODER_MEDIACODEC;
    public static final int FFP_PROPV_DECODER_UNKNOWN;
    public static final int FFP_PROPV_DECODER_VIDEOTOOLBOX;
    public static final int FFP_PROP_FLOAT_AUDIO_DECODE_FRAMES_PER_SECOND;
    public static final int FFP_PROP_FLOAT_AVDIFF;
    public static final int FFP_PROP_FLOAT_DROP_FRAME_COUNT;
    public static final int FFP_PROP_FLOAT_DROP_FRAME_RATE;
    public static final int FFP_PROP_FLOAT_PLAYBACK_RATE;
    public static final int FFP_PROP_INT64_ASYNC_STATISTIC_BUF_BACKWARDS;
    public static final int FFP_PROP_INT64_ASYNC_STATISTIC_BUF_CAPACITY;
    public static final int FFP_PROP_INT64_ASYNC_STATISTIC_BUF_FORWARDS;
    public static final int FFP_PROP_INT64_AUDIO_CACHED_BYTES;
    public static final int FFP_PROP_INT64_AUDIO_CACHED_DURATION;
    public static final int FFP_PROP_INT64_AUDIO_CACHED_PACKETS;
    public static final int FFP_PROP_INT64_AUDIO_DECODER;
    public static final int FFP_PROP_INT64_BIT_RATE;
    public static final int FFP_PROP_INT64_BYTE_RECT_TOTAL;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_COUNT_BYTES;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_FILE_FORWARDS;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_FILE_POS;
    public static final int FFP_PROP_INT64_CACHE_STATISTIC_PHYSICAL_POS;
    public static final int FFP_PROP_INT64_DECODER_CREATE_TIME;
    public static final int FFP_PROP_INT64_GOP;
    public static final int FFP_PROP_INT64_GOP_BITRATE;
    public static final int FFP_PROP_INT64_IMMEDIATE_RECONNECT;
    public static final int FFP_PROP_INT64_I_FRAME_INTERVAL;
    public static final int FFP_PROP_INT64_LATEST_SEEK_LOAD_DURATION;
    public static final int FFP_PROP_INT64_LOGICAL_FILE_SIZE;
    public static final int FFP_PROP_INT64_LOSS_RATE;
    public static final int FFP_PROP_INT64_PACKET_RECV_LOSS_TOTAL;
    public static final int FFP_PROP_INT64_PACKET_RECV_TOTAL;
    public static final int FFP_PROP_INT64_READ_APKT_ABANDON_NUM;
    public static final int FFP_PROP_INT64_READ_APKT_ABANDON_SIZE;
    public static final int FFP_PROP_INT64_READ_APKT_NUM;
    public static final int FFP_PROP_INT64_READ_APKT_SIZE;
    public static final int FFP_PROP_INT64_READ_EAGAIN;
    public static final int FFP_PROP_INT64_READ_LOOPS;
    public static final int FFP_PROP_INT64_READ_PKT_TRIES;
    public static final int FFP_PROP_INT64_READ_VPKT_ABANDON_NUM;
    public static final int FFP_PROP_INT64_READ_VPKT_ABANDON_SIZE;
    public static final int FFP_PROP_INT64_READ_VPKT_NUM;
    public static final int FFP_PROP_INT64_READ_VPKT_SIZE;
    public static final int FFP_PROP_INT64_RTT;
    public static final int FFP_PROP_INT64_SELECTED_AUDIO_STREAM;
    public static final int FFP_PROP_INT64_SELECTED_TIMEDTEXT_STREAM;
    public static final int FFP_PROP_INT64_SELECTED_VIDEO_STREAM;
    public static final int FFP_PROP_INT64_SEND_NAK_TOTAL;
    public static final int FFP_PROP_INT64_SHARE_CACHE_DATA;
    public static final int FFP_PROP_INT64_SRT_BITRATE;
    public static final int FFP_PROP_INT64_SRT_HANDSHAKE;
    public static final int FFP_PROP_INT64_TCP_SPEED;
    public static final int FFP_PROP_INT64_TRAFFIC_STATISTIC_BYTE_COUNT;
    public static final int FFP_PROP_INT64_VIDEO_BLK200;
    public static final int FFP_PROP_INT64_VIDEO_BLK600;
    public static final int FFP_PROP_INT64_VIDEO_CACHED_BYTES;
    public static final int FFP_PROP_INT64_VIDEO_CACHED_DURATION;
    public static final int FFP_PROP_INT64_VIDEO_CACHED_PACKETS;
    public static final int FFP_PROP_INT64_VIDEO_DECODER;
    public static final int IJK_LOG_DEBUG;
    public static final int IJK_LOG_DEFAULT;
    public static final int IJK_LOG_ERROR;
    public static final int IJK_LOG_FATAL;
    public static final int IJK_LOG_INFO;
    public static final int IJK_LOG_SILENT;
    public static final int IJK_LOG_UNKNOWN;
    public static final int IJK_LOG_VERBOSE;
    public static final int IJK_LOG_WARN;
    public static final int MEDIA_BUFFERING_UPDATE;
    public static final int MEDIA_ERROR;
    public static final int MEDIA_INFO;
    public static final int MEDIA_NOP;
    public static final int MEDIA_PLAYBACK_COMPLETE;
    public static final int MEDIA_PREPARED;
    public static final int MEDIA_SEEK_COMPLETE;
    public static final int MEDIA_SEI;
    public static final int MEDIA_SET_VIDEO_SAR;
    public static final int MEDIA_SET_VIDEO_SIZE;
    public static final int MEDIA_TIMED_TEXT;
    public static final int OPT_CATEGORY_CODEC;
    public static final int OPT_CATEGORY_FORMAT;
    public static final int OPT_CATEGORY_PLAYER;
    public static final int OPT_CATEGORY_SWS;
    public static final int PLAYER_FLAG_DROP_FRAME;
    public static final int PROP_FLOAT_VIDEO_DECODE_FRAMES_PER_SECOND;
    public static final int PROP_FLOAT_VIDEO_OUTPUT_FRAMES_PER_SECOND;
    public static final String SDKVersion;
    public static final int SDL_FCC_RV16;
    public static final int SDL_FCC_RV32;
    public static final int SDL_FCC_YV12;
    public static final String TAG;
    public static boolean isDetecting;
    public static long lastRequestTime;
    public static String mAppPackageName;
    public static String mAppVer;
    public static String mAppVersionName;
    public static String mBestAVCdecoder;
    public static String mBestIp;
    public static int mBufferingCheck;
    public static android.content.Context mContext;
    public static final String mDefaultDomain;
    public static final String mDefaultTemlate;
    public static final String mDefaultTestDomain;
    public static boolean mDelayChanged;
    public static int mDelayMS;
    public static int mDetectStatus;
    public static boolean mDownToSCDN;
    public static long mDuration;
    public static int mEndBufferingCache;
    public static int mHWdecode;
    public static final String[] mInnerHosts;
    public static java.util.ArrayList mIpList;
    public static boolean mIsInner;
    public static volatile boolean mIsLibLoaded;
    public static volatile boolean mIsNativeInitialized;
    public static int mMaxCache;
    public static int mMaxCacheDuration;
    public static int mMinCacheDuration;
    public static int mMinFrame;
    public static int mNetworkType;
    public static final String[] mOuterHosts;
    public static String mPktName;
    public static int mPlayFlag;
    public static int mProbesize;
    public static android.content.BroadcastReceiver mReceiver;
    public static int mReportInterval;
    public static int mReuseMux;
    public static String mTemplate;
    public static String mThirdPartyHost;
    public static java.util.concurrent.ThreadPoolExecutor mThreadPool;
    public static String mUid;
    public static boolean needRepord;
    public static String report_url;
    public static int requestInterval;
    public static final a.d sLocalLibLoader;
    public static String srt_template;
    public int lastError;
    public int mBlockCnt;
    public long mBlockDuration;
    public long mBlockStartTime;
    public String mDataSource;
    public long mDelay;
    public boolean mDelaySeted;
    public int mErrorCode;
    public com.linkv.player.IjkMediaPlayer$b mEventHandler;
    public long mFirstAudioFrame;
    public long mFirstBlockTime;
    public long mFirstPktTime;
    public long mFirstVideoFrame;
    public long mLastBlockReportTime;
    public long mLastBlockTime;
    @AccessedByNative
    public int mListenerContext;
    @AccessedByNative
    public long mNativeAndroidIO;
    @AccessedByNative
    public long mNativeMediaDataSource;
    @AccessedByNative
    public long mNativeMediaPlayer;
    @AccessedByNative
    public int mNativeSurfaceTexture;
    public com.linkv.player.IjkMediaPlayer$c mOnAudioDataOutputListener;
    public com.linkv.player.IjkMediaPlayer$d mOnControlMessageListener;
    public com.linkv.player.IjkMediaPlayer$e mOnMediaCodecSelectListener;
    public com.linkv.player.IjkMediaPlayer$f mOnNativeInvokeListener;
    public com.linkv.player.IjkMediaPlayer$g mOnVideoDataOutputListener;
    public int mPort;
    public long mPrepareDuration;
    public long mPrepareStartTick;
    public int mProtocol;
    public Runnable mRunTimeTick;
    public boolean mScreenOnWhilePlaying;
    public String mServerIp;
    public long mStartTime;
    public boolean mStayAwake;
    public String mStreamId;
    public android.view.SurfaceHolder mSurfaceHolder;
    public boolean mTimerTickStarted;
    public boolean mUseSrt;
    public int mVideoHeight;
    public int mVideoSarDen;
    public int mVideoSarNum;
    public int mVideoWidth;
    public android.os.PowerManager$WakeLock mWakeLock;

    static {
        String[] v0 = new String[]{"scdn.qa.multi.center.linkv.fun", "qa-multicenter-external-ibmsng01-lb-1895889-sng01.clb.appdomain.cloud", "qa-multicenter-external-ibmfra04-lb-1895889-fra04.clb.appdomain.cloud", "qa-multicenter-external-ibmwdc04-lb-1895889-wdc04.clb.appdomain.cloud"};
        IjkMediaPlayer.mInnerHosts = v0;
        String[] v0 = new String[]{"scdn.multi.center.linkv.fun", "multi-center-sng-lb-1895889-sng01.clb.appdomain.cloud", "multi-center-frk-lb-1895889-fra04.clb.appdomain.cloud", "multi-center-wdc-lb-1895889-wdc04.clb.appdomain.cloud", "multi-center-wdc06-lb-1895889-wdc06.clb.appdomain.cloud", "multi-center-frk02-lb-1895889-fra02.clb.appdomain.cloud"};
        IjkMediaPlayer.mOuterHosts = v0;
        IjkMediaPlayer.mMinFrame = 0;
        IjkMediaPlayer.mMinCacheDuration = 0;
        IjkMediaPlayer.mMaxCacheDuration = 0;
        IjkMediaPlayer.mDelayMS = 0;
        IjkMediaPlayer.mMaxCache = 0;
        IjkMediaPlayer.mDelayChanged = 0;
        IjkMediaPlayer.mProbesize = 0;
        IjkMediaPlayer.mBufferingCheck = 0;
        IjkMediaPlayer.mHWdecode = 0;
        IjkMediaPlayer.mEndBufferingCache = 0;
        IjkMediaPlayer.mReuseMux = 0;
        IjkMediaPlayer.mPlayFlag = 0;
        IjkMediaPlayer.mBestAVCdecoder = 0;
        IjkMediaPlayer.mDownToSCDN = 0;
        IjkMediaPlayer.mDuration = -1;
        IjkMediaPlayer$h v2 = new IjkMediaPlayer$h();
        IjkMediaPlayer.sLocalLibLoader = v2;
        IjkMediaPlayer.mIsLibLoaded = 0;
        i v2 = new i();
        IjkMediaPlayer.mReceiver = v2;
        IjkMediaPlayer.isDetecting = 0;
        IjkMediaPlayer.requestInterval = 0;
        IjkMediaPlayer.lastRequestTime = 0;
        IjkMediaPlayer.srt_template = 0;
        IjkMediaPlayer.report_url = 0;
        IjkMediaPlayer.needRepord = 1;
        ArrayList v1 = new ArrayList();
        IjkMediaPlayer.mIpList = v1;
        IjkMediaPlayer.mIsNativeInitialized = 0;
        IjkMediaPlayer.mReportInterval = 600000;
    }

    public IjkMediaPlayer() {
        super(IjkMediaPlayer.sLocalLibLoader);
    }

    public IjkMediaPlayer(a.d p0) {
        super();
        this.mWakeLock = 0;
        this.mUseSrt = 0;
        this.mProtocol = 0;
        this.mPort = 80;
        this.mPrepareStartTick = 0;
        this.mFirstVideoFrame = 0;
        this.mFirstPktTime = 0;
        this.mFirstBlockTime = 0;
        this.mLastBlockTime = 0;
        this.mLastBlockReportTime = 0;
        this.mBlockCnt = 0;
        this.mBlockDuration = 0;
        this.mBlockStartTime = 0;
        this.mDelaySeted = 0;
        this.mTimerTickStarted = 0;
        IjkMediaPlayer$k v0 = new IjkMediaPlayer$k(this);
        this.mRunTimeTick = v0;
        this.initPlayer(p0);
    }

    private native String _getAudioCodecInfo();

    public static native String _getBestIP();

    public static native String _getColorFormatName(int p0);

    public static native int _getDetectVer();

    public static native String _getIpByIndex(int p0);

    public static native int _getIpNum();

    private native int _getLoopCount();

    private native android.os.Bundle _getMediaMeta();

    private native float _getPropertyFloat(int p0, float p1);

    private native long _getPropertyLong(int p0, long p1);

    private native String _getVideoCodecInfo();

    public static native String _ipDetect(String p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7);

    public static native boolean _needIpDetect(boolean p0);

    private native void _pause();

    private native void _release();

    private native void _reset();

    private native void _setAndroidIOCallback(com.linkv.player.misc.IAndroidIO p0);

    public static native void _setBestIp(String p0);

    private native void _setDataSource(com.linkv.player.misc.IMediaDataSource p0);

    private native void _setDataSource(String p0, String[] p1, String[] p2);

    private native void _setDataSourceFd(int p0);

    private native void _setFrameAtTime(String p0, long p1, long p2, int p3, int p4);

    private native void _setLoopCount(int p0);

    private native void _setOption(int p0, String p1, long p2);

    private native void _setOption(int p0, String p1, String p2);

    private native void _setPropertyFloat(int p0, float p1);

    private native void _setPropertyLong(int p0, long p1);

    private native void _setStreamSelected(int p0, boolean p1);

    private native void _setVideoSurface(android.view.Surface p0);

    private native void _start();

    private native void _stop();

    public static java.util.concurrent.ThreadPoolExecutor access$000() {
        return IjkMediaPlayer.mThreadPool;
    }

    public static void access$100() {
        IjkMediaPlayer.updateNetwork();
    }

    public static boolean access$1000() {
        return IjkMediaPlayer.mIsInner;
    }

    public static String access$1100() {
        return IjkMediaPlayer.srt_template;
    }

    public static String access$1102(String p0) {
        IjkMediaPlayer.srt_template = p0;
        return p0;
    }

    public static int access$1200() {
        return IjkMediaPlayer.requestInterval;
    }

    public static int access$1202(int p0) {
        IjkMediaPlayer.requestInterval = p0;
        return p0;
    }

    public static String access$1300() {
        return IjkMediaPlayer.mTemplate;
    }

    public static String access$1302(String p0) {
        IjkMediaPlayer.mTemplate = p0;
        return p0;
    }

    public static android.content.Context access$1400() {
        return IjkMediaPlayer.mContext;
    }

    public static boolean access$1502(boolean p0) {
        IjkMediaPlayer.needRepord = p0;
        return p0;
    }

    public static int access$1600() {
        return IjkMediaPlayer.mReportInterval;
    }

    public static int access$1602(int p0) {
        IjkMediaPlayer.mReportInterval = p0;
        return p0;
    }

    public static String access$1700() {
        return IjkMediaPlayer.report_url;
    }

    public static String access$1702(String p0) {
        IjkMediaPlayer.report_url = p0;
        return p0;
    }

    public static int access$1802(int p0) {
        IjkMediaPlayer.mHWdecode = p0;
        return p0;
    }

    public static String access$1902(String p0) {
        IjkMediaPlayer.mThirdPartyHost = p0;
        return p0;
    }

    public static int access$2002(int p0) {
        IjkMediaPlayer.mMinFrame = p0;
        return p0;
    }

    public static boolean access$202(boolean p0) {
        IjkMediaPlayer.isDetecting = p0;
        return p0;
    }

    public static int access$2102(int p0) {
        IjkMediaPlayer.mMinCacheDuration = p0;
        return p0;
    }

    public static int access$2202(int p0) {
        IjkMediaPlayer.mMaxCacheDuration = p0;
        return p0;
    }

    public static int access$2302(int p0) {
        IjkMediaPlayer.mDelayMS = p0;
        return p0;
    }

    public static boolean access$2402(boolean p0) {
        IjkMediaPlayer.mDelayChanged = p0;
        return p0;
    }

    public static int access$2502(int p0) {
        IjkMediaPlayer.mMaxCache = p0;
        return p0;
    }

    public static int access$2602(int p0) {
        IjkMediaPlayer.mProbesize = p0;
        return p0;
    }

    public static int access$2702(int p0) {
        IjkMediaPlayer.mBufferingCheck = p0;
        return p0;
    }

    public static int access$2802(int p0) {
        IjkMediaPlayer.mEndBufferingCache = p0;
        return p0;
    }

    public static int access$2900() {
        return IjkMediaPlayer.mReuseMux;
    }

    public static int access$2902(int p0) {
        IjkMediaPlayer.mReuseMux = p0;
        return p0;
    }

    public static java.util.ArrayList access$300() {
        return IjkMediaPlayer.mIpList;
    }

    public static int access$3000() {
        return IjkMediaPlayer.mPlayFlag;
    }

    public static int access$3002(int p0) {
        IjkMediaPlayer.mPlayFlag = p0;
        return p0;
    }

    public static boolean access$3100() {
        return IjkMediaPlayer.mDownToSCDN;
    }

    public static boolean access$3102(boolean p0) {
        IjkMediaPlayer.mDownToSCDN = p0;
        return p0;
    }

    public static String access$3200() {
        return IjkMediaPlayer.mBestIp;
    }

    public static String access$3202(String p0) {
        IjkMediaPlayer.mBestIp = p0;
        return p0;
    }

    public static void access$3300(com.linkv.player.IjkMediaPlayer p0, int p1) {
        p0.reportQuality(p1);
    }

    public static Runnable access$3400(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mRunTimeTick;
    }

    public static com.linkv.player.IjkMediaPlayer$b access$3500(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mEventHandler;
    }

    public static long access$3600(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mNativeMediaPlayer;
    }

    public static String access$3700() {
        return IjkMediaPlayer.TAG;
    }

    public static long access$3802(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mPrepareDuration = p1;
        return p1;
    }

    public static long access$3900(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mPrepareStartTick;
    }

    public static String[] access$400() {
        return IjkMediaPlayer.mInnerHosts;
    }

    public static void access$4000(com.linkv.player.IjkMediaPlayer p0, boolean p1) {
        p0.stayAwake(p1);
    }

    public static long access$4100() {
        return IjkMediaPlayer.mDuration;
    }

    public static long access$4102(long p0) {
        IjkMediaPlayer.mDuration = p0;
        return p0;
    }

    public static int access$4200(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mVideoWidth;
    }

    public static int access$4202(com.linkv.player.IjkMediaPlayer p0, int p1) {
        p0.mVideoWidth = p1;
        return p1;
    }

    public static int access$4300(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mVideoHeight;
    }

    public static int access$4302(com.linkv.player.IjkMediaPlayer p0, int p1) {
        p0.mVideoHeight = p1;
        return p1;
    }

    public static int access$4400(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mVideoSarNum;
    }

    public static int access$4402(com.linkv.player.IjkMediaPlayer p0, int p1) {
        p0.mVideoSarNum = p1;
        return p1;
    }

    public static int access$4500(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mVideoSarDen;
    }

    public static int access$4502(com.linkv.player.IjkMediaPlayer p0, int p1) {
        p0.mVideoSarDen = p1;
        return p1;
    }

    public static int access$4602(com.linkv.player.IjkMediaPlayer p0, int p1) {
        p0.mErrorCode = p1;
        return p1;
    }

    public static long access$4700(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mFirstVideoFrame;
    }

    public static long access$4702(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mFirstVideoFrame = p1;
        return p1;
    }

    public static long access$4802(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mFirstAudioFrame = p1;
        return p1;
    }

    public static int access$4908(com.linkv.player.IjkMediaPlayer p0) {
        p0.mBlockCnt = (p0.mBlockCnt + 1);
        return p0.mBlockCnt;
    }

    public static String[] access$500() {
        return IjkMediaPlayer.mOuterHosts;
    }

    public static long access$5000(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mBlockStartTime;
    }

    public static long access$5002(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mBlockStartTime = p1;
        return p1;
    }

    public static long access$5100(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mLastBlockTime;
    }

    public static long access$5102(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mLastBlockTime = p1;
        return p1;
    }

    public static long access$5200(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mFirstBlockTime;
    }

    public static long access$5202(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mFirstBlockTime = p1;
        return p1;
    }

    public static long access$5300(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mBlockDuration;
    }

    public static long access$5302(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mBlockDuration = p1;
        return p1;
    }

    public static long access$5402(com.linkv.player.IjkMediaPlayer p0, long p1) {
        p0.mDelay = p1;
        return p1;
    }

    public static com.linkv.player.IjkMediaPlayer$f access$5500(com.linkv.player.IjkMediaPlayer p0) {
        return p0.mOnNativeInvokeListener;
    }

    public static String access$5600() {
        return IjkMediaPlayer.mBestAVCdecoder;
    }

    public static String access$5602(String p0) {
        IjkMediaPlayer.mBestAVCdecoder = p0;
        return p0;
    }

    public static int access$600() {
        return IjkMediaPlayer.mDetectStatus;
    }

    public static int access$602(int p0) {
        IjkMediaPlayer.mDetectStatus = p0;
        return p0;
    }

    public static String access$700() {
        return IjkMediaPlayer.mPktName;
    }

    public static String access$702(String p0) {
        IjkMediaPlayer.mPktName = p0;
        return p0;
    }

    public static String access$800() {
        return IjkMediaPlayer.mAppVer;
    }

    public static String access$802(String p0) {
        IjkMediaPlayer.mAppVer = p0;
        return p0;
    }

    public static String access$900() {
        return IjkMediaPlayer.mUid;
    }

    public static boolean downToScdn() {
        return IjkMediaPlayer.mDownToSCDN;
    }

    public static String getAppPackage() {
        if (IjkMediaPlayer.mAppPackageName != 0) {
            boolean v0 = IjkMediaPlayer.mAppPackageName.isEmpty();
            if (v0 == 0) {
                return IjkMediaPlayer.mAppPackageName;
            }
        }
        if (IjkMediaPlayer.mContext == 0) {
            return 0;
        }
        try {
            PackageManager v2 = IjkMediaPlayer.mContext.getPackageManager();
            if (v2 == 0) {
                return 0;
            }
            String v0 = IjkMediaPlayer.mContext.getPackageName();
            PackageInfo v0 = v2.getPackageInfo(v0, 0);
            if (v0 != 0) {
                IjkMediaPlayer.mAppPackageName = v0.packageName;
            }
            catch (Throwable e) {
                e.printStackTrace();
                catch (Exception e) {
                    e.printStackTrace();
                    catch (PackageManager$NameNotFoundException e) {
                        e.printStackTrace();
                        return IjkMediaPlayer.mAppPackageName;
                    }
                }
            }
        }
    }

    public static String getAppVersionName() {
        if (IjkMediaPlayer.mAppVersionName != 0) {
            boolean v0 = IjkMediaPlayer.mAppVersionName.isEmpty();
            if (v0 == 0) {
                return IjkMediaPlayer.mAppVersionName;
            }
        }
        if (IjkMediaPlayer.mContext == 0) {
            return 0;
        }
        try {
            PackageManager v2 = IjkMediaPlayer.mContext.getPackageManager();
            if (v2 == 0) {
                return 0;
            }
            String v0 = IjkMediaPlayer.mContext.getPackageName();
            PackageInfo v0 = v2.getPackageInfo(v0, 0);
            if (v0 != 0) {
                IjkMediaPlayer.mAppVersionName = v0.versionName;
            }
            catch (Throwable e) {
                e.printStackTrace();
                catch (Exception e) {
                    e.printStackTrace();
                    catch (PackageManager$NameNotFoundException e) {
                        e.printStackTrace();
                        return IjkMediaPlayer.mAppVersionName;
                    }
                }
            }
        }
    }

    public static String getBestIp() {
        return IjkMediaPlayer.mBestIp;
    }

    public static String getColorFormatName(int p0) {
        String p0 = IjkMediaPlayer._getColorFormatName(p0);
        return p0;
    }

    public static String getSrtTemplate() {
        return IjkMediaPlayer.mTemplate;
    }

    public static void initNativeOnce() {
        synchronized (IjkMediaPlayer.class) {
            try {
                if (IjkMediaPlayer.mIsNativeInitialized == 0) {
                    IjkMediaPlayer.native_init();
                    IjkMediaPlayer.mIsNativeInitialized = 1;
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private void initPlayer(a.d p0) {
        IjkMediaPlayer.loadLibrariesOnce(p0, IjkMediaPlayer.mContext);
        IjkMediaPlayer.initNativeOnce();
        Looper p0 = Looper.myLooper();
        if (p0 != 0) {
            IjkMediaPlayer$b v0 = new IjkMediaPlayer$b(this, p0);
            this.mEventHandler = v0;
        } else {
            Looper p0 = Looper.getMainLooper();
            if (p0 != 0) {
                IjkMediaPlayer$b v0 = new IjkMediaPlayer$b(this, p0);
                this.mEventHandler = v0;
            } else {
                this.mEventHandler = 0;
            }
        }
        WeakReference p0 = new WeakReference(this);
        this.native_setup(p0);
    }

    public static void ipDetect(boolean p0, boolean p1) {
        synchronized (IjkMediaPlayer.class) {
            if (p1 == 0) {
                try {
                    if (IjkMediaPlayer.requestInterval != 0) {
                        long v1 = SystemClock.elapsedRealtime();
                    }
                    if (Double.compare((v1 - IjkMediaPlayer.lastRequestTime), ((long) IjkMediaPlayer.requestInterval)) < 0) {
                        return;
                    }
                }
            }
            try {
                long v1 = SystemClock.elapsedRealtime();
                IjkMediaPlayer.lastRequestTime = v1;
                if (IjkMediaPlayer.isDetecting == 0) {
                    if (IjkMediaPlayer.mThreadPool == 0) {
                    } else {
                        IjkMediaPlayer$i v2 = new IjkMediaPlayer$i(p0, p1);
                        IjkMediaPlayer.mThreadPool.execute(v2);
                    }
                    return;
                }
            }
        }
        return;
        catch (Throwable e) {
            catch (Throwable e) {
            }
            throw e;
        }
    }

    public static void loadLibrariesOnce(a.d p0, android.content.Context p1) {
        synchronized (IjkMediaPlayer.class) {
            try {
                if (IjkMediaPlayer.mIsLibLoaded == 0) {
                    IjkMediaPlayer.mContext = p1;
                    IjkMediaPlayer.mIsLibLoaded = 1;
                    i.i();
                }
                try {
                    SharedPreferences p1 = p1.getSharedPreferences("scdn", 0);
                }
                try {
                    String v1 = p1.getString("ip", 0);
                    IjkMediaPlayer.mBestIp = v1;
                }
                try {
                    String v1 = p1.getString("template", 0);
                    IjkMediaPlayer.mTemplate = v1;
                }
                try {
                    String p1 = p1.getString("uid", 0);
                    IjkMediaPlayer.mUid = p1;
                    if (IjkMediaPlayer.mThreadPool == 0) {
                        ArrayBlockingQueue v9 = new ArrayBlockingQueue(20);
                        ThreadFactory v10 = Executors.defaultThreadFactory();
                        ThreadPoolExecutor$DiscardPolicy v11 = new ThreadPoolExecutor$DiscardPolicy();
                        new ThreadPoolExecutor().<init>(2, 5, 60, v7, TimeUnit.SECONDS, v9, v10, v11);
                        IjkMediaPlayer.mThreadPool = new ThreadPoolExecutor();
                        new ThreadPoolExecutor().allowCoreThreadTimeOut(1);
                    }
                    IntentFilter p0 = new IntentFilter();
                }
                try {
                    p0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    IjkMediaPlayer.mContext.registerReceiver(IjkMediaPlayer.mReceiver, p0);
                    IjkMediaPlayer.ipDetect(IjkMediaPlayer.mIsInner, 0);
                    b p0 = b.e();
                    b p0 = b.e();
                    b p0 = b.e();
                    b p0 = b.e();
                    b p0 = b.e();
                    b p0 = b.e();
                }
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                }
                            }
                            throw e;
                        }
                    }
                }
            }
        }
    }

    private native void native_finalize();

    public static native void native_init();

    private native void native_message_loop(Object p0);

    public static native void native_profileBegin(String p0);

    public static native void native_profileEnd();

    public static native void native_setLogLevel(int p0);

    private native void native_setup(Object p0);

    @CalledByNative
    public static void onAudioDataOutput(Object p0, int p1, int p2, java.nio.ByteBuffer p3, int p4) {
        if (p0 != 0) {
            if ((p0 instanceof WeakReference) != 0) {
                Object p0 = ((WeakReference) p0).get();
                if (((IjkMediaPlayer) p0) != 0) {
                    return;
                }
                IllegalStateException p0 = new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
                throw p0;
            }
        }
        IllegalStateException p0 = new IllegalStateException("<null weakThiz>.onAudioDataOutput()");
        throw p0;
    }

    @CalledByNative
    public static boolean onNativeInvoke(Object p0, int p1, android.os.Bundle p2) {
        if (p0 != 0) {
            if ((p0 instanceof WeakReference) != 0) {
                Object p0 = ((WeakReference) p0).get();
                if (((IjkMediaPlayer) p0) != 0) {
                    if (Double.compare(((IjkMediaPlayer) p0).mFirstPktTime, 0) == 0) {
                        if (p1 == 74244) {
                            long v1 = SystemClock.elapsedRealtime();
                            ((IjkMediaPlayer) p0).mFirstPktTime = (v1 - ((IjkMediaPlayer) p0).mPrepareStartTick);
                        }
                    }
                    if (((IjkMediaPlayer) p0).mOnNativeInvokeListener != 0) {
                        boolean v0 = ((IjkMediaPlayer) p0).mOnNativeInvokeListener.onNativeInvoke(p1, p2);
                        if (v0 != 0) {
                            if (p1 == 74497) {
                                String p1 = p2.getString("ip", "");
                                ((IjkMediaPlayer) p0).mServerIp = p1;
                            }
                            return 1;
                        }
                    }
                    return 0;
                }
                IllegalStateException p0 = new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
                throw p0;
            }
        }
        IllegalStateException p0 = new IllegalStateException("<null weakThiz>.onNativeInvoke()");
        throw p0;
    }

    @CalledByNative
    public static String onSelectCodec(Object p0, String p1, int p2, int p3) {
        if (p0 != 0) {
            if ((p0 instanceof WeakReference) == 0) {
            } else {
                Object p0 = ((WeakReference) p0).get();
                if (((IjkMediaPlayer) p0) == 0) {
                    return 0;
                }
                if (((IjkMediaPlayer) p0).mOnMediaCodecSelectListener == 0) {
                }
                String p0 = ((IjkMediaPlayer$a) IjkMediaPlayer$a.a).a(((IjkMediaPlayer) p0), p1, p2, p3);
                return p0;
            }
        }
        return ((IjkMediaPlayer$a) IjkMediaPlayer$a.a);
    }

    @CalledByNative
    public static void onVideoDataOutput(Object p0, int p1, int p2, int p3, java.nio.ByteBuffer p4, int p5) {
        if (p0 != 0) {
            if ((p0 instanceof WeakReference) != 0) {
                Object p0 = ((WeakReference) p0).get();
                if (((IjkMediaPlayer) p0) != 0) {
                    return;
                }
                IllegalStateException p0 = new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
                throw p0;
            }
        }
        IllegalStateException p0 = new IllegalStateException("<null weakThiz>.onVideoDataOutput()");
        throw p0;
    }

    @CalledByNative
    public static void postEventFromNative(Object p0, int p1, int p2, int p3, Object p4) {
        if (p0 == 0) {
            return;
        }
        Object p0 = ((WeakReference) p0).get();
        if (((IjkMediaPlayer) p0) == 0) {
            return;
        }
        if (p1 == 200) {
            if (p2 == 2) {
                ((IjkMediaPlayer) p0).start();
            }
        }
        if (((IjkMediaPlayer) p0).mEventHandler != 0) {
            Message p1 = ((IjkMediaPlayer) p0).mEventHandler.obtainMessage(p1, p2, p3, p4);
            ((IjkMediaPlayer) p0).mEventHandler.sendMessage(p1);
        }
    }

    private void reportQuality(int p0) {
        if (IjkMediaPlayer.needRepord == 0) {
            return;
        }
        if (p0 == 2) {
            long v5 = SystemClock.elapsedRealtime();
            if (Double.compare((v5 - this.mLastBlockReportTime), 1000) < 0) {
                return;
            }
            long v5 = SystemClock.elapsedRealtime();
            this.mLastBlockReportTime = v5;
        }
        JSONObject v2 = new JSONObject();
        try {
            if (IjkMediaPlayer.mContext != 0) {
                if (IjkMediaPlayer.mPktName == 0) {
                    if (IjkMediaPlayer.mAppVer == 0) {
                        String v5 = IjkMediaPlayer.getAppPackage();
                        IjkMediaPlayer.mPktName = v5;
                        String v5 = IjkMediaPlayer.getAppVersionName();
                        IjkMediaPlayer.mAppVer = v5;
                    }
                }
            }
            try {
                v2.put("bundleId", IjkMediaPlayer.mPktName);
            }
            try {
                v2.put("appVer", IjkMediaPlayer.mAppVer);
            }
            try {
                v2.put("network", IjkMediaPlayer.mNetworkType);
            }
        }
        try {
            v2.put("log_type", "liveme_video_scdn_live_client");
        }
        try {
            long v6 = i.f();
            v2.put("event_time", (v6 / 1000), this.mLastBlockReportTime);
        }
        try {
            v2.put("type", p0);
        }
        try {
            v2.put("protocol", this.mProtocol);
        }
        try {
            v2.put("os", 0);
        }
        try {
            v2.put("sdkver", "1.1.8");
        }
        try {
            v2.put("model", Build.MODEL);
        }
        try {
            v2.put("serverIp", this.mServerIp);
        }
        try {
            v2.put("port", this.mPort);
        }
        try {
            v2.put("detectStat", IjkMediaPlayer.mDetectStatus);
        }
        try {
            v2.put("startTime", this.mStartTime, v8);
        }
        try {
            long v7 = i.f();
            v2.put("reportTime", v7, v8);
        }
        if (IjkMediaPlayer.mUid != 0) {
            try {
                v2.put("uid", IjkMediaPlayer.mUid);
            }
        }
        try {
            v2.put("width", this.mVideoWidth);
        }
        try {
            v2.put("height", this.mVideoHeight);
        }
        try {
            v2.put("firstPkt", this.mFirstPktTime, v8);
        }
        try {
            v2.put("prepared", this.mPrepareDuration, v8);
        }
        try {
            v2.put("firstVideoFrame", this.mFirstVideoFrame, v8);
        }
        try {
            v2.put("firstAudioFrame", this.mFirstAudioFrame, v8);
        }
        if (this.lastError != -1) {
            try {
                v2.put("lastError", this.lastError);
            }
            long v7 = this.getVideoCachedDuration();
            long v9 = this.getAudioCachedDuration();
            long v11 = this.getVideoCachedPackets();
            long v13 = this.getAudioCachedPackets();
            float v15 = this._getPropertyFloat(10005, 0);
            long v19 = this.getTcpSpeed();
            float v7 = this.getVideoOutputFramesPerSecond();
            float v8 = this._getPropertyFloat(10008, 0);
            long v3 = this.getSrtRtt();
            long v7 = this.getSrtPktRecvLossTotal();
            long v5 = this.getSrtLossrate();
            long v28 = SystemClock.elapsedRealtime();
            long v7 = this._getPropertyLong(21019, 0, ((long) (v15 * 1148846080)));
            long v35 = this._getPropertyLong(20003, 0, ((long) (v15 * 1148846080)));
            long v7 = this._getPropertyLong(21020, 0, ((long) (v15 * 1148846080)));
            if (Double.compare(v35, 2) == 0) {
            } else {
            }
            if (p0 != 0) {
                long v3 = this._getPropertyLong(21021, 0, ((long) (v15 * 1148846080)));
                long v9 = this._getPropertyLong(21022, 0, ((long) (v15 * 1148846080)));
                long v11 = this._getPropertyLong(21023, 0, ((long) (v15 * 1148846080)));
            }
            try {
                v2.put("gop", v3, (IjkMediaPlayer.mHWdecode << 1));
            }
            try {
                v2.put("interval", v9, v10);
            }
            try {
                v2.put("gopBitrate", v11, v12);
            } else {
            }
            if (p0 == 3) {
                long v9 = this._getPropertyLong(21024, 0, "gop");
                long v11 = this._getPropertyLong(21025, 0, "gop");
            }
            try {
                v2.put("vBlk200", v9, v10);
            }
            try {
                v2.put("vBlk600", v11, v12);
            }
        }
        if (Double.compare(this.mFirstVideoFrame, 0) > 0) {
            try {
                v2.put("decoder", IjkMediaPlayer.mHWdecode);
            }
        }
        if (Double.compare(v35, 2) == 0) {
            try {
                v2.put("decCreate", v7, ((int) v8));
            }
        }
        try {
            b v4 = b.e();
            v2.put("cpu", v4.g);
        }
        try {
            v2.put("systemVer", Build$VERSION.RELEASE);
        }
        try {
            b v4 = b.e();
            v2.put("arch", v4.e);
        }
        try {
            b v4 = b.e();
            if ((v4.f & 512) != 0) {
            } else {
            }
            v2.put("neon", 0);
        }
        try {
            v2.put("aCachePkt", v13, v14);
        }
        try {
            v2.put("vCachePkt", v11, 0);
        }
        try {
            v2.put("aCacheDuration", v9, 0);
        }
        try {
            v2.put("vCacheDuration", v7, 0);
        }
        try {
            v2.put("rtt", v3, 0);
        }
        try {
            v2.put("lossPkt", v7, 0);
        }
        try {
            v2.put("lossRate", v5, 0);
        }
        try {
            v2.put("delay", this.mDelay, 0);
        }
        try {
            v2.put("blkCnt", this.mBlockCnt);
        }
        try {
            v2.put("blkDuration", this.mBlockDuration, 0);
        }
        try {
            v2.put("bitrate", ((v19 * 8) / 1000), 0);
        }
        try {
            v2.put("avDiff", ((long) (v15 * 1148846080)), 0);
        }
        try {
            v2.put("vfps", ((int) v7));
        }
        try {
            v2.put("afps", ((int) v8));
        }
        try {
            v2.put("playTime", (v28 - this.mPrepareStartTick), 0);
        }
        try {
            v2.put("fristBlockTime", this.mFirstBlockTime, 0);
        }
        try {
            v2.put("lastBlockTime", this.mLastBlockTime, 0);
        }
        try {
            v2.put("playPath", this.mDataSource);
        }
        try {
            v2.put("streamId", this.mStreamId);
        }
        try {
            v2.put("errorCode", this.mErrorCode);
        }
        try {
            v2.put("dropFrame", v7, 0);
            if (p0 == 0) {
                Bundle v0 = this.getMediaMeta();
                if (v0 == 0) {
                } else {
                    f v0 = f.c(v0);
                    if (v0 != 0) {
                        if (v0.b == 0) {
                        } else {
                            long v4 = this.getTrafficStatisticByteCount();
                            long v9 = this._getPropertyLong(21018, 0, ((int) v8));
                            if (Double.compare((this.mFirstVideoFrame - v9), 0) != 0) {
                            } else {
                            }
                        }
                        try {
                            v2.put("receiveKB", ((v4 / 8) / 1000), 0);
                        }
                        try {
                            v2.put("profile", v0.c.e);
                        }
                        try {
                            v2.put("level", v0.c.f);
                        }
                        try {
                            v2.put("handshake", v9, v10);
                        }
                        try {
                            v2.put("firstBitrate", -1, 0);
                        }
                    }
                }
            }
        }
        v2.toString();
        if (IjkMediaPlayer.mThreadPool != 0) {
            IjkMediaPlayer$j v3 = new IjkMediaPlayer$j(this, v2);
            IjkMediaPlayer.mThreadPool.execute(v3);
        }
        return;
        catch (Exception e) {
            catch (Exception e) {
                catch (Exception e) {
                    catch (Exception e) {
                        catch (Exception e) {
                            catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                e.toString();
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void setDataSource(java.io.FileDescriptor p0, long p1, long p2) {
        this.setDataSource(p0);
    }

    public static void setInner(boolean p0) {
        IjkMediaPlayer.mIsInner = p0;
    }

    private void startTimerTick() {
        if (IjkMediaPlayer.needRepord == 0) {
            return;
        }
        if (this.mTimerTickStarted == 0) {
            this.mTimerTickStarted = 1;
            this.mEventHandler.removeCallbacks(this.mRunTimeTick);
            this.mEventHandler.postDelayed(this.mRunTimeTick, ((long) IjkMediaPlayer.mReportInterval), v3);
        }
    }

    @SuppressLint({"Wakelock"})
    private void stayAwake(boolean p0) {
        if (this.mWakeLock != 0) {
            if (p0 != 0) {
                boolean v0 = this.mWakeLock.isHeld();
                if (v0 == 0) {
                    this.mWakeLock.acquire();
                } else {
                    if (p0 == 0) {
                        boolean v0 = this.mWakeLock.isHeld();
                        if (v0 != 0) {
                            this.mWakeLock.release();
                        }
                    }
                }
                this.mStayAwake = p0;
                this.updateSurfaceScreenOn();
            }
        }
    }

    private void stopTimerTick() {
        this.mEventHandler.removeCallbacks(this.mRunTimeTick);
        this.mTimerTickStarted = 0;
    }

    public static void updateNetwork() {
        if (IjkMediaPlayer.mContext != 0) {
            Object v0 = IjkMediaPlayer.mContext.getSystemService("connectivity");
            if (((ConnectivityManager) v0) == 0) {
                return;
            }
            NetworkInfo v0 = ((ConnectivityManager) v0).getActiveNetworkInfo();
            if (v0 != 0) {
                boolean v1 = v0.isConnected();
                if (v1 == 0) {
                } else {
                    int v0 = v0.getType();
                    if (v0 == 1) {
                        IjkMediaPlayer.mNetworkType = 1;
                    } else {
                        if (v0 == 0) {
                            IjkMediaPlayer.mNetworkType = 2;
                            IjkMediaPlayer.mNetworkType = 0;
                        }
                    }
                }
            }
        }
    }

    private void updateSurfaceScreenOn() {
        if (this.mSurfaceHolder != 0) {
            if (this.mScreenOnWhilePlaying != 0) {
                if (this.mStayAwake != 0) {
                } else {
                }
                this.mSurfaceHolder.setKeepScreenOn(0);
            }
        }
    }

    public native String _getStreamUrl(String p0);

    public native void _prepareAsync();

    public native void _setForceDisplay();

    public native void _setMaxCache(int p0);

    public native void _setMute(int p0);

    public native int _setPlayCache(int p0);

    public native void _setStreanLatency(int p0, long p1);

    public void deselectTrack(int p0) {
        this._setStreamSelected(p0, 0);
    }

    public void finalize() {
        this.finalize();
        this.native_finalize();
    }

    public long getAsyncStatisticBufBackwards() {
        long v0 = this._getPropertyLong(20201, 0, v2);
        return v0;
    }

    public long getAsyncStatisticBufCapacity() {
        long v0 = this._getPropertyLong(20203, 0, v2);
        return v0;
    }

    public long getAsyncStatisticBufForwards() {
        long v0 = this._getPropertyLong(20202, 0, v2);
        return v0;
    }

    public long getAudioCachedBytes() {
        long v0 = this._getPropertyLong(20008, 0, v2);
        return v0;
    }

    public long getAudioCachedDuration() {
        long v0 = this._getPropertyLong(20006, 0, v2);
        return v0;
    }

    public long getAudioCachedPackets() {
        long v0 = this._getPropertyLong(20010, 0, v2);
        return v0;
    }

    public long getAudioPacketAbandonCount() {
        long v0 = this._getPropertyLong(21008, 0, v2);
        return v0;
    }

    public long getAudioPacketAbandonSize() {
        long v0 = this._getPropertyLong(21009, 0, v2);
        return v0;
    }

    public long getAudioPacketCount() {
        long v0 = this._getPropertyLong(21006, 0, v2);
        return v0;
    }

    public long getAudioPacketSize() {
        long v0 = this._getPropertyLong(21007, 0, v2);
        return v0;
    }

    public native int getAudioSessionId();

    public long getBitRate() {
        long v0 = this._getPropertyLong(20100, 0, v2);
        return v0;
    }

    public long getCacheStatisticCountBytes() {
        long v0 = this._getPropertyLong(20208, 0, v2);
        return v0;
    }

    public long getCacheStatisticFileForwards() {
        long v0 = this._getPropertyLong(20206, 0, v2);
        return v0;
    }

    public long getCacheStatisticFilePos() {
        long v0 = this._getPropertyLong(20207, 0, v2);
        return v0;
    }

    public long getCacheStatisticPhysicalPos() {
        long v0 = this._getPropertyLong(20205, 0, v2);
        return v0;
    }

    public native long getCurrentPosition();

    public native double getCurrentTime();

    public String getDataSource() {
        return this.mDataSource;
    }

    public float getDropFrameRate() {
        float v0 = this._getPropertyFloat(10007, 0);
        return v0;
    }

    public native long getDuration();

    public long getFileSize() {
        long v0 = this._getPropertyLong(20209, 0, v2);
        return v0;
    }

    public native int getLastFrame(byte[] p0);

    public a.h getMediaInfo() {
        h v0 = new h();
        String v1 = this._getVideoCodecInfo();
        boolean v2 = TextUtils.isEmpty(v1);
        if (v2 == 0) {
            String[] v1 = v1.split(",");
            if (v1.length >= 2) {
            } else {
                if (v1[1].length >= 1) {
                }
            }
        }
        String v1 = this._getAudioCodecInfo();
        boolean v2 = TextUtils.isEmpty(v1);
        if (v2 == 0) {
            String[] v1 = v1.split(",");
            if (v1.length >= 2) {
            } else {
                if (v1[1].length >= 1) {
                }
            }
        }
        try {
            Bundle v1 = this._getMediaMeta();
            f.c(v1);
        }
        catch (Throwable e) {
            e.printStackTrace();
            return v0;
        }
    }

    public android.os.Bundle getMediaMeta() {
        Bundle v0 = this._getMediaMeta();
        return v0;
    }

    public long getPacketReadLoops() {
        long v0 = this._getPropertyLong(21000, 0, v2);
        return v0;
    }

    public long getPacketReadTries() {
        long v0 = this._getPropertyLong(21001, 0, v2);
        return v0;
    }

    public float getPlaybackRate() {
        float v0 = this._getPropertyFloat(10003, 1065353216);
        return v0;
    }

    public long getReadEAGAIN() {
        long v0 = this._getPropertyLong(21010, 0, v2);
        return v0;
    }

    public long getSeekLoadDuration() {
        long v0 = this._getPropertyLong(20300, 0, v2);
        return v0;
    }

    public int getSelectedTrack(int p0) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    return -1;
                }
                long v0 = this._getPropertyLong(20011, -1, v2);
                return ((int) v0);
            }
            long v0 = this._getPropertyLong(20002, -1, v2);
            // loop back -> :goto_13
        }
        long v0 = this._getPropertyLong(20001, -1, v2);
        // loop back -> :goto_13
    }

    public float getSpeed(float p0) {
        float p0 = this._getPropertyFloat(10003, 0);
        return p0;
    }

    public long getSrtByteRectTotal() {
        long v0 = this._getPropertyLong(21016, 0, v2);
        return v0;
    }

    public long getSrtLossrate() {
        long v0 = this._getPropertyLong(21011, 0, v2);
        return v0;
    }

    public long getSrtPktRecvLossTotal() {
        long v0 = this._getPropertyLong(21014, 0, v2);
        return v0;
    }

    public long getSrtRtt() {
        long v0 = this._getPropertyLong(21012, 0, v2);
        return v0;
    }

    public long getSrtSendNakTotal() {
        long v0 = this._getPropertyLong(21015, 0, v2);
        return v0;
    }

    public long getSrtpktRecTotal() {
        long v0 = this._getPropertyLong(21013, 0, v2);
        return v0;
    }

    public long getTcpSpeed() {
        long v0 = this._getPropertyLong(20200, 0, v2);
        return v0;
    }

    public com.linkv.player.misc.ITrackInfo[] getTrackInfo() {
        IjkTrackInfo[] v0 = this.getTrackInfo();
        return v0;
    }

    public com.linkv.player.misc.IjkTrackInfo[] getTrackInfo() {
        Bundle v0 = this.getMediaMeta();
        if (v0 == 0) {
            return 0;
        }
        f v0 = f.c(v0);
        if (v0 != 0) {
            if (v0.b == 0) {
            } else {
                ArrayList v1 = new ArrayList();
                Iterator v0 = v0.b.iterator();
                boolean v2 = v0.hasNext();
                if (v2 != 0) {
                    Object v2 = v0.next();
                    IjkTrackInfo v3 = new IjkTrackInfo(((f$a) v2));
                    boolean v4 = ((f$a) v2).b.equalsIgnoreCase("video");
                    if (v4 != 0) {
                        v3.setTrackType(1);
                    } else {
                        boolean v4 = 1.b.equalsIgnoreCase("audio");
                        if (v4 != 0) {
                            v3.setTrackType(2);
                        } else {
                            boolean v2 = 2.b.equalsIgnoreCase("timedtext");
                            if (v2 != 0) {
                                v3.setTrackType(3);
                            }
                        }
                    }
                    v1.add(v3);
                    // loop back -> :goto_1e
                }
                int v0 = v1.size();
                Object[] v0 = v1.toArray(new IjkTrackInfo[][v0]);
                return ((IjkTrackInfo[]) v0);
            }
        }
        return v1;
    }

    public long getTrafficStatisticByteCount() {
        long v0 = this._getPropertyLong(20204, 0, v2);
        return v0;
    }

    public long getVideoCachedBytes() {
        long v0 = this._getPropertyLong(20007, 0, v2);
        return v0;
    }

    public long getVideoCachedDuration() {
        long v0 = this._getPropertyLong(20005, 0, v2);
        return v0;
    }

    public long getVideoCachedPackets() {
        long v0 = this._getPropertyLong(20009, 0, v2);
        return v0;
    }

    public float getVideoDecodeFramesPerSecond() {
        float v0 = this._getPropertyFloat(10001, 0);
        return v0;
    }

    public int getVideoDecoder() {
        long v0 = this._getPropertyLong(20003, 0, v2);
        return ((int) v0);
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public float getVideoOutputFramesPerSecond() {
        float v0 = this._getPropertyFloat(10002, 0);
        return v0;
    }

    public long getVideoPacketAbandonCount() {
        long v0 = this._getPropertyLong(21004, 0, v2);
        return v0;
    }

    public long getVideoPacketAbandonSize() {
        long v0 = this._getPropertyLong(21005, 0, v2);
        return v0;
    }

    public long getVideoPacketCount() {
        long v0 = this._getPropertyLong(21002, 0, v2);
        return v0;
    }

    public long getVideoPacketSize() {
        long v0 = this._getPropertyLong(21003, 0, v2);
        return v0;
    }

    public int getVideoSarDen() {
        return this.mVideoSarDen;
    }

    public int getVideoSarNum() {
        return this.mVideoSarNum;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public void httphookReconnect() {
        this._setPropertyLong(20211, 1, v2);
    }

    public boolean isLooping() {
        int v0 = this._getLoopCount();
        if (v0 != 1) {
        } else {
        }
        return 0;
    }

    public boolean isPlayable() {
        return 1;
    }

    public native boolean isPlaying();

    public void pause() {
        this.stayAwake(0);
        this._pause();
    }

    public void prepareAsync() {
        long v0 = SystemClock.elapsedRealtime();
        this.mPrepareStartTick = v0;
        long v0 = i.f();
        this.mStartTime = v0;
        this.startTimerTick();
        this._prepareAsync();
        IjkMediaPlayer.ipDetect(IjkMediaPlayer.mIsInner, 0);
    }

    public void release() {
        synchronized (this) {
            try {
                this.updateSurfaceScreenOn();
                this.resetListeners();
                this.stopTimerTick();
                this._release();
            }
        }
        return;
        catch (Throwable e) {
        }
        throw e;
    }

    public void reset() {
        this._reset();
        this.mEventHandler.removeCallbacksAndMessages(0);
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
    }

    public void resetListeners() {
        this.resetListeners();
        this.mOnMediaCodecSelectListener = 0;
    }

    public native void seekTo(long p0);

    public void selectTrack(int p0) {
        this._setStreamSelected(p0, 1);
    }

    public void setAndroidIOCallback(com.linkv.player.misc.IAndroidIO p0) {
        this._setAndroidIOCallback(p0);
    }

    public void setAudioStreamType(int p0) {
        return;
    }

    public void setCacheShare(int p0) {
        this._setPropertyLong(20210, ((long) p0), v1);
    }

    public void setDataSource(android.content.Context p0, android.net.Uri p1) {
        this.setDataSource(p0, p1, 0);
    }

    // Signature: (Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;)V
    @TargetApi(14)
    public void setDataSource(android.content.Context p0, android.net.Uri p1, java.util.Map p2) {
        String v0 = p1.getScheme();
        boolean v1 = "file".equals(v0);
        if (v1 != 0) {
            String p0 = p1.getPath();
            this.setDataSource(p0);
            return;
        }
        boolean v0 = "content".equals(v0);
        if (v0 != 0) {
            String v0 = p1.getAuthority();
            boolean v0 = "settings".equals(v0);
            if (v0 != 0) {
                int p1 = RingtoneManager.getDefaultType(p1);
                Uri p1 = RingtoneManager.getActualDefaultRingtoneUri(p0, p1);
                if (p1 != 0) {
                } else {
                    FileNotFoundException p0 = new FileNotFoundException("Failed to resolve default ringtone");
                    throw p0;
                }
            }
        }
        try {
            ContentResolver p0 = p0.getContentResolver();
        }
        try {
            AssetFileDescriptor v0 = p0.openAssetFileDescriptor("Failed to resolve default ringtone", "r");
        }
        if (v0 == 0) {
            if (v0 != 0) {
                v0.close();
            }
            return;
        }
        try {
            long v1 = v0.getDeclaredLength();
            if (Double.compare(v1, 0) < 0) {
                FileDescriptor p0 = v0.getFileDescriptor();
                this.setDataSource(p0);
            } else {
                FileDescriptor p0 = v0.getFileDescriptor();
                v0.getStartOffset();
                v0.getDeclaredLength();
                this.setDataSource(p0);
            }
        }
        v0.close();
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                catch (Throwable e) {
                    if (v0 != 0) {
                        v0.close();
                    }
                    throw e;
                    catch (IOException e) {
                        catch (IOException e) {
                            catch (IOException e) {
                                if (v0 != 0) {
                                catch (SecurityException e) {
                                catch (SecurityException e) {
                                catch (SecurityException e) {
                                if (v0 == 0) { /* -> :cond_80 */ }
                                v0.close();
                                String p0 = "Failed to resolve default ringtone".toString();
                                this.setDataSource(p0, p2);
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void setDataSource(com.linkv.player.misc.IMediaDataSource p0) {
        this._setDataSource(p0);
    }

    @TargetApi(13)
    public void setDataSource(java.io.FileDescriptor p0) {
        ParcelFileDescriptor p0 = ParcelFileDescriptor.dup(p0);
        try {
            int v0 = p0.getFd();
            this._setDataSourceFd(v0);
        }
        p0.close();
        return;
        catch (Throwable e) {
            p0.close();
            throw e;
        }
    }

    public void setDataSource(String p0) {
        this.lastError = -1;
        if (this.mUseSrt != 0) {
            if (IjkMediaPlayer.mTemplate != 0) {
                if (IjkMediaPlayer.mBestIp == 0) {
                    if (IjkMediaPlayer.mDetectStatus == 0) {
                        if (IjkMediaPlayer.mTemplate == 0) {
                            if (IjkMediaPlayer.mTemplate == 0) {
                                if (IjkMediaPlayer.mIsInner != 0) {
                                } else {
                                }
                            }
                            this.mStreamId = p0;
                            boolean v6 = p0.startsWith("http://");
                            if (v6 != 0) {
                                if (IjkMediaPlayer.mUid != 0) {
                                StringBuilder v6 = new StringBuilder();
                                v6.append(p0);
                                v6.append("?userid=");
                                v6.append(IjkMediaPlayer.mUid);
                                String p0 = v6.toString();
                                }
                                byte[] p0 = p0.getBytes();
                                String p0 = Base64.encodeToString(p0, 2);
                                String v0 = "srt://###:6666?streamid=***&tlpktdrop=true&latency=8000000&connect_timeout=1000&recv_buffer_size=4000000&send_buffer_size=150000".replace("###", "scdnlive-global.fusionv.com");
                                String p0 = v0.replace("***", p0);
                            } else {
                                if (IjkMediaPlayer.mUid != 0) {
                                StringBuilder v6 = new StringBuilder();
                                v6.append(p0);
                                v6.append("@");
                                v6.append(IjkMediaPlayer.mUid);
                                String p0 = v6.toString();
                                }
                                String v0 = v0.replace("###", "scdnlive-global.fusionv.com");
                                String p0 = v0.replace("***", p0);
                            }
                            this.mProtocol = 1;
                            this.mServerIp = "scdnlive-global.fusionv.com";
                            Uri v0 = Uri.parse(p0);
                            int v0 = v0.getPort();
                            this.mPort = v0;
                        } else {
                            if (v6 == 8) {
                                boolean v1 = p0.contains("ocsgl");
                                if (v1 != 0) {
                                if (IjkMediaPlayer.mThirdPartyHost != 0) {
                                Uri v1 = Uri.parse(p0);
                                String v1 = v1.getHost();
                                if (v1 == 0) { /* -> :cond_b1 */ }
                                String p0 = p0.replace(v1, IjkMediaPlayer.mThirdPartyHost);
                                }
                                }
                            }
                        }
                        if (IjkMediaPlayer.mMinFrame >= 2) {
                            if (IjkMediaPlayer.mMinFrame <= 5) {
                                this.setOption(4, "min-min-frames", ((long) IjkMediaPlayer.mMinFrame), "***");
                            }
                        }
                        if (IjkMediaPlayer.mBufferingCheck != 0) {
                            this.setOption(4, "buffering_check", ((long) IjkMediaPlayer.mBufferingCheck), "***");
                        }
                        if (IjkMediaPlayer.mEndBufferingCache > 0) {
                            this.setOption(4, "end_buffering_cache", ((long) IjkMediaPlayer.mEndBufferingCache), "***");
                        }
                        if (IjkMediaPlayer.mProbesize > 0) {
                            this.setOption(4, "srt_probesize", ((long) IjkMediaPlayer.mProbesize), "***");
                        }
                        if (IjkMediaPlayer.mMinCacheDuration > 0) {
                            this.setOption(4, "min_cache_duration", ((long) IjkMediaPlayer.mMinCacheDuration), "***");
                        }
                        if (IjkMediaPlayer.mMaxCacheDuration > 0) {
                            this.setOption(4, "max_cache_duration", ((long) IjkMediaPlayer.mMaxCacheDuration), "***");
                        }
                        if (IjkMediaPlayer.mReuseMux > 0) {
                            this.setOption(1, "reuse_mux", ((long) IjkMediaPlayer.mReuseMux), "***");
                        }
                        if (IjkMediaPlayer.mPlayFlag > 0) {
                            this.setOption(4, "play_flag", ((long) IjkMediaPlayer.mPlayFlag), "***");
                        }
                        if ((IjkMediaPlayer.mPlayFlag & 1) == 1) {
                            this.setOption(4, "framedrop", 1, "***");
                        }
                        if (IjkMediaPlayer.mHWdecode == 1) {
                            this.setOption(4, "mediacodec", 2, "***");
                        } else {
                            this.setOption(4, "mediacodec", 0, v4);
                        }
                        long v1 = i.f();
                        if (Double.compare(v1, 0) > 0) {
                            if (IjkMediaPlayer.mDelayMS > 1000) {
                                this.setDelayMS(IjkMediaPlayer.mDelayMS, v1, "mediacodec");
                                this.mDelaySeted = 1;
                            }
                        }
                        if (IjkMediaPlayer.mMaxCache > 0) {
                            this.setMaxCache(IjkMediaPlayer.mMaxCache);
                        }
                        this.mDataSource = p0;
                        this._setDataSource(p0, 0, 0);
                    }
                }
            }
        }
    }

    // Signature: (Ljava/lang/String;Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;)V
    public void setDataSource(String p0, java.util.Map p1) {
        if (p1 != 0) {
            boolean v0 = p1.isEmpty();
            if (v0 == 0) {
                StringBuilder v0 = new StringBuilder();
                Set p1 = p1.entrySet();
                Iterator p1 = p1.iterator();
                boolean v1 = p1.hasNext();
                if (v1 != 0) {
                    Object v1 = p1.next();
                    Object v2 = ((Map$Entry) v1).getKey();
                    v0.append(((String) v2));
                    v0.append(":");
                    Object v2 = ((Map$Entry) v1).getValue();
                    boolean v2 = TextUtils.isEmpty(((String) v2));
                    if (v2 == 0) {
                        Object v1 = ((Map$Entry) v1).getValue();
                        v0.append(((String) v1));
                    }
                    v0.append("\r\n");
                    String v1 = v0.toString();
                    this.setOption(1, "headers", v1);
                    this.setOption(1, "protocol_whitelist", "async,cache,crypto,file,http,https,ijkhttphook,ijkinject,ijklivehook,ijklongurl,ijksegment,ijktcphook,pipe,rtp,tcp,tls,udp,ijkurlhook,data");
                    // loop back -> :goto_15
                }
            }
        }
        this.setDataSource(p0);
    }

    public void setDelayMS(int p0, long p1) {
        if (this.mDelaySeted == 0) {
            this._setStreanLatency(p0, p1, p2);
        }
    }

    public void setDisplay(android.view.SurfaceHolder p0) {
        this.mSurfaceHolder = p0;
        if (p0 != 0) {
            Surface p0 = p0.getSurface();
        } else {
        }
        this._setVideoSurface(0);
        this.updateSurfaceScreenOn();
    }

    public void setKeepInBackground(boolean p0) {
        return;
    }

    public void setLastError(int p0) {
        this.lastError = p0;
    }

    public void setLogEnabled(boolean p0) {
        return;
    }

    public void setLooping(boolean p0) {
        this.setOption(4, "loop", ((long) (p0 ^ 1)), v1);
        this._setLoopCount((p0 ^ 1));
    }

    public void setMaxCache(int p0) {
        if (p0 > 0) {
            this._setMaxCache(p0);
        }
    }

    public void setOnAudioDataOutputListener(com.linkv.player.IjkMediaPlayer$c p0) {
        return;
    }

    public void setOnControlMessageListener(com.linkv.player.IjkMediaPlayer$d p0) {
        return;
    }

    public void setOnMediaCodecSelectListener(com.linkv.player.IjkMediaPlayer$e p0) {
        this.mOnMediaCodecSelectListener = p0;
    }

    public void setOnNativeInvokeListener(com.linkv.player.IjkMediaPlayer$f p0) {
        this.mOnNativeInvokeListener = p0;
    }

    public void setOnVideoDataOutputListener(com.linkv.player.IjkMediaPlayer$g p0) {
        return;
    }

    public void setOption(int p0, String p1, long p2) {
        this._setOption(p0, p1, p2, p3);
    }

    public void setOption(int p0, String p1, String p2) {
        this._setOption(p0, p1, p2);
    }

    public void setPlayWithSrt(boolean p0, String p1) {
        this.mUseSrt = p0;
        boolean p0 = TextUtils.equals(p1, IjkMediaPlayer.mUid);
        if (p0 == 0) {
            if (p1 != 0) {
                IjkMediaPlayer.mUid = p1;
                SharedPreferences p0 = IjkMediaPlayer.mContext.getSharedPreferences("scdn", 0);
                SharedPreferences$Editor p0 = p0.edit();
                SharedPreferences$Editor p0 = p0.putString("uid", IjkMediaPlayer.mUid);
                p0.apply();
            }
        }
    }

    public void setPlaybackRate(float p0) {
        this._setPropertyFloat(10003, p0);
    }

    public void setScreenOnWhilePlaying(boolean p0) {
        if (this.mScreenOnWhilePlaying != p0) {
            this.mScreenOnWhilePlaying = p0;
            this.updateSurfaceScreenOn();
        }
    }

    public void setSpeed(float p0) {
        this._setPropertyFloat(10003, p0);
    }

    public void setSurface(android.view.Surface p0) {
        this.mSurfaceHolder = 0;
        this._setVideoSurface(p0);
        this.updateSurfaceScreenOn();
    }

    public native void setVolume(float p0, float p1);

    @SuppressLint({"Wakelock"})
    public void setWakeMode(android.content.Context p0, int p1) {
        if (this.mWakeLock != 0) {
            boolean v0 = this.mWakeLock.isHeld();
            if (v0 != 0) {
                this.mWakeLock.release();
            } else {
            }
            this.mWakeLock = 0;
        } else {
        }
        Object p0 = p0.getSystemService("power");
        String v2 = IjkMediaPlayer.class.getName();
        PowerManager$WakeLock p0 = ((PowerManager) p0).newWakeLock((p1 | 536870912), v2);
        this.mWakeLock = p0;
        p0.setReferenceCounted(0);
        if (0 != 0) {
            this.mWakeLock.acquire();
        }
    }

    public void start() {
        this.stayAwake(1);
        this._start();
    }

    public void stop() {
        this.stayAwake(0);
        this.stopTimerTick();
        this.reportQuality(3);
        this._stop();
    }

    // === Inner / Anonymous Class: IjkMediaPlayer$a ===
    // Source file: SourceFile
    public class IjkMediaPlayer$a implements com.linkv.player.IjkMediaPlayer$e {
        public static final com.linkv.player.IjkMediaPlayer$a a;

        static {
            IjkMediaPlayer$a v0 = new IjkMediaPlayer$a();
            IjkMediaPlayer$a.a = v0;
        }

        public IjkMediaPlayer$a() {
            super();
        }

        @TargetApi(16)
        public String a(a.c p0, String p1, int p2, int p3) {
            boolean v1 = TextUtils.isEmpty(p1);
            if (v1 != 0) {
                return 0;
            }
            boolean v1 = TextUtils.equals(p1, "video/avc");
            if (v1 != 0) {
                if (IjkMediaPlayer.mBestAVCdecoder != 0) {
                    return IjkMediaPlayer.mBestAVCdecoder;
                }
            }
            new Object[][3][0] = p1;
            Integer v6 = Integer.valueOf(p2);
            new Object[][3][1] = v6;
            Integer v6 = Integer.valueOf(p3);
            new Object[][3][2] = v6;
            String.format(Locale.US, "onSelectCodec: mime=%s, profile=%d, level=%d", new Object[][3]);
            ArrayList v1 = new ArrayList();
            int v4 = MediaCodecList.getCodecCount();
            if (0 < v4) {
                MediaCodecInfo v10 = MediaCodecList.getCodecInfoAt(0);
                boolean v11 = v10.isEncoder();
                if (v11 != 0) {
                } else {
                    String[] v11 = v10.getSupportedTypes();
                    if (v11 == 0) {
                        // loop back -> :goto_4a
                    }
                    if (0 >= v11.length) { /* -> :cond_4a */ }
                    boolean v15 = TextUtils.isEmpty(v11[0]);
                    if (v15 != 0) {
                        catch (Throwable e) {
                            new Object[][3][0] = v11[0];
                            String.format(Locale.US, "    mime: %s", new Object[][3]);
                            boolean v2 = v11[0].equalsIgnoreCase(p1);
                            if (v2 == 0) {
                                // loop back -> :goto_60
                            }
                            String v2 = v10.getName();
                            boolean v9 = TextUtils.isEmpty(v2);
                            if (v9 != 0) {
                            } else {
                                String v2 = v2.toLowerCase(Locale.US);
                                boolean v9 = v2.startsWith("omx.");
                                if (v9 == 0) {
                                } else {
                                    boolean v9 = 100.startsWith("omx.pv");
                                    if (v9 != 0) {
                                    } else {
                                    boolean v9 = 100.startsWith("omx.google.");
                                    if (v9 != 0) {
                                    } else {
                                    boolean v9 = 100.startsWith("omx.ffmpeg.");
                                    if (v9 == 0) { /* -> :cond_af */ }
                                    boolean v9 = 100.startsWith("omx.k3.ffmpeg.");
                                    if (v9 == 0) { /* -> :cond_b8 */ }
                                    boolean v9 = 100.startsWith("omx.avcodec.");
                                    if (v9 == 0) { /* -> :cond_c3 */ }
                                    }
                                    }
                                    boolean v9 = 200.startsWith("omx.ittiam.");
                                    if (v9 != 0) {
                                    } else {
                                    boolean v9 = 0.startsWith("omx.mtk.");
                                    if (v9 != 0) {
                                    } else {
                                    Map v9 = e.a();
                                    Object v2 = v9.get(800);
                                    if (((Integer) v2) == 0) { /* -> :cond_e9 */ }
                                    int v2 = ((Integer) v2).intValue();
                                    try {
                                    MediaCodecInfo$CodecCapabilities v2 = v10.getCapabilitiesForType(p1);
                                    }
                                    if (v2 == 0) { /* -> :cond_f2 */ }
                                    catch (Throwable e) {
                                    e v9 = new e();
                                    v9.a = v10;
                                    v9.b = 600;
                                    if (v9 != 0) { /* -> :cond_101 */ }
                                    // loop back -> :goto_60
                                    v1.add(v9);
                                    String v15 = v10.getName();
                                    new Object[][2][0] = v15;
                                    Integer v15 = Integer.valueOf(v9.b);
                                    new Object[][2][3] = v15;
                                    String.format(Locale.US, "candidate codec: %s rank=%d", new Object[][2]);
                                    try {
                                    MediaCodecInfo$CodecCapabilities v2 = v9.a.getCapabilitiesForType(p1);
                                    if (v2 == 0) { /* -> :cond_145 */ }
                                    if (v2.profileLevels == 0) { /* -> :cond_145 */ }
                                    }
                                    if (0 >= v2.profileLevels.length) { /* -> :cond_147 */ }
                                    try {
                                    if (v2.profileLevels[0] != 0) { /* -> :cond_134 */ }
                                    int v15 = Math.max(0, v2.profileLevels[0].profile);
                                    int v3 = Math.max(0, v2.profileLevels[0].level);
                                    // loop back -> :goto_12d
                                    }
                                    try {
                                    }
                                    try {
                                    }
                                    if (0 == 3) { /* -> :cond_17e */ }
                                    if (0 == 2) { /* -> :cond_17b */ }
                                    if (0 == 4) { /* -> :cond_178 */ }
                                    if (0 == 8) { /* -> :cond_175 */ }
                                    if (0 == 16) { /* -> :cond_172 */ }
                                    if (0 == 32) { /* -> :cond_16f */ }
                                    if (0 == 64) { /* -> :cond_16c */ }
                                    try {
                                    new Object[][4][0] = "Baseline";
                                    }
                                    if (0 == 1) { /* -> :cond_1bf */ }
                                    if (0 == 2) { /* -> :cond_1bc */ }
                                    switch (0) {
                                        case 4: /* branch -> @0x1b9 */ break;
                                        case 8: /* branch -> @0x1b6 */ break;
                                        case 16: /* branch -> @0x1b3 */ break;
                                        case 32: /* branch -> @0x1b0 */ break;
                                        case 64: /* branch -> @0x1ad */ break;
                                        case 128: /* branch -> @0x1aa */ break;
                                        case 256: /* branch -> @0x1a7 */ break;
                                        case 512: /* branch -> @0x1a4 */ break;
                                        case 1024: /* branch -> @0x1a1 */ break;
                                        case 2048: /* branch -> @0x19e */ break;
                                        case 4096: /* branch -> @0x19b */ break;
                                        case 8192: /* branch -> @0x198 */ break;
                                        case 16384: /* branch -> @0x195 */ break;
                                        case 32768: /* branch -> @0x192 */ break;
                                        case 65536: /* branch -> @0x18f */ break;
                                    }
                                    try {
                                    new Object[][4][1] = "1";
                                    Integer v7 = Integer.valueOf(0);
                                    new Object[][4][2] = v7;
                                    Integer v3 = Integer.valueOf(0);
                                    }
                                    try {
                                    new Object[][4][3] = v3;
                                    String v0 = String.format(Locale.US, " %s Profile Level %s (%d,%d)", new Object[][4]);
                                    new Object[][3][0] = v0;
                                    String.format(Locale.US, "%s", new Object[][3]);
                                    }
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    // loop back -> :goto_56
                                    // loop back -> :goto_3e
                                    boolean v0 = v1.isEmpty();
                                    if (v0 == 0) { /* -> :cond_1fc */ }
                                    return 0;
                                    Object v2 = v1.get(0);
                                    Iterator v0 = v1.iterator();
                                    boolean v1 = v0.hasNext();
                                    if (v1 == 0) { /* -> :cond_21b */ }
                                    Object v1 = v0.next();
                                    if (((e) v1).b <= ((e) v2).b) { /* -> :cond_207 */ }
                                    // loop back -> :goto_207
                                    if (((e) v1).b >= 600) { /* -> :cond_238 */ }
                                    String v2 = ((e) v1).a.getName();
                                    new Object[][1][0] = v2;
                                    String.format(Locale.US, "unaccetable codec: %s", new Object[][1]);
                                    return 0;
                                    String v4 = "unaccetable codec: %s".a.getName();
                                    new Object[][2][0] = v4;
                                    Integer v3 = Integer.valueOf("unaccetable codec: %s".b);
                                    new Object[][2][1] = v3;
                                    String.format(Locale.US, "selected codec: %s rank=%d", new Object[][2]);
                                    String v0 = "unaccetable codec: %s".a.getName();
                                    IjkMediaPlayer.mBestAVCdecoder = v0;
                                    String v0 = "unaccetable codec: %s".a.getName();
                                    return v0;
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: IjkMediaPlayer$b ===
    // Source file: SourceFile
    public class IjkMediaPlayer$b extends android.os.Handler {
        public final java.lang.ref.WeakReference a;

        public IjkMediaPlayer$b(com.linkv.player.IjkMediaPlayer p0, android.os.Looper p1) {
            super(p1);
            WeakReference p1 = new WeakReference(p0);
            this.a = p1;
        }

        public void handleMessage(android.os.Message p0) {
            Object v0 = this.a.get();
            if (((IjkMediaPlayer) v0) != 0) {
                long v1 = IjkMediaPlayer.access$3600(((IjkMediaPlayer) v0));
                if (Double.compare(v1, 0) == 0) {
                } else {
                    if (p0.what != 88) {
                        if (p0.what != 200) {
                            if (p0.what != 10001) {
                                if (p0.what != 99) {
                                    if (p0.what != 100) {
                                    if (p0.what != 0) {
                                    if (p0.what == 1) { /* -> :cond_93 */ }
                                    if (p0.what == 2) { /* -> :cond_8c */ }
                                    if (p0.what == 3) { /* -> :cond_62 */ }
                                    if (p0.what == 4) { /* -> :cond_5e */ }
                                    if (p0.what == 5) { /* -> :cond_40 */ }
                                    IjkMediaPlayer.access$4202(((IjkMediaPlayer) v0), p0.arg1);
                                    IjkMediaPlayer.access$4302(((IjkMediaPlayer) v0), p0.arg2);
                                    int p0 = IjkMediaPlayer.access$4200(((IjkMediaPlayer) v0));
                                    int v1 = IjkMediaPlayer.access$4300(((IjkMediaPlayer) v0));
                                    int v2 = IjkMediaPlayer.access$4400(((IjkMediaPlayer) v0));
                                    int v3 = IjkMediaPlayer.access$4500(((IjkMediaPlayer) v0));
                                    ((IjkMediaPlayer) v0).notifyOnVideoSizeChanged(p0, v1, v2, v3);
                                    return;
                                    ((IjkMediaPlayer) v0).notifyOnSeekComplete();
                                    return;
                                    if (Double.compare(((long) p0.arg1), v3) >= 0) { /* -> :cond_6a */ }
                                    if (Double.compare(IjkMediaPlayer.mDuration, v3) >= 0) { /* -> :cond_76 */ }
                                    long v5 = ((IjkMediaPlayer) v0).getDuration();
                                    IjkMediaPlayer.mDuration = v5;
                                    if (Double.compare(IjkMediaPlayer.mDuration, v3) <= 0) { /* -> :cond_81 */ }
                                    if (Double.compare(((v3 * 100) / IjkMediaPlayer.mDuration), 100) < 0) { /* -> :cond_86 */ }
                                    ((IjkMediaPlayer) v0).notifyOnBufferingUpdate(((int) ((v3 * 100) / IjkMediaPlayer.mDuration)));
                                    return;
                                    IjkMediaPlayer.access$4000(((IjkMediaPlayer) v0), ((v3 * 100) / IjkMediaPlayer.mDuration));
                                    ((IjkMediaPlayer) v0).notifyOnCompletion();
                                    return;
                                    ((IjkMediaPlayer) v0).notifyOnPrepared();
                                    long v1 = SystemClock.elapsedRealtime();
                                    long v3 = IjkMediaPlayer.access$3900(((IjkMediaPlayer) v0));
                                    IjkMediaPlayer.access$3802(((IjkMediaPlayer) v0), (v1 - v3), v2);
                                    return;
                                    IjkMediaPlayer.access$4602(((IjkMediaPlayer) v0), ((int) ((v3 * 100) / IjkMediaPlayer.mDuration)).arg2);
                                    boolean p0 = ((IjkMediaPlayer) v0).notifyOnError(((int) ((v3 * 100) / IjkMediaPlayer.mDuration)).arg1, ((int) ((v3 * 100) / IjkMediaPlayer.mDuration)).arg2);
                                    if (p0 != 0) { /* -> :cond_b5 */ }
                                    ((IjkMediaPlayer) v0).notifyOnCompletion();
                                    IjkMediaPlayer.access$4000(((IjkMediaPlayer) v0), ((v3 * 100) / IjkMediaPlayer.mDuration));
                                    return;
                                    if (p0.obj != 0) { /* -> :cond_c2 */ }
                                    ((IjkMediaPlayer) v0).notifyOnTimedText(0);
                                    Rect v2 = new Rect(((v3 * 100) / IjkMediaPlayer.mDuration), ((v3 * 100) / IjkMediaPlayer.mDuration), 1, 1);
                                    g v1 = new g(v2, ((String) 0.obj));
                                    ((IjkMediaPlayer) v0).notifyOnTimedText(v1);
                                    return;
                                    IjkMediaPlayer.access$4402(((IjkMediaPlayer) v0), ((String) 0.obj).arg1);
                                    IjkMediaPlayer.access$4502(((IjkMediaPlayer) v0), ((String) 0.obj).arg2);
                                    int p0 = IjkMediaPlayer.access$4200(((IjkMediaPlayer) v0));
                                    int v1 = IjkMediaPlayer.access$4300(((IjkMediaPlayer) v0));
                                    int v2 = IjkMediaPlayer.access$4400(((IjkMediaPlayer) v0));
                                    int v3 = IjkMediaPlayer.access$4500(((IjkMediaPlayer) v0));
                                    ((IjkMediaPlayer) v0).notifyOnVideoSizeChanged(p0, v1, v2, v3);
                                    if (p0.arg1 == 3) { /* -> :cond_167 */ }
                                    if (p0.arg1 == 10002) { /* -> :cond_15a */ }
                                    if (p0.arg1 == 701) { /* -> :cond_128 */ }
                                    if (p0.arg1 == 702) { /* -> :cond_105 */ }
                                    long v1 = IjkMediaPlayer.access$4700(((IjkMediaPlayer) v0));
                                    if (Double.compare(v1, v3) == 0) { /* -> :cond_176 */ }
                                    long v1 = IjkMediaPlayer.access$5000(((IjkMediaPlayer) v0));
                                    if (Double.compare(v1, v3) != 0) { /* -> :cond_116 */ }
                                    long v1 = IjkMediaPlayer.access$5300(((IjkMediaPlayer) v0));
                                    long v3 = SystemClock.elapsedRealtime();
                                    long v5 = IjkMediaPlayer.access$5000(((IjkMediaPlayer) v0));
                                    IjkMediaPlayer.access$5302(((IjkMediaPlayer) v0), ((v3 - v5) + v1), v4);
                                    long v1 = IjkMediaPlayer.access$4700(((IjkMediaPlayer) v0));
                                    if (Double.compare(v1, ((v3 - v5) + v1)) != 0) { /* -> :cond_131 */ }
                                    IjkMediaPlayer.access$4908(((IjkMediaPlayer) v0));
                                    long v1 = SystemClock.elapsedRealtime();
                                    IjkMediaPlayer.access$5002(((IjkMediaPlayer) v0), v1, 702);
                                    long v1 = IjkMediaPlayer.access$5000(((IjkMediaPlayer) v0));
                                    long v6 = IjkMediaPlayer.access$3900(((IjkMediaPlayer) v0));
                                    IjkMediaPlayer.access$5102(((IjkMediaPlayer) v0), (v1 - v6), 702);
                                    long v1 = IjkMediaPlayer.access$5200(((IjkMediaPlayer) v0));
                                    if (Double.compare(v1, ((v3 - v5) + v1)) != 0) { /* -> :cond_156 */ }
                                    long v1 = IjkMediaPlayer.access$5100(((IjkMediaPlayer) v0));
                                    IjkMediaPlayer.access$5202(((IjkMediaPlayer) v0), v1, 702);
                                    IjkMediaPlayer.access$3300(((IjkMediaPlayer) v0), v5);
                                    long v1 = SystemClock.elapsedRealtime();
                                    long v3 = IjkMediaPlayer.access$3900(((IjkMediaPlayer) v0));
                                    IjkMediaPlayer.access$4802(((IjkMediaPlayer) v0), (v1 - v3), 702);
                                    long v1 = SystemClock.elapsedRealtime();
                                    long v3 = IjkMediaPlayer.access$3900(((IjkMediaPlayer) v0));
                                    IjkMediaPlayer.access$4702(((IjkMediaPlayer) v0), (v1 - v3), 702);
                                    IjkMediaPlayer.access$3300(((IjkMediaPlayer) v0), ((v3 * 100) / IjkMediaPlayer.mDuration));
                                    ((IjkMediaPlayer) v0).notifyOnInfo(p0.arg1, p0.arg2);
                                    return;
                                    if (p0.arg2.obj == 0) { /* -> :cond_1cb */ }
                                    boolean v1 = TextUtils.isEmpty(((String) p0.arg2.obj));
                                    if (v1 != 0) { /* -> :cond_1cb */ }
                                    try {
                                    JSONObject v1 = new JSONObject(((String) p0.arg2.obj));
                                    }
                                    try {
                                    long v1 = v1.getLong("et");
                                    long v5 = i.f();
                                    if (Double.compare(v5, v3) <= 0) { /* -> :cond_1b0 */ }
                                    if (Double.compare(v1, v3) <= 0) { /* -> :cond_1b0 */ }
                                    if (Double.compare((v5 - v1), 100000) >= 0) { /* -> :cond_1b0 */ }
                                    if (Double.compare((v5 - v1), v3) <= 0) { /* -> :cond_1b0 */ }
                                    IjkMediaPlayer.access$5402(((IjkMediaPlayer) v0), (v5 - v1), v6);
                                    IjkMediaPlayer$f v0 = IjkMediaPlayer.access$5500(((IjkMediaPlayer) v0));
                                    Bundle v1 = new Bundle();
                                    }
                                    try {
                                    v1.putString("info", ((String) p0.arg2.obj));
                                    if (v0 == 0) { /* -> :cond_1cb */ }
                                    v0.onNativeInvoke(74752, v1);
                                    }
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    e.toString();
                                    return;
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: IjkMediaPlayer$c ===
    // Source file: SourceFile
    public abstract interface IjkMediaPlayer$c {
    }

    // === Inner / Anonymous Class: IjkMediaPlayer$d ===
    // Source file: SourceFile
    public abstract interface IjkMediaPlayer$d {
    }

    // === Inner / Anonymous Class: IjkMediaPlayer$e ===
    // Source file: SourceFile
    public abstract interface IjkMediaPlayer$e {
    }

    // === Inner / Anonymous Class: IjkMediaPlayer$f ===
    // Source file: SourceFile
    public abstract interface IjkMediaPlayer$f {
        public abstract boolean onNativeInvoke(int p0, android.os.Bundle p1);

    }

    // === Inner / Anonymous Class: IjkMediaPlayer$g ===
    // Source file: SourceFile
    public abstract interface IjkMediaPlayer$g {
    }
}
