package com.juxiao.safetychecker.safe;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import com.juxiao.safetychecker.bean.CheckResultBean;
import com.juxiao.safetychecker.bean.SafetyCheckResultBean;
import e5.b;
import e5.c;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
public class SafetyChecker {
    private static volatile com.juxiao.safetychecker.safe.SafetyChecker a;

    static {
        System.loadLibrary("ndk-safetychecker");
    }

    private SafetyChecker() {
        super();
    }

    private void b(com.juxiao.safetychecker.bean.SafetyCheckResultBean p0) {
        try {
            Exception v0 = new Exception("xxx");
            throw v0;
        }
        catch (Exception e) {
            StackTraceElement[] v1 = e.getStackTrace();
            if (0 < v1.length) {
                if (v1[0] != 0) {
                    String v7 = v1[0].getClassName();
                    boolean v7 = "de.robv.android.xposed.XposedBridge".equals(v7);
                    if (v7 == 0) {
                        String v6 = v1[0].getMethodName();
                        boolean v6 = "handleHookedMethod".equals(v6);
                        if (v6 != 0) {
                            p0.setCheckStatus(1);
                            CheckResultBean v1 = p0.getXposedCheckResult();
                            v1.setJavaExceptionCheckStatus(1);
                        } else {
                            // loop back -> :goto_f
                        }
                        CheckResultBean v1 = p0.getXposedCheckResult();
                        int v1 = v1.getJavaExceptionCheckStatus();
                        if (v1 == 0) {
                            String v0 = e.getMessage();
                            if (v0 != 0) {
                                boolean v0 = v0.contains("de.robv.android.xposed.XposedBridge");
                                if (v0 != 0) {
                                p0.setCheckStatus(1);
                                CheckResultBean p0 = p0.getXposedCheckResult();
                                p0.setJavaExceptionCheckStatus(1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void c(android.content.Context p0, com.juxiao.safetychecker.bean.SafetyCheckResultBean p1) {
        PackageManager v0 = p0.getPackageManager();
        List v0 = v0.getInstalledApplications(128);
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            boolean v2 = "de.robv.android.xposed.installer".equals(((ApplicationInfo) v1).packageName);
            if (v2 == 0) {
                boolean v2 = "io.va.exposed".equals(((ApplicationInfo) v1).packageName);
                if (v2 == 0) {
                    boolean v2 = "me.weishu.exp".equals(((ApplicationInfo) v1).packageName);
                    if (v2 != 0) {
                    } else {
                        boolean v2 = "com.lishu.net.LishuNet".equals(((ApplicationInfo) v1).packageName);
                        if (v2 != 0) {
                            p1.setCheckStatus(1);
                            CheckResultBean v0 = p1.getLishuNetCheckResult();
                            v0.setJavaInstalledCheckStatus(1);
                            CheckResultBean p1 = p1.getLishuNetCheckResult();
                            PackageManager p0 = p0.getPackageManager();
                            CharSequence p0 = ((ApplicationInfo) v1).loadLabel(p0);
                            String p0 = p0.toString();
                            p1.setInstallAppName(p0);
                            return;
                        }
                        boolean v2 = "cn.mm.gk".equals(((ApplicationInfo) v1).packageName);
                        if (v2 == 0) {
                            boolean v2 = "com.zhangkongapp.joke.bamenshenqi".equals(((ApplicationInfo) v1).packageName);
                            if (v2 != 0) {
                            } else {
                                boolean v2 = "catch_.me.if_.you_.can_".equals(((ApplicationInfo) v1).packageName);
                                if (v2 == 0) {
                                boolean v2 = "catch_.me1.if_.you_.can_".equals(((ApplicationInfo) v1).packageName);
                                if (v2 == 0) { /* -> :cond_e */ }
                                }
                                p1.setCheckStatus(1);
                                CheckResultBean v0 = p1.getGameGuardianCheckResult();
                                v0.setJavaInstalledCheckStatus(1);
                                CheckResultBean p1 = p1.getGameGuardianCheckResult();
                                PackageManager p0 = p0.getPackageManager();
                                CharSequence p0 = ((ApplicationInfo) v1).loadLabel(p0);
                                String p0 = p0.toString();
                                p1.setInstallAppName(p0);
                                return;
                            }
                        }
                        p1.setCheckStatus(1);
                        CheckResultBean v0 = p1.getBamenCheckResult();
                        v0.setJavaInstalledCheckStatus(1);
                        CheckResultBean p1 = p1.getBamenCheckResult();
                        PackageManager p0 = p0.getPackageManager();
                        CharSequence p0 = ((ApplicationInfo) v1).loadLabel(p0);
                        String p0 = p0.toString();
                        p1.setInstallAppName(p0);
                        return;
                    }
                }
            }
            p1.setCheckStatus(1);
            CheckResultBean v0 = p1.getXposedCheckResult();
            v0.setJavaInstalledCheckStatus(1);
            CheckResultBean p1 = p1.getXposedCheckResult();
            PackageManager p0 = p0.getPackageManager();
            CharSequence p0 = ((ApplicationInfo) v1).loadLabel(p0);
            String p0 = p0.toString();
            p1.setInstallAppName(p0);
        }
    }

    public static com.juxiao.safetychecker.safe.SafetyChecker d() {
        if (SafetyChecker.a == 0) {
            synchronized (SafetyChecker.class) {
                try {
                    if (SafetyChecker.a == 0) {
                        SafetyChecker v1 = new SafetyChecker();
                        SafetyChecker.a = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return SafetyChecker.a;
    }

    public com.juxiao.safetychecker.bean.SafetyCheckResultBean a(android.content.Context p0) {
        SafetyCheckResultBean v0 = new SafetyCheckResultBean();
        try {
            this.c(p0, v0);
        }
        catch (Exception e) {
            e.printStackTrace();
            try {
                this.b(v0);
            }
            catch (Exception e) {
                e.printStackTrace();
                try {
                    boolean v2 = this.checkHook();
                    if (v2 == 1) {
                        v0.setCheckStatus(1);
                        CheckResultBean v2 = v0.getXposedCheckResult();
                        v2.setJniInstalledCheckStatus(1);
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                        boolean p0 = this.e(p0);
                        if (p0 != 0) {
                            v0.setCheckStatus(1);
                            CheckResultBean p0 = v0.getMoreOpenCheckResult();
                            p0.setJavaExceptionCheckStatus(1);
                        }
                        return v0;
                    }
                }
            }
        }
    }

    public native boolean checkHook();

    public boolean e(android.content.Context p0) {
        try {
            long v1 = System.currentTimeMillis();
            StringBuilder v3 = new StringBuilder();
            v3.append("moreOpenCheck START --> ");
            v3.append(v1, v2);
            c v3 = c.f();
            boolean v5 = v3.e(p0, 0);
            StringBuilder v6 = new StringBuilder();
            v6.append("checkByPrivateFilePath result --> : ");
            v6.append(v5);
            boolean p0 = v3.d(p0, 0);
            StringBuilder v6 = new StringBuilder();
            v6.append("checkByOriginApkPackageName result --> : ");
            v6.append(p0);
            boolean v6 = v3.b(0);
            StringBuilder v7 = new StringBuilder();
            v7.append("checkByHasSameUid result --> : ");
            v7.append(v6);
            boolean v7 = v3.c(0);
            StringBuilder v8 = new StringBuilder();
            v8.append("checkByMultiApkPackageName result --> : ");
            v8.append(v7);
            b v8 = b.b();
            String v8 = v8.a();
            boolean v3 = v3.a(v8, 0);
            StringBuilder v4 = new StringBuilder();
            v4.append("checkByCreateLocalServerSocket result --> : ");
            v4.append(v3);
            long v8 = System.currentTimeMillis();
            StringBuilder v1 = new StringBuilder();
            v1.append("moreOpenCheck END --> ");
            v1.append((v8 - v1), "checkByMultiApkPackageName result --> : ");
        }
        if (v5 == 0) {
            if (p0 == 0) {
                if (v6 == 0) {
                    if (v7 == 0) {
                        if (v3 != 0) {
                        }
                        return 1;
                        catch (Exception e) {
                            e.printStackTrace();
                            return 1;
                        }
                    }
                }
            }
        }
    }

}