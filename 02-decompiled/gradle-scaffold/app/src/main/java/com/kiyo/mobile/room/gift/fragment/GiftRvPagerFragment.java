package com.kiyo.mobile.room.gift.fragment;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.gift.constants.GiftType;
import com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.tongdaxing.erban.databinding.FragmentRoomGiftListBinding;
import com.tongdaxing.erban.libcommon.ext.b;
import com.tongdaxing.erban.libcommon.ext.h;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.IAudioRoomModeCoreClient;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelBirthdayGiftLockInfo;
import com.tongdaxing.xchat_core.gift.IGiftCoreClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.u;
import kotlin.f;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.y;
import kotlin.text.q;
import x9.g;

public final class GiftRvPagerFragment extends Fragment implements g {
    public static final a l = new a(null);
    private final f a;
    private final f b;
    private GiftInfo c;
    private List d;
    private boolean e;
    private boolean f;
    private FragmentRoomGiftListBinding g;
    private RecyclerView.RecycledViewPool h;
    private x9.f i;
    private String j;
    private final f k;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ GiftRvPagerFragment b(a aVar, GiftType giftType, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return aVar.a(giftType, i);
        }

        public final GiftRvPagerFragment a(GiftType giftType, int i) {
            r.h(giftType, "giftType");
            GiftRvPagerFragment giftRvPagerFragment = new GiftRvPagerFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("GIFT_TYPE", giftType.getValue());
            bundle.putInt("SELECT_TYPE", i);
            giftRvPagerFragment.setArguments(bundle);
            return giftRvPagerFragment;
        }

        private a() {
        }
    }

    public GiftRvPagerFragment() {
        vh.a aVar = new vh.a() { // from class: aa.a
            public final Object invoke() {
                return Integer.valueOf(GiftRvPagerFragment.M5(this.a));
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.b = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: aa.b
            public final Object invoke() {
                return Integer.valueOf(GiftRvPagerFragment.S5(this.a));
            }
        });
        this.e = true;
        this.k = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: aa.c
            public final Object invoke() {
                return GiftRvPagerFragment.E5();
            }
        });
    }

    public static final IGiftCore E5() {
        return CoreManager.getCore(IGiftCore.class);
    }

    private final int H5() {
        return ((Number) this.a.getValue()).intValue();
    }

    private final List I5() {
        RoomInfo roomInfo;
        if (J5() == 3 && (roomInfo = AvRoomDataManager.get().getRoomInfo()) != null && roomInfo.getRoomMode() == 5) {
            return L5().getGiftInfosByType2And4();
        }
        List giftInfosByType2And4 = L5().getGiftInfosByType2And4();
        if (giftInfosByType2And4 != null && !giftInfosByType2And4.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : giftInfosByType2And4) {
                GiftInfo giftInfo = (GiftInfo) obj;
                if (giftInfo.getGiftId() == 1709 || giftInfo.getGiftId() == 1710) {
                    arrayList.add(obj);
                }
            }
            List listF0 = u.F0(arrayList);
            if (listF0 != null) {
                if ((!listF0.isEmpty() ? listF0 : null) != null) {
                    giftInfosByType2And4.removeAll(listF0);
                }
            }
        }
        return giftInfosByType2And4;
    }

    private final int J5() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final IGiftCore L5() {
        return (IGiftCore) this.k.getValue();
    }

    public static final int M5(GiftRvPagerFragment giftRvPagerFragment) {
        Bundle arguments = giftRvPagerFragment.getArguments();
        return arguments != null ? arguments.getInt("GIFT_TYPE", GiftType.Normal.getValue()) : GiftType.Normal.getValue();
    }

    public static /* synthetic */ void Q5(GiftRvPagerFragment giftRvPagerFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        giftRvPagerFragment.P5(z);
    }

    public static final int S5(GiftRvPagerFragment giftRvPagerFragment) {
        Bundle arguments = giftRvPagerFragment.getArguments();
        if (arguments != null) {
            return arguments.getInt("SELECT_TYPE", 0);
        }
        return 0;
    }

    public final void F5(RecyclerView.RecycledViewPool recycledViewPool) {
        this.h = recycledViewPool;
    }

    public final int G5() {
        return H5();
    }

    public final GiftInfo K5() {
        return this.c;
    }

    public final boolean N5() {
        return this.f;
    }

    public final void O5(boolean z, boolean z2) {
        List listI;
        x9.f fVar = this.i;
        if (fVar == null || (listI = fVar.i()) == null) {
            return;
        }
        FragmentRoomGiftListBinding fragmentRoomGiftListBinding = null;
        if (listI.isEmpty()) {
            listI = null;
        }
        if (listI != null) {
            x9.f fVar2 = this.i;
            if (fVar2 != null) {
                fVar2.notifyItemRangeChanged(0, listI.size());
            }
            if (z2) {
                this.c = (GiftInfo) listI.get(y9.a.a.c());
            } else {
                this.c = null;
            }
            if (z) {
                this.c = (GiftInfo) listI.get(0);
                FragmentRoomGiftListBinding fragmentRoomGiftListBinding2 = this.g;
                if (fragmentRoomGiftListBinding2 == null) {
                    r.z("_binding");
                } else {
                    fragmentRoomGiftListBinding = fragmentRoomGiftListBinding2;
                }
                RecyclerView.LayoutManager layoutManager = fragmentRoomGiftListBinding.recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.scrollToPosition(0);
                }
            }
        }
    }

    public final void P5(boolean z) {
        if (this.e) {
            this.e = false;
            List list = this.d;
            if (list != null) {
                h.a(list);
            }
            com.blankj.utilcode.util.r.k(new Object[]{Integer.valueOf(G5())});
            int iG5 = G5();
            if (iG5 == GiftType.Normal.getValue()) {
                this.d = I5();
            } else if (iG5 == GiftType.Lucky.getValue()) {
                this.d = L5().getGiftInfosByType(6);
            } else if (iG5 == GiftType.Gorgeous.getValue()) {
                this.d = L5().getGiftInfosByType(7);
            } else if (iG5 == GiftType.Sticker.getValue()) {
                this.d = L5().getGiftInfosByType(12);
            } else if (iG5 == GiftType.Vip.getValue()) {
                this.d = L5().getGiftInfosByType(10);
            } else if (iG5 == GiftType.Custom.getValue()) {
                this.d = L5().getGiftInfosByType(9);
            } else if (iG5 == GiftType.Agency.getValue()) {
                this.d = L5().getGiftInfosByType(15);
            } else if (iG5 == GiftType.CP.getValue()) {
                this.d = L5().getGiftInfosByType(13);
            } else if (iG5 == GiftType.Country.getValue()) {
                this.d = L5().getGiftInfosByType(11);
            } else if (iG5 == GiftType.Honor.getValue()) {
                this.d = L5().getGiftInfosByType(14);
            } else if (iG5 == GiftType.Birthday.getValue()) {
                this.d = L5().getGiftInfosByType(16);
            } else if (iG5 == GiftType.Package.getValue()) {
                this.d = L5().getPackageGiftList();
            }
            GiftInfo giftInfo = null;
            if (!tf.a.b(this.d)) {
                FragmentRoomGiftListBinding fragmentRoomGiftListBinding = this.g;
                if (fragmentRoomGiftListBinding == null) {
                    r.z("_binding");
                    fragmentRoomGiftListBinding = null;
                }
                b.l(fragmentRoomGiftListBinding.tvGiftEmpty);
                GiftInfo giftInfo2 = this.g;
                if (giftInfo2 == null) {
                    r.z("_binding");
                } else {
                    giftInfo = giftInfo2;
                }
                b.h(giftInfo.recyclerView);
                x9.f fVar = this.i;
                if (fVar != null) {
                    fVar.t(this.d);
                }
                List list2 = this.d;
                if (list2 != null) {
                    h.a(list2);
                    return;
                }
                return;
            }
            FragmentRoomGiftListBinding fragmentRoomGiftListBinding2 = this.g;
            if (fragmentRoomGiftListBinding2 == null) {
                r.z("_binding");
                fragmentRoomGiftListBinding2 = null;
            }
            b.l(fragmentRoomGiftListBinding2.recyclerView);
            FragmentRoomGiftListBinding fragmentRoomGiftListBinding3 = this.g;
            if (fragmentRoomGiftListBinding3 == null) {
                r.z("_binding");
                fragmentRoomGiftListBinding3 = null;
            }
            b.h(fragmentRoomGiftListBinding3.tvGiftEmpty);
            x9.f fVar2 = this.i;
            if (fVar2 != null) {
                fVar2.t(this.d);
            }
            if (z) {
                y9.a.a.g(0);
                FragmentRoomGiftListBinding fragmentRoomGiftListBinding4 = this.g;
                if (fragmentRoomGiftListBinding4 == null) {
                    r.z("_binding");
                    fragmentRoomGiftListBinding4 = null;
                }
                RecyclerView.LayoutManager layoutManager = fragmentRoomGiftListBinding4.recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.scrollToPosition(0);
                }
            }
            List list3 = this.d;
            if (list3 != null) {
                int size = list3.size();
                y9.a aVar = y9.a.a;
                if (size <= aVar.c()) {
                    aVar.g(0);
                }
            }
            List list4 = this.d;
            this.c = list4 != null ? (GiftInfo) list4.get(y9.a.a.c()) : null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x002b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public final void R5(String str) {
        ArrayList arrayList;
        if (!isAdded() || getContext() == null) {
            return;
        }
        this.j = str;
        ArrayList arrayList2 = null;
        if (str == null || str.length() == 0) {
            x9.f fVar = this.i;
            Integer numValueOf = fVar != null ? Integer.valueOf(fVar.getItemCount()) : null;
            List list = this.d;
            if (r.c(numValueOf, list != null ? Integer.valueOf(list.size()) : null)) {
                FragmentRoomGiftListBinding fragmentRoomGiftListBinding = this.g;
                if (fragmentRoomGiftListBinding == null) {
                    r.z("_binding");
                    fragmentRoomGiftListBinding = null;
                }
                b.l(fragmentRoomGiftListBinding.recyclerView);
                ArrayList arrayList3 = this.g;
                if (arrayList3 == null) {
                    r.z("_binding");
                } else {
                    arrayList2 = arrayList3;
                }
                b.h(arrayList2.tvGiftEmpty);
                x9.f fVar2 = this.i;
                if (fVar2 != null) {
                    fVar2.t(this.d);
                    return;
                }
                return;
            }
            if (tf.a.b(this.d)) {
                FragmentRoomGiftListBinding fragmentRoomGiftListBinding2 = this.g;
                if (fragmentRoomGiftListBinding2 == null) {
                    r.z("_binding");
                    fragmentRoomGiftListBinding2 = null;
                }
                b.l(fragmentRoomGiftListBinding2.recyclerView);
                FragmentRoomGiftListBinding fragmentRoomGiftListBinding3 = this.g;
                if (fragmentRoomGiftListBinding3 == null) {
                    r.z("_binding");
                    fragmentRoomGiftListBinding3 = null;
                }
                b.h(fragmentRoomGiftListBinding3.tvGiftEmpty);
                x9.f fVar3 = this.i;
                if (fVar3 != null) {
                    fVar3.t(this.d);
                }
                List list2 = this.d;
                this.c = list2 != null ? (GiftInfo) list2.get(y9.a.a.c()) : null;
                return;
            }
            FragmentRoomGiftListBinding fragmentRoomGiftListBinding4 = this.g;
            if (fragmentRoomGiftListBinding4 == null) {
                r.z("_binding");
                fragmentRoomGiftListBinding4 = null;
            }
            b.l(fragmentRoomGiftListBinding4.tvGiftEmpty);
            ArrayList arrayList4 = this.g;
            if (arrayList4 == null) {
                r.z("_binding");
            } else {
                arrayList2 = arrayList4;
            }
            b.h(arrayList2.recyclerView);
            x9.f fVar4 = this.i;
            if (fVar4 != null) {
                fVar4.t(this.d);
            }
            List list3 = this.d;
            if (list3 != null) {
                h.a(list3);
                return;
            }
            return;
        }
        List list4 = this.d;
        if (list4 != null) {
            arrayList = new ArrayList();
            for (Object obj : list4) {
                GiftInfo giftInfo = (GiftInfo) obj;
                String giftName = giftInfo.getGiftName();
                if (giftName != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = giftName.toLowerCase(locale);
                    r.g(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        String lowerCase2 = str.toLowerCase(locale);
                        r.g(lowerCase2, "toLowerCase(...)");
                        if (!q.W(lowerCase, lowerCase2, false, 2, (Object) null)) {
                            if (giftInfo.getCelebrityErbanNo() > 0 || !q.W(String.valueOf(giftInfo.getCelebrityErbanNo()), str, false, 2, (Object) null)) {
                            }
                        }
                        arrayList.add(obj);
                    } else if (giftInfo.getCelebrityErbanNo() > 0) {
                    }
                } else if (giftInfo.getCelebrityErbanNo() > 0) {
                }
            }
        } else {
            arrayList = null;
        }
        if (!tf.a.b(arrayList)) {
            FragmentRoomGiftListBinding fragmentRoomGiftListBinding5 = this.g;
            if (fragmentRoomGiftListBinding5 == null) {
                r.z("_binding");
                fragmentRoomGiftListBinding5 = null;
            }
            b.l(fragmentRoomGiftListBinding5.tvGiftEmpty);
            FragmentRoomGiftListBinding fragmentRoomGiftListBinding6 = this.g;
            if (fragmentRoomGiftListBinding6 == null) {
                r.z("_binding");
                fragmentRoomGiftListBinding6 = null;
            }
            b.h(fragmentRoomGiftListBinding6.recyclerView);
            x9.f fVar5 = this.i;
            if (fVar5 != null) {
                fVar5.t(y.l(arrayList) ? arrayList : null);
                return;
            }
            return;
        }
        FragmentRoomGiftListBinding fragmentRoomGiftListBinding7 = this.g;
        if (fragmentRoomGiftListBinding7 == null) {
            r.z("_binding");
            fragmentRoomGiftListBinding7 = null;
        }
        b.l(fragmentRoomGiftListBinding7.recyclerView);
        FragmentRoomGiftListBinding fragmentRoomGiftListBinding8 = this.g;
        if (fragmentRoomGiftListBinding8 == null) {
            r.z("_binding");
            fragmentRoomGiftListBinding8 = null;
        }
        b.h(fragmentRoomGiftListBinding8.tvGiftEmpty);
        x9.f fVar6 = this.i;
        if (fVar6 != null) {
            fVar6.t(y.l(arrayList) ? arrayList : null);
        }
        y9.a aVar = y9.a.a;
        aVar.g(0);
        this.c = arrayList != null ? (GiftInfo) arrayList.get(aVar.c()) : null;
        ArrayList arrayList5 = this.g;
        if (arrayList5 == null) {
            r.z("_binding");
        } else {
            arrayList2 = arrayList5;
        }
        RecyclerView.LayoutManager layoutManager = arrayList2.recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.scrollToPosition(0);
        }
    }

    public final void T5(boolean z) {
        this.e = z;
    }

    @Override // x9.g
    public void X3(GiftInfo giftInfo, int i) {
        RoomModelBirthdayGiftLockInfo roomModelBirthdayGiftLockInfoA;
        RoomModelBirthdayGiftLockInfo roomModelBirthdayGiftLockInfoA2;
        r.h(giftInfo, "giftInfo");
        y9.a aVar = y9.a.a;
        if (i == aVar.c()) {
            return;
        }
        CoreManager.notifyClients(IGiftCoreClient.class, "onUpdateGiftNum", new Object[0]);
        aVar.g(i);
        this.c = giftInfo;
        x9.f fVar = this.i;
        if (fVar != null) {
            List list = this.d;
            fVar.notifyItemRangeChanged(0, list != null ? list.size() : 0);
        }
        if ((giftInfo.getGiftId() != 1709 || (roomModelBirthdayGiftLockInfoA2 = aVar.a()) == null || roomModelBirthdayGiftLockInfoA2.isUnlockGift1()) && (giftInfo.getGiftId() != 1710 || (roomModelBirthdayGiftLockInfoA = aVar.a()) == null || roomModelBirthdayGiftLockInfoA.isUnlockGift2())) {
            return;
        }
        RoomModelBirthdayGiftLockInfo roomModelBirthdayGiftLockInfoA3 = aVar.a();
        CoreManager.notifyClients(IAudioRoomModeCoreClient.class, "onAudioBirthdayShowGiftHint", new Object[]{Integer.valueOf(roomModelBirthdayGiftLockInfoA3 != null ? roomModelBirthdayGiftLockInfoA3.getGold() : 0)});
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentRoomGiftListBinding fragmentRoomGiftListBinding = (FragmentRoomGiftListBinding) androidx.databinding.g.h(layoutInflater, R.layout.fragment_room_gift_list, viewGroup, false);
        this.g = fragmentRoomGiftListBinding;
        if (fragmentRoomGiftListBinding == null) {
            r.z("_binding");
            fragmentRoomGiftListBinding = null;
        }
        View root = fragmentRoomGiftListBinding.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        LogUtil.d("GiftRvPagerFragment--", "giftTypeInt : " + H5() + " ; onDestroyView : " + GiftRvPagerFragment.class.getName());
        FragmentRoomGiftListBinding fragmentRoomGiftListBinding = this.g;
        if (fragmentRoomGiftListBinding != null) {
            if (fragmentRoomGiftListBinding == null) {
                r.z("_binding");
                fragmentRoomGiftListBinding = null;
            }
            fragmentRoomGiftListBinding.recyclerView.setAdapter((RecyclerView.Adapter) null);
        }
        x9.f fVar = this.i;
        if (fVar != null) {
            fVar.s();
        }
        this.i = null;
        List list = this.d;
        if (list != null) {
            h.a(list);
        }
        this.c = null;
        RecyclerView.RecycledViewPool recycledViewPool = this.h;
        if (recycledViewPool != null) {
            recycledViewPool.clear();
        }
        this.h = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        this.f = true;
        Q5(this, false, 1, null);
        LogUtil.d("GiftRvPagerFragment--", "giftTypeInt : " + H5() + " ; onResume : " + GiftRvPagerFragment.class.getName());
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        LogUtil.d("GiftRvPagerFragment--", "giftTypeInt : " + H5() + " ; onViewCreated : " + GiftRvPagerFragment.class.getName());
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        x9.f fVar = new x9.f(contextRequireContext, G5());
        fVar.u(this);
        fVar.setHasStableIds(true);
        this.i = fVar;
        FragmentRoomGiftListBinding fragmentRoomGiftListBinding = this.g;
        if (fragmentRoomGiftListBinding == null) {
            r.z("_binding");
            fragmentRoomGiftListBinding = null;
        }
        RecyclerView recyclerView = fragmentRoomGiftListBinding.recyclerView;
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        LogUtil.d("GiftRvPagerFragment--", "_recycledViewPool is null : " + (this.h == null));
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(context) { // from class: com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment$onViewCreated$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 4, 0, false, 12, null);
                r.e(context);
            }

            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return true;
            }
        });
        recyclerView.setRecycledViewPool(this.h);
        recyclerView.setAdapter(this.i);
        recyclerView.setHasFixedSize(true);
    }
}