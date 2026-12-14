package com.kiyo.mobile.room.avroom.widget.dialog;

import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogRoomTopicBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.jvm.internal.PropertyReference1Impl;

public final class RoomTopicDetailDialog extends BaseCustomDialogFragment {
    private final com.hi.dhl.binding.databind.b b = new com.hi.dhl.binding.databind.b(DialogRoomTopicBinding.class, this, (vh.l) null, 4, (kotlin.jvm.internal.k) null);
    static final /* synthetic */ kotlin.reflect.j[] d = {kotlin.jvm.internal.u.i(new PropertyReference1Impl(RoomTopicDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogRoomTopicBinding;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomTopicDetailDialog a() {
            return new RoomTopicDetailDialog();
        }

        private a() {
        }
    }

    private final DialogRoomTopicBinding P5() {
        return (DialogRoomTopicBinding) this.b.g(this, d[0]);
    }

    protected int J5() {
        return R.layout.dialog_room_topic;
    }

    protected int K5() {
        return 17;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    protected void initiate() {
        String title;
        String string;
        String string2;
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        AppCompatTextView appCompatTextView = P5().tvRoomTitle;
        if (roomInfo == null || (title = roomInfo.getTitle()) == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = P5().tvTopicContent;
        if (roomInfo == null || (string = roomInfo.getRoomNotice()) == null) {
            string = getString(R.string.has_no_room_content);
            kotlin.jvm.internal.r.g(string, "getString(...)");
        }
        appCompatTextView2.setText(string);
        AppCompatTextView appCompatTextView3 = P5().tvTopicTitle;
        if (roomInfo == null || (string2 = roomInfo.getRoomDesc()) == null) {
            string2 = getString(R.string.has_no_room_topic);
            kotlin.jvm.internal.r.g(string2, "getString(...)");
        }
        appCompatTextView3.setText(string2);
    }
}