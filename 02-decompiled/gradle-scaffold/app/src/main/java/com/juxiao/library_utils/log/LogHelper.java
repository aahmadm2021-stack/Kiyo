package com.juxiao.library_utils.log;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

// Source file: SourceFile
public class LogHelper {
    private static final int DEFAULT_TIME;
    private static final String LOG_ZIP_FILE_NAME;
    private static volatile com.juxiao.library_utils.log.LogHelper instance;

    private LogHelper() {
        super();
    }

    // Signature: (Ljava/util/List<Ljava/io/File;>;)Ljava/io/File;
    private java.io.File compressFile(java.util.List p0) {
        int v1 = p0.size();
        if (v1 <= 0) {
            return 0;
        }
        try {
            String v5 = LogProxy.getLogPath();
            new Object[][2][0] = v5;
            new Object[][2][1] = "logsZip.zip";
            String v3 = String.format("%s/%s", new Object[][2]);
            StringBuilder v4 = new StringBuilder();
            v4.append("zipPath = ");
            v4.append(v3);
            String v4 = v4.toString();
            LogUtil.v("compressFile", v4);
            File v4 = new File(v3);
            boolean v5 = v4.exists();
            if (v5 != 0) {
                v4.delete();
            }
            v4.createNewFile();
            FileOutputStream v5 = new FileOutputStream(v3);
            ZipOutputStream v3 = new ZipOutputStream(v5);
            Iterator p0 = p0.iterator();
            boolean v5 = p0.hasNext();
            if (v5 != 0) {
                Object v5 = p0.next();
                if (((File) v5) == 0) { /* -> :cond_56 */ }
                boolean v7 = ((File) v5).exists();
                if (v7 == 0) {
                    // loop back -> :goto_56
                }
                String v8 = ((File) v5).getName();
                ZipEntry v7 = new ZipEntry(v8);
                v3.putNextEntry(v7);
                FileInputStream v7 = new FileInputStream(((File) v5));
                int v5 = v7.read(new byte[][1024]);
                if (v5 > 0) {
                    v3.write(new byte[][1024], 0, v5);
                    // loop back -> :goto_7c
                }
                v7.close();
                // loop back -> :goto_56
            }
            v3.closeEntry();
            v3.close();
        }
        return v4;
        catch (Exception e) {
            StringBuilder v1 = new StringBuilder();
            v1.append("compress logs file error = ");
            String p0 = e.getMessage();
            v1.append(p0);
            String p0 = v1.toString();
            LogUtil.e("compressFile", p0);
            return 0;
        }
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public static java.util.List getDefaultLogFilePath() {
        ArrayList v0 = new ArrayList();
        if (0 < 7) {
            String v5 = LogProxy.getLogPath();
            new Object[][2][0] = v5;
            String v5 = LogProxy.getLogName(0);
            new Object[][2][1] = v5;
            String v4 = String.format("%s/%s", new Object[][2]);
            v0.add(v4);
            String v4 = LogProxy.getLogPath();
            new Object[][2][0] = v4;
            String v4 = LogProxy.getUEHLogName(0);
            new Object[][2][1] = v4;
            String v3 = String.format("%s/%s", new Object[][2]);
            v0.add(v3);
            // loop back -> :goto_7
        }
        return v0;
    }

    public static com.juxiao.library_utils.log.LogHelper getInstance() {
        if (LogHelper.instance == 0) {
            synchronized (LogHelper.class) {
                try {
                    if (LogHelper.instance == 0) {
                        LogHelper v1 = new LogHelper();
                        LogHelper.instance = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return LogHelper.instance;
    }

    // Signature: (I)Ljava/util/List<Ljava/lang/String;>;
    public static java.util.List getLogFilePath(int p0) {
        ArrayList v0 = new ArrayList();
        if (1 <= p0) {
            String v5 = LogProxy.getLogPath();
            new Object[][2][0] = v5;
            String v7 = LogProxy.getLogName((1 + -1));
            new Object[][2][1] = v7;
            String v4 = String.format("%s/%s", new Object[][2]);
            v0.add(v4);
            String v4 = LogProxy.getLogPath();
            new Object[][2][0] = v4;
            String v4 = LogProxy.getUEHLogName((1 + -1));
            new Object[][2][1] = v4;
            String v3 = String.format("%s/%s", new Object[][2]);
            v0.add(v3);
            // loop back -> :goto_7
        }
        return v0;
    }

    public java.io.File getLogFile() {
        List v1 = LogHelper.getDefaultLogFilePath();
        File v0 = this.getLogFile(0, v1);
        return v0;
    }

    // Signature: (ZLjava/util/List<Ljava/lang/String;>;)Ljava/io/File;
    public java.io.File getLogFile(boolean p0, java.util.List p1) {
        try {
            LogProxy.flushToDisk();
            ArrayList v1 = new ArrayList();
            if (p1 != 0) {
                Iterator p1 = p1.iterator();
                boolean v2 = p1.hasNext();
                if (v2 != 0) {
                    Object v2 = p1.next();
                    boolean v3 = TextUtils.isEmpty(((String) v2));
                    if (v3 != 0) { /* -> :cond_f */ }
                    File v3 = new File(((String) v2));
                    boolean v2 = v3.exists();
                    if (v2 == 0) { /* -> :cond_f */ }
                    v1.add(v3);
                    // loop back -> :goto_f
                }
            }
            if (p0 != 0) {
                String v3 = LogProxy.getLogFileSuffix();
                new Object[][1][0] = v3;
                String p0 = String.format("^.*(\\%s$)", new Object[][1]);
                Pattern p0 = Pattern.compile(p0);
            } else {
            }
            String v3 = LogProxy.getLogPath();
            File v2 = new File(v3);
            File[] v2 = v2.listFiles();
            if (v2 != 0) {
                if (0 < v2.length) {
                    if (0 != 0) {
                        String v5 = v2[0].getName();
                        Matcher v5 = 0.matcher(v5);
                        boolean v5 = v5.matches();
                        if (v5 != 0) {
                            v1.add(v2[0]);
                        } else {
                            boolean v5 = v2[0].isFile();
                            if (v5 != 0) {
                                String v5 = v2[0].getName();
                                boolean v5 = v5.contains(".dmp");
                                if (v5 != 0) {
                                v1.add(v2[0]);
                                }
                            }
                        }
                        // loop back -> :goto_58
                        File p0 = this.compressFile(v1);
                    }
                    return p0;
                    catch (Exception e) {
                        StringBuilder p1 = new StringBuilder();
                        p1.append("compress logs file error = ");
                        p1.append(e);
                        String p0 = p1.toString();
                        LogUtil.e("getLog", p0);
                        return 0;
                    }
                }
            }
        }
    }

}