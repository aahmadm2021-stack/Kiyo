package com.hi.dhl.binding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.e;
import androidx.databinding.library.baseAdapters.DataBinderMapperImpl;
import java.util.ArrayList;
import java.util.HashMap;

// Source file: SourceFile
public class DataBinderMapperImpl extends androidx.databinding.e {
    private static final android.util.SparseIntArray a;

    static {
        SparseIntArray v0 = new SparseIntArray(0);
        DataBinderMapperImpl.a = v0;
    }

    public DataBinderMapperImpl() {
        super();
    }

    public java.util.List collectDependencies() {
        ArrayList v0 = new ArrayList(1);
        DataBinderMapperImpl v1 = new DataBinderMapperImpl();
        v0.add(v1);
        return v0;
    }

    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f p0, android.view.View p1, int p2) {
        int p0 = DataBinderMapperImpl.a.get(p2);
        if (p0 > 0) {
            Object p0 = p1.getTag();
            if (p0 != 0) {
            } else {
                RuntimeException p0 = new RuntimeException("view must have a tag");
                throw p0;
            }
        }
        return 0;
    }

    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f p0, android.view.View[] p1, int p2) {
        if (p1 != 0) {
            if (p1.length == 0) {
            } else {
                int p2 = DataBinderMapperImpl.a.get(p2);
                if (p2 > 0) {
                    Object p1 = p1[0].getTag();
                    if (p1 != 0) {
                    } else {
                        RuntimeException p0 = new RuntimeException("view must have a tag");
                        throw p0;
                    }
                }
            }
        }
        return p0;
    }

    public int getLayoutId(String p0) {
        if (p0 == 0) {
            return 0;
        }
        Object p0 = DataBinderMapperImpl$a.a.get(p0);
        if (((Integer) p0) == 0) {
        } else {
            int v0 = ((Integer) p0).intValue();
        }
        return v0;
    }

    // === Inner / Anonymous Class: DataBinderMapperImpl$a ===
    // Source file: SourceFile
    abstract class DataBinderMapperImpl$a {
        static final java.util.HashMap a;

        static {
            HashMap v0 = new HashMap(0);
            DataBinderMapperImpl$a.a = v0;
        }

    }
}
