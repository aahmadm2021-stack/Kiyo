package com.kiyo.mobile.room.egg.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.room.egg.adapter.PlantRewardRecordAdapter;
import com.kiyo.mobile.room.egg.dialog.PlantResultDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogPlantResultListBinding;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;

public final class PlantResultDialog extends BaseDialogFragment {
    private final f b;
    private final f c;
    private s9.a d;
    private PlantRewardRecordAdapter e;
    private final b f;
    static final /* synthetic */ j[] h = {u.i(new PropertyReference1Impl(PlantResultDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantResultListBinding;", 0))};
    public static final a g = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PlantResultDialog a(List list, int i) {
            PlantResultDialog plantResultDialog = new PlantResultDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_LIST", (Serializable) list);
            bundle.putInt("KEY_TYPE", i);
            plantResultDialog.setArguments(bundle);
            return plantResultDialog;
        }

        private a() {
        }
    }

    public PlantResultDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = g.a(lazyThreadSafetyMode, new vh.a() { // from class: q9.d
            public final Object invoke() {
                return Integer.valueOf(PlantResultDialog.U5(this.a));
            }
        });
        this.c = g.a(lazyThreadSafetyMode, new vh.a() { // from class: q9.e
            public final Object invoke() {
                return PlantResultDialog.R5(this.a);
            }
        });
        this.f = new b(DialogPlantResultListBinding.class, this, (l) null, 4, (k) null);
    }

    private final DialogPlantResultListBinding N5() {
        return (DialogPlantResultListBinding) this.f.g(this, h[0]);
    }

    public static final void O5(PlantResultDialog plantResultDialog, View view) {
        plantResultDialog.dismiss();
    }

    public static final void P5(PlantResultDialog plantResultDialog, View view) {
        s9.a aVar = plantResultDialog.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static final void Q5(PlantResultDialog plantResultDialog, View view) {
        plantResultDialog.dismiss();
    }

    public static final ArrayList R5(PlantResultDialog plantResultDialog) {
        Bundle arguments = plantResultDialog.getArguments();
        if (arguments != null) {
            return arguments.getParcelableArrayList("KEY_LIST");
        }
        return null;
    }

    public static final int U5(PlantResultDialog plantResultDialog) {
        Bundle arguments = plantResultDialog.getArguments();
        if (arguments != null) {
            return arguments.getInt("KEY_TYPE", 1);
        }
        return 1;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseDialogFragment
    protected int E5() {
        return R.layout.dialog_plant_result_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseDialogFragment
    protected int F5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseDialogFragment
    protected boolean G5() {
        return true;
    }

    public final void S5(List list) {
        PlantRewardRecordAdapter plantRewardRecordAdapter = this.e;
        if (plantRewardRecordAdapter != null) {
            plantRewardRecordAdapter.setNewData(list);
        }
    }

    public final PlantResultDialog T5(s9.a aVar) {
        r.h(aVar, "listener");
        this.d = aVar;
        return this;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        s9.a aVar = this.d;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            List list = (List) (arguments != null ? arguments.getSerializable("KEY_LIST") : null);
            if (tf.a.b(list)) {
                N5().rvReward.setLayoutManager(new GridLayoutManager(getContext(), 4));
                N5().rvReward.addItemDecoration(new nc.a(com.juxiao.androidx.widget.f.a(requireContext(), 62.0f), com.juxiao.androidx.widget.f.a(requireContext(), 8.0f), com.juxiao.androidx.widget.f.a(requireContext(), 311.0f), false, false));
                N5().rvReward.setHasFixedSize(true);
                r.e(list);
                this.e = new PlantRewardRecordAdapter(list);
                N5().rvReward.setAdapter(this.e);
            }
            Bundle arguments2 = getArguments();
            Integer numValueOf = arguments2 != null ? Integer.valueOf(arguments2.getInt("KEY_TYPE")) : null;
            int i = R.drawable.bg_plant_bean_nutrition_once;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                N5().ivNutrition.setText(R.string.plant_1_times);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                N5().ivNutrition.setText(R.string.plant_10_times);
                i = R.drawable.bg_plant_bean_nutrition_10_times;
            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                N5().ivNutrition.setText(R.string.plant_50_times);
                i = R.drawable.bg_plant_bean_nutrition_50_times;
            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                N5().ivNutrition.setText(R.string.plant_100_times);
                i = R.drawable.bg_plant_bean_nutrition_100_times;
            }
            N5().ivNutrition.setBackgroundResource(i);
        }
        N5().ivConfirm.setOnClickListener(new View.OnClickListener() { // from class: q9.f
            public final void onClick(View view2) {
                PlantResultDialog.O5(this.a, view2);
            }
        });
        N5().ivNutrition.setOnClickListener(new View.OnClickListener() { // from class: q9.g
            public final void onClick(View view2) {
                PlantResultDialog.P5(this.a, view2);
            }
        });
        N5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: q9.h
            public final void onClick(View view2) {
                PlantResultDialog.Q5(this.a, view2);
            }
        });
    }
}