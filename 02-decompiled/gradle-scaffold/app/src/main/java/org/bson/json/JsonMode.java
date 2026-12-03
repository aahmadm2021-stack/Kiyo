package org.bson.json;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lorg/bson/json/JsonMode;>;
public final enum JsonMode {
    private static final org.bson.json.JsonMode[] $VALUES;
    public static final org.bson.json.JsonMode EXTENDED;
    public static final org.bson.json.JsonMode RELAXED;
    public static final org.bson.json.JsonMode SHELL;
    @Deprecated
    public static final org.bson.json.JsonMode STRICT;

    static {
        JsonMode v0 = new JsonMode("STRICT", 0);
        JsonMode.STRICT = v0;
        JsonMode v1 = new JsonMode("SHELL", 1);
        JsonMode.SHELL = v1;
        JsonMode v3 = new JsonMode("EXTENDED", 2);
        JsonMode.EXTENDED = v3;
        JsonMode v5 = new JsonMode("RELAXED", 3);
        JsonMode.RELAXED = v5;
        new JsonMode[][4][0] = v0;
        new JsonMode[][4][1] = v1;
        new JsonMode[][4][2] = v3;
        new JsonMode[][4][3] = v5;
        JsonMode.$VALUES = new JsonMode[][4];
    }

    // Signature: ()V
    private JsonMode(String p0, int p1) {
        super(p0, p1);
    }

    public static org.bson.json.JsonMode valueOf(String p0) {
        Enum p0 = Enum.valueOf(JsonMode.class, p0);
        return ((JsonMode) p0);
    }

    public static org.bson.json.JsonMode[] values() {
        Object v0 = JsonMode.$VALUES.clone();
        return ((JsonMode[]) v0);
    }

}