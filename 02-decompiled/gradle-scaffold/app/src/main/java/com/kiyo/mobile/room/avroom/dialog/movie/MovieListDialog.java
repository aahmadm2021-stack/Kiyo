package com.kiyo.mobile.room.avroom.dialog.movie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.movie.RoomMovieAdapter;
import com.kiyo.mobile.room.avroom.dialog.movie.MovieListDialog;
import com.kiyo.mobile.room.presenter.movie.MoviePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogRoomMovieListBinding;
import com.tongdaxing.erban.libcommon.ext.r;
import com.tongdaxing.xchat_core.bean.room.movie.RoomMovieInfo;
import com.tongdaxing.xchat_core.bean.room.movie.RoomMovieListInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import ih.g;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import vh.l;

@lf.b(MoviePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L115 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L324 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L339 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 */
public final class MovieListDialog extends BaseMvpListStatusDialogFragment<RoomMovieAdapter, com.kiyo.mobile.room.presenter.movie.a, MoviePresenter> implements com.kiyo.mobile.room.presenter.movie.a {
    private final com.hi.dhl.binding.databind.b n = new com.hi.dhl.binding.databind.b(LayoutDialogRoomMovieListBinding.class, this, (l) null, 4, (k) null);
    private int o;
    static final /* synthetic */ j[] q = {u.i(new PropertyReference1Impl(MovieListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomMovieListBinding;", 0))};
    public static final a p = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MovieListDialog a() {
            return new MovieListDialog();
        }

        private a() {
        }
    }

    public static final class b implements z7.k {
        b() {
        }

        @Override // z7.k
        public void a() {
            MoviePresenter mvpPresenter = MovieListDialog.this.getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.b(2, -1, null);
            }
        }
    }

    public static final class c implements z7.k {
        final /* synthetic */ int b;
        final /* synthetic */ RoomMovieInfo c;

        c(int i, RoomMovieInfo roomMovieInfo) {
            this.b = i;
            this.c = roomMovieInfo;
        }

        @Override // z7.k
        public void a() {
            MoviePresenter mvpPresenter = MovieListDialog.this.getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.b(1, this.b, String.valueOf(this.c.getId()));
            }
        }
    }

    private final void A6(RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() == 0) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                int event = roomEvent.getEvent();
                if (event == 11 || event == 12) {
                    B6();
                    return;
                }
                if (event == 147) {
                    onReloadData();
                    return;
                }
                switch (event) {
                    case 150:
                    case 152:
                        ((RoomMovieAdapter) this.i).notifyDataSetChanged();
                        break;
                    case 151:
                        onReloadData();
                        break;
                }
            }
        }
    }

    private final void B6() {
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            com.tongdaxing.erban.libcommon.ext.b.l(q6().btnUpload);
            com.tongdaxing.erban.libcommon.ext.b.l(q6().btnDelete);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(q6().btnUpload);
            com.tongdaxing.erban.libcommon.ext.b.h(q6().btnDelete);
        }
    }

    private final LayoutDialogRoomMovieListBinding q6() {
        return (LayoutDialogRoomMovieListBinding) this.n.g(this, q[0]);
    }

    public static final q s6(final MovieListDialog movieListDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.h
            public final Object invoke(Object obj) {
                return MovieListDialog.t6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    private final void showDialogFragment(DialogFragment dialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || dialogFragment == null) {
            return;
        }
        dialogFragment.show(getChildFragmentManager(), dialogFragment.getClass().getSimpleName());
    }

    public static final q t6(MovieListDialog movieListDialog, View view) {
        if (((RoomMovieAdapter) movieListDialog.i).getData().size() > 0) {
            MovieTipDialog movieTipDialogA = MovieTipDialog.h.a(movieListDialog.getString(R.string.room_mode_movie_list_clear_all_title), movieListDialog.getString(R.string.room_mode_movie_list_clear_all_hint), movieListDialog.getString(R.string.confirm));
            movieTipDialogA.R5(movieListDialog.new b());
            movieListDialog.showDialogFragment(movieTipDialogA);
        }
        return q.a;
    }

    public static final q u6(final MovieListDialog movieListDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.f
            public final Object invoke(Object obj) {
                return MovieListDialog.v6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q v6(MovieListDialog movieListDialog, View view) {
        if (((RoomMovieAdapter) movieListDialog.i).getData().size() >= movieListDialog.o) {
            movieListDialog.toast(R.string.room_mode_movie_upload_limit);
        } else {
            movieListDialog.showDialogFragment(MovieUploadDialog.h.a());
        }
        return q.a;
    }

    public static final q w6(final MovieListDialog movieListDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.g
            public final Object invoke(Object obj) {
                return MovieListDialog.x6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q x6(MovieListDialog movieListDialog, View view) {
        movieListDialog.dismiss();
        return q.a;
    }

    public static final q y6(MovieListDialog movieListDialog, RoomEvent roomEvent) {
        movieListDialog.A6(roomEvent);
        return q.a;
    }

    public static final void z6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        getMvpPresenter().d();
    }

    @Override // com.kiyo.mobile.room.presenter.movie.a
    public void L0(RoomMovieListInfo roomMovieListInfo) {
        List list;
        T5(roomMovieListInfo != null ? roomMovieListInfo.getList() : null, getString(R.string.room_mode_movie_list_empty), R.mipmap.ic_list_empty);
        int size = 0;
        this.o = roomMovieListInfo != null ? roomMovieListInfo.getUploadLimit() : 0;
        TextView textView = q6().tvNum;
        if (roomMovieListInfo != null && (list = roomMovieListInfo.getList()) != null) {
            size = list.size();
        }
        textView.setText(size + "/" + this.o);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.layout_dialog_room_movie_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean V5() {
        return false;
    }

    @Override // com.kiyo.mobile.room.presenter.movie.a
    public void X(int i) {
        onReloadData();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        ((RoomMovieAdapter) this.i).setOnItemChildClickListener(this);
        ((RoomMovieAdapter) this.i).setOnItemClickListener(this);
        com.tongdaxing.erban.libcommon.ext.b.k(q6().btnDelete, new l() { // from class: z7.a
            public final Object invoke(Object obj) {
                return MovieListDialog.s6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(q6().btnUpload, new l() { // from class: z7.b
            public final Object invoke(Object obj) {
                return MovieListDialog.u6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(q6().blankClose, new l() { // from class: z7.c
            public final Object invoke(Object obj) {
                return MovieListDialog.w6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    @Override // com.kiyo.mobile.room.presenter.movie.a
    public void b3() {
        onReloadData();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        kotlin.jvm.internal.r.h(view, "view");
        B6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().d();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().d();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.r.h(layoutInflater, "inflater");
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: z7.d
            public final Object invoke(Object obj) {
                return MovieListDialog.y6(this.a, (RoomEvent) obj);
            }
        };
        addDisposable(chatRoomEventObservable.t(new g() { // from class: z7.e
            public final void accept(Object obj) {
                MovieListDialog.z6(lVar, obj);
            }
        }));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        RoomMovieInfo roomMovieInfo;
        RoomMovieAdapter roomMovieAdapter = (RoomMovieAdapter) this.i;
        if (roomMovieAdapter == null || (data = roomMovieAdapter.getData()) == null || (roomMovieInfo = (RoomMovieInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn) {
            if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
                MovieTipDialog movieTipDialogA = MovieTipDialog.h.a(getString(R.string.room_mode_movie_list_delete_title), getString(R.string.room_mode_movie_list_delete_hint), getString(R.string.confirm));
                movieTipDialogA.R5(new c(i, roomMovieInfo));
                showDialogFragment(movieTipDialogA);
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomMovieInfo roomMovieInfo;
        RoomMovieAdapter roomMovieAdapter = (RoomMovieAdapter) this.i;
        if (roomMovieAdapter == null || (roomMovieInfo = (RoomMovieInfo) roomMovieAdapter.getItem(i)) == null || roomMovieInfo.getStatus() != 0) {
            return;
        }
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            RoomMovieInfo currentRoomMovieInfo = AvRoomDataManager.get().getCurrentRoomMovieInfo();
            if (currentRoomMovieInfo != null && currentRoomMovieInfo.getId() == roomMovieInfo.getId()) {
                toast(R.string.room_mode_movie_currently_playing);
                return;
            }
            MoviePresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.f(1, roomMovieInfo.getId());
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public RoomMovieAdapter X5() {
        return new RoomMovieAdapter();
    }
}