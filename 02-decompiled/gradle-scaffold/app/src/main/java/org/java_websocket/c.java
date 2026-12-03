package org.java_websocket;

import mc.h;
import mc.i;
import nc.e;

// Source file: SourceFile
public abstract class c implements org.java_websocket.e {
    private mc.h pingFrame;

    public c() {
        super();
    }

    public mc.h onPreparePing(org.java_websocket.b p0) {
        if (this.pingFrame == 0) {
            h p0 = new h();
            this.pingFrame = p0;
        }
        return this.pingFrame;
    }

    public void onWebsocketHandshakeReceivedAsClient(org.java_websocket.b p0, nc.a p1, nc.h p2) {
        return;
    }

    public nc.i onWebsocketHandshakeReceivedAsServer(org.java_websocket.b p0, kc.a p1, nc.a p2) {
        e p0 = new e();
        return p0;
    }

    public void onWebsocketHandshakeSentAsClient(org.java_websocket.b p0, nc.a p1) {
        return;
    }

    public void onWebsocketPing(org.java_websocket.b p0, mc.f p1) {
        i v0 = new i(((h) p1));
        p0.sendFrame(v0);
    }

    public void onWebsocketPong(org.java_websocket.b p0, mc.f p1) {
        return;
    }

}