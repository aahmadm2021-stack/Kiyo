package com.kiyo.mobile.ui.ban;

import android.content.Context;
import com.blankj.utilcode.util.e0;
import com.kiyo.mobile.ui.ban.BanSelectReasonDialog;
import com.kiyo.mobile.ui.widget.dialog.CommonSelectPopupDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.BanAnchorReasonEnum;
import com.tongdaxing.xchat_core.bean.BanUserReasonEnum;
import com.tongdaxing.xchat_core.bean.CommonSelectPopupInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lc.e;
import vf.c;

public final class BanSelectReasonDialog extends CommonSelectPopupDialog {
    public static final a h = new a(null);

    public static final class a {

        public static final class C٠٠١٦a implements e {
            final /* synthetic */ CommonSelectPopupDialog a;
            final /* synthetic */ lc.a b;

            C٠٠١٦a(CommonSelectPopupDialog commonSelectPopupDialog, lc.a aVar) {
                this.a = commonSelectPopupDialog;
                this.b = aVar;
            }

            public static final void e(lc.a aVar, String[] strArr, int i) {
                if (aVar != null) {
                    aVar.a(strArr[i], 1);
                }
            }

            public static final void f(lc.a aVar, String[] strArr, int i) {
                if (aVar != null) {
                    aVar.a(strArr[i], 2);
                }
            }

            public static final void g(lc.a aVar, String[] strArr, int i) {
                if (aVar != null) {
                    aVar.a(strArr[i], 4);
                }
            }

            @Override // lc.e
            public void a(final int i) {
                Context context = this.a.getContext();
                if (context == null) {
                    return;
                }
                final String[] banAnchorValues = BanAnchorReasonEnum.Companion.getBanAnchorValues();
                ArrayList arrayList = new ArrayList(3);
                String string = context.getString(R.string.ban_dialog_time_type_day);
                final lc.a aVar = this.b;
                arrayList.add(new uf.a(string, new uf.a.a() { // from class: ja.e
                    public final void onClick() {
                        BanSelectReasonDialog.a.C٠٠١٦a.e(aVar, banAnchorValues, i);
                    }
                }));
                String string2 = context.getString(R.string.ban_dialog_time_type_week);
                final lc.a aVar2 = this.b;
                arrayList.add(new uf.a(string2, new uf.a.a() { // from class: ja.f
                    public final void onClick() {
                        BanSelectReasonDialog.a.C٠٠١٦a.f(aVar2, banAnchorValues, i);
                    }
                }));
                String string3 = context.getString(R.string.ban_dialog_time_type_month);
                final lc.a aVar3 = this.b;
                arrayList.add(new uf.a(string3, new uf.a.a() { // from class: ja.g
                    public final void onClick() {
                        BanSelectReasonDialog.a.C٠٠١٦a.g(aVar3, banAnchorValues, i);
                    }
                }));
                c cVar = new c(context, (String) null, arrayList, context.getString(R.string.cancel), true);
                cVar.setCancelable(true);
                cVar.setCanceledOnTouchOutside(true);
                try {
                    cVar.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public static final class b implements e {
            final /* synthetic */ CommonSelectPopupDialog a;
            final /* synthetic */ lc.a b;

            b(CommonSelectPopupDialog commonSelectPopupDialog, lc.a aVar) {
                this.a = commonSelectPopupDialog;
                this.b = aVar;
            }

            public static final void e(lc.a aVar, String[] strArr, int i) {
                if (aVar != null) {
                    aVar.a(strArr[i], 1);
                }
            }

            public static final void f(lc.a aVar, String[] strArr, int i) {
                if (aVar != null) {
                    aVar.a(strArr[i], 2);
                }
            }

            public static final void g(lc.a aVar, String[] strArr, int i) {
                if (aVar != null) {
                    aVar.a(strArr[i], 4);
                }
            }

            @Override // lc.e
            public void a(final int i) {
                Context context = this.a.getContext();
                if (context == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(3);
                final String[] banUserValues = BanUserReasonEnum.Companion.getBanUserValues();
                String string = context.getString(R.string.ban_dialog_time_type_day);
                final lc.a aVar = this.b;
                arrayList.add(new uf.a(string, new uf.a.a() { // from class: ja.h
                    public final void onClick() {
                        BanSelectReasonDialog.a.b.e(aVar, banUserValues, i);
                    }
                }));
                String string2 = context.getString(R.string.ban_dialog_time_type_week);
                final lc.a aVar2 = this.b;
                arrayList.add(new uf.a(string2, new uf.a.a() { // from class: ja.i
                    public final void onClick() {
                        BanSelectReasonDialog.a.b.f(aVar2, banUserValues, i);
                    }
                }));
                String string3 = context.getString(R.string.ban_dialog_time_type_month);
                final lc.a aVar3 = this.b;
                arrayList.add(new uf.a(string3, new uf.a.a() { // from class: ja.j
                    public final void onClick() {
                        BanSelectReasonDialog.a.b.g(aVar3, banUserValues, i);
                    }
                }));
                c cVar = new c(context, (String) null, arrayList, context.getString(R.string.cancel), true);
                cVar.setCancelable(true);
                cVar.setCanceledOnTouchOutside(true);
                try {
                    cVar.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public /* synthetic */ a(k kVar) {
            this();
        }

        public final String a(Context context, int i) {
            r.h(context, "context");
            if (i == 1) {
                String string = context.getString(R.string.ban_type_account_hint);
                r.g(string, "getString(...)");
                return string;
            }
            if (i == 2) {
                String string2 = context.getString(R.string.ban_type_account_hint);
                r.g(string2, "getString(...)");
                return string2;
            }
            if (i == 3) {
                String string3 = context.getString(R.string.ban_type_upmic_hint);
                r.g(string3, "getString(...)");
                return string3;
            }
            if (i != 4) {
                return "";
            }
            String string4 = context.getString(R.string.ban_type_public_chat_hint);
            r.g(string4, "getString(...)");
            return string4;
        }

        public final CommonSelectPopupDialog b(lc.a aVar) {
            CommonSelectPopupDialog.a aVar2 = CommonSelectPopupDialog.f;
            CommonSelectPopupInfo commonSelectPopupInfo = new CommonSelectPopupInfo();
            commonSelectPopupInfo.setOkBtnText(e0.b(R.string.ensure));
            commonSelectPopupInfo.setCancelBtnText(e0.b(R.string.cancel));
            commonSelectPopupInfo.setItemIds(BanAnchorReasonEnum.Companion.getBanAnchorIds());
            commonSelectPopupInfo.setTitle(e0.b(R.string.outer_block_anchor));
            commonSelectPopupInfo.setMessage(e0.b(R.string.outer_block_anchor_reason));
            CommonSelectPopupDialog commonSelectPopupDialogA = aVar2.a(commonSelectPopupInfo);
            commonSelectPopupDialogA.W5(new C٠٠١٦a(commonSelectPopupDialogA, aVar));
            return commonSelectPopupDialogA;
        }

        public final CommonSelectPopupDialog c(lc.a aVar) {
            CommonSelectPopupDialog.a aVar2 = CommonSelectPopupDialog.f;
            CommonSelectPopupInfo commonSelectPopupInfo = new CommonSelectPopupInfo();
            commonSelectPopupInfo.setOkBtnText(e0.b(R.string.ensure));
            commonSelectPopupInfo.setCancelBtnText(e0.b(R.string.cancel));
            commonSelectPopupInfo.setItemIds(BanUserReasonEnum.Companion.getBanUserIds());
            commonSelectPopupInfo.setTitle(e0.b(R.string.outer_block_user));
            commonSelectPopupInfo.setMessage(e0.b(R.string.outer_block_anchor_reason));
            CommonSelectPopupDialog commonSelectPopupDialogA = aVar2.a(commonSelectPopupInfo);
            commonSelectPopupDialogA.W5(new b(commonSelectPopupDialogA, aVar));
            return commonSelectPopupDialogA;
        }

        private a() {
        }
    }
}