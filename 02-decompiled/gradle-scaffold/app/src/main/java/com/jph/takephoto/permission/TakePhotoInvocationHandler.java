package com.jph.takephoto.permission;

import com.jph.takephoto.app.TakePhoto;
import com.jph.takephoto.model.InvokeParam;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

// Source file: SourceFile
public class TakePhotoInvocationHandler implements java.lang.reflect.InvocationHandler {
    private com.jph.takephoto.app.TakePhoto delegate;
    private com.jph.takephoto.permission.InvokeListener listener;

    private TakePhotoInvocationHandler(com.jph.takephoto.permission.InvokeListener p0) {
        super();
        this.listener = p0;
    }

    public static com.jph.takephoto.permission.TakePhotoInvocationHandler of(com.jph.takephoto.permission.InvokeListener p0) {
        TakePhotoInvocationHandler v0 = new TakePhotoInvocationHandler(p0);
        return v0;
    }

    public Object bind(com.jph.takephoto.app.TakePhoto p0) {
        this.delegate = p0;
        Class v0 = p0.getClass();
        ClassLoader v0 = v0.getClassLoader();
        Class p0 = p0.getClass();
        Class[] p0 = p0.getInterfaces();
        Object p0 = Proxy.newProxyInstance(v0, p0, this);
        return p0;
    }

    public Object invoke(Object p0, java.lang.reflect.Method p1, Object[] p2) {
        InvokeParam v1 = new InvokeParam(p0, p1, p2);
        PermissionManager$TPermissionType v0 = this.listener.invoke(v1);
        if ((p0 instanceof TakePhoto) != 0) {
            boolean v1 = PermissionManager$TPermissionType.NOT_NEED.equals(v0);
            if (v1 == 0) {
                ((TakePhoto) p0).permissionNotify(v0);
            }
        }
        Object p0 = p1.invoke(this.delegate, p2);
        return p0;
    }

}