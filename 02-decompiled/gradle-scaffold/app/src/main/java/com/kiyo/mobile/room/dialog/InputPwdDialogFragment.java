package com.kiyo.mobile.room.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.adapter.IRecyclerView;
import com.netease.nim.uikit.team.helper.AnnouncementHelper;

public class InputPwdDialogFragment extends DialogFragment implements View.OnClickListener {
    private AppCompatTextView a;
    private AppCompatEditText b;
    private AppCompatTextView c;
    private AppCompatTextView d;
    private AppCompatTextView e;
    private String f;
    private String g;
    private String h;
    private a i;

    public interface a {
        void a(String str);

        void b();
    }

    public static InputPwdDialogFragment E5(String str, String str2, String str3) {
        InputPwdDialogFragment inputPwdDialogFragment = new InputPwdDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString(AnnouncementHelper.JSON_KEY_TITLE, str);
        bundle.putString("okLabel", str2);
        bundle.putString("cancelLabel", str3);
        inputPwdDialogFragment.setArguments(bundle);
        return inputPwdDialogFragment;
    }

    public void D5(View view) {
        ((InputMethodManager) com.blankj.utilcode.util.h0.a().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public void F5() {
        this.c.setVisibility(8);
    }

    public void G5(a aVar) {
        this.i = aVar;
    }

    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_cancel) {
            a aVar = this.i;
            if (aVar != null) {
                aVar.b();
                D5(this.b);
            }
            dismiss();
            return;
        }
        if (id2 != R.id.btn_confirm) {
            return;
        }
        a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.a(this.b.getText() == null ? "" : this.b.getText().toString());
            D5(this.b);
        }
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = arguments.getString(AnnouncementHelper.JSON_KEY_TITLE);
            this.g = arguments.getString("okLabel");
            this.h = arguments.getString("cancelLabel");
        }
        setCancelable(false);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_pic_login_dialog, viewGroup);
        this.a = viewInflate.findViewById(R.id.pic_login_title);
        this.b = viewInflate.findViewById(R.id.pic_login_input);
        this.c = viewInflate.findViewById(R.id.pic_login_fail_msg);
        this.d = viewInflate.findViewById(R.id.btn_confirm);
        this.e = viewInflate.findViewById(R.id.btn_cancel);
        return viewInflate;
    }

    public void onDestroyView() {
        this.i = null;
        super.onDestroyView();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.b.requestFocus();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        this.a.setText(this.f);
        this.e.setText(this.h);
        this.d.setText(this.g);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
    }

    public int show(androidx.fragment.app.e0 e0Var, String str) {
        e0Var.w(IRecyclerView.HEADER_VIEW);
        e0Var.e(this, str).g((String) null);
        return e0Var.j();
    }
}