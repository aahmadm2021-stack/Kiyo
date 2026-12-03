package com.kiyo.mobile.room.avroom.adapter.func;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import h9.h;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import m9.a;
import wa.e;
import z5.a;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class RoomInviteAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private io.reactivex.disposables.b a;
    private com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter$a b;

    public RoomInviteAdapter() {
        super(R.layout.room_invite_list_item_layout);
    }

    public static void g(com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.i(p1);
    }

    private void i(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 == 0) {
            return;
        }
        int v0 = p0.getEvent();
        int v1 = p0.getEvent();
        if (v1 != 8) {
            int v1 = p0.getEvent();
            if (v1 != 6) {
                if (v0 != 35) {
                    int v1 = p0.getEvent();
                    if (v1 == 2) {
                    } else {
                        if (v0 == 34) {
                            this.l(p0);
                            List v0 = this.getData();
                            boolean v0 = a.a(v0);
                            if (v0 != 0) {
                                return;
                            }
                            List v0 = this.getData();
                            ListIterator v0 = v0.listIterator();
                            boolean v1 = v0.hasNext();
                            if (v1 != 0) {
                                Object v1 = v0.next();
                                if (((IMChatRoomMember) v1) == 0) { /* -> :cond_3d */ }
                                String v1 = ((IMChatRoomMember) v1).getAccount();
                                String v2 = p0.getAccount();
                                boolean v1 = Objects.equals(v1, v2);
                                if (v1 == 0) { /* -> :cond_3d */ }
                                v0.remove();
                                // loop back -> :goto_3d
                            }
                            this.notifyDataSetChanged();
                            if (this.b != 0) {
                                int v0 = this.getItemCount();
                                this.b.P(v0);
                            }
                        }
                    }
                }
            }
        }
    }

    private void l(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        String p0 = p0.getAccount();
        RoomQueueInfo p0 = v0.getRoomQueueMemberInfoByAccount(p0);
        if (p0 == 0) {
            return;
        }
        IMChatRoomMember p0 = p0.getChatRoomMember();
        if (p0 == 0) {
            return;
        }
        List v0 = this.getData();
        boolean v0 = a.b(v0);
        if (v0 != 0) {
            List v0 = this.getData();
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                String v1 = ((IMChatRoomMember) v1).getAccount();
                String v2 = p0.getAccount();
                boolean v1 = Objects.equals(v1, v2);
                if (v1 == 0) { /* -> :cond_28 */ }
                return;
            }
        }
        ArrayList v0 = new ArrayList(1);
        v0.add(p0);
        if (this.b != 0) {
            int v0 = this.getItemCount();
            this.b.P(v0);
        }
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((IMChatRoomMember) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        if (p1 == 0) {
            return;
        }
        int v0 = p1.getGender();
        if (v0 == 2) {
        } else {
        }
        p0.setImageResource(R.id.sex, R.drawable.icon_home_page_male);
        int v0 = p0.getAdapterPosition();
        int v1 = this.getItemCount();
        if (v0 != (v1 - 1)) {
        } else {
        }
        p0.setGone(R.id.view_line, 0);
        View v0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        int v4 = p1.getGender();
        h.g(((ImageView) v0), v1, 1, 100, v4);
        String p1 = p1.getNick();
        p0.setText(R.id.tv_member_name, p1);
    }

    public void j() {
        if (this.a != 0) {
            this.a.dispose();
            this.a = 0;
        }
    }

    public void k(com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter$a p0) {
        this.b = p0;
    }

    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView p0) {
        this.onAttachedToRecyclerView(p0);
        IMNetEaseManager p0 = IMNetEaseManager.get();
        PublishProcessor p0 = p0.getChatRoomEventObservable();
        a v0 = new a(this);
        b p0 = p0.m(v0);
        this.a = p0;
    }

    // === Inner / Anonymous Class: RoomInviteAdapter$a ===
    // Source file: SourceFile
    public abstract interface RoomInviteAdapter$a {
        public abstract void P(int p0);

    }
}
