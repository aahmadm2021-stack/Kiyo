package com.kiyo.mobile;

import android.app.Activity;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.ui.ThemePreViewActivity;
import com.kiyo.mobile.ui.example.DebugToolActivity;
import com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity;
import com.kiyo.mobile.ui.example.lottie.LottiePlayActivity;
import com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity;
import com.kiyo.mobile.ui.login.activity.BinderPhoneActivity;
import com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity;
import com.kiyo.mobile.ui.login.activity.PasswordLoginActivity;
import com.kiyo.mobile.ui.login.activity.ResetBindPhoneActivity;
import com.kiyo.mobile.ui.login.activity.ResetPwdActivity;
import com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity;
import com.kiyo.mobile.ui.login.activity.e1;
import com.kiyo.mobile.ui.login.activity.i0;
import com.kiyo.mobile.ui.login.activity.m;
import com.kiyo.mobile.ui.login.activity.o0;
import com.kiyo.mobile.ui.login.activity.u0;
import com.kiyo.mobile.ui.login.activity.v;
import com.kiyo.mobile.ui.me.model.UserMvpModel;
import com.kiyo.mobile.ui.me.user.activity.MedalListActivity;
import com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity;
import com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.mvi.di.NetworkModule_ProvideCommonServiceFactory;
import com.tongdaxing.xchat_core.mvi.di.NimServiceModule_ProvidesMsgServiceFactory;
import com.tongdaxing.xchat_core.mvi.di.ObjectsModule_ProvidersCountryInfoFactory;
import com.tongdaxing.xchat_core.mvi.repository.RoomInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.ShareRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserRelationRepository;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_HiltModules;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_HiltModules;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import java.util.Map;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthDebugActivity, VerificationLoginAuthActivity, verificationLoginAuthActivity, verificationLoginAuthDebugActivity
 */

public abstract class a {

    private static final class C٠٠٩٥a implements wg.a {
        private final f a;

        private final d f٤٧١٥b;

        private Activity f٤٧١٦c;

        public C٠٠٩٥a a(Activity activity) {
            this.f٤٧١٦c = (Activity) dagger.internal.e.b(activity);
            return this;
        }

        public g build() {
            dagger.internal.e.a(this.f٤٧١٦c, Activity.class);
            return new b(this.a, this.f٤٧١٥b, this.f٤٧١٦c);
        }

        private C٠٠٩٥a(f fVar, d dVar) {
            this.a = fVar;
            this.f٤٧١٥b = dVar;
        }
    }

    private static final class b extends g {
        private final f a;

        private final d f٤٧١٧b;

        private final b f٤٧١٨c = this;

        b(f fVar, d dVar, Activity activity) {
            this.a = fVar;
            this.f٤٧١٧b = dVar;
        }

        private BinderPhoneActivity s(BinderPhoneActivity binderPhoneActivity) {
            m.b(binderPhoneActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            m.a(binderPhoneActivity, new zc.a());
            return binderPhoneActivity;
        }

        private ForgetPasswordActivity t(ForgetPasswordActivity forgetPasswordActivity) {
            v.b(forgetPasswordActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            v.a(forgetPasswordActivity, new zc.a());
            return forgetPasswordActivity;
        }

        private PasswordLoginActivity u(PasswordLoginActivity passwordLoginActivity) {
            i0.a(passwordLoginActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            return passwordLoginActivity;
        }

        private ResetBindPhoneActivity v(ResetBindPhoneActivity resetBindPhoneActivity) {
            o0.b(resetBindPhoneActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            o0.a(resetBindPhoneActivity, new zc.a());
            return resetBindPhoneActivity;
        }

        private ResetPwdActivity w(ResetPwdActivity resetPwdActivity) {
            u0.b(resetPwdActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            u0.a(resetPwdActivity, new zc.a());
            return resetPwdActivity;
        }

        private VerificationLoginAuthActivity x(VerificationLoginAuthActivity verificationLoginAuthActivity) {
            e1.b(verificationLoginAuthActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            e1.a(verificationLoginAuthActivity, new zc.a());
            return verificationLoginAuthActivity;
        }

        private VerificationLoginAuthDebugActivity y(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity) {
            com.kiyo.mobile.ui.example.verify.h.a(verificationLoginAuthDebugActivity, ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo());
            return verificationLoginAuthDebugActivity;
        }

        @Override // com.kiyo.mobile.room.d
        public void a(RoomFrameActivity roomFrameActivity) {
        }

        public xg.a.b b() {
            return xg.b.a(r(), new g(this.a, this.f٤٧١٧b, (com.kiyo.mobile.b) null));
        }

        @Override // com.kiyo.mobile.ui.login.activity.d1
        public void c(VerificationLoginAuthActivity verificationLoginAuthActivity) {
            x(verificationLoginAuthActivity);
        }

        @Override // com.kiyo.mobile.ui.example.c
        public void d(DebugToolActivity debugToolActivity) {
        }

        @Override // com.kiyo.mobile.ui.l
        public void e(ThemePreViewActivity themePreViewActivity) {
        }

        @Override // com.kiyo.mobile.ui.f
        public void f(MainActivity mainActivity) {
        }

        public void g(ResetPwdActivity resetPwdActivity) {
            w(resetPwdActivity);
        }

        @Override // com.kiyo.mobile.ui.example.lazyFragment.b
        public void h(DebugLazyFragmentActivity debugLazyFragmentActivity) {
        }

        @Override // com.kiyo.mobile.ui.me.user.activity.u
        public void i(ShareToFriendsActivity shareToFriendsActivity) {
        }

        @Override // com.kiyo.mobile.ui.me.user.activity.r
        public void j(ShareToFansActivity shareToFansActivity) {
        }

        @Override // com.kiyo.mobile.ui.example.lottie.e
        public void k(LottiePlayActivity lottiePlayActivity) {
        }

        @Override // com.kiyo.mobile.ui.login.activity.u
        public void l(ForgetPasswordActivity forgetPasswordActivity) {
            t(forgetPasswordActivity);
        }

        public void m(ResetBindPhoneActivity resetBindPhoneActivity) {
            v(resetBindPhoneActivity);
        }

        public void n(BinderPhoneActivity binderPhoneActivity) {
            s(binderPhoneActivity);
        }

        @Override // com.kiyo.mobile.ui.example.verify.g
        public void o(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity) {
            y(verificationLoginAuthDebugActivity);
        }

        @Override // com.kiyo.mobile.ui.login.activity.h0
        public void p(PasswordLoginActivity passwordLoginActivity) {
            u(passwordLoginActivity);
        }

        @Override // com.kiyo.mobile.ui.me.user.activity.o
        public void q(MedalListActivity medalListActivity) {
        }

        public Map r() {
            return dagger.internal.c.a(dagger.internal.d.b(3).c(sb.d.a, Boolean.valueOf(sb.b.a())).c(ShareViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(ShareViewModel_HiltModules.KeyModule.provide())).c(UserRelationViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(UserRelationViewModel_HiltModules.KeyModule.provide())).a());
        }
    }

    private static final class c implements wg.b {
        private final f a;

        private yg.g f٤٧١٩b;

        public h build() {
            dagger.internal.e.a(this.f٤٧١٩b, yg.g.class);
            return new d(this.a, this.f٤٧١٩b);
        }

        public c a(yg.g gVar) {
            this.f٤٧١٩b = (yg.g) dagger.internal.e.b(gVar);
            return this;
        }

        private c(f fVar) {
            this.a = fVar;
        }
    }

    private static final class d extends h {
        private final f a;

        private final d f٤٧٢٠b = this;

        dagger.internal.f f٤٧٢١c;

        private static final class C٠٠٩٦a implements dagger.internal.f {
            private final f a;

            private final d f٤٧٢٢b;

            private final int f٤٧٢٣c;

            C٠٠٩٦a(f fVar, d dVar, int i2) {
                this.a = fVar;
                this.f٤٧٢٢b = dVar;
                this.f٤٧٢٣c = i2;
            }

            public Object get() throws AssertionError {
                if (this.f٤٧٢٣c == 0) {
                    return yg.c.a();
                }
                throw new AssertionError(this.f٤٧٢٣c);
            }
        }

        d(f fVar, yg.g gVar) {
            this.a = fVar;
            c(gVar);
        }

        private void c(yg.g gVar) {
            this.f٤٧٢١c = dagger.internal.b.b(new C٠٠٩٦a(this.a, this.f٤٧٢٠b, 0));
        }

        public wg.a a() {
            return new C٠٠٩٥a(this.a, this.f٤٧٢٠b);
        }

        public tg.a b() {
            return (tg.a) this.f٤٧٢١c.get();
        }
    }

    public static final class e {
        public e a(zg.a aVar) {
            dagger.internal.e.b(aVar);
            return this;
        }

        public i b() {
            return new f();
        }

        private e() {
        }
    }

    private static final class f extends i {
        private final f a = this;

        dagger.internal.f f٤٧٢٤b;

        dagger.internal.f f٤٧٢٥c;

        dagger.internal.f f٤٧٢٦d;
        dagger.internal.f e;

        dagger.internal.f f٤٧٢٧f;
        dagger.internal.f g;

        dagger.internal.f f٤٧٢٨h;

        private static final class C٠٠٩٧a implements dagger.internal.f {
            private final f a;

            private final int f٤٧٢٩b;

            C٠٠٩٧a(f fVar, int i2) {
                this.a = fVar;
                this.f٤٧٢٩b = i2;
            }

            public Object get() throws AssertionError {
                switch (this.f٤٧٢٩b) {
                    case 0:
                        return new UserMvpModel();
                    case 1:
                        return NimServiceModule_ProvidesMsgServiceFactory.providesMsgService();
                    case 2:
                        return new ShareRepository((ServerApi) this.a.f٤٧٢٦d.get());
                    case 3:
                        return NetworkModule_ProvideCommonServiceFactory.provideCommonService();
                    case 4:
                        return new UserInfoRepository((ServerApi) this.a.f٤٧٢٦d.get());
                    case 5:
                        return new RoomInfoRepository((ServerApi) this.a.f٤٧٢٦d.get());
                    case 6:
                        return new UserRelationRepository((ServerApi) this.a.f٤٧٢٦d.get());
                    default:
                        throw new AssertionError(this.f٤٧٢٩b);
                }
            }
        }

        f() {
            c();
        }

        private void c() {
            this.f٤٧٢٤b = dagger.internal.b.b(new C٠٠٩٧a(this.a, 0));
            this.f٤٧٢٥c = dagger.internal.b.b(new C٠٠٩٧a(this.a, 1));
            this.f٤٧٢٦d = dagger.internal.b.b(new C٠٠٩٧a(this.a, 3));
            this.e = dagger.internal.b.b(new C٠٠٩٧a(this.a, 2));
            this.f٤٧٢٧f = dagger.internal.b.b(new C٠٠٩٧a(this.a, 4));
            this.g = dagger.internal.b.b(new C٠٠٩٧a(this.a, 5));
            this.f٤٧٢٨h = dagger.internal.b.b(new C٠٠٩٧a(this.a, 6));
        }

        @Override // com.kiyo.mobile.f
        public void a(KiyoLiveApplication kiyoLiveApplication) {
        }

        public wg.b b() {
            return new c(this.a);
        }
    }

    public static e a() {
        return new e();
    }
}