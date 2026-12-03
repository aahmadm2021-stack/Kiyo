package com.linkv.player.misc;

import android.annotation.TargetApi;
import android.os.BaseBundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

// Source file: SourceFile
public class IjkMediaFormat implements com.linkv.player.misc.IMediaFormat {
    public static final String CODEC_NAME_H264;
    public static final String KEY_IJK_BIT_RATE_UI;
    public static final String KEY_IJK_CHANNEL_UI;
    public static final String KEY_IJK_CODEC_LONG_NAME_UI;
    public static final String KEY_IJK_CODEC_NAME_UI;
    public static final String KEY_IJK_CODEC_PIXEL_FORMAT_UI;
    public static final String KEY_IJK_CODEC_PROFILE_LEVEL_UI;
    public static final String KEY_IJK_FRAME_RATE_UI;
    public static final String KEY_IJK_RESOLUTION_UI;
    public static final String KEY_IJK_SAMPLE_RATE_UI;
    public static final java.util.Map sFormatterMap;
    public final a.f$a mMediaFormat;

    static {
        HashMap v0 = new HashMap();
        IjkMediaFormat.sFormatterMap = v0;
    }

    public IjkMediaFormat(a.f$a p0) {
        super();
        IjkMediaFormat$1 v1 = new IjkMediaFormat$1(this);
        IjkMediaFormat.sFormatterMap.put("ijk-codec-long-name-ui", v1);
        IjkMediaFormat$2 v1 = new IjkMediaFormat$2(this);
        IjkMediaFormat.sFormatterMap.put("ijk-codec-name-ui", v1);
        IjkMediaFormat$3 v1 = new IjkMediaFormat$3(this);
        IjkMediaFormat.sFormatterMap.put("ijk-bit-rate-ui", v1);
        IjkMediaFormat$4 v1 = new IjkMediaFormat$4(this);
        IjkMediaFormat.sFormatterMap.put("ijk-profile-level-ui", v1);
        IjkMediaFormat$5 v1 = new IjkMediaFormat$5(this);
        IjkMediaFormat.sFormatterMap.put("ijk-pixel-format-ui", v1);
        IjkMediaFormat$6 v1 = new IjkMediaFormat$6(this);
        IjkMediaFormat.sFormatterMap.put("ijk-resolution-ui", v1);
        IjkMediaFormat$7 v1 = new IjkMediaFormat$7(this);
        IjkMediaFormat.sFormatterMap.put("ijk-frame-rate-ui", v1);
        IjkMediaFormat$8 v1 = new IjkMediaFormat$8(this);
        IjkMediaFormat.sFormatterMap.put("ijk-sample-rate-ui", v1);
        IjkMediaFormat$9 v1 = new IjkMediaFormat$9(this);
        IjkMediaFormat.sFormatterMap.put("ijk-channel-ui", v1);
        this.mMediaFormat = p0;
    }

    @TargetApi(16)
    public int getInteger(String p0) {
        if (this.mMediaFormat == 0) {
            return 0;
        }
        int p0 = this.mMediaFormat.a(0);
        return p0;
    }

    public String getString(String p0) {
        if (this.mMediaFormat == 0) {
            return 0;
        }
        boolean v1 = IjkMediaFormat.sFormatterMap.containsKey(0);
        if (v1 != 0) {
            Object p0 = IjkMediaFormat.sFormatterMap.get(0);
            String p0 = ((IjkMediaFormat$Formatter) p0).format(this);
            return p0;
        }
        String p0 = this.mMediaFormat.a.getString(p0);
        return p0;
    }

    // === Inner / Anonymous Class: IjkMediaFormat$1 ===
    // Source file: SourceFile
    public class IjkMediaFormat$1 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$1(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            String p0 = this.this$0.mMediaFormat.a.getString("codec_long_name");
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$2 ===
    // Source file: SourceFile
    public class IjkMediaFormat$2 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$2(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            String p0 = this.this$0.mMediaFormat.a.getString("codec_name");
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$3 ===
    // Source file: SourceFile
    public class IjkMediaFormat$3 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$3(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            int p0 = p0.getInteger("bitrate");
            if (p0 <= 0) {
                return 0;
            }
            if (0 < 1000) {
                Integer p0 = Integer.valueOf(0);
                new Object[][1][0] = p0;
                String p0 = String.format(Locale.US, "%d bit/s", new Object[][1]);
                return p0;
            }
            Integer p0 = Integer.valueOf((p0 / Locale.US));
            new Object[][new Object[][1]][0] = p0;
            String p0 = String.format(Locale.US, "%d kb/s", new Object[][new Object[][1]]);
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$4 ===
    // Source file: SourceFile
    public class IjkMediaFormat$4 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$4(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            int v0 = p0.getInteger("codec_profile_id");
            switch (v0) {
                case 44: /* branch -> @0x2f */ break;
                case 66: /* branch -> @0x2c */ break;
                case 77: /* branch -> @0x29 */ break;
                case 88: /* branch -> @0x26 */ break;
                case 100: /* branch -> @0x23 */ break;
                case 110: /* branch -> @0x20 */ break;
                case 122: /* branch -> @0x1d */ break;
                case 144: /* branch -> @0x1a */ break;
                case 244: /* branch -> @0x17 */ break;
                case 578: /* branch -> @0x14 */ break;
                case 2158: /* branch -> @0x11 */ break;
                case 2170: /* branch -> @0xe */ break;
                case 2292: /* branch -> @0xb */ break;
            }
            return 0;
            StringBuilder v1 = new StringBuilder();
            v1.append("CAVLC 4:4:4");
            String v0 = 0.getString("codec_name");
            boolean v2 = TextUtils.isEmpty(v0);
            if (v2 == 0) {
                boolean v0 = v0.equalsIgnoreCase("h264");
                if (v0 != 0) {
                    int p0 = 0.getInteger("codec_level");
                    if (p0 < 10) {
                        String p0 = v1.toString();
                        return p0;
                    }
                    v1.append(" Profile Level ");
                    v1.append(((p0 / 10) % 10));
                    if ((p0 % 10) != 0) {
                        v1.append(".");
                        v1.append((p0 % 10));
                    }
                }
            }
            String p0 = v1.toString();
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$5 ===
    // Source file: SourceFile
    public class IjkMediaFormat$5 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$5(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            String p0 = p0.getString("codec_pixel_format");
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$6 ===
    // Source file: SourceFile
    public class IjkMediaFormat$6 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$6(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            int v0 = p0.getInteger("width");
            int v1 = p0.getInteger("height");
            int v2 = p0.getInteger("sar_num");
            int p0 = p0.getInteger("sar_den");
            if (v0 > 0) {
                if (v1 <= 0) {
                } else {
                    if (v2 > 0) {
                        if (p0 <= 0) {
                        } else {
                            Integer v0 = Integer.valueOf(v0);
                            new Object[][4][0] = v0;
                            Integer v0 = Integer.valueOf(v1);
                            new Object[][4][1] = v0;
                            Integer v0 = Integer.valueOf(v2);
                            new Object[][4][2] = v0;
                            Integer p0 = Integer.valueOf(p0);
                            new Object[][4][3] = p0;
                            String p0 = String.format(Locale.US, "%d x %d [SAR %d:%d]", new Object[][4]);
                            return p0;
                        }
                    }
                    Integer v0 = Integer.valueOf(3);
                    new Object[][2][0] = v0;
                    Integer v0 = Integer.valueOf(v1);
                    new Object[][2][1] = v0;
                    String p0 = String.format(Locale.US, "%d x %d", new Object[][2]);
                    return p0;
                }
            }
            return 0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$7 ===
    // Source file: SourceFile
    public class IjkMediaFormat$7 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$7(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            int v0 = p0.getInteger("fps_num");
            int p0 = p0.getInteger("fps_den");
            if (v0 > 0) {
                if (p0 <= 0) {
                } else {
                    String p0 = String.valueOf((((float) v0) / ((float) p0)));
                    return p0;
                }
            }
            return 0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$8 ===
    // Source file: SourceFile
    public class IjkMediaFormat$8 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$8(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            int p0 = p0.getInteger("sample_rate");
            if (p0 <= 0) {
                return 0;
            }
            Integer p0 = Integer.valueOf(0);
            new Object[][1][0] = p0;
            String p0 = String.format(Locale.US, "%d Hz", new Object[][1]);
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$9 ===
    // Source file: SourceFile
    public class IjkMediaFormat$9 extends com.linkv.player.misc.IjkMediaFormat$Formatter {
        public final com.linkv.player.misc.IjkMediaFormat this$0;

        public IjkMediaFormat$9(com.linkv.player.misc.IjkMediaFormat p0) {
            this.this$0 = p0;
            super(0);
        }

        public String doFormat(com.linkv.player.misc.IjkMediaFormat p0) {
            int p0 = p0.getInteger("channel_layout");
            if (p0 <= 0) {
                return 0;
            }
            if (Double.compare(((long) 0), 4) == 0) {
                return "mono";
            }
            if (Double.compare(((long) 0), 3) == 0) {
                return "stereo";
            }
            Integer p0 = Integer.valueOf("stereo");
            new Object[][1][0] = p0;
            String p0 = String.format(Locale.US, "%x", new Object[][1]);
            return p0;
        }

    }

    // === Inner / Anonymous Class: IjkMediaFormat$Formatter ===
    // Source file: SourceFile
    public abstract class IjkMediaFormat$Formatter {
        public IjkMediaFormat$Formatter() {
            super();
        }

        public IjkMediaFormat$Formatter(com.linkv.player.misc.IjkMediaFormat$1 p0) {
            super();
        }

        public abstract String doFormat(com.linkv.player.misc.IjkMediaFormat p0);

        public String format(com.linkv.player.misc.IjkMediaFormat p0) {
            String p0 = this.doFormat(p0);
            boolean v0 = TextUtils.isEmpty(p0);
            if (v0 != 0) {
                String p0 = this.getDefaultString();
            }
            return p0;
        }

        public String getDefaultString() {
            return "N/A";
        }

    }
}
