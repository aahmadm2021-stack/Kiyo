package com.jph.takephoto.model;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/jph/takephoto/model/TExceptionType;>;
public final enum TExceptionType {
    private static final com.jph.takephoto.model.TExceptionType[] $VALUES;
    public static final com.jph.takephoto.model.TExceptionType TYPE_NOT_IMAGE;
    public static final com.jph.takephoto.model.TExceptionType TYPE_NO_CAMERA;
    public static final com.jph.takephoto.model.TExceptionType TYPE_NO_FIND;
    public static final com.jph.takephoto.model.TExceptionType TYPE_NO_MATCH_CROP_INTENT;
    public static final com.jph.takephoto.model.TExceptionType TYPE_NO_MATCH_PICK_INTENT;
    public static final com.jph.takephoto.model.TExceptionType TYPE_URI_NULL;
    public static final com.jph.takephoto.model.TExceptionType TYPE_URI_PARSE_FAIL;
    public static final com.jph.takephoto.model.TExceptionType TYPE_WRITE_FAIL;
    String stringValue;

    private static com.jph.takephoto.model.TExceptionType[] $values() {
        new TExceptionType[][8][0] = TExceptionType.TYPE_NOT_IMAGE;
        new TExceptionType[][8][1] = TExceptionType.TYPE_WRITE_FAIL;
        new TExceptionType[][8][2] = TExceptionType.TYPE_URI_NULL;
        new TExceptionType[][8][3] = TExceptionType.TYPE_URI_PARSE_FAIL;
        new TExceptionType[][8][4] = TExceptionType.TYPE_NO_MATCH_PICK_INTENT;
        new TExceptionType[][8][5] = TExceptionType.TYPE_NO_MATCH_CROP_INTENT;
        new TExceptionType[][8][6] = TExceptionType.TYPE_NO_CAMERA;
        new TExceptionType[][8][7] = TExceptionType.TYPE_NO_FIND;
        return new TExceptionType[][8];
    }

    static {
        TExceptionType v0 = new TExceptionType("TYPE_NOT_IMAGE", 0, "选择的文件不是图片");
        TExceptionType.TYPE_NOT_IMAGE = v0;
        TExceptionType v0 = new TExceptionType("TYPE_WRITE_FAIL", 1, "保存选择的的文件失败");
        TExceptionType.TYPE_WRITE_FAIL = v0;
        TExceptionType v0 = new TExceptionType("TYPE_URI_NULL", 2, "所选照片的Uri 为null");
        TExceptionType.TYPE_URI_NULL = v0;
        TExceptionType v0 = new TExceptionType("TYPE_URI_PARSE_FAIL", 3, "从Uri中获取文件路径失败");
        TExceptionType.TYPE_URI_PARSE_FAIL = v0;
        TExceptionType v0 = new TExceptionType("TYPE_NO_MATCH_PICK_INTENT", 4, "没有匹配到选择图片的Intent");
        TExceptionType.TYPE_NO_MATCH_PICK_INTENT = v0;
        TExceptionType v0 = new TExceptionType("TYPE_NO_MATCH_CROP_INTENT", 5, "没有匹配到裁切图片的Intent");
        TExceptionType.TYPE_NO_MATCH_CROP_INTENT = v0;
        TExceptionType v0 = new TExceptionType("TYPE_NO_CAMERA", 6, "没有相机");
        TExceptionType.TYPE_NO_CAMERA = v0;
        TExceptionType v0 = new TExceptionType("TYPE_NO_FIND", 7, "选择的文件没有找到");
        TExceptionType.TYPE_NO_FIND = v0;
        TExceptionType[] v0 = TExceptionType.$values();
        TExceptionType.$VALUES = v0;
    }

    // Signature: (Ljava/lang/String;)V
    private TExceptionType(String p0, int p1, String p2) {
        super(p0, p1);
        this.stringValue = p2;
    }

    public static com.jph.takephoto.model.TExceptionType valueOf(String p0) {
        Enum p0 = Enum.valueOf(TExceptionType.class, p0);
        return ((TExceptionType) p0);
    }

    public static com.jph.takephoto.model.TExceptionType[] values() {
        Object v0 = TExceptionType.$VALUES.clone();
        return ((TExceptionType[]) v0);
    }

    public String getStringValue() {
        return this.stringValue;
    }

}