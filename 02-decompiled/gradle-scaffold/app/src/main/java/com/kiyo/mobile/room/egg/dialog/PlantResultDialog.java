package com.kiyo.mobile.room.egg.dialog;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.room.egg.adapter.PlantRewardRecordAdapter;
import com.tongdaxing.erban.databinding.DialogPlantResultListBinding;
import java.io.Serializable;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import m9.a;
import z6.a;
import z7.a;

// Source file: SourceFile
public final class PlantResultDialog extends com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment {
    public static final com.kiyo.mobile.room.egg.dialog.PlantResultDialog$a g;
    static final kotlin.reflect.j[] h;
    private final kotlin.f b;
    private final kotlin.f c;
    private z6.a d;
    private com.kiyo.mobile.room.egg.adapter.PlantRewardRecordAdapter e;
    private final com.hi.dhl.binding.databind.b f;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(PlantResultDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantResultListBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        PlantResultDialog.h = new j[][1];
        PlantResultDialog$a v0 = new PlantResultDialog$a(0);
        PlantResultDialog.g = v0;
    }

    public PlantResultDialog() {
        super();
        PlantResultDialog$type$2 v1 = new PlantResultDialog$type$2(this);
        f v1 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.b = v1;
        PlantResultDialog$result$2 v1 = new PlantResultDialog$result$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.c = v0;
        new b().<init>(DialogPlantResultListBinding.class, this, 0, 4, 0);
        this.f = new b();
    }

    public static void T3(com.kiyo.mobile.room.egg.dialog.PlantResultDialog p0, android.view.View p1) {
        PlantResultDialog.X3(p0, p1);
    }

    public static void U3(com.kiyo.mobile.room.egg.dialog.PlantResultDialog p0, android.view.View p1) {
        PlantResultDialog.W3(p0, p1);
    }

    private final com.tongdaxing.erban.databinding.DialogPlantResultListBinding V3() {
        ViewDataBinding v0 = this.f.f(this, PlantResultDialog.h[0]);
        return ((DialogPlantResultListBinding) v0);
    }

    private static final void W3(com.kiyo.mobile.room.egg.dialog.PlantResultDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void X3(com.kiyo.mobile.room.egg.dialog.PlantResultDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.d != 0) {
            p0.d.a();
        }
    }

    protected int Q3() {
        return R.layout.dialog_plant_result_list;
    }

    protected int R3() {
        return R.style.WindowBottomAnimationStyle;
    }

    protected int S3() {
        return 80;
    }

    public final void Y3(java.util.List p0) {
        if (this.e != 0) {
            this.e.setNewData(p0);
        }
    }

    public final com.kiyo.mobile.room.egg.dialog.PlantResultDialog Z3(z6.a p0) {
        t.f(p0, "listener");
        this.d = p0;
        return this;
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        this.onDismiss(p0);
        if (this.d != 0) {
            this.d.onDismiss();
        }
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            Bundle p0 = this.getArguments();
            if (p0 != 0) {
                Serializable p0 = p0.getSerializable("KEY_LIST");
            } else {
            }
            boolean v0 = a.b(((List) 0));
            if (v0 != 0) {
                DialogPlantResultListBinding v0 = this.V3();
                Context v4 = this.getContext();
                GridLayoutManager v3 = new GridLayoutManager(v4, 4);
                v0.rvReward.setLayoutManager(v3);
                DialogPlantResultListBinding v0 = this.V3();
                Context v3 = this.requireContext();
                int v3 = DisplayUtils.dip2px(v3, 1115160576);
                Context v3 = this.requireContext();
                int v3 = DisplayUtils.dip2px(v3, 1090519040);
                Context v3 = this.requireContext();
                int v6 = DisplayUtils.dip2px(v3, 1134264320);
                new a().<init>(((float) v3), ((float) v3), v6, 0, 0);
                v0.rvReward.addItemDecoration(new a());
                DialogPlantResultListBinding v0 = this.V3();
                v0.rvReward.setHasFixedSize(1);
                t.c(((List) 0));
                PlantRewardRecordAdapter v0 = new PlantRewardRecordAdapter(((List) 0));
                this.e = v0;
                DialogPlantResultListBinding p0 = this.V3();
                p0.rvReward.setAdapter(this.e);
            }
            Bundle p0 = this.getArguments();
            if (p0 != 0) {
                int p0 = p0.getInt("KEY_TYPE");
                Integer p1 = Integer.valueOf(p0);
            }
            if (p1 == 0) {
            } else {
                int v0 = p1.intValue();
                if (v0 == 1) {
                    DialogPlantResultListBinding p1 = this.V3();
                    p1.ivNutrition.setText(R.string.plant_1_times);
                } else {
                    if (p1.ivNutrition == 0) {
                    } else {
                        int v0 = p1.ivNutrition.intValue();
                        if (v0 == 2) {
                            DialogPlantResultListBinding p0 = this.V3();
                            p0.ivNutrition.setText(R.string.plant_10_times);
                        } else {
                            if (R.string.plant_10_times == 0) {
                            } else {
                                int v0 = R.string.plant_10_times.intValue();
                                if (v0 == 4) {
                                DialogPlantResultListBinding p0 = this.V3();
                                p0.ivNutrition.setText(R.string.plant_50_times);
                                } else {
                                if (R.string.plant_50_times == 0) {
                                } else {
                                int p1 = R.string.plant_50_times.intValue();
                                if (p1 != 5) { /* -> :cond_fe */ }
                                DialogPlantResultListBinding p0 = this.V3();
                                p0.ivNutrition.setText(R.string.plant_100_times);
                                }
                                }
                                DialogPlantResultListBinding p1 = this.V3();
                                p1.ivNutrition.setBackgroundResource(R.drawable.bg_plant_bean_nutrition_100_times);
                                DialogPlantResultListBinding p0 = this.V3();
                                b p1 = new b(this);
                                p0.ivConfirm.setOnClickListener(p1);
                                DialogPlantResultListBinding p0 = this.V3();
                                c p1 = new c(this);
                                p0.ivNutrition.setOnClickListener(p1);
                            }
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: PlantResultDialog$a ===
    // Source file: SourceFile
    public final class PlantResultDialog$a {
        private PlantResultDialog$a() {
            super();
        }

        public PlantResultDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.dialog.PlantResultDialog a(java.util.List p0, int p1) {
            PlantResultDialog v0 = new PlantResultDialog();
            Bundle v1 = new Bundle();
            v1.putSerializable("KEY_LIST", ((Serializable) p0));
            v1.putInt("KEY_TYPE", p1);
            v0.setArguments(v1);
            return v0;
        }

    }
}
