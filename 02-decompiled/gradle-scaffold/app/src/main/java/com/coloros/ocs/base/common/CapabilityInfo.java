package com.coloros.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

// Source file: SourceFile
public class CapabilityInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List a;
    private int b;
    private com.coloros.ocs.base.common.AuthResult c;
    private android.os.IBinder d;

    static {
        CapabilityInfo$a v0 = new CapabilityInfo$a();
        CapabilityInfo.CREATOR = v0;
    }

    protected CapabilityInfo(android.os.Parcel p0) {
        super();
        ClassLoader v0 = Feature.class.getClassLoader();
        ArrayList v0 = p0.readArrayList(v0);
        this.a = v0;
        int v0 = p0.readInt();
        this.b = v0;
        ClassLoader v0 = AuthResult.class.getClassLoader();
        Parcelable v0 = p0.readParcelable(v0);
        this.c = ((AuthResult) v0);
        IBinder p0 = p0.readStrongBinder();
        this.d = p0;
    }

    // Signature: (Ljava/util/List<Lcom/coloros/ocs/base/common/Feature;>;ILcom/coloros/ocs/base/common/AuthResult;)V
    public CapabilityInfo(java.util.List p0, int p1, com.coloros.ocs.base.common.AuthResult p2) {
        super(p0, p1, p2, 0);
    }

    // Signature: (Ljava/util/List<Lcom/coloros/ocs/base/common/Feature;>;ILcom/coloros/ocs/base/common/AuthResult;Landroid/os/IBinder;)V
    public CapabilityInfo(java.util.List p0, int p1, com.coloros.ocs.base.common.AuthResult p2, android.os.IBinder p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
    }

    public int describeContents() {
        return 0;
    }

    public com.coloros.ocs.base.common.AuthResult getAuthResult() {
        return this.c;
    }

    public android.os.IBinder getBinder() {
        return this.d;
    }

    // Signature: ()Ljava/util/List<Lcom/coloros/ocs/base/common/Feature;>;
    public java.util.List getFeatures() {
        return this.a;
    }

    public int getVersion() {
        return this.b;
    }

    public void setBinder(android.os.IBinder p0) {
        this.d = p0;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        p0.writeList(this.a);
        p0.writeInt(this.b);
        p0.writeParcelable(this.c, 0);
        p0.writeStrongBinder(this.d);
    }

    // === Inner / Anonymous Class: CapabilityInfo$a ===
    // Source file: SourceFile
    final class CapabilityInfo$a implements android.os.Parcelable$Creator {
        CapabilityInfo$a() {
            super();
        }

        public final Object createFromParcel(android.os.Parcel p0) {
            CapabilityInfo v0 = new CapabilityInfo(p0);
            return v0;
        }

        public final Object[] newArray(int p0) {
            return new CapabilityInfo[][p0];
        }

    }
}
