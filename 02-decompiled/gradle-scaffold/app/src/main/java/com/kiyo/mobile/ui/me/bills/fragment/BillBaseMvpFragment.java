package com.kiyo.mobile.ui.me.bills.fragment;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jzxiang.pickerview.TimePickerDialog;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter;
import com.kiyo.mobile.ui.me.bills.adapter.BillRecordAdapter;
import com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.bills.BillInfo;
import com.tongdaxing.xchat_core.bean.bills.BillListInfo;
import com.tongdaxing.xchat_core.bean.bills.BillSubMenu;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import nc.d;
import nc.e;

@lf.b(ChargePresenter.class)
public final class BillBaseMvpFragment extends BaseMvpListFragment<BillRecordAdapter, yb.a, ChargePresenter> implements s6.a, yb.a {
    public static final a s = new a(null);
    private boolean g;
    private AppCompatImageView h;
    private AppCompatImageView i;
    private int k;
    private List l;
    private BillSubMenu m;
    private boolean n;
    private qg.a r;
    private long j = System.currentTimeMillis();
    private final f o = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: gb.a
        public final Object invoke() {
            return BillBaseMvpFragment.w6(this.a);
        }
    });
    private HashMap p = new HashMap();
    private BillFilterPopupItemAdapter q = new BillFilterPopupItemAdapter();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final BillBaseMvpFragment a(int i, List list) {
            r.h(list, "billSubMenu");
            BillBaseMvpFragment billBaseMvpFragment = new BillBaseMvpFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("BILL_MENU_TYPE", i);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            bundle.putParcelableArrayList("BILL_MENU_SUB_MENU", arrayList);
            billBaseMvpFragment.setArguments(bundle);
            return billBaseMvpFragment;
        }

        private a() {
        }
    }

    public static final class b implements d {
        b() {
        }

        @Override // nc.d
        public String a(int i) {
            String dateTimeString;
            List data = ((BillRecordAdapter) BillBaseMvpFragment.this.c).getData();
            if (i < 0 || i >= data.size()) {
                data = null;
            }
            return (data == null || ((BillInfo) data.get(i)) == null || (dateTimeString = TimeUtils.getDateTimeString(((BillInfo) ((BillRecordAdapter) BillBaseMvpFragment.this.c).getData().get(i)).getTime(), "yyyy-MM-dd")) == null) ? "" : dateTimeString;
        }

        @Override // nc.d
        public View b(int i) {
            BillRecordAdapter billRecordAdapter = (BillRecordAdapter) BillBaseMvpFragment.this.c;
            View viewInflate = null;
            if (billRecordAdapter != null) {
                if (!tf.a.b(billRecordAdapter.getData()) || billRecordAdapter.getData().size() <= i || i < 0) {
                    billRecordAdapter = null;
                }
                if (billRecordAdapter != null) {
                    BillBaseMvpFragment billBaseMvpFragment = BillBaseMvpFragment.this;
                    boolean z = false;
                    viewInflate = billBaseMvpFragment.getLayoutInflater().inflate(R.layout.item_group, (ViewGroup) null, false);
                    String dateTimeString = TimeUtils.getDateTimeString(((BillInfo) ((BillRecordAdapter) billBaseMvpFragment.c).getData().get(i)).getTime(), "yyyy-MM-dd");
                    LinearLayout linearLayoutFindViewById = viewInflate.findViewById(R.id.group);
                    FrameLayout.LayoutParams layoutParams = linearLayoutFindViewById.getLayoutParams();
                    r.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = layoutParams;
                    layoutParams2.width = com.juxiao.androidx.widget.f.e(((BaseMvpFragment) billBaseMvpFragment).mContext);
                    linearLayoutFindViewById.setLayoutParams(layoutParams2);
                    viewInflate.findViewById(R.id.tv_time).setText(dateTimeString);
                    View viewFindViewById = viewInflate.findViewById(R.id.blank_filter);
                    AppCompatImageView appCompatImageView = billBaseMvpFragment.i;
                    if (appCompatImageView != null && appCompatImageView.getVisibility() == 0) {
                        z = true;
                    }
                    com.tongdaxing.erban.libcommon.ext.b.m(viewFindViewById, z);
                    if (billBaseMvpFragment.n) {
                        TextView textViewFindViewById = viewInflate.findViewById(R.id.tv_total);
                        Long l = (Long) billBaseMvpFragment.p.get(dateTimeString);
                        textViewFindViewById.setText(billBaseMvpFragment.getString(R.string.bill_expenditure, new Object[]{q.M(q.M(String.valueOf(l != null ? l.longValue() : 0L), "-", "", false, 4, (Object) null), "+", "", false, 4, (Object) null)}));
                    }
                }
            }
            return viewInflate;
        }
    }

    public static final class c extends RecyclerView.OnScrollListener {
        c() {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            r.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            if (i2 > 0 && !BillBaseMvpFragment.this.g) {
                BillBaseMvpFragment.this.g = true;
                AppCompatImageView appCompatImageView = BillBaseMvpFragment.this.h;
                if (appCompatImageView != null) {
                    ObjectAnimator.ofFloat(appCompatImageView, "translationY", new float[]{0.0f, 300.0f}).setDuration(200L).start();
                    return;
                }
                return;
            }
            if (i2 >= 0 || !BillBaseMvpFragment.this.g) {
                return;
            }
            BillBaseMvpFragment.this.g = false;
            AppCompatImageView appCompatImageView2 = BillBaseMvpFragment.this.h;
            if (appCompatImageView2 != null) {
                ObjectAnimator.ofFloat(appCompatImageView2, "translationY", new float[]{300.0f, 0.0f}).setDuration(200L).start();
            }
        }
    }

    public static final void A6(final BillBaseMvpFragment billBaseMvpFragment, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        billBaseMvpFragment.q.h(i);
        billBaseMvpFragment.x6((BillSubMenu) ((List) objectRef.element).get(i));
        if (i == 0) {
            AppCompatImageView appCompatImageView = billBaseMvpFragment.i;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.mipmap.icon_bill_filter);
            }
        } else {
            AppCompatImageView appCompatImageView2 = billBaseMvpFragment.i;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.mipmap.icon_bill_filter_on);
            }
        }
        ((RecyclerView) objectRef2.element).post(new Runnable() { // from class: gb.i
            public final void run() {
                BillBaseMvpFragment.B6(this.a);
            }
        });
    }

    public static final void B6(BillBaseMvpFragment billBaseMvpFragment) {
        qg.a aVar = billBaseMvpFragment.r;
        if (aVar != null) {
            aVar.t();
        }
    }

    public static final void C6(BillBaseMvpFragment billBaseMvpFragment, View view) {
        qg.a aVar = billBaseMvpFragment.r;
        if (aVar != null) {
            aVar.t();
        }
    }

    public static final void D6(qg.a aVar, int i, int i2, qg.a aVar2) {
        aVar.w(R.id.v_back).animate().alpha(1.0f);
    }

    public static final void E6(qg.a aVar) {
        aVar.w(R.id.v_back).setAlpha(0.0f);
    }

    private final TimePickerDialog.a r6() {
        Object value = this.o.getValue();
        r.g(value, "getValue(...)");
        return (TimePickerDialog.a) value;
    }

    public static final void t6(BillBaseMvpFragment billBaseMvpFragment, View view) {
        billBaseMvpFragment.X5(1);
        billBaseMvpFragment.j = System.currentTimeMillis();
        billBaseMvpFragment.b.smoothScrollToPosition(0);
        billBaseMvpFragment.Z5();
        billBaseMvpFragment.onLazyLoadData();
    }

    public static final void u6(BillBaseMvpFragment billBaseMvpFragment, View view) {
        billBaseMvpFragment.r6().a().show(billBaseMvpFragment.getChildFragmentManager(), "year_month_day");
    }

    public static final void v6(BillBaseMvpFragment billBaseMvpFragment, View view) {
        billBaseMvpFragment.z6();
    }

    public static final TimePickerDialog.a w6(BillBaseMvpFragment billBaseMvpFragment) {
        return ka.a.b(billBaseMvpFragment).b(billBaseMvpFragment);
    }

    private final void x6(BillSubMenu billSubMenu) {
        this.m = billSubMenu;
        onReloadData();
    }

    private final void z6() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List list = this.l;
        if (list == null) {
            return;
        }
        objectRef.element = list;
        if (this.r == null) {
            Dimens dimens = Dimens.INSTANCE;
            int height = this.mView.findViewById(R.id.sp).getHeight() - ((dimens.getDecorViewPaddingBottom() > 0 || dimens.getNewInsetsBottom() <= 0) ? 0 : dimens.getNewInsetsBottom());
            int width = this.mView.findViewById(R.id.sp).getWidth() - requireContext().getResources().getDimensionPixelOffset(R.dimen.dp_28);
            final qg.a aVar = new qg.a(getContext());
            aVar.D(R.anim.anim_none);
            aVar.F(R.layout.dialog_popup_bill_filter, a0.b(), height);
            aVar.G(true);
            aVar.s();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            RecyclerView recyclerViewW = aVar.w(R.id.rv);
            objectRef2.element = recyclerViewW;
            recyclerViewW.setLayoutManager(new GridLayoutManager(aVar.v(), 3));
            ((RecyclerView) objectRef2.element).setAdapter(this.q);
            ((RecyclerView) objectRef2.element).addItemDecoration(new nc.a(aVar.v().getResources().getDimension(R.dimen.dp_107), aVar.v().getResources().getDimension(R.dimen.dp_24), width, false, false, 24, null));
            this.q.setNewData((List) objectRef.element);
            this.q.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: gb.e
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    BillBaseMvpFragment.A6(this.a, objectRef, objectRef2, baseQuickAdapter, view, i);
                }
            });
            aVar.w(R.id.v_back).setOnClickListener(new View.OnClickListener() { // from class: gb.f
                public final void onClick(View view) {
                    BillBaseMvpFragment.C6(this.a, view);
                }
            });
            aVar.H(new qg.a.d() { // from class: gb.g
                public final void a(int i, int i2, qg.a aVar2) {
                    BillBaseMvpFragment.D6(aVar, i, i2, aVar2);
                }
            });
            aVar.I(new PopupWindow.OnDismissListener() { // from class: gb.h
                public final void onDismiss() {
                    BillBaseMvpFragment.E6(aVar);
                }
            });
            this.r = aVar;
        }
        qg.a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.J(this.mView.findViewById(R.id.iv_filter), 2, 0);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void E5() {
        this.b.addItemDecoration(e.a.b(new b()).h(com.juxiao.androidx.widget.f.a(this.mContext, 45.0f)).f(androidx.core.content.a.getColor(this.mContext, R.color.colorPrimaryDark)).a());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        this.b.addOnScrollListener(new c());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0047  */
    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        AppCompatImageView appCompatImageViewFindViewById = this.mView.findViewById(R.id.iv_go_today);
        appCompatImageViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: gb.b
            public final void onClick(View view) {
                BillBaseMvpFragment.t6(this.a, view);
            }
        });
        this.h = appCompatImageViewFindViewById;
        this.mView.findViewById(R.id.tv_date).setOnClickListener(new View.OnClickListener() { // from class: gb.c
            public final void onClick(View view) {
                BillBaseMvpFragment.u6(this.a, view);
            }
        });
        this.i = this.mView.findViewById(R.id.iv_filter);
        List list = this.l;
        if (list == null) {
            com.tongdaxing.erban.libcommon.ext.b.h(this.i);
        } else {
            if (list.size() <= 0) {
                list = null;
            }
            if (list != null) {
                com.tongdaxing.erban.libcommon.ext.b.l(this.i);
            } else {
                com.tongdaxing.erban.libcommon.ext.b.h(this.i);
            }
        }
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: gb.d
                public final void onClick(View view) {
                    BillBaseMvpFragment.v6(this.a, view);
                }
            });
        }
    }

    @Override // yb.a
    public void U2(BillListInfo billListInfo) {
        if (K5() == 1) {
            q6();
        }
        if (billListInfo != null) {
            y6(billListInfo.getDatePaySumMap());
            billListInfo.dealData();
            G5(billListInfo.getBillList(), getString(R.string.bill_no_data_text));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        String subTypeKey;
        ChargePresenter mvpPresenter = getMvpPresenter();
        int iK5 = K5();
        long j = this.j;
        int i = this.k;
        BillSubMenu billSubMenu = this.m;
        if (billSubMenu == null || (subTypeKey = billSubMenu.getSubTypeKey()) == null) {
            subTypeKey = "";
        }
        String str = subTypeKey;
        BillSubMenu billSubMenu2 = this.m;
        mvpPresenter.k(iK5, j, i, str, billSubMenu2 != null ? billSubMenu2.getSubType() : 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        String subTypeKey;
        ChargePresenter mvpPresenter = getMvpPresenter();
        int iK5 = K5();
        long j = this.j;
        int i = this.k;
        BillSubMenu billSubMenu = this.m;
        if (billSubMenu == null || (subTypeKey = billSubMenu.getSubTypeKey()) == null) {
            subTypeKey = "";
        }
        String str = subTypeKey;
        BillSubMenu billSubMenu2 = this.m;
        mvpPresenter.k(iK5, j, i, str, billSubMenu2 != null ? billSubMenu2.getSubType() : 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_bill_base;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.k = arguments != null ? arguments.getInt("BILL_MENU_TYPE", 0) : 0;
        Bundle arguments2 = getArguments();
        ArrayList parcelableArrayList = arguments2 != null ? arguments2.getParcelableArrayList("BILL_MENU_SUB_MENU") : null;
        this.l = parcelableArrayList;
        if (parcelableArrayList != null) {
            if (parcelableArrayList.isEmpty()) {
                parcelableArrayList = null;
            }
            if (parcelableArrayList != null) {
                List list = this.l;
                this.m = list != null ? (BillSubMenu) list.get(0) : null;
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        r6().b(null);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
        }
        q6();
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        String subTypeKey;
        ChargePresenter mvpPresenter = getMvpPresenter();
        int iK5 = K5();
        long j = this.j;
        int i = this.k;
        BillSubMenu billSubMenu = this.m;
        if (billSubMenu == null || (subTypeKey = billSubMenu.getSubTypeKey()) == null) {
            subTypeKey = "";
        }
        String str = subTypeKey;
        BillSubMenu billSubMenu2 = this.m;
        mvpPresenter.k(iK5, j, i, str, billSubMenu2 != null ? billSubMenu2.getSubType() : 0);
    }

    protected final void q6() {
        this.p.clear();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public BillRecordAdapter N5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new BillRecordAdapter(context);
    }

    @Override // s6.a
    public void v(TimePickerDialog timePickerDialog, long j) {
        X5(1);
        Calendar calendar = Calendar.getInstance();
        if (j > calendar.getTimeInMillis()) {
            this.j = calendar.getTimeInMillis();
        } else {
            this.j = j;
        }
        Z5();
        onLazyLoadData();
    }

    protected final void y6(Map map) {
        if (map == null) {
            this.n = false;
            return;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            this.n = true;
            arrayList.add((Long) this.p.put(entry.getKey(), entry.getValue()));
        }
    }
}