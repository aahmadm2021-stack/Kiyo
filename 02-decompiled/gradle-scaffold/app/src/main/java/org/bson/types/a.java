package org.bson.types;

import gc.a;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Source file: SourceFile
class a implements java.util.Set {
    private static final String[] b;
    private final int a;

    static {
        a.b = new String[][1024];
        if (0 < a.b.length) {
            String v2 = String.valueOf(0);
            a.b[0] = v2;
            // loop back -> :goto_7
        }
    }

    a(int p0) {
        super();
        if (p0 >= 0) {
        } else {
        }
        a.a("size >= 0", 0);
        this.a = p0;
    }

    static int a(org.bson.types.a p0) {
        return p0.a;
    }

    static String b(org.bson.types.a p0, int p1) {
        String p0 = p0.d(p1);
        return p0;
    }

    private String d(int p0) {
        if (p0 < a.b.length) {
        } else {
            String p0 = Integer.toString(a.b[p0]);
        }
        return p0;
    }

    public boolean add(Object p0) {
        boolean p0 = this.c(((String) p0));
        return p0;
    }

    public boolean addAll(java.util.Collection p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException();
        throw p0;
    }

    public boolean c(String p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException();
        throw p0;
    }

    public void clear() {
        UnsupportedOperationException v0 = new UnsupportedOperationException();
        throw v0;
    }

    public boolean contains(Object p0) {
        if ((p0 instanceof String) == 0) {
            return 0;
        }
        try {
            int p0 = Integer.parseInt(((String) p0));
            if (p0 >= 0) {
                int v0 = this.size();
            }
            if (p0 < v0) {
            }
        }
        catch (NumberFormatException e) {
            return 1;
        }
    }

    public boolean containsAll(java.util.Collection p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            boolean v0 = this.contains(v0);
            if (v0 != 0) { /* -> :cond_4 */ }
            return 0;
        }
        return 1;
    }

    public boolean isEmpty() {
        int v0 = this.size();
        if (v0 == 0) {
        } else {
        }
        return 0;
    }

    public java.util.Iterator iterator() {
        a$a v0 = new a$a(this);
        return v0;
    }

    public boolean remove(Object p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException();
        throw p0;
    }

    public boolean removeAll(java.util.Collection p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException();
        throw p0;
    }

    public boolean retainAll(java.util.Collection p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException();
        throw p0;
    }

    public int size() {
        return this.a;
    }

    public Object[] toArray() {
        int v0 = this.size();
        int v2 = this.size();
        if (0 < v2) {
            String v2 = this.d(0);
            new Object[][v0][0] = v2;
            // loop back -> :goto_7
        }
        return new Object[][v0];
    }

    public Object[] toArray(Object[] p0) {
        int v1 = this.size();
        if (p0.length >= v1) {
        } else {
            Class v0 = p0.getClass();
            Class v0 = v0.getComponentType();
            Object v0 = Array.newInstance(v0, this.a);
        }
        int v2 = this.size();
        if (0 < v2) {
            String v2 = this.d(0);
            ((Object[]) v0)[0] = v2;
            // loop back -> :goto_1a
        }
        int v2 = this.size();
        if (p0.length > v2) {
            p0[this.a] = 0;
        }
        return ((Object[]) v0);
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    class a$a implements java.util.Iterator {
        private int a;
        final org.bson.types.a b;

        a$a(org.bson.types.a p0) {
            this.b = p0;
            super();
            this.a = 0;
        }

        public String a() {
            boolean v0 = this.hasNext();
            if (v0 != 0) {
                this.a = (this.a + 1);
                String v0 = a.b(this.b, this.a);
                return v0;
            }
            NoSuchElementException v0 = new NoSuchElementException();
            throw v0;
        }

        public boolean hasNext() {
            int v1 = a.a(this.b);
            if (this.a < v1) {
            } else {
            }
            return 0;
        }

        public Object next() {
            String v0 = this.a();
            return v0;
        }

        public void remove() {
            UnsupportedOperationException v0 = new UnsupportedOperationException();
            throw v0;
        }

    }
}
