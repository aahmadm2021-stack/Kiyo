package com.onesignal;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
// Generic Signature: <ObserverType:Ljava/lang/Object;StateType:Ljava/lang/Object;>Ljava/lang/Object;
class OSObservable {
    private boolean fireOnMainThread;
    private String methodName;
    private java.util.List observers;

    OSObservable(String p0, boolean p1) {
        super();
        this.methodName = p0;
        this.fireOnMainThread = p1;
        ArrayList p0 = new ArrayList();
        this.observers = p0;
    }

    // Signature: (TObserverType;)V
    void addObserver(Object p0) {
        WeakReference v1 = new WeakReference(p0);
        this.observers.add(v1);
    }

    // Signature: (TObserverType;)V
    void addObserverStrong(Object p0) {
        this.observers.add(p0);
    }

    // Signature: (TStateType;)Z
    boolean notifyChange(Object p0) {
        Iterator v0 = this.observers.iterator();
        boolean v3 = v0.hasNext();
        if (v3 != 0) {
            Object v3 = v0.next();
            if ((v3 instanceof WeakReference) != 0) {
                Object v3 = ((WeakReference) v3).get();
            }
            if (v3 == 0) { /* -> :cond_8 */ }
            Class v4 = v3.getClass();
            try {
                Class v8 = p0.getClass();
                new Class[][1][0] = v8;
                Method v4 = v4.getDeclaredMethod(this.methodName, new Class[][1]);
                v4.setAccessible(1);
                if (this.fireOnMainThread != 0) {
                    OSObservable$1 v5 = new OSObservable$1(this, v4, v3, p0);
                    OSUtils.runOnMainUIThread(v5);
                }
            } else {
                try {
                    new Object[][1][0] = p0;
                    v4.invoke(v3, new Object[][1]);
                }
                catch (InvocationTargetException e) {
                    try {
                        e.printStackTrace();
                        catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                        // loop back -> :goto_8
                        catch (NoSuchMethodException e) {
                            catch (NoSuchMethodException e) {
                                catch (NoSuchMethodException e) {
                                e.printStackTrace();
                                // loop back -> :goto_8
                                return 1;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Signature: (TObserverType;)V
    void removeObserver(Object p0) {
        int v1 = this.observers.size();
        if (0 < v1) {
            Object v1 = this.observers.get(0);
            Object v1 = ((WeakReference) v1).get();
            if (v1 == 0) {
            } else {
                boolean v1 = v1.equals(p0);
                if (v1 != 0) {
                    this.observers.remove(0);
                } else {
                    // loop back -> :goto_1
                }
            }
        }
    }

    // === Inner / Anonymous Class: OSObservable$1 ===
    // Source file: SourceFile
    class OSObservable$1 implements Runnable {
        final com.onesignal.OSObservable this$0;
        final java.lang.reflect.Method val$method;
        final Object val$state;
        final Object val$strongRefObserver;

        OSObservable$1(com.onesignal.OSObservable p0, java.lang.reflect.Method p1, Object p2, Object p3) {
            this.this$0 = p0;
            this.val$method = p1;
            this.val$strongRefObserver = p2;
            this.val$state = p3;
            super();
        }

        public void run() {
            try {
                new Object[][1][0] = this.val$state;
                this.val$method.invoke(this.val$strongRefObserver, new Object[][1]);
            }
            catch (InvocationTargetException e) {
                e.printStackTrace();
                catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }

    }
}
