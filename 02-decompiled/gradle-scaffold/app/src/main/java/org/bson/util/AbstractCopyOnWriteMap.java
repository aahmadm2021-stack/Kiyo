package org.bson.util;

import gc.a;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Source file: SourceFile
abstract class AbstractCopyOnWriteMap implements java.util.concurrent.ConcurrentMap {
    private volatile java.util.Map a;
    private final transient java.util.concurrent.locks.Lock b;
    private final org.bson.util.AbstractCopyOnWriteMap$View c;

    protected AbstractCopyOnWriteMap(java.util.Map p0, org.bson.util.AbstractCopyOnWriteMap$View$Type p1) {
        super();
        ReentrantLock v0 = new ReentrantLock();
        this.b = v0;
        Object p0 = a.d("map", p0);
        Map p0 = this.f(((Map) p0));
        Object p0 = a.d("delegate", p0);
        this.a = ((Map) p0);
        Object p0 = a.d("viewType", p1);
        AbstractCopyOnWriteMap$View p0 = ((AbstractCopyOnWriteMap$View$Type) p0).get(this);
        this.c = p0;
    }

    static java.util.Map b(org.bson.util.AbstractCopyOnWriteMap p0) {
        return p0.a;
    }

    static java.util.concurrent.locks.Lock d(org.bson.util.AbstractCopyOnWriteMap p0) {
        return p0.b;
    }

    private boolean g(Object p0, Object p1) {
        if (p0 == 0) {
            if (p1 == 0) {
            } else {
            }
            return 0;
        }
        boolean p0 = 0.equals(p1);
        return p0;
    }

    public final void clear() {
        this.b.lock();
        try {
            Map v0 = Collections.emptyMap();
            Map v0 = this.f(v0);
            this.h(v0);
        }
        this.b.unlock();
        return;
        catch (Throwable e) {
            this.b.unlock();
            throw e;
        }
    }

    public final boolean containsKey(Object p0) {
        boolean p0 = this.a.containsKey(p0);
        return p0;
    }

    public final boolean containsValue(Object p0) {
        boolean p0 = this.a.containsValue(p0);
        return p0;
    }

    protected java.util.Map e() {
        this.b.lock();
        try {
            Map v0 = this.f(this.a);
        }
        this.b.unlock();
        return v0;
        catch (Throwable e) {
            this.b.unlock();
            throw e;
        }
    }

    public final java.util.Set entrySet() {
        Set v0 = this.c.a();
        return v0;
    }

    public final boolean equals(Object p0) {
        boolean p0 = this.a.equals(p0);
        return p0;
    }

    abstract java.util.Map f(java.util.Map p0);

    public final Object get(Object p0) {
        Object p0 = this.a.get(p0);
        return p0;
    }

    protected void h(java.util.Map p0) {
        this.a = p0;
    }

    public final int hashCode() {
        int v0 = this.a.hashCode();
        return v0;
    }

    public final boolean isEmpty() {
        boolean v0 = this.a.isEmpty();
        return v0;
    }

    public final java.util.Set keySet() {
        Set v0 = this.c.b();
        return v0;
    }

    public final Object put(Object p0, Object p1) {
        this.b.lock();
        try {
            Map v0 = this.e();
        }
        try {
            Object p0 = v0.put(p0, p1);
        }
        try {
            this.h(v0);
        }
        this.b.unlock();
        return p0;
        catch (Throwable e) {
            try {
                this.h(v0);
                throw e;
            }
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        this.b.unlock();
                        throw e;
                    }
                }
            }
        }
    }

    public final void putAll(java.util.Map p0) {
        this.b.lock();
        try {
            Map v0 = this.e();
            v0.putAll(p0);
            this.h(v0);
        }
        this.b.unlock();
        return;
        catch (Throwable e) {
            this.b.unlock();
            throw e;
        }
    }

    public Object putIfAbsent(Object p0, Object p1) {
        this.b.lock();
        try {
            boolean v0 = this.a.containsKey(p0);
            if (v0 == 0) {
                Map v0 = this.e();
            }
            try {
                Object p0 = v0.put(p0, p1);
            }
            try {
                this.h(v0);
            }
            this.b.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.h(v0);
                    throw e;
                    Object p0 = this.a.get(e);
                }
                // loop back -> :goto_18
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            this.b.unlock();
                            throw e;
                        }
                    }
                }
            }
        }
    }

    public final Object remove(Object p0) {
        this.b.lock();
        try {
            boolean v0 = this.a.containsKey(p0);
        }
        if (v0 == 0) {
            this.b.unlock();
            return 0;
        }
        try {
            Map v0 = this.e();
        }
        try {
            Object p0 = v0.remove(0);
        }
        try {
            this.h(v0);
        }
        this.b.unlock();
        return p0;
        catch (Throwable e) {
            try {
                this.h(this.b);
                throw e;
            }
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            this.b.unlock();
                            throw e;
                        }
                    }
                }
            }
        }
    }

    public boolean remove(Object p0, Object p1) {
        this.b.lock();
        try {
            boolean v0 = this.a.containsKey(p0);
            if (v0 != 0) {
                Object v0 = this.a.get(p0);
                boolean p1 = this.g(p1, v0);
                if (p1 != 0) {
                    Map p1 = this.e();
                    p1.remove(p0);
                    this.h(p1);
                }
                this.b.unlock();
                return 1;
            }
        }
        this.b.unlock();
        return 0;
        catch (Throwable e) {
            this.b.unlock();
            throw e;
        }
    }

    public Object replace(Object p0, Object p1) {
        this.b.lock();
        try {
            boolean v0 = this.a.containsKey(p0);
        }
        if (v0 == 0) {
            this.b.unlock();
            return 0;
        }
        try {
            Map v0 = this.e();
        }
        try {
            Object p0 = v0.put(0, p1);
        }
        try {
            this.h(v0);
        }
        this.b.unlock();
        return p0;
        catch (Throwable e) {
            try {
                this.h(v0);
                throw e;
            }
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            this.b.unlock();
                            throw e;
                        }
                    }
                }
            }
        }
    }

    public boolean replace(Object p0, Object p1, Object p2) {
        this.b.lock();
        try {
            boolean v0 = this.a.containsKey(p0);
            if (v0 != 0) {
                Object v0 = this.a.get(p0);
                boolean p1 = this.g(p1, v0);
                if (p1 == 0) {
                } else {
                    Map p1 = this.e();
                    p1.put(p0, p2);
                    this.h(p1);
                }
                this.b.unlock();
                return 1;
            }
        }
        this.b.unlock();
        return 0;
        catch (Throwable e) {
            this.b.unlock();
            throw e;
        }
    }

    public final int size() {
        int v0 = this.a.size();
        return v0;
    }

    public String toString() {
        String v0 = this.a.toString();
        return v0;
    }

    public final java.util.Collection values() {
        Collection v0 = this.c.c();
        return v0;
    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$a ===
    // Source file: SourceFile
    abstract class AbstractCopyOnWriteMap$a {
    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$b ===
    // Source file: SourceFile
    public abstract class AbstractCopyOnWriteMap$b implements java.util.Collection {
        protected AbstractCopyOnWriteMap$b() {
            super();
        }

        abstract java.util.Collection a();

        public final boolean add(Object p0) {
            UnsupportedOperationException p0 = new UnsupportedOperationException();
            throw p0;
        }

        public final boolean addAll(java.util.Collection p0) {
            UnsupportedOperationException p0 = new UnsupportedOperationException();
            throw p0;
        }

        public final boolean contains(Object p0) {
            Collection v0 = this.a();
            boolean p0 = v0.contains(p0);
            return p0;
        }

        public final boolean containsAll(java.util.Collection p0) {
            Collection v0 = this.a();
            boolean p0 = v0.containsAll(p0);
            return p0;
        }

        public boolean equals(Object p0) {
            Collection v0 = this.a();
            boolean p0 = v0.equals(p0);
            return p0;
        }

        public int hashCode() {
            Collection v0 = this.a();
            int v0 = v0.hashCode();
            return v0;
        }

        public final boolean isEmpty() {
            Collection v0 = this.a();
            boolean v0 = v0.isEmpty();
            return v0;
        }

        public final java.util.Iterator iterator() {
            Collection v1 = this.a();
            Iterator v1 = v1.iterator();
            AbstractCopyOnWriteMap$g v0 = new AbstractCopyOnWriteMap$g(v1);
            return v0;
        }

        public final int size() {
            Collection v0 = this.a();
            int v0 = v0.size();
            return v0;
        }

        public final Object[] toArray() {
            Collection v0 = this.a();
            Object[] v0 = v0.toArray();
            return v0;
        }

        public final Object[] toArray(Object[] p0) {
            Collection v0 = this.a();
            Object[] p0 = v0.toArray(p0);
            return p0;
        }

        public String toString() {
            Collection v0 = this.a();
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$c ===
    // Source file: SourceFile
    class AbstractCopyOnWriteMap$c extends org.bson.util.AbstractCopyOnWriteMap$b implements java.util.Set {
        final org.bson.util.AbstractCopyOnWriteMap a;

        private AbstractCopyOnWriteMap$c(org.bson.util.AbstractCopyOnWriteMap p0) {
            this.a = p0;
            super();
        }

        AbstractCopyOnWriteMap$c(org.bson.util.AbstractCopyOnWriteMap p0, org.bson.util.AbstractCopyOnWriteMap$a p1) {
            super(p0);
        }

        java.util.Collection a() {
            Map v0 = AbstractCopyOnWriteMap.b(this.a);
            Set v0 = v0.entrySet();
            return v0;
        }

        public void clear() {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
                Set v1 = v0.entrySet();
                v1.clear();
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return;
            catch (Throwable e) {
                Lock v1 = AbstractCopyOnWriteMap.d(this.a);
                v1.unlock();
                throw e;
            }
        }

        public boolean remove(Object p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                boolean v0 = this.contains(p0);
            }
            if (v0 == 0) {
                Lock p0 = AbstractCopyOnWriteMap.d(this.a);
                p0.unlock();
                return 0;
            }
            try {
                Map v0 = this.a.e();
            }
            try {
                Set v1 = v0.entrySet();
                boolean p0 = v1.remove(0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                                v0.unlock();
                                throw e;
                            }
                        }
                    }
                }
            }
        }

        public boolean removeAll(java.util.Collection p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
            }
            try {
                Set v1 = v0.entrySet();
                boolean p0 = v1.removeAll(p0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                            v0.unlock();
                            throw e;
                        }
                    }
                }
            }
        }

        public boolean retainAll(java.util.Collection p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
            }
            try {
                Set v1 = v0.entrySet();
                boolean p0 = v1.retainAll(p0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                            v0.unlock();
                            throw e;
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$d ===
    // Source file: SourceFile
    final class AbstractCopyOnWriteMap$d extends org.bson.util.AbstractCopyOnWriteMap$View {
        final org.bson.util.AbstractCopyOnWriteMap a;

        AbstractCopyOnWriteMap$d(org.bson.util.AbstractCopyOnWriteMap p0) {
            this.a = p0;
            super();
        }

        public java.util.Set a() {
            Map v0 = AbstractCopyOnWriteMap.b(this.a);
            Set v0 = v0.entrySet();
            Set v0 = Collections.unmodifiableSet(v0);
            return v0;
        }

        public java.util.Set b() {
            Map v0 = AbstractCopyOnWriteMap.b(this.a);
            Set v0 = v0.keySet();
            Set v0 = Collections.unmodifiableSet(v0);
            return v0;
        }

        public java.util.Collection c() {
            Map v0 = AbstractCopyOnWriteMap.b(this.a);
            Collection v0 = v0.values();
            Collection v0 = Collections.unmodifiableCollection(v0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$e ===
    // Source file: SourceFile
    class AbstractCopyOnWriteMap$e extends org.bson.util.AbstractCopyOnWriteMap$b implements java.util.Set {
        final org.bson.util.AbstractCopyOnWriteMap a;

        private AbstractCopyOnWriteMap$e(org.bson.util.AbstractCopyOnWriteMap p0) {
            this.a = p0;
            super();
        }

        AbstractCopyOnWriteMap$e(org.bson.util.AbstractCopyOnWriteMap p0, org.bson.util.AbstractCopyOnWriteMap$a p1) {
            super(p0);
        }

        java.util.Collection a() {
            Map v0 = AbstractCopyOnWriteMap.b(this.a);
            Set v0 = v0.keySet();
            return v0;
        }

        public void clear() {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
                Set v1 = v0.keySet();
                v1.clear();
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return;
            catch (Throwable e) {
                Lock v1 = AbstractCopyOnWriteMap.d(this.a);
                v1.unlock();
                throw e;
            }
        }

        public boolean remove(Object p0) {
            Object p0 = this.a.remove(p0);
            if (p0 != 0) {
            } else {
            }
            return 0;
        }

        public boolean removeAll(java.util.Collection p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
            }
            try {
                Set v1 = v0.keySet();
                boolean p0 = v1.removeAll(p0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                            v0.unlock();
                            throw e;
                        }
                    }
                }
            }
        }

        public boolean retainAll(java.util.Collection p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
            }
            try {
                Set v1 = v0.keySet();
                boolean p0 = v1.retainAll(p0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                            v0.unlock();
                            throw e;
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$f ===
    // Source file: SourceFile
    final class AbstractCopyOnWriteMap$f extends org.bson.util.AbstractCopyOnWriteMap$View {
        private final transient org.bson.util.AbstractCopyOnWriteMap$e a;
        private final transient org.bson.util.AbstractCopyOnWriteMap$c b;
        private final transient org.bson.util.AbstractCopyOnWriteMap$h c;
        final org.bson.util.AbstractCopyOnWriteMap d;

        AbstractCopyOnWriteMap$f(org.bson.util.AbstractCopyOnWriteMap p0) {
            this.d = p0;
            super();
            AbstractCopyOnWriteMap$e v0 = new AbstractCopyOnWriteMap$e(p0, 0);
            this.a = v0;
            AbstractCopyOnWriteMap$c v0 = new AbstractCopyOnWriteMap$c(p0, 0);
            this.b = v0;
            AbstractCopyOnWriteMap$h v0 = new AbstractCopyOnWriteMap$h(p0, 0);
            this.c = v0;
        }

        public java.util.Set a() {
            return this.b;
        }

        public java.util.Set b() {
            return this.a;
        }

        public java.util.Collection c() {
            return this.c;
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$g ===
    // Source file: SourceFile
    class AbstractCopyOnWriteMap$g implements java.util.Iterator {
        private final java.util.Iterator a;

        AbstractCopyOnWriteMap$g(java.util.Iterator p0) {
            super();
            this.a = p0;
        }

        public boolean hasNext() {
            boolean v0 = this.a.hasNext();
            return v0;
        }

        public Object next() {
            Object v0 = this.a.next();
            return v0;
        }

        public void remove() {
            UnsupportedOperationException v0 = new UnsupportedOperationException();
            throw v0;
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$h ===
    // Source file: SourceFile
    final class AbstractCopyOnWriteMap$h extends org.bson.util.AbstractCopyOnWriteMap$b {
        final org.bson.util.AbstractCopyOnWriteMap a;

        private AbstractCopyOnWriteMap$h(org.bson.util.AbstractCopyOnWriteMap p0) {
            this.a = p0;
            super();
        }

        AbstractCopyOnWriteMap$h(org.bson.util.AbstractCopyOnWriteMap p0, org.bson.util.AbstractCopyOnWriteMap$a p1) {
            super(p0);
        }

        java.util.Collection a() {
            Map v0 = AbstractCopyOnWriteMap.b(this.a);
            Collection v0 = v0.values();
            return v0;
        }

        public void clear() {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
                Collection v1 = v0.values();
                v1.clear();
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return;
            catch (Throwable e) {
                Lock v1 = AbstractCopyOnWriteMap.d(this.a);
                v1.unlock();
                throw e;
            }
        }

        public boolean remove(Object p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                boolean v0 = this.contains(p0);
            }
            if (v0 == 0) {
                Lock p0 = AbstractCopyOnWriteMap.d(this.a);
                p0.unlock();
                return 0;
            }
            try {
                Map v0 = this.a.e();
            }
            try {
                Collection v1 = v0.values();
                boolean p0 = v1.remove(0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                                v0.unlock();
                                throw e;
                            }
                        }
                    }
                }
            }
        }

        public boolean removeAll(java.util.Collection p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
            }
            try {
                Collection v1 = v0.values();
                boolean p0 = v1.removeAll(p0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                            v0.unlock();
                            throw e;
                        }
                    }
                }
            }
        }

        public boolean retainAll(java.util.Collection p0) {
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.lock();
            try {
                Map v0 = this.a.e();
            }
            try {
                Collection v1 = v0.values();
                boolean p0 = v1.retainAll(p0);
            }
            try {
                this.a.h(v0);
            }
            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
            v0.unlock();
            return p0;
            catch (Throwable e) {
                try {
                    this.a.h(v0);
                    throw e;
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            Lock v0 = AbstractCopyOnWriteMap.d(this.a);
                            v0.unlock();
                            throw e;
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$View ===
    // Source file: SourceFile
    public abstract class AbstractCopyOnWriteMap$View {
        AbstractCopyOnWriteMap$View() {
            super();
        }

        abstract java.util.Set a();

        abstract java.util.Set b();

        abstract java.util.Collection c();

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$View$Type ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/util/AbstractCopyOnWriteMap$View$Type;>;
    public abstract enum AbstractCopyOnWriteMap$View$Type {
        private static final org.bson.util.AbstractCopyOnWriteMap$View$Type[] $VALUES;
        public static final org.bson.util.AbstractCopyOnWriteMap$View$Type LIVE;
        public static final org.bson.util.AbstractCopyOnWriteMap$View$Type STABLE;

        static {
            AbstractCopyOnWriteMap$View$Type$1 v0 = new AbstractCopyOnWriteMap$View$Type$1("STABLE", 0);
            AbstractCopyOnWriteMap$View$Type.STABLE = v0;
            AbstractCopyOnWriteMap$View$Type$2 v1 = new AbstractCopyOnWriteMap$View$Type$2("LIVE", 1);
            AbstractCopyOnWriteMap$View$Type.LIVE = v1;
            new AbstractCopyOnWriteMap$View$Type[][2][0] = v0;
            new AbstractCopyOnWriteMap$View$Type[][2][1] = v1;
            AbstractCopyOnWriteMap$View$Type.$VALUES = new AbstractCopyOnWriteMap$View$Type[][2];
        }

        // Signature: ()V
        private AbstractCopyOnWriteMap$View$Type(String p0, int p1) {
            super(p0, p1);
        }

        AbstractCopyOnWriteMap$View$Type(String p0, int p1, org.bson.util.AbstractCopyOnWriteMap$a p2) {
            super(p0, p1);
        }

        public static org.bson.util.AbstractCopyOnWriteMap$View$Type valueOf(String p0) {
            Enum p0 = Enum.valueOf(AbstractCopyOnWriteMap$View$Type.class, p0);
            return ((AbstractCopyOnWriteMap$View$Type) p0);
        }

        public static org.bson.util.AbstractCopyOnWriteMap$View$Type[] values() {
            Object v0 = AbstractCopyOnWriteMap$View$Type.$VALUES.clone();
            return ((AbstractCopyOnWriteMap$View$Type[]) v0);
        }

        // Signature: <K:Ljava/lang/Object;V:Ljava/lang/Object;M::Ljava/util/Map<TK;TV;>;>(Lorg/bson/util/AbstractCopyOnWriteMap;)Lorg/bson/util/AbstractCopyOnWriteMap$View;
        abstract org.bson.util.AbstractCopyOnWriteMap$View get(org.bson.util.AbstractCopyOnWriteMap p0);

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$View$Type$1 ===
    // Source file: SourceFile
    final enum AbstractCopyOnWriteMap$View$Type$1 {
        AbstractCopyOnWriteMap$View$Type$1(String p0, int p1) {
            super(p0, p1, 0);
        }

        // Signature: <K:Ljava/lang/Object;V:Ljava/lang/Object;M::Ljava/util/Map<TK;TV;>;>(Lorg/bson/util/AbstractCopyOnWriteMap;)Lorg/bson/util/AbstractCopyOnWriteMap$View;
        org.bson.util.AbstractCopyOnWriteMap$View get(org.bson.util.AbstractCopyOnWriteMap p0) {
            p0.getClass();
            AbstractCopyOnWriteMap$d v0 = new AbstractCopyOnWriteMap$d(p0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: AbstractCopyOnWriteMap$View$Type$2 ===
    // Source file: SourceFile
    final enum AbstractCopyOnWriteMap$View$Type$2 {
        AbstractCopyOnWriteMap$View$Type$2(String p0, int p1) {
            super(p0, p1, 0);
        }

        // Signature: <K:Ljava/lang/Object;V:Ljava/lang/Object;M::Ljava/util/Map<TK;TV;>;>(Lorg/bson/util/AbstractCopyOnWriteMap;)Lorg/bson/util/AbstractCopyOnWriteMap$View;
        org.bson.util.AbstractCopyOnWriteMap$View get(org.bson.util.AbstractCopyOnWriteMap p0) {
            p0.getClass();
            AbstractCopyOnWriteMap$f v0 = new AbstractCopyOnWriteMap$f(p0);
            return v0;
        }

    }
}
