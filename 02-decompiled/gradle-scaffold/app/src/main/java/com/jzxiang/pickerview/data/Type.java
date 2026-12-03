package com.jzxiang.pickerview.data;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lcom/jzxiang/pickerview/data/Type;>;
public final enum Type {
    private static final com.jzxiang.pickerview.data.Type[] $VALUES;
    public static final com.jzxiang.pickerview.data.Type ALL;
    public static final com.jzxiang.pickerview.data.Type HOURS_MINS;
    public static final com.jzxiang.pickerview.data.Type MONTH_DAY_HOUR_MIN;
    public static final com.jzxiang.pickerview.data.Type YEAR;
    public static final com.jzxiang.pickerview.data.Type YEAR_MONTH;
    public static final com.jzxiang.pickerview.data.Type YEAR_MONTH_DAY;

    static {
        Type v0 = new Type("ALL", 0);
        Type.ALL = v0;
        Type v1 = new Type("YEAR_MONTH_DAY", 1);
        Type.YEAR_MONTH_DAY = v1;
        Type v3 = new Type("HOURS_MINS", 2);
        Type.HOURS_MINS = v3;
        Type v5 = new Type("MONTH_DAY_HOUR_MIN", 3);
        Type.MONTH_DAY_HOUR_MIN = v5;
        Type v7 = new Type("YEAR_MONTH", 4);
        Type.YEAR_MONTH = v7;
        Type v9 = new Type("YEAR", 5);
        Type.YEAR = v9;
        new Type[][6][0] = v0;
        new Type[][6][1] = v1;
        new Type[][6][2] = v3;
        new Type[][6][3] = v5;
        new Type[][6][4] = v7;
        new Type[][6][5] = v9;
        Type.$VALUES = new Type[][6];
    }

    // Signature: ()V
    private Type(String p0, int p1) {
        super(p0, p1);
    }

    public static com.jzxiang.pickerview.data.Type valueOf(String p0) {
        Enum p0 = Enum.valueOf(Type.class, p0);
        return ((Type) p0);
    }

    public static com.jzxiang.pickerview.data.Type[] values() {
        Object v0 = Type.$VALUES.clone();
        return ((Type[]) v0);
    }

}