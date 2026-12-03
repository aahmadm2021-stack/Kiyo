package com.opensource.svgaplayer.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import org.json.JSONArray;
import org.json.JSONObject;
import u8.b;
import u8.d;
import u8.e;

// Source file: SourceFile
public final class SVGAVideoShapeEntity {
    private com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type a;
    private java.util.Map b;
    private com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$a c;
    private android.graphics.Matrix d;
    private android.graphics.Path e;

    public SVGAVideoShapeEntity(com.opensource.svgaplayer.proto.ShapeEntity p0) {
        t.g(p0, "obj");
        super();
        this.a = SVGAVideoShapeEntity$Type.shape;
        this.p(p0);
        this.j(p0);
        this.l(p0);
        this.n(p0);
    }

    public SVGAVideoShapeEntity(org.json.JSONObject p0) {
        t.g(p0, "obj");
        super();
        this.a = SVGAVideoShapeEntity$Type.shape;
        this.q(p0);
        this.k(p0);
        this.m(p0);
        this.o(p0);
    }

    private final float b(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0) {
        float p0 = p0.a.floatValue();
        if (Double.compare(p0, 1065353216) <= 0) {
        }
        return 1132396544;
    }

    private final float c(org.json.JSONArray p0) {
        double v0 = p0.optDouble(3);
        if (Double.compare(v0, ((double) 1)) <= 0) {
        } else {
        }
        return 1065353216;
    }

    private final float d(com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor p0) {
        if (p0.r != 0) {
            float v0 = p0.r.floatValue();
        } else {
        }
        if (Double.compare(0, ((float) 1)) <= 0) {
            if (p0.g != 0) {
                float v0 = p0.g.floatValue();
            } else {
            }
            if (Double.compare(0, ((float) 1)) <= 0) {
                if (p0.b != 0) {
                    float v1 = p0.b.floatValue();
                }
                if (Double.compare(v1, ((float) 1)) <= 0) {
                } else {
                }
                return 1065353216;
            }
        }
    }

    private final float e(org.json.JSONArray p0) {
        double v0 = p0.optDouble(0);
        if (Double.compare(v0, ((double) 1)) <= 0) {
            double v0 = p0.optDouble(1);
            if (Double.compare(v0, ((double) 1)) <= 0) {
                double v0 = p0.optDouble(2);
                if (Double.compare(v0, ((double) 1)) <= 0) {
                } else {
                }
                return 1065353216;
            }
        }
    }

    private final void j(com.opensource.svgaplayer.proto.ShapeEntity p0) {
        HashMap v0 = new HashMap();
        if (p0.shape != 0) {
            if (p0.shape.d != 0) {
                v0.put("d", p0.shape.d);
            }
        }
        if (p0.ellipse != 0) {
            if (p0.ellipse.x != 0) {
            } else {
                Float v5 = Float.valueOf(0);
            }
            v0.put("x", v5);
            if (p0.ellipse.y != 0) {
            } else {
                Float v5 = Float.valueOf(0);
            }
            v0.put("y", v5);
            if (p0.ellipse.radiusX != 0) {
            } else {
                Float v5 = Float.valueOf(0);
            }
            v0.put("radiusX", v5);
            if (p0.ellipse.radiusY != 0) {
            } else {
                Float v1 = Float.valueOf(0);
            }
            v0.put("radiusY", v1);
        }
        if (p0.rect != 0) {
            if (p0.rect.x != 0) {
            } else {
                Float v1 = Float.valueOf(0);
            }
            v0.put("x", v1);
            if (p0.rect.y != 0) {
            } else {
                Float v1 = Float.valueOf(0);
            }
            v0.put("y", v1);
            if (p0.rect.width != 0) {
            } else {
                Float v1 = Float.valueOf(0);
            }
            v0.put("width", v1);
            if (p0.rect.height != 0) {
            } else {
                Float v1 = Float.valueOf(0);
            }
            v0.put("height", v1);
            if (p0.rect.cornerRadius != 0) {
            } else {
                Float p0 = Float.valueOf(0);
            }
            v0.put("cornerRadius", p0);
        }
        this.b = v0;
    }

    private final void k(org.json.JSONObject p0) {
        HashMap v0 = new HashMap();
        JSONObject p0 = p0.optJSONObject("args");
        if (p0 != 0) {
            Iterator v1 = p0.keys();
            t.b(v1, "values.keys()");
            boolean v2 = v1.hasNext();
            if (v2 != 0) {
                Object v2 = v1.next();
                Object v3 = p0.get(((String) v2));
                if (v3 == 0) { /* -> :cond_16 */ }
                v0.put(((String) v2), v3);
                // loop back -> :goto_16
            }
            this.b = v0;
        }
    }

    private final void l(com.opensource.svgaplayer.proto.ShapeEntity p0) {
        if (p0.styles != 0) {
            SVGAVideoShapeEntity$a v0 = new SVGAVideoShapeEntity$a();
            if (p0.styles.fill != 0) {
                float v3 = this.d(p0.styles.fill);
                float v4 = this.b(p0.styles.fill);
                if (p0.styles.fill.a != 0) {
                    float v5 = p0.styles.fill.a.floatValue();
                } else {
                }
                if (p0.styles.fill.r != 0) {
                    float v5 = p0.styles.fill.r.floatValue();
                } else {
                }
                if (p0.styles.fill.g != 0) {
                    float v6 = p0.styles.fill.g.floatValue();
                } else {
                }
                if (p0.styles.fill.b != 0) {
                    float v1 = p0.styles.fill.b.floatValue();
                } else {
                }
                int v1 = Color.argb(((int) (0 * v4)), ((int) (0 * v3)), ((int) (0 * v3)), ((int) (0 * v3)));
                v0.h(v1);
            }
            if (p0.styles.stroke != 0) {
                float v3 = this.d(p0.styles.stroke);
                float v4 = this.b(p0.styles.stroke);
                if (p0.styles.stroke.a != 0) {
                    float v5 = p0.styles.stroke.a.floatValue();
                } else {
                }
                if (p0.styles.stroke.r != 0) {
                    float v5 = p0.styles.stroke.r.floatValue();
                } else {
                }
                if (p0.styles.stroke.g != 0) {
                    float v6 = p0.styles.stroke.g.floatValue();
                } else {
                }
                if (p0.styles.stroke.b != 0) {
                    float v1 = p0.styles.stroke.b.floatValue();
                } else {
                }
                int v1 = Color.argb(((int) (0 * v4)), ((int) (0 * v3)), ((int) (0 * v3)), ((int) (0 * v3)));
                v0.m(v1);
            }
            if (p0.styles.strokeWidth != 0) {
                float v1 = p0.styles.strokeWidth.floatValue();
            } else {
            }
            v0.n(0);
            if (p0.styles.lineCap != 0) {
                int v1 = p0.styles.lineCap.ordinal();
                if (d.b[v1] != 1) {
                    if (d.b[v1] != 2) {
                        if (d.b[v1] != 3) {
                        } else {
                            v0.i("square");
                            v0.i("round");
                            v0.i("butt");
                        }
                        if (p0.styles.lineJoin != 0) {
                            int v1 = p0.styles.lineJoin.ordinal();
                            if (d.c[v1] != 1) {
                                if (d.c[v1] != 2) {
                                if (d.c[v1] != 3) {
                                } else {
                                v0.k("round");
                                v0.k("miter");
                                v0.k("bevel");
                                }
                                if (p0.styles.miterLimit != 0) {
                                float v2 = p0.styles.miterLimit.floatValue();
                                }
                                v0.l(((int) v2));
                                v0.j(new float[][3]);
                                if (p0.styles.lineDashI != 0) {
                                float v1 = p0.styles.lineDashI.floatValue();
                                float[] v2 = v0.c();
                                v2[0] = v1;
                                }
                                if (p0.styles.lineDashII != 0) {
                                float v1 = p0.styles.lineDashII.floatValue();
                                float[] v2 = v0.c();
                                v2[1] = v1;
                                }
                                if (p0.styles.lineDashIII != 0) {
                                float p0 = p0.styles.lineDashIII.floatValue();
                                float[] v1 = v0.c();
                                v1[2] = p0;
                                }
                                this.c = v0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void m(org.json.JSONObject p0) {
        JSONObject v1 = p0.optJSONObject("styles");
        if (v1 != 0) {
            SVGAVideoShapeEntity$a v2 = new SVGAVideoShapeEntity$a();
            JSONArray v3 = v1.optJSONArray("fill");
            if (v3 != 0) {
                int v9 = v3.length();
                if (v9 == 4) {
                    float v9 = this.e(v3);
                    float v10 = this.c(v3);
                    double v11 = v3.optDouble(3);
                    double v11 = v3.optDouble(0);
                    double v11 = v3.optDouble(1);
                    double v15 = v3.optDouble(2);
                    int v3 = Color.argb(((int) (v11 * ((double) v10))), ((int) (v11 * ((double) v9))), ((int) (v11 * ((double) v9))), ((int) (v15 * ((double) v9))));
                    v2.h(v3);
                }
            }
            JSONArray v3 = v1.optJSONArray("stroke");
            if (v3 != 0) {
                int v9 = v3.length();
                if (v9 == 4) {
                    float v6 = this.e(v3);
                    float v9 = this.c(v3);
                    double v10 = v3.optDouble(3);
                    double v9 = v3.optDouble(0);
                    double v9 = v3.optDouble(1);
                    double v3 = v3.optDouble(2);
                    int v3 = Color.argb(((int) (v10 * ((double) v9))), ((int) (v9 * ((double) v6))), ((int) (v9 * ((double) v6))), ((int) (v3 * ((double) v6))));
                    v2.m(v3);
                }
            }
            double v6 = v1.optDouble("strokeWidth", 0, ((int) (v10 * ((double) v9))));
            v2.n(((float) v6));
            String v3 = v1.optString("lineCap", "butt");
            t.b(v3, "it.optString(\"lineCap\", \"butt\")");
            v2.i(v3);
            String v3 = v1.optString("lineJoin", "miter");
            t.b(v3, "it.optString(\"lineJoin\", \"miter\")");
            v2.k(v3);
            int v3 = v1.optInt("miterLimit", 0);
            v2.l(v3);
            JSONArray v1 = v1.optJSONArray("lineDash");
            if (v1 != 0) {
                int v3 = v1.length();
                v2.j(new float[][v3]);
                int v3 = v1.length();
                if (0 < v3) {
                    float[] v6 = v2.c();
                    double v9 = v1.optDouble(0, 0, ((int) (v10 * ((double) v9))));
                    v6[0] = ((float) v9);
                    // loop back -> :goto_cf
                }
            }
            this.c = v2;
        }
    }

    private final void n(com.opensource.svgaplayer.proto.ShapeEntity p0) {
        if (p0.transform != 0) {
            Matrix v0 = new Matrix();
            if (p0.transform.a != 0) {
                float v2 = p0.transform.a.floatValue();
            } else {
            }
            if (p0.transform.b != 0) {
                float v4 = p0.transform.b.floatValue();
            } else {
            }
            if (p0.transform.c != 0) {
                float v6 = p0.transform.c.floatValue();
            } else {
            }
            if (p0.transform.d != 0) {
                float v7 = p0.transform.d.floatValue();
            } else {
            }
            if (p0.transform.tx != 0) {
                float v8 = p0.transform.tx.floatValue();
            } else {
            }
            if (p0.transform.ty != 0) {
                float p0 = p0.transform.ty.floatValue();
            } else {
            }
            new float[][9][0] = 1065353216;
            new float[][9][1] = 0;
            new float[][9][2] = 0;
            new float[][9][3] = 0;
            new float[][9][4] = 1065353216;
            new float[][9][5] = 0;
            new float[][9][6] = 0;
            new float[][9][7] = 0;
            new float[][9][8] = 1065353216;
            v0.setValues(new float[][9]);
            this.d = v0;
        }
    }

    private final void o(org.json.JSONObject p0) {
        JSONObject v0 = p0.optJSONObject("transform");
        if (v0 != 0) {
            Matrix v1 = new Matrix();
            double v6 = v0.optDouble("a", 1072693248, v5);
            double v10 = v0.optDouble("b", 0, v9);
            double v12 = v0.optDouble("c", 0, v9);
            double v14 = v0.optDouble("d", 1072693248, v5);
            double v4 = v0.optDouble("tx", 0, v9);
            double v0 = v0.optDouble("ty", 0, v9);
            new float[][9][0] = ((float) v6);
            new float[][9][1] = ((float) v12);
            new float[][9][2] = ((float) v4);
            new float[][9][3] = ((float) v10);
            new float[][9][4] = ((float) v14);
            new float[][9][5] = ((float) v0);
            new float[][9][6] = ((float) 0);
            new float[][9][7] = ((float) 0);
            new float[][9][8] = ((float) 1072693248);
            v1.setValues(new float[][9]);
            this.d = v1;
        } else {
        }
    }

    private final void p(com.opensource.svgaplayer.proto.ShapeEntity p0) {
        if (p0.type != 0) {
            int p0 = p0.type.ordinal();
            if (d.a[p0] != 1) {
                if (d.a[p0] != 2) {
                    if (d.a[p0] != 3) {
                        if (d.a[p0] == 4) {
                        } else {
                            NoWhenBranchMatchedException p0 = new NoWhenBranchMatchedException();
                            throw p0;
                        }
                        this.a = SVGAVideoShapeEntity$Type.shape;
                    }
                }
            }
        }
    }

    private final void q(org.json.JSONObject p0) {
        String p0 = p0.optString("type");
        if (p0 != 0) {
            boolean v0 = k.s(p0, "shape", 1);
            if (v0 != 0) {
                this.a = SVGAVideoShapeEntity$Type.shape;
            } else {
                boolean v0 = k.s(SVGAVideoShapeEntity$Type.shape, "rect", 1);
                if (v0 != 0) {
                    this.a = SVGAVideoShapeEntity$Type.rect;
                } else {
                    boolean v0 = k.s(SVGAVideoShapeEntity$Type.rect, "ellipse", 1);
                    if (v0 != 0) {
                        this.a = SVGAVideoShapeEntity$Type.ellipse;
                    } else {
                        boolean p0 = k.s(SVGAVideoShapeEntity$Type.ellipse, "keep", 1);
                        if (p0 != 0) {
                            this.a = SVGAVideoShapeEntity$Type.keep;
                        }
                    }
                }
            }
        }
    }

    public final void a() {
        if (this.e != 0) {
            return;
        }
        Path v0 = e.a();
        v0.reset();
        if (this.a == SVGAVideoShapeEntity$Type.shape) {
            if (this.b != 0) {
                Object v0 = this.b.get("d");
            } else {
            }
            if ((0 instanceof String) == 0) {
            } else {
            }
            if (((String) 0) != 0) {
                b v0 = new b(((String) 0));
                Path v1 = e.a();
                v0.a(v1);
                if (v0 == SVGAVideoShapeEntity$Type.ellipse) {
                    if (this.b != 0) {
                        Object v0 = this.b.get("x");
                    } else {
                    }
                    if ((((String) 0) instanceof Number) == 0) {
                    }
                    if (((Number) ((String) 0)) != 0) {
                        if (this.b != 0) {
                            Object v1 = this.b.get("y");
                        } else {
                        }
                        if ((((String) 0) instanceof Number) == 0) {
                        }
                        if (((Number) ((String) 0)) != 0) {
                            if (this.b != 0) {
                                Object v3 = this.b.get("radiusX");
                            } else {
                            }
                            if ((((String) 0) instanceof Number) == 0) {
                            }
                            if (((Number) ((String) 0)) != 0) {
                                if (this.b != 0) {
                                Object v4 = this.b.get("radiusY");
                                } else {
                                }
                                if ((((String) 0) instanceof Number) == 0) {
                                } else {
                                }
                                if (((Number) ((String) 0)) != 0) {
                                float v0 = ((Number) ((String) 0)).floatValue();
                                float v1 = ((Number) ((String) 0)).floatValue();
                                float v3 = ((Number) ((String) 0)).floatValue();
                                float v2 = ((Number) ((String) 0)).floatValue();
                                Path v4 = e.a();
                                RectF v5 = new RectF((v0 - v3), (v1 - v2), (v0 + v3), (v1 + v2));
                                v4.addOval(v5, Path$Direction.CW);
                                } else {
                                return;
                                if (Path$Direction.CW == SVGAVideoShapeEntity$Type.rect) {
                                if (this.b == 0) { /* -> :cond_c4 */ }
                                Object v0 = this.b.get(v4);
                                if ((v2 instanceof Number) != 0) { /* -> :cond_ca */ }
                                if (((Number) v2) == 0) { /* -> :cond_146 */ }
                                if (this.b == 0) { /* -> :cond_d7 */ }
                                Object v1 = this.b.get(v3);
                                if ((v2 instanceof Number) != 0) { /* -> :cond_dd */ }
                                if (((Number) v2) == 0) { /* -> :cond_146 */ }
                                if (this.b == 0) { /* -> :cond_ec */ }
                                Object v3 = this.b.get("width");
                                if ((v2 instanceof Number) != 0) { /* -> :cond_f2 */ }
                                if (((Number) v2) == 0) { /* -> :cond_146 */ }
                                if (this.b == 0) { /* -> :cond_101 */ }
                                Object v4 = this.b.get("height");
                                if ((v2 instanceof Number) != 0) { /* -> :cond_107 */ }
                                if (((Number) v2) == 0) { /* -> :cond_146 */ }
                                if (this.b == 0) { /* -> :cond_116 */ }
                                Object v5 = this.b.get("cornerRadius");
                                if ((v2 instanceof Number) != 0) { /* -> :cond_11c */ }
                                if (((Number) v2) == 0) { /* -> :cond_146 */ }
                                float v0 = ((Number) v2).floatValue();
                                float v1 = ((Number) v2).floatValue();
                                float v3 = ((Number) v2).floatValue();
                                float v4 = ((Number) v2).floatValue();
                                float v2 = ((Number) v2).floatValue();
                                Path v5 = e.a();
                                RectF v6 = new RectF(v0, v1, (v3 + v0), (v4 + v1));
                                v5.addRoundRect(v6, v2, v2, Path$Direction.CW);
                                return;
                                }
                                }
                                Path v0 = new Path();
                                this.e = v0;
                                Path v1 = e.a();
                                v0.set(v1);
                            }
                        }
                    }
                }
            }
        }
    }

    public final android.graphics.Path f() {
        return this.e;
    }

    public final com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$a g() {
        return this.c;
    }

    public final android.graphics.Matrix h() {
        return this.d;
    }

    public final boolean i() {
        if (this.a == SVGAVideoShapeEntity$Type.keep) {
        } else {
        }
        return 0;
    }

    // === Inner / Anonymous Class: SVGAVideoShapeEntity$a ===
    // Source file: SourceFile
    public final class SVGAVideoShapeEntity$a {
        private int a;
        private int b;
        private float c;
        private String d;
        private String e;
        private int f;
        private float[] g;

        public SVGAVideoShapeEntity$a() {
            super();
            this.d = "butt";
            this.e = "miter";
            this.g = new float[][0];
        }

        public final int a() {
            return this.a;
        }

        public final String b() {
            return this.d;
        }

        public final float[] c() {
            return this.g;
        }

        public final String d() {
            return this.e;
        }

        public final int e() {
            return this.f;
        }

        public final int f() {
            return this.b;
        }

        public final float g() {
            return this.c;
        }

        public final void h(int p0) {
            this.a = p0;
        }

        public final void i(String p0) {
            t.g(p0, "<set-?>");
            this.d = p0;
        }

        public final void j(float[] p0) {
            t.g(p0, "<set-?>");
            this.g = p0;
        }

        public final void k(String p0) {
            t.g(p0, "<set-?>");
            this.e = p0;
        }

        public final void l(int p0) {
            this.f = p0;
        }

        public final void m(int p0) {
            this.b = p0;
        }

        public final void n(float p0) {
            this.c = p0;
        }

    }

    // === Inner / Anonymous Class: SVGAVideoShapeEntity$Type ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Type;>;
    public final enum SVGAVideoShapeEntity$Type {
        private static final com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type[] $VALUES;
        public static final com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type ellipse;
        public static final com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type keep;
        public static final com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type rect;
        public static final com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type shape;

        static {
            SVGAVideoShapeEntity$Type v1 = new SVGAVideoShapeEntity$Type("shape", 0);
            SVGAVideoShapeEntity$Type.shape = v1;
            new SVGAVideoShapeEntity$Type[][4][0] = v1;
            SVGAVideoShapeEntity$Type v1 = new SVGAVideoShapeEntity$Type("rect", 1);
            SVGAVideoShapeEntity$Type.rect = v1;
            new SVGAVideoShapeEntity$Type[][4][1] = v1;
            SVGAVideoShapeEntity$Type v1 = new SVGAVideoShapeEntity$Type("ellipse", 2);
            SVGAVideoShapeEntity$Type.ellipse = v1;
            new SVGAVideoShapeEntity$Type[][4][2] = v1;
            SVGAVideoShapeEntity$Type v1 = new SVGAVideoShapeEntity$Type("keep", 3);
            SVGAVideoShapeEntity$Type.keep = v1;
            new SVGAVideoShapeEntity$Type[][4][3] = v1;
            SVGAVideoShapeEntity$Type.$VALUES = new SVGAVideoShapeEntity$Type[][4];
        }

        // Signature: ()V
        private SVGAVideoShapeEntity$Type(String p0, int p1) {
            super(p0, p1);
        }

        public static com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type valueOf(String p0) {
            Enum p0 = Enum.valueOf(SVGAVideoShapeEntity$Type.class, p0);
            return ((SVGAVideoShapeEntity$Type) p0);
        }

        public static com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type[] values() {
            Object v0 = SVGAVideoShapeEntity$Type.$VALUES.clone();
            return ((SVGAVideoShapeEntity$Type[]) v0);
        }

    }
}
