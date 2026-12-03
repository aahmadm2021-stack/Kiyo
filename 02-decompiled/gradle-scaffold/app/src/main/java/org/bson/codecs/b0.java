package org.bson.codecs;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bson.BsonType;
import org.bson.Document;
import org.bson.b0;
import org.bson.e0;
import org.bson.f0;
import org.bson.l;
import org.bson.types.Binary;
import org.bson.types.Code;
import org.bson.types.CodeWithScope;
import org.bson.types.Decimal128;
import org.bson.types.MaxKey;
import org.bson.types.MinKey;
import org.bson.types.ObjectId;
import org.bson.types.Symbol;

// Source file: SourceFile
public class b0 {
    private final java.util.Map a;

    public b0() {
        Map v0 = Collections.emptyMap();
        super(v0);
    }

    public b0(java.util.Map p0) {
        super();
        HashMap v0 = new HashMap();
        this.a = v0;
        this.a();
        v0.putAll(p0);
    }

    private void a() {
        this.a.put(BsonType.ARRAY, List.class);
        this.a.put(BsonType.BINARY, Binary.class);
        this.a.put(BsonType.BOOLEAN, Boolean.class);
        this.a.put(BsonType.DATE_TIME, Date.class);
        this.a.put(BsonType.DB_POINTER, l.class);
        this.a.put(BsonType.DOCUMENT, Document.class);
        this.a.put(BsonType.DOUBLE, Double.class);
        this.a.put(BsonType.INT32, Integer.class);
        this.a.put(BsonType.INT64, Long.class);
        this.a.put(BsonType.DECIMAL128, Decimal128.class);
        this.a.put(BsonType.MAX_KEY, MaxKey.class);
        this.a.put(BsonType.MIN_KEY, MinKey.class);
        this.a.put(BsonType.JAVASCRIPT, Code.class);
        this.a.put(BsonType.JAVASCRIPT_WITH_SCOPE, CodeWithScope.class);
        this.a.put(BsonType.OBJECT_ID, ObjectId.class);
        this.a.put(BsonType.REGULAR_EXPRESSION, b0.class);
        this.a.put(BsonType.STRING, String.class);
        this.a.put(BsonType.SYMBOL, Symbol.class);
        this.a.put(BsonType.TIMESTAMP, e0.class);
        this.a.put(BsonType.UNDEFINED, f0.class);
    }

    public Class b(org.bson.BsonType p0) {
        Object p0 = this.a.get(p0);
        return ((Class) p0);
    }

    java.util.Set c() {
        Set v0 = this.a.keySet();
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
                boolean p0 = this.a.equals(((b0) p0).a);
                if (p0 == 0) {
                    return 0;
                }
                return 1;
            }
        }
        return 0;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

}