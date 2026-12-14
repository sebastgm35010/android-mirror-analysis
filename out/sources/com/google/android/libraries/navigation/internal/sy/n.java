package com.google.android.libraries.navigation.internal.sy;

import android.annotation.SuppressLint;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.ya.bp;
import j$.net.URLEncoder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;

/* JADX INFO: loaded from: classes4.dex */
final class n implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f36301b = (int) TimeUnit.SECONDS.toMillis(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f36302a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f36303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final eu f36304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tb.b f36305e;

    public n(com.google.android.libraries.navigation.internal.gk.d dVar, eu euVar, com.google.android.libraries.navigation.internal.tb.b bVar) {
        this.f36303c = dVar;
        this.f36304d = euVar;
        this.f36305e = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.sy.s
    @SuppressLint({"TrulyRandom"})
    public final boolean b(r rVar, String str) {
        String language;
        String strReplace;
        File file = new File(str);
        String str2 = ((e) rVar).f36266a;
        try {
            try {
                Locale locale = Locale.getDefault();
                com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f36302a;
                com.google.android.libraries.navigation.internal.gk.d dVar = this.f36303c;
                eu euVar = this.f36304d;
                String strReplace2 = str2.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (zVar == null) {
                    zVar = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
                }
                String str3 = dVar.O().f17372g;
                if (str3 == null) {
                    strReplace = null;
                } else {
                    if (bp.c(locale.getCountry())) {
                        language = locale.getLanguage();
                    } else {
                        language = locale.getLanguage() + "-" + locale.getCountry();
                    }
                    strReplace = str3.replace("$VOICE", URLEncoder.encode(euVar.e() ? euVar.a() : dVar.O().f17379n, "UTF-8")).replace("$LOCALE", URLEncoder.encode(language, "UTF-8")).replace("$TEXT", URLEncoder.encode(strReplace2, "UTF-8")).replace("$LAT_E7", URLEncoder.encode(String.valueOf(zVar.p()), "UTF-8")).replace("$LONG_E7", URLEncoder.encode(String.valueOf(zVar.r()), "UTF-8"));
                }
                if (strReplace == null) {
                    return false;
                }
                URL url = new URL(strReplace);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                com.google.android.libraries.navigation.internal.tb.a aVarA = com.google.android.libraries.navigation.internal.tb.b.a(url);
                aVarA.f36373a.setSSLSocketFactory(sSLContext.getSocketFactory());
                aVarA.f36373a.setConnectTimeout(f36301b);
                InputStream inputStream = aVarA.f36373a.getInputStream();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        int i7 = inputStream.read(bArr);
                        if (i7 == -1) {
                            fileOutputStream.close();
                            inputStream.close();
                            return false;
                        }
                        while (i7 != -1) {
                            fileOutputStream.write(bArr, 0, i7);
                            i7 = inputStream.read(bArr);
                        }
                        fileOutputStream.close();
                        inputStream.close();
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th3;
            } catch (MalformedURLException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1818)).p("Could not synthesize text, malformed URL");
                return false;
            }
        } catch (SocketTimeoutException | IOException | IllegalStateException | KeyManagementException | NoSuchAlgorithmException unused2) {
            return false;
        }
    }
}
