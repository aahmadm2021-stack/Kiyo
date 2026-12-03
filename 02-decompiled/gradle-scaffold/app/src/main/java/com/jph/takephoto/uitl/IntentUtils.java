package com.jph.takephoto.uitl;

import android.content.Intent;
import com.jph.takephoto.model.CropOptions;

// Source file: SourceFile
public class IntentUtils {
    private static final String TAG;

    static {
        return;
    }

    public IntentUtils() {
        super();
    }

    public static android.content.Intent getCaptureIntent(android.net.Uri p0) {
        Intent v0 = new Intent();
        v0.addFlags(1);
        v0.setAction("android.media.action.IMAGE_CAPTURE");
        v0.putExtra("output", p0);
        return v0;
    }

    public static android.content.Intent getCropIntentWithOtherApp(android.net.Uri p0, android.net.Uri p1, com.jph.takephoto.model.CropOptions p2) {
        boolean v0 = TUtils.isReturnData();
        StringBuilder v1 = new StringBuilder();
        v1.append("getCaptureIntentWithCrop:isReturnData:");
        if (v0 != 0) {
        } else {
        }
        v1.append("false");
        Intent v1 = new Intent("com.android.camera.action.CROP");
        v1.addFlags(1);
        v1.setDataAndType(p0, "image/*");
        v1.putExtra("crop", "true");
        int p0 = p2.getAspectX();
        int v2 = p2.getAspectY();
        if ((p0 * v2) > 0) {
            int v2 = p2.getAspectX();
            v1.putExtra("aspectX", v2);
            int v2 = p2.getAspectY();
            v1.putExtra("aspectY", v2);
        }
        int p0 = p2.getOutputX();
        int v2 = p2.getOutputY();
        if ((p0 * v2) > 0) {
            int v2 = p2.getOutputX();
            v1.putExtra("outputX", v2);
            int p2 = p2.getOutputY();
            v1.putExtra("outputY", p2);
        }
        v1.putExtra("scale", 1);
        v1.putExtra("output", p1);
        v1.putExtra("return-data", v0);
        String p0 = Bitmap$CompressFormat.JPEG.toString();
        v1.putExtra("outputFormat", p0);
        v1.putExtra("noFaceDetection", 1);
        return v1;
    }

    public static android.content.Intent getPickIntentWithDocuments() {
        Intent v0 = new Intent("android.intent.action.GET_CONTENT");
        v0.setType("image/*");
        return v0;
    }

    public static android.content.Intent getPickIntentWithGallery() {
        Intent v0 = new Intent();
        v0.setAction("android.intent.action.PICK");
        v0.setType("image/*");
        return v0;
    }

}