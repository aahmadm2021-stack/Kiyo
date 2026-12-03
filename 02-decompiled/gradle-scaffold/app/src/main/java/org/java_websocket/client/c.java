package org.java_websocket.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kc.a;
import nc.d;
import nc.g;
import nc.h;
import oc.a;
import org.java_websocket.a;
import org.java_websocket.d;
import org.java_websocket.enums.ReadyState;

// Source file: SourceFile
public abstract class c extends org.java_websocket.a implements Runnable, org.java_websocket.b {
    private java.util.concurrent.CountDownLatch closeLatch;
    private java.util.concurrent.CountDownLatch connectLatch;
    private Thread connectReadThread;
    private int connectTimeout;
    private org.java_websocket.client.a dnsResolver;
    private kc.a draft;
    private org.java_websocket.d engine;
    private java.util.Map headers;
    private java.io.OutputStream ostream;
    private java.net.Proxy proxy;
    private java.net.Socket socket;
    private javax.net.SocketFactory socketFactory;
    protected java.net.URI uri;
    private Thread writeThread;

    public c(java.net.URI p0, kc.a p1, java.util.Map p2, int p3) {
        super();
        this.uri = 0;
        this.engine = 0;
        this.socket = 0;
        this.socketFactory = 0;
        this.proxy = Proxy.NO_PROXY;
        CountDownLatch v1 = new CountDownLatch(1);
        this.connectLatch = v1;
        CountDownLatch v1 = new CountDownLatch(1);
        this.closeLatch = v1;
        this.connectTimeout = 0;
        this.dnsResolver = 0;
        if (p0 != 0) {
            if (p1 != 0) {
                this.uri = p0;
                this.draft = p1;
                c$a p0 = new c$a(this);
                this.dnsResolver = p0;
                if (p2 != 0) {
                    TreeMap p0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                    this.headers = p0;
                    p0.putAll(p2);
                }
                this.connectTimeout = p3;
                this.setTcpNoDelay(0);
                this.setReuseAddr(0);
                d p0 = new d(this, p1);
                this.engine = p0;
                return;
            }
            IllegalArgumentException p0 = new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
            throw p0;
        }
        IllegalArgumentException p0 = new IllegalArgumentException();
        throw p0;
    }

    static void access$000(org.java_websocket.client.c p0, java.io.IOException p1) {
        p0.e(p1);
    }

    static Thread access$102(org.java_websocket.client.c p0, Thread p1) {
        p0.writeThread = p1;
        return p1;
    }

    static org.java_websocket.d access$200(org.java_websocket.client.c p0) {
        return p0.engine;
    }

    static java.io.OutputStream access$300(org.java_websocket.client.c p0) {
        return p0.ostream;
    }

    static java.net.Socket access$400(org.java_websocket.client.c p0) {
        return p0.socket;
    }

    private int d() {
        int v0 = this.uri.getPort();
        String v1 = this.uri.getScheme();
        boolean v2 = "wss".equals(v1);
        if (v2 != 0) {
            if (v0 == -1) {
            }
            return 443;
        }
        boolean v2 = "ws".equals(v1);
        if (v2 != 0) {
            if (443 == -1) {
            }
            return 80;
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("unknown scheme: ");
        v2.append(v1);
        String v1 = v2.toString();
        IllegalArgumentException v0 = new IllegalArgumentException(v1);
        throw v0;
    }

    private void e(java.io.IOException p0) {
        if ((p0 instanceof SSLException) != 0) {
            this.onError(p0);
        }
        this.engine.m();
    }

    private boolean f() {
        if (this.proxy != Proxy.NO_PROXY) {
            Socket v0 = new Socket(this.proxy);
            this.socket = v0;
        } else {
            if (this.socketFactory != 0) {
                Socket v0 = this.socketFactory.createSocket();
                this.socket = v0;
            } else {
                if (this.socket == 0) {
                    Socket v0 = new Socket(this.proxy);
                    this.socket = v0;
                } else {
                    boolean v0 = v0.isClosed();
                    if (v0 == 0) {
                        return 0;
                    }
                    IOException v0 = new IOException();
                    throw v0;
                }
            }
        }
    }

    private void g() {
        Thread v0 = Thread.currentThread();
        if (v0 != this.writeThread) {
            if (v0 != this.connectReadThread) {
                try {
                    this.closeBlocking();
                    if (this.writeThread != 0) {
                        this.writeThread.interrupt();
                        this.writeThread = 0;
                    }
                    if (this.connectReadThread != 0) {
                        this.connectReadThread.interrupt();
                        this.connectReadThread = 0;
                    }
                    this.draft.s();
                    if (this.socket != 0) {
                        this.socket.close();
                        this.socket = 0;
                    }
                }
                CountDownLatch v0 = new CountDownLatch(1);
                this.connectLatch = v0;
                CountDownLatch v0 = new CountDownLatch(1);
                this.closeLatch = v0;
                d v0 = new d(this, this.draft);
                this.engine = v0;
                return;
                catch (Exception e) {
                    this.onError(e);
                    String v0 = e.getMessage();
                    this.engine.e(1006, v0);
                    return;
                    IllegalStateException v0 = new IllegalStateException("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to ensure a successful cleanup.");
                    throw v0;
                }
            }
        }
    }

    private void h() {
        String v0 = this.uri.getRawPath();
        String v1 = this.uri.getRawQuery();
        if (v0 != 0) {
            int v2 = v0.length();
            if (v2 == 0) {
            }
            if (v1 != 0) {
                StringBuilder v2 = new StringBuilder();
                v2.append("/");
                v2.append(63);
                v2.append(v1);
                String v0 = v2.toString();
            }
            int v1 = this.d();
            StringBuilder v2 = new StringBuilder();
            String v3 = this.uri.getHost();
            v2.append(v3);
            if (v1 != 80) {
                if (v1 != 443) {
                    StringBuilder v3 = new StringBuilder();
                    v3.append(":");
                    v3.append(v1);
                    String v1 = v3.toString();
                } else {
                }
                v2.append("");
                String v1 = v2.toString();
                d v2 = new d();
                v2.g(v0);
                v2.put("Host", v1);
                if (this.headers != 0) {
                    Set v0 = this.headers.entrySet();
                    Iterator v0 = v0.iterator();
                    boolean v1 = v0.hasNext();
                    if (v1 != 0) {
                        Object v1 = v0.next();
                        Object v3 = ((Map$Entry) v1).getKey();
                        Object v1 = ((Map$Entry) v1).getValue();
                        v2.put(((String) v3), ((String) v1));
                        // loop back -> :goto_7a
                    }
                }
                this.engine.K(v2);
            }
        }
    }

    private void i() {
        if ((this.socketFactory instanceof SSLSocketFactory) != 0) {
        } else {
            SSLContext v0 = SSLContext.getInstance("TLSv1.2");
            v0.init(0, 0, 0);
            SSLSocketFactory v0 = v0.getSocketFactory();
        }
        String v2 = this.uri.getHost();
        int v3 = this.d();
        Socket v0 = v0.createSocket(this.socket, v2, v3, 1);
        this.socket = v0;
    }

    public void addHeader(String p0, String p1) {
        if (this.headers == 0) {
            TreeMap v0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            this.headers = v0;
        }
        this.headers.put(p0, p1);
    }

    public void clearHeaders() {
        this.headers = 0;
    }

    public void close() {
        if (this.writeThread != 0) {
            this.engine.a(1000);
        }
    }

    public void close(int p0) {
        this.engine.a(p0);
    }

    public void close(int p0, String p1) {
        this.engine.b(p0, p1);
    }

    public void closeBlocking() {
        this.close();
        this.closeLatch.await();
    }

    public void closeConnection(int p0, String p1) {
        this.engine.e(p0, p1);
    }

    public void connect() {
        if (this.connectReadThread == 0) {
            Thread v0 = new Thread(this);
            this.connectReadThread = v0;
            StringBuilder v1 = new StringBuilder();
            v1.append("WebSocketConnectReadThread-");
            long v2 = this.connectReadThread.getId();
            v1.append(v2, v3);
            String v1 = v1.toString();
            v0.setName(v1);
            this.connectReadThread.start();
            return;
        }
        IllegalStateException v0 = new IllegalStateException("WebSocketClient objects are not reuseable");
        throw v0;
    }

    public boolean connectBlocking() {
        this.connect();
        this.connectLatch.await();
        boolean v0 = this.engine.A();
        return v0;
    }

    public boolean connectBlocking(long p0, java.util.concurrent.TimeUnit p1) {
        this.connect();
        boolean p0 = this.connectLatch.await(p0, p1, p2);
        if (p0 != 0) {
            boolean p0 = this.engine.A();
            if (p0 != 0) {
            } else {
            }
            return 0;
        }
    }

    // Signature: <T:Ljava/lang/Object;>()TT;
    public Object getAttachment() {
        Object v0 = this.engine.p();
        return v0;
    }

    public org.java_websocket.b getConnection() {
        return this.engine;
    }

    // Signature: ()Ljava/util/Collection<Lorg/java_websocket/b;>;
    protected java.util.Collection getConnections() {
        List v0 = Collections.singletonList(this.engine);
        return v0;
    }

    public kc.a getDraft() {
        return this.draft;
    }

    public java.net.InetSocketAddress getLocalSocketAddress() {
        InetSocketAddress v0 = this.engine.r();
        return v0;
    }

    public java.net.InetSocketAddress getLocalSocketAddress(org.java_websocket.b p0) {
        if (this.socket != 0) {
            SocketAddress p0 = this.socket.getLocalSocketAddress();
            return ((InetSocketAddress) p0);
        }
        return 0;
    }

    public oc.a getProtocol() {
        a v0 = this.engine.s();
        return v0;
    }

    public org.java_websocket.enums.ReadyState getReadyState() {
        ReadyState v0 = this.engine.t();
        return v0;
    }

    public java.net.InetSocketAddress getRemoteSocketAddress() {
        InetSocketAddress v0 = this.engine.u();
        return v0;
    }

    public java.net.InetSocketAddress getRemoteSocketAddress(org.java_websocket.b p0) {
        if (this.socket != 0) {
            SocketAddress p0 = this.socket.getRemoteSocketAddress();
            return ((InetSocketAddress) p0);
        }
        return 0;
    }

    public String getResourceDescriptor() {
        String v0 = this.uri.getPath();
        return v0;
    }

    public javax.net.ssl.SSLSession getSSLSession() {
        boolean v0 = this.hasSSLSupport();
        if (v0 != 0) {
            SSLSession v0 = ((SSLSocket) this.socket).getSession();
            return v0;
        }
        IllegalArgumentException v0 = new IllegalArgumentException("This websocket uses ws instead of wss. No SSLSession available.");
        throw v0;
    }

    public java.net.Socket getSocket() {
        return this.socket;
    }

    public java.net.URI getURI() {
        return this.uri;
    }

    public boolean hasBufferedData() {
        boolean v0 = this.engine.w();
        return v0;
    }

    public boolean hasSSLSupport() {
        return (this.socket instanceof SSLSocket);
    }

    public boolean isClosed() {
        boolean v0 = this.engine.x();
        return v0;
    }

    public boolean isClosing() {
        boolean v0 = this.engine.y();
        return v0;
    }

    public boolean isFlushAndClose() {
        boolean v0 = this.engine.z();
        return v0;
    }

    public boolean isOpen() {
        boolean v0 = this.engine.A();
        return v0;
    }

    public abstract void onClose(int p0, String p1, boolean p2);

    public void onCloseInitiated(int p0, String p1) {
        return;
    }

    public void onClosing(int p0, String p1, boolean p2) {
        return;
    }

    public abstract void onError(Exception p0);

    public abstract void onMessage(String p0);

    public void onMessage(java.nio.ByteBuffer p0) {
        return;
    }

    public abstract void onOpen(nc.h p0);

    protected void onSetSSLParameters(javax.net.ssl.SSLParameters p0) {
        b.a(p0, "HTTPS");
    }

    public final void onWebsocketClose(org.java_websocket.b p0, int p1, String p2, boolean p3) {
        this.stopConnectionLostTimer();
        if (this.writeThread != 0) {
            this.writeThread.interrupt();
        }
        this.onClose(p1, p2, p3);
        this.connectLatch.countDown();
        this.closeLatch.countDown();
    }

    public void onWebsocketCloseInitiated(org.java_websocket.b p0, int p1, String p2) {
        this.onCloseInitiated(p1, p2);
    }

    public void onWebsocketClosing(org.java_websocket.b p0, int p1, String p2, boolean p3) {
        this.onClosing(p1, p2, p3);
    }

    public final void onWebsocketError(org.java_websocket.b p0, Exception p1) {
        this.onError(p1);
    }

    public final void onWebsocketMessage(org.java_websocket.b p0, String p1) {
        this.onMessage(p1);
    }

    public final void onWebsocketMessage(org.java_websocket.b p0, java.nio.ByteBuffer p1) {
        this.onMessage(p1);
    }

    public final void onWebsocketOpen(org.java_websocket.b p0, nc.f p1) {
        this.startConnectionLostTimer();
        this.onOpen(((h) p1));
        this.connectLatch.countDown();
    }

    public final void onWriteDemand(org.java_websocket.b p0) {
        return;
    }

    public void reconnect() {
        this.g();
        this.connect();
    }

    public boolean reconnectBlocking() {
        this.g();
        boolean v0 = this.connectBlocking();
        return v0;
    }

    public String removeHeader(String p0) {
        if (this.headers == 0) {
            return 0;
        }
        Object p0 = this.headers.remove(0);
        return ((String) p0);
    }

    public void run() {
        try {
            boolean v1 = this.f();
            boolean v3 = this.isTcpNoDelay();
            this.socket.setTcpNoDelay(v3);
            boolean v3 = this.isReuseAddr();
            this.socket.setReuseAddress(v3);
            boolean v2 = this.socket.isConnected();
            if (v2 == 0) {
                if (this.dnsResolver == 0) {
                    String v2 = this.uri.getHost();
                    int v3 = this.d();
                    InetSocketAddress v2 = InetSocketAddress.createUnresolved(v2, v3);
                } else {
                    InetAddress v3 = this.dnsResolver.a(this.uri);
                    int v4 = this.d();
                    InetSocketAddress v2 = new InetSocketAddress(v3, v4);
                }
                this.socket.connect(v2, this.connectTimeout);
            }
            if (v1 != 0) {
                String v2 = this.uri.getScheme();
                boolean v1 = "wss".equals(v2);
                if (v1 != 0) {
                    this.i();
                }
            }
            if ((this.socket instanceof SSLSocket) != 0) {
                SSLParameters v2 = ((SSLSocket) this.socket).getSSLParameters();
                this.onSetSSLParameters(v2);
                ((SSLSocket) this.socket).setSSLParameters(v2);
            }
            InputStream v1 = this.socket.getInputStream();
            OutputStream v2 = this.socket.getOutputStream();
            this.ostream = v2;
            this.h();
        }
        c$b v3 = new c$b(this, this);
        Thread v2 = new Thread(v3);
        this.writeThread = v2;
        v2.start();
        try {
            boolean v3 = this.isClosing();
            if (v3 == 0) {
                boolean v3 = this.isClosed();
                if (v3 == 0) {
                    int v3 = v1.read(new byte[][16384]);
                    if (v3 != -1) {
                        ByteBuffer v3 = ByteBuffer.wrap(new byte[][16384], 0, v3);
                        this.engine.j(v3);
                        // loop back -> :goto_93
                    }
                }
            }
            this.engine.m();
        }
        catch (RuntimeException e) {
            this.onError(e);
            String v0 = e.getMessage();
            this.engine.e(1006, v0);
            catch (IOException e) {
                this.e(e);
                this.connectReadThread = 0;
                return;
                catch (InternalError e) {
                    Throwable v2 = e.getCause();
                    if ((v2 instanceof InvocationTargetException) != 0) {
                        Throwable v2 = e.getCause();
                        Throwable v2 = v2.getCause();
                        if ((v2 instanceof IOException) != 0) {
                            Throwable v1 = e.getCause();
                            Throwable v1 = v1.getCause();
                            this.onWebsocketError(this.engine, ((IOException) v1));
                            String v1 = ((IOException) v1).getMessage();
                            this.engine.e(0, v1);
                            return;
                        }
                    }
                    throw v1;
                    catch (Exception e) {
                        this.onWebsocketError(this.engine, e);
                        String v1 = e.getMessage();
                        this.engine.e(0, v1);
                    }
                }
            }
        }
    }

    public void send(String p0) {
        this.engine.C(p0);
    }

    public void send(java.nio.ByteBuffer p0) {
        this.engine.D(p0);
    }

    public void send(byte[] p0) {
        this.engine.F(p0);
    }

    public void sendFragmentedFrame(org.java_websocket.enums.Opcode p0, java.nio.ByteBuffer p1, boolean p2) {
        this.engine.G(p0, p1, p2);
    }

    // Signature: (Ljava/util/Collection<Lmc/f;>;)V
    public void sendFrame(java.util.Collection p0) {
        this.engine.H(p0);
    }

    public void sendFrame(mc.f p0) {
        this.engine.sendFrame(p0);
    }

    public void sendPing() {
        this.engine.I();
    }

    // Signature: <T:Ljava/lang/Object;>(TT;)V
    public void setAttachment(Object p0) {
        this.engine.J(p0);
    }

    public void setDnsResolver(org.java_websocket.client.a p0) {
        this.dnsResolver = p0;
    }

    public void setProxy(java.net.Proxy p0) {
        if (p0 != 0) {
            this.proxy = p0;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException();
        throw p0;
    }

    @Deprecated
    public void setSocket(java.net.Socket p0) {
        if (this.socket == 0) {
            this.socket = p0;
            return;
        }
        IllegalStateException p0 = new IllegalStateException("socket has already been set");
        throw p0;
    }

    public void setSocketFactory(javax.net.SocketFactory p0) {
        this.socketFactory = p0;
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    class c$a implements org.java_websocket.client.a {
        final org.java_websocket.client.c a;

        c$a(org.java_websocket.client.c p0) {
            this.a = p0;
            super();
        }

        public java.net.InetAddress a(java.net.URI p0) {
            String p0 = p0.getHost();
            InetAddress p0 = InetAddress.getByName(p0);
            return p0;
        }

    }

    // === Inner / Anonymous Class: c$b ===
    // Source file: SourceFile
    class c$b implements Runnable {
        private final org.java_websocket.client.c a;
        final org.java_websocket.client.c b;

        c$b(org.java_websocket.client.c p0, org.java_websocket.client.c p1) {
            this.b = p0;
            super();
            this.a = p1;
        }

        private void a() {
            try {
                Socket v0 = c.access$400(this.b);
                if (v0 != 0) {
                    Socket v0 = c.access$400(this.b);
                    v0.close();
                }
                catch (IOException e) {
                    this.b.onWebsocketError(this.a, e);
                }
            }
        }

        private void b() {
            try {
                boolean v1 = Thread.interrupted();
                if (v1 == 0) {
                    d v1 = c.access$200(this.b);
                    Object v1 = v1.b.take();
                    OutputStream v2 = c.access$300(this.b);
                    byte[] v3 = ((ByteBuffer) v1).array();
                    int v1 = ((ByteBuffer) v1).limit();
                    v2.write(v3, 0, v1);
                    OutputStream v1 = c.access$300(this.b);
                    v1.flush();
                }
                // loop back -> :goto_0
                catch (InterruptedException e) {
                    d v1 = c.access$200(this.b);
                    Iterator v1 = v1.b.iterator();
                    boolean v2 = v1.hasNext();
                    if (v2 != 0) {
                        Object v2 = v1.next();
                        OutputStream v3 = c.access$300(this.b);
                        byte[] v4 = ((ByteBuffer) v2).array();
                        int v2 = ((ByteBuffer) v2).limit();
                        v3.write(v4, 0, v2);
                        OutputStream v2 = c.access$300(this.b);
                        v2.flush();
                        // loop back -> :goto_3c
                    }
                    Thread v0 = Thread.currentThread();
                    v0.interrupt();
                }
            }
        }

        public void run() {
            Thread v0 = Thread.currentThread();
            StringBuilder v1 = new StringBuilder();
            v1.append("WebSocketWriteThread-");
            Thread v2 = Thread.currentThread();
            long v2 = v2.getId();
            v1.append(v2, v3);
            String v1 = v1.toString();
            v0.setName(v1);
            try {
                this.b();
            }
            this.a();
            c.access$102(this.b, 0);
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (IOException e) {
                        try {
                            c.access$000(this.b, e);
                        }
                        // loop back -> :goto_24
                        return;
                        this.a();
                        c.access$102(this.b, 0);
                        throw e;
                    }
                }
            }
        }

    }
}
