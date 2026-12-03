package com.jph.takephoto.model;

// Source file: SourceFile
public class TIntentWap {
    private android.content.Intent intent;
    private int requestCode;

    public TIntentWap() {
        super();
    }

    public TIntentWap(android.content.Intent p0, int p1) {
        super();
        this.intent = p0;
        this.requestCode = p1;
    }

    public android.content.Intent getIntent() {
        return this.intent;
    }

    public int getRequestCode() {
        return this.requestCode;
    }

    public void setIntent(android.content.Intent p0) {
        this.intent = p0;
    }

    public void setRequestCode(int p0) {
        this.requestCode = p0;
    }

}