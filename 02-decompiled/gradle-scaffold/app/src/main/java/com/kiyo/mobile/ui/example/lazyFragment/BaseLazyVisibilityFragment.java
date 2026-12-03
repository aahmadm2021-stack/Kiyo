package com.kiyo.mobile.ui.example.lazyFragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import cc.taylorzhang.fragmentvisibility.VisibilityFragment;
import com.juxiao.library_utils.log.LogUtil;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class BaseLazyVisibilityFragment extends cc.taylorzhang.fragmentvisibility.VisibilityFragment {
    public BaseLazyVisibilityFragment() {
        super(0, 1, 0);
    }

    public void S3() {
        this.S3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onInvisible ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public void T3() {
        this.T3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onVisible ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public void U3() {
        this.U3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onVisibleExceptFirst ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public void V3() {
        this.V3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onVisibleFirst ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public abstract android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2);

    public abstract void initiate();

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        View p0 = this.W3(p0, p1, p2);
        return p0;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        this.initiate();
    }

}