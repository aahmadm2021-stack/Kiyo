package org.bson.types;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.bson.c;

// Source file: SourceFile
// Generic Signature: Ljava/util/ArrayList<Ljava/lang/Object;>;Lorg/bson/c;
public class BasicBSONList extends java.util.ArrayList implements org.bson.c {
    private static final long serialVersionUID;

    public BasicBSONList() {
        super();
    }

    int _getInt(String p0) {
        int p0 = this._getInt(p0, 1);
        return p0;
    }

    int _getInt(String p0, boolean p1) {
        try {
            int p0 = Integer.parseInt(p0);
        }
        return p0;
        catch (Exception e) {
            if (p1 == 0) {
                return -1;
            }
            StringBuilder v0 = new StringBuilder();
            v0.append("BasicBSONList can only work with numeric keys, not: [");
            v0.append(-1);
            v0.append("]");
            String p0 = v0.toString();
            IllegalArgumentException p1 = new IllegalArgumentException(p0);
            throw p1;
        }
    }

    public boolean containsField(String p0) {
        int p0 = this._getInt(p0, 0);
        if (p0 < 0) {
            return 0;
        }
        if (p0 >= 0) {
            int v1 = this.size();
            if (p0 < v1) {
            }
        }
        return 1;
    }

    @Deprecated
    public boolean containsKey(String p0) {
        boolean p0 = this.containsField(p0);
        return p0;
    }

    public Object get(String p0) {
        int p0 = this._getInt(p0);
        if (p0 < 0) {
            return 0;
        }
        int v1 = this.size();
        if (p0 >= v1) {
            return 0;
        }
        Object p0 = this.get(p0);
        return p0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set keySet() {
        int v1 = this.size();
        a v0 = new a(v1);
        return v0;
    }

    public Object put(int p0, Object p1) {
        int v0 = this.size();
        if (p0 >= v0) {
            this.add(0);
            // loop back -> :goto_0
        }
        this.set(p0, p1);
        return p1;
    }

    public Object put(String p0, Object p1) {
        int p0 = this._getInt(p0);
        Object p0 = this.put(p0, p1);
        return p0;
    }

    public void putAll(java.util.Map p0) {
        Set p0 = p0.entrySet();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            Object v1 = ((Map$Entry) v0).getKey();
            String v1 = v1.toString();
            Object v0 = ((Map$Entry) v0).getValue();
            this.put(v1, v0);
            // loop back -> :goto_8
        }
    }

    public void putAll(org.bson.c p0) {
        Set v0 = p0.keySet();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            Object v2 = p0.get(((String) v1));
            this.put(((String) v1), v2);
            // loop back -> :goto_8
        }
    }

    public Object removeField(String p0) {
        int p0 = this._getInt(p0);
        if (p0 < 0) {
            return 0;
        }
        int v1 = this.size();
        if (p0 >= v1) {
            return 0;
        }
        Object p0 = this.remove(p0);
        return p0;
    }

    public java.util.Map toMap() {
        HashMap v0 = new HashMap();
        Set v1 = this.keySet();
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            String v3 = String.valueOf(v2);
            Object v3 = this.get(v3);
            v0.put(v2, v3);
            // loop back -> :goto_d
        }
        return v0;
    }

}