package com.kiyo.mobile.room.dialog.roomModel;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.roomModel.RoomModeMusicAdapter;
import com.kiyo.mobile.room.dialog.roomModel.RoomModeMusicListDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelMusicListBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.music.MusicDownloader;
import com.tongdaxing.xchat_core.manager.music.MusicFileManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.IPlayerDbCore;
import com.tongdaxing.xchat_core.player.IPlayerDbCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.room.presenter.RoomModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomModelView;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.http.ProgressInfo;
import com.tongdaxing.xchat_framework.http_image.http.RequestError;
import com.tongdaxing.xchat_framework.http_image.http.ResultInfo;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import eh.s;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import n9.j0;
import vh.l;

@lf.b(RoomModelPresenter.class)
public final class RoomModeMusicListDialog extends BaseMvpDialogFragment<IRoomModelView, RoomModelPresenter> implements IRoomModelView {
    private final e l = new e(new b(this));
    private RoomModeMusicAdapter m = new RoomModeMusicAdapter(0, 1, null);
    private final MediaPlayer n = new MediaPlayer();
    private final f o = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: n9.t
        public final Object invoke() {
            return RoomModeMusicListDialog.i6();
        }
    });
    private j0 p;
    private io.reactivex.disposables.b q;
    private int r;
    static final /* synthetic */ j[] t = {u.i(new PropertyReference1Impl(RoomModeMusicListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelMusicListBinding;", 0))};
    public static final a s = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModeMusicListDialog a() {
            return new RoomModeMusicListDialog();
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogLayoutRoomModelMusicListBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutRoomModelMusicListBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutRoomModelMusicListBinding");
        }
    }

    public static final void A6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final void c6() {
    }

    public static final q d6(Throwable th) {
        return q.a;
    }

    public static final void e6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final void f6(RoomModeMusicListDialog roomModeMusicListDialog) {
        roomModeMusicListDialog.m.setNewData(roomModeMusicListDialog.g6());
        if (CoreManager.getCore(IPlayerCore.class).getState() == 1) {
            RoomModeMusicAdapter roomModeMusicAdapter = roomModeMusicListDialog.m;
            LocalMusicInfo current = CoreManager.getCore(IPlayerCore.class).getCurrent();
            roomModeMusicAdapter.h(current != null ? current.getLocalId() : -1L);
        }
    }

    private final ArrayList g6() {
        return (ArrayList) this.o.getValue();
    }

    private final DialogLayoutRoomModelMusicListBinding h6() {
        return (DialogLayoutRoomModelMusicListBinding) this.l.c(this, t[0]);
    }

    public static final ArrayList i6() {
        return new ArrayList(0);
    }

    public static final q j6(RoomModeMusicListDialog roomModeMusicListDialog, RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() != 6 && roomEvent.getEvent() != 41 && roomEvent.getEvent() != 1 && roomEvent.getEvent() != 123) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                roomModeMusicListDialog.l6(roomEvent);
            }
        }
        return q.a;
    }

    public static final void k6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void l6(RoomEvent roomEvent) {
        if (roomEvent != null) {
            RoomEvent roomEvent2 = roomEvent.getEvent() == 0 ? null : roomEvent;
            if (roomEvent2 != null) {
                int event = roomEvent2.getEvent();
                if (event != 1) {
                    if (event == 6) {
                        dismiss();
                        return;
                    } else if (event != 41 && event != 123) {
                        return;
                    }
                }
                RoomInfo roomInfo = roomEvent.getRoomInfo();
                this.r = roomInfo != null ? roomInfo.getRoomMode() : 0;
                w6();
            }
        }
    }

    public static final void m6(RoomModeMusicListDialog roomModeMusicListDialog, View view) {
        j0 j0Var = roomModeMusicListDialog.p;
        if (j0Var != null) {
            j0Var.N1();
        }
        roomModeMusicListDialog.dismiss();
    }

    public static final void n6(final RoomModeMusicListDialog roomModeMusicListDialog, final BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        Object obj = baseQuickAdapter.getData().get(i);
        r.f(obj, "null cannot be cast to non-null type com.tongdaxing.xchat_core.player.bean.LocalMusicInfo");
        final LocalMusicInfo localMusicInfo = (LocalMusicInfo) obj;
        if (view.getId() == R.id.btn) {
            LocalMusicInfo current = CoreManager.getCore(IPlayerCore.class).getCurrent();
            if (current != null && current.getLocalId() == localMusicInfo.getLocalId()) {
                int state = CoreManager.getCore(IPlayerCore.class).getState();
                if (state == 1) {
                    CoreManager.getCore(IPlayerCore.class).pause();
                    return;
                } else {
                    if (state != 2) {
                        return;
                    }
                    CoreManager.getCore(IPlayerCore.class).play((LocalMusicInfo) null);
                    return;
                }
            }
            if (localMusicInfo.isInPlayerList()) {
                CoreManager.getCore(IPlayerCore.class).play(localMusicInfo);
                return;
            }
            MusicDownloader musicDownloader = MusicDownloader.INSTANCE;
            if (musicDownloader.hasDownloadTask(localMusicInfo.getRemoteUri())) {
                ToastUtils.r(R.string.loading);
                return;
            }
            String remoteUri = localMusicInfo.getRemoteUri();
            r.g(remoteUri, "getRemoteUri(...)");
            musicDownloader.doRequestMusic(remoteUri, new vh.a() { // from class: n9.l
                public final Object invoke() {
                    return RoomModeMusicListDialog.o6();
                }
            }, new l() { // from class: n9.m
                public final Object invoke(Object obj2) {
                    return RoomModeMusicListDialog.p6(localMusicInfo, roomModeMusicListDialog, baseQuickAdapter, i, (ResultInfo) obj2);
                }
            }, new l() { // from class: n9.n
                public final Object invoke(Object obj2) {
                    return RoomModeMusicListDialog.t6((RequestError) obj2);
                }
            }, new l() { // from class: n9.o
                public final Object invoke(Object obj2) {
                    return RoomModeMusicListDialog.u6((ProgressInfo) obj2);
                }
            });
            baseQuickAdapter.notifyItemChanged(i);
        }
    }

    public static final q o6() {
        MusicFileManager.INSTANCE.startInterval();
        return q.a;
    }

    public static final q p6(LocalMusicInfo localMusicInfo, RoomModeMusicListDialog roomModeMusicListDialog, BaseQuickAdapter baseQuickAdapter, int i, ResultInfo resultInfo) {
        localMusicInfo.setLocalUri(resultInfo != null ? resultInfo.getResult() : null);
        localMusicInfo.setInPlayerList(true);
        try {
            roomModeMusicListDialog.n.setDataSource(localMusicInfo.getLocalUri());
            roomModeMusicListDialog.n.prepare();
            localMusicInfo.setDuration(roomModeMusicListDialog.n.getDuration());
        } catch (Exception unused) {
        } finally {
            roomModeMusicListDialog.n.reset();
        }
        baseQuickAdapter.notifyItemChanged(i);
        eh.a aVarReplaceRoomModeMusic = CoreManager.getCore(IPlayerDbCore.class).replaceRoomModeMusic(localMusicInfo);
        ih.a aVar = new ih.a() { // from class: n9.p
            public final void run() {
                RoomModeMusicListDialog.q6();
            }
        };
        final l lVar = new l() { // from class: n9.q
            public final Object invoke(Object obj) {
                return RoomModeMusicListDialog.r6((Throwable) obj);
            }
        };
        aVarReplaceRoomModeMusic.e(aVar, new ih.g() { // from class: n9.s
            public final void accept(Object obj) {
                RoomModeMusicListDialog.s6(lVar, obj);
            }
        });
        return q.a;
    }

    public static final void q6() {
    }

    public static final q r6(Throwable th) {
        return q.a;
    }

    public static final void s6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final q t6(RequestError requestError) {
        r.h(requestError, "it");
        return q.a;
    }

    public static final q u6(ProgressInfo progressInfo) {
        r.h(progressInfo, "it");
        return q.a;
    }

    public static final void v6(RoomModeMusicListDialog roomModeMusicListDialog, View view) {
        roomModeMusicListDialog.dismiss();
    }

    private final void w6() {
        s sVarI = CoreManager.getCore(IPlayerCore.class).requestRoomModeMusicInfos().i(gh.a.c());
        final l lVar = new l() { // from class: n9.u
            public final Object invoke(Object obj) {
                return RoomModeMusicListDialog.x6(this.a, (List) obj);
            }
        };
        ih.g gVar = new ih.g() { // from class: n9.v
            public final void accept(Object obj) {
                RoomModeMusicListDialog.y6(lVar, obj);
            }
        };
        final l lVar2 = new l() { // from class: n9.w
            public final Object invoke(Object obj) {
                return RoomModeMusicListDialog.z6((Throwable) obj);
            }
        };
        sVarI.k(gVar, new ih.g() { // from class: n9.x
            public final void accept(Object obj) {
                RoomModeMusicListDialog.A6(lVar2, obj);
            }
        });
    }

    public static final q x6(RoomModeMusicListDialog roomModeMusicListDialog, List list) {
        roomModeMusicListDialog.b6(list);
        return q.a;
    }

    public static final void y6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final q z6(Throwable th) {
        return q.a;
    }

    public final void a6(j0 j0Var) {
        r.h(j0Var, "delegate");
        this.p = j0Var;
    }

    public final void b6(List list) {
        if (list == null || list.isEmpty()) {
            dismiss();
            return;
        }
        g6().clear();
        ArrayList arrayList = new ArrayList(0);
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.u.x();
                }
                LocalMusicInfo localMusicInfo = (LocalMusicInfo) obj;
                if (localMusicInfo != null) {
                    long duration = localMusicInfo.getDuration();
                    try {
                        if (localMusicInfo.getDuration() == 0 && localMusicInfo.isInPlayerList()) {
                            this.n.setDataSource(localMusicInfo.getLocalUri());
                            this.n.prepare();
                            duration = this.n.getDuration();
                            LocalMusicInfo localMusicInfo2 = new LocalMusicInfo();
                            localMusicInfo2.setDuration(duration);
                            localMusicInfo2.setRemoteUri(localMusicInfo.getRemoteUri());
                            localMusicInfo2.setLocalUri(localMusicInfo.getLocalUri());
                            localMusicInfo2.setSongName(localMusicInfo.getSongName());
                            localMusicInfo2.setLocalId(localMusicInfo.getLocalId());
                            localMusicInfo2.setRoomMode(localMusicInfo.getRoomMode());
                            localMusicInfo2.setInPlayerList(localMusicInfo.isInPlayerList());
                            arrayList.add(localMusicInfo2);
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        this.n.reset();
                        throw th;
                    }
                    this.n.reset();
                    ArrayList arrayListG6 = g6();
                    LocalMusicInfo localMusicInfo3 = new LocalMusicInfo();
                    localMusicInfo3.setDuration(duration);
                    localMusicInfo3.setRemoteUri(localMusicInfo.getRemoteUri());
                    localMusicInfo3.setLocalUri(localMusicInfo.getLocalUri());
                    localMusicInfo3.setSongName(localMusicInfo.getSongName());
                    localMusicInfo3.setLocalId(localMusicInfo.getLocalId());
                    localMusicInfo3.setRoomMode(localMusicInfo.getRoomMode());
                    localMusicInfo3.setInPlayerList(localMusicInfo.isInPlayerList());
                    arrayListG6.add(localMusicInfo3);
                }
                i = i2;
            }
        }
        if (!arrayList.isEmpty()) {
            eh.a aVarReplaceAllRoomModeMusics = CoreManager.getCore(IPlayerDbCore.class).replaceAllRoomModeMusics(arrayList, false, false);
            ih.a aVar = new ih.a() { // from class: n9.h
                public final void run() {
                    RoomModeMusicListDialog.c6();
                }
            };
            final l lVar = new l() { // from class: n9.i
                public final Object invoke(Object obj2) {
                    return RoomModeMusicListDialog.d6((Throwable) obj2);
                }
            };
            aVarReplaceAllRoomModeMusics.e(aVar, new ih.g() { // from class: n9.j
                public final void accept(Object obj2) {
                    RoomModeMusicListDialog.e6(lVar, obj2);
                }
            });
        }
        arrayList.clear();
        ThreadUtil.runOnUiThread(new Runnable() { // from class: n9.k
            public final void run() {
                RoomModeMusicListDialog.f6(this.a);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.dialog_layout_room_model_music_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: n9.g
            public final Object invoke(Object obj) {
                return RoomModeMusicListDialog.j6(this.a, (RoomEvent) obj);
            }
        };
        this.q = chatRoomEventObservable.t(new ih.g() { // from class: n9.r
            public final void accept(Object obj) {
                RoomModeMusicListDialog.k6(lVar, obj);
            }
        });
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public void onDestroyView() {
        this.p = null;
        io.reactivex.disposables.b bVar = this.q;
        if (bVar != null) {
            if (bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
        this.q = null;
        try {
            this.n.release();
        } catch (Exception unused) {
        }
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IPlayerDbCoreClient.class)
    public final void onDownLoadPlayerList() {
        w6();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPause(LocalMusicInfo localMusicInfo) {
        this.m.h(localMusicInfo != null ? localMusicInfo.getLocalId() : -1L);
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPlaying(LocalMusicInfo localMusicInfo) {
        this.m.h(localMusicInfo != null ? localMusicInfo.getLocalId() : -1L);
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicStop() {
        this.m.h(-1L);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        h6().btnLocal.setOnClickListener(new View.OnClickListener() { // from class: n9.y
            public final void onClick(View view2) {
                RoomModeMusicListDialog.m6(this.a, view2);
            }
        });
        h6().blankClose.setOnClickListener(new View.OnClickListener() { // from class: n9.z
            public final void onClick(View view2) {
                RoomModeMusicListDialog.v6(this.a, view2);
            }
        });
        h6().rv.setLayoutManager(new LinearLayoutManager(getContext()));
        h6().rv.setAdapter(this.m);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.r = roomInfo != null ? roomInfo.getRoomMode() : 0;
        w6();
        this.m.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: n9.a0
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                RoomModeMusicListDialog.n6(this.a, baseQuickAdapter, view2, i);
            }
        });
    }
}