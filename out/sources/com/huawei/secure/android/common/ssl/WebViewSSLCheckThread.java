package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import com.huawei.secure.android.common.ssl.util.f;
import com.huawei.secure.android.common.ssl.util.g;
import io.grpc.internal.GrpcUtil;
import java.io.IOException;
import java.io.Reader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;

/* JADX INFO: loaded from: classes5.dex */
public class WebViewSSLCheckThread extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44869i = "WebViewSSLCheckThread";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLSocketFactory f44870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HostnameVerifier f44871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.apache.http.conn.ssl.SSLSocketFactory f44872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private X509HostnameVerifier f44873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SslErrorHandler f44874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f44875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Callback f44876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f44877h;

    public interface Callback {
        void onCancel(Context context, String str);

        void onProceed(Context context, String str);
    }

    static class a implements okhttp3.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callback f44878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f44879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SslErrorHandler f44881d;

        a(Callback callback, Context context, String str, SslErrorHandler sslErrorHandler) {
            this.f44878a = callback;
            this.f44879b = context;
            this.f44880c = str;
            this.f44881d = sslErrorHandler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            g.b(WebViewSSLCheckThread.f44869i, "onFailure , IO Exception : " + iOException.getMessage());
            Callback callback = this.f44878a;
            if (callback != null) {
                callback.onCancel(this.f44879b, this.f44880c);
            } else {
                this.f44881d.cancel();
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            g.b(WebViewSSLCheckThread.f44869i, "onResponse . proceed");
            Callback callback = this.f44878a;
            if (callback != null) {
                callback.onProceed(this.f44879b, this.f44880c);
            } else {
                this.f44881d.proceed();
            }
        }
    }

    public WebViewSSLCheckThread() {
    }

    private void b() {
        String str = f44869i;
        g.c(str, "callbackCancel: ");
        Callback callback = this.f44876g;
        if (callback != null) {
            callback.onCancel(this.f44877h, this.f44875f);
        } else if (this.f44874e != null) {
            g.c(str, "callbackCancel 2: ");
            this.f44874e.cancel();
        }
    }

    private void c() {
        g.c(f44869i, "callbackProceed: ");
        Callback callback = this.f44876g;
        if (callback != null) {
            callback.onProceed(this.f44877h, this.f44875f);
            return;
        }
        SslErrorHandler sslErrorHandler = this.f44874e;
        if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    public static void checkServerCertificateWithOK(SslErrorHandler sslErrorHandler, String str, Context context) {
        checkServerCertificateWithOK(sslErrorHandler, str, context, null);
    }

    public X509HostnameVerifier getApacheHostnameVerifier() {
        return this.f44873d;
    }

    public org.apache.http.conn.ssl.SSLSocketFactory getApacheSSLSocketFactory() {
        return this.f44872c;
    }

    public Callback getCallback() {
        return this.f44876g;
    }

    public Context getContext() {
        return this.f44877h;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.f44871b;
    }

    public SslErrorHandler getSslErrorHandler() {
        return this.f44874e;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.f44870a;
    }

    public String getUrl() {
        return this.f44875f;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0149  */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        Throwable th;
        HttpsURLConnection httpsURLConnection;
        Exception e7;
        super.run();
        HttpsURLConnection httpsURLConnection2 = null;
        if (this.f44872c != null && this.f44873d != null) {
            if (this.f44874e == null || TextUtils.isEmpty(this.f44875f)) {
                g.b(f44869i, "sslErrorHandler or url is null");
                b();
                return;
            }
            try {
                try {
                    this.f44872c.setHostnameVerifier(this.f44873d);
                    org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory = this.f44872c;
                    if (sSLSocketFactory instanceof SecureApacheSSLSocketFactory) {
                        ((SecureApacheSSLSocketFactory) sSLSocketFactory).setContext(this.f44877h);
                    }
                    BasicHttpParams basicHttpParams = new BasicHttpParams();
                    HttpConnectionParams.setConnectionTimeout(basicHttpParams, 30000);
                    HttpConnectionParams.setSoTimeout(basicHttpParams, 30000);
                    SchemeRegistry schemeRegistry = new SchemeRegistry();
                    schemeRegistry.register(new Scheme("https", this.f44872c, GrpcUtil.DEFAULT_PORT_SSL));
                    schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
                    DefaultHttpClient defaultHttpClient = new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
                    HttpGet httpGet = new HttpGet();
                    httpGet.setURI(new URI(this.f44875f));
                    HttpResponse httpResponseExecute = defaultHttpClient.execute(httpGet);
                    g.c(f44869i, "status code is : " + httpResponseExecute.getStatusLine().getStatusCode());
                    f.a((Reader) null);
                    c();
                    return;
                } catch (Exception e8) {
                    g.b(f44869i, "run: exception : " + e8.getMessage());
                    b();
                    f.a((Reader) null);
                    return;
                }
            } catch (Throwable th2) {
                f.a((Reader) null);
                throw th2;
            }
        }
        if (this.f44870a == null || this.f44871b == null) {
            b();
            return;
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL(this.f44875f).openConnection();
            if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                try {
                    try {
                        httpsURLConnection.setSSLSocketFactory(this.f44870a);
                        httpsURLConnection.setHostnameVerifier(this.f44871b);
                        httpsURLConnection.setRequestMethod("GET");
                        httpsURLConnection.setConnectTimeout(10000);
                        httpsURLConnection.setReadTimeout(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
                        httpsURLConnection.connect();
                        httpsURLConnection2 = httpsURLConnection;
                    } catch (Exception e9) {
                        e7 = e9;
                        g.b(f44869i, "exception : " + e7.getMessage());
                        b();
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th;
                }
            }
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            c();
        } catch (Exception e10) {
            e7 = e10;
            httpsURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpsURLConnection = null;
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            throw th;
        }
    }

    public void setApacheHostnameVerifier(X509HostnameVerifier x509HostnameVerifier) {
        this.f44873d = x509HostnameVerifier;
    }

    public void setApacheSSLSocketFactory(org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory) {
        this.f44872c = sSLSocketFactory;
    }

    public void setCallback(Callback callback) {
        this.f44876g = callback;
    }

    public void setContext(Context context) {
        this.f44877h = context;
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f44871b = hostnameVerifier;
    }

    public void setSslErrorHandler(SslErrorHandler sslErrorHandler) {
        this.f44874e = sslErrorHandler;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f44870a = sSLSocketFactory;
    }

    public void setUrl(String str) {
        this.f44875f = str;
    }

    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyManagementException, KeyStoreException {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setContext(context);
        setSslSocketFactory(new SecureSSLSocketFactoryNew(new c(context)));
        setHostnameVerifier(new StrictHostnameVerifier());
        try {
            setApacheSSLSocketFactory(new SecureApacheSSLSocketFactory((KeyStore) null, new c(context)));
        } catch (UnrecoverableKeyException e7) {
            g.b(f44869i, "WebViewSSLCheckThread: UnrecoverableKeyException : " + e7.getMessage());
        }
        setApacheHostnameVerifier(SecureApacheSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
    }

    public static void checkServerCertificateWithOK(SslErrorHandler sslErrorHandler, String str, Context context, Callback callback) {
        if (sslErrorHandler == null || TextUtils.isEmpty(str) || context == null) {
            g.b(f44869i, "checkServerCertificateWithOK: handler or url or context is null");
            return;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        try {
            SecureSSLSocketFactoryNew secureSSLSocketFactoryNew = new SecureSSLSocketFactoryNew(new c(context));
            secureSSLSocketFactoryNew.setContext(context);
            builder.sslSocketFactory(secureSSLSocketFactoryNew, new c(context));
            builder.hostnameVerifier(new StrictHostnameVerifier());
            builder.build().newCall(new Request.Builder().url(str).build()).enqueue(new a(callback, context, str, sslErrorHandler));
        } catch (Exception e7) {
            g.b(f44869i, "checkServerCertificateWithOK: exception : " + e7.getMessage());
            sslErrorHandler.cancel();
        }
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier) {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setSslSocketFactory(sSLSocketFactory);
        setHostnameVerifier(hostnameVerifier);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory, X509HostnameVerifier x509HostnameVerifier) {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setApacheSSLSocketFactory(sSLSocketFactory);
        setApacheHostnameVerifier(x509HostnameVerifier);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory, X509HostnameVerifier x509HostnameVerifier, Callback callback, Context context) {
        this.f44874e = sslErrorHandler;
        this.f44875f = str;
        this.f44872c = sSLSocketFactory;
        this.f44873d = x509HostnameVerifier;
        this.f44876g = callback;
        this.f44877h = context;
    }
}
