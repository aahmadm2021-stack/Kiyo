package com.jph.takephoto.model;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

// Source file: SourceFile
public class TContextWrap {
    private androidx.fragment.app.FragmentActivity activity;
    private androidx.fragment.app.Fragment fragment;

    private TContextWrap(androidx.fragment.app.Fragment p0) {
        super();
        this.fragment = p0;
        FragmentActivity p0 = p0.getActivity();
        this.activity = p0;
    }

    private TContextWrap(androidx.fragment.app.FragmentActivity p0) {
        super();
        this.activity = p0;
    }

    public static com.jph.takephoto.model.TContextWrap of(androidx.fragment.app.Fragment p0) {
        TContextWrap v0 = new TContextWrap(p0);
        return v0;
    }

    public static com.jph.takephoto.model.TContextWrap of(androidx.fragment.app.FragmentActivity p0) {
        TContextWrap v0 = new TContextWrap(p0);
        return v0;
    }

    public androidx.fragment.app.FragmentActivity getActivity() {
        return this.activity;
    }

    public androidx.fragment.app.Fragment getFragment() {
        return this.fragment;
    }

    public void setActivity(androidx.fragment.app.FragmentActivity p0) {
        this.activity = p0;
    }

    public void setFragment(androidx.fragment.app.Fragment p0) {
        this.fragment = p0;
    }

}