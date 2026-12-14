package com.google.android.libraries.places.internal;

import android.content.Context;
import android.os.Build;
import android.os.DropBoxManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkd {

    @Nullable
    @GuardedBy("CrashReporter.class")
    private static DropBoxManager zza;

    @GuardedBy("CrashReporter.class")
    private static final LinkedHashMap zzb = new zzkc(16, 0.75f, true);

    @Nullable
    @GuardedBy("CrashReporter.class")
    private static String zzc;

    public static synchronized void zza(Context context, boolean z6) {
        if (zza == null) {
            zza = (DropBoxManager) context.getApplicationContext().getSystemService("dropbox");
            zzc = "com.google.android.libraries.places";
        }
    }

    public static synchronized void zzb(Throwable th) {
        long j7;
        try {
            long id = Thread.currentThread().getId();
            int iHashCode = th.hashCode();
            Integer num = (Integer) zzb.get(Long.valueOf(id));
            if (num == null || num.intValue() != iHashCode) {
                DropBoxManager dropBoxManager = zza;
                if (dropBoxManager != null && dropBoxManager.isTagEnabled("system_app_crash")) {
                    DropBoxManager dropBoxManager2 = zza;
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr = new Object[3];
                    objArr[0] = zzc;
                    List listZzf = zzmy.zzb(zzma.zzb('.')).zzf("3.5.0");
                    if (listZzf.size() != 3) {
                        j7 = -1;
                    } else {
                        long j8 = 0;
                        for (int i7 = 0; i7 < listZzf.size(); i7++) {
                            try {
                                j8 = (j8 * 100) + ((long) Integer.parseInt((String) listZzf.get(i7)));
                            } catch (NumberFormatException unused) {
                                j7 = -1;
                            }
                        }
                        j7 = j8;
                    }
                    objArr[1] = Long.valueOf(j7);
                    objArr[2] = "3.5.0";
                    sb.append(String.format("Package: %s v%d (%s)\n", objArr));
                    sb.append(String.format("Build: %s\n", Build.FINGERPRINT));
                    sb.append("\n");
                    sb.append(Log.getStackTraceString(th));
                    dropBoxManager2.addText("system_app_crash", sb.toString());
                    zzb.put(Long.valueOf(id), Integer.valueOf(iHashCode));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
