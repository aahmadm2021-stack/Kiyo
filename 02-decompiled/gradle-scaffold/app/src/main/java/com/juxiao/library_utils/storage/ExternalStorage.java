package com.juxiao.library_utils.storage;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;

// Source file: SourceFile
class ExternalStorage {
    private static String NO_MEDIA_FILE_NAME;
    private static final String TAG;
    private static volatile com.juxiao.library_utils.storage.ExternalStorage instance;
    private android.content.Context context;
    private boolean hasPermission;
    private String sdkStorageRoot;

    static {
        return;
    }

    private ExternalStorage() {
        super();
        this.sdkStorageRoot = 0;
        this.hasPermission = 1;
    }

    private boolean checkPermission(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        int v1 = p0.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
        if (v1 == 0) {
            int p0 = p0.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE");
            if (p0 != 0) {
            } else {
                return 1;
            }
        }
        return 0;
    }

    private void createNoMediaFile(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append(p0);
        v1.append("/");
        v1.append(ExternalStorage.NO_MEDIA_FILE_NAME);
        String p0 = v1.toString();
        File v0 = new File(p0);
        try {
            boolean p0 = v0.exists();
            if (p0 == 0) {
                v0.createNewFile();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void createSubFolders() {
        File v0 = new File(this.sdkStorageRoot);
        boolean v1 = v0.exists();
        if (v1 != 0) {
            boolean v1 = v0.isDirectory();
            if (v1 == 0) {
                v0.delete();
            }
        }
        StorageType[] v0 = StorageType.values();
        if (0 < v0.length) {
            StringBuilder v5 = new StringBuilder();
            v5.append(this.sdkStorageRoot);
            String v4 = v0[0].getStoragePath();
            v5.append(v4);
            String v4 = v5.toString();
            boolean v4 = this.makeDirectory(v4);
            // loop back -> :goto_1d
        }
        if ((1 & v4) != 0) {
            this.createNoMediaFile(this.sdkStorageRoot);
        }
    }

    static com.juxiao.library_utils.storage.ExternalStorage getInstance() {
        if (ExternalStorage.instance == 0) {
            synchronized (ExternalStorage.class) {
                try {
                    if (ExternalStorage.instance == 0) {
                        ExternalStorage v1 = new ExternalStorage();
                        ExternalStorage.instance = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return ExternalStorage.instance;
    }

    private long getResidualSpace(String p0) {
        try {
            StatFs v0 = new StatFs(p0);
            int p0 = v0.getBlockSize();
            int p0 = v0.getAvailableBlocks();
        }
        return (((long) p0) * ((long) p0));
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private void loadStorageState(android.content.Context p0) {
        File v0 = Environment.getExternalStorageDirectory();
        String v0 = v0.getPath();
        StringBuilder v1 = new StringBuilder();
        v1.append(v0);
        v1.append("/");
        String p0 = p0.getPackageName();
        v1.append(p0);
        v1.append("/");
        String p0 = v1.toString();
        this.sdkStorageRoot = p0;
    }

    private boolean makeDirectory(String p0) {
        File v0 = new File(p0);
        boolean p0 = v0.exists();
        if (p0 == 0) {
            boolean p0 = v0.mkdirs();
        }
        return p0;
    }

    private String pathForName(String p0, com.juxiao.library_utils.storage.StorageType p1, boolean p2, boolean p3) {
        String p1 = this.getDirectoryByDirType(p1);
        StringBuilder v0 = new StringBuilder(p1);
        if (p2 == 0) {
            v0.append(p0);
        }
        String p0 = v0.toString();
        File p1 = new File(p0);
        if (p3 != 0) {
            boolean p3 = p1.exists();
            if (p3 != 0) {
                if (p2 != 0) {
                    boolean p3 = p1.isDirectory();
                    if (p3 == 0) {
                        if (p2 == 0) {
                            boolean p1 = p1.isDirectory();
                            if (p1 == 0) {
                                return p0;
                            }
                        }
                        return "";
                    }
                }
            }
        }
    }

    void checkStorageValid() {
        if (this.hasPermission != 0) {
            return;
        }
        boolean v0 = this.checkPermission(this.context);
        this.hasPermission = v0;
        if (v0 != 0) {
            this.createSubFolders();
        }
    }

    long getAvailableExternalSize() {
        long v0 = this.getResidualSpace(this.sdkStorageRoot);
        return v0;
    }

    String getDirectoryByDirType(com.juxiao.library_utils.storage.StorageType p0) {
        if (p0 == StorageType.TYPE_APPLICATION_FILES) {
            if (this.context != 0) {
                File p0 = this.context.getFilesDir();
                String v1 = p0.getAbsolutePath();
            }
            return v1;
        }
        if (p0 == StorageType.TYPE_APPLICATION_CACHE) {
            if (this.context != 0) {
                File p0 = this.context.getCacheDir();
                String v1 = p0.getAbsolutePath();
            }
            return v1;
        }
        new Object[][2][0] = this.sdkStorageRoot;
        String p0 = p0.getStoragePath();
        new Object[][2][1] = p0;
        String p0 = String.format("%s%s", new Object[][2]);
        return p0;
    }

    String getReadPath(String p0, com.juxiao.library_utils.storage.StorageType p1) {
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 != 0) {
            return "";
        }
        String p0 = this.pathForName("", p1, 0, 1);
        return p0;
    }

    String getWritePath(String p0, com.juxiao.library_utils.storage.StorageType p1) {
        String p0 = this.pathForName(p0, p1, 0, 0);
        return p0;
    }

    void init(android.content.Context p0, String p1) {
        Context p0 = p0.getApplicationContext();
        this.context = p0;
        boolean p0 = this.checkPermission(p0);
        this.hasPermission = p0;
        boolean p0 = TextUtils.isEmpty(p1);
        if (p0 == 0) {
            File p0 = new File(p1);
            boolean v0 = p0.exists();
            if (v0 == 0) {
                p0.mkdirs();
            }
            boolean v0 = p0.exists();
            if (v0 != 0) {
                boolean p0 = p0.isFile();
                if (p0 == 0) {
                    this.sdkStorageRoot = p1;
                    boolean v0 = p1.endsWith("/");
                    if (v0 == 0) {
                        StringBuilder v0 = new StringBuilder();
                        v0.append(p1);
                        v0.append("/");
                        String p0 = v0.toString();
                        this.sdkStorageRoot = p0;
                    }
                }
            }
        }
        boolean p0 = TextUtils.isEmpty(this.sdkStorageRoot);
        if (p0 != 0) {
            this.loadStorageState(this.context);
        }
        this.createSubFolders();
    }

    boolean isSdkStorageReady() {
        File v0 = Environment.getExternalStorageDirectory();
        String v0 = v0.getAbsolutePath();
        boolean v0 = this.sdkStorageRoot.startsWith(v0);
        if (v0 != 0) {
            String v0 = Environment.getExternalStorageState();
            boolean v0 = v0.equals("mounted");
            return v0;
        }
        return 1;
    }

}