package com.onesignal;

import java.net.Socket;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

// Source file: SourceFile
public class TLS12SocketFactory extends javax.net.ssl.SSLSocketFactory {
    javax.net.ssl.SSLSocketFactory sslSocketFactory;

    public TLS12SocketFactory(javax.net.ssl.SSLSocketFactory p0) {
        super();
        this.sslSocketFactory = p0;
    }

    private java.net.Socket enableTLS(java.net.Socket p0) {
        if ((p0 instanceof SSLSocket) != 0) {
            String[] v1 = new String[]{"TLSv1.2"};
            ((SSLSocket) p0).setEnabledProtocols(v1);
        }
        return p0;
    }

    public java.net.Socket createSocket() {
        Socket v0 = this.sslSocketFactory.createSocket();
        Socket v0 = this.enableTLS(v0);
        return v0;
    }

    public java.net.Socket createSocket(String p0, int p1) {
        Socket p0 = this.sslSocketFactory.createSocket(p0, p1);
        Socket p0 = this.enableTLS(p0);
        return p0;
    }

    public java.net.Socket createSocket(String p0, int p1, java.net.InetAddress p2, int p3) {
        Socket p0 = this.sslSocketFactory.createSocket(p0, p1, p2, p3);
        Socket p0 = this.enableTLS(p0);
        return p0;
    }

    public java.net.Socket createSocket(java.net.InetAddress p0, int p1) {
        Socket p0 = this.sslSocketFactory.createSocket(p0, p1);
        Socket p0 = this.enableTLS(p0);
        return p0;
    }

    public java.net.Socket createSocket(java.net.InetAddress p0, int p1, java.net.InetAddress p2, int p3) {
        Socket p0 = this.sslSocketFactory.createSocket(p0, p1, p2, p3);
        Socket p0 = this.enableTLS(p0);
        return p0;
    }

    public java.net.Socket createSocket(java.net.Socket p0, String p1, int p2, boolean p3) {
        Socket p0 = this.sslSocketFactory.createSocket(p0, p1, p2, p3);
        Socket p0 = this.enableTLS(p0);
        return p0;
    }

    public String[] getDefaultCipherSuites() {
        String[] v0 = this.sslSocketFactory.getDefaultCipherSuites();
        return v0;
    }

    public String[] getSupportedCipherSuites() {
        String[] v0 = this.sslSocketFactory.getSupportedCipherSuites();
        return v0;
    }

}