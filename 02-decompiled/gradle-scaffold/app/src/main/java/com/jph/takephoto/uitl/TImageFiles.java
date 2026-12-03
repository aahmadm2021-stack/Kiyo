package com.jph.takephoto.uitl;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.blankj.utilcode.util.ToastUtils;
import com.jph.takephoto.model.TException;
import com.jph.takephoto.model.TExceptionType;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

// Source file: SourceFile
public class TImageFiles {
    private static final String TAG;

    static {
        String v0 = IntentUtils.class.getName();
        TImageFiles.TAG = v0;
    }

    public TImageFiles() {
        super();
    }

    public static boolean checkMimeType(android.content.Context p0, String p1) {
        boolean p0 = TextUtils.isEmpty(p1);
        if (p0 != 0) {
        } else {
            String p1 = p1.toLowerCase();
            boolean p0 = ".jpg|.gif|.png|.bmp|.jpeg|.webp|".contains(p1);
            if (p0 != 0) {
            }
        }
        if (1 == 0) {
            ToastUtils.r(R.string.tip_type_not_image);
        }
        return 1;
    }

    public static String getMimeType(android.app.Activity p0, android.net.Uri p1) {
        String v0 = p1.getScheme();
        boolean v0 = "content".equals(v0);
        if (v0 != 0) {
            MimeTypeMap v0 = MimeTypeMap.getSingleton();
            ContentResolver v1 = p0.getContentResolver();
            String v1 = v1.getType(p1);
            String v0 = v0.getExtensionFromMimeType(v1);
            boolean v1 = TextUtils.isEmpty(v0);
            if (v1 != 0) {
                String v1 = p1.getPath();
                File v0 = new File(v1);
                Uri v0 = Uri.fromFile(v0);
                String v0 = v0.toString();
                String v0 = MimeTypeMap.getFileExtensionFromUrl(v0);
                String v1 = p1.getPath();
                File v0 = new File(v1);
                Uri v0 = Uri.fromFile(v0);
                String v0 = v0.toString();
                String v0 = MimeTypeMap.getFileExtensionFromUrl(v0);
                boolean v1 = TextUtils.isEmpty(v0);
                if (v1 != 0) {
                    MimeTypeMap v0 = MimeTypeMap.getSingleton();
                    ContentResolver v1 = p0.getContentResolver();
                    String v1 = v1.getType(p1);
                    String v0 = v0.getExtensionFromMimeType(v1);
                }
            }
            boolean v1 = TextUtils.isEmpty(v0);
            if (v1 != 0) {
                File v0 = TUriParse.getFileWithUri(p1, p0);
                if (v0 == 0) {
                } else {
                    File p0 = TUriParse.getFileWithUri(p1, "");
                    String p0 = p0.getName();
                }
                String v0 = TImageFiles.getMimeTypeByFileName(p0);
            }
            return v0;
        }
    }

    public static String getMimeTypeByFileName(String p0) {
        boolean v0 = StringUtils.isEmpty(p0);
        if (v0 != 0) {
            return "";
        }
        int v1 = "".lastIndexOf(".");
        if (v1 == -1) {
        } else {
            int v0 = "".lastIndexOf(0);
        }
        int v1 = "".length();
        String p0 = "".substring(v0, v1);
        return p0;
    }

    public static java.io.File getTempFile(android.app.Activity p0, android.net.Uri p1) {
        String p1 = TImageFiles.getMimeType(p0, p1);
        boolean v0 = TImageFiles.checkMimeType(p0, p1);
        if (v0 != 0) {
            File p0 = p0.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            boolean v0 = p0.exists();
            if (v0 == 0) {
                p0.mkdirs();
            }
            StringBuilder v1 = new StringBuilder();
            UUID v2 = UUID.randomUUID();
            String v2 = v2.toString();
            v1.append(v2);
            v1.append(".");
            v1.append(p1);
            String p1 = v1.toString();
            File v0 = new File(p0, p1);
            return v0;
        }
        TException p0 = new TException(TExceptionType.TYPE_NOT_IMAGE);
        throw p0;
    }

    public static void inputStreamToFile(java.io.InputStream p0, java.io.File p1) {
        if (p1 != 0) {
            try {
                FileOutputStream v1 = new FileOutputStream(p1);
            }
            try {
                int v0 = p0.read(new byte[][10240]);
                if (v0 != -1) {
                    v1.write(new byte[][10240], 0, v0);
                }
                // loop back -> :goto_c
            }
            try {
                v1.flush();
                v1.close();
                p0.close();
            }
            catch (IOException e) {
                e.printStackTrace();
                return;
                catch (Throwable e) {
                    catch (IOException e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (IOException e) {
                                try {
                                StringBuilder v1 = new StringBuilder();
                                v1.append("InputStream 写入文件出错:");
                                String p1 = e.toString();
                                v1.append(p1);
                                TException p1 = new TException(TExceptionType.TYPE_WRITE_FAIL);
                                throw p1;
                                }
                                try {
                                v1.flush();
                                v1.close();
                                e.close();
                                }
                                catch (IOException e) {
                                e.printStackTrace();
                                throw p1;
                                TException p0 = new TException(TExceptionType.TYPE_WRITE_FAIL);
                                throw p0;
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void writeToFile(android.graphics.Bitmap p0, android.net.Uri p1) {
        if (p0 == 0) {
            return;
        }
        String p1 = p1.getPath();
        File v0 = new File(p1);
        ByteArrayOutputStream p1 = new ByteArrayOutputStream();
        p0.compress(Bitmap$CompressFormat.JPEG, 100, p1);
        try {
            FileOutputStream v1 = new FileOutputStream(v0);
        }
        try {
            byte[] p0 = p1.toByteArray();
            v1.write(p0);
            p1.flush();
            v1.flush();
        }
        try {
            v1.close();
            p1.close();
        }
        catch (IOException e) {
            catch (Throwable e) {
                catch (IOException e) {
                    try {
                        e.printStackTrace();
                    }
                    if (e != 0) {
                        try {
                            e.close();
                            p1.close();
                        }
                        catch (IOException e) {
                            catch (IOException e) {
                                e.printStackTrace();
                                return;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                if (e == 0) { /* -> :cond_5a */ }
                                try {
                                e.close();
                                p1.close();
                                }
                                catch (IOException e) {
                                e.printStackTrace();
                                throw e;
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