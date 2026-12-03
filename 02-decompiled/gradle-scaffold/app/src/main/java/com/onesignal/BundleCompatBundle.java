package com.onesignal;

import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Object;Lcom/onesignal/BundleCompat<Landroid/os/Bundle;>;
class BundleCompatBundle implements com.onesignal.BundleCompat {
    private android.os.Bundle mBundle;

    BundleCompatBundle() {
        super();
        Bundle v0 = new Bundle();
        this.mBundle = v0;
    }

    BundleCompatBundle(android.content.Intent p0) {
        super();
        Bundle p0 = p0.getExtras();
        this.mBundle = p0;
    }

    BundleCompatBundle(android.os.Bundle p0) {
        super();
        this.mBundle = p0;
    }

    public boolean containsKey(String p0) {
        boolean p0 = this.mBundle.containsKey(p0);
        return p0;
    }

    public boolean getBoolean(String p0) {
        boolean p0 = this.mBundle.getBoolean(p0);
        return p0;
    }

    public boolean getBoolean(String p0, boolean p1) {
        boolean p0 = this.mBundle.getBoolean(p0, p1);
        return p0;
    }

    public android.os.Bundle getBundle() {
        return this.mBundle;
    }

    public Object getBundle() {
        Bundle v0 = this.getBundle();
        return v0;
    }

    public Integer getInt(String p0) {
        int p0 = this.mBundle.getInt(p0);
        Integer p0 = Integer.valueOf(p0);
        return p0;
    }

    public Long getLong(String p0) {
        long v0 = this.mBundle.getLong(p0);
        Long p0 = Long.valueOf(v0, v1);
        return p0;
    }

    public String getString(String p0) {
        String p0 = this.mBundle.getString(p0);
        return p0;
    }

    public void putBoolean(String p0, Boolean p1) {
        boolean p1 = p1.booleanValue();
        this.mBundle.putBoolean(p0, p1);
    }

    public void putInt(String p0, Integer p1) {
        int p1 = p1.intValue();
        this.mBundle.putInt(p0, p1);
    }

    public void putLong(String p0, Long p1) {
        long v1 = p1.longValue();
        this.mBundle.putLong(p0, v1, v2);
    }

    public void putString(String p0, String p1) {
        this.mBundle.putString(p0, p1);
    }

    public void setBundle(android.os.Parcelable p0) {
        this.mBundle = ((Bundle) p0);
    }

}