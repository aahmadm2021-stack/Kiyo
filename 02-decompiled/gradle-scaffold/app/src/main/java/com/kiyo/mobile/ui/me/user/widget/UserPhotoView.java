package com.kiyo.mobile.ui.me.user.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.callback.ItemDragAndSwipeCallback;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.me.user.adapter.UserPhotoAdapter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import io.realm.RealmList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.text.k;
import m9.a;

// Source file: SourceFile
public final class UserPhotoView extends androidx.recyclerview.widget.RecyclerView implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    static final kotlin.reflect.j[] g;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final kotlin.f b;
    private final kotlin.f c;
    private final kotlin.f d;
    private com.tongdaxing.xchat_core.bean.user.UserPhoto e;
    private int f;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(UserPhotoView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/me/user/widget/UserPhotoViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        UserPhotoView.g = new j[][1];
    }

    public UserPhotoView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public UserPhotoView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, UserPhotoView$userPhotoAdapter$2.INSTANCE);
        this.b = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, UserPhotoView$photos$2.INSTANCE);
        this.c = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, UserPhotoView$dragPhotoStr$2.INSTANCE);
        this.d = p1;
        int p2 = DisplayUtils.dip2px(p0, 1092616192);
        int p1 = DisplayUtils.dip2px(p0, 1092616192);
        this.setPadding(p2, 0, p1, 0);
        LinearLayoutManager p1 = new LinearLayoutManager(p0, 0, 0);
        this.setLayoutManager(p1);
        RecyclerView$ItemAnimator p0 = this.getItemAnimator();
        if ((p0 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        UserPhotoAdapter p0 = this.getUserPhotoAdapter();
        p0.setOnItemChildClickListener(this);
        UserPhotoAdapter p0 = this.getUserPhotoAdapter();
        this.setAdapter(p0);
        this.setClipToPadding(0);
        this.setHasFixedSize(1);
        this.setClipChildren(0);
    }

    public UserPhotoView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final StringBuilder a(com.kiyo.mobile.ui.me.user.widget.UserPhotoView p0) {
        StringBuilder p0 = p0.getDragPhotoStr();
        return p0;
    }

    public static final int b(com.kiyo.mobile.ui.me.user.widget.UserPhotoView p0) {
        return p0.f;
    }

    public static final void c(com.kiyo.mobile.ui.me.user.widget.UserPhotoView p0) {
        p0.g();
    }

    public static final void d(com.kiyo.mobile.ui.me.user.widget.UserPhotoView p0, int p1) {
        p0.f = p1;
    }

    private final void g() {
        ArrayList v0 = this.getPhotos();
        ArrayList v1 = new ArrayList();
        Iterator v0 = v0.iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v2 = v0.next();
            long v5 = ((UserPhoto) v2).getPid();
            if (Double.compare(v5, 0) > 0) {
                String v4 = ((UserPhoto) v2).getPhotoUrl();
                boolean v4 = StringUtils.isNotEmpty(v4);
                if (v4 != 0) {
                } else {
                }
                if (0 == 0) { /* -> :cond_d */ }
                v1.add(v2);
                // loop back -> :goto_d
                Iterator v0 = v1.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    StringBuilder v2 = this.getDragPhotoStr();
                    long v4 = ((UserPhoto) v1).getPid();
                    StringBuilder v1 = new StringBuilder();
                    v1.append(v4, Double.compare(v5, 0));
                    v1.append(",");
                    String v1 = v1.toString();
                    v2.append(v1);
                    // loop back -> :goto_3b
                }
                StringBuilder v0 = this.getDragPhotoStr();
                StringBuilder v1 = this.getDragPhotoStr();
                int v1 = v1.length();
                StringBuilder v0 = v0.deleteCharAt((v1 - 0));
                String v0 = v0.toString();
                t.e(v0, "toString(...)");
                f v1 = this.get_delegate();
                if (v1 != 0) {
                    v1.I(v0);
                }
            }
        }
    }

    private final StringBuilder getDragPhotoStr() {
        Object v0 = this.d.getValue();
        return ((StringBuilder) v0);
    }

    // Signature: ()Ljava/util/ArrayList<Lcom/tongdaxing/xchat_core/bean/user/UserPhoto;>;
    private final java.util.ArrayList getPhotos() {
        Object v0 = this.c.getValue();
        return ((ArrayList) v0);
    }

    private final com.kiyo.mobile.ui.me.user.adapter.UserPhotoAdapter getUserPhotoAdapter() {
        Object v0 = this.b.getValue();
        return ((UserPhotoAdapter) v0);
    }

    private final com.kiyo.mobile.ui.me.user.widget.f get_delegate() {
        Object v0 = this.a.a(this, UserPhotoView.g[0]);
        return ((f) v0);
    }

    private final void set_delegate(com.kiyo.mobile.ui.me.user.widget.f p0) {
        this.a.b(this, UserPhotoView.g[0], p0);
    }

    public final void e(com.kiyo.mobile.ui.me.user.widget.f p0) {
        this.set_delegate(p0);
    }

    public final void f() {
        this.e = 0;
    }

    public final com.tongdaxing.xchat_core.bean.user.UserPhoto getSelectUserPhoto() {
        return this.e;
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        UserPhotoAdapter v0 = this.getUserPhotoAdapter();
        v0.setOnItemDragListener(0);
        UserPhotoAdapter v0 = this.getUserPhotoAdapter();
        v0.setOnItemClickListener(0);
        UserPhotoAdapter v0 = this.getUserPhotoAdapter();
        List v0 = v0.getData();
        v0.clear();
        ArrayList v0 = this.getPhotos();
        v0.clear();
        this.f();
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        ArrayList p0 = this.getPhotos();
        boolean p0 = a.a(p0);
        if (p0 != 0) {
            return;
        }
        ArrayList p0 = this.getPhotos();
        Object p0 = p0.get(p2);
        if (p1 != 0) {
            int p1 = p1.getId();
            if (p1 == R.id.dt_add_photo) {
            }
        }
        if (1 != 0) {
            f p0 = this.get_delegate();
            if (p0 != 0) {
                p0.g();
                this.e = p0;
                f p0 = this.get_delegate();
                if (p0 != 0) {
                    p0.V();
                }
            }
        }
    }

    public final void setupUserPhotoView(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        ArrayList v0 = this.getPhotos();
        v0.clear();
        if (p0 != 0) {
            ArrayList v3 = this.getPhotos();
            UserPhoto v4 = new UserPhoto(-2, v2, "");
            v3.add(v4);
            RealmList v0 = p0.getPrivatePhoto();
            boolean v0 = a.b(v0);
            if (v0 != 0) {
                RealmList v0 = p0.getPrivatePhoto();
                int v0 = v0.size();
                if (v0 > 5) {
                    ArrayList v0 = this.getPhotos();
                    RealmList p0 = p0.getPrivatePhoto();
                    List p0 = p0.subList(0, 5);
                    v0.addAll(((Collection) p0));
                } else {
                    ArrayList v0 = this.getPhotos();
                    RealmList p0 = ((Collection) p0).getPrivatePhoto();
                    v0.addAll(p0);
                    ArrayList p0 = this.getPhotos();
                    UserPhoto v3 = new UserPhoto(5, 0, v0);
                    p0.add(v3);
                }
            }
            UserPhotoAdapter p0 = this.getUserPhotoAdapter();
            ArrayList v0 = this.getPhotos();
            p0.setNewData(v0);
            UserPhotoAdapter p0 = this.getUserPhotoAdapter();
            boolean p0 = p0.isItemDraggable();
            if (p0 == 0) {
                UserPhotoAdapter v0 = this.getUserPhotoAdapter();
                UserPhotoView$b v1 = new UserPhotoView$b(v0);
                ItemTouchHelper p0 = new ItemTouchHelper(v1);
                p0.attachToRecyclerView(this);
                UserPhotoAdapter v0 = this.getUserPhotoAdapter();
                v0.enableDragItem(p0, R.id.item_photo_avatar_iv);
                UserPhotoAdapter p0 = this.getUserPhotoAdapter();
                UserPhotoView$a v0 = new UserPhotoView$a(this);
                p0.setOnItemDragListener(v0);
            }
        }
    }

    // === Inner / Anonymous Class: UserPhotoView$a ===
    // Source file: SourceFile
    public final class UserPhotoView$a implements com.chad.library.adapter.base.listener.OnItemDragListener {
        final com.kiyo.mobile.ui.me.user.widget.UserPhotoView a;

        UserPhotoView$a(com.kiyo.mobile.ui.me.user.widget.UserPhotoView p0) {
            this.a = p0;
            super();
        }

        public void onItemDragEnd(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
            StringBuilder p0 = new StringBuilder();
            p0.append("onItemDragEnd >> position ");
            p0.append(p1);
            String p0 = p0.toString();
            LogUtil.d("UserPhotoView", p0);
            int p0 = UserPhotoView.b(this.a);
            if (p0 > 0) {
                if (p1 > 0) {
                    int p0 = UserPhotoView.b(this.a);
                    if (p0 == p1) {
                    } else {
                        StringBuilder p0 = UserPhotoView.a(this.a);
                        k.i(p0);
                        UserPhotoView.c(this.a);
                    }
                }
            }
        }

        public void onItemDragMoving(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2, int p3) {
            StringBuilder p0 = new StringBuilder();
            p0.append("onItemDragMoving >> from ");
            p0.append(p1);
            p0.append(" :: to ");
            p0.append(p3);
            String p0 = p0.toString();
            LogUtil.d("UserPhotoView", p0);
        }

        public void onItemDragStart(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
            StringBuilder p0 = new StringBuilder();
            p0.append("onItemDragStart >> position ");
            p0.append(p1);
            String p0 = p0.toString();
            LogUtil.d("UserPhotoView", p0);
            UserPhotoView.d(this.a, p1);
        }

    }

    // === Inner / Anonymous Class: UserPhotoView$b ===
    // Source file: SourceFile
    public final class UserPhotoView$b extends com.chad.library.adapter.base.callback.ItemDragAndSwipeCallback {
        UserPhotoView$b(com.kiyo.mobile.ui.me.user.adapter.UserPhotoAdapter p0) {
            super(p0);
        }

        public int getMovementFlags(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1) {
            t.f(p0, "recyclerView");
            t.f(p1, "viewHolder");
            int v0 = p1.getAdapterPosition();
            if (v0 == 0) {
                int p0 = ItemTouchHelper$Callback.makeMovementFlags(0, 0);
                return p0;
            }
            int p0 = this.getMovementFlags(p0, p1);
            return p0;
        }

        public boolean onMove(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2) {
            t.f(p0, "recyclerView");
            t.f(p1, "source");
            t.f(p2, "target");
            int v0 = p2.getAdapterPosition();
            if (v0 == 0) {
                return 0;
            }
            boolean p0 = this.onMove(0, p1, p2);
            return p0;
        }

    }
}
