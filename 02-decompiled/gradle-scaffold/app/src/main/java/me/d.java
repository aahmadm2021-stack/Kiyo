package me;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class d {

    private static final List f٧٠١١a;

    static {
        ArrayList arrayList = new ArrayList();
        f٧٠١١a = arrayList;
        arrayList.add(new a());
    }

    static synchronized void a(c cVar) {
        if (cVar != null) {
            f٧٠١١a.add(cVar);
        }
    }

    static void b(int i, String str, String str2, Throwable th) {
        Iterator it = f٧٠١١a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).println(i, str, str2, th);
        }
    }
}