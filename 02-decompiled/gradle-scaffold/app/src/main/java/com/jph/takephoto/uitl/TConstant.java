package com.jph.takephoto.uitl;

import android.content.Context;

// Source file: SourceFile
public class TConstant {
    public static final int PERMISSION_REQUEST_TAKE_PHOTO;
    public static final int RC_CROP;
    public static final int RC_PICK_MULTIPLE;
    public static final int RC_PICK_PICTURE_FROM_CAPTURE;
    public static final int RC_PICK_PICTURE_FROM_CAPTURE_CROP;
    public static final int RC_PICK_PICTURE_FROM_DOCUMENTS_CROP;
    public static final int RC_PICK_PICTURE_FROM_DOCUMENTS_ORIGINAL;
    public static final int RC_PICK_PICTURE_FROM_GALLERY_CROP;
    public static final int RC_PICK_PICTURE_FROM_GALLERY_ORIGINAL;

    public TConstant() {
        super();
    }

    public static final String getFileProviderName(android.content.Context p0) {
        StringBuilder v0 = new StringBuilder();
        String p0 = p0.getPackageName();
        v0.append(p0);
        v0.append(".fileprovider");
        String p0 = v0.toString();
        return p0;
    }

}