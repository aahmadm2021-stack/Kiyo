package com.czt.mp3recorder;

import android.media.AudioRecord;
import android.os.Process;
import com.czt.mp3recorder.util.LameUtil;
import java.io.File;
import java.io.IOException;

public abstract class b {
    private static final PCMFormat DEFAULT_AUDIO_FORMAT = PCMFormat.PCM_16BIT;
    private static final int DEFAULT_AUDIO_SOURCE = 1;
    private static final int DEFAULT_CHANNEL_CONFIG = 16;
    private static final int DEFAULT_LAME_IN_CHANNEL = 1;
    private static final int DEFAULT_LAME_MP3_BIT_RATE = 32;
    private static final int DEFAULT_LAME_MP3_QUALITY = 7;
    private static final int DEFAULT_SAMPLING_RATE = 44100;
    private static final int FRAME_COUNT = 160;
    private static final int MAX_VOLUME = 2000;
    private int mBufferSize;
    private com.czt.mp3recorder.a mEncodeThread;
    private short[] mPCMBuffer;
    private File mRecordFile;
    private int mVolume;
    private AudioRecord mAudioRecord = null;
    private boolean mIsRecording = false;

    class a extends Thread {
        a() {
        }

        private void a(short[] sArr, int i) {
            double d = 0.0d;
            for (int i6 = 0; i6 < i; i6++) {
                short s = sArr[i6];
                d += (double) (s * s);
            }
            if (i > 0) {
                b bVar = b.this;
                bVar.mVolume = (int) Math.sqrt(d / ((double) i));
            }
        }

        public void run() throws IllegalStateException {
            Process.setThreadPriority(-19);
            while (b.this.mIsRecording) {
                int i = b.this.mAudioRecord.read(b.this.mPCMBuffer, 0, b.this.mBufferSize);
                if (i > 0) {
                    b.this.mEncodeThread.c(b.this.mPCMBuffer, i);
                    a(b.this.mPCMBuffer, i);
                }
            }
            b.this.mAudioRecord.stop();
            b.this.mAudioRecord.release();
            b.this.mAudioRecord = null;
            b.this.mEncodeThread.h();
        }
    }

    public b(File file) {
        this.mRecordFile = file;
    }

    private void a() {
        PCMFormat pCMFormat = DEFAULT_AUDIO_FORMAT;
        this.mBufferSize = AudioRecord.getMinBufferSize(DEFAULT_SAMPLING_RATE, 16, pCMFormat.getAudioFormat());
        int bytesPerFrame = pCMFormat.getBytesPerFrame();
        int i = this.mBufferSize / bytesPerFrame;
        int i6 = i % 160;
        if (i6 != 0) {
            this.mBufferSize = (i + (160 - i6)) * bytesPerFrame;
        }
        this.mAudioRecord = new AudioRecord(1, DEFAULT_SAMPLING_RATE, 16, pCMFormat.getAudioFormat(), this.mBufferSize);
        this.mPCMBuffer = new short[this.mBufferSize];
        LameUtil.init(DEFAULT_SAMPLING_RATE, 1, DEFAULT_SAMPLING_RATE, 32, 7);
        com.czt.mp3recorder.a aVar = new com.czt.mp3recorder.a(this.mRecordFile, this.mBufferSize);
        this.mEncodeThread = aVar;
        aVar.start();
        AudioRecord audioRecord = this.mAudioRecord;
        com.czt.mp3recorder.a aVar2 = this.mEncodeThread;
        audioRecord.setRecordPositionUpdateListener(aVar2, aVar2.f());
        this.mAudioRecord.setPositionNotificationPeriod(160);
    }

    public int getMaxVolume() {
        return MAX_VOLUME;
    }

    public int getRealVolume() {
        return this.mVolume;
    }

    public int getVolume() {
        int i = this.mVolume;
        return i >= MAX_VOLUME ? MAX_VOLUME : i;
    }

    public boolean isRecording() {
        return this.mIsRecording;
    }

    public void start() throws IOException {
        if (this.mIsRecording) {
            return;
        }
        this.mIsRecording = true;
        a();
        this.mAudioRecord.startRecording();
        new a().start();
    }

    public void stop() {
        this.mIsRecording = false;
    }
}