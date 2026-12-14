package com.huawei.hianalytics.mn.no.rs;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.j;
import java.io.Closeable;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public class pq implements X509TrustManager {
    protected List<X509TrustManager> mn = new ArrayList();

    public pq(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context is null,can not read CA");
        }
        InputStream inputStreamOpen = null;
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            KeyStore keyStore = KeyStore.getInstance(j.f44935e);
            inputStreamOpen = context.getAssets().open("updatesdkcas.bks");
            inputStreamOpen.reset();
            keyStore.load(inputStreamOpen, "".toCharArray());
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    this.mn.add((X509TrustManager) trustManager);
                }
            }
            if (this.mn.isEmpty()) {
                throw new CertificateException("X509TrustManager is empty");
            }
            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStreamOpen);
        } catch (Throwable th) {
            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStreamOpen);
            throw th;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        if (this.mn.isEmpty()) {
            throw new CertificateException("checkClientTrusted CertificateException");
        }
        this.mn.get(0).checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        if (this.mn.isEmpty()) {
            throw new CertificateException("checkServerTrusted CertificateException");
        }
        this.mn.get(0).checkServerTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.mn.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e7) {
            com.huawei.hianalytics.mn.no.qr.mn.pq("SecureX509TrustManager", "getAcceptedIssuers exception : " + e7.getMessage());
            return new X509Certificate[0];
        }
    }
}
