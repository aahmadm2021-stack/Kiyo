package com.czt.mp3recorder;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.czt.mp3recorder.util.LameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class a extends HandlerThread implements AudioRecord.OnRecordPositionUpdateListener {

    private HandlerC٠٠٨٥a f٤٧٤٩a;

    private byte[] f٤٧٥٠b;

    private FileOutputStream f٤٧٥١c;
    private List d;

    private static class HandlerC٠٠٨٥a extends Handler {

        private a f٤٧٥٢a;

        public HandlerC٠٠٨٥a(Looper looper, a aVar) {
            super(looper);
            this.f٤٧٥٢a = aVar;
        }

        public void handleMessage(Message message) {
            if (message.what == 1) {
                while (this.f٤٧٥٢a.g() > 0) {
                }
                removeCallbacksAndMessages((Object) null);
                this.f٤٧٥٢a.e();
                getLooper().quit();
            }
        }
    }

    private class b {

        private short[] f٤٧٥٣a;

        private int f٤٧٥٤b;

        public b(short[] sArr, int i) {
            this.f٤٧٥٣a = (short[]) sArr.clone();
            this.f٤٧٥٤b = i;
        }

        public short[] a() {
            return this.f٤٧٥٣a;
        }

        public int b() {
            return this.f٤٧٥٤b;
        }
    }

    public a(File file, int i) {
        super("DataEncodeThread");
        this.d = Collections.synchronizedList(new ArrayList());
        this.f٤٧٥١c = new FileOutputStream(file);
        this.f٤٧٥٠b = new byte[(int) ((((double) (i * 2)) * 1.25d) + 7200.0d)];
    }

    private void d() throws IllegalStateException {
        if (this.f٤٧٤٩a == null) {
            throw new IllegalStateException();
        }
    }

    public void e() {
        int iFlush = LameUtil.flush(this.f٤٧٥٠b);
        try {
            if (iFlush > 0) {
                this.f٤٧٥١c.write(this.f٤٧٥٠b, 0, iFlush);
                if (this.f٤٧٥١c != null) {
                    try {
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
            if (this.f٤٧٥١c != null) {
                try {
                } catch (IOException e7) {
                    e = e7;
                    e.printStackTrace();
                }
            }
        } finally {
            FileOutputStream fileOutputStream = this.f٤٧٥١c;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            LameUtil.close();
        }
    }

    public int g() {
        if (this.d.size() <= 0) {
            return 0;
        }
        b bVar = (b) this.d.remove(0);
        short[] sArrA = bVar.a();
        int iB = bVar.b();
        int iEncode = LameUtil.encode(sArrA, sArrA, iB, this.f٤٧٥٠b);
        if (iEncode > 0) {
            try {
                this.f٤٧٥١c.write(this.f٤٧٥٠b, 0, iEncode);
                return iB;
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        return iB;
    }

    public void c(short[] sArr, int i) {
        this.d.add(new b(sArr, i));
    }

    public Handler f() throws IllegalStateException {
        d();
        return this.f٤٧٤٩a;
    }

    public void h() throws IllegalStateException {
        d();
        this.f٤٧٤٩a.sendEmptyMessage(1);
    }

    public void onMarkerReached(AudioRecord audioRecord) {
    }

    public void onPeriodicNotification(AudioRecord audioRecord) {
        g();
    }

    public synchronized void start() {
        super/*java.lang.Thread*/.start();
        this.f٤٧٤٩a = new HandlerC٠٠٨٥a(getLooper(), this);
    }
}