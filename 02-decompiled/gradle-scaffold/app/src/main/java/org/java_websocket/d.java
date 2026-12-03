package org.java_websocket;

import java.net.InetSocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.Channel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import kc.a;
import kc.b;
import mc.b;
import mc.f;
import mc.h;
import nc.a;
import nc.b;
import nc.c;
import nc.f;
import nc.h;
import nc.i;
import oc.a;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.HandshakeState;
import org.java_websocket.enums.ReadyState;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExceededException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import pc.c;
import rc.a;
import rc.b;

// Source file: SourceFile
public class d implements org.java_websocket.b {
    private final rc.a a;
    public final java.util.concurrent.BlockingQueue b;
    public final java.util.concurrent.BlockingQueue c;
    private final org.java_websocket.e d;
    private java.nio.channels.SelectionKey e;
    private java.nio.channels.ByteChannel f;
    private boolean g;
    private volatile org.java_websocket.enums.ReadyState h;
    private java.util.List i;
    private kc.a j;
    private org.java_websocket.enums.Role k;
    private java.nio.ByteBuffer l;
    private nc.a m;
    private String n;
    private Integer o;
    private Boolean p;
    private String q;
    private long r;
    private final Object s;
    private Object t;

    static {
        return;
    }

    public d(org.java_websocket.e p0, kc.a p1) {
        super();
        a v0 = b.i(d.class);
        this.a = v0;
        this.g = 0;
        this.h = ReadyState.NOT_YET_CONNECTED;
        this.j = 0;
        ByteBuffer v0 = ByteBuffer.allocate(0);
        this.l = v0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        long v0 = System.nanoTime();
        this.r = v0;
        Object v0 = new Object();
        this.s = v0;
        if (p0 != 0) {
            if (p1 == 0) {
                if (this.k != Role.SERVER) {
                    LinkedBlockingQueue v0 = new LinkedBlockingQueue();
                    this.b = v0;
                    LinkedBlockingQueue v0 = new LinkedBlockingQueue();
                    this.c = v0;
                    this.d = p0;
                    this.k = Role.CLIENT;
                    if (p1 != 0) {
                        a p0 = p1.f();
                        this.j = p0;
                    }
                    return;
                }
                IllegalArgumentException p0 = new IllegalArgumentException("parameters must not be null");
                throw p0;
            }
        }
    }

    private void B(nc.f p0) {
        this.a.trace("open using draft: {}", this.j);
        this.h = ReadyState.OPEN;
        this.L();
        try {
            this.d.onWebsocketOpen(this, p0);
        }
        catch (RuntimeException e) {
            this.d.onWebsocketError(this, e);
        }
    }

    private void E(java.util.Collection p0) {
        boolean v0 = this.A();
        if (v0 != 0) {
            if (p0 != 0) {
                ArrayList v0 = new ArrayList();
                Iterator p0 = p0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    this.a.trace("send frame: {}", ((f) v1));
                    ByteBuffer v1 = this.j.g(((f) v1));
                    v0.add(v1);
                    // loop back -> :goto_11
                }
                this.N(v0);
                return;
            }
            IllegalArgumentException p0 = new IllegalArgumentException();
            throw p0;
        }
        WebsocketNotConnectedException p0 = new WebsocketNotConnectedException();
        throw p0;
    }

    private void M(java.nio.ByteBuffer p0) {
        int v1 = p0.remaining();
        Integer v1 = Integer.valueOf(v1);
        int v2 = p0.remaining();
        if (v2 > 1000) {
        } else {
            byte[] v3 = p0.array();
            String v2 = new String(v3);
        }
        this.a.trace("write({}): {}", v1, v2);
        this.b.add(p0);
        this.d.onWriteDemand(this);
    }

    private void N(java.util.List p0) {
        synchronized (this.s) {
            try {
                Iterator p0 = p0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    this.M(((ByteBuffer) v1));
                    // loop back -> :goto_7
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private void h(RuntimeException p0) {
        ByteBuffer v0 = this.o(500);
        this.M(v0);
        String p0 = p0.getMessage();
        this.n(-1, p0, 0);
    }

    private void i(org.java_websocket.exceptions.InvalidDataException p0) {
        ByteBuffer v0 = this.o(404);
        this.M(v0);
        int v0 = p0.getCloseCode();
        String p0 = p0.getMessage();
        this.n(v0, p0, 0);
    }

    private void k(java.nio.ByteBuffer p0) {
        try {
            List p0 = this.j.u(p0);
            Iterator p0 = p0.iterator();
            boolean v0 = p0.hasNext();
            if (v0 != 0) {
                Object v0 = p0.next();
                this.a.trace("matched frame: {}", ((f) v0));
                this.j.o(this, ((f) v0));
            }
            // loop back -> :goto_a
            catch (Error e) {
                this.a.error("Closing web socket due to an error during frame processing");
                Exception v0 = new Exception(e);
                this.d.onWebsocketError(this, v0);
                StringBuilder v0 = new StringBuilder();
                v0.append("Got error ");
                Class p0 = e.getClass();
                String p0 = p0.getName();
                v0.append(p0);
                String p0 = v0.toString();
                this.b(1011, p0);
                catch (LinkageError e) {
                    catch (ThreadDeath e) {
                        catch (VirtualMachineError e) {
                            this.a.error("Got fatal error during frame processing");
                            throw e;
                            catch (InvalidDataException e) {
                                this.a.error("Closing due to invalid data in frame", e);
                                this.d.onWebsocketError(this, e);
                                this.d(e);
                                catch (LimitExceededException e) {
                                int v0 = e.getLimit();
                                if (v0 == 2147483647) {
                                this.a.error("Closing due to invalid size of frame", e);
                                this.d.onWebsocketError(this, e);
                                }
                                this.d(e);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean l(java.nio.ByteBuffer p0) {
        int v0 = this.l.capacity();
        if (v0 == 0) {
        } else {
            int v0 = this.l.remaining();
            int v1 = p0.remaining();
            if (v0 < v1) {
                int v0 = this.l.capacity();
                int v1 = p0.remaining();
                ByteBuffer v0 = ByteBuffer.allocate((v0 + v1));
                this.l.flip();
                v0.put(this.l);
                this.l = v0;
            }
            this.l.put(p0);
            this.l.flip();
        }
        this.l.mark();
        try {
        }
        if (this.k == Role.SERVER) {
            try {
                if (this.j == 0) {
                    Iterator v2 = this.i.iterator();
                    catch (InvalidHandshakeException e) {
                        catch (InvalidHandshakeException e) {
                            boolean v3 = v2.hasNext();
                            if (v3 != 0) {
                                Object v3 = v2.next();
                                a v3 = ((a) v3).f();
                            }
                            try {
                                v3.t(this.k);
                                this.l.reset();
                                f v4 = v3.v(this.l);
                                if ((v4 instanceof a) == 0) {
                                this.a.trace("Closing due to wrong handshake");
                                InvalidDataException v3 = new InvalidDataException(1002, "wrong http function");
                                this.i(v3);
                                return 0;
                                }
                                HandshakeState v8 = v3.b(((a) "Closing due to wrong handshake"));
                                if (v8 != HandshakeState.MATCHED) { /* -> :cond_58 */ }
                                String v8 = ((a) "Closing due to wrong handshake").b();
                                this.q = v8;
                            }
                            try {
                                i v8 = this.d.onWebsocketHandshakeReceivedAsServer(this, v3, ((a) "Closing due to wrong handshake"));
                            }
                            try {
                                c v8 = v3.n(((a) "Closing due to wrong handshake"), v8);
                                List v8 = v3.j(v8);
                                this.N(v8);
                                this.j = v3;
                                this.B(((a) "Closing due to wrong handshake"));
                                return 1;
                                catch (RuntimeException e) {
                                this.a.error("Closing due to internal server error", e);
                                this.d.onWebsocketError(this, e);
                                this.h(e);
                                return 0;
                                catch (InvalidDataException e) {
                                this.a.trace("Closing due to wrong handshake. Possible handshake rejection", e);
                                this.i(e);
                                }
                                return 0;
                                try {
                                if (this.j == 0) {
                                this.a.trace("Closing due to protocol error: no draft matches");
                                InvalidDataException v2 = new InvalidDataException(1002, "no draft matches");
                                this.i(v2);
                                }
                                return 0;
                                f v2 = v2.v(this.l);
                                if ((v2 instanceof a) == 0) {
                                this.a.trace(this.a);
                                this.n(1002, "wrong http function", 0);
                                return 0;
                                }
                                HandshakeState v3 = this.j.b(((a) this.a));
                                if (v3 == HandshakeState.MATCHED) {
                                this.B(((a) this.a));
                                return 1;
                                }
                                this.a.trace("Closing due to protocol error: the handshake did finally not match");
                                this.b(1002, "the handshake did finally not match");
                                return 0;
                                if ("the handshake did finally not match" == Role.CLIENT) {
                                this.j.t("the handshake did finally not match");
                                f v2 = this.j.v(this.l);
                                if ((v2 instanceof h) != 0) { /* -> :cond_12c */ }
                                this.a.trace(HandshakeState.MATCHED);
                                this.n(1002, "wrong http function", 0);
                                return 0;
                                HandshakeState v3 = this.j.a(this.m, ((h) this.a));
                                }
                                if (v3 != HandshakeState.MATCHED) { /* -> :cond_16f */ }
                                try {
                                this.d.onWebsocketHandshakeReceivedAsClient(this, this.m, ((h) this.a));
                                }
                                try {
                                this.B(((h) this.a));
                                return 1;
                                catch (RuntimeException e) {
                                this.a.error("Closing since client was never connected", e);
                                this.d.onWebsocketError(this, e);
                                String v2 = e.getMessage();
                                this.n(-1, v2, 0);
                                return 0;
                                catch (InvalidDataException e) {
                                this.a.trace("Closing due to invalid data exception. Possible handshake rejection", e);
                                int v3 = e.getCloseCode();
                                String v2 = e.getMessage();
                                this.n(v3, v2, 0);
                                return 0;
                                this.a.trace("Closing due to protocol error: draft {} refuses handshake", this.j);
                                StringBuilder v2 = new StringBuilder();
                                v2.append("draft ");
                                v2.append(this.j);
                                v2.append(" refuses handshake");
                                String v2 = v2.toString();
                                this.b(1002, v2);
                                }
                                catch (IncompleteHandshakeException e) {
                                catch (IncompleteHandshakeException e) {
                                catch (IncompleteHandshakeException e) {
                                catch (IncompleteHandshakeException e) {
                                catch (IncompleteHandshakeException e) {
                                catch (IncompleteHandshakeException e) {
                                catch (IncompleteHandshakeException e) {
                                catch (InvalidHandshakeException e) {
                                catch (InvalidHandshakeException e) {
                                catch (InvalidHandshakeException e) {
                                catch (InvalidHandshakeException e) {
                                try {
                                this.a.trace("Closing due to invalid handshake", e);
                                this.d(e);
                                }
                                int v3 = this.l.capacity();
                                if (v3 != 0) { /* -> :cond_1c3 */ }
                                this.l.reset();
                                int v2 = e.getPreferredSize();
                                if (v2 != 0) { /* -> :cond_1b9 */ }
                                int v0 = this.l.capacity();
                                ByteBuffer v0 = ByteBuffer.allocate((v0 + 16));
                                this.l = v0;
                                v0.put(p0);
                                int v0 = this.l.limit();
                                this.l.position(v0);
                                int v0 = this.l.capacity();
                                this.l.limit(v0);
                                return 0;
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private java.nio.ByteBuffer o(int p0) {
        if (p0 != 404) {
        } else {
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("HTTP/1.1 ");
        v0.append("404 WebSocket Upgrade Failure");
        v0.append("\r\nContent-Type: text/html\r\nServer: TooTallNate Java-WebSocket\r\nContent-Length: ");
        int v1 = "404 WebSocket Upgrade Failure".length();
        v0.append((v1 + 48));
        v0.append("\r\n\r\n<html><head></head><body><h1>");
        v0.append("404 WebSocket Upgrade Failure");
        v0.append("</h1></body></html>");
        String p0 = v0.toString();
        byte[] p0 = c.a(p0);
        ByteBuffer p0 = ByteBuffer.wrap(p0);
        return p0;
    }

    public boolean A() {
        if (this.h == ReadyState.OPEN) {
        } else {
        }
        return 0;
    }

    public void C(String p0) {
        if (p0 != 0) {
            if (this.k == Role.CLIENT) {
            } else {
            }
            List p0 = this.j.h(p0, 0);
            this.E(p0);
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        throw p0;
    }

    public void D(java.nio.ByteBuffer p0) {
        if (p0 != 0) {
            if (this.k == Role.CLIENT) {
            } else {
            }
            List p0 = this.j.i(p0, 0);
            this.E(p0);
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        throw p0;
    }

    public void F(byte[] p0) {
        ByteBuffer p0 = ByteBuffer.wrap(p0);
        this.D(p0);
    }

    public void G(org.java_websocket.enums.Opcode p0, java.nio.ByteBuffer p1, boolean p2) {
        List p0 = this.j.e(p0, p1, p2);
        this.E(p0);
    }

    public void H(java.util.Collection p0) {
        this.E(p0);
    }

    public void I() {
        h v0 = this.d.onPreparePing(this);
        if (v0 != 0) {
            this.sendFrame(v0);
            return;
        }
        NullPointerException v0 = new NullPointerException("onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
        throw v0;
    }

    public void J(Object p0) {
        this.t = p0;
    }

    public void K(nc.b p0) {
        b v0 = this.j.m(p0);
        this.m = v0;
        String p0 = p0.b();
        this.q = p0;
        try {
            this.d.onWebsocketHandshakeSentAsClient(this, this.m);
        }
        List p0 = this.j.j(this.m);
        this.N(p0);
        return;
        catch (RuntimeException e) {
            this.a.error("Exception in startHandshake", e);
            this.d.onWebsocketError(this, e);
            StringBuilder v1 = new StringBuilder();
            v1.append("rejected because of ");
            v1.append(e);
            String p0 = v1.toString();
            InvalidHandshakeException v0 = new InvalidHandshakeException(p0);
            throw v0;
            catch (InvalidDataException e) {
                InvalidHandshakeException p0 = new InvalidHandshakeException("Handshake data rejected by client.");
                throw p0;
            }
        }
    }

    public void L() {
        long v0 = System.nanoTime();
        this.r = v0;
    }

    public void a(int p0) {
        this.c(p0, "", 0);
    }

    public void b(int p0, String p1) {
        this.c(p0, p1, 0);
    }

    public void c(int p0, String p1, boolean p2) {
        synchronized (this) {
            try {
                if (this.h != ReadyState.CLOSING) {
                    if (this.h != ReadyState.CLOSED) {
                        if (this.h == ReadyState.OPEN) {
                            if (p0 == 1006) {
                                this.h = ReadyState.CLOSING;
                                this.n(p0, p1, 0);
                            }
                            return;
                        }
                        try {
                            CloseHandshakeType v1 = this.j.l();
                        }
                        if (v1 != CloseHandshakeType.NONE) {
                            if (p2 == 0) {
                                try {
                                this.d.onWebsocketCloseInitiated(this, p0, p1);
                                }
                                catch (RuntimeException e) {
                                try {
                                this.d.onWebsocketError(this, e);
                                boolean v1 = this.A();
                                if (v1 != 0) {
                                b v1 = new b();
                                v1.r(p1);
                                v1.q(p0);
                                v1.h();
                                this.sendFrame(v1);
                                }
                                catch (InvalidDataException e) {
                                catch (InvalidDataException e) {
                                try {
                                this.a.error("generated frame is invalid", e);
                                this.d.onWebsocketError(this, e);
                                this.n(1006, "generated frame is invalid", 0);
                                this.n(p0, p1, p2);
                                if (p0 != -3) { /* -> :cond_6d */ }
                                this.n(-3, p1, 1);
                                if (1 != 1002) { /* -> :cond_75 */ }
                                this.n(1, p1, p2);
                                this.n(-1, p1, 0);
                                this.h = ReadyState.CLOSING;
                                this.l = 0;
                                }
                                }
                                return;
                                }
                                return;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                throw e;
                                }
                                }
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void d(org.java_websocket.exceptions.InvalidDataException p0) {
        int v0 = p0.getCloseCode();
        String p0 = p0.getMessage();
        this.c(v0, p0, 0);
    }

    public void e(int p0, String p1) {
        this.f(p0, p1, 0);
    }

    public void f(int p0, String p1, boolean p2) {
        synchronized (this) {
            try {
            }
            if (this.h == ReadyState.CLOSED) {
                return;
            }
            try {
                if (this.h == ReadyState.OPEN) {
                    if (p0 == 1006) {
                        this.h = ReadyState.CLOSING;
                    }
                }
                if (this.e != 0) {
                    this.e.cancel();
                }
            }
            if (this.f != 0) {
                try {
                    this.f.close();
                }
                catch (IOException e) {
                    try {
                        String v1 = e.getMessage();
                        if (v1 != 0) {
                            String v1 = e.getMessage();
                            boolean v1 = v1.equals("Broken pipe");
                            if (v1 != 0) {
                                this.a.trace("Caught IOException: Broken pipe during closeConnection()", e);
                            } else {
                                this.a.error("Exception during channel.close()", e);
                                this.d.onWebsocketError(this, e);
                            }
                        }
                        try {
                            this.d.onWebsocketClose(this, p0, p1, p2);
                        }
                        catch (RuntimeException e) {
                            try {
                                this.d.onWebsocketError(this, e);
                                if (this.j != 0) {
                                this.j.s();
                                }
                                this.m = 0;
                                this.h = ReadyState.CLOSED;
                            }
                        }
                        return;
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                throw e;
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected void g(int p0, boolean p1) {
        this.f(p0, "", p1);
    }

    public void j(java.nio.ByteBuffer p0) {
        int v1 = p0.remaining();
        Integer v1 = Integer.valueOf(v1);
        int v2 = p0.remaining();
        if (v2 > 1000) {
        } else {
            byte[] v3 = p0.array();
            int v4 = p0.position();
            int v5 = p0.remaining();
            String v2 = new String(v3, v4, v5);
        }
        this.a.trace("process({}): ({})", v1, v2);
        if (this.h != ReadyState.NOT_YET_CONNECTED) {
            if (this.h == ReadyState.OPEN) {
                this.k(p0);
                boolean v0 = this.l(p0);
                if (v0 != 0) {
                    boolean v0 = this.y();
                    if (v0 == 0) {
                        boolean v0 = this.x();
                        if (v0 == 0) {
                            boolean v0 = p0.hasRemaining();
                            if (v0 != 0) {
                                this.k(p0);
                            } else {
                                boolean p0 = this.l.hasRemaining();
                                if (p0 != 0) {
                                this.k(this.l);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void m() {
        if (this.h == ReadyState.NOT_YET_CONNECTED) {
            this.g(-1, 1);
        } else {
            if (this.g != 0) {
                int v0 = this.o.intValue();
                boolean v2 = this.p.booleanValue();
                this.f(v0, this.n, v2);
            } else {
                CloseHandshakeType v0 = this.j.l();
                if (v0 == CloseHandshakeType.NONE) {
                    this.g(1000, v2);
                } else {
                    CloseHandshakeType v0 = this.j.l();
                    if (v0 == CloseHandshakeType.ONEWAY) {
                        if (this.k == Role.SERVER) {
                            this.g(1006, v2);
                        } else {
                            this.g(1000, v2);
                            this.g(1006, v2);
                        }
                    }
                }
            }
        }
    }

    public void n(int p0, String p1, boolean p2) {
        synchronized (this) {
            try {
            }
            if (this.g != 0) {
                return;
            }
            try {
                Integer v0 = Integer.valueOf(p0);
                this.o = v0;
                this.n = p1;
                Boolean v0 = Boolean.valueOf(p2);
                this.p = v0;
                this.g = 1;
                this.d.onWriteDemand(this);
            }
            try {
                this.d.onWebsocketClosing(this, p0, p1, p2);
            }
            catch (RuntimeException e) {
                try {
                    this.a.error("Exception in onWebsocketClosing", e);
                    this.d.onWebsocketError(this, e);
                    if (this.j != 0) {
                        this.j.s();
                    }
                    this.m = 0;
                }
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                        }
                        throw e;
                    }
                }
            }
        }
    }

    public Object p() {
        return this.t;
    }

    long q() {
        return this.r;
    }

    public java.net.InetSocketAddress r() {
        InetSocketAddress v0 = this.d.getLocalSocketAddress(this);
        return v0;
    }

    public oc.a s() {
        if (this.j == 0) {
            return 0;
        }
        if ((0 instanceof b) != 0) {
            a v0 = ((b) 0).N();
            return v0;
        }
        IllegalArgumentException v0 = new IllegalArgumentException("This draft does not support Sec-WebSocket-Protocol");
        throw v0;
    }

    public void sendFrame(mc.f p0) {
        List p0 = Collections.singletonList(p0);
        this.E(p0);
    }

    public org.java_websocket.enums.ReadyState t() {
        return this.h;
    }

    public String toString() {
        String v0 = this.toString();
        return v0;
    }

    public java.net.InetSocketAddress u() {
        InetSocketAddress v0 = this.d.getRemoteSocketAddress(this);
        return v0;
    }

    public org.java_websocket.e v() {
        return this.d;
    }

    public boolean w() {
        boolean v0 = this.b.isEmpty();
        return (v0 ^ 1);
    }

    public boolean x() {
        if (this.h == ReadyState.CLOSED) {
        } else {
        }
        return 0;
    }

    public boolean y() {
        if (this.h == ReadyState.CLOSING) {
        } else {
        }
        return 0;
    }

    public boolean z() {
        return this.g;
    }

}