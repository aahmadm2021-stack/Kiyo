package org.bson;

import gc.a;
import java.io.InvalidObjectException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.AbstractList;
import java.util.NoSuchElementException;
import jc.e;

// Source file: SourceFile
public class RawBsonArray extends org.bson.e implements java.io.Serializable {
    private static final String IMMUTABLE_MSG;
    private static final long serialVersionUID;
    private final transient org.bson.RawBsonArray$a delegate;

    private RawBsonArray(org.bson.RawBsonArray$a p0) {
        super(p0, 0);
        this.delegate = p0;
    }

    public RawBsonArray(byte[] p0) {
        Object v0 = a.d("bytes", p0);
        super(((byte[]) v0), 0, p0.length);
    }

    public RawBsonArray(byte[] p0, int p1, int p2) {
        RawBsonArray$a v0 = new RawBsonArray$a(p0, p1, p2);
        super(v0);
    }

    private void readObject(java.io.ObjectInputStream p0) {
        InvalidObjectException p0 = new InvalidObjectException("Proxy required");
        throw p0;
    }

    private Object writeReplace() {
        byte[] v1 = RawBsonArray$a.a(this.delegate);
        int v2 = RawBsonArray$a.b(this.delegate);
        int v3 = RawBsonArray$a.c(this.delegate);
        RawBsonArray$SerializationProxy v0 = new RawBsonArray$SerializationProxy(v1, v2, v3);
        return v0;
    }

    public void add(int p0, Object p1) {
        this.add(p0, ((g0) p1));
    }

    public void add(int p0, org.bson.g0 p1) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    public boolean add(Object p0) {
        boolean p0 = this.add(((g0) p0));
        return p0;
    }

    public boolean add(org.bson.g0 p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    // Signature: (ILjava/util/Collection<+Lorg/bson/g0;>;)Z
    public boolean addAll(int p0, java.util.Collection p1) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    // Signature: (Ljava/util/Collection<+Lorg/bson/g0;>;)Z
    public boolean addAll(java.util.Collection p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    public void clear() {
        UnsupportedOperationException v0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw v0;
    }

    public Object clone() {
        e v0 = this.clone();
        return v0;
    }

    public org.bson.e clone() {
        byte[] v1 = RawBsonArray$a.a(this.delegate);
        Object v1 = v1.clone();
        int v2 = RawBsonArray$a.b(this.delegate);
        int v3 = RawBsonArray$a.c(this.delegate);
        RawBsonArray v0 = new RawBsonArray(((byte[]) v1), v2, v3);
        return v0;
    }

    public boolean equals(Object p0) {
        boolean p0 = this.equals(p0);
        return p0;
    }

    org.bson.j0 getByteBuffer() {
        j0 v0 = this.delegate.g();
        return v0;
    }

    public int hashCode() {
        int v0 = this.hashCode();
        return v0;
    }

    public Object remove(int p0) {
        g0 p0 = this.remove(p0);
        return p0;
    }

    public org.bson.g0 remove(int p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    public boolean remove(Object p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    // Signature: (Ljava/util/Collection<*>;)Z
    public boolean removeAll(java.util.Collection p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    // Signature: (Ljava/util/Collection<*>;)Z
    public boolean retainAll(java.util.Collection p0) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    public Object set(int p0, Object p1) {
        g0 p0 = this.set(p0, ((g0) p1));
        return p0;
    }

    public org.bson.g0 set(int p0, org.bson.g0 p1) {
        UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
        throw p0;
    }

    // === Inner / Anonymous Class: RawBsonArray$a ===
    // Source file: SourceFile
    class RawBsonArray$a extends java.util.AbstractList {
        private Integer a;
        private final byte[] b;
        private final int c;
        private final int d;

        RawBsonArray$a(byte[] p0, int p1, int p2) {
            super();
            a.d("bytes", p0);
            if (p1 >= 0) {
            } else {
            }
            a.c("offset >= 0", 0);
            if (p1 < p0.length) {
            } else {
            }
            a.c("offset < bytes.length", 0);
            if (p2 <= (p0.length - p1)) {
            } else {
            }
            a.c("length <= bytes.length - offset", 0);
            if (p2 >= 5) {
            } else {
            }
            a.c("length >= 5", 0);
            this.b = p0;
            this.c = p1;
            this.d = p2;
        }

        static byte[] a(org.bson.RawBsonArray$a p0) {
            return p0.b;
        }

        static int b(org.bson.RawBsonArray$a p0) {
            return p0.c;
        }

        static int c(org.bson.RawBsonArray$a p0) {
            return p0.d;
        }

        static org.bson.g d(org.bson.RawBsonArray$a p0) {
            g p0 = p0.e();
            return p0;
        }

        private org.bson.g e() {
            j0 v2 = this.g();
            e v1 = new e(v2);
            g v0 = new g(v1);
            return v0;
        }

        public org.bson.g0 f(int p0) {
            if (p0 >= 0) {
                g v0 = this.e();
                try {
                    v0.w0();
                    BsonType v2 = v0.O0();
                    if (v2 != BsonType.END_OF_DOCUMENT) {
                        v0.v1();
                        if (0 == p0) {
                            g0 p0 = n0.a(this.b, v0);
                        }
                        v0.close();
                        return p0;
                    }
                    try {
                        v0.w1();
                        // loop back -> :goto_a
                    }
                    v0.r0();
                }
                v0.close();
                IndexOutOfBoundsException p0 = new IndexOutOfBoundsException();
                throw p0;
                catch (Throwable e) {
                    catch (Throwable e) {
                        v0.close();
                        throw e;
                        IndexOutOfBoundsException p0 = new IndexOutOfBoundsException();
                        throw p0;
                    }
                }
            }
        }

        org.bson.j0 g() {
            ByteBuffer v0 = ByteBuffer.wrap(this.b, this.c, this.d);
            v0.order(ByteOrder.LITTLE_ENDIAN);
            k0 v1 = new k0(v0);
            return v1;
        }

        public Object get(int p0) {
            g0 p0 = this.f(p0);
            return p0;
        }

        public java.util.Iterator iterator() {
            RawBsonArray$a$a v0 = new RawBsonArray$a$a(this);
            return v0;
        }

        public java.util.ListIterator listIterator() {
            RawBsonArray$a$b v0 = new RawBsonArray$a$b(this, 0);
            return v0;
        }

        public java.util.ListIterator listIterator(int p0) {
            RawBsonArray$a$b v0 = new RawBsonArray$a$b(this, p0);
            return v0;
        }

        public int size() {
            if (this.a != 0) {
                int v0 = this.a.intValue();
                return v0;
            }
            g v0 = this.e();
            try {
                v0.w0();
                BsonType v2 = v0.O0();
                if (v2 != BsonType.END_OF_DOCUMENT) {
                    v0.F0();
                    v0.w1();
                    // loop back -> :goto_11
                }
                v0.r0();
            }
            v0.close();
            Integer v0 = Integer.valueOf((0 + 1));
            this.a = v0;
            int v0 = v0.intValue();
            return v0;
            catch (Throwable e) {
                v0.close();
                throw e;
            }
        }

    }

    // === Inner / Anonymous Class: RawBsonArray$a$a ===
    // Source file: SourceFile
    class RawBsonArray$a$a implements java.util.Iterator {
        private int a;
        private org.bson.g b;
        private int c;
        final org.bson.RawBsonArray$a d;

        RawBsonArray$a$a(org.bson.RawBsonArray$a p0) {
            super(p0, 0);
        }

        RawBsonArray$a$a(org.bson.RawBsonArray$a p0, int p1) {
            this.d = p0;
            super();
            this.a = 0;
            this.c = 0;
            this.c(p1);
        }

        public int a() {
            return this.a;
        }

        public org.bson.g0 b() {
            if (this.a > this.c) {
                BsonType v0 = this.b.O0();
                if (v0 != BsonType.END_OF_DOCUMENT) {
                    this.b.v1();
                    this.b.w1();
                    this.c = (this.c + 1);
                    // loop back -> :goto_0
                }
            }
            BsonType v0 = this.b.O0();
            if (v0 != BsonType.END_OF_DOCUMENT) {
                this.b.v1();
                this.a = (this.a + 1);
                this.c = (this.a + 1);
                byte[] v0 = RawBsonArray$a.a(this.d);
                g0 v0 = n0.a(v0, this.b);
                return v0;
            }
            this.b.close();
            NoSuchElementException v0 = new NoSuchElementException();
            throw v0;
        }

        void c(int p0) {
            this.a = p0;
            this.c = 0;
            if (this.b != 0) {
                this.b.close();
            }
            g p0 = RawBsonArray$a.d(this.d);
            this.b = p0;
            p0.w0();
        }

        public boolean hasNext() {
            int v1 = this.d.size();
            if (this.a != v1) {
            } else {
            }
            if (0 == 0) {
                this.b.close();
            }
            return 0;
        }

        public Object next() {
            g0 v0 = this.b();
            return v0;
        }

        public void remove() {
            UnsupportedOperationException v0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
            throw v0;
        }

    }

    // === Inner / Anonymous Class: RawBsonArray$a$b ===
    // Source file: SourceFile
    class RawBsonArray$a$b extends org.bson.RawBsonArray$a$a implements java.util.ListIterator {
        final org.bson.RawBsonArray$a e;

        RawBsonArray$a$b(org.bson.RawBsonArray$a p0, int p1) {
            this.e = p0;
            super(p0, p1);
        }

        public void add(Object p0) {
            this.d(((g0) p0));
        }

        public void d(org.bson.g0 p0) {
            UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
            throw p0;
        }

        public org.bson.g0 e() {
            try {
                int v1 = this.previousIndex();
                g0 v0 = this.e.f(v1);
                int v1 = this.previousIndex();
                this.c(v1);
            }
            return v0;
            catch (IndexOutOfBoundsException e) {
                NoSuchElementException v0 = new NoSuchElementException();
                throw v0;
            }
        }

        public void f(org.bson.g0 p0) {
            UnsupportedOperationException p0 = new UnsupportedOperationException("RawBsonArray instances are immutable");
            throw p0;
        }

        public boolean hasPrevious() {
            int v0 = this.a();
            if (v0 != 0) {
            } else {
            }
            return 0;
        }

        public int nextIndex() {
            int v0 = this.a();
            return v0;
        }

        public Object previous() {
            g0 v0 = this.e();
            return v0;
        }

        public int previousIndex() {
            int v0 = this.a();
            return (v0 + -1);
        }

        public void set(Object p0) {
            this.f(((g0) p0));
        }

    }

    // === Inner / Anonymous Class: RawBsonArray$SerializationProxy ===
    // Source file: SourceFile
    class RawBsonArray$SerializationProxy implements java.io.Serializable {
        private static final long serialVersionUID;
        private final byte[] bytes;

        RawBsonArray$SerializationProxy(byte[] p0, int p1, int p2) {
            super();
            if (p0.length == p2) {
                this.bytes = p0;
            } else {
                this.bytes = new byte[][p2];
                System.arraycopy(p0, p1, new byte[][p2], 0, p2);
            }
        }

        private Object readResolve() {
            RawBsonArray v0 = new RawBsonArray(this.bytes);
            return v0;
        }

    }
}
