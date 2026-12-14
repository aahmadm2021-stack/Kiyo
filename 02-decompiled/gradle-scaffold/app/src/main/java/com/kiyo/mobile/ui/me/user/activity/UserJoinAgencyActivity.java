package com.kiyo.mobile.ui.me.user.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.presenter.IPersonalChatView;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.tongdaxing.erban.databinding.ActivityUserJoinAgencyBinding;
import com.tongdaxing.xchat_core.bean.user.AnchorTagInfo;
import java.util.List;
import java.util.Set;
import kotlin.collections.u;
import kotlin.jvm.internal.r;

@lf.b(PersonalChatPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 */
public final class UserJoinAgencyActivity extends BaseMvpActivity<IPersonalChatView, PersonalChatPresenter> implements IPersonalChatView {
    public static final a d = new a(null);
    private ActivityUserJoinAgencyBinding a;
    private String b = "";
    private List c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends com.juxiao.androidx.international.widget.tags.a {
        final /* synthetic */ UserJoinAgencyActivity d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, UserJoinAgencyActivity userJoinAgencyActivity) {
            super(list);
            this.d = userJoinAgencyActivity;
        }

        @Override // com.juxiao.androidx.international.widget.tags.a
        public View d(k6.a aVar, int i, AnchorTagInfo anchorTagInfo) {
            LayoutInflater layoutInflater = this.d.getLayoutInflater();
            ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = this.d.a;
            if (activityUserJoinAgencyBinding == null) {
                r.z("_binding");
                activityUserJoinAgencyBinding = null;
            }
            AppCompatTextView appCompatTextViewInflate = layoutInflater.inflate(R.layout.tv_flowlayout_anchor_tag, activityUserJoinAgencyBinding.rvType, false);
            r.f(appCompatTextViewInflate, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
            AppCompatTextView appCompatTextView = appCompatTextViewInflate;
            appCompatTextView.setText(anchorTagInfo != null ? anchorTagInfo.getName() : null);
            return appCompatTextView;
        }
    }

    private final void initiate() {
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = this.a;
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding2 = null;
        if (activityUserJoinAgencyBinding == null) {
            r.z("_binding");
            activityUserJoinAgencyBinding = null;
        }
        AppToolBar appToolBar = activityUserJoinAgencyBinding.toolbar;
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
        back(appToolBar);
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding3 = this.a;
        if (activityUserJoinAgencyBinding3 == null) {
            r.z("_binding");
            activityUserJoinAgencyBinding3 = null;
        }
        activityUserJoinAgencyBinding3.tvAgency.setText(this.b);
        if (com.juxiao.androidx.international.utils.a.a(this)) {
            ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding4 = this.a;
            if (activityUserJoinAgencyBinding4 == null) {
                r.z("_binding");
                activityUserJoinAgencyBinding4 = null;
            }
            activityUserJoinAgencyBinding4.rvType.setGravity(1);
        }
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding5 = this.a;
        if (activityUserJoinAgencyBinding5 == null) {
            r.z("_binding");
        } else {
            activityUserJoinAgencyBinding2 = activityUserJoinAgencyBinding5;
        }
        activityUserJoinAgencyBinding2.rvType.setMaxSelectCount(1);
        getMvpPresenter().getAnchorTagList();
    }

    private final void l1() {
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = this.a;
        kotlin.q qVar = null;
        if (activityUserJoinAgencyBinding == null) {
            r.z("_binding");
            activityUserJoinAgencyBinding = null;
        }
        String strValueOf = String.valueOf(activityUserJoinAgencyBinding.tvPn.getText());
        if (strValueOf.length() == 0) {
            ToastUtils.u(R.string.host_certification_hint_1);
            return;
        }
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding2 = this.a;
        if (activityUserJoinAgencyBinding2 == null) {
            r.z("_binding");
            activityUserJoinAgencyBinding2 = null;
        }
        Set<Integer> selectedList = activityUserJoinAgencyBinding2.rvType.getSelectedList();
        if (selectedList != null) {
            if (selectedList.size() <= 0) {
                selectedList = null;
            }
            if (selectedList != null) {
                Object objZ = u.Z((Iterable) selectedList);
                r.f(objZ, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) objZ).intValue();
                List list = this.c;
                if (list != null) {
                    if (list.size() <= 0 || iIntValue >= list.size()) {
                        list = null;
                    }
                    if (list != null) {
                        int id2 = ((AnchorTagInfo) list.get(iIntValue)).getId();
                        Intent intent = new Intent();
                        intent.putExtra("phoneNumber", strValueOf);
                        intent.putExtra("tagId", id2);
                        setResult(-1, intent);
                        finish();
                        qVar = kotlin.q.a;
                    }
                }
                if (qVar != null) {
                    return;
                }
            }
        }
        ToastUtils.u(R.string.host_certification_hint_2);
    }

    private final void m1() {
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = this.a;
        if (activityUserJoinAgencyBinding == null) {
            r.z("_binding");
            activityUserJoinAgencyBinding = null;
        }
        activityUserJoinAgencyBinding.btnJoin.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.k2
            public final void onClick(View view) {
                UserJoinAgencyActivity.n1(this.a, view);
            }
        });
    }

    public static final void n1(UserJoinAgencyActivity userJoinAgencyActivity, View view) {
        userJoinAgencyActivity.l1();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBindingInflate = ActivityUserJoinAgencyBinding.inflate(getLayoutInflater());
        this.a = activityUserJoinAgencyBindingInflate;
        setContentView(activityUserJoinAgencyBindingInflate.getRoot());
        String stringExtra = getIntent().getStringExtra("JOIN_AGENCY_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        initiate();
        m1();
    }

    @Override // com.netease.nim.uikit.presenter.IPersonalChatView
    public void onGetAnchorTagListResult(List list) {
        this.c = list;
        if (list != null) {
            ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = null;
            if (list.size() <= 0) {
                list = null;
            }
            if (list != null) {
                b bVar = new b(list, this);
                ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding2 = this.a;
                if (activityUserJoinAgencyBinding2 == null) {
                    r.z("_binding");
                } else {
                    activityUserJoinAgencyBinding = activityUserJoinAgencyBinding2;
                }
                activityUserJoinAgencyBinding.rvType.setAdapter(bVar);
                return;
            }
        }
        finish();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}