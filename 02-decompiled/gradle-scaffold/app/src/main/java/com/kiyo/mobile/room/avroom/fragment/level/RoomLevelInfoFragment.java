package com.kiyo.mobile.room.avroom.fragment.level;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.hi.dhl.binding.databind.b;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelInfoBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionItemInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo;
import f8.d;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;
import vh.l;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: headwearFirst, headwearSecond, headwearThird
 */

public final class RoomLevelInfoFragment extends BaseMvpFragment<com.kiyo.mobile.room.presenter.base.a, BaseRoomDetailPresenter<com.kiyo.mobile.room.presenter.base.a>> implements com.kiyo.mobile.room.presenter.base.a {
    private final b a = new b(FragmentLayoutRoomLevelInfoBinding.class, this, (l) null, 4, (k) null);
    private final v b = new v();
    private RoomLevelInfo c;
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(RoomLevelInfoFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelInfoBinding;", 0)), u.f(new MutablePropertyReference1Impl(RoomLevelInfoFragment.class, "_infoDelegate", "get_infoDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelInfoFragmentDelegate;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelInfoFragment a(RoomLevelInfo roomLevelInfo) {
            r.h(roomLevelInfo, "data");
            RoomLevelInfoFragment roomLevelInfoFragment = new RoomLevelInfoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ROOM_LEVEL_INFO", roomLevelInfo);
            roomLevelInfoFragment.setArguments(bundle);
            return roomLevelInfoFragment;
        }

        private a() {
        }
    }

    private final FragmentLayoutRoomLevelInfoBinding G5() {
        return (FragmentLayoutRoomLevelInfoBinding) this.a.g(this, e[0]);
    }

    public static final void I5(RoomLevelInfoFragment roomLevelInfoFragment, View view) {
        d dVarH5 = roomLevelInfoFragment.H5();
        if (dVarH5 != null) {
            dVarH5.j();
        }
    }

    public static final void J5(RoomLevelInfoFragment roomLevelInfoFragment, View view) {
        d dVarH5 = roomLevelInfoFragment.H5();
        if (dVarH5 != null) {
            dVarH5.c();
        }
    }

    public static final boolean K5(View view, MotionEvent motionEvent) {
        return true;
    }

    public static /* synthetic */ void M5(RoomLevelInfoFragment roomLevelInfoFragment, int i, boolean z, String str, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = "";
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        roomLevelInfoFragment.L5(i, z, str, i2);
    }

    public final d H5() {
        return (d) this.b.a(this, e[1]);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public final void L5(int i, boolean z, String str, int i2) {
        View view;
        View view2;
        RecycledImageView recycledImageView = null;
        if (i == 1) {
            view = G5().headFirst;
        } else {
            if (i != 2) {
                if (i != 3) {
                    view2 = null;
                } else {
                    view = G5().headThird;
                }
                if (i != 1) {
                    recycledImageView = G5().headwearFirst;
                } else if (i != 2) {
                    recycledImageView = G5().headwearSecond;
                } else if (i == 3) {
                    recycledImageView = G5().headwearThird;
                }
                if (z) {
                    if (view2 != null) {
                        com.tongdaxing.erban.libcommon.ext.b.h(view2);
                    }
                    if (recycledImageView != null) {
                        com.tongdaxing.erban.libcommon.ext.b.h(recycledImageView);
                        return;
                    }
                    return;
                }
                if (view2 != null) {
                    com.tongdaxing.erban.libcommon.ext.b.l(view2);
                }
                if (recycledImageView != null) {
                    com.tongdaxing.erban.libcommon.ext.b.l(recycledImageView);
                }
                if (view2 != null) {
                    h.j(view2, str, true, 0, i2, 4, (Object) null);
                }
            }
            view = G5().headSecond;
        }
        view2 = view;
        if (i != 1) {
            recycledImageView = G5().headwearFirst;
        } else if (i != 2) {
            recycledImageView = G5().headwearSecond;
        } else if (i == 3) {
            recycledImageView = G5().headwearThird;
        }
        if (z) {
            if (view2 != null) {
                com.tongdaxing.erban.libcommon.ext.b.h(view2);
            }
            if (recycledImageView != null) {
                com.tongdaxing.erban.libcommon.ext.b.h(recycledImageView);
                return;
            }
            return;
        }
        if (view2 != null) {
            com.tongdaxing.erban.libcommon.ext.b.l(view2);
        }
        if (recycledImageView != null) {
            com.tongdaxing.erban.libcommon.ext.b.l(recycledImageView);
        }
        if (view2 != null) {
            h.j(view2, str, true, 0, i2, 4, (Object) null);
        }
    }

    public final void N5(d dVar) {
        this.b.b(this, e[1], dVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_layout_room_level_info;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    public void initiate() {
        RoomLevelContributionItemInfo roomLevelContributionItemInfo;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo2;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo3;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo4;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo5;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo6;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo7;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo8;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo9;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo10;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo11;
        RoomLevelContributionItemInfo roomLevelContributionItemInfo12;
        TextView textView = G5().title;
        RoomLevelInfo roomLevelInfo = this.c;
        RoomLevelInfo roomLevelInfo2 = null;
        if (roomLevelInfo == null) {
            r.z("data");
            roomLevelInfo = null;
        }
        CharSequence roomDesc = roomLevelInfo.getRoomDesc();
        if (roomDesc == null) {
            roomDesc = getString(R.string.has_no_room_topic);
            r.g(roomDesc, "getString(...)");
        } else {
            if (roomDesc.length() <= 0) {
                roomDesc = null;
            }
            if (roomDesc == null) {
                roomDesc = getString(R.string.has_no_room_topic);
                r.g(roomDesc, "getString(...)");
            }
        }
        textView.setText(roomDesc);
        TextView textView2 = G5().content;
        RoomLevelInfo roomLevelInfo3 = this.c;
        if (roomLevelInfo3 == null) {
            r.z("data");
            roomLevelInfo3 = null;
        }
        CharSequence roomNotice = roomLevelInfo3.getRoomNotice();
        if (roomNotice == null) {
            roomNotice = getString(R.string.has_no_room_content);
            r.g(roomNotice, "getString(...)");
        } else {
            if (roomNotice.length() <= 0) {
                roomNotice = null;
            }
            if (roomNotice == null) {
                roomNotice = getString(R.string.has_no_room_content);
                r.g(roomNotice, "getString(...)");
            }
        }
        textView2.setText(roomNotice);
        DrawableTextView drawableTextView = G5().tvLevel;
        RoomLevelInfo roomLevelInfo4 = this.c;
        if (roomLevelInfo4 == null) {
            r.z("data");
            roomLevelInfo4 = null;
        }
        drawableTextView.setText("LV." + roomLevelInfo4.getRoomLv());
        RecycledImageView recycledImageView = G5().icLevel;
        RoomLevelInfo roomLevelInfo5 = this.c;
        if (roomLevelInfo5 == null) {
            r.z("data");
            roomLevelInfo5 = null;
        }
        h.t(recycledImageView, roomLevelInfo5.getRoomLvIcon());
        TextView textView3 = G5().progressValue;
        RoomLevelInfo roomLevelInfo6 = this.c;
        if (roomLevelInfo6 == null) {
            r.z("data");
            roomLevelInfo6 = null;
        }
        int currentExp = roomLevelInfo6.getCurrentExp();
        RoomLevelInfo roomLevelInfo7 = this.c;
        if (roomLevelInfo7 == null) {
            r.z("data");
            roomLevelInfo7 = null;
        }
        textView3.setText(currentExp + "/" + roomLevelInfo7.getTotalExp());
        AppCompatSeekBar appCompatSeekBar = G5().seekBar;
        RoomLevelInfo roomLevelInfo8 = this.c;
        if (roomLevelInfo8 == null) {
            r.z("data");
            roomLevelInfo8 = null;
        }
        appCompatSeekBar.setMax(roomLevelInfo8.getTotalExp());
        AppCompatSeekBar appCompatSeekBar2 = G5().seekBar;
        RoomLevelInfo roomLevelInfo9 = this.c;
        if (roomLevelInfo9 == null) {
            r.z("data");
            roomLevelInfo9 = null;
        }
        appCompatSeekBar2.setMax(roomLevelInfo9.getTotalExp());
        RoomLevelInfo roomLevelInfo10 = this.c;
        if (roomLevelInfo10 == null) {
            r.z("data");
            roomLevelInfo10 = null;
        }
        appCompatSeekBar2.setProgress(roomLevelInfo10.getCurrentExp());
        G5().bgLevel.setOnClickListener(new View.OnClickListener() { // from class: f8.a
            public final void onClick(View view) {
                RoomLevelInfoFragment.I5(this.a, view);
            }
        });
        G5().bgRoomContribution.setOnClickListener(new View.OnClickListener() { // from class: f8.b
            public final void onClick(View view) {
                RoomLevelInfoFragment.J5(this.a, view);
            }
        });
        RoomLevelInfo roomLevelInfo11 = this.c;
        if (roomLevelInfo11 == null) {
            r.z("data");
            roomLevelInfo11 = null;
        }
        List rankVoList = roomLevelInfo11.getRankVoList();
        int gender = 0;
        int size = rankVoList != null ? rankVoList.size() : 0;
        if (size >= 3) {
            RoomLevelInfo roomLevelInfo12 = this.c;
            if (roomLevelInfo12 == null) {
                r.z("data");
                roomLevelInfo12 = null;
            }
            List rankVoList2 = roomLevelInfo12.getRankVoList();
            String avatar = (rankVoList2 == null || (roomLevelContributionItemInfo12 = (RoomLevelContributionItemInfo) rankVoList2.get(0)) == null) ? null : roomLevelContributionItemInfo12.getAvatar();
            RoomLevelInfo roomLevelInfo13 = this.c;
            if (roomLevelInfo13 == null) {
                r.z("data");
                roomLevelInfo13 = null;
            }
            List rankVoList3 = roomLevelInfo13.getRankVoList();
            L5(1, true, avatar, (rankVoList3 == null || (roomLevelContributionItemInfo11 = (RoomLevelContributionItemInfo) rankVoList3.get(0)) == null) ? 0 : roomLevelContributionItemInfo11.getGender());
            RoomLevelInfo roomLevelInfo14 = this.c;
            if (roomLevelInfo14 == null) {
                r.z("data");
                roomLevelInfo14 = null;
            }
            List rankVoList4 = roomLevelInfo14.getRankVoList();
            String avatar2 = (rankVoList4 == null || (roomLevelContributionItemInfo10 = (RoomLevelContributionItemInfo) rankVoList4.get(1)) == null) ? null : roomLevelContributionItemInfo10.getAvatar();
            RoomLevelInfo roomLevelInfo15 = this.c;
            if (roomLevelInfo15 == null) {
                r.z("data");
                roomLevelInfo15 = null;
            }
            List rankVoList5 = roomLevelInfo15.getRankVoList();
            L5(2, true, avatar2, (rankVoList5 == null || (roomLevelContributionItemInfo9 = (RoomLevelContributionItemInfo) rankVoList5.get(0)) == null) ? 0 : roomLevelContributionItemInfo9.getGender());
            RoomLevelInfo roomLevelInfo16 = this.c;
            if (roomLevelInfo16 == null) {
                r.z("data");
                roomLevelInfo16 = null;
            }
            List rankVoList6 = roomLevelInfo16.getRankVoList();
            String avatar3 = (rankVoList6 == null || (roomLevelContributionItemInfo8 = (RoomLevelContributionItemInfo) rankVoList6.get(2)) == null) ? null : roomLevelContributionItemInfo8.getAvatar();
            RoomLevelInfo roomLevelInfo17 = this.c;
            if (roomLevelInfo17 == null) {
                r.z("data");
            } else {
                roomLevelInfo2 = roomLevelInfo17;
            }
            List rankVoList7 = roomLevelInfo2.getRankVoList();
            if (rankVoList7 != null && (roomLevelContributionItemInfo7 = (RoomLevelContributionItemInfo) rankVoList7.get(0)) != null) {
                gender = roomLevelContributionItemInfo7.getGender();
            }
            L5(3, true, avatar3, gender);
            return;
        }
        if (size < 2) {
            if (size < 1) {
                M5(this, 1, false, null, 0, 12, null);
                M5(this, 2, false, null, 0, 12, null);
                M5(this, 3, false, null, 0, 12, null);
                return;
            }
            RoomLevelInfo roomLevelInfo18 = this.c;
            if (roomLevelInfo18 == null) {
                r.z("data");
                roomLevelInfo18 = null;
            }
            List rankVoList8 = roomLevelInfo18.getRankVoList();
            String avatar4 = (rankVoList8 == null || (roomLevelContributionItemInfo2 = (RoomLevelContributionItemInfo) rankVoList8.get(0)) == null) ? null : roomLevelContributionItemInfo2.getAvatar();
            RoomLevelInfo roomLevelInfo19 = this.c;
            if (roomLevelInfo19 == null) {
                r.z("data");
            } else {
                roomLevelInfo2 = roomLevelInfo19;
            }
            List rankVoList9 = roomLevelInfo2.getRankVoList();
            if (rankVoList9 != null && (roomLevelContributionItemInfo = (RoomLevelContributionItemInfo) rankVoList9.get(0)) != null) {
                gender = roomLevelContributionItemInfo.getGender();
            }
            L5(1, true, avatar4, gender);
            M5(this, 2, false, null, 0, 12, null);
            M5(this, 3, false, null, 0, 12, null);
            return;
        }
        RoomLevelInfo roomLevelInfo20 = this.c;
        if (roomLevelInfo20 == null) {
            r.z("data");
            roomLevelInfo20 = null;
        }
        List rankVoList10 = roomLevelInfo20.getRankVoList();
        String avatar5 = (rankVoList10 == null || (roomLevelContributionItemInfo6 = (RoomLevelContributionItemInfo) rankVoList10.get(0)) == null) ? null : roomLevelContributionItemInfo6.getAvatar();
        RoomLevelInfo roomLevelInfo21 = this.c;
        if (roomLevelInfo21 == null) {
            r.z("data");
            roomLevelInfo21 = null;
        }
        List rankVoList11 = roomLevelInfo21.getRankVoList();
        L5(1, true, avatar5, (rankVoList11 == null || (roomLevelContributionItemInfo5 = (RoomLevelContributionItemInfo) rankVoList11.get(0)) == null) ? 0 : roomLevelContributionItemInfo5.getGender());
        RoomLevelInfo roomLevelInfo22 = this.c;
        if (roomLevelInfo22 == null) {
            r.z("data");
            roomLevelInfo22 = null;
        }
        List rankVoList12 = roomLevelInfo22.getRankVoList();
        String avatar6 = (rankVoList12 == null || (roomLevelContributionItemInfo4 = (RoomLevelContributionItemInfo) rankVoList12.get(1)) == null) ? null : roomLevelContributionItemInfo4.getAvatar();
        RoomLevelInfo roomLevelInfo23 = this.c;
        if (roomLevelInfo23 == null) {
            r.z("data");
        } else {
            roomLevelInfo2 = roomLevelInfo23;
        }
        List rankVoList13 = roomLevelInfo2.getRankVoList();
        if (rankVoList13 != null && (roomLevelContributionItemInfo3 = (RoomLevelContributionItemInfo) rankVoList13.get(0)) != null) {
            gender = roomLevelContributionItemInfo3.getGender();
        }
        L5(2, true, avatar6, gender);
        M5(this, 3, false, null, 0, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        RoomLevelInfo roomLevelInfo;
        if (bundle == null || (roomLevelInfo = (RoomLevelInfo) bundle.getParcelable("ROOM_LEVEL_INFO")) == null) {
            roomLevelInfo = new RoomLevelInfo();
        }
        this.c = roomLevelInfo;
    }

    public void onSetListener() {
        G5().seekBar.setOnTouchListener(new View.OnTouchListener() { // from class: f8.c
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RoomLevelInfoFragment.K5(view, motionEvent);
            }
        });
    }
}