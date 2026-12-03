package com.hi.dhl.binding;

import android.view.LayoutInflater;
import java.lang.reflect.Method;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class e {
    public static final java.lang.reflect.Method a(Class p0) {
        t.f(p0, "<this>");
        new Class[][1][0] = LayoutInflater.class;
        Method p0 = p0.getMethod("inflate", new Class[][1]);
        return p0;
    }

}