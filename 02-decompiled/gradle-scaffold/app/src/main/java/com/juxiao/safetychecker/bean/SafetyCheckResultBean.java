package com.juxiao.safetychecker.bean;

import android.os.Parcel;
import android.os.Parcelable;

// Source file: SourceFile
public class SafetyCheckResultBean implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private com.juxiao.safetychecker.bean.CheckResultBean bamenCheckResult;
    private int checkStatus;
    private com.juxiao.safetychecker.bean.CheckResultBean gameGuardianCheckResult;
    private com.juxiao.safetychecker.bean.CheckResultBean lishuNetCheckResult;
    private com.juxiao.safetychecker.bean.CheckResultBean moreOpenCheckResult;
    private com.juxiao.safetychecker.bean.CheckResultBean xposedCheckResult;

    static {
        SafetyCheckResultBean$1 v0 = new SafetyCheckResultBean$1();
        SafetyCheckResultBean.CREATOR = v0;
    }

    public SafetyCheckResultBean() {
        super();
        CheckResultBean v0 = new CheckResultBean();
        this.xposedCheckResult = v0;
        CheckResultBean v0 = new CheckResultBean();
        this.lishuNetCheckResult = v0;
        CheckResultBean v0 = new CheckResultBean();
        this.bamenCheckResult = v0;
        CheckResultBean v0 = new CheckResultBean();
        this.moreOpenCheckResult = v0;
    }

    protected SafetyCheckResultBean(android.os.Parcel p0) {
        super();
        int v0 = p0.readInt();
        this.checkStatus = v0;
        ClassLoader v1 = CheckResultBean.class.getClassLoader();
        Parcelable v1 = p0.readParcelable(v1);
        this.xposedCheckResult = ((CheckResultBean) v1);
        ClassLoader v1 = CheckResultBean.class.getClassLoader();
        Parcelable v1 = p0.readParcelable(v1);
        this.lishuNetCheckResult = ((CheckResultBean) v1);
        ClassLoader v1 = CheckResultBean.class.getClassLoader();
        Parcelable v1 = p0.readParcelable(v1);
        this.bamenCheckResult = ((CheckResultBean) v1);
        ClassLoader v1 = CheckResultBean.class.getClassLoader();
        Parcelable v1 = p0.readParcelable(v1);
        this.gameGuardianCheckResult = ((CheckResultBean) v1);
        ClassLoader v0 = CheckResultBean.class.getClassLoader();
        Parcelable p0 = p0.readParcelable(v0);
        this.moreOpenCheckResult = ((CheckResultBean) p0);
    }

    public int describeContents() {
        return 0;
    }

    public com.juxiao.safetychecker.bean.CheckResultBean getBamenCheckResult() {
        if (this.bamenCheckResult == 0) {
            CheckResultBean v0 = new CheckResultBean();
            this.bamenCheckResult = v0;
        }
        return this.bamenCheckResult;
    }

    public int getCheckStatus() {
        return this.checkStatus;
    }

    public com.juxiao.safetychecker.bean.CheckResultBean getGameGuardianCheckResult() {
        if (this.gameGuardianCheckResult == 0) {
            CheckResultBean v0 = new CheckResultBean();
            this.gameGuardianCheckResult = v0;
        }
        return this.gameGuardianCheckResult;
    }

    public com.juxiao.safetychecker.bean.CheckResultBean getLishuNetCheckResult() {
        if (this.lishuNetCheckResult == 0) {
            CheckResultBean v0 = new CheckResultBean();
            this.lishuNetCheckResult = v0;
        }
        return this.lishuNetCheckResult;
    }

    public com.juxiao.safetychecker.bean.CheckResultBean getMoreOpenCheckResult() {
        if (this.moreOpenCheckResult == 0) {
            CheckResultBean v0 = new CheckResultBean();
            this.moreOpenCheckResult = v0;
        }
        return this.moreOpenCheckResult;
    }

    public com.juxiao.safetychecker.bean.CheckResultBean getXposedCheckResult() {
        if (this.xposedCheckResult == 0) {
            CheckResultBean v0 = new CheckResultBean();
            this.xposedCheckResult = v0;
        }
        return this.xposedCheckResult;
    }

    public void setBamenCheckResult(com.juxiao.safetychecker.bean.CheckResultBean p0) {
        this.bamenCheckResult = p0;
    }

    public void setCheckStatus(int p0) {
        this.checkStatus = p0;
    }

    public void setGameGuardianCheckResult(com.juxiao.safetychecker.bean.CheckResultBean p0) {
        this.gameGuardianCheckResult = p0;
    }

    public void setLishuNetCheckResult(com.juxiao.safetychecker.bean.CheckResultBean p0) {
        this.lishuNetCheckResult = p0;
    }

    public void setMoreOpenCheckResult(com.juxiao.safetychecker.bean.CheckResultBean p0) {
        this.moreOpenCheckResult = p0;
    }

    public void setXposedCheckResult(com.juxiao.safetychecker.bean.CheckResultBean p0) {
        this.xposedCheckResult = p0;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        p0.writeInt(this.checkStatus);
        p0.writeParcelable(this.xposedCheckResult, p1);
        p0.writeParcelable(this.lishuNetCheckResult, p1);
        p0.writeParcelable(this.bamenCheckResult, p1);
        p0.writeParcelable(this.gameGuardianCheckResult, p1);
        p0.writeParcelable(this.moreOpenCheckResult, p1);
    }

    // === Inner / Anonymous Class: SafetyCheckResultBean$1 ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Object;Landroid/os/Parcelable$Creator<Lcom/juxiao/safetychecker/bean/SafetyCheckResultBean;>;
    final class SafetyCheckResultBean$1 implements android.os.Parcelable$Creator {
        SafetyCheckResultBean$1() {
            super();
        }

        public com.juxiao.safetychecker.bean.SafetyCheckResultBean createFromParcel(android.os.Parcel p0) {
            SafetyCheckResultBean v0 = new SafetyCheckResultBean(p0);
            return v0;
        }

        public Object createFromParcel(android.os.Parcel p0) {
            SafetyCheckResultBean p0 = this.createFromParcel(p0);
            return p0;
        }

        public com.juxiao.safetychecker.bean.SafetyCheckResultBean[] newArray(int p0) {
            return new SafetyCheckResultBean[][p0];
        }

        public Object[] newArray(int p0) {
            SafetyCheckResultBean[] p0 = this.newArray(p0);
            return p0;
        }

    }
}
