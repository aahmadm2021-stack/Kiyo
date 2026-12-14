package com.kiyo.mobile.ui.example.lazyFragment;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tongdaxing.erban.databinding.ActivityDebugLazyFragmentBinding;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import v6.b;

public final class DebugLazyFragmentActivity extends Hilt_DebugLazyFragmentActivity<ActivityDebugLazyFragmentBinding> {
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, DebugLazyFragmentActivity.class));
        }

        private a() {
        }
    }

    public static final void l1(DebugLazyFragmentActivity debugLazyFragmentActivity, View view) {
        debugLazyFragmentActivity.finish();
    }

    public Class getBindingClass() {
        return ActivityDebugLazyFragmentBinding.class;
    }

    public void initiate() {
        getMBinding().toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.lazyFragment.a
            public final void onClick(View view) {
                DebugLazyFragmentActivity.l1(this.a, view);
            }
        });
        ArrayList arrayList = new ArrayList(6);
        RankFirstVisibilityFragment.a aVar = RankFirstVisibilityFragment.e;
        RankFirstVisibilityFragment rankFirstVisibilityFragmentA = aVar.a();
        c.a aVar2 = c.c;
        rankFirstVisibilityFragmentA.M5(aVar2.a("DebugLazyFragmentActivity", "1"));
        arrayList.add(rankFirstVisibilityFragmentA);
        RankFirstVisibilityFragment rankFirstVisibilityFragmentA2 = aVar.a();
        rankFirstVisibilityFragmentA2.M5(aVar2.a("DebugLazyFragmentActivity", "2"));
        arrayList.add(rankFirstVisibilityFragmentA2);
        RankFirstVisibilityFragment rankFirstVisibilityFragmentA3 = aVar.a();
        rankFirstVisibilityFragmentA3.M5(aVar2.a("DebugLazyFragmentActivity", "3"));
        arrayList.add(rankFirstVisibilityFragmentA3);
        RankFirstVisibilityFragment rankFirstVisibilityFragmentA4 = aVar.a();
        rankFirstVisibilityFragmentA4.M5(aVar2.a("DebugLazyFragmentActivity", "4"));
        arrayList.add(rankFirstVisibilityFragmentA4);
        RankFirstVisibilityFragment rankFirstVisibilityFragmentA5 = aVar.a();
        rankFirstVisibilityFragmentA5.M5(aVar2.a("DebugLazyFragmentActivity", "5"));
        arrayList.add(rankFirstVisibilityFragmentA5);
        RankFirstVisibilityFragment rankFirstVisibilityFragmentA6 = aVar.a();
        rankFirstVisibilityFragmentA6.M5(aVar2.a("DebugLazyFragmentActivity", "6"));
        arrayList.add(rankFirstVisibilityFragmentA6);
        getMBinding().viewPager.setAdapter(new b(getSupportFragmentManager(), arrayList));
        getMBinding().viewPager.setOffscreenPageLimit(arrayList.size());
    }
}