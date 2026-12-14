package com.turingfd.sdk.pri_mini;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public abstract class w {
    public static final Set a = new LinkedHashSet();

    public static int a() {
        Set set = a;
        if (set.isEmpty()) {
            set.add(w4.b(w4.T0));
            set.add(w4.b(w4.U0));
            set.add(w4.b(w4.V0));
            set.add(w4.b(w4.W0));
            set.add(w4.b(w4.X0));
            set.add(w4.b(w4.Y0));
        }
        Iterator it = set.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            try {
                Class.forName((String) it.next());
                i |= 1 << i2;
            } catch (Throwable unused) {
            }
            i2++;
        }
        return i;
    }
}