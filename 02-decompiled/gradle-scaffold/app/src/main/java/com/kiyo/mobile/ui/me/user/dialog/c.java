package com.kiyo.mobile.ui.me.user.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.k;
import com.kiyo.mobile.R;

// Source file: SourceFile
public class c extends androidx.appcompat.app.k implements android.view.View$OnClickListener {
    private android.content.Context a;
    private com.kiyo.mobile.ui.me.user.dialog.c$a b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.EditText e;
    private String f;
    private String g;

    public c(android.content.Context p0, String p1, String p2, com.kiyo.mobile.ui.me.user.dialog.c$a p3) {
        super(p0, R.style.mateDialogStyle);
        this.f = p1;
        this.g = p2;
        this.b = p3;
        this.c(p0);
    }

    private void c(android.content.Context p0) {
        this.a = p0;
        this.setContentView(R.layout.dialog_input);
        Window p0 = this.getWindow();
        p0.setLayout(-1, -1);
        this.setCancelable(1);
        this.setCanceledOnTouchOutside(1);
        View p0 = this.findViewById(R.id.tv_title);
        this.c = ((TextView) p0);
        View v0 = this.findViewById(R.id.tv_ok);
        this.d = ((TextView) v0);
        View v0 = this.findViewById(R.id.et_content);
        this.e = ((EditText) v0);
        View v0 = this.findViewById(R.id.root_layout);
        v0.setOnClickListener(this);
        View p0 = this.findViewById(R.id.tv_ok);
        p0.setOnClickListener(this);
        View p0 = this.findViewById(R.id.ll_content);
        p0.setOnClickListener(this);
        this.c.setText(this.f);
        this.d.setText(this.g);
    }

    private boolean d() {
        Rect v0 = new Rect();
        Window v1 = this.getWindow();
        View v1 = v1.getDecorView();
        v1.getWindowVisibleDisplayFrame(v0);
        Window v1 = this.getWindow();
        View v1 = v1.getDecorView();
        View v1 = v1.getRootView();
        int v1 = v1.getHeight();
        if ((v1 - v0.bottom) > 0) {
        } else {
        }
        return 0;
    }

    public void b() {
        if (this.e != 0) {
            this.e.setText("");
        }
    }

    public void onClick(android.view.View p0) {
        int p0 = p0.getId();
        if (p0 != R.id.ll_content) {
            if (p0 != R.id.root_layout) {
                if (p0 != R.id.tv_ok) {
                } else {
                    if (this.b != 0) {
                        Editable v0 = this.e.getText();
                        String v0 = v0.toString();
                        this.b.a(v0);
                        Object p0 = this.a.getSystemService("input_method");
                        boolean v0 = this.d();
                        if (v0 != 0) {
                            this.d.requestFocus();
                            Window v0 = this.getWindow();
                            View v0 = v0.peekDecorView();
                            if (v0 != 0) {
                                IBinder v0 = v0.getWindowToken();
                                ((InputMethodManager) p0).hideSoftInputFromWindow(v0, 0);
                                this.dismiss();
                                Object p0 = this.a.getSystemService("input_method");
                                boolean v0 = this.d();
                                if (v0 != 0) {
                                this.d.requestFocus();
                                Window v0 = this.getWindow();
                                View v0 = v0.peekDecorView();
                                if (v0 != 0) {
                                IBinder v0 = v0.getWindowToken();
                                ((InputMethodManager) p0).hideSoftInputFromWindow(v0, 0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void show() {
        try {
            this.show();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    public abstract interface c$a {
        public abstract void a(String p0);

    }
}
