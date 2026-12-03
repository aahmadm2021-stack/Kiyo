package com.jph.takephoto.model;

// Source file: SourceFile
public class InvokeParam {
    private Object[] args;
    private java.lang.reflect.Method method;
    private Object proxy;

    public InvokeParam(Object p0, java.lang.reflect.Method p1, Object[] p2) {
        super();
        this.proxy = p0;
        this.method = p1;
        this.args = p2;
    }

    public Object[] getArgs() {
        return this.args;
    }

    public java.lang.reflect.Method getMethod() {
        return this.method;
    }

    public Object getProxy() {
        return this.proxy;
    }

    public void setArgs(Object[] p0) {
        this.args = p0;
    }

    public void setMethod(java.lang.reflect.Method p0) {
        this.method = p0;
    }

    public void setProxy(Object p0) {
        this.proxy = p0;
    }

}