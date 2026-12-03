package com.kiyo.mobile.room.avroom.dialog.contribute;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.multi.RoomContributeRankListAdapter;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.room.presenter.video.b;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/multi/RoomContributeRankListAdapter;Lcom/kiyo/mobile/room/presenter/video/c;Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;>;Lcom/kiyo/mobile/room/presenter/video/c;
@b("Lcom/kiyo/mobile/room/presenter/video/PkViewPresenter;")
public final class RoomContributeListDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.c {
    public static final com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog$a p;
    private String m;
    private String n;
    private boolean o;

    static {
        RoomContributeListDialog$a v0 = new RoomContributeListDialog$a(0);
        RoomContributeListDialog.p = v0;
    }

    public RoomContributeListDialog() {
        super();
        this.m = "";
        this.n = "";
    }

    public static final com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog u4(String p0, String p1) {
        RoomContributeListDialog p0 = RoomContributeListDialog.p.a(p0, p1);
        return p0;
    }

    public void D1(java.util.List p0, long p1, long p2) {
        b.b(this, p0, p1, p2, p3, p4);
    }

    public void K(java.util.List p0) {
        b.c(this, p0);
    }

    protected void R3(android.os.Bundle p0) {
        t.f(p0, "arguments");
        boolean v0 = p0.getBoolean("IS_MULTI", 0);
        this.o = v0;
        String v0 = p0.getString("QUERY_UID", "");
        t.e(v0, "getString(...)");
        this.n = v0;
        String p0 = p0.getString("ROOM_ID", "");
        t.e(p0, "getString(...)");
        this.m = p0;
    }

    public void S(java.util.List p0) {
        b.e(this, p0);
    }

    protected int W3() {
        return R.layout.dialog_layout_room_contribute_list;
    }

    protected int X3() {
        return 80;
    }

    protected boolean Z3() {
        return 1;
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        RoomContributeRankListAdapter v0 = this.t4();
        return v0;
    }

    public void j(java.util.ArrayList p0) {
        b.d(this, p0);
    }

    protected void j4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((PkViewPresenter) v0).a(v1, this.o, this.m, this.n);
    }

    protected void l4() {
        ((RoomContributeRankListAdapter) this.h).setOnItemClickListener(this);
        ((RoomContributeRankListAdapter) this.h).setOnItemChildClickListener(this);
    }

    protected void o4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((PkViewPresenter) v0).a(v1, this.o, this.m, this.n);
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((RoomContributeRankListAdapter) this.h).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((RankItemInfo) p0) != 0) {
                        boolean p1 = ((RankItemInfo) p0).isRoomOpenFlag();
                        if (p1 != 0) {
                            t.e(this.d, "mContext");
                            long v1 = ((RankItemInfo) p0).getUid();
                            int v3 = ((RankItemInfo) p0).getLivingRoomType();
                            String v4 = ((RankItemInfo) p0).getAvatar();
                            p.n(this.d, v1, v2, v3, v4, 0, 0, 48, 0);
                        } else {
                            t.e(this.d, "mContext");
                            long v1 = ((RankItemInfo) p0).getUid();
                            UserInfoActivity.l.a(this.d, v1, v2);
                        }
                    }
                }
            }
        }
    }

    public void p4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.h4();
        ((PkViewPresenter) v0).a(v1, this.o, this.m, this.n);
    }

    protected com.kiyo.mobile.room.avroom.adapter.multi.RoomContributeRankListAdapter t4() {
        RoomContributeRankListAdapter v0 = new RoomContributeRankListAdapter();
        return v0;
    }

    public void x(java.util.List p0) {
        this.c4(p0);
    }

    // === Inner / Anonymous Class: RoomContributeListDialog$a ===
    // Source file: SourceFile
    public final class RoomContributeListDialog$a {
        private RoomContributeListDialog$a() {
            super();
        }

        public RoomContributeListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog a(String p0, String p1) {
            if (p0 != 0) {
                int v1 = p0.length();
                if (v1 > 0) {
                } else {
                }
                if (0 != 0) {
                    boolean v1 = t.a(p0, "0");
                    if (v1 == 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        Bundle v0 = new Bundle();
                        RoomContributeListDialog v1 = new RoomContributeListDialog();
                        AvRoomDataManager v2 = AvRoomDataManager.get();
                        boolean v2 = v2.isMultiVideoRoom();
                        v0.putBoolean("IS_MULTI", v2);
                        v0.putString("QUERY_UID", p1);
                        v0.putString("ROOM_ID", 0);
                        v1.setArguments(v0);
                    }
                    return v1;
                }
            }
        }

    }
}
