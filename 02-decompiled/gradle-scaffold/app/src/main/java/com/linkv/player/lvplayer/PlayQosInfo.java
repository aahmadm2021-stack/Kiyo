package com.linkv.player.lvplayer;

import android.os.SystemClock;
import java.text.DecimalFormat;
import java.text.NumberFormat;

// Source file: SourceFile
public class PlayQosInfo {
    public long aCachePkt;
    public long aCacheSize;
    public long aCacheTime;
    public int blockCnt;
    public int blockTime;
    public int delay;
    public long firstFrameTime;
    public int height;
    public long mLastBufferingStartTime;
    public long pktLostRate;
    public long pktRecvLossTotal;
    public long preparedTime;
    public int rtt;
    public String serverIp;
    public String url;
    public long vCachePkt;
    public long vCacheSize;
    public long vCacheTime;
    public double vdecFps;
    public long vkbps;
    public double vrndFps;
    public int width;

    public PlayQosInfo() {
        super();
    }

    public void bufferingEnd() {
        if (Double.compare(this.mLastBufferingStartTime, 0) > 0) {
            long v0 = SystemClock.elapsedRealtime();
            this.blockTime = ((int) (((long) this.blockTime) + (v0 - this.mLastBufferingStartTime)));
            this.mLastBufferingStartTime = 0;
        }
    }

    public void bufferingStart() {
        if (Double.compare(this.mLastBufferingStartTime, 0) > 0) {
            this.bufferingEnd();
        }
        long v0 = SystemClock.elapsedRealtime();
        this.mLastBufferingStartTime = v0;
        this.blockCnt = (this.blockCnt + 1);
    }

    public void clear() {
        this.blockCnt = 0;
        this.blockTime = 0;
        this.mLastBufferingStartTime = 0;
    }

    public void playStart() {
        return;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        DecimalFormat v1 = new DecimalFormat("#.00");
        v0.append("serverIp:");
        v0.append(this.serverIp);
        v0.append(10);
        v0.append(" w:");
        v0.append(this.width);
        v0.append(" h:");
        v0.append(this.height);
        v0.append(10);
        v0.append("prepared:");
        v0.append(this.preparedTime, v4);
        v0.append(" ms");
        v0.append("， firstFrame:");
        v0.append(this.firstFrameTime, v5);
        v0.append(" ms");
        v0.append(",pktLoss:");
        v0.append(this.pktRecvLossTotal, v5);
        v0.append(10);
        v0.append("blockcnt:");
        v0.append(this.blockCnt);
        v0.append(" blocktime:");
        v0.append(this.blockTime);
        v0.append(10);
        v0.append("CACHE:A = ");
        v0.append(this.aCacheTime, v5);
        v0.append(" ms, ");
        v0.append(this.aCachePkt, v5);
        v0.append(" packets, ");
        v0.append(this.aCacheSize, v6);
        v0.append(" bytes");
        v0.append(10);
        v0.append("CACHE:V = ");
        v0.append(this.vCacheTime, v7);
        v0.append(" ms");
        v0.append(", ");
        v0.append(this.vCachePkt, v7);
        v0.append(" packets, ");
        v0.append(this.vCacheSize, " packets, ");
        v0.append(" bytes");
        v0.append(10);
        v0.append("FPS(Decode/Output) = ");
        String v3 = v1.format(this.vdecFps, " packets, ");
        v0.append(v3);
        v0.append(" / ");
        String v1 = v1.format(this.vrndFps, " packets, ");
        v0.append(v1);
        v0.append(10);
        v0.append("Speed = ");
        v0.append(this.vkbps, " packets, ");
        v0.append("kbps");
        v0.append(10);
        v0.append("Delay = ");
        v0.append(this.delay);
        v0.append("ms");
        v0.append(10);
        String v0 = v0.toString();
        return v0;
    }

}