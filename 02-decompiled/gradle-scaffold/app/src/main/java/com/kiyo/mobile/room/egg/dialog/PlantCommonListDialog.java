package com.kiyo.mobile.room.egg.dialog;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.room.egg.fragment.MyPlantRewordFragment;
import com.kiyo.mobile.room.egg.fragment.PlantRankListFragment;
import com.kiyo.mobile.room.egg.fragment.PlantRewardListFragment;
import com.kiyo.mobile.room.egg.fragment.PlantRuleListFragment;
import com.tongdaxing.erban.databinding.DialogPlantCommonListBinding;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class PlantCommonListDialog extends com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment {
    public static final com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog$a e;
    static final kotlin.reflect.j[] f;
    private final kotlin.f b;
    private final com.hi.dhl.binding.databind.b c;
    private com.kiyo.mobile.base.fragment.BaseMvpFragment d;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(PlantCommonListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantCommonListBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        PlantCommonListDialog.f = new j[][1];
        PlantCommonListDialog$a v0 = new PlantCommonListDialog$a(0);
        PlantCommonListDialog.e = v0;
    }

    public PlantCommonListDialog() {
        super();
        PlantCommonListDialog$type$2 v0 = new PlantCommonListDialog$type$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.b = v0;
        new b().<init>(DialogPlantCommonListBinding.class, this, 0, 4, 0);
        this.c = new b();
    }

    public static void T3(com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog p0, android.view.View p1) {
        PlantCommonListDialog.W3(p0, p1);
    }

    private final int U3() {
        Object v0 = this.b.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final com.tongdaxing.erban.databinding.DialogPlantCommonListBinding V3() {
        ViewDataBinding v0 = this.c.f(this, PlantCommonListDialog.f[0]);
        return ((DialogPlantCommonListBinding) v0);
    }

    private static final void W3(com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    protected int Q3() {
        return R.layout.dialog_plant_common_list;
    }

    protected int R3() {
        return R.style.WindowBottomAnimationStyle;
    }

    protected int S3() {
        return 80;
    }

    public void onDestroyView() {
        if (this.d != 0) {
            FragmentManager v0 = this.getChildFragmentManager();
            z v0 = v0.q();
            t.c(this.d);
            z v0 = v0.r(this.d);
            v0.j();
            this.d = 0;
        }
        this.onDestroyView();
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        int p0 = this.U3();
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                    } else {
                        DialogPlantCommonListBinding p0 = this.V3();
                        p0.ivTitle.setText(R.string.plant_rule);
                        PlantRuleListFragment p0 = PlantRuleListFragment.g.a();
                        this.d = p0;
                        DialogPlantCommonListBinding p0 = this.V3();
                        p0.ivTitle.setText(R.string.plant_record);
                        MyPlantRewordFragment p0 = MyPlantRewordFragment.g.a();
                        this.d = p0;
                        DialogPlantCommonListBinding p0 = this.V3();
                        p0.ivTitle.setText(R.string.plant_rank);
                        PlantRankListFragment p0 = PlantRankListFragment.e.a();
                        this.d = p0;
                        DialogPlantCommonListBinding p0 = this.V3();
                        p0.ivTitle.setText(R.string.plant_reword);
                        PlantRewardListFragment p0 = PlantRewardListFragment.g.a();
                        this.d = p0;
                    }
                    if (this.d != 0) {
                        FragmentManager p1 = this.getChildFragmentManager();
                        z p1 = p1.q();
                        DialogPlantCommonListBinding v0 = this.V3();
                        int v0 = v0.flContainer.getId();
                        z p0 = p1.s(v0, this.d);
                        p0.j();
                    }
                    DialogPlantCommonListBinding p0 = this.V3();
                    a p1 = new a(this);
                    p0.ivClose.setOnClickListener(p1);
                }
            }
        }
    }

    // === Inner / Anonymous Class: PlantCommonListDialog$a ===
    // Source file: SourceFile
    public final class PlantCommonListDialog$a {
        private PlantCommonListDialog$a() {
            super();
        }

        public PlantCommonListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog a(int p0) {
            PlantCommonListDialog v0 = new PlantCommonListDialog();
            Bundle v1 = new Bundle();
            v1.putInt("KEY_TYPE", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
