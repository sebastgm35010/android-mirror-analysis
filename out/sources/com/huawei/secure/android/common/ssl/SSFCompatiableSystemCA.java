package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public class SSFCompatiableSystemCA extends SSLSocketFactory {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44808i = "SSFCompatiableSystemCA";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile SSFCompatiableSystemCA f44809j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLContext f44810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocket f44811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f44812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f44813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private X509TrustManager f44814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f44815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f44816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f44817h;

    private SSFCompatiableSystemCA(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f44810a = null;
        this.f44811b = null;
        if (context == null) {
            g.b(f44808i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager sSFSecureX509SingleInstance = SSFSecureX509SingleInstance.getInstance(context);
        this.f44814e = sSFSecureX509SingleInstance;
        this.f44810a.init(null, new X509TrustManager[]{sSFSecureX509SingleInstance}, null);
    }

    static void a(X509TrustManager x509TrustManager) {
        g.c(f44808i, "ssfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f44809j = new SSFCompatiableSystemCA(x509TrustManager);
        } catch (KeyManagementException unused) {
            g.b(f44808i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            g.b(f44808i, "NoSuchAlgorithmException");
        }
        g.a(f44808i, "SSF system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static SSFCompatiableSystemCA getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        com.huawei.secure.android.common.ssl.util.c.a(context);
        if (f44809j == null) {
            synchronized (SSFCompatiableSystemCA.class) {
                try {
                    if (f44809j == null) {
                        f44809j = new SSFCompatiableSystemCA(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f44809j.f44812c == null && context != null) {
            f44809j.setContext(context);
        }
        return f44809j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7) throws IOException {
        g.c(f44808i, "createSocket: host , port");
        Socket socketCreateSocket = this.f44810a.getSocketFactory().createSocket(str, i7);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44811b = sSLSocket;
            this.f44813d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f44815f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f44814e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f44812c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getProtocols() {
        return this.f44817h;
    }

    public SSLContext getSslContext() {
        return this.f44810a;
    }

    public SSLSocket getSslSocket() {
        return this.f44811b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f44813d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f44816g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f44814e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f44815f = strArr;
    }

    public void setContext(Context context) {
        this.f44812c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f44817h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f44810a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f44816g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f44814e = x509TrustManager;
    }

    private void a(Socket socket) {
        boolean z6;
        boolean z7 = true;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44817h)) {
            z6 = false;
        } else {
            g.c(f44808i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f44817h);
            z6 = true;
        }
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44816g) && com.huawei.secure.android.common.ssl.util.a.a(this.f44815f)) {
            z7 = false;
        } else {
            g.c(f44808i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!com.huawei.secure.android.common.ssl.util.a.a(this.f44816g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f44816g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f44815f);
            }
        }
        if (!z6) {
            g.c(f44808i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z7) {
            return;
        }
        g.c(f44808i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7, InetAddress inetAddress, int i8) throws IOException {
        return createSocket(str, i7);
    }

    public SSFCompatiableSystemCA(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f44810a = null;
        this.f44811b = null;
        this.f44810a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f44810a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7, InetAddress inetAddress2, int i8) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i7, boolean z6) throws IOException {
        g.c(f44808i, "createSocket: s , host , port , autoClose");
        Socket socketCreateSocket = this.f44810a.getSocketFactory().createSocket(socket, str, i7, z6);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44811b = sSLSocket;
            this.f44813d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }
}
