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
public final class CertificateUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44920a = "CertificateUtil";

    private CertificateUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.InputStream] */
    public static X509Certificate getHwCbgRootCA(Context context) throws Throwable {
        InputStream inputStreamOpen;
        ?? r6 = 0;
        X509Certificate x509Certificate = null;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance(j.f44935e);
                inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                try {
                    inputStreamOpen.reset();
                    keyStore.load(inputStreamOpen, "".toCharArray());
                    x509Certificate = (X509Certificate) keyStore.getCertificate(j.f44936f);
                    context = inputStreamOpen;
                } catch (IOException e7) {
                    e = e7;
                    g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                } catch (KeyStoreException e8) {
                    e = e8;
                    g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                } catch (NoSuchAlgorithmException e9) {
                    e = e9;
                    g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                } catch (CertificateException e10) {
                    e = e10;
                    g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                }
            } catch (Throwable th) {
                r6 = context;
                th = th;
                f.a((InputStream) r6);
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            inputStreamOpen = null;
            g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            f.a((InputStream) context);
            return x509Certificate;
        } catch (KeyStoreException e12) {
            e = e12;
            inputStreamOpen = null;
            g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            f.a((InputStream) context);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e13) {
            e = e13;
            inputStreamOpen = null;
            g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            f.a((InputStream) context);
            return x509Certificate;
        } catch (CertificateException e14) {
            e = e14;
            inputStreamOpen = null;
            g.b(f44920a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            f.a((InputStream) context);
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            f.a((InputStream) r6);
            throw th;
        }
        f.a((InputStream) context);
        return x509Certificate;
    }
}
