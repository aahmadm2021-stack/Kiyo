package org.bson;

// Source file: SourceFile
public class q {
    private final String a;
    private final org.bson.g0 b;

    public q(String p0, org.bson.g0 p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public String a() {
        return this.a;
    }

    public org.bson.g0 b() {
        return this.b;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v2 = this.getClass();
            Class v3 = p0.getClass();
            if (v2 != v3) {
            } else {
                String v2 = this.a();
                if (v2 != 0) {
                    String v2 = this.a();
                    String v3 = ((q) p0).a();
                    boolean v2 = v2.equals(v3);
                    if (v2 == 0) {
                        String v2 = ((q) p0).a();
                        if (v2 != 0) {
                            return 0;
                        }
                    }
                    g0 v2 = this.b();
                    if (v2 != 0) {
                        g0 v2 = this.b();
                        g0 p0 = ((q) p0).b();
                        boolean p0 = v2.equals(p0);
                        if (p0 == 0) {
                            g0 p0 = p0.b();
                            if (p0 != 0) {
                                return 0;
                            }
                        }
                        return 1;
                        return 0;
                    }
                }
            }
        }
    }

    public int hashCode() {
        String v0 = this.a();
        if (v0 != 0) {
            String v0 = this.a();
            int v0 = v0.hashCode();
        } else {
        }
        g0 v2 = this.b();
        if (v2 != 0) {
            g0 v1 = this.b();
            int v1 = v1.hashCode();
        }
        return ((0 * 31) + v1);
    }

}