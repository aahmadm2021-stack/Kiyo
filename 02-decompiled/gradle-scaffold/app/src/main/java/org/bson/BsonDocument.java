package org.bson;

import java.io.InvalidObjectException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jc.a;
import jc.f;
import org.bson.codecs.m;
import org.bson.codecs.p0;
import org.bson.codecs.u0;
import org.bson.json.a0;
import org.bson.json.u;
import org.bson.json.z;

// Source file: SourceFile
// Generic Signature: Lorg/bson/g0;Ljava/util/Map<Ljava/lang/String;Lorg/bson/g0;>;Ljava/lang/Cloneable;Ljava/io/Serializable;
public class BsonDocument extends org.bson.g0 implements java.util.Map, Cloneable, java.io.Serializable {
    private static final long serialVersionUID;
    private final java.util.Map map;

    public BsonDocument() {
        super();
        LinkedHashMap v0 = new LinkedHashMap();
        this.map = v0;
    }

    public BsonDocument(String p0, org.bson.g0 p1) {
        super();
        LinkedHashMap v0 = new LinkedHashMap();
        this.map = v0;
        this.put(p0, p1);
    }

    // Signature: (Ljava/util/List<Lorg/bson/q;>;)V
    public BsonDocument(java.util.List p0) {
        super();
        LinkedHashMap v0 = new LinkedHashMap();
        this.map = v0;
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            String v1 = ((q) v0).a();
            g0 v0 = ((q) v0).b();
            this.put(v1, v0);
            // loop back -> :goto_e
        }
    }

    public static org.bson.BsonDocument parse(String p0) {
        m v0 = new m();
        u v1 = new u(p0);
        p0$b p0 = p0.a();
        p0 p0 = p0.a();
        BsonDocument p0 = v0.e(v1, p0);
        return p0;
    }

    private void readObject(java.io.ObjectInputStream p0) {
        InvalidObjectException p0 = new InvalidObjectException("Proxy required");
        throw p0;
    }

    private void throwIfKeyAbsent(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 != 0) {
            return;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("Document does not contain key ");
        v1.append(p0);
        String p0 = v1.toString();
        BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
        throw v0;
    }

    private Object writeReplace() {
        BsonDocument$SerializationProxy v0 = new BsonDocument$SerializationProxy(this);
        return v0;
    }

    public org.bson.BsonDocument append(String p0, org.bson.g0 p1) {
        this.put(p0, p1);
        return this;
    }

    public org.bson.a0 asBsonReader() {
        n v0 = new n(this);
        return v0;
    }

    public void clear() {
        this.map.clear();
    }

    public Object clone() {
        BsonDocument v0 = this.clone();
        return v0;
    }

    public org.bson.BsonDocument clone() {
        BsonDocument v0 = new BsonDocument();
        Set v1 = this.entrySet();
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            Object v4 = ((Map$Entry) v2).getValue();
            BsonType v4 = ((g0) v4).getBsonType();
            int v4 = v4.ordinal();
            if (BsonDocument$a.a[v4] != 1) {
                if (BsonDocument$a.a[v4] != 2) {
                    if (BsonDocument$a.a[v4] != 3) {
                        if (BsonDocument$a.a[v4] != 4) {
                            Object v3 = ((Map$Entry) v2).getKey();
                            Object v2 = ((Map$Entry) v2).getValue();
                            v0.put(((String) v3), ((g0) v2));
                            // loop back -> :goto_d
                        }
                        Object v3 = ((g0) v2).getKey();
                        Object v2 = ((g0) v2).getValue();
                        u v2 = ((g0) v2).asJavaScriptWithScope();
                        u v2 = u.e(v2);
                        v0.put(((String) v3), v2);
                        // loop back -> :goto_d
                    }
                    Object v3 = v2.getKey();
                    Object v2 = v2.getValue();
                    f v2 = ((g0) v2).asBinary();
                    f v2 = f.e(v2);
                    v0.put(((String) v3), v2);
                    // loop back -> :goto_d
                }
                Object v3 = v2.getKey();
                Object v2 = v2.getValue();
                e v2 = ((g0) v2).asArray();
                e v2 = v2.clone();
                v0.put(((String) v3), v2);
                // loop back -> :goto_d
            }
            Object v3 = v2.getKey();
            Object v2 = v2.getValue();
            BsonDocument v2 = ((g0) v2).asDocument();
            BsonDocument v2 = v2.clone();
            v0.put(((String) v3), v2);
            // loop back -> :goto_d
        }
        return v0;
    }

    public boolean containsKey(Object p0) {
        boolean p0 = this.map.containsKey(p0);
        return p0;
    }

    public boolean containsValue(Object p0) {
        boolean p0 = this.map.containsValue(p0);
        return p0;
    }

    // Signature: ()Ljava/util/Set<Ljava/util/Map$Entry<Ljava/lang/String;Lorg/bson/g0;>;>;
    public java.util.Set entrySet() {
        Set v0 = this.map.entrySet();
        return v0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if ((1 instanceof BsonDocument) == 0) {
            return 0;
        }
        Set v0 = this.entrySet();
        Set p0 = ((BsonDocument) 0).entrySet();
        boolean p0 = v0.equals(p0);
        return p0;
    }

    public Object get(Object p0) {
        g0 p0 = this.get(p0);
        return p0;
    }

    public org.bson.g0 get(Object p0) {
        Object p0 = this.map.get(p0);
        return ((g0) p0);
    }

    public org.bson.g0 get(Object p0, org.bson.g0 p1) {
        g0 p0 = this.get(p0);
        if (p0 != 0) {
        }
        return p0;
    }

    public org.bson.e getArray(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        e p0 = p0.asArray();
        return p0;
    }

    public org.bson.e getArray(Object p0, org.bson.e p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        e p0 = p0.asArray();
        return p0;
    }

    public org.bson.f getBinary(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        f p0 = p0.asBinary();
        return p0;
    }

    public org.bson.f getBinary(Object p0, org.bson.f p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        f p0 = p0.asBinary();
        return p0;
    }

    public org.bson.j getBoolean(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        j p0 = p0.asBoolean();
        return p0;
    }

    public org.bson.j getBoolean(Object p0, org.bson.j p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        j p0 = p0.asBoolean();
        return p0;
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.DOCUMENT;
    }

    public org.bson.k getDateTime(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        k p0 = p0.asDateTime();
        return p0;
    }

    public org.bson.k getDateTime(Object p0, org.bson.k p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        k p0 = p0.asDateTime();
        return p0;
    }

    public org.bson.m getDecimal128(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        m p0 = p0.asDecimal128();
        return p0;
    }

    public org.bson.m getDecimal128(Object p0, org.bson.m p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        m p0 = p0.asDecimal128();
        return p0;
    }

    public org.bson.BsonDocument getDocument(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        BsonDocument p0 = p0.asDocument();
        return p0;
    }

    public org.bson.BsonDocument getDocument(Object p0, org.bson.BsonDocument p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        BsonDocument p0 = p0.asDocument();
        return p0;
    }

    public org.bson.p getDouble(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        p p0 = p0.asDouble();
        return p0;
    }

    public org.bson.p getDouble(Object p0, org.bson.p p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        p p0 = p0.asDouble();
        return p0;
    }

    public String getFirstKey() {
        Set v0 = this.keySet();
        Iterator v0 = v0.iterator();
        Object v0 = v0.next();
        return ((String) v0);
    }

    public org.bson.r getInt32(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        r p0 = p0.asInt32();
        return p0;
    }

    public org.bson.r getInt32(Object p0, org.bson.r p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        r p0 = p0.asInt32();
        return p0;
    }

    public org.bson.s getInt64(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        s p0 = p0.asInt64();
        return p0;
    }

    public org.bson.s getInt64(Object p0, org.bson.s p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        s p0 = p0.asInt64();
        return p0;
    }

    public org.bson.y getNumber(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        y p0 = p0.asNumber();
        return p0;
    }

    public org.bson.y getNumber(Object p0, org.bson.y p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        y p0 = p0.asNumber();
        return p0;
    }

    public org.bson.z getObjectId(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        z p0 = p0.asObjectId();
        return p0;
    }

    public org.bson.z getObjectId(Object p0, org.bson.z p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        z p0 = p0.asObjectId();
        return p0;
    }

    public org.bson.b0 getRegularExpression(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        b0 p0 = p0.asRegularExpression();
        return p0;
    }

    public org.bson.b0 getRegularExpression(Object p0, org.bson.b0 p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        b0 p0 = p0.asRegularExpression();
        return p0;
    }

    public org.bson.c0 getString(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        c0 p0 = p0.asString();
        return p0;
    }

    public org.bson.c0 getString(Object p0, org.bson.c0 p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        c0 p0 = p0.asString();
        return p0;
    }

    public org.bson.e0 getTimestamp(Object p0) {
        this.throwIfKeyAbsent(p0);
        g0 p0 = this.get(p0);
        e0 p0 = p0.asTimestamp();
        return p0;
    }

    public org.bson.e0 getTimestamp(Object p0, org.bson.e0 p1) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return p1;
        }
        g0 p0 = this.get(p0);
        e0 p0 = p0.asTimestamp();
        return p0;
    }

    public int hashCode() {
        Set v0 = this.entrySet();
        int v0 = v0.hashCode();
        return v0;
    }

    public boolean isArray(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isArray();
        return p0;
    }

    public boolean isBinary(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isBinary();
        return p0;
    }

    public boolean isBoolean(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isBoolean();
        return p0;
    }

    public boolean isDateTime(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isDateTime();
        return p0;
    }

    public boolean isDecimal128(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isDecimal128();
        return p0;
    }

    public boolean isDocument(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isDocument();
        return p0;
    }

    public boolean isDouble(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isDouble();
        return p0;
    }

    public boolean isEmpty() {
        boolean v0 = this.map.isEmpty();
        return v0;
    }

    public boolean isInt32(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isInt32();
        return p0;
    }

    public boolean isInt64(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isInt64();
        return p0;
    }

    public boolean isNull(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isNull();
        return p0;
    }

    public boolean isNumber(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isNumber();
        return p0;
    }

    public boolean isObjectId(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isObjectId();
        return p0;
    }

    public boolean isString(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isString();
        return p0;
    }

    public boolean isTimestamp(Object p0) {
        boolean v0 = this.containsKey(p0);
        if (v0 == 0) {
            return 0;
        }
        g0 p0 = this.get(0);
        boolean p0 = p0.isTimestamp();
        return p0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set keySet() {
        Set v0 = this.map.keySet();
        return v0;
    }

    public Object put(Object p0, Object p1) {
        g0 p0 = this.put(((String) p0), ((g0) p1));
        return p0;
    }

    public org.bson.g0 put(String p0, org.bson.g0 p1) {
        if (p1 != 0) {
            boolean v2 = p0.contains("��");
            if (v2 == 0) {
                Object p0 = this.map.put(p0, p1);
                return ((g0) p0);
            }
            new Object[][2][0] = ((g0) p0);
            int p0 = ((g0) p0).indexOf(0);
            Integer p0 = Integer.valueOf(p0);
            new Object[][2][this.map] = p0;
            String p0 = String.format("BSON cstring '%s' is not valid because it contains a null character at index %d", new Object[][2]);
            BSONException p1 = new BSONException(p0);
            throw p1;
        }
        new Object[][this.map][0] = p0;
        String p0 = String.format("The value for key %s can not be null", new Object[][this.map]);
        IllegalArgumentException p1 = new IllegalArgumentException(p0);
        throw p1;
    }

    // Signature: (Ljava/util/Map<+Ljava/lang/String;+Lorg/bson/g0;>;)V
    public void putAll(java.util.Map p0) {
        Set p0 = p0.entrySet();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            Object v1 = ((Map$Entry) v0).getKey();
            Object v0 = ((Map$Entry) v0).getValue();
            this.put(((String) v1), ((g0) v0));
            // loop back -> :goto_8
        }
    }

    public Object remove(Object p0) {
        g0 p0 = this.remove(p0);
        return p0;
    }

    public org.bson.g0 remove(Object p0) {
        Object p0 = this.map.remove(p0);
        return ((g0) p0);
    }

    public int size() {
        int v0 = this.map.size();
        return v0;
    }

    // Signature: <C:Ljava/lang/Object;>(Ljava/lang/Class<TC;>;Lhc/c;)Lorg/bson/BsonDocument;
    public org.bson.BsonDocument toBsonDocument(Class p0, hc.c p1) {
        return this;
    }

    public String toJson() {
        a0 v0 = new a0();
        String v0 = this.toJson(v0);
        return v0;
    }

    public String toJson(org.bson.json.a0 p0) {
        StringWriter v0 = new StringWriter();
        m v1 = new m();
        z v2 = new z(v0, p0);
        u0$b p0 = u0.a();
        u0 p0 = p0.b();
        v1.f(v2, this, p0);
        String p0 = v0.toString();
        return p0;
    }

    public String toString() {
        String v0 = this.toJson();
        return v0;
    }

    // Signature: ()Ljava/util/Collection<Lorg/bson/g0;>;
    public java.util.Collection values() {
        Collection v0 = this.map.values();
        return v0;
    }

    // === Inner / Anonymous Class: BsonDocument$a ===
    // Source file: SourceFile
    abstract class BsonDocument$a {
        static final int[] a;

        static {
            BsonType[] v0 = BsonType.values();
            BsonDocument$a.a = new int[][v0.length];
            try {
                int v1 = BsonType.DOCUMENT.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = BsonType.ARRAY.ordinal();
                    BsonDocument$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = BsonType.BINARY.ordinal();
                        BsonDocument$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = BsonType.JAVASCRIPT_WITH_SCOPE.ordinal();
                            BsonDocument$a.a[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: BsonDocument$SerializationProxy ===
    // Source file: SourceFile
    class BsonDocument$SerializationProxy implements java.io.Serializable {
        private static final long serialVersionUID;
        private final byte[] bytes;

        BsonDocument$SerializationProxy(org.bson.BsonDocument p0) {
            super();
            a v0 = new a();
            m v1 = new m();
            h v2 = new h(v0);
            u0$b v3 = u0.a();
            u0 v3 = v3.b();
            v1.f(v2, p0, v3);
            int p0 = v0.f();
            this.bytes = new byte[][p0];
            List p0 = v0.P();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                byte[] v2 = ((j0) v1).e();
                int v3 = ((j0) v1).d();
                int v5 = ((j0) v1).c();
                System.arraycopy(v2, v3, this.bytes, 0, v5);
                int v1 = ((j0) v1).d();
                // loop back -> :goto_2e
            }
        }

        private Object readResolve() {
            m v0 = new m();
            ByteBuffer v2 = ByteBuffer.wrap(this.bytes);
            ByteBuffer v2 = v2.order(ByteOrder.LITTLE_ENDIAN);
            g v1 = new g(v2);
            p0$b v2 = p0.a();
            p0 v2 = v2.a();
            BsonDocument v0 = v0.e(v1, v2);
            return v0;
        }

    }
}
