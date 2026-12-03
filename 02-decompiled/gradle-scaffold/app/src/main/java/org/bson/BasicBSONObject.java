package org.bson;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.bson.types.BasicBSONList;
import org.bson.types.ObjectId;

// Source file: SourceFile
// Generic Signature: Ljava/util/LinkedHashMap<Ljava/lang/String;Ljava/lang/Object;>;Lorg/bson/c;
public class BasicBSONObject extends java.util.LinkedHashMap implements org.bson.c {
    private static final long serialVersionUID;

    public BasicBSONObject() {
        super();
    }

    public BasicBSONObject(int p0) {
        super(p0);
    }

    public BasicBSONObject(String p0, Object p1) {
        super();
        this.put(p0, p1);
    }

    public BasicBSONObject(java.util.Map p0) {
        super(p0);
    }

    private static Object canonicalize(Object p0) {
        if ((p0 instanceof c) != 0) {
            if ((p0 instanceof BasicBSONList) == 0) {
                BasicBSONObject p0 = BasicBSONObject.canonicalizeBSONObject(((c) p0));
                return p0;
            }
        }
        if ((p0 instanceof List) != 0) {
            List p0 = BasicBSONObject.canonicalizeList(((List) p0));
            return p0;
        }
        if ((p0 instanceof Map) != 0) {
            Map p0 = BasicBSONObject.canonicalizeMap(((Map) p0));
        }
        return p0;
    }

    private static org.bson.BasicBSONObject canonicalizeBSONObject(org.bson.c p0) {
        BasicBSONObject v0 = new BasicBSONObject();
        Set v2 = p0.keySet();
        TreeSet v1 = new TreeSet(v2);
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            Object v3 = p0.get(((String) v2));
            Object v3 = BasicBSONObject.canonicalize(v3);
            v0.put(((String) v2), v3);
            // loop back -> :goto_12
        }
        return v0;
    }

    // Signature: (Ljava/util/List<Ljava/lang/Object;>;)Ljava/util/List;
    private static java.util.List canonicalizeList(java.util.List p0) {
        int v1 = p0.size();
        ArrayList v0 = new ArrayList(v1);
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            Object v1 = BasicBSONObject.canonicalize(v1);
            v0.add(v1);
            // loop back -> :goto_d
        }
        return v0;
    }

    // Signature: (Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;
    private static java.util.Map canonicalizeMap(java.util.Map p0) {
        int v1 = p0.size();
        LinkedHashMap v0 = new LinkedHashMap(v1);
        Set v2 = p0.keySet();
        TreeSet v1 = new TreeSet(v2);
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            Object v3 = p0.get(((String) v2));
            Object v3 = BasicBSONObject.canonicalize(v3);
            v0.put(((String) v2), v3);
            // loop back -> :goto_16
        }
        return v0;
    }

    private byte[] encode() {
        b v0 = this.getEncoder();
        byte[] v0 = v0.a(this);
        return v0;
    }

    private org.bson.b getEncoder() {
        d v0 = new d();
        return v0;
    }

    private int toInt(Object p0) {
        if ((p0 instanceof Number) != 0) {
            int p0 = ((Number) p0).intValue();
            return p0;
        }
        if ((p0 instanceof Boolean) != 0) {
            boolean p0 = ((Boolean) p0).booleanValue();
            return p0;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("can't convert: ");
        Class p0 = p0.getClass();
        String p0 = p0.getName();
        v1.append(p0);
        v1.append(" to int");
        String p0 = v1.toString();
        IllegalArgumentException v0 = new IllegalArgumentException(p0);
        throw v0;
    }

    public org.bson.BasicBSONObject append(String p0, Object p1) {
        this.put(p0, p1);
        return this;
    }

    public boolean containsField(String p0) {
        boolean p0 = this.containsKey(p0);
        return p0;
    }

    @Deprecated
    public boolean containsKey(String p0) {
        boolean p0 = this.containsField(p0);
        return p0;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return 1;
        }
        if ((1 instanceof c) == 0) {
            return 0;
        }
        Set v0 = this.keySet();
        Set v2 = ((c) 1).keySet();
        boolean v0 = v0.equals(v2);
        if (v0 == 0) {
            return 0;
        }
        b v0 = this.getEncoder();
        BasicBSONObject v1 = BasicBSONObject.canonicalizeBSONObject(this);
        byte[] v0 = v0.a(v1);
        b v1 = this.getEncoder();
        BasicBSONObject p0 = BasicBSONObject.canonicalizeBSONObject(((c) 1));
        byte[] p0 = v1.a(p0);
        boolean p0 = Arrays.equals(v0, p0);
        return p0;
    }

    public Object get(String p0) {
        Object p0 = this.get(p0);
        return p0;
    }

    public boolean getBoolean(String p0) {
        boolean p0 = this.getBoolean(p0, 0);
        return p0;
    }

    public boolean getBoolean(String p0, boolean p1) {
        Object p0 = this.get(p0);
        if (p0 == 0) {
            return p1;
        }
        if ((p0 instanceof Number) != 0) {
            int p0 = ((Number) p0).intValue();
            if (p0 > 0) {
            } else {
            }
            return 0;
        }
        if ((0 instanceof Boolean) != 0) {
            boolean p0 = ((Boolean) 0).booleanValue();
            return p0;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("can't coerce to bool:");
        Class p0 = p0.getClass();
        v0.append(p0);
        String p0 = v0.toString();
        IllegalArgumentException p1 = new IllegalArgumentException(p0);
        throw p1;
    }

    public java.util.Date getDate(String p0) {
        Object p0 = this.get(p0);
        return ((Date) p0);
    }

    public java.util.Date getDate(String p0, java.util.Date p1) {
        Object p0 = this.get(p0);
        if (p0 != 0) {
        }
        return ((Date) p0);
    }

    public double getDouble(String p0) {
        Object p0 = this.get(p0);
        double v0 = ((Number) p0).doubleValue();
        return v0;
    }

    public double getDouble(String p0, double p1) {
        Object p0 = this.get(p0);
        if (p0 == 0) {
            return p1;
        }
        double p0 = ((Number) p0).doubleValue();
        return p0;
    }

    public int getInt(String p0) {
        Object v0 = this.get(p0);
        if (v0 != 0) {
            int p0 = this.toInt(v0);
            return p0;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("no value for: ");
        v1.append(p0);
        String p0 = v1.toString();
        NullPointerException v0 = new NullPointerException(p0);
        throw v0;
    }

    public int getInt(String p0, int p1) {
        Object p0 = this.get(p0);
        if (p0 == 0) {
            return p1;
        }
        int p0 = this.toInt(p0);
        return p0;
    }

    public long getLong(String p0) {
        Object p0 = this.get(p0);
        long v0 = ((Number) p0).longValue();
        return v0;
    }

    public long getLong(String p0, long p1) {
        Object p0 = this.get(p0);
        if (p0 == 0) {
            return p1;
        }
        long p0 = ((Number) p0).longValue();
        return p0;
    }

    public org.bson.types.ObjectId getObjectId(String p0) {
        Object p0 = this.get(p0);
        return ((ObjectId) p0);
    }

    public org.bson.types.ObjectId getObjectId(String p0, org.bson.types.ObjectId p1) {
        Object p0 = this.get(p0);
        if (p0 != 0) {
        }
        return ((ObjectId) p0);
    }

    public String getString(String p0) {
        Object p0 = this.get(p0);
        if (p0 == 0) {
            return 0;
        }
        String p0 = 0.toString();
        return p0;
    }

    public String getString(String p0, String p1) {
        Object p0 = this.get(p0);
        if (p0 == 0) {
            return p1;
        }
        String p0 = p0.toString();
        return p0;
    }

    public int hashCode() {
        BasicBSONObject v0 = BasicBSONObject.canonicalizeBSONObject(this);
        byte[] v0 = v0.encode();
        int v0 = Arrays.hashCode(v0);
        return v0;
    }

    public Object put(String p0, Object p1) {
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
        Object p0 = this.remove(p0);
        return p0;
    }

    public java.util.Map toMap() {
        LinkedHashMap v0 = new LinkedHashMap(this);
        return v0;
    }

}