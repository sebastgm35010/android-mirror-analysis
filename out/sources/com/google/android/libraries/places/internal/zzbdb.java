package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public final class zzbdb {
    private static final Logger zza = Logger.getLogger(zzbdb.class.getName());
    private static zzbdb zzb;
    private final zzbcq zzc = new zzbcy(this, null);

    @GuardedBy("this")
    private String zzd = "unknown";

    @GuardedBy("this")
    private final LinkedHashSet zze = new LinkedHashSet();

    @GuardedBy("this")
    private zzoa zzf = zzoa.zzd();

    public static synchronized zzbdb zzb() {
        if (zzb == null) {
            ArrayList arrayList = new ArrayList();
            try {
                int i7 = zzbii.f42839a;
                arrayList.add(zzbii.class);
            } catch (ClassNotFoundException e7) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e7);
            }
            List<zzbcw> listZza = zzbdi.zza(zzbcw.class, Collections.unmodifiableList(arrayList), zzbcw.class.getClassLoader(), new zzbda(null));
            if (listZza.isEmpty()) {
                zza.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
            }
            zzb = new zzbdb();
            for (zzbcw zzbcwVar : listZza) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzbcwVar)));
                zzb.zze(zzbcwVar);
            }
            zzb.zzf();
        }
        return zzb;
    }

    private final synchronized void zze(zzbcw zzbcwVar) {
        zzbcwVar.zze();
        this.zze.add(zzbcwVar);
    }

    private final synchronized void zzf() {
        try {
            HashMap map = new HashMap();
            String strZzb = "unknown";
            byte b7 = -2147483648;
            for (zzbcw zzbcwVar : this.zze) {
                String strZzb2 = zzbcwVar.zzb();
                if (((zzbcw) map.get(strZzb2)) != null) {
                    zzbcwVar.zzc();
                } else {
                    map.put(strZzb2, zzbcwVar);
                }
                zzbcwVar.zzc();
                if (b7 < 5) {
                    zzbcwVar.zzc();
                    strZzb = zzbcwVar.zzb();
                }
                b7 = 5;
            }
            this.zzf = zzoa.zzc(map.entrySet());
            this.zzd = strZzb;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final zzbcw zza(String str) {
        if (str == null) {
            return null;
        }
        return (zzbcw) zzd().get(str.toLowerCase(Locale.US));
    }

    public final synchronized String zzc() {
        return this.zzd;
    }

    final synchronized Map zzd() {
        return this.zzf;
    }
}
