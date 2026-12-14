package com.kiyo.mobile;

import androidx.lifecycle.v0;
import com.kiyo.mobile.ui.me.model.UserMvpModel;
import com.kiyo.mobile.ui.me.viewmodels.MedalViewModel;
import com.netease.nimlib.sdk.msg.MsgService;
import com.tongdaxing.xchat_core.mvi.repository.RoomInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.ShareRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserRelationRepository;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_Factory;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_MembersInjector;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_Factory;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_MembersInjector;
import com.tongdaxing.xchat_core.state.UiState;
import dagger.internal.d;
import dagger.internal.e;
import dagger.internal.f;
import java.util.Collections;
import java.util.Map;
import wg.c;

public final class a$g implements c {
    private final a.f a;
    private final a.d b;
    private v0 c;
    private tg.c d;

    public j build() {
        e.a(this.c, v0.class);
        e.a(this.d, tg.c.class);
        final a.f fVar = this.a;
        final a.d dVar = this.b;
        final v0 v0Var = this.c;
        final tg.c cVar = this.d;
        return new j(fVar, dVar, v0Var, cVar) { // from class: com.kiyo.mobile.a$h
            private final com.kiyo.mobile.a.f a;
            private final com.kiyo.mobile.a.d b;
            private final a$h c = this;
            f d;
            f e;
            f f;

            private static final class a implements f {
                private final com.kiyo.mobile.a.f a;
                private final com.kiyo.mobile.a.d b;
                private final a$h c;
                private final int d;

                a(com.kiyo.mobile.a.f fVar, com.kiyo.mobile.a.d dVar, a$h a_h, int i) {
                    this.a = fVar;
                    this.b = dVar;
                    this.c = a_h;
                    this.d = i;
                }

                public Object get() throws AssertionError {
                    int i = this.d;
                    if (i == 0) {
                        return g(sb.a.a((UserMvpModel) this.a.b.get()));
                    }
                    if (i == 1) {
                        return h(ShareViewModel_Factory.newInstance((MsgService) this.a.c.get(), (ShareRepository) this.a.e.get(), (UserInfoRepository) this.a.f.get(), (RoomInfoRepository) this.a.g.get()));
                    }
                    if (i == 2) {
                        return i(UserRelationViewModel_Factory.newInstance((UserRelationRepository) this.a.h.get()));
                    }
                    throw new AssertionError(this.d);
                }
            }

            {
                this.a = fVar;
                this.b = dVar;
                f(v0Var, cVar);
            }

            private void f(v0 v0Var2, tg.c cVar2) {
                this.d = new a(this.a, this.b, this.c, 0);
                this.e = new a(this.a, this.b, this.c, 1);
                this.f = new a(this.a, this.b, this.c, 2);
            }

            public MedalViewModel g(MedalViewModel medalViewModel) {
                sb.e.a(medalViewModel, new UiState());
                return medalViewModel;
            }

            public ShareViewModel h(ShareViewModel shareViewModel) {
                ShareViewModel_MembersInjector.injectUiState(shareViewModel, new UiState());
                return shareViewModel;
            }

            public UserRelationViewModel i(UserRelationViewModel userRelationViewModel) {
                UserRelationViewModel_MembersInjector.injectUiState(userRelationViewModel, new UiState());
                return userRelationViewModel;
            }

            public Map a() {
                return dagger.internal.c.a(d.b(3).c(sb.c.a, this.d).c(ShareViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.e).c(UserRelationViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.f).a());
            }

            public Map b() {
                return Collections.EMPTY_MAP;
            }
        };
    }

    public a$g a(v0 v0Var) {
        this.c = (v0) e.b(v0Var);
        return this;
    }

    public a$g b(tg.c cVar) {
        this.d = (tg.c) e.b(cVar);
        return this;
    }

    private a$g(a.f fVar, a.d dVar) {
        this.a = fVar;
        this.b = dVar;
    }
}