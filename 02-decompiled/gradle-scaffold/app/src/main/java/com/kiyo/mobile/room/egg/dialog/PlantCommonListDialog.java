package com.kiyo.mobile.room.egg.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.e0;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog;
import com.kiyo.mobile.room.egg.fragment.MyPlantRewordFragment;
import com.kiyo.mobile.room.egg.fragment.PlantRankListFragment;
import com.kiyo.mobile.room.egg.fragment.PlantRewardListFragment;
import com.kiyo.mobile.room.egg.fragment.PlantRuleListFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogPlantCommonListBinding;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;

public final class PlantCommonListDialog extends BaseDialogFragment {
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: q9.a
        public final Object invoke() {
            return Integer.valueOf(PlantCommonListDialog.P5(this.a));
        }
    });
    private final b c = new b(DialogPlantCommonListBinding.class, this, (l) null, 4, (k) null);
    private BaseMvpFragment d;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(PlantCommonListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantCommonListBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PlantCommonListDialog a(int i) {
            PlantCommonListDialog plantCommonListDialog = new PlantCommonListDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_TYPE", i);
            plantCommonListDialog.setArguments(bundle);
            return plantCommonListDialog;
        }

        private a() {
        }
    }

    private final int L5() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final DialogPlantCommonListBinding M5() {
        return (DialogPlantCommonListBinding) this.c.g(this, f[0]);
    }

    public static final void N5(PlantCommonListDialog plantCommonListDialog, View view) {
        plantCommonListDialog.dismiss();
    }

    public static final void O5(PlantCommonListDialog plantCommonListDialog, View view) {
        plantCommonListDialog.dismiss();
    }

    public static final int P5(PlantCommonListDialog plantCommonListDialog) {
        Bundle arguments = plantCommonListDialog.getArguments();
        if (arguments != null) {
            return arguments.getInt("KEY_TYPE", 0);
        }
        return 0;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseDialogFragment
    protected int E5() {
        return R.layout.dialog_plant_common_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseDialogFragment
    protected int F5() {
        return 80;
    }

    public void onDestroyView() {
        if (this.d != null) {
            e0 e0VarO = getChildFragmentManager().o();
            BaseMvpFragment baseMvpFragment = this.d;
            r.e(baseMvpFragment);
            e0VarO.r(baseMvpFragment).j();
            this.d = null;
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        int iL5 = L5();
        if (iL5 == 0) {
            M5().ivTitle.setText(R.string.plant_reword);
            this.d = PlantRewardListFragment.g.a();
        } else if (iL5 == 1) {
            M5().ivTitle.setText(R.string.plant_rank);
            this.d = PlantRankListFragment.e.a();
        } else if (iL5 == 2) {
            M5().ivTitle.setText(R.string.plant_record);
            this.d = MyPlantRewordFragment.g.a();
        } else if (iL5 == 3) {
            M5().ivTitle.setText(R.string.plant_rule);
            this.d = PlantRuleListFragment.g.a();
        }
        BaseMvpFragment baseMvpFragment = this.d;
        if (baseMvpFragment != null) {
            getChildFragmentManager().o().s(M5().flContainer.getId(), baseMvpFragment).j();
        }
        M5().ivClose.setOnClickListener(new View.OnClickListener() { // from class: q9.b
            public final void onClick(View view2) {
                PlantCommonListDialog.N5(this.a, view2);
            }
        });
        M5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: q9.c
            public final void onClick(View view2) {
                PlantCommonListDialog.O5(this.a, view2);
            }
        });
    }
}