package com.kiyo.mobile;

import android.app.Activity;
import androidx.lifecycle.i0;
import com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity;
import com.kiyo.mobile.ui.example.verify.h;
import com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity;
import com.kiyo.mobile.ui.login.activity.PasswordLoginActivity;
import com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity;
import com.kiyo.mobile.ui.login.activity.f0;
import com.kiyo.mobile.ui.login.activity.i;
import com.kiyo.mobile.ui.login.activity.v;
import com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity;
import com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity;
import com.kiyo.mobile.ui.me.setting.activity.i;
import com.kiyo.mobile.ui.me.setting.activity.m;
import com.kiyo.mobile.ui.me.viewmodels.MedalViewModel;
import com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity;
import com.kiyo.mobile.ui.me.wallet.activity.f;
import com.kiyo.mobile.ui.wrapper.a;
import com.netease.nimlib.sdk.msg.MsgService;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.mvi.di.NetworkModule_ProvideCommonServiceFactory;
import com.tongdaxing.xchat_core.mvi.di.NimServiceModule_ProvidesMsgServiceFactory;
import com.tongdaxing.xchat_core.mvi.di.ObjectsModule_ProvidersCountryInfoFactory;
import com.tongdaxing.xchat_core.mvi.repository.RoomInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.ShareRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserRelationRepository;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_Factory;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_MembersInjector;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_Factory;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_MembersInjector;
import com.tongdaxing.xchat_core.state.UiState;
import dagger.hilt.android.internal.managers.c;
import dagger.internal.b;
import dagger.internal.c;
import dagger.internal.d;
import dagger.internal.e;
import gb.a;
import java.util.Map;
import java.util.Set;
import l7.b;
import na.a;
import na.c;
import r7.a;
import r7.c;
import r7.d;
import ra.b;

// Source file: SourceFile
public abstract class b {
    public static com.kiyo.mobile.b$e a() {
        b$e v0 = new b$e(0);
        return v0;
    }

    // === Inner / Anonymous Class: b$a ===
    // Source file: SourceFile
    final class b$a implements qa.a {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private android.app.Activity c;

        private b$a(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1) {
            super();
            this.a = p0;
            this.b = p1;
        }

        b$a(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, com.kiyo.mobile.a p2) {
            super(p0, p1);
        }

        public qa.a a(android.app.Activity p0) {
            b$a p0 = this.b(p0);
            return p0;
        }

        public com.kiyo.mobile.b$a b(android.app.Activity p0) {
            Object p0 = d.b(p0);
            this.c = ((Activity) p0);
            return this;
        }

        public oa.a build() {
            m v0 = this.c();
            return v0;
        }

        public com.kiyo.mobile.m c() {
            d.a(this.c, Activity.class);
            b$b v0 = new b$b(this.a, this.b, this.c, 0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$b ===
    // Source file: SourceFile
    final class b$b extends com.kiyo.mobile.m {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private final com.kiyo.mobile.b$b c;

        private b$b(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, android.app.Activity p2) {
            super();
            this.c = this;
            this.a = p0;
            this.b = p1;
        }

        b$b(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, android.app.Activity p2, com.kiyo.mobile.c p3) {
            super(p0, p1, p2);
        }

        private com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity s(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            f.b(p0, v0);
            a v0 = new a();
            f.a(p0, v0);
            return p0;
        }

        private com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity t(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            i.b(p0, v0);
            a v0 = new a();
            i.a(p0, v0);
            return p0;
        }

        private com.kiyo.mobile.ui.login.activity.PasswordLoginActivity u(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            v.a(p0, v0);
            return p0;
        }

        private com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity v(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            i.b(p0, v0);
            a v0 = new a();
            i.a(p0, v0);
            return p0;
        }

        private com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity w(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            m.b(p0, v0);
            a v0 = new a();
            m.a(p0, v0);
            return p0;
        }

        private com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity x(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            f0.b(p0, v0);
            a v0 = new a();
            f0.a(p0, v0);
            return p0;
        }

        private com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity y(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0) {
            CountryInfo v0 = ObjectsModule_ProvidersCountryInfoFactory.providersCountryInfo();
            h.a(p0, v0);
            return p0;
        }

        public void a(com.kiyo.mobile.room.RoomFrameActivity p0) {
            return;
        }

        public void b(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
            this.w(p0);
        }

        public ra.a$b c() {
            Set v0 = this.r();
            b$g v1 = new b$g(this.a, this.b, 0);
            a$b v0 = b.a(v0, v1);
            return v0;
        }

        public void d(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0) {
            this.x(p0);
        }

        public void e(com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity p0) {
            return;
        }

        public void f(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0) {
            this.s(p0);
        }

        public void g(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0) {
            return;
        }

        public void h(com.kiyo.mobile.ui.example.DebugToolActivity p0) {
            return;
        }

        public void i(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0) {
            this.t(p0);
        }

        public void j(com.kiyo.mobile.ui.MainActivity p0) {
            return;
        }

        public void k(com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity p0) {
            return;
        }

        public void l(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0) {
            this.v(p0);
        }

        public void m(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0) {
            this.y(p0);
        }

        public void n(com.kiyo.mobile.ui.message.activity.FansListActivity p0) {
            return;
        }

        public void o(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
            this.u(p0);
        }

        public void p(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0) {
            return;
        }

        public void q(com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity p0) {
            return;
        }

        public java.util.Set r() {
            e v0 = e.c(3);
            String v1 = c.a();
            e v0 = v0.a(v1);
            String v1 = ShareViewModel_HiltModules_KeyModule_ProvideFactory.provide();
            e v0 = v0.a(v1);
            String v1 = UserRelationViewModel_HiltModules_KeyModule_ProvideFactory.provide();
            e v0 = v0.a(v1);
            Set v0 = v0.b();
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$c ===
    // Source file: SourceFile
    final class b$c implements qa.b {
        private final com.kiyo.mobile.b$f a;

        private b$c(com.kiyo.mobile.b$f p0) {
            super();
            this.a = p0;
        }

        b$c(com.kiyo.mobile.b$f p0, com.kiyo.mobile.d p1) {
            super(p0);
        }

        public com.kiyo.mobile.n a() {
            b$d v0 = new b$d(this.a, 0);
            return v0;
        }

        public oa.b build() {
            n v0 = this.a();
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$d ===
    // Source file: SourceFile
    final class b$d extends com.kiyo.mobile.n {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private gb.a c;

        private b$d(com.kiyo.mobile.b$f p0) {
            super();
            this.b = this;
            this.a = p0;
            this.c();
        }

        b$d(com.kiyo.mobile.b$f p0, com.kiyo.mobile.e p1) {
            super(p0);
        }

        private void c() {
            b$d$a v0 = new b$d$a(this.a, this.b, 0);
            a v0 = b.a(v0);
            this.c = v0;
        }

        public na.a a() {
            Object v0 = this.c.get();
            return ((a) v0);
        }

        public qa.a b() {
            b$a v0 = new b$a(this.a, this.b, 0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$d$a ===
    // Source file: SourceFile
    final class b$d$a implements gb.a {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private final int c;

        b$d$a(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, int p2) {
            super();
            this.a = p0;
            this.b = p1;
            this.c = p2;
        }

        public Object get() {
            if (this.c == 0) {
                a v0 = c.a();
                return v0;
            }
            AssertionError v0 = new AssertionError(this.c);
            throw v0;
        }

    }

    // === Inner / Anonymous Class: b$e ===
    // Source file: SourceFile
    public final class b$e {
        private b$e() {
            super();
        }

        b$e(com.kiyo.mobile.f p0) {
            super();
        }

        public com.kiyo.mobile.b$e a(sa.a p0) {
            d.b(p0);
            return this;
        }

        public com.kiyo.mobile.o b() {
            b$f v0 = new b$f(0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$f ===
    // Source file: SourceFile
    final class b$f extends com.kiyo.mobile.o {
        private final com.kiyo.mobile.b$f a;
        private gb.a b;
        private gb.a c;
        private gb.a d;
        private gb.a e;
        private gb.a f;
        private gb.a g;
        private gb.a h;

        private b$f() {
            super();
            this.a = this;
            this.j();
        }

        b$f(com.kiyo.mobile.g p0) {
            super();
        }

        static gb.a c(com.kiyo.mobile.b$f p0) {
            return p0.d;
        }

        static gb.a d(com.kiyo.mobile.b$f p0) {
            return p0.c;
        }

        static gb.a e(com.kiyo.mobile.b$f p0) {
            return p0.g;
        }

        static gb.a f(com.kiyo.mobile.b$f p0) {
            return p0.e;
        }

        static gb.a g(com.kiyo.mobile.b$f p0) {
            return p0.f;
        }

        static gb.a h(com.kiyo.mobile.b$f p0) {
            return p0.b;
        }

        static gb.a i(com.kiyo.mobile.b$f p0) {
            return p0.h;
        }

        private void j() {
            b$f$a v0 = new b$f$a(this.a, 0);
            a v0 = b.a(v0);
            this.b = v0;
            b$f$a v0 = new b$f$a(this.a, 1);
            a v0 = b.a(v0);
            this.c = v0;
            b$f$a v0 = new b$f$a(this.a, 3);
            a v0 = b.a(v0);
            this.d = v0;
            b$f$a v0 = new b$f$a(this.a, 2);
            a v0 = b.a(v0);
            this.e = v0;
            b$f$a v0 = new b$f$a(this.a, 4);
            a v0 = b.a(v0);
            this.f = v0;
            b$f$a v0 = new b$f$a(this.a, 5);
            a v0 = b.a(v0);
            this.g = v0;
            b$f$a v0 = new b$f$a(this.a, 6);
            a v0 = b.a(v0);
            this.h = v0;
        }

        public void a(com.kiyo.mobile.KiyoLiveApplication p0) {
            return;
        }

        public qa.b b() {
            b$c v0 = new b$c(this.a, 0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$f$a ===
    // Source file: SourceFile
    final class b$f$a implements gb.a {
        private final com.kiyo.mobile.b$f a;
        private final int b;

        b$f$a(com.kiyo.mobile.b$f p0, int p1) {
            super();
            this.a = p0;
            this.b = p1;
        }

        public Object get() {
            switch (this.b) {
                case 0: /* branch -> @0x5f */ break;
                case 1: /* branch -> @0x5a */ break;
                case 2: /* branch -> @0x48 */ break;
                case 3: /* branch -> @0x43 */ break;
                case 4: /* branch -> @0x31 */ break;
                case 5: /* branch -> @0x1f */ break;
                case 6: /* branch -> @0xd */ break;
            }
            AssertionError v0 = new AssertionError(this.b);
            throw v0;
            a v1 = b$f.c(this.a);
            Object v1 = v1.get();
            UserRelationRepository v0 = new UserRelationRepository(((ServerApi) v1));
            return v0;
            a v1 = b$f.c(this.a);
            Object v1 = v1.get();
            RoomInfoRepository v0 = new RoomInfoRepository(((ServerApi) v1));
            return v0;
            a v1 = b$f.c(this.a);
            Object v1 = v1.get();
            UserInfoRepository v0 = new UserInfoRepository(((ServerApi) v1));
            return v0;
            ServerApi v0 = NetworkModule_ProvideCommonServiceFactory.provideCommonService();
            return v0;
            a v1 = b$f.c(this.a);
            Object v1 = v1.get();
            ShareRepository v0 = new ShareRepository(((ServerApi) v1));
            return v0;
            MsgService v0 = NimServiceModule_ProvidesMsgServiceFactory.providesMsgService();
            return v0;
            b v0 = new b();
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$g ===
    // Source file: SourceFile
    final class b$g implements qa.c {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private androidx.lifecycle.i0 c;
        private na.c d;

        private b$g(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1) {
            super();
            this.a = p0;
            this.b = p1;
        }

        b$g(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, com.kiyo.mobile.h p2) {
            super(p0, p1);
        }

        public qa.c a(na.c p0) {
            b$g p0 = this.e(p0);
            return p0;
        }

        public qa.c b(androidx.lifecycle.i0 p0) {
            b$g p0 = this.d(p0);
            return p0;
        }

        public oa.c build() {
            p v0 = this.c();
            return v0;
        }

        public com.kiyo.mobile.p c() {
            d.a(this.c, i0.class);
            d.a(this.d, c.class);
            new b$h().<init>(this.a, this.b, this.c, this.d, 0);
            return new b$h();
        }

        public com.kiyo.mobile.b$g d(androidx.lifecycle.i0 p0) {
            Object p0 = d.b(p0);
            this.c = ((i0) p0);
            return this;
        }

        public com.kiyo.mobile.b$g e(na.c p0) {
            Object p0 = d.b(p0);
            this.d = ((c) p0);
            return this;
        }

    }

    // === Inner / Anonymous Class: b$h ===
    // Source file: SourceFile
    final class b$h extends com.kiyo.mobile.p {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private final com.kiyo.mobile.b$h c;
        private gb.a d;
        private gb.a e;
        private gb.a f;

        private b$h(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, androidx.lifecycle.i0 p2, na.c p3) {
            super();
            this.c = this;
            this.a = p0;
            this.b = p1;
            this.e(p2, p3);
        }

        b$h(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, androidx.lifecycle.i0 p2, na.c p3, com.kiyo.mobile.i p4) {
            super(p0, p1, p2, p3);
        }

        static com.kiyo.mobile.ui.me.viewmodels.MedalViewModel b(com.kiyo.mobile.b$h p0, com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p1) {
            MedalViewModel p0 = p0.f(p1);
            return p0;
        }

        static com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel c(com.kiyo.mobile.b$h p0, com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel p1) {
            ShareViewModel p0 = p0.g(p1);
            return p0;
        }

        static com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel d(com.kiyo.mobile.b$h p0, com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel p1) {
            UserRelationViewModel p0 = p0.h(p1);
            return p0;
        }

        private void e(androidx.lifecycle.i0 p0, na.c p1) {
            b$h$a p0 = new b$h$a(this.a, this.b, this.c, 0);
            this.d = p0;
            b$h$a p0 = new b$h$a(this.a, this.b, this.c, 1);
            this.e = p0;
            b$h$a p0 = new b$h$a(this.a, this.b, this.c, 2);
            this.f = p0;
        }

        private com.kiyo.mobile.ui.me.viewmodels.MedalViewModel f(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
            UiState v0 = new UiState();
            d.a(p0, v0);
            return p0;
        }

        private com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel g(com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel p0) {
            UiState v0 = new UiState();
            ShareViewModel_MembersInjector.injectUiState(p0, v0);
            return p0;
        }

        private com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel h(com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel p0) {
            UiState v0 = new UiState();
            UserRelationViewModel_MembersInjector.injectUiState(p0, v0);
            return p0;
        }

        public java.util.Map a() {
            c v0 = c.b(3);
            c v0 = v0.c("com.kiyo.mobile.ui.me.viewmodels.MedalViewModel", this.d);
            c v0 = v0.c("com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel", this.e);
            c v0 = v0.c("com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel", this.f);
            Map v0 = v0.a();
            return v0;
        }

    }

    // === Inner / Anonymous Class: b$h$a ===
    // Source file: SourceFile
    final class b$h$a implements gb.a {
        private final com.kiyo.mobile.b$f a;
        private final com.kiyo.mobile.b$d b;
        private final com.kiyo.mobile.b$h c;
        private final int d;

        b$h$a(com.kiyo.mobile.b$f p0, com.kiyo.mobile.b$d p1, com.kiyo.mobile.b$h p2, int p3) {
            super();
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
        }

        public Object get() {
            if (this.d != 0) {
                if (this.d != 1) {
                    if (this.d == 2) {
                        a v1 = b$f.i(this.a);
                        Object v1 = v1.get();
                        UserRelationViewModel v1 = UserRelationViewModel_Factory.newInstance(((UserRelationRepository) v1));
                        UserRelationViewModel v0 = b$h.d(this.c, v1);
                        return v0;
                    }
                    AssertionError v0 = new AssertionError(this.d);
                    throw v0;
                }
                a v1 = b$f.d(this.a);
                Object v1 = v1.get();
                a v2 = b$f.f(this.a);
                Object v2 = v2.get();
                a v3 = b$f.g(this.a);
                Object v3 = v3.get();
                a v4 = b$f.e(this.a);
                Object v4 = v4.get();
                ShareViewModel v1 = ShareViewModel_Factory.newInstance(((MsgService) v1), ((ShareRepository) v2), ((UserInfoRepository) v3), ((RoomInfoRepository) v4));
                ShareViewModel v0 = b$h.c(this.c, v1);
                return v0;
            }
            a v1 = b$f.h(this.a);
            Object v1 = v1.get();
            MedalViewModel v1 = a.a(((b) v1));
            MedalViewModel v0 = b$h.b(this.c, v1);
            return v0;
        }

    }
}
