package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.io.InputStream;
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
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class SecureSSLSocketFactory extends SSLSocketFactory {

    @Deprecated
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();

    @Deprecated
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44838i = SecureSSLSocketFactory.class.getSimpleName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile SecureSSLSocketFactory f44839j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLContext f44840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocket f44841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f44842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f44843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private X509TrustManager f44844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f44845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f44846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f44847h;

    public SecureSSLSocketFactory(InputStream inputStream, String str) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f44840a = null;
        this.f44841b = null;
        this.f44840a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f44840a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    static void a(X509TrustManager x509TrustManager) {
        g.c(f44838i, "ssf update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f44839j = new SecureSSLSocketFactory(x509TrustManager);
        } catch (KeyManagementException unused) {
            g.b(f44838i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            g.b(f44838i, "NoSuchAlgorithmException");
        }
        g.a(f44838i, "update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static SecureSSLSocketFactory getInstance(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.huawei.secure.android.common.ssl.util.c.a(context);
        if (f44839j == null) {
            synchronized (SecureSSLSocketFactory.class) {
                try {
                    if (f44839j == null) {
                        f44839j = new SecureSSLSocketFactory(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f44839j.f44842c == null && context != null) {
            f44839j.setContext(context);
        }
        g.a(f44838i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f44839j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7) throws IOException {
        g.c(f44838i, "createSocket: host , port");
        Socket socketCreateSocket = this.f44840a.getSocketFactory().createSocket(str, i7);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44841b = sSLSocket;
            this.f44843d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f44845f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f44844e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f44842c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getProtocols() {
        return this.f44847h;
    }

    public SSLContext getSslContext() {
        return this.f44840a;
    }

    public SSLSocket getSslSocket() {
        return this.f44841b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f44843d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f44846g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f44844e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f44845f = strArr;
    }

    public void setContext(Context context) {
        this.f44842c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f44847h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f44840a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f44846g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f44844e = x509TrustManager;
    }

    private void a(Socket socket) {
        boolean z6;
        boolean z7 = true;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44847h)) {
            z6 = false;
        } else {
            g.c(f44838i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f44847h);
            z6 = true;
        }
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44846g) && com.huawei.secure.android.common.ssl.util.a.a(this.f44845f)) {
            z7 = false;
        } else {
            g.c(f44838i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!com.huawei.secure.android.common.ssl.util.a.a(this.f44846g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f44846g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f44845f);
            }
        }
        if (!z6) {
            g.c(f44838i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z7) {
            return;
        }
        g.c(f44838i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    private SecureSSLSocketFactory(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f44840a = null;
        this.f44841b = null;
        if (context == null) {
            g.b(f44838i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f44844e = secureX509SingleInstance;
        this.f44840a.init(null, new X509TrustManager[]{secureX509SingleInstance}, null);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7, InetAddress inetAddress, int i8) throws IOException {
        return createSocket(str, i7);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7, InetAddress inetAddress2, int i8) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i7, boolean z6) throws IOException {
        g.c(f44838i, "createSocket s host port autoClose");
        Socket socketCreateSocket = this.f44840a.getSocketFactory().createSocket(socket, str, i7, z6);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44841b = sSLSocket;
            this.f44843d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public SecureSSLSocketFactory(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f44840a = null;
        this.f44841b = null;
        this.f44840a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f44840a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
