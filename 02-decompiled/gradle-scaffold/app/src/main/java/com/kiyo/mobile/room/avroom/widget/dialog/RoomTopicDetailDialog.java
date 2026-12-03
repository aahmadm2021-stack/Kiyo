package com.kiyo.mobile.room.avroom.widget.dialog;

import android.view.Window;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogRoomTopicBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class RoomTopicDetailDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.widget.dialog.RoomTopicDetailDialog$a c;
    static final kotlin.reflect.j[] d;
    private final com.hi.dhl.binding.databind.b b;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomTopicDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogRoomTopicBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        RoomTopicDetailDialog.d = new j[][1];
        RoomTopicDetailDialog$a v0 = new RoomTopicDetailDialog$a(0);
        RoomTopicDetailDialog.c = v0;
    }

    public RoomTopicDetailDialog() {
        super();
        new b().<init>(DialogRoomTopicBinding.class, this, 0, 4, 0);
        this.b = new b();
    }

    private final com.tongdaxing.erban.databinding.DialogRoomTopicBinding a4() {
        ViewDataBinding v0 = this.b.f(this, RoomTopicDetailDialog.d[0]);
        return ((DialogRoomTopicBinding) v0);
    }

    protected int U3() {
        return R.layout.dialog_room_topic;
    }

    protected int V3() {
        return 17;
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-2, -2);
        }
    }

    protected void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        DialogRoomTopicBinding v1 = this.a4();
        if (v0 != 0) {
            String v2 = v0.getTitle();
            if (v2 != 0) {
            } else {
            }
            v1.tvRoomTitle.setText("");
            DialogRoomTopicBinding v1 = this.a4();
            if (v0 != 0) {
                String v2 = v0.getRoomNotice();
                if (v2 != 0) {
                } else {
                    String v2 = this.getString(R.string.has_no_room_content);
                }
                v1.tvTopicContent.setText(v2);
                DialogRoomTopicBinding v1 = this.a4();
                if (v0 != 0) {
                    String v0 = v0.getRoomDesc();
                    if (v0 != 0) {
                    } else {
                        String v0 = this.getString(R.string.has_no_room_topic);
                    }
                    v1.tvTopicTitle.setText(v0);
                }
            }
        }
    }

    // === Inner / Anonymous Class: RoomTopicDetailDialog$a ===
    // Source file: SourceFile
    public final class RoomTopicDetailDialog$a {
        private RoomTopicDetailDialog$a() {
            super();
        }

        public RoomTopicDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.widget.dialog.RoomTopicDetailDialog a() {
            RoomTopicDetailDialog v0 = new RoomTopicDetailDialog();
            return v0;
        }

    }
}
