package com.coloros.ocs.base.common;

import android.os.Parcel;
import s2.a;

// Source file: SourceFile
public class AuthResult implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String a;
    private int b;
    private int c;
    private int d;
    private byte[] e;

    static {
        AuthResult$a v0 = new AuthResult$a();
        AuthResult.CREATOR = v0;
    }

    protected AuthResult(android.os.Parcel p0) {
        super();
        String v0 = p0.readString();
        this.a = v0;
        int v0 = p0.readInt();
        this.b = v0;
        int v0 = p0.readInt();
        this.c = v0;
        int v0 = p0.readInt();
        this.d = v0;
        byte[] p0 = p0.createByteArray();
        this.e = p0;
    }

    public AuthResult(String p0, int p1, int p2, int p3, byte[] p4) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        StringBuilder p0 = new StringBuilder("AuthResult errorCode is ");
        p0.append(this.d);
        String p0 = p0.toString();
        a.a("AuthResult", p0);
    }

    public int describeContents() {
        return 0;
    }

    public int getErrrorCode() {
        return this.d;
    }

    public String getPackageName() {
        return this.a;
    }

    public byte[] getPermitBits() {
        return this.e;
    }

    public int getPid() {
        return this.c;
    }

    public int getUid() {
        return this.b;
    }

    public void setErrrorCode(int p0) {
        this.d = p0;
    }

    public void setPackageName(String p0) {
        this.a = p0;
    }

    public void setPermitBits(byte[] p0) {
        this.e = p0;
    }

    public void setPid(int p0) {
        this.c = p0;
    }

    public void setUid(int p0) {
        this.b = p0;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        p0.writeString(this.a);
        p0.writeInt(this.b);
        p0.writeInt(this.c);
        p0.writeInt(this.d);
        p0.writeByteArray(this.e);
    }

    // === Inner / Anonymous Class: AuthResult$a ===
    // Source file: SourceFile
    final class AuthResult$a implements android.os.Parcelable$Creator {
        AuthResult$a() {
            super();
        }

        public final Object createFromParcel(android.os.Parcel p0) {
            AuthResult v0 = new AuthResult(p0);
            return v0;
        }

        public final Object[] newArray(int p0) {
            return new AuthResult[][p0];
        }

    }
}
