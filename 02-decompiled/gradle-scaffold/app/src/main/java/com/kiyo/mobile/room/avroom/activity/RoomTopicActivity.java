package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.AppToolBar$a;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.RoomTopicActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.RoomTopicEditBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import lf.b;

@b(RoomSettingsPresenter.class)
public final class RoomTopicActivity extends BaseMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView {
    public static final a f = new a(null);
    private RoomTopicEditBinding a;
    private RoomInfo b;
    private String c;
    private String d;
    private String e;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RoomTopicActivity.class));
        }

        private a() {
        }
    }

    private final void initiate() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.b = currentRoomInfo;
        RoomTopicEditBinding roomTopicEditBinding = null;
        this.c = currentRoomInfo != null ? currentRoomInfo.getTitle() : null;
        RoomInfo roomInfo = this.b;
        this.d = roomInfo != null ? roomInfo.getRoomDesc() : null;
        RoomInfo roomInfo2 = this.b;
        this.e = roomInfo2 != null ? roomInfo2.getRoomNotice() : null;
        RoomTopicEditBinding roomTopicEditBinding2 = this.a;
        if (roomTopicEditBinding2 == null) {
            r.z("_binding");
            roomTopicEditBinding2 = null;
        }
        AppCompatEditText appCompatEditText = roomTopicEditBinding2.edtTopicContent;
        CharSequence charSequence = this.e;
        if (charSequence == null) {
            charSequence = "";
        }
        appCompatEditText.setText(charSequence);
        RoomTopicEditBinding roomTopicEditBinding3 = this.a;
        if (roomTopicEditBinding3 == null) {
            r.z("_binding");
            roomTopicEditBinding3 = null;
        }
        AppCompatEditText appCompatEditText2 = roomTopicEditBinding3.etTopicTitle;
        CharSequence charSequence2 = this.d;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        appCompatEditText2.setText(charSequence2);
        RoomTopicEditBinding roomTopicEditBinding4 = this.a;
        if (roomTopicEditBinding4 == null) {
            r.z("_binding");
            roomTopicEditBinding4 = null;
        }
        AppCompatEditText appCompatEditText3 = roomTopicEditBinding4.etRoomName;
        CharSequence charSequence3 = this.c;
        appCompatEditText3.setText(charSequence3 != null ? charSequence3 : "");
        RoomTopicEditBinding roomTopicEditBinding5 = this.a;
        if (roomTopicEditBinding5 == null) {
            r.z("_binding");
        } else {
            roomTopicEditBinding = roomTopicEditBinding5;
        }
        roomTopicEditBinding.toolbar.setOnLeftImgBtnClickListener(new AppToolBar$a() { // from class: i7.v0
            @Override // com.juxiao.androidx.widget.AppToolBar$a
            public final void a() {
                RoomTopicActivity.l1(this.a);
            }
        });
    }

    public static final void l1(RoomTopicActivity roomTopicActivity) {
        roomTopicActivity.hideIME();
        roomTopicActivity.finish();
    }

    private final void m1() {
        RoomTopicEditBinding roomTopicEditBinding = this.a;
        if (roomTopicEditBinding == null) {
            r.z("_binding");
            roomTopicEditBinding = null;
        }
        roomTopicEditBinding.toolbar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: i7.w0
            public final void a() {
                RoomTopicActivity.n1(this.a);
            }
        });
    }

    public static final void n1(RoomTopicActivity roomTopicActivity) {
        RoomInfo roomInfo = roomTopicActivity.b;
        if (roomInfo != null) {
            roomTopicActivity.r1(roomInfo);
        } else {
            roomTopicActivity.toast("Room info is null or error.");
        }
    }

    private final void r1(RoomInfo roomInfo) {
        RoomTopicEditBinding roomTopicEditBinding = this.a;
        RoomTopicEditBinding roomTopicEditBinding2 = null;
        if (roomTopicEditBinding == null) {
            r.z("_binding");
            roomTopicEditBinding = null;
        }
        String string = q.c1(String.valueOf(roomTopicEditBinding.etRoomName.getText())).toString();
        RoomTopicEditBinding roomTopicEditBinding3 = this.a;
        if (roomTopicEditBinding3 == null) {
            r.z("_binding");
            roomTopicEditBinding3 = null;
        }
        String string2 = q.c1(String.valueOf(roomTopicEditBinding3.etTopicTitle.getText())).toString();
        RoomTopicEditBinding roomTopicEditBinding4 = this.a;
        if (roomTopicEditBinding4 == null) {
            r.z("_binding");
        } else {
            roomTopicEditBinding2 = roomTopicEditBinding4;
        }
        String string3 = q.c1(String.valueOf(roomTopicEditBinding2.edtTopicContent.getText())).toString();
        if (r.c(string, this.c) && r.c(string2, this.d) && r.c(string3, this.e)) {
            toast(R.string.room_setting_no_change);
            return;
        }
        hideIME();
        getDialogManager().D();
        getMvpPresenter().updateRoomTopic(roomInfo, string, string2, string3);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RoomTopicEditBinding roomTopicEditBindingInflate = RoomTopicEditBinding.inflate(getLayoutInflater());
        this.a = roomTopicEditBindingInflate;
        setContentView(roomTopicEditBindingInflate.getRoot());
        initiate();
        m1();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}