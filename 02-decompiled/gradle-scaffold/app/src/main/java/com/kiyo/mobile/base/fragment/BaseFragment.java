package com.kiyo.mobile.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.permission.a;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import io.reactivex.disposables.a;
import java.util.AbstractCollection;
import java.util.List;
import java.util.Stack;
import q9.a;

// Source file: SourceFile
public abstract class BaseFragment extends androidx.fragment.app.Fragment implements android.view.KeyEvent$Callback, f9.b, com.tongdaxing.erban.libcommon.permission.a$c, androidx.fragment.app.FragmentManager$l, com.tongdaxing.xchat_core.callback.IActivityBase, android.view.View$OnClickListener, j9.b {
    protected io.reactivex.disposables.a a;
    protected android.view.View b;
    protected android.content.Context c;
    public java.util.Stack d;
    com.tongdaxing.erban.libcommon.widget.dialog.i e;
    private com.tongdaxing.erban.libcommon.permission.PermissionActivity$a f;

    public BaseFragment() {
        super();
        Stack v0 = new Stack();
        this.d = v0;
        this.e = 0;
    }

    public static void N3(com.kiyo.mobile.base.fragment.BaseFragment p0, android.view.View p1) {
        p0.P3(p1);
    }

    private void P3(android.view.View p0) {
        this.onReloadData();
    }

    public void O3() {
        return;
    }

    public void addDisposable(io.reactivex.disposables.b p0) {
        if (this.a != 0) {
            if (p0 != 0) {
                this.a.b(p0);
            }
        }
    }

    protected boolean checkActivityValid() {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        return v0;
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
                if ((v0 instanceof BaseFragment) != 0) {
                    Integer v1 = Integer.valueOf(v1);
                    ((BaseFragment) v0).d.push(v1);
                }
            }
        }
        return v0;
    }

    public android.view.View$OnClickListener getLoadListener() {
        a v0 = new a(this);
        return v0;
    }

    public abstract int getRootLayoutId();

    public void initiate() {
        a.a(this);
    }

    public void onActivityCreated(android.os.Bundle p0) {
        this.onActivityCreated(p0);
        this.restoreState(p0);
        this.initiate();
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        boolean v0 = this.d.isEmpty();
        if (v0 == 0) {
            Object v0 = this.d.pop();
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
            LogUtil.e("BaseFragment", "嵌套fragment出现问题");
            // loop back -> :goto_0
        }
        this.onActivityResult(p0, p1, p2);
    }

    public void onAttach(android.content.Context p0) {
        this.onAttach(p0);
        a p0 = new a();
        this.a = p0;
        CoreManager.addClient(this);
    }

    public void onBackStackChanged() {
        return;
    }

    public void onClick(android.view.View p0) {
        return;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Context p0 = this.getContext();
        this.c = p0;
        Bundle p0 = this.getArguments();
        this.onInitArguments(p0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        int p2 = this.getRootLayoutId();
        View p0 = p0.inflate(p2, p1, 0);
        this.b = p0;
        this.O3();
        return this.b;
    }

    public void onDetach() {
        this.onDetach();
        if (this.a != 0) {
            this.a.dispose();
            this.a = 0;
        }
        CoreManager.removeClient(this);
    }

    public void onFindViews() {
        a.b(this);
    }

    public void onHiddenChanged(boolean p0) {
        this.onHiddenChanged(p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        return;
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 82) {
            this.showOptionsMenu();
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

    public boolean onOptionsItemSelected(android.view.MenuItem p0) {
        boolean p0 = this.onOptionsItemSelected(p0);
        return p0;
    }

    public void onPermissionsAllGranted() {
        if (this.f != 0) {
            this.f.a();
        }
    }

    public void onPermissionsDenied(int p0, java.util.List p1) {
        String v1 = this.getString(R.string.perm_tip);
        a.d(this, v1, R.string.setting, R.string.cancel, 0, 0, p1);
    }

    public void onPermissionsGranted(int p0, java.util.List p1) {
        return;
    }

    public void onReloadData() {
        return;
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        this.onRequestPermissionsResult(p0, p1, p2);
        a.h(p0, p1, p2, this);
    }

    public void onSetListener() {
        a.c(this);
    }

    public void onStart() {
        this.onStart();
        FragmentManager v0 = this.getFragmentManager();
        v0.l(this);
    }

    public void onStop() {
        this.onStop();
        FragmentManager v0 = this.getFragmentManager();
        v0.o1(this);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        this.onFindViews();
        this.onSetListener();
    }

    protected void restoreState(android.os.Bundle p0) {
        return;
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
            LogUtil.d("BaseFragment", "xuwakao, showNoData view is NULL");
            return;
        }
        View p0 = "xuwakao, showNoData view is NULL".findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v1 = p0.getId();
            if (v1 == -1) {
            } else {
                NoDataFragment p1 = NoDataFragment.R3(p1, p2);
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
        LogUtil.d("STATUS_TAG", "xuwakao, had not set layout id ");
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

}