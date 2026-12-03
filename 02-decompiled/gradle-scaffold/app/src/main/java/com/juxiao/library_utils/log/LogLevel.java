package com.juxiao.library_utils.log;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/juxiao/library_utils/log/LogLevel;>;
public final enum LogLevel {
    private static final com.juxiao.library_utils.log.LogLevel[] $VALUES;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_ALL;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_DEBUG;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_ERROR;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_INFO;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_NONE;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_VERBOSE;
    public static final com.juxiao.library_utils.log.LogLevel LEVEL_WARNING;
    public int levelInt;

    static {
        LogLevel v0 = new LogLevel("LEVEL_ALL", 0, 0);
        LogLevel.LEVEL_ALL = v0;
        LogLevel v1 = new LogLevel("LEVEL_VERBOSE", 1, 2);
        LogLevel.LEVEL_VERBOSE = v1;
        LogLevel v3 = new LogLevel("LEVEL_DEBUG", 2, 3);
        LogLevel.LEVEL_DEBUG = v3;
        LogLevel v6 = new LogLevel("LEVEL_INFO", 3, 4);
        LogLevel.LEVEL_INFO = v6;
        LogLevel v8 = new LogLevel("LEVEL_WARNING", 4, 5);
        LogLevel.LEVEL_WARNING = v8;
        LogLevel v10 = new LogLevel("LEVEL_ERROR", 5, 6);
        LogLevel.LEVEL_ERROR = v10;
        LogLevel v12 = new LogLevel("LEVEL_NONE", 6, 99);
        LogLevel.LEVEL_NONE = v12;
        new LogLevel[][7][0] = v0;
        new LogLevel[][7][1] = v1;
        new LogLevel[][7][2] = v3;
        new LogLevel[][7][3] = v6;
        new LogLevel[][7][4] = v8;
        new LogLevel[][7][5] = v10;
        new LogLevel[][7][6] = v12;
        LogLevel.$VALUES = new LogLevel[][7];
    }

    // Signature: (I)V
    private LogLevel(String p0, int p1, int p2) {
        super(p0, p1);
        this.levelInt = p2;
    }

    public static com.juxiao.library_utils.log.LogLevel valueOf(String p0) {
        Enum p0 = Enum.valueOf(LogLevel.class, p0);
        return ((LogLevel) p0);
    }

    public static com.juxiao.library_utils.log.LogLevel[] values() {
        Object v0 = LogLevel.$VALUES.clone();
        return ((LogLevel[]) v0);
    }

}