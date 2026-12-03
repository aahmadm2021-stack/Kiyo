package com.kiyo.mobile.ui.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.LayoutAvatarHeadwearBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class WearPreviewView extends androidx.constraintlayout.widget.ConstraintLayout {
    private final com.tongdaxing.erban.databinding.LayoutAvatarHeadwearBinding a;

    public WearPreviewView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public WearPreviewView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutAvatarHeadwearBinding p0 = LayoutAvatarHeadwearBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
    }

    public WearPreviewView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void k(String p0, String p1, String p2, int p3, java.util.List p4) {
        h.h(this.a.ivHead, p0, 1, 0, p3, 4, 0);
        boolean p0 = StringUtils.isNotEmpty(p2);
        if (p0 != 0) {
            f.a(this.a.ivHeadwear, p1, 0);
            String v2 = DESUtils.DESAndBase64DecryptByCar(p2);
            SVGAExtKt.loadValueWithDynamic$default(this.a.svgaWear, p4, v2, 1, 0, 8, 0);
        } else {
            f.a(this.a.ivHeadwear, p1, 1);
            SVGAExtKt.loadValue(this.a.svgaWear, "", 0);
        }
    }

    protected void onDetachedFromWindow() {
        this.a.ivHeadwear.setImageDrawable(0);
        this.a.svgaWear.k();
        this.a.svgaWear.B();
        this.a.svgaWear.clearAnimation();
        this.a.svgaWear.setVideoItem(0);
        this.onDetachedFromWindow();
    }

    public final void setupWearPreviewView(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        if (p0 != 0) {
            String v0 = p0.getVggUrl();
            boolean v0 = StringUtils.isNotEmpty(v0);
            if (v0 != 0) {
                String v3 = p0.getPicUrl();
                f.a(this.a.ivHeadwear, v3, 0);
                String p0 = p0.getVggUrl();
                String p0 = DESUtils.DESAndBase64DecryptByCar(p0);
                SVGAExtKt.loadValue(this.a.svgaWear, p0, 1);
            } else {
                String v3 = p0.getPicUrl();
                f.a(this.a.ivHeadwear, v3, 1);
                String p0 = p0.getVggUrl();
                SVGAExtKt.loadValue(this.a.svgaWear, p0, 0);
            }
        }
    }

    public final void setupWearPreviewView(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            String v2 = p0.getAvatar();
            int v5 = p0.getGender();
            h.h(this.a.ivHead, v2, 1, 0, v5, 4, 0);
            String v0 = p0.getHeadwearVggUrl();
            boolean v0 = StringUtils.isNotEmpty(v0);
            if (v0 != 0) {
                String v2 = p0.getHeadwearUrl();
                f.a(this.a.ivHeadwear, v2, 0);
                List v2 = p0.getHeadwearCustomize();
                String p0 = p0.getHeadwearVggUrl();
                String v3 = DESUtils.DESAndBase64DecryptByCar(p0);
                SVGAExtKt.loadValueWithDynamic$default(this.a.svgaWear, v2, v3, 1, 0, 8, 0);
            } else {
                String p0 = p0.getHeadwearUrl();
                f.a(this.a.ivHeadwear, p0, 1);
                SVGAExtKt.loadValue(this.a.svgaWear, "", this.a.svgaWear);
            }
        }
    }

}