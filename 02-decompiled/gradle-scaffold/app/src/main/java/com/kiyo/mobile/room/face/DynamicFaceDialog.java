package com.kiyo.mobile.room.face;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.face.DynamicFaceDialog;
import com.netease.nim.uikit.R;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;
import com.tongdaxing.erban.databinding.DialogBottomFaceBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.face.FaceInfo;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.room.face.IFaceCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import u9.c;
import u9.d;
import vh.l;

public final class DynamicFaceDialog extends BaseCustomDialogFragment implements d {
    private final com.hi.dhl.binding.databind.b b = new com.hi.dhl.binding.databind.b(DialogBottomFaceBinding.class, this, (l) null, 4, (k) null);
    private final c c;
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(DynamicFaceDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogBottomFaceBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final DynamicFaceDialog a() {
            return new DynamicFaceDialog();
        }

        private a() {
        }
    }

    public static final class b implements PagerGridLayoutManager.e {
        b() {
        }

        @Override // com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager.e
        public void a(int i, int i2) {
            DynamicFaceDialog.this.R5().pivDynamicPageIndicator.setSelectedPage(i2);
            LogUtil.d("GiftRvPagerFragment", "onPagerIndexSelected --> prePagerIndex : " + i + " ; currentPagerIndex : " + i2);
        }

        @Override // com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager.e
        public void b(int i) {
            LogUtil.d("GiftRvPagerFragment", "onPagerCountChanged --> pagerCount : " + i);
        }
    }

    public DynamicFaceDialog() {
        List list = null;
        c cVar = new c(list, 1, list);
        cVar.j(this);
        this.c = cVar;
    }

    public final DialogBottomFaceBinding R5() {
        return (DialogBottomFaceBinding) this.b.g(this, e[0]);
    }

    private final void S5() {
        R5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: t9.a
            public final void onClick(View view) {
                DynamicFaceDialog.T5(this.a, view);
            }
        });
        PagerGridLayoutManager.N(true);
        PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager(3, 5);
        pagerGridLayoutManager.O(true);
        RecyclerView recyclerView = R5().rvDynamicFaceList;
        recyclerView.setLayoutManager(pagerGridLayoutManager);
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setAdapter(this.c);
        recyclerView.setHasFixedSize(true);
        pagerGridLayoutManager.P(new b());
        List faceInfos = CoreManager.getCore(IFaceCore.class).getFaceInfos();
        if (faceInfos == null || faceInfos.isEmpty()) {
            ToastUtils.r(R.string.prepare_face);
            return;
        }
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        List hideFace = roomInfo != null ? roomInfo.getHideFace() : null;
        if (hideFace == null || hideFace.isEmpty()) {
            V5(faceInfos);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : faceInfos) {
            if (!hideFace.contains(Integer.valueOf(((FaceInfo) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        V5(arrayList);
    }

    public static final void T5(DynamicFaceDialog dynamicFaceDialog, View view) {
        dynamicFaceDialog.dismiss();
    }

    public static final DynamicFaceDialog U5() {
        return d.a();
    }

    private final void V5(List list) {
        this.c.setNewData(list);
        R5().pivDynamicPageIndicator.a((int) Math.ceil(((double) list.size()) / ((double) 15)));
    }

    @Override // u9.d
    public void A2(FaceInfo faceInfo) {
        r.h(faceInfo, "faceInfo");
        if (CoreManager.getCore(IFaceCore.class).isShowingFace()) {
            faceInfo = null;
        }
        if (faceInfo != null) {
            CoreManager.getCore(IFaceCore.class).sendFace(faceInfo);
            dismiss();
        }
    }

    protected void G5(View view) {
        S5();
    }

    protected int J5() {
        return R.layout.dialog_bottom_face;
    }

    protected int K5() {
        return 80;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    @CoreEvent(coreClientClass = IFaceCoreClient.class)
    public final void onUnzipSuccess() {
        S5();
    }
}