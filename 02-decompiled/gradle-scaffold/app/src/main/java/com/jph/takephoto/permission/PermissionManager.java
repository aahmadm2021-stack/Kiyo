package com.jph.takephoto.permission;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.core.app.b;
import androidx.core.content.a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.jph.takephoto.model.InvokeParam;
import com.jph.takephoto.model.TContextWrap;
import com.kiyo.mobile.R;
import java.lang.reflect.Method;
import java.util.ArrayList;

// Source file: SourceFile
public class PermissionManager {
    private static final String[] methodNames;

    static {
        String[] v0 = new String[]{"onPickFromCapture", "onPickFromCaptureWithCrop", "onPickMultiple", "onPickMultipleWithCrop", "onPickFromDocuments", "onPickFromDocumentsWithCrop", "onPickFromGallery", "onPickFromGalleryWithCrop", "onCrop"};
        PermissionManager.methodNames = v0;
    }

    public PermissionManager() {
        super();
    }

    public static com.jph.takephoto.permission.PermissionManager$TPermissionType checkPermission(com.jph.takephoto.model.TContextWrap p0, java.lang.reflect.Method p1) {
        String p1 = p1.getName();
        if (0 < PermissionManager.methodNames.length) {
            boolean v4 = TextUtils.equals(p1, PermissionManager.methodNames[0]);
            if (v4 != 0) {
            } else {
                // loop back -> :goto_9
            }
            if (0 == 0) {
                return PermissionManager$TPermissionType.NOT_NEED;
            }
            boolean v0 = TextUtils.equals(p1, "onPickFromCapture");
            if (v0 == 0) {
                boolean p1 = TextUtils.equals(p1, "onPickFromCaptureWithCrop");
                if (p1 != 0) {
                } else {
                } else {
                    FragmentActivity p1 = PermissionManager$TPermissionType.NOT_NEED.getActivity();
                    String v0 = PermissionManager$TPermission.CAMERA.stringValue();
                    int p1 = a.checkSelfPermission(p1, v0);
                    if (p1 == 0) {
                        // loop back -> :goto_32
                    }
                }
                if (Build$VERSION.SDK_INT < 33) {
                    FragmentActivity v0 = PermissionManager$TPermissionType.NOT_NEED.getActivity();
                    String v2 = PermissionManager$TPermission.STORAGE.stringValue();
                    int v0 = a.checkSelfPermission(v0, v2);
                    if (v0 == 0) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                        if (0 != 0) {
                        }
                    }
                    if (1 == 0) {
                        ArrayList v2 = new ArrayList();
                        if (1 == 0) {
                            String v0 = PermissionManager$TPermission.STORAGE.stringValue();
                            v2.add(v0);
                        }
                        if (0 == 0) {
                            String p1 = PermissionManager$TPermission.CAMERA.stringValue();
                            v2.add(p1);
                        }
                        int p1 = v2.size();
                        Object[] p1 = v2.toArray(new String[][p1]);
                        PermissionManager.requestPermission(PermissionManager$TPermissionType.NOT_NEED, ((String[]) p1));
                    }
                    if (1 != 0) {
                    } else {
                    }
                    return PermissionManager$TPermissionType.WAIT;
                }
            }
        }
    }

    public static void handlePermissionsResult(android.app.Activity p0, com.jph.takephoto.permission.PermissionManager$TPermissionType p1, com.jph.takephoto.model.InvokeParam p2, com.jph.takephoto.app.TakePhoto$TakeResultListener p3) {
        int p1 = p1.ordinal();
        if (PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[p1] != 1) {
            if (PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[p1] != 2) {
                if (PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[p1] != 3) {
                    if (PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[p1] != 4) {
                    } else {
                        try {
                            Method p1 = p2.getMethod();
                            Object v0 = p2.getProxy();
                            Object[] p2 = p2.getArgs();
                            p1.invoke(v0, p2);
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                            Resources p0 = p0.getResources();
                            String p0 = p0.getString(R.string.tip_permission_camera_storage);
                            p3.takeFail(0, p0);
                            Resources p0 = p0.getResources();
                            String p0 = p0.getString(R.string.tip_permission_storage);
                            p3.takeFail(0, p0);
                            Resources p0 = p0.getResources();
                            String p0 = p0.getString(R.string.tip_permission_camera);
                            p3.takeFail(0, p0);
                            Resources p0 = p0.getResources();
                            String p0 = p0.getString(R.string.tip_permission_camera_storage);
                            p3.takeFail(0, p0);
                            if (p0 != 0) {
                                ToastUtils.s(p0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static com.jph.takephoto.permission.PermissionManager$TPermissionType onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        if (p0 == 2000) {
            if (0 < p1.length) {
                if (p2[0] != 0) {
                    String v4 = PermissionManager$TPermission.STORAGE.stringValue();
                    boolean v4 = TextUtils.equals(v4, p1[0]);
                    if (v4 != 0) {
                    } else {
                        String v4 = PermissionManager$TPermission.CAMERA.stringValue();
                        boolean v4 = TextUtils.equals(v4, p1[0]);
                        if (v4 != 0) {
                        }
                    }
                }
                // loop back -> :goto_9
            }
            if (0 != 0) {
                if (0 != 0) {
                    return PermissionManager$TPermissionType.GRANTED;
                }
            }
            if (0 == 0) {
                if (0 != 0) {
                    return PermissionManager$TPermissionType.ONLY_CAMERA_DENIED;
                }
            }
            if (0 == 0) {
                if (0 != 0) {
                    return PermissionManager$TPermissionType.ONLY_STORAGE_DENIED;
                }
            }
            if (0 == 0) {
                if (0 == 0) {
                    return PermissionManager$TPermissionType.DENIED;
                }
            }
        }
        return PermissionManager$TPermissionType.WAIT;
    }

    public static void requestPermission(com.jph.takephoto.model.TContextWrap p0, String[] p1) {
        Fragment v0 = p0.getFragment();
        if (v0 != 0) {
            Fragment p0 = p0.getFragment();
            p0.requestPermissions(p1, 2000);
        } else {
            FragmentActivity p0 = p0.getActivity();
            b.h(p0, p1, 2000);
        }
    }

    // === Inner / Anonymous Class: PermissionManager$1 ===
    // Source file: SourceFile
    class PermissionManager$1 {
        static final int[] $SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType;

        static {
            PermissionManager$TPermissionType[] v0 = PermissionManager$TPermissionType.values();
            PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType = new int[][v0.length];
            try {
                int v1 = PermissionManager$TPermissionType.DENIED.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = PermissionManager$TPermissionType.ONLY_CAMERA_DENIED.ordinal();
                    PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = PermissionManager$TPermissionType.ONLY_STORAGE_DENIED.ordinal();
                        PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = PermissionManager$TPermissionType.GRANTED.ordinal();
                            PermissionManager$1.$SwitchMap$com$jph$takephoto$permission$PermissionManager$TPermissionType[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: PermissionManager$TPermission ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/jph/takephoto/permission/PermissionManager$TPermission;>;
    public final enum PermissionManager$TPermission {
        private static final com.jph.takephoto.permission.PermissionManager$TPermission[] $VALUES;
        public static final com.jph.takephoto.permission.PermissionManager$TPermission CAMERA;
        public static final com.jph.takephoto.permission.PermissionManager$TPermission STORAGE;
        String stringValue;

        private static com.jph.takephoto.permission.PermissionManager$TPermission[] $values() {
            new PermissionManager$TPermission[][2][0] = PermissionManager$TPermission.STORAGE;
            new PermissionManager$TPermission[][2][1] = PermissionManager$TPermission.CAMERA;
            return new PermissionManager$TPermission[][2];
        }

        static {
            PermissionManager$TPermission v0 = new PermissionManager$TPermission("STORAGE", 0, "android.permission.WRITE_EXTERNAL_STORAGE");
            PermissionManager$TPermission.STORAGE = v0;
            PermissionManager$TPermission v0 = new PermissionManager$TPermission("CAMERA", 1, "android.permission.CAMERA");
            PermissionManager$TPermission.CAMERA = v0;
            PermissionManager$TPermission[] v0 = PermissionManager$TPermission.$values();
            PermissionManager$TPermission.$VALUES = v0;
        }

        // Signature: (Ljava/lang/String;)V
        private PermissionManager$TPermission(String p0, int p1, String p2) {
            super(p0, p1);
            this.stringValue = p2;
        }

        public static com.jph.takephoto.permission.PermissionManager$TPermission valueOf(String p0) {
            Enum p0 = Enum.valueOf(PermissionManager$TPermission.class, p0);
            return ((PermissionManager$TPermission) p0);
        }

        public static com.jph.takephoto.permission.PermissionManager$TPermission[] values() {
            Object v0 = PermissionManager$TPermission.$VALUES.clone();
            return ((PermissionManager$TPermission[]) v0);
        }

        public String stringValue() {
            return this.stringValue;
        }

    }

    // === Inner / Anonymous Class: PermissionManager$TPermissionType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/jph/takephoto/permission/PermissionManager$TPermissionType;>;
    public final enum PermissionManager$TPermissionType {
        private static final com.jph.takephoto.permission.PermissionManager$TPermissionType[] $VALUES;
        public static final com.jph.takephoto.permission.PermissionManager$TPermissionType DENIED;
        public static final com.jph.takephoto.permission.PermissionManager$TPermissionType GRANTED;
        public static final com.jph.takephoto.permission.PermissionManager$TPermissionType NOT_NEED;
        public static final com.jph.takephoto.permission.PermissionManager$TPermissionType ONLY_CAMERA_DENIED;
        public static final com.jph.takephoto.permission.PermissionManager$TPermissionType ONLY_STORAGE_DENIED;
        public static final com.jph.takephoto.permission.PermissionManager$TPermissionType WAIT;
        String stringValue;

        private static com.jph.takephoto.permission.PermissionManager$TPermissionType[] $values() {
            new PermissionManager$TPermissionType[][6][0] = PermissionManager$TPermissionType.GRANTED;
            new PermissionManager$TPermissionType[][6][1] = PermissionManager$TPermissionType.DENIED;
            new PermissionManager$TPermissionType[][6][2] = PermissionManager$TPermissionType.WAIT;
            new PermissionManager$TPermissionType[][6][3] = PermissionManager$TPermissionType.NOT_NEED;
            new PermissionManager$TPermissionType[][6][4] = PermissionManager$TPermissionType.ONLY_CAMERA_DENIED;
            new PermissionManager$TPermissionType[][6][5] = PermissionManager$TPermissionType.ONLY_STORAGE_DENIED;
            return new PermissionManager$TPermissionType[][6];
        }

        static {
            PermissionManager$TPermissionType v0 = new PermissionManager$TPermissionType("GRANTED", 0, "已授权");
            PermissionManager$TPermissionType.GRANTED = v0;
            PermissionManager$TPermissionType v0 = new PermissionManager$TPermissionType("DENIED", 1, "未授权");
            PermissionManager$TPermissionType.DENIED = v0;
            PermissionManager$TPermissionType v0 = new PermissionManager$TPermissionType("WAIT", 2, "等待授权");
            PermissionManager$TPermissionType.WAIT = v0;
            PermissionManager$TPermissionType v0 = new PermissionManager$TPermissionType("NOT_NEED", 3, "无需授权");
            PermissionManager$TPermissionType.NOT_NEED = v0;
            PermissionManager$TPermissionType v0 = new PermissionManager$TPermissionType("ONLY_CAMERA_DENIED", 4, "没有拍照权限");
            PermissionManager$TPermissionType.ONLY_CAMERA_DENIED = v0;
            PermissionManager$TPermissionType v0 = new PermissionManager$TPermissionType("ONLY_STORAGE_DENIED", 5, "没有读写SD卡权限");
            PermissionManager$TPermissionType.ONLY_STORAGE_DENIED = v0;
            PermissionManager$TPermissionType[] v0 = PermissionManager$TPermissionType.$values();
            PermissionManager$TPermissionType.$VALUES = v0;
        }

        // Signature: (Ljava/lang/String;)V
        private PermissionManager$TPermissionType(String p0, int p1, String p2) {
            super(p0, p1);
            this.stringValue = p2;
        }

        public static com.jph.takephoto.permission.PermissionManager$TPermissionType valueOf(String p0) {
            Enum p0 = Enum.valueOf(PermissionManager$TPermissionType.class, p0);
            return ((PermissionManager$TPermissionType) p0);
        }

        public static com.jph.takephoto.permission.PermissionManager$TPermissionType[] values() {
            Object v0 = PermissionManager$TPermissionType.$VALUES.clone();
            return ((PermissionManager$TPermissionType[]) v0);
        }

        public String stringValue() {
            return this.stringValue;
        }

    }
}
