package com.kiyo.mobile.room.avroom.dialog.movie;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatEditText;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.e0;
import com.blankj.utilcode.util.f;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.movie.MovieUploadDialog;
import com.kiyo.mobile.room.presenter.movie.MoviePresenter;
import com.kiyo.mobile.room.presenter.movie.YoutubeDataRequestKt;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogRoomMovieUploadBinding;
import com.tongdaxing.erban.libcommon.ext.r;
import com.tongdaxing.xchat_core.bean.room.movie.YoutubeVideoResponseInfo;
import com.tongdaxing.xchat_core.bean.room.movie.YoutubeVideoResponseInfoItem;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import ih.g;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import kotlin.text.Regex;
import lf.b;
import vh.l;

@b(MoviePresenter.class)
public final class MovieUploadDialog extends BaseMvpStatusDialogFragment<com.kiyo.mobile.room.presenter.movie.a, MoviePresenter> implements com.kiyo.mobile.room.presenter.movie.a {
    private final com.hi.dhl.binding.databind.b g = new com.hi.dhl.binding.databind.b(LayoutDialogRoomMovieUploadBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] i = {u.i(new PropertyReference1Impl(MovieUploadDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomMovieUploadBinding;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MovieUploadDialog a() {
            return new MovieUploadDialog();
        }

        private a() {
        }
    }

    private final String d6(String str) {
        Iterator it = kotlin.collections.u.q(new Regex[]{new Regex("youtu.be/([\\w-]{11})"), new Regex("youtube.com/shorts/([\\w-]{11})"), new Regex("[?&]v=([\\w-]{11})")}).iterator();
        while (it.hasNext()) {
            kotlin.text.l lVarFind$default = Regex.find$default((Regex) it.next(), str, 0, 2, (Object) null);
            if (lVarFind$default != null) {
                return (String) lVarFind$default.a().get(1);
            }
        }
        return null;
    }

    private final LayoutDialogRoomMovieUploadBinding e6() {
        return (LayoutDialogRoomMovieUploadBinding) this.g.g(this, i[0]);
    }

    public static final q f6(final MovieUploadDialog movieUploadDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.v
            public final Object invoke(Object obj) {
                return MovieUploadDialog.g6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q g6(MovieUploadDialog movieUploadDialog, View view) {
        movieUploadDialog.e6().edtContent.setText(f.b());
        Editable text = movieUploadDialog.e6().edtContent.getText();
        if ((text != null ? text.length() : 0) > 0) {
            AppCompatEditText appCompatEditText = movieUploadDialog.e6().edtContent;
            Editable text2 = movieUploadDialog.e6().edtContent.getText();
            appCompatEditText.setSelection(text2 != null ? text2.length() : 0);
        }
        return q.a;
    }

    public static final q h6(final MovieUploadDialog movieUploadDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.w
            public final Object invoke(Object obj) {
                return MovieUploadDialog.i6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q i6(MovieUploadDialog movieUploadDialog, View view) {
        movieUploadDialog.p6();
        return q.a;
    }

    public static final q j6(final MovieUploadDialog movieUploadDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.t
            public final Object invoke(Object obj) {
                return MovieUploadDialog.k6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q k6(MovieUploadDialog movieUploadDialog, View view) {
        movieUploadDialog.dismiss();
        return q.a;
    }

    public static final q l6(final MovieUploadDialog movieUploadDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: z7.u
            public final Object invoke(Object obj) {
                return MovieUploadDialog.m6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q m6(MovieUploadDialog movieUploadDialog, View view) {
        movieUploadDialog.dismiss();
        return q.a;
    }

    public static final q n6(MovieUploadDialog movieUploadDialog, RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() != 12) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                movieUploadDialog.dismiss();
            }
        }
        return q.a;
    }

    public static final void o6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final q q6(final MovieUploadDialog movieUploadDialog, String str, String str2, YoutubeVideoResponseInfo youtubeVideoResponseInfo) {
        List items;
        YoutubeVideoResponseInfoItem youtubeVideoResponseInfoItem = (youtubeVideoResponseInfo == null || (items = youtubeVideoResponseInfo.getItems()) == null) ? null : (YoutubeVideoResponseInfoItem) kotlin.collections.u.d0(items, 0);
        if (youtubeVideoResponseInfoItem == null) {
            ThreadUtils.f(new Runnable() { // from class: z7.n
                public final void run() {
                    MovieUploadDialog.r6(this.a);
                }
            });
        } else {
            MoviePresenter mvpPresenter = movieUploadDialog.getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.g(youtubeVideoResponseInfoItem, str, str2);
            }
        }
        return q.a;
    }

    public static final void r6(MovieUploadDialog movieUploadDialog) {
        movieUploadDialog.hideStatus();
        movieUploadDialog.toast(R.string.data_error);
        movieUploadDialog.e6().btnUpload.setEnabled(true);
        movieUploadDialog.e6().blankClose.setEnabled(true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        e6().tvTip.setText(e0.b(R.string.room_mode_movie_upload_tip_1) + "\n" + e0.b(R.string.room_mode_movie_upload_tip_2) + "\n" + e0.b(R.string.room_mode_movie_upload_tip_3) + "\n" + e0.b(R.string.room_mode_movie_upload_tip_4) + "\n" + e0.b(R.string.room_mode_movie_upload_tip_5));
        com.tongdaxing.erban.libcommon.ext.b.k(e6().btnCopy, new l() { // from class: z7.p
            public final Object invoke(Object obj) {
                return MovieUploadDialog.f6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(e6().btnUpload, new l() { // from class: z7.q
            public final Object invoke(Object obj) {
                return MovieUploadDialog.h6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(e6().btnCancel, new l() { // from class: z7.r
            public final Object invoke(Object obj) {
                return MovieUploadDialog.j6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(e6().blankClose, new l() { // from class: z7.s
            public final Object invoke(Object obj) {
                return MovieUploadDialog.l6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    @Override // com.kiyo.mobile.room.presenter.movie.a
    public void J() {
        dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.layout_dialog_room_movie_upload;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        super.Q5(window);
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // com.kiyo.mobile.room.presenter.movie.a
    public void Y3() {
        e6().btnUpload.setEnabled(true);
        e6().blankClose.setEnabled(true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.r.h(layoutInflater, "inflater");
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: z7.l
            public final Object invoke(Object obj) {
                return MovieUploadDialog.n6(this.a, (RoomEvent) obj);
            }
        };
        addDisposable(chatRoomEventObservable.t(new g() { // from class: z7.o
            public final void accept(Object obj) {
                MovieUploadDialog.o6(lVar, obj);
            }
        }));
        Dialog dialog = getDialog();
        kotlin.jvm.internal.r.e(dialog);
        Window window = dialog.getWindow();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int iL5 = L5();
        kotlin.jvm.internal.r.e(window);
        View viewInflate = layoutInflaterFrom.inflate(iL5, window.findViewById(android.R.id.content), false);
        H5(window);
        setCancelable(O5());
        return viewInflate;
    }

    public final void p6() {
        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_movie_upload");
        e6().btnUpload.setEnabled(false);
        e6().blankClose.setEnabled(false);
        final String strValueOf = String.valueOf(e6().edtContent.getText());
        if (strValueOf.length() == 0) {
            toast(R.string.room_mode_movie_upload_link_empty);
            e6().btnUpload.setEnabled(true);
            e6().blankClose.setEnabled(true);
            return;
        }
        final String strD6 = d6(strValueOf);
        if (strD6 != null && strD6.length() != 0) {
            showLoading();
            YoutubeDataRequestKt.c(this, strD6, new l() { // from class: z7.m
                public final Object invoke(Object obj) {
                    return MovieUploadDialog.q6(this.a, strD6, strValueOf, (YoutubeVideoResponseInfo) obj);
                }
            });
        } else {
            toast(R.string.room_mode_movie_upload_link_error);
            e6().btnUpload.setEnabled(true);
            e6().blankClose.setEnabled(true);
        }
    }
}