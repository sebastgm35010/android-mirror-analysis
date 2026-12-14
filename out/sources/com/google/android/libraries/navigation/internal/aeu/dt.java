package com.google.android.libraries.navigation.internal.aeu;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class dt implements com.google.android.libraries.navigation.internal.aer.cd {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f18782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InetSocketAddress f18783d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dr f18784f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f18779a = Logger.getLogger(dt.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final dr f18781e = new dr();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ya.br f18780b = new ds();

    public dt() {
        com.google.android.libraries.navigation.internal.ya.br brVar = f18780b;
        dr drVar = f18781e;
        String str = System.getenv("GRPC_PROXY_EXP");
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        this.f18782c = brVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(drVar);
        this.f18784f = drVar;
        if (str == null) {
            this.f18783d = null;
            return;
        }
        String[] strArrSplit = str.split(":", 2);
        int i7 = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
        f18779a.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "overrideProxy", "Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        this.f18783d = new InetSocketAddress(strArrSplit[0], i7);
    }

    private final com.google.android.libraries.navigation.internal.aer.cc b(InetSocketAddress inetSocketAddress) throws IOException {
        try {
            URI uri = new URI("https", null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
            ProxySelector proxySelector = (ProxySelector) this.f18782c.a();
            if (proxySelector == null) {
                f18779a.logp(Level.FINE, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "proxy selector is null, so continuing without proxy lookup");
                return null;
            }
            List<Proxy> listSelect = proxySelector.select(uri);
            if (listSelect.size() > 1) {
                f18779a.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "More than 1 proxy detected, gRPC will select the first one");
            }
            Proxy proxy = listSelect.get(0);
            if (proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
            PasswordAuthentication passwordAuthenticationA = dr.a(inetSocketAddress2.getHostString(), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort());
            if (inetSocketAddress2.isUnresolved()) {
                inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
            }
            com.google.android.libraries.navigation.internal.aer.ab abVar = new com.google.android.libraries.navigation.internal.aer.ab();
            abVar.c(inetSocketAddress);
            abVar.b(inetSocketAddress2);
            if (passwordAuthenticationA == null) {
                return abVar.a();
            }
            abVar.f18305a = passwordAuthenticationA.getUserName();
            abVar.f18306b = passwordAuthenticationA.getPassword() != null ? new String(passwordAuthenticationA.getPassword()) : null;
            return abVar.a();
        } catch (URISyntaxException e7) {
            f18779a.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e7);
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.cd
    public final com.google.android.libraries.navigation.internal.aer.cc a(SocketAddress socketAddress) throws IOException {
        if (!(socketAddress instanceof InetSocketAddress)) {
            return null;
        }
        if (this.f18783d == null) {
            return b((InetSocketAddress) socketAddress);
        }
        com.google.android.libraries.navigation.internal.aer.ab abVar = new com.google.android.libraries.navigation.internal.aer.ab();
        abVar.b(this.f18783d);
        abVar.c((InetSocketAddress) socketAddress);
        return abVar.a();
    }
}
