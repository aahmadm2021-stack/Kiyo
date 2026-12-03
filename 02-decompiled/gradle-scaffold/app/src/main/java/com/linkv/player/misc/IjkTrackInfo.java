package com.linkv.player.misc;

import android.text.TextUtils;
import java.util.Locale;

// Source file: SourceFile
public class IjkTrackInfo implements com.linkv.player.misc.ITrackInfo {
    public a.f$a mStreamMeta;
    public int mTrackType;

    public IjkTrackInfo(a.f$a p0) {
        super();
        this.mTrackType = 0;
        this.mStreamMeta = p0;
    }

    public com.linkv.player.misc.IMediaFormat getFormat() {
        IjkMediaFormat v0 = new IjkMediaFormat(this.mStreamMeta);
        return v0;
    }

    public String getInfoInline() {
        StringBuilder v0 = new StringBuilder(128);
        if (this.mTrackType != 1) {
            if (this.mTrackType != 2) {
                if (this.mTrackType != 3) {
                    if (this.mTrackType != 4) {
                        v0.append("UNKNOWN");
                    } else {
                        v0.append("SUBTITLE");
                        v0.append("TIMEDTEXT");
                        v0.append(", ");
                        v0.append(this.mStreamMeta.c);
                        v0.append("AUDIO");
                        v0.append(", ");
                        boolean v2 = TextUtils.isEmpty(this.mStreamMeta.d);
                        if (v2 == 0) {
                        } else {
                        }
                        v0.append("N/A");
                        v0.append(", ");
                        String v1 = this.mStreamMeta.b();
                        v0.append(v1);
                        v0.append(", ");
                        if (this.mStreamMeta.l <= 0) {
                        } else {
                            Integer v1 = Integer.valueOf(this.mStreamMeta.l);
                            new Object[][1][0] = v1;
                            String v6 = String.format(Locale.US, "%d Hz", new Object[][1]);
                        }
                        v0.append(v6);
                        v0.append("VIDEO");
                        v0.append(", ");
                        boolean v9 = TextUtils.isEmpty(this.mStreamMeta.d);
                        if (v9 == 0) {
                        } else {
                        }
                        v0.append(v6);
                        v0.append(", ");
                        String v1 = this.mStreamMeta.b();
                        v0.append(v1);
                        v0.append(", ");
                        if (this.mStreamMeta.h > 0) {
                            if (this.mStreamMeta.i <= 0) {
                            } else {
                                if (this.mStreamMeta.j > 0) {
                                if (this.mStreamMeta.k <= 0) {
                                } else {
                                Integer v8 = Integer.valueOf(this.mStreamMeta.h);
                                new Object[][Locale.US][0] = v8;
                                Integer v4 = Integer.valueOf(this.mStreamMeta.i);
                                new Object[][Locale.US][1] = v4;
                                Integer v4 = Integer.valueOf(this.mStreamMeta.j);
                                new Object[][Locale.US][2] = v4;
                                Integer v1 = Integer.valueOf(this.mStreamMeta.k);
                                new Object[][Locale.US][new Object[][1]] = v1;
                                String v6 = String.format(Locale.US, "%d x %d [SAR %d:%d]", new Object[][Locale.US]);
                                } else {
                                Integer v5 = Integer.valueOf(v8);
                                new Object[][2][v4] = v5;
                                Integer v1 = Integer.valueOf("%d x %d [SAR %d:%d]".i);
                                new Object[][2][1] = v1;
                                String v6 = String.format(Locale.US, "%d x %d", new Object[][2]);
                                }
                                v0.append(v6);
                                String v0 = v0.toString();
                                return v0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public String getLanguage() {
        if (this.mStreamMeta != 0) {
            boolean v0 = TextUtils.isEmpty(this.mStreamMeta.c);
            if (v0 != 0) {
            } else {
                return this.mStreamMeta.c;
            }
        }
        return "und";
    }

    public int getTrackType() {
        return this.mTrackType;
    }

    public void setMediaMeta(a.f$a p0) {
        this.mStreamMeta = p0;
    }

    public void setTrackType(int p0) {
        this.mTrackType = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        String v1 = IjkTrackInfo.class.getSimpleName();
        v0.append(v1);
        v0.append(123);
        String v1 = this.getInfoInline();
        v0.append(v1);
        v0.append("}");
        String v0 = v0.toString();
        return v0;
    }

}