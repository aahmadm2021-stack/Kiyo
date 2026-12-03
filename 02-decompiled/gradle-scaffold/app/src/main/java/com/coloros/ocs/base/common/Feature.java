package com.coloros.ocs.base.common;

import android.os.Parcel;

// Source file: SourceFile
public class Feature implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String a;
    private long b;

    static {
        Feature$a v0 = new Feature$a();
        Feature.CREATOR = v0;
    }

    protected Feature(android.os.Parcel p0) {
        super();
        String v0 = p0.readString();
        this.a = v0;
        long v0 = p0.readLong();
        this.b = v0;
    }

    public Feature(String p0, long p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.a;
    }

    public long getVersion() {
        if (Double.compare(this.b, -1) == 0) {
            return -1;
        }
        return this.b;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        p0.writeString(this.a);
        p0.writeLong(this.b, v1);
    }

    // === Inner / Anonymous Class: Feature$a ===
    // Source file: SourceFile
    final class Feature$a implements android.os.Parcelable$Creator {
        Feature$a() {
            super();
        }

        public final Object createFromParcel(android.os.Parcel p0) {
            Feature v0 = new Feature(p0);
            return v0;
        }

        public final Object[] newArray(int p0) {
            return new Feature[][p0];
        }

    }
}
