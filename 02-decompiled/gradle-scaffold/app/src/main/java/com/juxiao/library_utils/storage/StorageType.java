package com.juxiao.library_utils.storage;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/juxiao/library_utils/storage/StorageType;>;
public final enum StorageType {
    private static final com.juxiao.library_utils.storage.StorageType[] $VALUES;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_APPLICATION_CACHE;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_APPLICATION_FILES;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_AUDIO;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_BUNDLE;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_FILE;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_IMAGE;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_LOG;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_TEMP;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_THUMB_IMAGE;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_THUMB_VIDEO;
    public static final com.juxiao.library_utils.storage.StorageType TYPE_VIDEO;
    private com.juxiao.library_utils.storage.StorageType$DirectoryName storageDirectoryName;
    private long storageMinSize;

    static {
        StorageType v0 = new StorageType("TYPE_LOG", 0, StorageType$DirectoryName.LOG_DIRECTORY_NAME);
        StorageType.TYPE_LOG = v0;
        StorageType v1 = new StorageType("TYPE_TEMP", 1, StorageType$DirectoryName.TEMP_DIRECTORY_NAME);
        StorageType.TYPE_TEMP = v1;
        StorageType v2 = new StorageType("TYPE_FILE", 2, StorageType$DirectoryName.FILE_DIRECTORY_NAME);
        StorageType.TYPE_FILE = v2;
        StorageType v4 = new StorageType("TYPE_AUDIO", 3, StorageType$DirectoryName.AUDIO_DIRECTORY_NAME);
        StorageType.TYPE_AUDIO = v4;
        StorageType v6 = new StorageType("TYPE_IMAGE", 4, StorageType$DirectoryName.IMAGE_DIRECTORY_NAME);
        StorageType.TYPE_IMAGE = v6;
        StorageType v8 = new StorageType("TYPE_VIDEO", 5, StorageType$DirectoryName.VIDEO_DIRECTORY_NAME);
        StorageType.TYPE_VIDEO = v8;
        StorageType v10 = new StorageType("TYPE_THUMB_IMAGE", 6, StorageType$DirectoryName.THUMB_DIRECTORY_NAME);
        StorageType.TYPE_THUMB_IMAGE = v10;
        StorageType v14 = new StorageType("TYPE_THUMB_VIDEO", 7, StorageType$DirectoryName.THUMB_DIRECTORY_NAME);
        StorageType.TYPE_THUMB_VIDEO = v14;
        StorageType v12 = new StorageType("TYPE_APPLICATION_FILES", 8, StorageType$DirectoryName.TYPE_APPLICATION_FILES);
        StorageType.TYPE_APPLICATION_FILES = v12;
        StorageType v13 = new StorageType("TYPE_APPLICATION_CACHE", 9, StorageType$DirectoryName.TYPE_APPLICATION_CACHE);
        StorageType.TYPE_APPLICATION_CACHE = v13;
        StorageType v11 = new StorageType("TYPE_BUNDLE", 10, StorageType$DirectoryName.BUNDLE_DIRECTORY_NAME);
        StorageType.TYPE_BUNDLE = v11;
        new StorageType[][11][0] = v0;
        new StorageType[][11][1] = v1;
        new StorageType[][11][2] = v2;
        new StorageType[][11][3] = v4;
        new StorageType[][11][4] = v6;
        new StorageType[][11][5] = v8;
        new StorageType[][11][6] = v10;
        new StorageType[][11][7] = v14;
        new StorageType[][11][8] = v12;
        new StorageType[][11][9] = v13;
        new StorageType[][11][10] = v11;
        StorageType.$VALUES = new StorageType[][11];
    }

    // Signature: (Lcom/juxiao/library_utils/storage/StorageType$DirectoryName;)V
    private StorageType(String p0, int p1, com.juxiao.library_utils.storage.StorageType$DirectoryName p2) {
        this.<init>(p0, p1, p2, 20971520, v5);
    }

    // Signature: (Lcom/juxiao/library_utils/storage/StorageType$DirectoryName;J)V
    private StorageType(String p0, int p1, com.juxiao.library_utils.storage.StorageType$DirectoryName p2, long p3) {
        super(p0, p1);
        this.storageDirectoryName = p2;
        this.storageMinSize = p3;
    }

    public static com.juxiao.library_utils.storage.StorageType valueOf(String p0) {
        Enum p0 = Enum.valueOf(StorageType.class, p0);
        return ((StorageType) p0);
    }

    public static com.juxiao.library_utils.storage.StorageType[] values() {
        Object v0 = StorageType.$VALUES.clone();
        return ((StorageType[]) v0);
    }

    public long getStorageMinSize() {
        return this.storageMinSize;
    }

    public String getStoragePath() {
        String v0 = this.storageDirectoryName.getPath();
        return v0;
    }

    // === Inner / Anonymous Class: StorageType$DirectoryName ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/juxiao/library_utils/storage/StorageType$DirectoryName;>;
    final enum StorageType$DirectoryName {
        private static final com.juxiao.library_utils.storage.StorageType$DirectoryName[] $VALUES;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName AUDIO_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName BUNDLE_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName FILE_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName IMAGE_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName LOG_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName TEMP_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName THUMB_DIRECTORY_NAME;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName TYPE_APPLICATION_CACHE;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName TYPE_APPLICATION_FILES;
        public static final com.juxiao.library_utils.storage.StorageType$DirectoryName VIDEO_DIRECTORY_NAME;
        private String path;

        static {
            StorageType$DirectoryName v0 = new StorageType$DirectoryName("AUDIO_DIRECTORY_NAME", 0, "audio/");
            StorageType$DirectoryName.AUDIO_DIRECTORY_NAME = v0;
            StorageType$DirectoryName v1 = new StorageType$DirectoryName("FILE_DIRECTORY_NAME", 1, "file/");
            StorageType$DirectoryName.FILE_DIRECTORY_NAME = v1;
            StorageType$DirectoryName v2 = new StorageType$DirectoryName("LOG_DIRECTORY_NAME", 2, "log/");
            StorageType$DirectoryName.LOG_DIRECTORY_NAME = v2;
            StorageType$DirectoryName v4 = new StorageType$DirectoryName("TEMP_DIRECTORY_NAME", 3, "temp/");
            StorageType$DirectoryName.TEMP_DIRECTORY_NAME = v4;
            StorageType$DirectoryName v6 = new StorageType$DirectoryName("IMAGE_DIRECTORY_NAME", 4, "image/");
            StorageType$DirectoryName.IMAGE_DIRECTORY_NAME = v6;
            StorageType$DirectoryName v8 = new StorageType$DirectoryName("THUMB_DIRECTORY_NAME", 5, "thumb/");
            StorageType$DirectoryName.THUMB_DIRECTORY_NAME = v8;
            StorageType$DirectoryName v10 = new StorageType$DirectoryName("VIDEO_DIRECTORY_NAME", 6, "video/");
            StorageType$DirectoryName.VIDEO_DIRECTORY_NAME = v10;
            StorageType$DirectoryName v12 = new StorageType$DirectoryName("TYPE_APPLICATION_FILES", 7, "files/");
            StorageType$DirectoryName.TYPE_APPLICATION_FILES = v12;
            StorageType$DirectoryName v14 = new StorageType$DirectoryName("TYPE_APPLICATION_CACHE", 8, "cache/");
            StorageType$DirectoryName.TYPE_APPLICATION_CACHE = v14;
            StorageType$DirectoryName v13 = new StorageType$DirectoryName("BUNDLE_DIRECTORY_NAME", 9, "bundle/");
            StorageType$DirectoryName.BUNDLE_DIRECTORY_NAME = v13;
            new StorageType$DirectoryName[][10][0] = v0;
            new StorageType$DirectoryName[][10][1] = v1;
            new StorageType$DirectoryName[][10][2] = v2;
            new StorageType$DirectoryName[][10][3] = v4;
            new StorageType$DirectoryName[][10][4] = v6;
            new StorageType$DirectoryName[][10][5] = v8;
            new StorageType$DirectoryName[][10][6] = v10;
            new StorageType$DirectoryName[][10][7] = v12;
            new StorageType$DirectoryName[][10][8] = v14;
            new StorageType$DirectoryName[][10][9] = v13;
            StorageType$DirectoryName.$VALUES = new StorageType$DirectoryName[][10];
        }

        // Signature: (Ljava/lang/String;)V
        private StorageType$DirectoryName(String p0, int p1, String p2) {
            super(p0, p1);
            this.path = p2;
        }

        public static com.juxiao.library_utils.storage.StorageType$DirectoryName valueOf(String p0) {
            Enum p0 = Enum.valueOf(StorageType$DirectoryName.class, p0);
            return ((StorageType$DirectoryName) p0);
        }

        public static com.juxiao.library_utils.storage.StorageType$DirectoryName[] values() {
            Object v0 = StorageType$DirectoryName.$VALUES.clone();
            return ((StorageType$DirectoryName[]) v0);
        }

        public String getPath() {
            return this.path;
        }

    }
}
