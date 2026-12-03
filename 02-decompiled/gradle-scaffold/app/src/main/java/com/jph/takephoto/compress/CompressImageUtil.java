package com.jph.takephoto.compress;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import com.jph.takephoto.uitl.TFileUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

// Source file: SourceFile
public class CompressImageUtil {
    private com.jph.takephoto.compress.CompressConfig config;
    private android.content.Context context;
    android.os.Handler mhHandler;

    public CompressImageUtil(android.content.Context p0, com.jph.takephoto.compress.CompressConfig p1) {
        super();
        Handler v0 = new Handler();
        this.mhHandler = v0;
        this.context = p0;
        if (p1 == 0) {
            CompressConfig p1 = CompressConfig.ofDefaultConfig();
        }
        this.config = p1;
    }

    public static void a(boolean p0, com.jph.takephoto.compress.CompressImageUtil$CompressListener p1, String p2, String p3) {
        CompressImageUtil.lambda$sendMsg$1(p0, p1, p2, p3);
    }

    public static void b(com.jph.takephoto.compress.CompressImageUtil p0, android.graphics.Bitmap p1, String p2, com.jph.takephoto.compress.CompressImageUtil$CompressListener p3) {
        p0.lambda$compressImageByQuality$0(p1, p2, p3);
    }

    private void compressImageByPixel(String p0, com.jph.takephoto.compress.CompressImageUtil$CompressListener p1) {
        if (p0 == 0) {
            this.sendMsg(0, p0, "要压缩的文件不存在", p1);
            return;
        }
        BitmapFactory$Options v1 = new BitmapFactory$Options();
        v1.inJustDecodeBounds = 1;
        BitmapFactory.decodeFile(p0, v1);
        v1.inJustDecodeBounds = 0;
        int v4 = this.config.getMaxPixel();
        if (v1.outWidth >= v1.outHeight) {
            if (Double.compare(((float) v1.outWidth), ((float) v4)) > 0) {
            } else {
                if ((((int) (((float) v1.outWidth) / ((float) v4))) + 1) < v1.outHeight) {
                    if (Double.compare(((float) v1.outHeight), ((float) v4)) > 0) {
                        // loop back -> :goto_2a
                    }
                }
            }
            v1.inSampleSize = 1;
            v1.inPreferredConfig = Bitmap$Config.ARGB_8888;
            v1.inPurgeable = 1;
            v1.inInputShareable = 1;
            Bitmap v0 = BitmapFactory.decodeFile(p0, v1);
            boolean v1 = this.config.isEnableQualityCompress();
            if (v1 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("CLASS : CompressImageUtil --> METHOD_NAME : compressImageByPixel --> FILED : imgPath ");
                v1.append(p0);
                String v1 = v1.toString();
                LogUtil.w("CompressImage", v1);
                this.compressImageByQuality(v0, p0, p1);
            } else {
                File v1 = new File(p0);
                File p0 = this.getThumbnailFile(v1);
                FileOutputStream v2 = new FileOutputStream(p0);
                v0.compress(Bitmap$CompressFormat.JPEG, 100, v2);
                String p0 = p0.getPath();
                p1.onCompressSuccess(p0);
            }
        }
    }

    private void compressImageByQuality(android.graphics.Bitmap p0, String p1, com.jph.takephoto.compress.CompressImageUtil$CompressListener p2) {
        if (p0 == 0) {
            this.sendMsg(0, p1, "像素压缩失败,bitmap is null", p2);
            return;
        }
        ThreadUtil$ThreadPool v0 = ThreadUtil.getThreadPool();
        b v1 = new b(this, 0, p1, p2);
        v0.execute(v1);
    }

    private java.io.File getThumbnailFile(java.io.File p0) {
        if (p0 != 0) {
            boolean v0 = p0.exists();
            if (v0 == 0) {
            } else {
                File p0 = TFileUtils.getPhotoCacheDir(this.context, p0);
            }
        }
        return p0;
    }

    private void lambda$compressImageByQuality$0(android.graphics.Bitmap p0, String p1, com.jph.takephoto.compress.CompressImageUtil$CompressListener p2) {
        ByteArrayOutputStream v1 = new ByteArrayOutputStream();
        p0.compress(Bitmap$CompressFormat.JPEG, 100, v1);
        byte[] v2 = v1.toByteArray();
        int v4 = this.config.getMaxSize();
        if (v2.length > v4) {
            v1.reset();
            if ((100 + -5) <= 5) {
            }
            p0.compress(Bitmap$CompressFormat.JPEG, 5, v1);
            if (5 != 5) { /* -> :cond_e */ }
        }
        try {
            StringBuilder p0 = new StringBuilder();
            p0.append("CLASS : CompressImageUtil --> METHOD_NAME : compressImageByQuality --> FILED : imgPath ");
            p0.append(p1);
            String p0 = p0.toString();
            LogUtil.w("CompressImage", p0);
            File p0 = new File(p1);
            File p0 = this.getThumbnailFile(p0);
            StringBuilder v2 = new StringBuilder();
            v2.append("CLASS : CompressImageUtil --> METHOD_NAME : compressImageByQuality --> FILED : thumbnailFile ");
            v2.append(p0);
            String v2 = v2.toString();
            LogUtil.w("CompressImage", v2);
            FileOutputStream v0 = new FileOutputStream(p0);
            byte[] v1 = v1.toByteArray();
            v0.write(v1);
            v0.flush();
            v0.close();
            String p0 = p0.getPath();
            this.sendMsg(1, p0, 0, p2);
        }
        catch (Exception e) {
            this.sendMsg(0, p1, "质量压缩失败", p2);
            e.printStackTrace();
        }
    }

    private static void lambda$sendMsg$1(boolean p0, com.jph.takephoto.compress.CompressImageUtil$CompressListener p1, String p2, String p3) {
        if (p0 != 0) {
            p1.onCompressSuccess(p2);
        } else {
            p1.onCompressFailed(p2, p3);
        }
    }

    private void sendMsg(boolean p0, String p1, String p2, com.jph.takephoto.compress.CompressImageUtil$CompressListener p3) {
        c v1 = new c(p0, p3, p1, p2);
        this.mhHandler.post(v1);
    }

    public void compress(String p0, com.jph.takephoto.compress.CompressImageUtil$CompressListener p1) {
        boolean v0 = this.config.isEnablePixelCompress();
        if (v0 != 0) {
            try {
                StringBuilder v1 = new StringBuilder();
                v1.append("CLASS : CompressImageUtil --> METHOD_NAME : compress --> FILED : imagePath ");
                v1.append(p0);
                String v1 = v1.toString();
                LogUtil.w("CompressImage", v1);
                this.compressImageByPixel(p0, p1);
            }
            catch (FileNotFoundException e) {
                String v3 = e.toString();
                new Object[][1][0] = v3;
                String v1 = String.format("图片压缩失败,%s", new Object[][1]);
                p1.onCompressFailed(p0, v1);
                e.printStackTrace();
                Bitmap v0 = BitmapFactory.decodeFile(p0);
                this.compressImageByQuality(v0, p0, p1);
            }
        }
    }

    // === Inner / Anonymous Class: CompressImageUtil$CompressListener ===
    // Source file: SourceFile
    public abstract interface CompressImageUtil$CompressListener {
        public abstract void onCompressFailed(String p0, String p1);

        public abstract void onCompressSuccess(String p0);

    }
}
