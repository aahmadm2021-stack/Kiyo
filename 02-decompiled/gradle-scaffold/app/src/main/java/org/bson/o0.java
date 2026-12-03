package org.bson;

import java.util.Collection;
import java.util.Iterator;

// Source file: SourceFile
abstract class o0 {
    public static String a(String p0, java.util.Collection p1) {
        StringBuilder v0 = new StringBuilder();
        Iterator p1 = p1.iterator();
        boolean v1 = p1.hasNext();
        if (v1 != 0) {
            Object v1 = p1.next();
            v0.append(v1);
            boolean v1 = p1.hasNext();
            if (v1 == 0) {
            } else {
                v0.append(p0);
                // loop back -> :goto_9
            }
        }
        String p0 = v0.toString();
        return p0;
    }

}