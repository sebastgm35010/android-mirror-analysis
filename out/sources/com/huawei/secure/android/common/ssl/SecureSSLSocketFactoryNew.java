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

/* JADX INFO: loaded from: classes5.dex */
public class SecureSSLSocketFactoryNew extends SSLSocketFactory {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44848i = "SecureSSLSocketFactoryNew";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile SecureSSLSocketFactoryNew f44849j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SSLContext f44850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SSLSocket f44851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f44852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String[] f44853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected X509TrustManager f44854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String[] f44855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String[] f44856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String[] f44857h;

    public SecureSSLSocketFactoryNew(InputStream inputStream, String str) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f44850a = null;
        this.f44851b = null;
        this.f44850a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f44850a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    private void a(Socket socket) {
        boolean z6;
        boolean z7 = true;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44857h)) {
            z6 = false;
        } else {
            g.c(f44848i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f44857h);
            z6 = true;
        }
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f44856g) && com.huawei.secure.android.common.ssl.util.a.a(this.f44855f)) {
            z7 = false;
        } else {
            g.c(f44848i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (com.huawei.secure.android.common.ssl.util.a.a(this.f44856g)) {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f44855f);
            } else {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f44856g);
            }
        }
        if (!z6) {
            g.c(f44848i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z7) {
            return;
        }
        g.c(f44848i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public static SecureSSLSocketFactoryNew getInstance(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.huawei.secure.android.common.ssl.util.c.a(context);
        if (f44849j == null) {
            synchronized (SecureSSLSocketFactoryNew.class) {
                try {
                    if (f44849j == null) {
                        f44849j = new SecureSSLSocketFactoryNew(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f44849j.f44852c == null && context != null) {
            f44849j.setContext(context);
        }
        g.a(f44848i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f44849j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7) throws IOException {
        g.c(f44848i, "createSocket: host , port");
        Socket socketCreateSocket = this.f44850a.getSocketFactory().createSocket(str, i7);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44851b = sSLSocket;
            this.f44853d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f44855f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f44854e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f44852c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getProtocols() {
        return this.f44857h;
    }

    public SSLContext getSslContext() {
        return this.f44850a;
    }

    public SSLSocket getSslSocket() {
        return this.f44851b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f44853d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f44856g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f44854e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f44855f = strArr;
    }

    public void setContext(Context context) {
        this.f44852c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f44857h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f44850a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f44856g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f44854e = x509TrustManager;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    private SecureSSLSocketFactoryNew(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f44850a = null;
        this.f44851b = null;
        if (context == null) {
            g.b(f44848i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f44854e = secureX509SingleInstance;
        this.f44850a.init(null, new X509TrustManager[]{secureX509SingleInstance}, null);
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
        g.c(f44848i, "createSocket s host port autoClose");
        Socket socketCreateSocket = this.f44850a.getSocketFactory().createSocket(socket, str, i7, z6);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f44851b = sSLSocket;
            this.f44853d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public SecureSSLSocketFactoryNew(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f44850a = null;
        this.f44851b = null;
        this.f44850a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f44850a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
