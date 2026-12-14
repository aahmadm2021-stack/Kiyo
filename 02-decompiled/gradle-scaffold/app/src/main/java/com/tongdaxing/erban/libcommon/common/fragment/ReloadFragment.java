package com.tongdaxing.erban.libcommon.common.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import kf.c;
import kf.d;
import kf.e;
import kf.g;

public class ReloadFragment extends AbsStatusFragment {
    private int b;
    private int c;
    private View.OnClickListener d = new a();

    class a implements View.OnClickListener {
        a() {
        }

        public void onClick(View view) {
            if (ReloadFragment.this.checkActivityValid()) {
                if (!NetworkUtils.isNetworkStrictlyAvailable(ReloadFragment.this.getActivity())) {
                    ReloadFragment.this.B5();
                    return;
                }
                View.OnClickListener onClickListener = ReloadFragment.this.a;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }
    }

    protected boolean checkActivityValid() {
        if (getActivity() == null) {
            LogUtil.d("ReloadFragment", "Fragment " + this + " not attached to Activity");
            return false;
        }
        if (getActivity().isFinishing()) {
            LogUtil.d("ReloadFragment", "activity is finishing");
            return false;
        }
        if (!getActivity().isDestroyed()) {
            return true;
        }
        LogUtil.d("ReloadFragment", "activity is isDestroyed");
        return false;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(e.d, viewGroup, false);
        if (bundle != null) {
            this.b = bundle.getInt("TIP_PARAM", g.v);
            this.c = bundle.getInt("DRAWABLE_PARAM", c.d);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getInt("TIP_PARAM", g.v);
                this.c = arguments.getInt("DRAWABLE_PARAM", c.d);
            } else {
                this.b = g.v;
                this.c = c.d;
            }
        }
        if (this.b <= 0) {
            this.b = g.v;
        }
        if (this.c <= 0) {
            this.c = c.d;
        }
        ImageView imageViewFindViewById = viewInflate.findViewById(d.k);
        imageViewFindViewById.setImageDrawable(androidx.core.content.a.getDrawable(imageViewFindViewById.getContext(), this.c));
        viewInflate.findViewById(d.c).setText(getString(this.b));
        viewInflate.setOnClickListener(this.d);
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("TIP_PARAM", this.b);
        bundle.putInt("DRAWABLE_PARAM", this.c);
    }
}