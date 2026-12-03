package com.jph.takephoto.uitl;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.jph.takephoto.model.TException;
import com.jph.takephoto.model.TExceptionType;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import java.io.File;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// Source file: SourceFile
public class TUriParse {
    private static final String TAG;

    static {
        String v0 = IntentUtils.class.getName();
        TUriParse.TAG = v0;
    }

    public TUriParse() {
        super();
    }

    public static android.net.Uri convertFileUriToFileProviderUri(android.content.Context p0, android.net.Uri p1) {
        if (p1 == 0) {
            return 0;
        }
        String v1 = p1.getScheme();
        boolean v0 = "file".equals(v1);
        if (v0 != 0) {
            String p1 = p1.getPath();
            File v0 = new File(p1);
            Uri p0 = TUriParse.getUriForFile(0, v0);
            return p0;
        }
        return p1;
    }

    public static String getFilePathWithDocumentsUri(android.net.Uri p0, android.app.Activity p1) {
        if (p0 == 0) {
            return 0;
        }
        String v1 = 0.getScheme();
        boolean v0 = "content".equals(v1);
        if (v0 != 0) {
            String v0 = 0.getPath();
            boolean v0 = v0.contains("document");
            if (v0 != 0) {
                File v0 = TImageFiles.getTempFile(p1, 0);
                try {
                    ContentResolver p1 = p1.getContentResolver();
                    InputStream p0 = p1.openInputStream(0);
                    TImageFiles.inputStreamToFile(p0, v0);
                    String p0 = v0.getPath();
                }
                return p0;
                catch (FileNotFoundException e) {
                    e.printStackTrace();
                    TException p0 = new TException(TExceptionType.TYPE_NO_FIND);
                    throw p0;
                    String p0 = TUriParse.getFilePathWithUri(p0, TExceptionType.TYPE_NO_FIND);
                    return p0;
                }
            }
        }
    }

    public static String getFilePathWithUri(android.net.Uri p0, android.app.Activity p1) {
        if (p0 != 0) {
            File v0 = TUriParse.getFileWithUri(p0, p1);
            if (v0 == 0) {
            } else {
                String v0 = 0.getPath();
            }
            boolean v1 = TextUtils.isEmpty(v0);
            if (v1 == 0) {
                String p0 = TImageFiles.getMimeType(p1, p0);
                boolean p0 = TImageFiles.checkMimeType(p1, p0);
                if (p0 != 0) {
                    return v0;
                }
                TException p0 = new TException(TExceptionType.TYPE_NOT_IMAGE);
                throw p0;
            }
            TException p0 = new TException(TExceptionType.TYPE_URI_PARSE_FAIL);
            throw p0;
        }
        TException p0 = new TException(TExceptionType.TYPE_URI_NULL);
        throw p0;
    }

    public static java.io.File getFileWithUri(android.net.Uri p0, android.app.Activity p1) {
        String v0 = p0.getScheme();
        boolean v1 = "content".equals(v0);
        if (v1 != 0) {
            String[] v0 = new String[]{"_data"};
            try {
                ContentResolver v3 = p1.getContentResolver();
                Cursor v1 = v3.query(p0, v0, 0, 0, 0);
            }
            try {
                v1.moveToFirst();
                int v0 = v1.getColumnIndex(v0[0]);
                if (v0 >= 0) {
                    String p0 = v1.getString(v0);
                } else {
                    String v0 = p0.getAuthority();
                    String v3 = TConstant.getFileProviderName(p1);
                    boolean v0 = TextUtils.equals(v0, v3);
                    if (v0 != 0) {
                        String p0 = TUriParse.parseOwnUri(p1, p0);
                    }
                } else {
                }
            }
            v1.close();
            catch (Exception e) {
                catch (Throwable e) {
                    catch (Exception e) {
                        try {
                            e.printStackTrace();
                        }
                        if (0 != 0) {
                            0.close();
                            catch (Throwable e) {
                                catch (Throwable e) {
                                if (0 != 0) {
                                0.close();
                                }
                                throw e;
                                boolean p1 = "file".equals(v0);
                                if (p1 != 0) {
                                String p0 = e.getPath();
                                } else {
                                }
                                boolean p1 = TextUtils.isEmpty(0);
                                if (p1 != 0) {
                                } else {
                                File v2 = new File(0);
                                }
                                return v2;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static android.net.Uri getTempUri(android.content.Context p0) {
        Locale v2 = Locale.getDefault();
        SimpleDateFormat v0 = new SimpleDateFormat("yyyyMMdd_HHmmss", v2);
        Date v1 = new Date();
        String v0 = v0.format(v1);
        String v2 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_IMAGE);
        StringBuilder v3 = new StringBuilder();
        v3.append(v0);
        v3.append(".jpg");
        String v0 = v3.toString();
        File v1 = new File(v2, v0);
        File v0 = v1.getParentFile();
        boolean v0 = v0.exists();
        if (v0 == 0) {
            File v0 = v1.getParentFile();
            v0.mkdirs();
        }
        Uri p0 = TUriParse.getUriForFile(p0, v1);
        return p0;
    }

    public static android.net.Uri getTempUri(android.content.Context p0, java.io.File p1) {
        File v0 = p1.getParentFile();
        boolean v0 = v0.exists();
        if (v0 == 0) {
            File v0 = p1.getParentFile();
            v0.mkdirs();
        }
        Uri p0 = TUriParse.getUriForFile(p0, p1);
        return p0;
    }

    public static android.net.Uri getTempUri(android.content.Context p0, String p1) {
        File v0 = new File(p1);
        Uri p0 = TUriParse.getTempUri(p0, v0);
        return p0;
    }

    public static android.net.Uri getUriForFile(android.content.Context p0, java.io.File p1) {
        String v0 = TConstant.getFileProviderName(p0);
        Uri p0 = FileProvider.getUriForFile(p0, v0, p1);
        return p0;
    }

    public static String parseOwnUri(android.content.Context p0, android.net.Uri p1) {
        if (p1 == 0) {
            return 0;
        }
        String v0 = p1.getAuthority();
        String p0 = TConstant.getFileProviderName(0);
        boolean p0 = TextUtils.equals(v0, p0);
        if (p0 != 0) {
            String p1 = p1.getPath();
            String p1 = p1.replace("camera_photos/", "");
            File p0 = new File(p1);
            String p0 = p0.getAbsolutePath();
        } else {
            String p0 = p1.getPath();
        }
        return p0;
    }

}