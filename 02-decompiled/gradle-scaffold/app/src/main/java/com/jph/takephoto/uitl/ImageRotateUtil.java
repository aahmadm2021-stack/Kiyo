package com.jph.takephoto.uitl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.File;
import java.io.FileOutputStream;

// Source file: SourceFile
public class ImageRotateUtil {
    private ImageRotateUtil() {
        super();
    }

    private int getBitmapDegree(String p0) {
        try {
            ExifInterface v1 = new ExifInterface(p0);
            int p0 = v1.getAttributeInt("Orientation", 1);
        }
        if (p0 != 3) {
            if (p0 != 6) {
                if (p0 != 8) {
                } else {
                    catch (IOException e) {
                        e.printStackTrace();
                        return 180;
                    }
                }
            }
        }
    }

    public static com.jph.takephoto.uitl.ImageRotateUtil of() {
        ImageRotateUtil v0 = new ImageRotateUtil();
        return v0;
    }

    private android.graphics.Bitmap rotateBitmapByDegree(android.graphics.Bitmap p0, int p1) {
        Matrix v5 = new Matrix();
        v5.postRotate(((float) p1));
        try {
            int v3 = p0.getWidth();
            int v4 = p0.getHeight();
            Bitmap p1 = Bitmap.createBitmap(p0, 0, 0, v3, v4, v5, 1);
        }
        catch (OutOfMemoryError e) {
            if (0 == 0) {
            }
            if (p0 != p0) {
                p0.recycle();
            }
            return p0;
        }
    }

    public void correctImage(android.content.Context p0, android.net.Uri p1) {
        String p0 = TUriParse.parseOwnUri(p0, p1);
        this.correctImage(p0);
    }

    public void correctImage(String p0) {
        int v0 = this.getBitmapDegree(p0);
        if (v0 != 0) {
            Bitmap v1 = BitmapFactory.decodeFile(p0);
            if (v1 == 0) {
                return;
            }
            Bitmap v0 = this.rotateBitmapByDegree(v1, v0);
            if (v0 == 0) {
                return;
            }
            try {
                File v3 = new File(p0);
                FileOutputStream v2 = new FileOutputStream(v3);
                v0.compress(Bitmap$CompressFormat.JPEG, 100, v2);
            }
            catch (OutOfMemoryError e) {
                catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}