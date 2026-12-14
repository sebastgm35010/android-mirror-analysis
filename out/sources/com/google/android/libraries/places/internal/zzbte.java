package com.google.android.libraries.places.internal;

import com.mapbox.api.geocoding.v6.models.V6Worldview;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbte implements HostnameVerifier {
    public static final zzbte zza = new zzbte();
    private static final Pattern zzb = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private zzbte() {
    }

    private static List zza(X509Certificate x509Certificate, int i7) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i7 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    private static final boolean zzb(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(FileUtils.FILE_EXTENSION_SEPARATOR) && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(FileUtils.FILE_EXTENSION_SEPARATOR) && !str2.endsWith("..")) {
            if (!str.endsWith(FileUtils.FILE_EXTENSION_SEPARATOR)) {
                str = str.concat(FileUtils.FILE_EXTENSION_SEPARATOR);
            }
            if (!str2.endsWith(FileUtils.FILE_EXTENSION_SEPARATOR)) {
                str2 = str2.concat(FileUtils.FILE_EXTENSION_SEPARATOR);
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length + (-1)) == -1;
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        String strZza;
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            if (zzb.matcher(str).matches()) {
                List listZza = zza(x509Certificate, 7);
                int size = listZza.size();
                for (int i7 = 0; i7 < size; i7++) {
                    if (!str.equalsIgnoreCase((String) listZza.get(i7))) {
                    }
                }
                return false;
            }
            String lowerCase = str.toLowerCase(Locale.US);
            List listZza2 = zza(x509Certificate, 2);
            int size2 = listZza2.size();
            int i8 = 0;
            boolean z6 = false;
            while (i8 < size2) {
                if (!zzb(lowerCase, (String) listZza2.get(i8))) {
                    i8++;
                    z6 = true;
                }
            }
            if (z6 || (strZza = new zzbta(x509Certificate.getSubjectX500Principal()).zza(V6Worldview.CHINA)) == null) {
                return false;
            }
            return zzb(lowerCase, strZza);
            return true;
        } catch (SSLException unused) {
            return false;
        }
    }
}
