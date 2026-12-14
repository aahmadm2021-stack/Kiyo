package com.tongdaxing.erban.libcommon.common.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import kf.a;
import kf.c;
import kf.d;
import kf.e;
import kf.g;

public class LoadingFragment extends AbsStatusFragment {
    private int b;
    private int c;
    private int d;

    public static LoadingFragment D5() {
        return new LoadingFragment();
    }

    public static LoadingFragment E5(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_PARAM", i2);
        bundle.putInt("DRAWABLE_PARAM", i);
        LoadingFragment loadingFragment = new LoadingFragment();
        loadingFragment.setArguments(bundle);
        return loadingFragment;
    }

    public static LoadingFragment F5(int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_PARAM", i2);
        bundle.putInt("DRAWABLE_PARAM", i);
        bundle.putInt("BACKGROUND_COLOR_PARAM", i3);
        LoadingFragment loadingFragment = new LoadingFragment();
        loadingFragment.setArguments(bundle);
        return loadingFragment;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(e.a, viewGroup, false);
        if (bundle != null) {
            this.b = bundle.getInt("TIP_PARAM", g.x);
            this.c = bundle.getInt("DRAWABLE_PARAM", c.e);
            this.d = bundle.getInt("BACKGROUND_COLOR_PARAM", getResources().getColor(a.q));
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getInt("TIP_PARAM", g.x);
                this.c = arguments.getInt("DRAWABLE_PARAM", c.e);
                this.d = arguments.getInt("BACKGROUND_COLOR_PARAM", getResources().getColor(a.q));
            } else {
                this.b = g.x;
            }
        }
        if (this.b > 0) {
            TextView textViewFindViewById = viewInflate.findViewById(d.f);
            textViewFindViewById.setText(getString(this.b));
            textViewFindViewById.setVisibility(0);
        }
        if (this.c > 0) {
            ImageView imageViewFindViewById = viewInflate.findViewById(d.e);
            imageViewFindViewById.setImageResource(this.c);
            imageViewFindViewById.setVisibility(0);
        }
        int i = this.d;
        if (i > 0) {
            viewInflate.setBackgroundColor(i);
        }
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("TIP_PARAM", this.b);
        bundle.putInt("DRAWABLE_PARAM", this.c);
        bundle.putInt("BACKGROUND_COLOR_PARAM", this.d);
    }
}