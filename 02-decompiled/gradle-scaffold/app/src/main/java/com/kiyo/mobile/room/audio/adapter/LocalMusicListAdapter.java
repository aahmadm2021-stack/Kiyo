package com.kiyo.mobile.room.audio.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/player/bean/LocalMusicInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class LocalMusicListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public LocalMusicListAdapter() {
        super(R.layout.activity_local_music_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((LocalMusicInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            View v0 = p0.getView(R.id.music_name);
            String v1 = p1.getSongName();
            ((AppCompatTextView) v0).setText(v1);
            View v0 = p0.getView(R.id.tv_duration);
            long v1 = p1.getDuration();
            String v1 = TimeUtils.getFormatTimeString(v1, v2, "min:sec");
            ((AppCompatTextView) v0).setText(v1);
            View v0 = p0.getView(R.id.artist_name);
            String v1 = p1.getArtistNames();
            ((AppCompatTextView) v0).setText(v1);
            boolean v0 = p1.isInPlayerList();
            p0.setGone(R.id.add_btn, (v0 ^ 1));
            boolean p1 = p1.isInPlayerList();
            p0.setGone(R.id.ok_btn, p1);
            int[] p1 = new int[]{R.id.add_btn};
            p0.addOnClickListener(p1);
        }
    }

}