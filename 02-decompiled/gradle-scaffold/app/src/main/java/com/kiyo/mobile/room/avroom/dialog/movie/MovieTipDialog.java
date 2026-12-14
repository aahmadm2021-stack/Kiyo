package com.kiyo.mobile.room.avroom.dialog.movie;

import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.movie.MovieTipDialog;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.helper.AnnouncementHelper;
import com.tongdaxing.erban.databinding.DialogLayoutRoomMovieTipBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import z7.k;

public final class MovieTipDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private k c;
    private String d;
    private String e;
    private String f;
    private Spanned g;
    static final /* synthetic */ j[] i = {u.i(new PropertyReference1Impl(MovieTipDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomMovieTipBinding;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final MovieTipDialog a(String str, String str2, String str3) {
            MovieTipDialog movieTipDialog = new MovieTipDialog();
            Bundle bundle = new Bundle();
            bundle.putString(AnnouncementHelper.JSON_KEY_TITLE, str);
            bundle.putString("content", str2);
            bundle.putString("ok", str3);
            movieTipDialog.setArguments(bundle);
            return movieTipDialog;
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogLayoutRoomMovieTipBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutRoomMovieTipBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutRoomMovieTipBinding");
        }
    }

    private final DialogLayoutRoomMovieTipBinding S5() {
        return (DialogLayoutRoomMovieTipBinding) this.b.c(this, i[0]);
    }

    public static final void T5(MovieTipDialog movieTipDialog, View view) {
        movieTipDialog.dismiss();
    }

    public static final void U5(MovieTipDialog movieTipDialog, View view) {
        k kVar = movieTipDialog.c;
        if (kVar != null) {
            kVar.a();
        }
        movieTipDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.d = bundle.getString(AnnouncementHelper.JSON_KEY_TITLE);
            this.e = bundle.getString("content");
            this.f = bundle.getString("ok", getString(R.string.confirm));
        }
    }

    protected int J5() {
        return R.layout.dialog_layout_room_movie_tip;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        S5().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: z7.i
            public final void onClick(View view) {
                MovieTipDialog.T5(this.a, view);
            }
        });
        S5().btnOk.setOnClickListener(new View.OnClickListener() { // from class: z7.j
            public final void onClick(View view) {
                MovieTipDialog.U5(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void R5(k kVar) {
        r.h(kVar, "delegate");
        this.c = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    protected void initiate() {
        CharSequence charSequence = this.d;
        if (charSequence == null) {
            com.tongdaxing.erban.libcommon.ext.b.h(S5().tvTitle);
        } else {
            if (charSequence.length() <= 0) {
                charSequence = null;
            }
            if (charSequence != null) {
                com.tongdaxing.erban.libcommon.ext.b.l(S5().tvTitle);
                S5().tvTitle.setText(charSequence);
            } else {
                com.tongdaxing.erban.libcommon.ext.b.h(S5().tvTitle);
            }
        }
        AppCompatTextView appCompatTextView = S5().message;
        String str = this.g;
        if (str == null) {
            str = this.e;
        }
        appCompatTextView.setText(str);
        S5().btnOk.setText(this.f);
    }
}