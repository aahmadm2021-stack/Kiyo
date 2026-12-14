package com.tongdaxing.erban.libcommon.common.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.a;
import kf.c;
import kf.d;
import kf.e;
import kf.f;
import kf.g;

public class NoDataFragment extends AbsStatusFragment {
    private CharSequence b;
    private int c;
    private final View.OnClickListener d = new View.OnClickListener() { // from class: nf.b
        public final void onClick(View view) {
            this.a.E5(view);
        }
    };

    public /* synthetic */ void E5(View view) {
        View.OnClickListener onClickListener = this.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static NoDataFragment F5(int i, CharSequence charSequence) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("TIP_PARAM", charSequence);
        bundle.putInt("DRAWABLE_PARAM", i);
        NoDataFragment noDataFragment = new NoDataFragment();
        noDataFragment.setArguments(bundle);
        return noDataFragment;
    }

    public static NoDataFragment G5(int i, CharSequence charSequence, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("TIP_PARAM", charSequence);
        bundle.putInt("DRAWABLE_PARAM", i);
        bundle.putBoolean("isClickReload", z);
        NoDataFragment noDataFragment = new NoDataFragment();
        noDataFragment.setArguments(bundle);
        return noDataFragment;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(e.c, viewGroup, false);
        boolean z = true;
        if (bundle != null) {
            this.b = bundle.getCharSequence("TIP_PARAM");
            this.c = bundle.getInt("DRAWABLE_PARAM", f.e);
            z = bundle.getBoolean("isClickReload", true);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getCharSequence("TIP_PARAM");
                this.c = arguments.getInt("DRAWABLE_PARAM", f.e);
                z = arguments.getBoolean("isClickReload", true);
            } else {
                this.b = getString(g.I);
                this.c = c.a;
            }
        }
        if (z) {
            viewInflate.setOnClickListener(this.d);
        }
        CharSequence charSequence = this.b;
        if (charSequence == null || charSequence.length() <= 0) {
            this.b = getString(g.I);
        }
        if (this.c <= 0) {
            this.c = f.e;
        }
        ImageView imageViewFindViewById = viewInflate.findViewById(d.i);
        imageViewFindViewById.setImageDrawable(a.getDrawable(imageViewFindViewById.getContext(), this.c));
        viewInflate.findViewById(d.j).setText(this.b);
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("TIP_PARAM", this.b);
        bundle.putInt("DRAWABLE_PARAM", this.c);
    }
}