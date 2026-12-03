package org.java_websocket;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import pc.d;
import rc.a;
import rc.b;

// Source file: SourceFile
public abstract class a extends org.java_websocket.c {
    private java.util.concurrent.ScheduledFuture connectionLostCheckerFuture;
    private java.util.concurrent.ScheduledExecutorService connectionLostCheckerService;
    private long connectionLostTimeout;
    private final rc.a log;
    private boolean reuseAddr;
    private final Object syncConnectionLost;
    private boolean tcpNoDelay;
    private boolean websocketRunning;

    public a() {
        super();
        a v0 = b.i(a.class);
        this.log = v0;
        long v0 = TimeUnit.SECONDS.toNanos(60, v2);
        this.connectionLostTimeout = v0;
        this.websocketRunning = 0;
        Object v0 = new Object();
        this.syncConnectionLost = v0;
    }

    private void a() {
        if (this.connectionLostCheckerService != 0) {
            this.connectionLostCheckerService.shutdownNow();
            this.connectionLostCheckerService = 0;
        }
        if (this.connectionLostCheckerFuture != 0) {
            this.connectionLostCheckerFuture.cancel(0);
            this.connectionLostCheckerFuture = 0;
        }
    }

    static Object access$000(org.java_websocket.a p0) {
        return p0.syncConnectionLost;
    }

    static long access$100(org.java_websocket.a p0) {
        return p0.connectionLostTimeout;
    }

    static void access$200(org.java_websocket.a p0, org.java_websocket.b p1, long p2) {
        p0.b(p1, p2, p3);
    }

    private void b(org.java_websocket.b p0, long p1) {
        if ((p0 instanceof d) == 0) {
            return;
        }
        long v0 = ((d) p0).q();
        if (Double.compare(v0, p1) < 0) {
            this.log.trace("Closing connection due to no pong received: {}", ((d) p0));
            ((d) p0).e(1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
        } else {
            boolean p1 = ((d) p0).A();
            if (p1 != 0) {
                ((d) p0).I();
            } else {
                this.log.trace("Trying to ping a non open connection: {}", ((d) p0));
            }
        }
    }

    private void c() {
        this.a();
        d v0 = new d("connectionLostChecker");
        ScheduledExecutorService v0 = Executors.newSingleThreadScheduledExecutor(v0);
        this.connectionLostCheckerService = v0;
        a$a v2 = new a$a(this);
        ScheduledFuture v0 = this.connectionLostCheckerService.scheduleAtFixedRate(v2, this.connectionLostTimeout, v4, this.connectionLostTimeout, v6, TimeUnit.NANOSECONDS);
        this.connectionLostCheckerFuture = v0;
    }

    public int getConnectionLostTimeout() {
        synchronized (this.syncConnectionLost) {
            try {
                long v1 = TimeUnit.NANOSECONDS.toSeconds(this.connectionLostTimeout, v3);
            }
            return ((int) v1);
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected abstract java.util.Collection getConnections();

    public boolean isReuseAddr() {
        return this.reuseAddr;
    }

    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }

    public void setConnectionLostTimeout(int p0) {
        synchronized (this.syncConnectionLost) {
            try {
                long v1 = TimeUnit.SECONDS.toNanos(((long) p0), v3);
                this.connectionLostTimeout = v1;
                if (Double.compare(v1, 0) <= 0) {
                    this.log.trace("Connection lost timer stopped");
                    this.a();
                    return;
                }
                if (this.websocketRunning != 0) {
                    this.log.trace("Connection lost timer restarted");
                }
                try {
                    Collection v1 = this.getConnections();
                    ArrayList p0 = new ArrayList(v1);
                    Iterator p0 = p0.iterator();
                    boolean v1 = p0.hasNext();
                    if (v1 != 0) {
                        Object v1 = p0.next();
                        if ((((b) v1) instanceof d) == 0) { /* -> :cond_36 */ }
                        ((d) ((b) v1)).L();
                    }
                    // loop back -> :goto_36
                    catch (Exception e) {
                        try {
                            this.log.error("Exception during connection lost restart", e);
                            this.c();
                        }
                        return;
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                }
                            }
                            throw e;
                        }
                    }
                }
            }
        }
    }

    public void setReuseAddr(boolean p0) {
        this.reuseAddr = p0;
    }

    public void setTcpNoDelay(boolean p0) {
        this.tcpNoDelay = p0;
    }

    protected void startConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            try {
                if (Double.compare(this.connectionLostTimeout, 0) <= 0) {
                    this.log.trace("Connection lost timer deactivated");
                    return;
                }
                this.log.trace("Connection lost timer started");
                this.websocketRunning = 1;
                this.c();
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected void stopConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            try {
                if (this.connectionLostCheckerService == 0) {
                    if (this.connectionLostCheckerFuture != 0) {
                        this.websocketRunning = 0;
                        this.log.trace("Connection lost timer stopped");
                        this.a();
                    }
                    return;
                    catch (Throwable e) {
                    }
                }
                throw e;
            }
        }
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    class a$a implements Runnable {
        private java.util.ArrayList a;
        final org.java_websocket.a b;

        a$a(org.java_websocket.a p0) {
            this.b = p0;
            super();
            ArrayList p0 = new ArrayList();
            this.a = p0;
        }

        public void run() {
            this.a.clear();
            try {
                Collection v1 = this.b.getConnections();
                this.a.addAll(v1);
                Object v0 = a.access$000(this.b);
                synchronized (v0) {
                }
                try {
                    long v1 = System.nanoTime();
                    long v3 = a.access$100(this.b);
                }
            }
            try {
                Iterator v0 = this.a.iterator();
                boolean v3 = v0.hasNext();
                if (v3 != 0) {
                    Object v3 = v0.next();
                    a.access$200(this.b, ((b) v3), ((long) (((double) v1) - (((double) v3) * 1073217536))), v2);
                }
                // loop back -> :goto_2f
                catch (Throwable e) {
                    catch (Throwable e) {
                        try {
                        }
                    }
                    try {
                        throw e;
                    }
                    catch (Exception e) {
                        catch (Exception e) {
                            catch (Exception e) {
                                this.a.clear();
                            }
                        }
                    }
                }
            }
        }

    }
}
