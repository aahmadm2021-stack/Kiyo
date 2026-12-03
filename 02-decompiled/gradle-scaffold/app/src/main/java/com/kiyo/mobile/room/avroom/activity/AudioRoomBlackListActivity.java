package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.adapter.audio.AudioRoomBlackAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomBlackPresenter;
import e9.b;
import f9.a;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/avroom/adapter/audio/AudioRoomBlackAdapter;Lcom/tongdaxing/xchat_core/room/view/IRoomBlackView;Lcom/tongdaxing/xchat_core/room/presenter/RoomBlackPresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomBlackView;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomBlackPresenter;")
public final class AudioRoomBlackListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.tongdaxing.xchat_core.room.view.IRoomBlackView {
    public static final com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity$a i;
    private int h;

    static {
        AudioRoomBlackListActivity$a v0 = new AudioRoomBlackListActivity$a(0);
        AudioRoomBlackListActivity.i = v0;
    }

    public AudioRoomBlackListActivity() {
        super();
    }

    public static void d2(com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AudioRoomBlackListActivity.k2(p0, p1);
    }

    private final void h2(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.black_will);
        String v2 = p0.getNick();
        String v3 = this.getString(R.string.black_list_remove_tip);
        StringBuilder v4 = new StringBuilder();
        v4.append(v1);
        v4.append(v2);
        v4.append(v3);
        String v1 = v4.toString();
        a v2 = new a(this, p0);
        v0.x(v1, 1, v2);
    }

    private static final void k2(com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "this$0");
        t.f(p1, "$roomMember");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            boolean v1 = v1.isRoomOwner();
            if (v1 != 0) {
                AbstractMvpPresenter p0 = p0.getMvpPresenter();
                long v0 = v0.getRoomId();
                String v0 = String.valueOf(v0, v1);
                String p1 = p1.getAccount();
                ((RoomBlackPresenter) p0).operateRoomBlackList(v0, p1, 0, 1);
            } else {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                boolean v1 = v1.isRoomAdmin();
                if (v1 != 0) {
                    AbstractMvpPresenter p0 = ((RoomBlackPresenter) p0).getMvpPresenter();
                    long v0 = v0.getRoomId();
                    String v0 = String.valueOf(v0, v1);
                    String p1 = p1.getAccount();
                    ((RoomBlackPresenter) p0).operateRoomBlackList(v0, p1, 0, 0);
                }
            }
        }
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        AudioRoomBlackAdapter v0 = this.f2();
        return v0;
    }

    protected void H1() {
        ((AudioRoomBlackAdapter) this.a).setOnItemClickListener(this);
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomBlackPresenter) v0).queryNormalListFromIm(this.h);
    }

    protected void P1(boolean p0) {
        if (p0 != 0) {
        } else {
            if (this.a != 0) {
                List p0 = ((AudioRoomBlackAdapter) this.a).getData();
                boolean p0 = a.a(p0);
                if (p0 != 0) {
                } else {
                    List p0 = ((AudioRoomBlackAdapter) this.a).getData();
                    int p0 = p0.size();
                }
            }
        }
        this.h = (p0 + 1);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((RoomBlackPresenter) p0).queryNormalListFromIm(this.h);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.black_list);
        t.e(v0, "getString(...)");
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.adapter.audio.AudioRoomBlackAdapter f2() {
        AudioRoomBlackAdapter v0 = new AudioRoomBlackAdapter();
        return v0;
    }

    public void makeBlackListSuccess(String p0, boolean p1) {
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            List v0 = ((AudioRoomBlackAdapter) this.a).getData();
            t.c(v0);
            boolean v1 = ((Collection) v0).isEmpty();
            if ((1 ^ v1) != 0) {
            } else {
            }
            if (0 != 0) {
                this.hideStatus();
                ListIterator v1 = 0.listIterator();
                boolean v2 = v1.hasNext();
                if (v2 != 0) {
                    Object v2 = v1.next();
                    String v2 = ((IMChatRoomMember) v2).getAccount();
                    boolean v2 = t.a(v2, p0);
                    if (v2 == 0) { /* -> :cond_34 */ }
                    v1.remove();
                    // loop back -> :goto_34
                }
                ((AudioRoomBlackAdapter) this.a).notifyDataSetChanged();
                boolean p0 = ((Collection) 0).isEmpty();
                if (p0 != 0) {
                    String p0 = this.getString(R.string.black_list_not_set);
                    this.showNoData(p0);
                }
            }
            if (v.a == 0) {
                String p0 = this.getString(R.string.black_list_not_set);
                this.showNoData(p0);
            }
            String p0 = this.getString(R.string.black_operate_success);
            this.toast(p0);
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((AudioRoomBlackAdapter) this.a).getData();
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
                    if (((IMChatRoomMember) p0) != 0) {
                        this.h2(((IMChatRoomMember) p0));
                    }
                }
            }
        }
    }

    public void onReloadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomBlackPresenter) v0).queryNormalListFromIm(this.h);
    }

    public void queryNormalListResult(java.util.List p0) {
        String v0 = this.getString(R.string.black_list_not_set);
        this.s1(p0, v0, R.mipmap.icon_black_list_empty);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: AudioRoomBlackListActivity$a ===
    // Source file: SourceFile
    public final class AudioRoomBlackListActivity$a {
        private AudioRoomBlackListActivity$a() {
            super();
        }

        public AudioRoomBlackListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, AudioRoomBlackListActivity.class);
            p0.startActivity(v0);
        }

    }
}
