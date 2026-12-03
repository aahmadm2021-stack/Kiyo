package org.java_websocket;

// Source file: SourceFile
public abstract interface e {
    public abstract java.net.InetSocketAddress getLocalSocketAddress(org.java_websocket.b p0);

    public abstract java.net.InetSocketAddress getRemoteSocketAddress(org.java_websocket.b p0);

    public abstract mc.h onPreparePing(org.java_websocket.b p0);

    public abstract void onWebsocketClose(org.java_websocket.b p0, int p1, String p2, boolean p3);

    public abstract void onWebsocketCloseInitiated(org.java_websocket.b p0, int p1, String p2);

    public abstract void onWebsocketClosing(org.java_websocket.b p0, int p1, String p2, boolean p3);

    public abstract void onWebsocketError(org.java_websocket.b p0, Exception p1);

    public abstract void onWebsocketHandshakeReceivedAsClient(org.java_websocket.b p0, nc.a p1, nc.h p2);

    public abstract nc.i onWebsocketHandshakeReceivedAsServer(org.java_websocket.b p0, kc.a p1, nc.a p2);

    public abstract void onWebsocketHandshakeSentAsClient(org.java_websocket.b p0, nc.a p1);

    public abstract void onWebsocketMessage(org.java_websocket.b p0, String p1);

    public abstract void onWebsocketMessage(org.java_websocket.b p0, java.nio.ByteBuffer p1);

    public abstract void onWebsocketOpen(org.java_websocket.b p0, nc.f p1);

    public abstract void onWebsocketPing(org.java_websocket.b p0, mc.f p1);

    public abstract void onWebsocketPong(org.java_websocket.b p0, mc.f p1);

    public abstract void onWriteDemand(org.java_websocket.b p0);

}