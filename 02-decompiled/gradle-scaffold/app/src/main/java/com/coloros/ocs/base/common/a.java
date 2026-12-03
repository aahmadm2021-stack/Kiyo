package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.internal.safeparcel.a;

// Source file: SourceFile
final class a implements android.os.Parcelable$Creator {
    public a() {
        super();
    }

    public final Object createFromParcel(android.os.Parcel p0) {
        int v0 = p0.readInt();
        int v1 = a.b(p0, v0);
        int v2 = p0.dataPosition();
        if ((v0 & 65535) == 20293) {
            if ((v1 + v2) >= v2) {
                int v0 = p0.dataSize();
                if ((v1 + v2) <= v0) {
                    int v7 = p0.dataPosition();
                    if (v7 >= (v1 + v2)) {
                        int p0 = p0.dataPosition();
                        if (p0 == (v1 + v2)) {
                            Status p0 = new Status(0, 0, 0, 0);
                            return p0;
                        }
                        String v1 = String.valueOf((v1 + v2));
                        String v0 = "Overread allowed size end=".concat(v1);
                        a$a p0 = new a$a(v0);
                        throw p0;
                    }
                    int v7 = p0.readInt();
                    if ((v7 & 65535) != 1) {
                        if ((v7 & 65535) != 2) {
                            if ((v7 & 65535) != 3) {
                                if ((v7 & 65535) != 1000) {
                                int v7 = a.b(p0, v7);
                                int v8 = p0.dataPosition();
                                p0.setDataPosition((v8 + v7));
                                // loop back -> :goto_23
                                }
                                int v0 = a.a(p0, v7);
                                // loop back -> :goto_23
                            }
                            int v7 = a.b(p0, v7);
                            int v8 = p0.dataPosition();
                            if (v7 == 0) {
                            } else {
                                Object v6 = 0.createFromParcel(p0);
                                p0.setDataPosition((v8 + v7));
                            }
                            // loop back -> :goto_23
                        }
                        int v5 = a.b(p0, v7);
                        int v7 = p0.dataPosition();
                        if (v5 == 0) {
                            // loop back -> :goto_23
                        }
                        String v8 = p0.readString();
                        p0.setDataPosition((v7 + 0));
                        // loop back -> :goto_23
                    }
                    int v2 = a.a(p0, (v7 + 0));
                    // loop back -> :goto_23
                }
            }
            StringBuilder v0 = new StringBuilder("Size read is invalid start=");
            v0.append(v2);
            v0.append(" end=");
            v0.append(v1);
            String v0 = v0.toString();
            a$a p0 = new a$a(v0);
            throw p0;
        }
        StringBuilder v1 = new StringBuilder("Expected object header. Got 0x");
        String v0 = Integer.toHexString(v0);
        v1.append(v0);
        String v0 = v1.toString();
        a$a p0 = new a$a(v0);
        throw p0;
    }

    public final Object[] newArray(int p0) {
        return new Status[][p0];
    }

}