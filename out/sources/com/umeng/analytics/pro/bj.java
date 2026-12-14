package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes7.dex */
public class bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46128a = "HttpClient";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static HostnameVerifier f46129f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f46131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f46132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bk f46133e;

    public enum a {
        POST,
        GET
    }

    public bj(String str, a aVar, Map<String, String> map, bk bkVar) {
        this.f46130b = str;
        this.f46131c = aVar;
        this.f46132d = map;
        this.f46133e = bkVar;
    }

    private static HostnameVerifier a() {
        if (f46129f == null) {
            f46129f = new HostnameVerifier() { // from class: com.umeng.analytics.pro.bj.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return !TextUtils.isEmpty(str) && bh.f46111a.equalsIgnoreCase(str);
                }
            };
        }
        return f46129f;
    }

    public String a(int i7, String str) {
        HttpsURLConnection httpsURLConnection;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.f46130b).openConnection();
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection.setHostnameVerifier(a());
                Map<String, String> map = this.f46132d;
                if (map != null && !map.isEmpty()) {
                    for (String str2 : this.f46132d.keySet()) {
                        if (!TextUtils.isEmpty(str2)) {
                            httpsURLConnection.setRequestProperty(str2, this.f46132d.get(str2));
                        }
                    }
                }
                httpsURLConnection.setConnectTimeout(i7);
                httpsURLConnection.setReadTimeout(i7);
                if (this.f46131c == a.POST) {
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDefaultUseCaches(false);
                    if (!TextUtils.isEmpty(str)) {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                        outputStreamWriter.write(str);
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                    }
                    httpsURLConnection.connect();
                } else {
                    httpsURLConnection.setRequestMethod("GET");
                }
                if (httpsURLConnection.getResponseCode() == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    String str3 = "";
                    if (streamToByteArray != null) {
                        try {
                            if (streamToByteArray.length > 1) {
                                str3 = new String(streamToByteArray);
                            }
                        } catch (Throwable th) {
                            HelperUtils.safeClose(inputStream);
                            throw th;
                        }
                    }
                    bk bkVar = this.f46133e;
                    if (bkVar != null) {
                        bkVar.a(str3);
                    }
                    HelperUtils.safeClose(inputStream);
                    httpsURLConnection.disconnect();
                    return str3;
                }
            } catch (MalformedURLException unused) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SocketTimeoutException unused2) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (UnknownHostException unused3) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SSLHandshakeException unused4) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (IOException unused5) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (Throwable unused6) {
                if (httpsURLConnection != null) {
                }
                return null;
            }
        } catch (MalformedURLException unused7) {
            httpsURLConnection = null;
        } catch (SocketTimeoutException unused8) {
            httpsURLConnection = null;
        } catch (UnknownHostException unused9) {
            httpsURLConnection = null;
        } catch (SSLHandshakeException unused10) {
            httpsURLConnection = null;
        } catch (IOException unused11) {
            httpsURLConnection = null;
        } catch (Throwable unused12) {
            httpsURLConnection = null;
        }
        httpsURLConnection.disconnect();
        return null;
    }
}
