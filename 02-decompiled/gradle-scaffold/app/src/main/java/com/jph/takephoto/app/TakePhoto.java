package com.jph.takephoto.app;

// Source file: SourceFile
public abstract interface TakePhoto {
    public abstract void onActivityResult(int p0, int p1, android.content.Intent p2);

    public abstract void onCreate(android.os.Bundle p0);

    public abstract void onCrop(android.net.Uri p0, android.net.Uri p1, com.jph.takephoto.model.CropOptions p2);

    public abstract void onCrop(com.jph.takephoto.model.MultipleCrop p0, com.jph.takephoto.model.CropOptions p1);

    public abstract void onEnableCompress(com.jph.takephoto.compress.CompressConfig p0, boolean p1);

    public abstract void onPickFromCapture(android.net.Uri p0);

    public abstract void onPickFromCaptureWithCrop(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1);

    public abstract void onPickFromDocuments();

    public abstract void onPickFromDocumentsWithCrop(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1);

    public abstract void onPickFromGallery();

    public abstract void onPickFromGallery(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1);

    public abstract void onPickFromGalleryWithCrop(android.net.Uri p0, com.jph.takephoto.model.CropOptions p1);

    public abstract void onPickMultiple(int p0);

    public abstract void onPickMultipleWithCrop(int p0, com.jph.takephoto.model.CropOptions p1);

    public abstract void onSaveInstanceState(android.os.Bundle p0);

    public abstract void permissionNotify(com.jph.takephoto.permission.PermissionManager$TPermissionType p0);

    public abstract void setTakePhotoOptions(com.jph.takephoto.model.TakePhotoOptions p0);

    // === Inner / Anonymous Class: TakePhoto$TakeResultListener ===
    // Source file: SourceFile
    public abstract interface TakePhoto$TakeResultListener {
        public abstract void takeCancel();

        public abstract void takeFail(com.jph.takephoto.model.TResult p0, String p1);

        public abstract void takeSuccess(com.jph.takephoto.model.TResult p0);

    }
}
