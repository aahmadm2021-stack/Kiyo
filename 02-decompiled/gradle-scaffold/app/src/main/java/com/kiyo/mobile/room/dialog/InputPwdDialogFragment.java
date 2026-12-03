package com.kiyo.mobile.room.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.z;
import com.blankj.utilcode.util.d0;
import com.kiyo.mobile.R;

// Source file: SourceFile
public class InputPwdDialogFragment extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener {
    private androidx.appcompat.widget.AppCompatTextView a;
    private androidx.appcompat.widget.AppCompatEditText b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private androidx.appcompat.widget.AppCompatTextView e;
    private String f;
    private String g;
    private String h;
    private com.kiyo.mobile.room.dialog.InputPwdDialogFragment$a i;

    public InputPwdDialogFragment() {
        super();
    }

    public static com.kiyo.mobile.room.dialog.InputPwdDialogFragment Q3(String p0, String p1, String p2) {
        InputPwdDialogFragment v0 = new InputPwdDialogFragment();
        Bundle v1 = new Bundle();
        v1.putString("title", p0);
        v1.putString("okLabel", p1);
        v1.putString("cancelLabel", p2);
        v0.setArguments(v1);
        return v0;
    }

    public void P3(android.view.View p0) {
        Application v0 = d0.a();
        Object v0 = v0.getSystemService("input_method");
        IBinder p0 = p0.getWindowToken();
        ((InputMethodManager) v0).hideSoftInputFromWindow(p0, 0);
    }

    public void R3() {
        this.c.setVisibility(8);
    }

    public void S3(com.kiyo.mobile.room.dialog.InputPwdDialogFragment$a p0) {
        this.i = p0;
    }

    public void dismiss() {
        try {
            this.dismiss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onClick(android.view.View p0) {
        int p0 = p0.getId();
        if (p0 != R.id.btn_cancel) {
            if (p0 != R.id.btn_confirm) {
            } else {
                if (this.i != 0) {
                    Editable v0 = this.b.getText();
                    if (v0 == 0) {
                    } else {
                        Editable v0 = this.b.getText();
                        String v0 = v0.toString();
                    }
                    this.i.a(v0);
                    this.P3(this.b);
                }
                this.dismiss();
                if (this.i != 0) {
                    this.i.b();
                    this.P3(this.b);
                }
                this.dismiss();
            }
        }
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            String v0 = p0.getString("title");
            this.f = v0;
            String v0 = p0.getString("okLabel");
            this.g = v0;
            String p0 = p0.getString("cancelLabel");
            this.h = p0;
        }
        this.setCancelable(0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        View p0 = p0.inflate(R.layout.layout_pic_login_dialog, p1);
        View p1 = p0.findViewById(R.id.pic_login_title);
        this.a = ((AppCompatTextView) p1);
        View p1 = p0.findViewById(R.id.pic_login_input);
        this.b = ((AppCompatEditText) p1);
        View p1 = p0.findViewById(R.id.pic_login_fail_msg);
        this.c = ((AppCompatTextView) p1);
        View p1 = p0.findViewById(R.id.btn_confirm);
        this.d = ((AppCompatTextView) p1);
        View p1 = p0.findViewById(R.id.btn_cancel);
        this.e = ((AppCompatTextView) p1);
        return p0;
    }

    public void onDestroyView() {
        this.i = 0;
        this.onDestroyView();
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        this.b.requestFocus();
        Dialog p0 = this.getDialog();
        Window p0 = p0.getWindow();
        if (p0 != 0) {
            p0.setSoftInputMode(16);
        }
        this.a.setText(this.f);
        this.e.setText(this.h);
        this.d.setText(this.g);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
    }

    public int show(androidx.fragment.app.z p0, String p1) {
        p0.w(4097);
        z p1 = p0.e(this, p1);
        p1.g(0);
        int p0 = p0.j();
        return p0;
    }

    // === Inner / Anonymous Class: InputPwdDialogFragment$a ===
    // Source file: SourceFile
    public abstract interface InputPwdDialogFragment$a {
        public abstract void a(String p0);

        public abstract void b();

    }
}
