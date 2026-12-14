package com.tongdaxing.erban.libcommon.permission;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import kf.g;

public class PermissionActivity extends AppCompatActivity implements a.c {
    private a a;

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
    }

    protected void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
    }

    public void onPermissionsAllGranted() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onPermissionsDenied(int i, List list) {
        a.d(this, getString(g.J), g.M, g.u, (DialogInterface.OnClickListener) null, (DialogInterface.OnCancelListener) null, list);
    }

    public void onPermissionsGranted(int i, List list) {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        a.h(i, strArr, iArr, this);
    }
}