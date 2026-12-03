package com.kiyo.mobile.presenter.init;

import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.presenter.login.BaseCertMvpPresenter;
import com.tongdaxing.xchat_core.bean.initial.SplashComponent;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import u5.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/presenter/login/BaseCertMvpPresenter<Lcom/kiyo/mobile/presenter/init/IInitView;>;
public final class InitPresenter extends com.kiyo.mobile.presenter.login.BaseCertMvpPresenter {
    private final kotlin.f model$delegate;
    private final kotlin.f safetyCheckerModel$delegate;

    public InitPresenter() {
        super();
        f v1 = g.a(LazyThreadSafetyMode.NONE, InitPresenter$model$2.INSTANCE);
        this.model$delegate = v1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, InitPresenter$safetyCheckerModel$2.INSTANCE);
        this.safetyCheckerModel$delegate = v0;
    }

    private final com.kiyo.mobile.model.InitModel getModel() {
        Object v0 = this.model$delegate.getValue();
        return ((InitModel) v0);
    }

    private final u5.a getSafetyCheckerModel() {
        Object v0 = this.safetyCheckerModel$delegate.getValue();
        return ((a) v0);
    }

    public final com.tongdaxing.xchat_core.bean.initial.SplashComponent getLocalSplashVo() {
        InitModel v0 = this.getModel();
        SplashComponent v0 = v0.o();
        return v0;
    }

    public final void init() {
        InitModel v0 = this.getModel();
        v0.s();
    }

    public final void reportSafetyCheckResult(com.juxiao.safetychecker.bean.SafetyCheckResultBean p0) {
        t.f(p0, "checkResult");
        a v0 = this.getSafetyCheckerModel();
        v0.a(p0);
    }

    public final void updateSplashImageIndex() {
        InitModel v0 = this.getModel();
        v0.z();
    }

}