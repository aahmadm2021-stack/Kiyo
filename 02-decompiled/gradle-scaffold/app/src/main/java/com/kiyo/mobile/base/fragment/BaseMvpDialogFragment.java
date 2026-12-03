package com.kiyo.mobile.base.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import io.reactivex.disposables.a;
import java.util.AbstractCollection;
import java.util.List;
import java.util.Stack;
import q9.a;

// Source file: SourceFile
// Generic Signature: <V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/tongdaxing/erban/libcommon/base/AbstractMvpDialogFragment<TV;TP;>;Landroid/view/KeyEvent$Callback;Lf9/b;Lcom/tongdaxing/xchat_core/callback/IActivityBase;Lj9/b;
public abstract class BaseMvpDialogFragment extends com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment implements android.view.KeyEvent$Callback, f9.b, com.tongdaxing.xchat_core.callback.IActivityBase, j9.b {
    protected android.content.Context d;
    protected io.reactivex.disposables.a e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    public java.util.Stack j;
    private com.tongdaxing.erban.libcommon.widget.dialog.i k;

    public BaseMvpDialogFragment() {
        super();
        this.f = 1;
        this.i = 1;
        Stack v0 = new Stack();
        this.j = v0;
        this.k = 0;
    }

    public static void P3(com.kiyo.mobile.base.fragment.BaseMvpDialogFragment p0, android.view.View p1) {
        p0.Q3(p1);
    }

    private void Q3(android.view.View p0) {
        this.onReloadData();
    }

    public void addDisposable(io.reactivex.disposables.b p0) {
        if (this.e != 0) {
            if (p0 != 0) {
                this.e.b(p0);
            }
        }
    }

    protected boolean checkActivityValid() {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        return v0;
    }

    public void dismiss() {
        try {
            this.dismissAllowingStateLoss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissDialog() {
        i v0 = this.getDialogManager();
        v0.e();
    }

    public void finish() {
        FragmentActivity v0 = this.getActivity();
        if (v0 != 0) {
            v0.finish();
        }
    }

    public com.kiyo.mobile.base.activity.BaseMvpActivity getBaseMvpActivity() {
        FragmentActivity v0 = this.getActivity();
        return ((BaseMvpActivity) v0);
    }

    protected com.tongdaxing.erban.libcommon.widget.dialog.i getDialogManager() {
        FragmentActivity v0 = this.getActivity();
        if ((v0 instanceof BaseMvpActivity) != 0) {
            BaseMvpActivity v0 = this.getBaseMvpActivity();
            i v0 = v0.getDialogManager();
            return v0;
        }
        if (this.k == 0) {
            FragmentActivity v1 = this.getActivity();
            i v0 = new i(v1);
            this.k = v0;
            v0.m(0);
        }
        return this.k;
    }

    protected androidx.fragment.app.Fragment getFragmentInParent() {
        Fragment v0 = this.getParentFragment();
        if (v0 != 0) {
            FragmentManager v1 = v0.getChildFragmentManager();
        } else {
            FragmentManager v1 = this.getFragmentManager();
        }
        List v1 = v1.x0();
        if (v1 != 0) {
            int v1 = v1.indexOf(this);
            if (v0 != 0) {
                if ((v0 instanceof BaseMvpFragment) != 0) {
                    Integer v1 = Integer.valueOf(v1);
                    ((BaseMvpFragment) v0).activityForResult.push(v1);
                }
            }
        }
        return v0;
    }

    public android.view.View$OnClickListener getLoadListener() {
        b v0 = new b(this);
        return v0;
    }

    public abstract int getRootLayoutId();

    public void initiate() {
        a.a(this);
    }

    public void onActivityCreated(android.os.Bundle p0) {
        this.onActivityCreated(p0);
        this.initiate();
        this.g = 1;
        boolean p0 = this.getUserVisibleHint();
        if (p0 != 0) {
            if (this.h == 0) {
                if (this.i != 0) {
                    this.i = 0;
                    this.onLazyLoadData();
                }
            }
        }
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        boolean v0 = this.j.isEmpty();
        if (v0 == 0) {
            Object v0 = this.j.pop();
            FragmentManager v1 = this.getChildFragmentManager();
            if (v1 == 0) {
                FragmentManager v1 = this.getFragmentManager();
            }
            if (v1 != 0) {
                List v1 = v1.x0();
                if (v1 == 0) { /* -> :cond_0 */ }
                int v2 = v1.size();
                int v3 = ((Integer) v0).intValue();
                if (v2 <= v3) { /* -> :cond_0 */ }
                int v0 = ((Integer) v0).intValue();
                Object v0 = v1.get(v0);
                ((Fragment) v0).onActivityResult(p0, p1, p2);
                // loop back -> :goto_0
            }
            LogUtil.e(this.a, "嵌套fragment出现问题");
            // loop back -> :goto_0
        }
        this.onActivityResult(p0, p1, p2);
    }

    public void onAttach(android.content.Context p0) {
        this.onAttach(p0);
        CoreManager.addClient(this);
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        a p0 = new a();
        this.e = p0;
        Context p0 = this.getContext();
        this.d = p0;
        Bundle p0 = this.getArguments();
        this.onInitArguments(p0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        Dialog p0 = this.getDialog();
        Window p0 = p0.getWindow();
        FragmentActivity p1 = this.getActivity();
        LayoutInflater p1 = LayoutInflater.from(p1);
        int p2 = this.getRootLayoutId();
        View v0 = p0.findViewById(16908290);
        View p1 = p1.inflate(p2, ((ViewGroup) v0), 0);
        p0.setLayout(-1, -2);
        ColorDrawable p2 = new ColorDrawable(0);
        p0.setBackgroundDrawable(p2);
        p0.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        p0.setGravity(80);
        return p1;
    }

    public void onDestroyView() {
        if (this.e != 0) {
            this.e.dispose();
            this.e = 0;
        }
        if (this.k != 0) {
            this.k.l();
            this.k = 0;
        }
        this.i = 1;
        this.onDestroyView();
    }

    public void onDetach() {
        this.onDetach();
        CoreManager.removeClient(this);
    }

    public void onFindViews() {
        a.b(this);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        return;
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 82) {
            this.showOptionsMenu();
        }
        if (p0 == 25) {
            Context p0 = this.getContext();
            Object p0 = p0.getSystemService("audio");
            ((AudioManager) p0).adjustStreamVolume(0, -1, 5);
            return 1;
        }
        if (((AudioManager) p0) == 24) {
            Context p0 = this.getContext();
            Object p0 = p0.getSystemService("audio");
            ((AudioManager) p0).adjustStreamVolume(0, 1, 5);
            return 1;
        }
        return 0;
    }

    public boolean onKeyLongPress(int p0, android.view.KeyEvent p1) {
        return 0;
    }

    public boolean onKeyMultiple(int p0, int p1, android.view.KeyEvent p2) {
        return 0;
    }

    public boolean onKeyUp(int p0, android.view.KeyEvent p1) {
        return 0;
    }

    protected void onLazyLoadData() {
        return;
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p0) {
        boolean p0 = this.onOptionsItemSelected(p0);
        return p0;
    }

    public void onReloadData() {
        return;
    }

    public void onSetListener() {
        a.c(this);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        this.onFindViews();
        this.onSetListener();
    }

    public void setUserVisibleHint(boolean p0) {
        this.setUserVisibleHint(p0);
        if (p0 != 0) {
            if (this.g != 0) {
                if (this.h == 0) {
                    if (this.i != 0) {
                        this.i = 0;
                        this.h = 1;
                        this.onLazyLoadData();
                        this.h = 0;
                    }
                }
            }
        }
    }

    public void showLoading(int p0, int p1) {
        View v0 = this.getView();
        this.showLoading(v0, p0, p1);
    }

    public void showLoading(android.view.View p0, int p1, int p2) {
        this.showLoading(p0, p1, p2, 0);
    }

    protected void showLoading(android.view.View p0, int p1, int p2, int p3) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            return;
        }
        View p0 = p0.findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v0 = p0.getId();
            if (v0 == -1) {
            } else {
                if (p3 == 0) {
                    LoadingFragment p1 = LoadingFragment.Q3(p1, p2);
                } else {
                    LoadingFragment p1 = LoadingFragment.R3(p1, p2, p3);
                }
                FragmentManager p2 = this.getChildFragmentManager();
                z p2 = p2.q();
                int p0 = p0.getId();
                z p0 = p2.t(p0, p1, "STATUS_TAG");
                p0.j();
            }
        }
    }

    public void showNoData(int p0, CharSequence p1) {
        View p0 = this.getView();
        this.showNoData(p0, 0, p1);
    }

    public void showNoData(android.view.View p0, int p1, CharSequence p2) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            LogUtil.d(this.a, "xuwakao, showNoData view is NULL");
            return;
        }
        View p0 = this.a.findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v0 = p0.getId();
            if (v0 == -1) {
            } else {
                NoDataFragment p1 = NoDataFragment.S3("xuwakao, showNoData view is NULL", p2, this.f);
                View$OnClickListener p2 = this.getLoadListener();
                p1.O3(p2);
                FragmentManager p2 = this.getChildFragmentManager();
                z p2 = p2.q();
                int p0 = p0.getId();
                z p0 = p2.t(p0, p1, "STATUS_TAG");
                p0.j();
                return;
            }
        }
        LogUtil.d(this.a, "xuwakao, had not set layout id ");
    }

    protected void showOptionsMenu() {
        return;
    }

    public void startActivityForResult(android.content.Intent p0, int p1) {
        Fragment v0 = this.getFragmentInParent();
        if (v0 == 0) {
            this.startActivityForResult(p0, p1);
        } else {
            v0.startActivityForResult(p0, p1);
        }
    }

    public void toast(int p0) {
        ToastUtils.u(p0);
    }

    public void toast(String p0) {
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 != 0) {
            return;
        }
        ToastUtils.v(p0);
    }

}