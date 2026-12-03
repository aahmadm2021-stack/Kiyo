package com.kiyo.mobile.room.dialog.pk;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import j9.c;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
public final class PkInviteRejectDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.pk.PkInviteRejectDialog$a e;
    private com.tongdaxing.xchat_core.bean.home.HomeRoom b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private com.juxiao.androidx.widget.DrawableTextView d;

    static {
        PkInviteRejectDialog$a v0 = new PkInviteRejectDialog$a(0);
        PkInviteRejectDialog.e = v0;
    }

    public PkInviteRejectDialog() {
        super();
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Serializable p0 = p0.getSerializable("INVITE_USER");
        } else {
        }
        if ((0 instanceof HomeRoom) != 0) {
        }
        this.b = ((HomeRoom) 0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.tv_content);
        } else {
        }
        this.c = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.tv_ok);
        }
        this.d = ((DrawableTextView) p0);
    }

    protected int U3() {
        return R.layout.dialog_layout_pk_invited_reject;
    }

    protected int V3() {
        return 17;
    }

    protected void W3() {
        if (this.d != 0) {
            PkInviteRejectDialog$b v1 = new PkInviteRejectDialog$b(this);
            this.d.setOnClickListener(v1);
        }
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    protected void initiate() {
        if (this.b != 0) {
            String v0 = this.b.getNick();
        } else {
        }
        if (0 == 0) {
            String v0 = this.getString(R.string.app_name);
            t.e(v0, "getString(...)");
        }
        if (this.c == 0) {
        } else {
            String v4 = this.getString(R.string.pk_invite_reject_tip);
            t.e(v4, "getString(...)");
            new Object[][1][0] = v0;
            Object[] v0 = Arrays.copyOf(new Object[][1], 1);
            String v0 = String.format(Locale.US, v4, v0);
            t.e(v0, "format(locale, format, *args)");
            Spanned v0 = Html.fromHtml(v0);
            this.c.setText(v0);
        }
    }

    // === Inner / Anonymous Class: PkInviteRejectDialog$a ===
    // Source file: SourceFile
    public final class PkInviteRejectDialog$a {
        private PkInviteRejectDialog$a() {
            super();
        }

        public PkInviteRejectDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkInviteRejectDialog a(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
            t.f(p0, "homeRoom");
            PkInviteRejectDialog v0 = new PkInviteRejectDialog();
            Bundle v1 = new Bundle();
            v1.putSerializable("INVITE_USER", p0);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkInviteRejectDialog$b ===
    // Source file: SourceFile
    public final class PkInviteRejectDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkInviteRejectDialog a;

        PkInviteRejectDialog$b(com.kiyo.mobile.room.dialog.pk.PkInviteRejectDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            this.a.dismiss();
        }

    }
}
