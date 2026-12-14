package com.huawei.hianalytics.mn.no.rs;

import android.text.TextUtils;
import com.google.api.client.json.Json;
import com.google.common.net.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* JADX INFO: loaded from: classes5.dex */
public abstract class no {

    static class mn extends Exception {
        mn(String str) {
            super(str);
        }
    }

    public static op mn(String str, byte[] bArr, Map<String, String> map) {
        return mn(str, bArr, map, "POST");
    }

    private static String no(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            inputStream = httpURLConnection.getInputStream();
            return com.huawei.hianalytics.mn.no.b.pq.mn(inputStream);
        } catch (IOException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "When Response Content From Connection inputStream operation exception! ".concat(String.valueOf(httpURLConnection.getResponseCode())));
            return "";
        } finally {
            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStream);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable] */
    public static op mn(String str, byte[] bArr, Map<String, String> map, String str2) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return new op(-100, "");
        }
        BufferedOutputStream bufferedOutputStream = null;
        int responseCode = -102;
        try {
            try {
                str = mn((String) str, bArr.length, (Map<String, String>) map, str2);
                try {
                    if (str == 0) {
                        op opVar = new op(-101, "");
                        com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) null);
                        com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) null);
                        if (str != 0) {
                            com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                        }
                        return opVar;
                    }
                    map = str.getOutputStream();
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(map);
                        try {
                            bufferedOutputStream2.write(bArr);
                            bufferedOutputStream2.flush();
                            responseCode = str.getResponseCode();
                            op opVar2 = new op(responseCode, no(str));
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream2);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            return opVar2;
                        } catch (mn unused) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "PostRequest(byte[]): No ssl socket factory set!");
                            op opVar3 = new op(-101, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar3;
                        } catch (SecurityException unused2) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "SecurityException with HttpClient. Please check INTERNET permission.");
                            op opVar4 = new op(responseCode, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar4;
                        } catch (ConnectException unused3) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "Network is unreachable or Connection refused");
                            op opVar5 = new op(responseCode, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar5;
                        } catch (UnknownHostException unused4) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "No address associated with hostname or No network");
                            op opVar6 = new op(responseCode, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar6;
                        } catch (SSLHandshakeException unused5) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "Chain validation failed,Certificate expired");
                            op opVar7 = new op(responseCode, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar7;
                        } catch (SSLPeerUnverifiedException unused6) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "Certificate has not been verified,Request is restricted!");
                            op opVar8 = new op(responseCode, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar8;
                        } catch (IOException unused7) {
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "events PostRequest(byte[]): IOException occurred.");
                            op opVar9 = new op(responseCode, "");
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            return opVar9;
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) bufferedOutputStream);
                            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) map);
                            if (str != 0) {
                                com.huawei.hianalytics.mn.no.b.pq.mn((HttpURLConnection) str);
                            }
                            throw th;
                        }
                    } catch (mn unused8) {
                    } catch (SecurityException unused9) {
                    } catch (ConnectException unused10) {
                    } catch (UnknownHostException unused11) {
                    } catch (SSLHandshakeException unused12) {
                    } catch (SSLPeerUnverifiedException unused13) {
                    } catch (IOException unused14) {
                    }
                } catch (mn unused15) {
                    map = 0;
                } catch (ConnectException unused16) {
                    map = 0;
                } catch (UnknownHostException unused17) {
                    map = 0;
                } catch (SSLHandshakeException unused18) {
                    map = 0;
                } catch (SSLPeerUnverifiedException unused19) {
                    map = 0;
                } catch (IOException unused20) {
                    map = 0;
                } catch (SecurityException unused21) {
                    map = 0;
                } catch (Throwable th2) {
                    th = th2;
                    map = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (mn unused22) {
            str = 0;
            map = 0;
        } catch (SecurityException unused23) {
            str = 0;
            map = 0;
        } catch (ConnectException unused24) {
            str = 0;
            map = 0;
        } catch (UnknownHostException unused25) {
            str = 0;
            map = 0;
        } catch (SSLHandshakeException unused26) {
            str = 0;
            map = 0;
        } catch (SSLPeerUnverifiedException unused27) {
            str = 0;
            map = 0;
        } catch (IOException unused28) {
            str = 0;
            map = 0;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
            map = 0;
        }
    }

    private static HttpURLConnection mn(String str, int i7, Map<String, String> map, String str2) throws ProtocolException, mn {
        if (TextUtils.isEmpty(str)) {
            com.huawei.hianalytics.mn.no.qr.mn.pq("HttpClient", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        mn(httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", Json.MEDIA_TYPE);
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, String.valueOf(i7));
        httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, "close");
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        return httpURLConnection;
    }

    private static void mn(HttpURLConnection httpURLConnection) throws mn {
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SocketFactory socketFactoryMn = com.huawei.hianalytics.mn.no.rs.mn.mn(com.huawei.hianalytics.mn.mn.no.a());
            if (socketFactoryMn == null || !(socketFactoryMn instanceof SSLSocketFactory)) {
                throw new mn("No ssl socket factory set");
            }
            httpsURLConnection.setSSLSocketFactory((SSLSocketFactory) socketFactoryMn);
            httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
        }
    }
}
