package org.bson;

import gc.a;
import hc.c;
import java.io.StringWriter;
import java.io.Writer;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.bson.codecs.l0;
import org.bson.codecs.o0;
import org.bson.codecs.p0;
import org.bson.codecs.q0;
import org.bson.codecs.t0;
import org.bson.codecs.u0;
import org.bson.json.a0;
import org.bson.json.u;
import org.bson.json.z;
import org.bson.types.ObjectId;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Object;Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;Ljava/io/Serializable;
public class Document implements java.util.Map, java.io.Serializable {
    private static final long serialVersionUID;
    private final java.util.LinkedHashMap documentAsMap;

    public Document() {
        super();
        LinkedHashMap v0 = new LinkedHashMap();
        this.documentAsMap = v0;
    }

    public Document(String p0, Object p1) {
        super();
        LinkedHashMap v0 = new LinkedHashMap();
        this.documentAsMap = v0;
        v0.put(p0, p1);
    }

    // Signature: (Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)V
    public Document(java.util.Map p0) {
        super();
        LinkedHashMap v0 = new LinkedHashMap(p0);
        this.documentAsMap = v0;
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/lang/Object;Ljava/lang/Class<TT;>;Ljava/util/List<TT;>;)Ljava/util/List<TT;>;
    private java.util.List constructValuesList(Object p0, Class p1, java.util.List p2) {
        Object p0 = this.get(p0, List.class);
        if (((List) p0) == 0) {
            return p2;
        }
        Iterator p2 = ((List) p0).iterator();
        boolean v0 = p2.hasNext();
        if (v0 != 0) {
            Object v0 = p2.next();
            Class v0 = v0.getClass();
            boolean v0 = p1.isAssignableFrom(v0);
            if (v0 != 0) {
                // loop back -> :goto_f
            }
            String p1 = p1.getName();
            new Object[][1][0] = p1;
            String p1 = String.format("List element cannot be cast to %s", new Object[][1]);
            ClassCastException p0 = new ClassCastException(p1);
            throw p0;
        }
        return p0;
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/util/List<*>;Ljava/lang/Class<TT;>;TT;)TT;
    private Object getEmbeddedValue(java.util.List p0, Class p1, Object p2) {
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            Object v0 = ((Document) this).get(v1);
            if ((v0 instanceof Document) != 0) { /* -> :cond_5 */ }
            if (v0 == 0) {
                return p2;
            }
            boolean v2 = p0.hasNext();
            if (v2 == 0) {
                // loop back -> :goto_5
            }
            new Object[][2][0] = v1;
            Class p2 = v0.getClass();
            String p2 = p2.getName();
            new Object[][2][1] = p2;
            String p1 = String.format("At key %s, the value is not a Document (%s)", new Object[][2]);
            ClassCastException p0 = new ClassCastException(p1);
            throw p0;
        }
        if (p1 != 0) {
            Object v0 = p1.cast(1);
        }
        return v0;
    }

    public static org.bson.Document parse(String p0) {
        q0 v0 = new q0();
        Document p0 = Document.parse(p0, v0);
        return p0;
    }

    // Signature: (Ljava/lang/String;Lorg/bson/codecs/o0;)Lorg/bson/Document;
    public static org.bson.Document parse(String p0, org.bson.codecs.o0 p1) {
        a.d("codec", p1);
        u v0 = new u(p0);
        p0$b p0 = p0.a();
        p0 p0 = p0.a();
        Object p0 = p1.b(v0, p0);
        return ((Document) p0);
    }

    public org.bson.Document append(String p0, Object p1) {
        this.documentAsMap.put(p0, p1);
        return this;
    }

    public void clear() {
        this.documentAsMap.clear();
    }

    public boolean containsKey(Object p0) {
        boolean p0 = this.documentAsMap.containsKey(p0);
        return p0;
    }

    public boolean containsValue(Object p0) {
        boolean p0 = this.documentAsMap.containsValue(p0);
        return p0;
    }

    // Signature: ()Ljava/util/Set<Ljava/util/Map$Entry<Ljava/lang/String;Ljava/lang/Object;>;>;
    public java.util.Set entrySet() {
        Set v0 = this.documentAsMap.entrySet();
        return v0;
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
                boolean p0 = this.documentAsMap.equals(((Document) p0).documentAsMap);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public Object get(Object p0) {
        Object p0 = this.documentAsMap.get(p0);
        return p0;
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/lang/Object;Ljava/lang/Class<TT;>;)TT;
    public Object get(Object p0, Class p1) {
        a.d("clazz", p1);
        Object p0 = this.documentAsMap.get(p0);
        Object p0 = p1.cast(p0);
        return p0;
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/lang/Object;TT;)TT;
    public Object get(Object p0, Object p1) {
        a.d("defaultValue", p1);
        Object p0 = this.documentAsMap.get(p0);
        if (p0 == 0) {
        } else {
        }
        return p0;
    }

    public Boolean getBoolean(Object p0) {
        Object p0 = this.get(p0);
        return ((Boolean) p0);
    }

    public boolean getBoolean(Object p0, boolean p1) {
        Boolean p1 = Boolean.valueOf(p1);
        Object p0 = this.get(p0, p1);
        boolean p0 = ((Boolean) p0).booleanValue();
        return p0;
    }

    public java.util.Date getDate(Object p0) {
        Object p0 = this.get(p0);
        return ((Date) p0);
    }

    public Double getDouble(Object p0) {
        Object p0 = this.get(p0);
        return ((Double) p0);
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/util/List<*>;Ljava/lang/Class<TT;>;)TT;
    public Object getEmbedded(java.util.List p0, Class p1) {
        a.d("keys", p0);
        boolean v1 = p0.isEmpty();
        a.a("keys", (v1 ^ 1));
        a.d("clazz", p1);
        Object p0 = this.getEmbeddedValue(p0, p1, 0);
        return p0;
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/util/List<*>;TT;)TT;
    public Object getEmbedded(java.util.List p0, Object p1) {
        a.d("keys", p0);
        boolean v1 = p0.isEmpty();
        a.a("keys", (v1 ^ 1));
        a.d("defaultValue", p1);
        Object p0 = this.getEmbeddedValue(p0, 0, p1);
        return p0;
    }

    public int getInteger(Object p0, int p1) {
        Integer p1 = Integer.valueOf(p1);
        Object p0 = this.get(p0, p1);
        int p0 = ((Integer) p0).intValue();
        return p0;
    }

    public Integer getInteger(Object p0) {
        Object p0 = this.get(p0);
        return ((Integer) p0);
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/lang/Object;Ljava/lang/Class<TT;>;)Ljava/util/List<TT;>;
    public java.util.List getList(Object p0, Class p1) {
        a.d("clazz", p1);
        List p0 = this.constructValuesList(p0, p1, 0);
        return p0;
    }

    // Signature: <T:Ljava/lang/Object;>(Ljava/lang/Object;Ljava/lang/Class<TT;>;Ljava/util/List<TT;>;)Ljava/util/List<TT;>;
    public java.util.List getList(Object p0, Class p1, java.util.List p2) {
        a.d("defaultValue", p2);
        a.d("clazz", p1);
        List p0 = this.constructValuesList(p0, p1, p2);
        return p0;
    }

    public Long getLong(Object p0) {
        Object p0 = this.get(p0);
        return ((Long) p0);
    }

    public org.bson.types.ObjectId getObjectId(Object p0) {
        Object p0 = this.get(p0);
        return ((ObjectId) p0);
    }

    public String getString(Object p0) {
        Object p0 = this.get(p0);
        return ((String) p0);
    }

    public int hashCode() {
        int v0 = this.documentAsMap.hashCode();
        return v0;
    }

    public boolean isEmpty() {
        boolean v0 = this.documentAsMap.isEmpty();
        return v0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set keySet() {
        Set v0 = this.documentAsMap.keySet();
        return v0;
    }

    public Object put(Object p0, Object p1) {
        Object p0 = this.put(((String) p0), p1);
        return p0;
    }

    public Object put(String p0, Object p1) {
        Object p0 = this.documentAsMap.put(p0, p1);
        return p0;
    }

    // Signature: (Ljava/util/Map<+Ljava/lang/String;*>;)V
    public void putAll(java.util.Map p0) {
        this.documentAsMap.putAll(p0);
    }

    public Object remove(Object p0) {
        Object p0 = this.documentAsMap.remove(p0);
        return p0;
    }

    public int size() {
        int v0 = this.documentAsMap.size();
        return v0;
    }

    // Signature: <C:Ljava/lang/Object;>(Ljava/lang/Class<TC;>;Lhc/c;)Lorg/bson/BsonDocument;
    public org.bson.BsonDocument toBsonDocument(Class p0, hc.c p1) {
        l0 p1 = p1.get(Document.class);
        BsonDocumentWrapper p0 = new BsonDocumentWrapper(this, p1);
        return p0;
    }

    public String toJson() {
        a0 v0 = new a0();
        String v0 = this.toJson(v0);
        return v0;
    }

    // Signature: (Lorg/bson/codecs/t0;)Ljava/lang/String;
    public String toJson(org.bson.codecs.t0 p0) {
        a0 v0 = new a0();
        String p0 = this.toJson(v0, p0);
        return p0;
    }

    public String toJson(org.bson.json.a0 p0) {
        q0 v0 = new q0();
        String p0 = this.toJson(p0, v0);
        return p0;
    }

    // Signature: (Lorg/bson/json/a0;Lorg/bson/codecs/t0;)Ljava/lang/String;
    public String toJson(org.bson.json.a0 p0, org.bson.codecs.t0 p1) {
        StringWriter v1 = new StringWriter();
        z v0 = new z(v1, p0);
        u0$b p0 = u0.a();
        u0 p0 = p0.b();
        p1.a(v0, this, p0);
        Writer p0 = v0.U1();
        String p0 = p0.toString();
        return p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("Document{");
        v0.append(this.documentAsMap);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // Signature: ()Ljava/util/Collection<Ljava/lang/Object;>;
    public java.util.Collection values() {
        Collection v0 = this.documentAsMap.values();
        return v0;
    }

}