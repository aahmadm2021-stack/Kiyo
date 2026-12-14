package com.tongdaxing.xchat_framework;

import android.app.Application;
import android.os.Environment;
import androidx.lifecycle.g1;
import androidx.lifecycle.j1;
import androidx.lifecycle.k1;
import androidx.lifecycle.l1;
import java.io.File;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.r;

public final class BaseApplication implements l1 {
    public static final BaseApplication INSTANCE = new BaseApplication();
    public static Application app;
    private static k1 mAppViewModelStore;
    private static j1.a viewModelFactory;

    private BaseApplication() {
    }

    private final j1.a getAppFactory() throws NullPointerException {
        if (viewModelFactory == null) {
            viewModelFactory = j1.a.f.a(getApp());
        }
        j1.a aVar = viewModelFactory;
        r.e(aVar);
        return aVar;
    }

    public final Application getApp() throws UninitializedPropertyAccessException {
        Application application = app;
        if (application != null) {
            return application;
        }
        r.z("app");
        return null;
    }

    public final j1 getAppViewModelProvider() {
        return new j1(this, getAppFactory());
    }

    public final String getFaceUnityDownloadPath() {
        String path;
        File externalFilesDir = getApp().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        return (externalFilesDir == null || (path = externalFilesDir.getPath()) == null) ? "" : path;
    }

    public final String getGiftDownloadPath() throws UninitializedPropertyAccessException {
        File externalFilesDir;
        String path;
        Application app2 = getApp();
        return (app2 == null || (externalFilesDir = app2.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) == null || (path = externalFilesDir.getPath()) == null) ? "" : path;
    }

    public final <T extends g1> T getViewModel(Class<T> type) throws NullPointerException {
        r.h(type, "type");
        return (T) getAppViewModelProvider().a(type);
    }

    public k1 getViewModelStore() throws UninitializedPropertyAccessException {
        k1 k1Var = mAppViewModelStore;
        if (k1Var != null) {
            return k1Var;
        }
        r.z("mAppViewModelStore");
        return null;
    }

    public final String getWebViewFileCachePath() throws UninitializedPropertyAccessException {
        String path;
        File cacheDir;
        Application app2 = getApp();
        if (app2 == null || (cacheDir = app2.getCacheDir()) == null || (path = cacheDir.getPath()) == null) {
            path = "";
        }
        return path + "/web";
    }

    public final void onCreate(Application app2) throws NullPointerException {
        r.h(app2, "app");
        INSTANCE.setApp(app2);
        mAppViewModelStore = new k1();
    }

    public final void setApp(Application application) throws NullPointerException {
        r.h(application, "<set-?>");
        app = application;
    }
}