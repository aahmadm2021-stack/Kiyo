package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s2.c;
import t2.a;
import u2.a;

// Source file: SourceFile
public class Status extends com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int a;
    private int b;
    private String c;
    private android.app.PendingIntent d;

    static {
        a v0 = new a();
        Status.CREATOR = v0;
    }

    Status(int p0, int p1, String p2, android.app.PendingIntent p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof Status) != 0) {
            if (this.a == ((Status) p0).a) {
                if (this.b == ((Status) p0).b) {
                    boolean v0 = c.b(this.c, ((Status) p0).c);
                    if (v0 != 0) {
                        boolean p0 = c.b(this.d, ((Status) p0).d);
                        if (p0 != 0) {
                        } else {
                        }
                        return 0;
                    }
                }
            }
        }
    }

    public int hashCode() {
        Integer v1 = Integer.valueOf(this.a);
        new Object[][4][0] = v1;
        Integer v1 = Integer.valueOf(this.b);
        new Object[][4][1] = v1;
        new Object[][4][2] = this.c;
        new Object[][4][3] = this.d;
        int v0 = Arrays.hashCode(new Object[][4]);
        return v0;
    }

    public String toString() {
        c$a v0 = c.a(this);
        if (this.c != 0) {
        } else {
            String v1 = a.a(this.b);
        }
        c$a v0 = v0.a("statusCode", v1);
        c$a v0 = v0.a("resolution", this.d);
        String v0 = v0.toString();
        return v0;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        int v0 = a.c(p0, 20293);
        a.b(p0, 1, this.b);
        a.b(p0, 1000, this.a);
        if (this.c != 0) {
            int v2 = a.c(p0, 2);
            p0.writeString(this.c);
            a.a(p0, v2);
        }
        if (this.d != 0) {
            int v2 = a.c(p0, 3);
            this.d.writeToParcel(p0, p1);
            a.a(p0, v2);
        }
        a.a(p0, v0);
    }

}