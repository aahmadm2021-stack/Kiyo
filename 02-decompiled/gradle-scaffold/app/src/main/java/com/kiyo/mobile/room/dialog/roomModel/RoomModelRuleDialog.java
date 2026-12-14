package com.kiyo.mobile.room.dialog.roomModel;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import ih.g;
import io.reactivex.disposables.b;
import n9.f1;

public class RoomModelRuleDialog extends WebViewStatusDialog {
    private int n = 0;
    private f1 o = null;
    private b p = null;

    public /* synthetic */ void Y5() {
        if (getDialog() == null || !getDialog().isShowing() || isRemoving()) {
            return;
        }
        int roomMode = AvRoomDataManager.get().getCurrentRoomInfo() != null ? AvRoomDataManager.get().getCurrentRoomInfo().getRoomMode() : 0;
        int i = this.n;
        if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_PAIR) {
            if (roomMode != 3) {
                dismiss();
            }
        } else if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_DATE) {
            if (roomMode != 4) {
                dismiss();
            }
        } else if ((i == BaseUrl.ROOM_MODEL_RULE_TYPE_BIRTHDAY_GIFT || i == BaseUrl.ROOM_MODEL_RULE_TYPE_BIRTHDAY_BOX) && roomMode != 5) {
            dismiss();
        }
    }

    public /* synthetic */ void Z5(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() != 123) {
            return;
        }
        X5();
    }

    public static RoomModelRuleDialog a6(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("ruleType", i);
        RoomModelRuleDialog roomModelRuleDialog = new RoomModelRuleDialog();
        roomModelRuleDialog.setArguments(bundle);
        return roomModelRuleDialog;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void D5(Bundle bundle) {
        super.D5(bundle);
        int i = bundle.getInt("ruleType", 0);
        this.n = i;
        if (i == 0) {
            dismiss();
        }
        this.f = BaseUrl.getRoomModelRuleUrl(this.n);
        this.k = false;
        b6();
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void E5(View view, Bundle bundle) {
        super.E5(view, bundle);
        this.e.setBackgroundColor(0);
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected int G5() {
        return R.layout.layout_webview_bottom_sheet;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected int H5() {
        return 80;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected boolean J5() {
        return true;
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void L5(Window window) {
        super.L5(window);
        window.getAttributes().dimAmount = 0.0f;
    }

    public void W5(f1 f1Var) {
        this.o = f1Var;
    }

    public void X5() {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: n9.e1
            public final void run() {
                this.a.Y5();
            }
        });
    }

    public void b6() {
        String str;
        int i = this.n;
        if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            str = "click_room_mode_rule";
        } else if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_FREE_TIME) {
            str = "click_room_mode_free_time_rule";
        } else if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_EXTRA_TIME) {
            str = "click_room_mode_remaining_time_rule";
        } else if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_BIRTHDAY_BOX) {
            str = "click_birthday_mode_giftbox_rules";
        } else if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_PAIR) {
            str = "click_match_mode_rules_count";
        } else if (i == BaseUrl.ROOM_MODEL_RULE_TYPE_DATE) {
            str = "click_date_mode_rules";
        } else {
            str = i == BaseUrl.ROOM_MODEL_RULE_TYPE_BIRTHDAY_GIFT ? "click_birthday_mode_gift_rule" : "";
        }
        if (str.isEmpty()) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(str);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.p = IMNetEaseManager.get().getChatRoomEventObservable().t(new g() { // from class: n9.d1
            public final void accept(Object obj) {
                this.a.Z5((RoomEvent) obj);
            }
        });
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog, com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        LanguageUtils.a(this.a);
        b bVar = this.p;
        if (bVar != null) {
            bVar.dispose();
            this.p = null;
        }
        f1 f1Var = this.o;
        if (f1Var != null) {
            f1Var.a();
        }
    }
}