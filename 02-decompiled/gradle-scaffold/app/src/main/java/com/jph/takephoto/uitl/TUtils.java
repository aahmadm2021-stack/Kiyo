package com.jph.takephoto.uitl;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TContextWrap;
import com.jph.takephoto.model.TException;
import com.jph.takephoto.model.TExceptionType;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TIntentWap;
import com.kiyo.mobile.R;
import com.soundcloud.android.crop.Crop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
public class TUtils {
    private static final String TAG;

    static {
        String v0 = IntentUtils.class.getName();
        TUtils.TAG = v0;
    }

    public TUtils() {
        super();
    }

    public static void captureBySafely(com.jph.takephoto.model.TContextWrap p0, com.jph.takephoto.model.TIntentWap p1) {
        FragmentActivity v0 = p0.getActivity();
        PackageManager v0 = v0.getPackageManager();
        Intent v1 = p1.getIntent();
        List v0 = v0.queryIntentActivities(v1, 131072);
        boolean v0 = v0.isEmpty();
        if (v0 == 0) {
            TUtils.startActivityForResult(p0, p1);
            return;
        }
        ToastUtils.r(R.string.tip_no_camera);
        TException p0 = new TException(TExceptionType.TYPE_NO_CAMERA);
        throw p0;
    }

    public static void cropWithOtherAppBySafely(com.jph.takephoto.model.TContextWrap p0, android.net.Uri p1, android.net.Uri p2, com.jph.takephoto.model.CropOptions p3) {
        Intent v0 = IntentUtils.getCropIntentWithOtherApp(p1, p2, p3);
        FragmentActivity v1 = p0.getActivity();
        PackageManager v1 = v1.getPackageManager();
        List v0 = v1.queryIntentActivities(v0, 131072);
        boolean v0 = v0.isEmpty();
        if (v0 != 0) {
            TUtils.cropWithOwnApp(p0, p1, p2, p3);
        } else {
            Intent p1 = IntentUtils.getCropIntentWithOtherApp(p1, p2, p3);
            TIntentWap v0 = new TIntentWap(p1, 1001);
            TUtils.startActivityForResult(p0, v0);
        }
    }

    public static void cropWithOwnApp(com.jph.takephoto.model.TContextWrap p0, android.net.Uri p1, android.net.Uri p2, com.jph.takephoto.model.CropOptions p3) {
        int v0 = p3.getAspectX();
        int v1 = p3.getAspectY();
        if ((v0 * v1) > 0) {
            Fragment v0 = p0.getFragment();
            if (v0 != 0) {
                Crop p1 = Crop.of(p1, p2);
                int p2 = p3.getAspectX();
                int p3 = p3.getAspectY();
                Crop p1 = p1.withAspect(p2, p3);
                FragmentActivity p2 = p0.getActivity();
                Fragment p0 = p0.getFragment();
                p1.start(p2, p0);
            } else {
                Crop p1 = Crop.of(p1, p2);
                int p2 = p3.getAspectX();
                int p3 = p3.getAspectY();
                Crop p1 = p1.withAspect(p2, p3);
                FragmentActivity p0 = p0.getActivity();
                p1.start(p0);
                int v0 = p3.getOutputX();
                int v1 = p3.getOutputY();
                if ((v0 * v1) > 0) {
                    Fragment v0 = p0.getFragment();
                    if (v0 != 0) {
                        Crop p1 = Crop.of(p1, p2);
                        int p2 = p3.getOutputX();
                        int p3 = p3.getOutputY();
                        Crop p1 = p1.withMaxSize(p2, p3);
                        FragmentActivity p2 = p0.getActivity();
                        Fragment p0 = p0.getFragment();
                        p1.start(p2, p0);
                    } else {
                        Crop p1 = Crop.of(p1, p2);
                        int p2 = p3.getOutputX();
                        int p3 = p3.getOutputY();
                        Crop p1 = p1.withMaxSize(p2, p3);
                        FragmentActivity p0 = p0.getActivity();
                        p1.start(p0);
                        Fragment p3 = p0.getFragment();
                        if (p3 != 0) {
                            Crop p1 = Crop.of(p1, p2);
                            Crop p1 = p1.asSquare();
                            FragmentActivity p2 = p0.getActivity();
                            Fragment p0 = p0.getFragment();
                            p1.start(p2, p0);
                        } else {
                            Crop p1 = Crop.of(p1, p2);
                            Crop p1 = p1.asSquare();
                            FragmentActivity p0 = p0.getActivity();
                            p1.start(p0);
                        }
                    }
                }
            }
        }
    }

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;Lcom/jph/takephoto/model/TImage$FromType;)Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;
    public static java.util.ArrayList getTImagesWithUris(java.util.ArrayList p0, com.jph.takephoto.model.TImage$FromType p1) {
        ArrayList v0 = new ArrayList();
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            TImage v1 = TImage.of(((Uri) v1), p1);
            v0.add(v1);
            // loop back -> :goto_9
        }
        return v0;
    }

    public static boolean isReturnData() {
        StringBuilder v2 = new StringBuilder();
        v2.append("release:");
        v2.append(Build$VERSION.RELEASE);
        v2.append("sdk:");
        v2.append(Build$VERSION.SDK_INT);
        boolean v1 = TextUtils.isEmpty(Build.MANUFACTURER);
        if (v1 == 0) {
            String v0 = Build.MANUFACTURER.toLowerCase();
            boolean v0 = v0.contains("lenovo");
            if (v0 != 0) {
                return 1;
            }
        }
        return 0;
    }

    // Signature: (Lcom/jph/takephoto/model/TContextWrap;Ljava/util/List<Lcom/jph/takephoto/model/TIntentWap;>;IZ)V
    public static void sendIntentBySafely(com.jph.takephoto.model.TContextWrap p0, java.util.List p1, int p2, boolean p3) {
        int v1 = p1.size();
        if ((p2 + 1) > v1) {
            if (p3 != 0) {
            } else {
            }
            TException p0 = new TException(TExceptionType.TYPE_NO_MATCH_CROP_INTENT);
            throw p0;
        }
        Object p2 = TExceptionType.TYPE_NO_MATCH_CROP_INTENT.get(p2);
        FragmentActivity v1 = p0.getActivity();
        PackageManager v1 = v1.getPackageManager();
        Intent v2 = ((TIntentWap) p2).getIntent();
        List v1 = v1.queryIntentActivities(v2, 131072);
        boolean v1 = v1.isEmpty();
        if (v1 != 0) {
            TUtils.sendIntentBySafely(p0, TExceptionType.TYPE_NO_MATCH_CROP_INTENT, (p2 + 1), p3);
        } else {
            TUtils.startActivityForResult(p0, ((TIntentWap) p2));
        }
    }

    public static android.app.ProgressDialog showProgressDialog(android.app.Activity p0, String[] p1) {
        if (p0 != 0) {
            boolean v0 = p0.isFinishing();
            if (v0 != 0) {
            } else {
                Resources v0 = p0.getResources();
                String v0 = v0.getString(R.string.tip_tips);
                if (p1 != 0) {
                    if (p1.length > 0) {
                    }
                }
                ProgressDialog p1 = new ProgressDialog(p0);
                p1.setTitle(p1[0]);
                p1.setCancelable(0);
                p1.show();
                return p1;
            }
        }
        return 0;
    }

    public static void startActivityForResult(com.jph.takephoto.model.TContextWrap p0, com.jph.takephoto.model.TIntentWap p1) {
        Fragment v0 = p0.getFragment();
        if (v0 != 0) {
            Fragment p0 = p0.getFragment();
            Intent v0 = p1.getIntent();
            int p1 = p1.getRequestCode();
            p0.startActivityForResult(v0, p1);
        } else {
            FragmentActivity p0 = p0.getActivity();
            Intent v0 = p1.getIntent();
            int p1 = p1.getRequestCode();
            p0.startActivityForResult(v0, p1);
        }
    }

}