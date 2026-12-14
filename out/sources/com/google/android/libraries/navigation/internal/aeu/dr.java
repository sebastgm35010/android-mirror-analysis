package com.google.android.libraries.navigation.internal.aeu;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.URL;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class dr {
    public static final PasswordAuthentication a(String str, InetAddress inetAddress, int i7) {
        URL url;
        try {
            url = new URL("https", str, i7, "");
        } catch (MalformedURLException unused) {
            dt.f18779a.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl$1", "requestPasswordAuthentication", "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", str});
            url = null;
        }
        return Authenticator.requestPasswordAuthentication(str, inetAddress, i7, "https", "", null, url, Authenticator.RequestorType.PROXY);
    }
}
