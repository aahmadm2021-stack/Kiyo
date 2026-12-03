package com.kiyo.mobile.room.avroom.adapter.level;

import a6.d;
import a6.e;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskItemInfo;
import kotlin.jvm.internal.t;
import kotlin.text.k;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/level/RoomLevelTaskItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomLevelTaskAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomLevelTaskAdapter() {
        super(R.layout.item_room_level_task);
    }

    public static boolean g(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = RoomLevelTaskAdapter.i(p0, p1);
        return p0;
    }

    private static final boolean i(android.view.View p0, android.view.MotionEvent p1) {
        return 1;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((RoomLevelTaskItemInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskItemInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        String v0 = p1.getTitle();
        t.e(v0, "getTitle(...)");
        Spanned v0 = this.k(v0);
        p0.setText(R.id.title, v0);
        View v0 = p0.getView(R.id.seek_bar);
        e v1 = new e();
        ((AppCompatSeekBar) v0).setOnTouchListener(v1);
        int v1 = p1.getPrecentageTotalProcess();
        ((AppCompatSeekBar) v0).setMax(v1);
        int v1 = p1.getPrecentageProcess();
        ((AppCompatSeekBar) v0).setProgress(v1);
        long v0 = p1.getProcess();
        long v2 = p1.getTotalProcess();
        StringBuilder v4 = new StringBuilder();
        v4.append(v0, v1);
        v4.append("/");
        v4.append(v2, v3);
        String v0 = v4.toString();
        p0.setText(R.id.tv_value, v0);
        int v0 = p1.getAction();
        if (v0 >= 0) {
            int p1 = p1.getAction();
            String p1 = this.j(p1);
            p0.setText(R.id.btn, p1);
            int[] p1 = new int[]{R.id.btn};
            p0.addOnClickListener(p1);
            p0.setVisible(R.id.btn, 1);
        } else {
            p0.setVisible(R.id.btn, 0);
        }
        int[] p1 = new int[]{R.id.rule};
        p0.addOnClickListener(p1);
    }

    public final String j(int p0) {
        if (p0 == 0) {
            String p0 = this.mContext.getString(R.string.room_level_tast_action_send_gift);
            t.e(p0, "getString(...)");
        } else {
            String p0 = this.mContext.getString(R.string.room_level_task_action_invite);
            t.e(p0, "getString(...)");
        }
        return p0;
    }

    public final android.text.Spanned k(String p0) {
        t.f(p0, "title");
        String v7 = k.z(p0, "{{", "<font color=\"#00DBF4\">", 0, 4, 0);
        String p0 = k.z(v7, "}}", "</font>", 0, 4, 0);
        if (Build$VERSION.SDK_INT >= 24) {
            Spanned p0 = d.a(p0, 63);
            t.e(p0, "fromHtml(...)");
            return p0;
        }
        Spanned p0 = Html.fromHtml(p0);
        t.e(p0, "fromHtml(...)");
        return p0;
    }

}