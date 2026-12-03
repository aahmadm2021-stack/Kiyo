package com.kiyo.mobile.room.avroom.adapter.multi;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import h9.h;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/MicroApplyInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class MultiMicroApplyAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter$a b;
    private final int a;

    static {
        MultiMicroApplyAdapter$a v0 = new MultiMicroApplyAdapter$a(0);
        MultiMicroApplyAdapter.b = v0;
    }

    public MultiMicroApplyAdapter() {
        super(0, 1, 0);
    }

    public MultiMicroApplyAdapter(int p0) {
        super(R.layout.layout_multi_micro_apply_list_item);
        this.a = p0;
    }

    public MultiMicroApplyAdapter(int p0, int p1, kotlin.jvm.internal.o p2) {
        if ((p1 & 1) != 0) {
        }
        super(1);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((MicroApplyInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            View v0 = p0.getView(R.id.iv_avatar);
            String v2 = p1.getAvatar();
            h.h(((ImageView) v0), v2, 1, 0, 0, 12, 0);
            int[] v3 = new int[]{R.id.tv_reject, R.id.tv_connect, R.id.tv_cancel};
            BaseViewHolder p0 = p0.addOnClickListener(v3);
            String v4 = p1.getNick();
            BaseViewHolder p0 = p0.setText(R.id.tv_nick, v4);
            if (this.a == 2) {
                boolean v3 = p1.isHasOperator();
                if (v3 == 0) {
                } else {
                }
                BaseViewHolder p0 = p0.setGone(R.id.tv_connect, 0);
                if (this.a == 2) {
                    boolean v1 = p1.isHasOperator();
                    if (v1 == 0) {
                    } else {
                    }
                    BaseViewHolder p0 = p0.setGone(R.id.tv_reject, 0);
                    if (this.a == 1) {
                        AvRoomDataManager v0 = AvRoomDataManager.get();
                        long v3 = p1.getUid();
                        boolean v0 = v0.isOwner(v3, 2);
                        if (v0 != 0) {
                        } else {
                        }
                        BaseViewHolder p0 = p0.setGone(R.id.tv_cancel, 0);
                        boolean v1 = p1.isAudioType();
                        BaseViewHolder p0 = p0.setGone(R.id.tv_audio_media, v1);
                        boolean v0 = p1.isAudioType();
                        BaseViewHolder p0 = p0.setGone(R.id.tv_video_media, (v0 ^ 1));
                        Resources v2 = this.mContext.getResources();
                        boolean p1 = p1.isAudioType();
                        if (p1 != 0) {
                        } else {
                        }
                        String p1 = v2.getString(R.string.video);
                        new Object[][1][0] = p1;
                        String p1 = this.mContext.getString(R.string.want_connect_micro, new Object[][1]);
                        p0.setText(R.id.tv_media, p1);
                    }
                }
            }
        }
    }

    public final void h(int p0) {
        List v0 = this.getData();
        t.c(v0);
        boolean v1 = ((Collection) v0).isEmpty();
        if ((v1 ^ 1) != 0) {
            if (p0 >= 0) {
                int v1 = v0.size();
                if (p0 < v1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(p0);
                    if (((MicroApplyInfo) v0) != 0) {
                        ((MicroApplyInfo) v0).setHasOperator(1);
                        this.setData(p0, ((MicroApplyInfo) v0));
                    }
                }
            }
        }
    }

    public final void i(int p0) {
        this.remove(p0);
    }

    // === Inner / Anonymous Class: MultiMicroApplyAdapter$a ===
    // Source file: SourceFile
    public final class MultiMicroApplyAdapter$a {
        private MultiMicroApplyAdapter$a() {
            super();
        }

        public MultiMicroApplyAdapter$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
