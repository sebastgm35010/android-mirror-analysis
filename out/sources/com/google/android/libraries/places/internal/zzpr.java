package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public class zzpr {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    protected zzpr(String str, Class cls, boolean z6) {
        this(str, cls, z6, true);
    }

    public static zzpr zza(String str, Class cls) {
        return new zzpr(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        return getClass().getName() + "/" + this.zza + "[" + cls.getName() + "]";
    }

    public final boolean zzb() {
        return this.zzc;
    }

    private zzpr(String str, Class cls, boolean z6, boolean z7) {
        zzrr.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z6;
        System.identityHashCode(this);
        for (int i7 = 0; i7 < 5; i7++) {
        }
    }
}
