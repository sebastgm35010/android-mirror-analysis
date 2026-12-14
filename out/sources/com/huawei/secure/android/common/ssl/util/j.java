package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44932b = "X509CertificateUtil";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f44933c = "hmsrootcas.bks";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f44934d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f44935e = "bks";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f44936f = "052root";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f44937g = "hmsincas.bks";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f44938h = "huawei cbg application integration ca";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f44939a;

    public j(Context context) {
        this.f44939a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public X509Certificate a(String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        ?? r6 = 0;
        X509Certificate x509Certificate = null;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance(f44935e);
                inputStreamOpen = this.f44939a.getAssets().open(str);
                try {
                    inputStreamOpen.reset();
                    keyStore.load(inputStreamOpen, "".toCharArray());
                    x509Certificate = (X509Certificate) keyStore.getCertificate(str2);
                    str = inputStreamOpen;
                } catch (IOException e7) {
                    e = e7;
                    g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                } catch (KeyStoreException e8) {
                    e = e8;
                    g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                } catch (NoSuchAlgorithmException e9) {
                    e = e9;
                    g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                } catch (CertificateException e10) {
                    e = e10;
                    g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                }
            } catch (Throwable th) {
                th = th;
                r6 = str;
                f.a((InputStream) r6);
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            inputStreamOpen = null;
            g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            f.a((InputStream) str);
            return x509Certificate;
        } catch (KeyStoreException e12) {
            e = e12;
            inputStreamOpen = null;
            g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            f.a((InputStream) str);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e13) {
            e = e13;
            inputStreamOpen = null;
            g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            f.a((InputStream) str);
            return x509Certificate;
        } catch (CertificateException e14) {
            e = e14;
            inputStreamOpen = null;
            g.b(f44932b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            f.a((InputStream) str);
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            f.a((InputStream) r6);
            throw th;
        }
        f.a((InputStream) str);
        return x509Certificate;
    }

    public X509Certificate b() {
        return a("hmsrootcas.bks", f44936f);
    }

    public X509Certificate a() {
        return a(f44937g, f44938h);
    }
}
