package com.google.android.libraries.navigation.internal.c;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.b.ag;
import com.google.common.net.HttpHeaders;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static long a(String str) {
        try {
            return c("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException unused) {
            if ("0".equals(str) || "-1".equals(str)) {
                ag.a("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            ag.b("Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    @Nullable
    public static com.google.android.libraries.navigation.internal.b.b b(com.google.android.libraries.navigation.internal.b.o oVar) {
        boolean z6;
        long j7;
        long j8;
        long j9;
        long j10;
        Map map = oVar.f20413c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map == null) {
            return null;
        }
        String str = (String) map.get(HttpHeaders.DATE);
        long jA = str != null ? a(str) : 0L;
        String str2 = (String) map.get(HttpHeaders.CACHE_CONTROL);
        int i7 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z6 = false;
            j7 = 0;
            j8 = 0;
            while (i7 < strArrSplit.length) {
                String strTrim = strArrSplit[i7].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j8 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j7 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z6 = true;
                }
                i7++;
            }
            i7 = 1;
        } else {
            z6 = false;
            j7 = 0;
            j8 = 0;
        }
        String str3 = (String) map.get(HttpHeaders.EXPIRES);
        long jA2 = str3 != null ? a(str3) : 0L;
        String str4 = (String) map.get(HttpHeaders.LAST_MODIFIED);
        long jA3 = str4 != null ? a(str4) : 0L;
        String str5 = (String) map.get(HttpHeaders.ETAG);
        if (i7 != 0) {
            j10 = jCurrentTimeMillis + (j8 * 1000);
            j9 = z6 ? j10 : (j7 * 1000) + j10;
        } else {
            j9 = 0;
            if (jA <= 0 || jA2 < jA) {
                j10 = 0;
            } else {
                j10 = jCurrentTimeMillis + (jA2 - jA);
                j9 = j10;
            }
        }
        com.google.android.libraries.navigation.internal.b.b bVar = new com.google.android.libraries.navigation.internal.b.b();
        bVar.f20378a = oVar.f20412b;
        bVar.f20379b = str5;
        bVar.f20383f = j10;
        bVar.f20382e = j9;
        bVar.f20380c = jA;
        bVar.f20381d = jA3;
        bVar.f20384g = map;
        bVar.f20385h = oVar.f20414d;
        return bVar;
    }

    public static SimpleDateFormat c(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
