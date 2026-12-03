package com.kiyo.mobile.room.audio.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/player/bean/LocalMusicInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class MusicPlayerListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public MusicPlayerListAdapter() {
        super(R.layout.activity_add_music_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((LocalMusicInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
            LocalMusicInfo v0 = ((IPlayerCore) v0).getCurrent();
            View v1 = p0.getView(R.id.music_name);
            String v2 = p1.getSongName();
            ((AppCompatTextView) v1).setText(v2);
            if (v0 != 0) {
                long v4 = v0.getLocalId();
                long v6 = p1.getLocalId();
                if (Double.compare(v4, v6) == 0) {
                }
            }
            if (1 != 0) {
            } else {
            }
            int v0 = a.getColor(this.mContext, R.color.white);
            ((AppCompatTextView) v1).setTextColor(v0);
            View v0 = p0.getView(R.id.tv_duration);
            long v1 = p1.getDuration();
            String v1 = TimeUtils.getFormatTimeString(v1, this.mContext, "min:sec");
            ((AppCompatTextView) v0).setText(v1);
            View v0 = p0.getView(R.id.artist_name);
            String p1 = p1.getArtistNames();
            ((AppCompatTextView) v0).setText(p1);
            int[] p1 = new int[]{R.id.delete_btn};
            p0.addOnClickListener(p1);
        }
    }

}