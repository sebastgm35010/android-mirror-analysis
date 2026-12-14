package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzavb {
    private static final zzava zza;
    private static final zzava zzb;

    static {
        zzava zzavaVar;
        try {
            zzavaVar = (zzava) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzavaVar = null;
        }
        zza = zzavaVar;
        zzb = new zzava();
    }

    static zzava zza() {
        return zza;
    }

    static zzava zzb() {
        return zzb;
    }
}
