package com.kiyo.mobile.ui.home.adpater;

import android.view.View;
import android.widget.ImageView;
import androidx.core.content.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import h9.h;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/mission/Missions$CheckInMissions;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class SignInMissionAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public SignInMissionAdapter(java.util.List p0) {
        super(R.layout.item_sign_in_mission, p0);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((Missions$CheckInMissions) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.mission.Missions$CheckInMissions p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("+");
        int v2 = p1.getMcoinAmount();
        v0.append(v2);
        String v0 = v0.toString();
        BaseViewHolder v0 = p0.setText(R.id.tv_num_bg, v0);
        StringBuilder v3 = new StringBuilder();
        v3.append("+");
        int v1 = p1.getMcoinAmount();
        v3.append(v1);
        String v1 = v3.toString();
        BaseViewHolder v0 = v0.setText(R.id.tv_num, v1);
        boolean v4 = p1.isSignIn();
        if (v4 != 0) {
        } else {
        }
        int v1 = a.getColor(this.mContext, R.color.color_666666);
        BaseViewHolder v0 = v0.setTextColor(R.id.tv_day, v1);
        boolean v1 = p1.isSignIn();
        BaseViewHolder v0 = v0.setEnabled(R.id.tv_num, v1);
        boolean v1 = p1.isSignIn();
        if (v1 != 0) {
        } else {
        }
        BaseViewHolder v0 = v0.setAlpha(R.id.tv_num_bg, 1065353216);
        String v1 = p1.getMissionName();
        v0.setText(R.id.tv_day, v1);
        View p0 = p0.getView(R.id.iv_pic);
        String p1 = p1.getPicUrl();
        h.n(((ImageView) p0), p1);
    }

}