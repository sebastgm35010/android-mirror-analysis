package com.google.android.gms.internal.location;

import androidx.annotation.GuardedBy;
import com.umeng.analytics.pro.bc;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdj {
    private static final SimpleDateFormat zza;
    private static final SimpleDateFormat zzb;

    @GuardedBy("sharedStringBuilder")
    private static final StringBuilder zzc;

    static {
        Locale locale = Locale.ROOT;
        zza = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        zzb = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        zzc = new StringBuilder(33);
    }

    public static String zza(long j7) {
        String string;
        StringBuilder sb = zzc;
        synchronized (sb) {
            sb.setLength(0);
            zzb(j7, sb);
            string = sb.toString();
        }
        return string;
    }

    public static void zzb(long j7, StringBuilder sb) {
        if (j7 == 0) {
            sb.append("0s");
            return;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z6 = false;
        if (j7 < 0) {
            sb.append("-");
            if (j7 != Long.MIN_VALUE) {
                j7 = -j7;
            } else {
                j7 = Long.MAX_VALUE;
                z6 = true;
            }
        }
        if (j7 >= 86400000) {
            sb.append(j7 / 86400000);
            sb.append("d");
            j7 %= 86400000;
        }
        if (true == z6) {
            j7 = 25975808;
        }
        if (j7 >= 3600000) {
            sb.append(j7 / 3600000);
            sb.append(bc.aM);
            j7 %= 3600000;
        }
        if (j7 >= 60000) {
            sb.append(j7 / 60000);
            sb.append("m");
            j7 %= 60000;
        }
        if (j7 >= 1000) {
            sb.append(j7 / 1000);
            sb.append(bc.aH);
            j7 %= 1000;
        }
        if (j7 > 0) {
            sb.append(j7);
            sb.append("ms");
        }
    }
}
