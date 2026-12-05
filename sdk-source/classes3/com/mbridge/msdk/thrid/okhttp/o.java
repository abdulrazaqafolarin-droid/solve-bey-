package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: EventListener.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class o {
    public static final o NONE = new a();

    /* JADX INFO: compiled from: EventListener.java */
    public static class a extends o {
    }

    /* JADX INFO: compiled from: EventListener.java */
    public static class b implements c {
        public b() {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.o.c
        public o a(d dVar) {
            return o.this;
        }
    }

    /* JADX INFO: compiled from: EventListener.java */
    public interface c {
        o a(d dVar);
    }

    public static c factory(o oVar) {
        return oVar.new b();
    }

    public void callEnd(d dVar) {
    }

    public void callStart(d dVar) {
    }

    public void requestBodyStart(d dVar) {
    }

    public void requestHeadersStart(d dVar) {
    }

    public void responseBodyStart(d dVar) {
    }

    public void responseHeadersStart(d dVar) {
    }

    public void secureConnectStart(d dVar) {
    }

    public void callFailed(d dVar, IOException iOException) {
    }

    public void connectionAcquired(d dVar, h hVar) {
    }

    public void connectionReleased(d dVar, h hVar) {
    }

    public void dnsStart(d dVar, String str) {
    }

    public void requestBodyEnd(d dVar, long j) {
    }

    public void requestHeadersEnd(d dVar, y yVar) {
    }

    public void responseBodyEnd(d dVar, long j) {
    }

    public void responseHeadersEnd(d dVar, a0 a0Var) {
    }

    public void secureConnectEnd(d dVar, @Nullable q qVar) {
    }

    public void connectStart(d dVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void dnsEnd(d dVar, String str, List<InetAddress> list) {
    }

    public void connectEnd(d dVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable w wVar) {
    }

    public void connectFailed(d dVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable w wVar, IOException iOException) {
    }
}
