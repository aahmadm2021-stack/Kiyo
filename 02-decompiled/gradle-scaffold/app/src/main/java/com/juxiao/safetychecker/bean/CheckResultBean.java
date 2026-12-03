package com.juxiao.safetychecker.bean;

import android.os.Parcel;

// Source file: SourceFile
public class CheckResultBean implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int checkStatus;
    private String installAppName;
    private int javaExceptionCheckStatus;
    private int javaInstalledCheckStatus;
    private int jniInstalledCheckStatus;

    static {
        CheckResultBean$1 v0 = new CheckResultBean$1();
        CheckResultBean.CREATOR = v0;
    }

    public CheckResultBean() {
        super();
    }

    protected CheckResultBean(android.os.Parcel p0) {
        super();
        int v0 = p0.readInt();
        this.checkStatus = v0;
        int v0 = p0.readInt();
        this.javaInstalledCheckStatus = v0;
        int v0 = p0.readInt();
        this.javaExceptionCheckStatus = v0;
        int p0 = p0.readInt();
        this.jniInstalledCheckStatus = p0;
    }

    public int describeContents() {
        return 0;
    }

    public int getCheckStatus() {
        return this.checkStatus;
    }

    public String getInstallAppName() {
        return this.installAppName;
    }

    public int getJavaExceptionCheckStatus() {
        return this.javaExceptionCheckStatus;
    }

    public int getJavaInstalledCheckStatus() {
        return this.javaInstalledCheckStatus;
    }

    public int getJniInstalledCheckStatus() {
        return this.jniInstalledCheckStatus;
    }

    public void setCheckStatus(int p0) {
        this.checkStatus = p0;
    }

    public void setInstallAppName(String p0) {
        this.installAppName = p0;
    }

    public void setJavaExceptionCheckStatus(int p0) {
        if (p0 == 1) {
            this.setCheckStatus(1);
        }
        this.javaExceptionCheckStatus = p0;
    }

    public void setJavaInstalledCheckStatus(int p0) {
        if (p0 == 1) {
            this.setCheckStatus(1);
        }
        this.javaInstalledCheckStatus = p0;
    }

    public void setJniInstalledCheckStatus(int p0) {
        if (p0 == 1) {
            this.setCheckStatus(1);
        }
        this.jniInstalledCheckStatus = p0;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        p0.writeInt(this.checkStatus);
        p0.writeInt(this.javaInstalledCheckStatus);
        p0.writeInt(this.javaExceptionCheckStatus);
        p0.writeInt(this.jniInstalledCheckStatus);
    }

    // === Inner / Anonymous Class: CheckResultBean$1 ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Object;Landroid/os/Parcelable$Creator<Lcom/juxiao/safetychecker/bean/CheckResultBean;>;
    final class CheckResultBean$1 implements android.os.Parcelable$Creator {
        CheckResultBean$1() {
            super();
        }

        public com.juxiao.safetychecker.bean.CheckResultBean createFromParcel(android.os.Parcel p0) {
            CheckResultBean v0 = new CheckResultBean(p0);
            return v0;
        }

        public Object createFromParcel(android.os.Parcel p0) {
            CheckResultBean p0 = this.createFromParcel(p0);
            return p0;
        }

        public com.juxiao.safetychecker.bean.CheckResultBean[] newArray(int p0) {
            return new CheckResultBean[][p0];
        }

        public Object[] newArray(int p0) {
            CheckResultBean[] p0 = this.newArray(p0);
            return p0;
        }

    }
}
