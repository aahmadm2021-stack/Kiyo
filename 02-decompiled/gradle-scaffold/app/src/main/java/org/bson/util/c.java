package org.bson.util;

import gc.a;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

// Source file: SourceFile
final class c implements java.util.Map, org.bson.util.e {
    private final java.util.concurrent.ConcurrentMap a;
    private final org.bson.util.e b;

    c(java.util.concurrent.ConcurrentMap p0, org.bson.util.e p1) {
        super();
        Object p0 = a.d("map", p0);
        this.a = ((ConcurrentMap) p0);
        Object p0 = a.d("function", p1);
        this.b = ((e) p0);
    }

    public static java.util.Map b(org.bson.util.e p0) {
        d v1 = d.j();
        c v0 = new c(v1, p0);
        return v0;
    }

    public Object apply(Object p0) {
        Object p0 = this.get(p0);
        return p0;
    }

    public void clear() {
        this.a.clear();
    }

    public boolean containsKey(Object p0) {
        boolean p0 = this.a.containsKey(p0);
        return p0;
    }

    public boolean containsValue(Object p0) {
        boolean p0 = this.a.containsValue(p0);
        return p0;
    }

    public java.util.Set entrySet() {
        Set v0 = this.a.entrySet();
        return v0;
    }

    public boolean equals(Object p0) {
        boolean p0 = this.a.equals(p0);
        return p0;
    }

    public Object get(Object p0) {
        Object v0 = this.a.get(p0);
        if (v0 != 0) {
            return v0;
        }
        Object v0 = this.b.apply(p0);
        if (v0 == 0) {
            return 0;
        }
        this.a.putIfAbsent(0, v0);
        // loop back -> :goto_0
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

    public boolean isEmpty() {
        boolean v0 = this.a.isEmpty();
        return v0;
    }

    public java.util.Set keySet() {
        Set v0 = this.a.keySet();
        return v0;
    }

    public Object put(Object p0, Object p1) {
        Object p0 = this.a.put(p0, p1);
        return p0;
    }

    public void putAll(java.util.Map p0) {
        this.a.putAll(p0);
    }

    public Object putIfAbsent(Object p0, Object p1) {
        Object p0 = this.a.putIfAbsent(p0, p1);
        return p0;
    }

    public Object remove(Object p0) {
        Object p0 = this.a.remove(p0);
        return p0;
    }

    public boolean remove(Object p0, Object p1) {
        boolean p0 = this.a.remove(p0, p1);
        return p0;
    }

    public Object replace(Object p0, Object p1) {
        Object p0 = this.a.replace(p0, p1);
        return p0;
    }

    public boolean replace(Object p0, Object p1, Object p2) {
        boolean p0 = this.a.replace(p0, p1, p2);
        return p0;
    }

    public int size() {
        int v0 = this.a.size();
        return v0;
    }

    public java.util.Collection values() {
        Collection v0 = this.a.values();
        return v0;
    }

}