package com.jph.takephoto.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.compress.CompressImage;
import com.jph.takephoto.compress.CompressImageImpl;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.MultipleCrop;
import com.jph.takephoto.model.TContextWrap;
import com.jph.takephoto.model.TException;
import com.jph.takephoto.model.TExceptionType;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TIntentWap;
import com.jph.takephoto.model.TResult;
import com.jph.takephoto.model.TakePhotoOptions;
import com.jph.takephoto.uitl.ImageRotateUtil;
import com.jph.takephoto.uitl.IntentUtils;
import com.jph.takephoto.uitl.TFileUtils;
import com.jph.takephoto.uitl.TImageFiles;
import com.jph.takephoto.uitl.TUriParse;
import com.jph.takephoto.uitl.TUtils;
import com.kiyo.mobile.R;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

// Source file: SourceFile
public class TakePhotoImpl implements com.jph.takephoto.app.TakePhoto {
    private static final String TAG;
    private com.jph.takephoto.compress.CompressConfig compressConfig;
    private com.jph.takephoto.model.TContextWrap contextWrap;
    private com.jph.takephoto.model.CropOptions cropOptions;
    private com.jph.takephoto.model.TImage$FromType fromType;
    private boolean isCorrectImage;
    private com.jph.takephoto.app.TakePhoto$TakeResultListener listener;
    private com.jph.takephoto.model.MultipleCrop multipleCrop;
    private android.net.Uri outPutUri;
    private com.jph.takephoto.permission.PermissionManager$TPermissionType permissionType;
    private boolean showCompressDialog;
    private com.jph.takephoto.model.TakePhotoOptions takePhotoOptions;
    private android.net.Uri tempUri;
    private android.app.ProgressDialog wailLoadDialog;

    static {
        String v0 = IntentUtils.class.getName();
        TakePhotoImpl.TAG = v0;
    }

    public TakePhotoImpl(androidx.fragment.app.Fragment p0, com.jph.takephoto.app.TakePhoto$TakeResultListener p1) {
        super();
        TContextWrap p0 = TContextWrap.of(p0);
        this.contextWrap = p0;
        this.listener = p1;
    }

    public TakePhotoImpl(androidx.fragment.app.FragmentActivity p0, com.jph.takephoto.app.TakePhoto$TakeResultListener p1) {
        super();
        TContextWrap p0 = TContextWrap.of(p0);
        this.contextWrap = p0;
        this.listener = p1;
    }

    static com.jph.takephoto.compress.CompressConfig a(com.jph.takephoto.app.TakePhotoImpl p0) {
        return p0.compressConfig;
    }

    static com.jph.takephoto.model.TContextWrap b(com.jph.takephoto.app.TakePhotoImpl p0) {
        return p0.contextWrap;
    }

    static android.app.ProgressDialog c(com.jph.takephoto.app.TakePhotoImpl p0) {
        return p0.wailLoadDialog;
    }

    private void clearParams() {
        this.compressConfig = 0;
        this.takePhotoOptions = 0;
        this.cropOptions = 0;
        this.multipleCrop = 0;
    }

    private void cropContinue(boolean p0) {
        Map v0 = this.multipleCrop.setCropWithUri(this.outPutUri, p0);
        Object v1 = v0.get("index");
        int v1 = ((Integer) v1).intValue();
        Object v0 = v0.get("isLast");
        boolean v0 = ((Boolean) v0).booleanValue();
        if (v0 != 0) {
            if (p0 != 0) {
                ArrayList p0 = this.multipleCrop.gettImages();
                TResult p0 = TResult.of(p0);
                this.takeResult(p0, new String[][0]);
            } else {
                ArrayList p0 = this.multipleCrop.gettImages();
                TResult p0 = TResult.of(p0);
                StringBuilder v0 = new StringBuilder();
                String v1 = this.outPutUri.getPath();
                v0.append(v1);
                FragmentActivity v1 = this.contextWrap.getActivity();
                Resources v1 = v1.getResources();
                String v1 = v1.getString(R.string.msg_crop_canceled);
                v0.append(v1);
                String v0 = v0.toString();
                String[] v0 = new String[]{v0};
                this.takeResult(p0, v0);
                ArrayList p0 = this.multipleCrop.getUris();
                Object p0 = p0.get((v1 + 1));
                ArrayList v0 = this.multipleCrop.getOutUris();
                Object v0 = v0.get((v1 + 1));
                this.cropWithNonException(((Uri) p0), ((Uri) v0), this.cropOptions);
            }
        }
    }

    private void cropWithNonException(android.net.Uri p0, android.net.Uri p1, com.jph.takephoto.model.CropOptions p2) {
        this.outPutUri = p1;
        boolean v0 = p2.isWithOwnCrop();
        if (v0 != 0) {
            TUtils.cropWithOwnApp(this.contextWrap, p0, p1, p2);
        } else {
            TUtils.cropWithOtherAppBySafely(this.contextWrap, p0, p1, p2);
        }
    }

    static void d(com.jph.takephoto.app.TakePhotoImpl p0, java.util.ArrayList p1) {
        p0.deleteRawFile(p1);
    }

    // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)V
    private void deleteRawFile(java.util.ArrayList p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            if (TImage$FromType.CAMERA != this.fromType) { /* -> :cond_4 */ }
            String v1 = ((TImage) v0).getOriginalPath();
            TFileUtils.delete(v1);
            ((TImage) v0).setOriginalPath("");
            // loop back -> :goto_4
        }
    }

    static void e(com.jph.takephoto.app.TakePhotoImpl p0, com.jph.takephoto.model.TResult p1, String[] p2) {
        p0.handleTakeCallBack(p1, p2);
    }

    private void handleTakeCallBack(com.jph.takephoto.model.TResult p0, String[] p1) {
        if (p1.length > 0) {
            this.listener.takeFail(p0, p1[0]);
        } else {
            if (this.multipleCrop != 0) {
                if (this.multipleCrop.hasFailed != 0) {
                    FragmentActivity v0 = this.contextWrap.getActivity();
                    Resources v0 = v0.getResources();
                    String v0 = v0.getString(R.string.msg_crop_failed);
                    this.listener.takeFail(p0, v0);
                } else {
                    if (this.compressConfig != 0) {
                        ArrayList p1 = p0.getImages();
                        Iterator p1 = p1.iterator();
                        boolean v0 = p1.hasNext();
                        if (v0 != 0) {
                            Object v0 = p1.next();
                            if (((TImage) v0) != 0) {
                                boolean v0 = ((TImage) v0).isCompressed();
                                if (v0 != 0) { /* -> :cond_37 */ }
                            }
                        }
                        if (1 != 0) {
                            FragmentActivity v0 = this.contextWrap.getActivity();
                            String v0 = v0.getString(R.string.msg_compress_failed);
                            this.listener.takeFail(p0, v0);
                        } else {
                            this.listener.takeSuccess(p0);
                            this.listener.takeSuccess(p0);
                        }
                        this.clearParams();
                    }
                }
            }
        }
    }

    private void selectPicture(int p0, boolean p1) {
        this.fromType = TImage$FromType.OTHER;
        if (this.takePhotoOptions != 0) {
            boolean v0 = this.takePhotoOptions.isWithOwnGallery();
            if (v0 != 0) {
                this.onPickMultiple(1);
                return;
            }
        }
        boolean v0 = PermissionManager$TPermissionType.WAIT.equals(this.permissionType);
        if (v0 != 0) {
            return;
        }
        ArrayList v0 = new ArrayList();
        Intent v2 = IntentUtils.getPickIntentWithDocuments();
        if (p1 != 0) {
        } else {
        }
        TIntentWap v1 = new TIntentWap(v2, 1004);
        v0.add(v1);
        Intent v2 = IntentUtils.getPickIntentWithGallery();
        if (p1 != 0) {
        } else {
        }
        TIntentWap v1 = new TIntentWap(v2, 1006);
        v0.add(v1);
        try {
            TUtils.sendIntentBySafely(this.contextWrap, v0, 1, p1);
        }
        catch (TException e) {
            TImage p1 = TImage.of("", this.fromType);
            TResult p1 = TResult.of(p1);
            String v0 = e.getDetailMessage();
            String[] v0 = new String[]{v0};
            this.takeResult(p1, v0);
            e.printStackTrace();
        }
    }

    private void takeResult(com.jph.takephoto.model.TResult p0, String[] p1) {
        if (this.compressConfig == 0) {
            this.handleTakeCallBack(p0, p1);
        } else {
            if (this.showCompressDialog != 0) {
                FragmentActivity v0 = this.contextWrap.getActivity();
                FragmentActivity v1 = this.contextWrap.getActivity();
                Resources v1 = v1.getResources();
                String v1 = v1.getString(R.string.tip_compress);
                String[] v1 = new String[]{v1};
                ProgressDialog v0 = TUtils.showProgressDialog(v0, v1);
                this.wailLoadDialog = v0;
            }
            FragmentActivity v0 = this.contextWrap.getActivity();
            ArrayList v2 = p0.getImages();
            TakePhotoImpl$1 v3 = new TakePhotoImpl$1(this, p0, p1);
            CompressImage p0 = CompressImageImpl.of(v0, this.compressConfig, v2, v3);
            p0.compress();
        }
    }

    public boolean isCorrectImage() {
        if (this.isCorrectImage == 0) {
            if (this.takePhotoOptions != 0) {
                boolean v0 = this.takePhotoOptions.isCorrectImage();
                if (v0 != 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 != 6709) {
            switch (p0) {
                case 1001: /* branch -> @0x242 */ break;
                case 1002: /* branch -> @0x1e2 */ break;
                case 1003: /* branch -> @0x183 */ break;
                case 1004: /* branch -> @0x11c */ break;
                case 1005: /* branch -> @0xcb */ break;
                case 1006: /* branch -> @0x62 */ break;
                case 1007: /* branch -> @0xb */ break;
            }
            if (p1 == -1) {
                if (p2 != 0) {
                    try {
                        boolean p0 = this.isCorrectImage();
                        if (p0 != 0) {
                            ImageRotateUtil p0 = ImageRotateUtil.of();
                            Uri p1 = p2.getData();
                            FragmentActivity v0 = this.contextWrap.getActivity();
                            String p1 = TUriParse.getFilePathWithUri(p1, v0);
                            p0.correctImage(p1);
                        }
                        catch (OutOfMemoryError e) {
                            catch (Exception e) {
                                e.printStackTrace();
                                try {
                                Uri p0 = p2.getData();
                                this.onCrop(p0, this.outPutUri, this.cropOptions);
                                }
                                catch (TException e) {
                                TImage p1 = TImage.of(this.outPutUri, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                this.listener.takeCancel();
                                if (p1 == -1) {
                                try {
                                boolean p0 = this.isCorrectImage();
                                if (p0 == 0) { /* -> :cond_86 */ }
                                ImageRotateUtil p0 = ImageRotateUtil.of();
                                Uri p1 = p2.getData();
                                FragmentActivity v0 = this.contextWrap.getActivity();
                                String p1 = TUriParse.getFilePathWithUri(p1, v0);
                                p0.correctImage(p1);
                                }
                                catch (OutOfMemoryError e) {
                                catch (Exception e) {
                                e.printStackTrace();
                                try {
                                Uri p0 = p2.getData();
                                FragmentActivity p1 = this.contextWrap.getActivity();
                                String p0 = TUriParse.getFilePathWithUri(p0, p1);
                                TImage p0 = TImage.of(p0, this.fromType);
                                TResult p0 = TResult.of(p0);
                                this.takeResult(p0, new String[][0]);
                                }
                                catch (TException e) {
                                Uri p1 = p2.getData();
                                TImage p1 = TImage.of(p1, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                this.listener.takeCancel();
                                if (p1 != -1) { /* -> :cond_115 */ }
                                try {
                                boolean p0 = this.isCorrectImage();
                                if (p0 == 0) { /* -> :cond_eb */ }
                                ImageRotateUtil p0 = ImageRotateUtil.of();
                                FragmentActivity p1 = this.contextWrap.getActivity();
                                Uri v0 = p2.getData();
                                p0.correctImage(p1, v0);
                                }
                                catch (OutOfMemoryError e) {
                                catch (Exception e) {
                                e.printStackTrace();
                                try {
                                Uri p0 = p2.getData();
                                this.onCrop(p0, this.outPutUri, this.cropOptions);
                                }
                                catch (TException e) {
                                TImage p1 = TImage.of(this.outPutUri, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                this.listener.takeCancel();
                                if (p1 != -1) { /* -> :cond_17c */ }
                                try {
                                boolean p0 = this.isCorrectImage();
                                if (p0 == 0) { /* -> :cond_140 */ }
                                ImageRotateUtil p0 = ImageRotateUtil.of();
                                Uri p1 = p2.getData();
                                FragmentActivity v0 = this.contextWrap.getActivity();
                                String p1 = TUriParse.getFilePathWithDocumentsUri(p1, v0);
                                p0.correctImage(p1);
                                }
                                catch (OutOfMemoryError e) {
                                catch (Exception e) {
                                e.printStackTrace();
                                try {
                                Uri p0 = p2.getData();
                                FragmentActivity p1 = this.contextWrap.getActivity();
                                String p0 = TUriParse.getFilePathWithDocumentsUri(p0, p1);
                                TImage p0 = TImage.of(p0, this.fromType);
                                TResult p0 = TResult.of(p0);
                                this.takeResult(p0, new String[][0]);
                                }
                                catch (TException e) {
                                TImage p1 = TImage.of(this.outPutUri, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                this.listener.takeCancel();
                                if (p1 != -1) { /* -> :cond_1db */ }
                                try {
                                boolean p0 = this.isCorrectImage();
                                if (p0 == 0) { /* -> :cond_1a1 */ }
                                ImageRotateUtil p0 = ImageRotateUtil.of();
                                FragmentActivity p1 = this.contextWrap.getActivity();
                                p0.correctImage(p1, this.outPutUri);
                                }
                                catch (OutOfMemoryError e) {
                                catch (Exception e) {
                                e.printStackTrace();
                                try {
                                FragmentActivity p1 = this.contextWrap.getActivity();
                                String p0 = TUriParse.getFilePathWithUri(this.outPutUri, p1);
                                TImage p0 = TImage.of(p0, this.fromType);
                                TResult p0 = TResult.of(p0);
                                this.takeResult(p0, new String[][0]);
                                }
                                catch (TException e) {
                                TImage p1 = TImage.of(this.outPutUri, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                this.listener.takeCancel();
                                if (p1 != -1) { /* -> :cond_23b */ }
                                try {
                                boolean p0 = this.isCorrectImage();
                                if (p0 == 0) { /* -> :cond_200 */ }
                                ImageRotateUtil p0 = ImageRotateUtil.of();
                                FragmentActivity p1 = this.contextWrap.getActivity();
                                p0.correctImage(p1, this.tempUri);
                                }
                                catch (OutOfMemoryError e) {
                                catch (Exception e) {
                                e.printStackTrace();
                                try {
                                FragmentActivity p2 = this.contextWrap.getActivity();
                                String p2 = TUriParse.parseOwnUri(p2, this.outPutUri);
                                File p1 = new File(p2);
                                Uri p1 = Uri.fromFile(p1);
                                this.onCrop(this.tempUri, p1, this.cropOptions);
                                }
                                catch (TException e) {
                                TImage p1 = TImage.of(this.outPutUri, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                this.listener.takeCancel();
                                if (p1 != -1) { /* -> :cond_28e */ }
                                if (this.multipleCrop == 0) { /* -> :cond_24e */ }
                                this.cropContinue(1);
                                try {
                                FragmentActivity p2 = this.contextWrap.getActivity();
                                String p1 = TUriParse.getFilePathWithUri(this.outPutUri, p2);
                                TImage p1 = TImage.of(p1, this.fromType);
                                p1.setCropped(1);
                                TResult p0 = TResult.of(p1);
                                this.takeResult(p0, new String[][0]);
                                }
                                catch (TException e) {
                                String p1 = this.outPutUri.getPath();
                                TImage p1 = TImage.of(p1, this.fromType);
                                TResult p1 = TResult.of(p1);
                                String p2 = e.getDetailMessage();
                                String[] p2 = new String[]{p2};
                                this.takeResult(p1, p2);
                                e.printStackTrace();
                                if (p1 != 0) { /* -> :cond_2d7 */ }
                                if (this.multipleCrop == 0) { /* -> :cond_2ab */ }
                                if (p2 == 0) { /* -> :cond_2a7 */ }
                                Parcelable p1 = p2.getParcelableExtra("data");
                                TImageFiles.writeToFile(((Bitmap) p1), this.outPutUri);
                                this.cropContinue(e);
                                this.cropContinue(0);
                                if (this.outPutUri == 0) { /* -> :cond_2d1 */ }
                                Parcelable p1 = this.outPutUri.getParcelableExtra("data");
                                TImageFiles.writeToFile(((Bitmap) p1), this.outPutUri);
                                String p1 = this.outPutUri.getPath();
                                TImage p1 = TImage.of(p1, this.fromType);
                                p1.setCropped(e);
                                TResult p0 = TResult.of(p1);
                                this.takeResult(p0, new String[][0]);
                                this.listener.takeCancel();
                                if (this.multipleCrop == 0) { /* -> :cond_2df */ }
                                this.cropContinue(0);
                                this.listener.takeCancel();
                                return;
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onCreate(android.os.Bundle p0) {
        if (p0 != 0) {
            Serializable v0 = p0.getSerializable("cropOptions");
            this.cropOptions = ((CropOptions) v0);
            Serializable v0 = p0.getSerializable("takePhotoOptions");
            this.takePhotoOptions = ((TakePhotoOptions) v0);
            boolean v0 = p0.getBoolean("showCompressDialog");
            this.showCompressDialog = v0;
            Parcelable v0 = p0.getParcelable("outPutUri");
            this.outPutUri = ((Uri) v0);
            Parcelable v0 = p0.getParcelable("tempUri");
            this.tempUri = ((Uri) v0);
            Serializable p0 = p0.getSerializable("compressConfig");
            this.compressConfig = ((CompressConfig) p0);
        }
    }

    public void onCrop(android.net.Uri p0, android.net.Uri p1, com.jph.takephoto.model.CropOptions p2) {
        boolean v0 = PermissionManager$TPermissionType.WAIT.equals(this.permissionType);
        if (v0 != 0) {
            return;
        }
        this.outPutUri = p1;
        FragmentActivity v0 = this.contextWrap.getActivity();
        File v0 = TUriParse.getFileWithUri(p0, v0);
        if (v0 == 0) {
        } else {
            String v0 = 0.getPath();
        }
        boolean v0 = TextUtils.isEmpty(v0);
        if (v0 == 0) {
            FragmentActivity v0 = this.contextWrap.getActivity();
            FragmentActivity v1 = this.contextWrap.getActivity();
            String v1 = TImageFiles.getMimeType(v1, p0);
            boolean v0 = TImageFiles.checkMimeType(v0, v1);
            if (v0 != 0) {
                this.cropWithNonException(p0, p1, p2);
                return;
            }
        }
        ToastUtils.r(R.string.tip_type_not_image);
        TException p0 = new TException(TExceptionType.TYPE_NOT_IMAGE);
        throw p0;
    }

    public void onCrop(com.jph.takephoto.model.MultipleCrop p0, com.jph.takephoto.model.CropOptions p1) {
        this.multipleCrop = p0;
        ArrayList v0 = p0.getUris();
        Object v0 = v0.get(0);
        ArrayList p0 = p0.getOutUris();
        Object p0 = p0.get(0);
        this.onCrop(((Uri) v0), ((Uri) p0), p1);
    }

    public void onEnableCompress(com.jph.takephoto.compress.CompressConfig p0, boolean p1) {
        this.compressConfig = p0;
        this.showCompressDialog = p1;
    }

    public void onPickFromCapture(android.net.Uri p0) {
        this.fromType = TImage$FromType.CAMERA;
        boolean v0 = PermissionManager$TPermissionType.WAIT.equals(this.permissionType);
        if (v0 != 0) {
            return;
        }
        FragmentActivity v0 = this.contextWrap.getActivity();
        Uri p0 = TUriParse.convertFileUriToFileProviderUri(v0, p0);
        this.outPutUri = p0;
        try {
            Intent p0 = IntentUtils.getCaptureIntent(p0);
            TIntentWap v1 = new TIntentWap(p0, 1003);
            TUtils.captureBySafely(this.contextWrap, v1);
        }
        catch (TException e) {
            TImage v0 = TImage.of("", this.fromType);
            TResult v0 = TResult.of(v0);
            String v1 = e.getDetailMessage();
            String[] v1 = new String[]{v1};
            this.takeResult(v0, v1);
            e.printStackTrace();
        }
    }

    public void onPickFromCaptureWithCrop(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1) {
        this.fromType = TImage$FromType.CAMERA;
        boolean v0 = PermissionManager$TPermissionType.WAIT.equals(this.permissionType);
        if (v0 != 0) {
            return;
        }
        this.cropOptions = p1;
        this.outPutUri = p0;
        FragmentActivity p0 = this.contextWrap.getActivity();
        Uri p0 = TUriParse.getTempUri(p0);
        this.tempUri = p0;
        try {
            Intent p0 = IntentUtils.getCaptureIntent(p0);
            TIntentWap v0 = new TIntentWap(p0, 1002);
            TUtils.captureBySafely(this.contextWrap, v0);
        }
        catch (TException e) {
            TImage p1 = TImage.of("", this.fromType);
            TResult p1 = TResult.of(p1);
            String v0 = e.getDetailMessage();
            String[] v0 = new String[]{v0};
            this.takeResult(p1, v0);
            e.printStackTrace();
        }
    }

    public void onPickFromDocuments() {
        this.selectPicture(0, 0);
    }

    public void onPickFromDocumentsWithCrop(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1) {
        this.cropOptions = p1;
        this.outPutUri = p0;
        this.selectPicture(0, 1);
    }

    public void onPickFromGallery() {
        this.selectPicture(1, 0);
    }

    public void onPickFromGallery(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1) {
        this.cropOptions = p1;
        this.outPutUri = p0;
        this.selectPicture(1, 0);
    }

    public void onPickFromGalleryWithCrop(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1) {
        this.cropOptions = p1;
        this.outPutUri = p0;
        this.selectPicture(1, 1);
    }

    public void onPickMultiple(int p0) {
        return;
    }

    public void onPickMultipleWithCrop(int p0, com.jph.takephoto.model.CropOptions p1) {
        this.fromType = TImage$FromType.OTHER;
        this.onPickMultiple(p0);
        this.cropOptions = p1;
    }

    public void onSaveInstanceState(android.os.Bundle p0) {
        p0.putSerializable("cropOptions", this.cropOptions);
        p0.putSerializable("takePhotoOptions", this.takePhotoOptions);
        p0.putBoolean("showCompressDialog", this.showCompressDialog);
        p0.putParcelable("outPutUri", this.outPutUri);
        p0.putParcelable("tempUri", this.tempUri);
        p0.putSerializable("compressConfig", this.compressConfig);
    }

    public void permissionNotify(com.jph.takephoto.permission.PermissionManager$TPermissionType p0) {
        this.permissionType = p0;
    }

    public void setCorrectImage(boolean p0) {
        this.isCorrectImage = p0;
    }

    public void setTakePhotoOptions(com.jph.takephoto.model.TakePhotoOptions p0) {
        this.takePhotoOptions = p0;
    }

    // === Inner / Anonymous Class: TakePhotoImpl$1 ===
    // Source file: SourceFile
    class TakePhotoImpl$1 implements com.jph.takephoto.compress.CompressImage$CompressListener {
        final com.jph.takephoto.app.TakePhotoImpl this$0;
        final String[] val$message;
        final com.jph.takephoto.model.TResult val$result;

        // Signature: ()V
        TakePhotoImpl$1(com.jph.takephoto.app.TakePhotoImpl p0, com.jph.takephoto.model.TResult p1, String[] p2) {
            this.this$0 = p0;
            this.val$result = p1;
            this.val$message = p2;
            super();
        }

        // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;Ljava/lang/String;)V
        public void onCompressFailed(java.util.ArrayList p0, String p1) {
            CompressConfig v0 = TakePhotoImpl.a(this.this$0);
            boolean v0 = v0.isEnableReserveRaw();
            if (v0 == 0) {
                TakePhotoImpl.d(this.this$0, p0);
            }
            TResult p0 = TResult.of(p0);
            TContextWrap v3 = TakePhotoImpl.b(this.this$0);
            FragmentActivity v3 = v3.getActivity();
            Resources v3 = v3.getResources();
            String v3 = v3.getString(R.string.tip_compress_failed);
            if (this.val$message.length > 0) {
            } else {
            }
            new Object[][3][0] = "";
            new Object[][3][1] = p1;
            TImage p1 = this.val$result.getImage();
            String p1 = p1.getCompressPath();
            new Object[][3][2] = p1;
            String p1 = String.format(v3, new Object[][3]);
            new String[][1][0] = p1;
            TakePhotoImpl.e(this.this$0, p0, new String[][1]);
            ProgressDialog p0 = TakePhotoImpl.c(this.this$0);
            if (p0 != 0) {
                TContextWrap p0 = TakePhotoImpl.b(this.this$0);
                FragmentActivity p0 = p0.getActivity();
                boolean p0 = p0.isFinishing();
                if (p0 == 0) {
                    ProgressDialog p0 = TakePhotoImpl.c(this.this$0);
                    p0.dismiss();
                }
            }
        }

        // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)V
        public void onCompressSuccess(java.util.ArrayList p0) {
            CompressConfig v0 = TakePhotoImpl.a(this.this$0);
            if (v0 != 0) {
                CompressConfig v0 = TakePhotoImpl.a(this.this$0);
                boolean v0 = v0.isEnableReserveRaw();
                if (v0 == 0) {
                    TakePhotoImpl.d(this.this$0, p0);
                }
            }
            TakePhotoImpl.e(this.this$0, this.val$result, new String[][0]);
            ProgressDialog p0 = TakePhotoImpl.c(this.this$0);
            if (p0 != 0) {
                TContextWrap p0 = TakePhotoImpl.b(this.this$0);
                FragmentActivity p0 = p0.getActivity();
                boolean p0 = p0.isFinishing();
                if (p0 == 0) {
                    ProgressDialog p0 = TakePhotoImpl.c(this.this$0);
                    p0.dismiss();
                }
            }
        }

    }
}
