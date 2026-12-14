package com.tongdaxing.erban.libcommon.common.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import kf.e;

public class NetworkErrorFragment extends AbsStatusFragment {
    private boolean b = true;
    private View.OnClickListener c = new View.OnClickListener() { // from class: nf.a
        public final void onClick(View view) {
            this.a.E5(view);
        }
    };

    public /* synthetic */ void E5(View view) {
        if (!NetworkUtils.isNetworkStrictlyAvailable(getActivity())) {
            B5();
            return;
        }
        View.OnClickListener onClickListener = this.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static NetworkErrorFragment F5(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isClickReload", z);
        NetworkErrorFragment networkErrorFragment = new NetworkErrorFragment();
        networkErrorFragment.setArguments(bundle);
        return networkErrorFragment;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(e.b, viewGroup, false);
        if (bundle != null) {
            this.b = bundle.getBoolean("isClickReload", true);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getBoolean("isClickReload", true);
            } else {
                this.b = true;
            }
        }
        if (this.b) {
            viewInflate.setOnClickListener(this.c);
        }
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }
}