package com.jph.takephoto.model;

// Source file: SourceFile
public class TException extends Exception {
    String detailMessage;

    public TException(com.jph.takephoto.model.TExceptionType p0) {
        String v0 = p0.getStringValue();
        super(v0);
        String p0 = p0.getStringValue();
        this.detailMessage = p0;
    }

    public String getDetailMessage() {
        return this.detailMessage;
    }

}