package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes5.dex */
public class SecureApacheSSLSocketFactory extends SSLSocketFactory {
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44828i = SecureApacheSSLSocketFactory.class.getSimpleName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile SecureApacheSSLSocketFactory f44829j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLContext f44830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocket f44831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f44832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f44833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private X509TrustManager f44834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f44835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f44836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f44837h;

    private SecureApacheSSLSocketFactory(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        super(keyStore);
        this.f44831b = null;
    }

    static void a(X509TrustManager x509TrustManager) {
        g.c(f44828i, "sasf update socket factory trust manager");
        try {
            f44829j = new SecureApacheSSLSocketFactory((KeyStore) null, x509TrustManager);
        } catch (IOException unused) {
            g.b(f44828i, "IOException");
        } catch (KeyManagementException unused2) {
            g.b(f44828i, "KeyManagementException");
        } catch (KeyStoreException unused3) {
            g.b(f44828i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused4) {
            g.b(f44828i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused5) {
            g.b(f44828i, "UnrecoverableKeyException");
        } catch (CertificateException unused6) {
            g.b(f44828i, "CertificateException");
        }
    }

    public static SecureApacheSSLSocketFactory getInstance(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        com.huawei.secure.android.common.ssl.util.c.a(context);
        if (f44829j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f44829j == null) {
                        f44829j = new SecureApacheSSLSocketFactory(keyStore, context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f44829j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i7, boolean z6) throws IOException {
        g.c(f44828i, "createSocket: socket host port autoClose");
        Socket socketCreateSocket = this.f44830a.getSocketFactory().createSocket(socket, str, i7, z6);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44831b = sSLSocket;
            this.f44833d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f44835f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f44834e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f44832c;
    }

    public String[] getProtocols() {
        return this.f44837h;
    }

    public SSLContext getSslContext() {
        return this.f44830a;
    }

    public SSLSocket getSslSocket() {
        return this.f44831b;
    }

    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f44833d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f44836g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f44834e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f44835f = strArr;
    }

    public void setContext(Context context) {
        this.f44832c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f44837h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f44830a = sSLContext;
    }

    public void setSslSocket(SSLSocket sSLSocket) {
        this.f44831b = sSLSocket;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f44836g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f44834e = x509TrustManager;
    }

    private SecureApacheSSLSocketFactory(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        super(keyStore);
        this.f44831b = null;
        if (context == null) {
            g.b(f44828i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f44834e = secureX509SingleInstance;
        this.f44830a.init(null, new X509TrustManager[]{secureX509SingleInstance}, null);
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        g.c(f44828i, "createSocket: ");
        Socket socketCreateSocket = this.f44830a.getSocketFactory().createSocket();
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44831b = sSLSocket;
            this.f44833d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    private void a(Socket socket) {
        boolean z6;
        boolean z7 = true;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44837h)) {
            z6 = false;
        } else {
            g.c(f44828i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f44837h);
            z6 = true;
        }
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44836g) && com.huawei.secure.android.common.ssl.util.a.a(this.f44835f)) {
            z7 = false;
        } else {
            g.c(f44828i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!com.huawei.secure.android.common.ssl.util.a.a(this.f44836g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f44836g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f44835f);
            }
        }
        if (!z6) {
            g.c(f44828i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z7) {
            return;
        }
        g.c(f44828i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public SecureApacheSSLSocketFactory(KeyStore keyStore, InputStream inputStream, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f44831b = null;
        this.f44830a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f44830a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    public SecureApacheSSLSocketFactory(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f44831b = null;
        this.f44830a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f44830a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
