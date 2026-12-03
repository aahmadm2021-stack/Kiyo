package org.bson;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.bson.codecs.g;
import org.bson.codecs.p0;
import org.bson.json.u;

// Source file: SourceFile
public class e extends org.bson.g0 implements java.util.List, Cloneable {
    private final java.util.List values;

    public e() {
        ArrayList v0 = new ArrayList();
        super(v0, 0);
    }

    public e(java.util.List p0) {
        super(p0, 1);
    }

    e(java.util.List p0, boolean p1) {
        super();
        if (p1 != 0) {
            ArrayList p1 = new ArrayList(p0);
            this.values = p1;
        } else {
            this.values = p0;
        }
    }

    public static org.bson.e parse(String p0) {
        g v0 = new g();
        u v1 = new u(p0);
        p0$b p0 = p0.a();
        p0 p0 = p0.a();
        e p0 = v0.d(v1, p0);
        return p0;
    }

    public void add(int p0, Object p1) {
        this.add(p0, ((g0) p1));
    }

    public void add(int p0, org.bson.g0 p1) {
        this.values.add(p0, p1);
    }

    public boolean add(Object p0) {
        boolean p0 = this.add(((g0) p0));
        return p0;
    }

    public boolean add(org.bson.g0 p0) {
        boolean p0 = this.values.add(p0);
        return p0;
    }

    public boolean addAll(int p0, java.util.Collection p1) {
        boolean p0 = this.values.addAll(p0, p1);
        return p0;
    }

    public boolean addAll(java.util.Collection p0) {
        boolean p0 = this.values.addAll(p0);
        return p0;
    }

    public void clear() {
        this.values.clear();
    }

    public Object clone() {
        e v0 = this.clone();
        return v0;
    }

    public org.bson.e clone() {
        e v0 = new e();
        Iterator v1 = this.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            BsonType v4 = ((g0) v2).getBsonType();
            int v4 = v4.ordinal();
            if (e$a.a[v4] != 1) {
                if (e$a.a[v4] != 2) {
                    if (e$a.a[v4] != 3) {
                        if (e$a.a[v4] != 4) {
                            v0.add(((g0) v2));
                            // loop back -> :goto_9
                        }
                        u v2 = ((g0) v2).asJavaScriptWithScope();
                        u v2 = u.e(v2);
                        v0.add(v2);
                        // loop back -> :goto_9
                    }
                    f v2 = v2.asBinary();
                    f v2 = f.e(v2);
                    v0.add(v2);
                    // loop back -> :goto_9
                }
                e v2 = v2.asArray();
                e v2 = v2.clone();
                v0.add(v2);
                // loop back -> :goto_9
            }
            BsonDocument v2 = v2.asDocument();
            BsonDocument v2 = v2.clone();
            v0.add(v2);
            // loop back -> :goto_9
        }
        return v0;
    }

    public boolean contains(Object p0) {
        boolean p0 = this.values.contains(p0);
        return p0;
    }

    // Signature: (Ljava/util/Collection<*>;)Z
    public boolean containsAll(java.util.Collection p0) {
        boolean p0 = this.values.containsAll(p0);
        return p0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if ((1 instanceof e) == 0) {
            return 0;
        }
        List v0 = this.getValues();
        List p0 = ((e) 0).getValues();
        boolean p0 = v0.equals(p0);
        return p0;
    }

    public Object get(int p0) {
        g0 p0 = this.get(p0);
        return p0;
    }

    public org.bson.g0 get(int p0) {
        Object p0 = this.values.get(p0);
        return ((g0) p0);
    }

    public org.bson.BsonType getBsonType() {
        return BsonType.ARRAY;
    }

    // Signature: ()Ljava/util/List<Lorg/bson/g0;>;
    public java.util.List getValues() {
        List v0 = Collections.unmodifiableList(this.values);
        return v0;
    }

    public int hashCode() {
        int v0 = this.values.hashCode();
        return v0;
    }

    public int indexOf(Object p0) {
        int p0 = this.values.indexOf(p0);
        return p0;
    }

    public boolean isEmpty() {
        boolean v0 = this.values.isEmpty();
        return v0;
    }

    // Signature: ()Ljava/util/Iterator<Lorg/bson/g0;>;
    public java.util.Iterator iterator() {
        Iterator v0 = this.values.iterator();
        return v0;
    }

    public int lastIndexOf(Object p0) {
        int p0 = this.values.lastIndexOf(p0);
        return p0;
    }

    // Signature: ()Ljava/util/ListIterator<Lorg/bson/g0;>;
    public java.util.ListIterator listIterator() {
        ListIterator v0 = this.values.listIterator();
        return v0;
    }

    // Signature: (I)Ljava/util/ListIterator<Lorg/bson/g0;>;
    public java.util.ListIterator listIterator(int p0) {
        ListIterator p0 = this.values.listIterator(p0);
        return p0;
    }

    public Object remove(int p0) {
        g0 p0 = this.remove(p0);
        return p0;
    }

    public org.bson.g0 remove(int p0) {
        Object p0 = this.values.remove(p0);
        return ((g0) p0);
    }

    public boolean remove(Object p0) {
        boolean p0 = this.values.remove(p0);
        return p0;
    }

    public boolean removeAll(java.util.Collection p0) {
        boolean p0 = this.values.removeAll(p0);
        return p0;
    }

    public boolean retainAll(java.util.Collection p0) {
        boolean p0 = this.values.retainAll(p0);
        return p0;
    }

    public Object set(int p0, Object p1) {
        g0 p0 = this.set(p0, ((g0) p1));
        return p0;
    }

    public org.bson.g0 set(int p0, org.bson.g0 p1) {
        Object p0 = this.values.set(p0, p1);
        return ((g0) p0);
    }

    public int size() {
        int v0 = this.values.size();
        return v0;
    }

    // Signature: (II)Ljava/util/List<Lorg/bson/g0;>;
    public java.util.List subList(int p0, int p1) {
        List p0 = this.values.subList(p0, p1);
        return p0;
    }

    public Object[] toArray() {
        Object[] v0 = this.values.toArray();
        return v0;
    }

    // Signature: <T:Ljava/lang/Object;>([TT;)[TT;
    public Object[] toArray(Object[] p0) {
        Object[] p0 = this.values.toArray(p0);
        return p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("BsonArray{values=");
        v0.append(this.values);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: e$a ===
    // Source file: SourceFile
    abstract class e$a {
        static final int[] a;

        static {
            BsonType[] v0 = BsonType.values();
            e$a.a = new int[][v0.length];
            try {
                int v1 = BsonType.DOCUMENT.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = BsonType.ARRAY.ordinal();
                    e$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = BsonType.BINARY.ordinal();
                        e$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = BsonType.JAVASCRIPT_WITH_SCOPE.ordinal();
                            e$a.a[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                        }
                    }
                }
            }
        }

    }
}
