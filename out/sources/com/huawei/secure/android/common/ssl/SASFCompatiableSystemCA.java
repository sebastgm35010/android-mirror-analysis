package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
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
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class SASFCompatiableSystemCA extends SSLSocketFactory {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44798i = "SASFCompatiableSystemCA";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile SASFCompatiableSystemCA f44799j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLContext f44800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocket f44801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f44802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f44803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private X509TrustManager f44804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f44805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f44806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f44807h;

    private SASFCompatiableSystemCA(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        super(keyStore);
        this.f44801b = null;
    }

    static void a(X509TrustManager x509TrustManager) {
        g.c(f44798i, "sasfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f44799j = new SASFCompatiableSystemCA((KeyStore) null, x509TrustManager);
        } catch (KeyManagementException unused) {
            g.b(f44798i, "KeyManagementException");
        } catch (KeyStoreException unused2) {
            g.b(f44798i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused3) {
            g.b(f44798i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused4) {
            g.b(f44798i, "UnrecoverableKeyException");
        }
        g.a(f44798i, "sasf system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static SASFCompatiableSystemCA getInstance(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        com.huawei.secure.android.common.ssl.util.c.a(context);
        if (f44799j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f44799j == null) {
                        f44799j = new SASFCompatiableSystemCA(keyStore, context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f44799j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i7, boolean z6) throws IOException {
        g.c(f44798i, "createSocket: socket host port autoClose");
        Socket socketCreateSocket = this.f44800a.getSocketFactory().createSocket(socket, str, i7, z6);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44801b = sSLSocket;
            this.f44803d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f44805f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f44804e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f44802c;
    }

    public String[] getProtocols() {
        return this.f44807h;
    }

    public SSLContext getSslContext() {
        return this.f44800a;
    }

    public SSLSocket getSslSocket() {
        return this.f44801b;
    }

    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f44803d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f44806g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f44804e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f44805f = strArr;
    }

    public void setContext(Context context) {
        this.f44802c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f44807h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f44800a = sSLContext;
    }

    public void setSslSocket(SSLSocket sSLSocket) {
        this.f44801b = sSLSocket;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f44806g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f44804e = x509TrustManager;
    }

    private SASFCompatiableSystemCA(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        super(keyStore);
        this.f44801b = null;
        if (context == null) {
            g.b(f44798i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager sSFSecureX509SingleInstance = SSFSecureX509SingleInstance.getInstance(context);
        this.f44804e = sSFSecureX509SingleInstance;
        this.f44800a.init(null, new X509TrustManager[]{sSFSecureX509SingleInstance}, null);
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        g.c(f44798i, "createSocket: ");
        Socket socketCreateSocket = this.f44800a.getSocketFactory().createSocket();
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44801b = sSLSocket;
            this.f44803d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    private void a(Socket socket) {
        boolean z6;
        boolean z7 = true;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44807h)) {
            z6 = false;
        } else {
            g.c(f44798i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f44807h);
            z6 = true;
        }
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44806g) && com.huawei.secure.android.common.ssl.util.a.a(this.f44805f)) {
            z7 = false;
        } else {
            g.c(f44798i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!com.huawei.secure.android.common.ssl.util.a.a(this.f44806g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f44806g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f44805f);
            }
        }
        if (!z6) {
            g.c(f44798i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z7) {
            return;
        }
        g.c(f44798i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public SASFCompatiableSystemCA(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException, IllegalArgumentException {
        super(keyStore);
        this.f44801b = null;
        this.f44800a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f44800a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
