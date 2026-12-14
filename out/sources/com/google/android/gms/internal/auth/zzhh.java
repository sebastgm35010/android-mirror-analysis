package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhh {
    final Unsafe zza;

    zzhh(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract double zza(Object obj, long j7);

    public abstract float zzb(Object obj, long j7);

    public abstract void zzc(Object obj, long j7, boolean z6);

    public abstract void zzd(Object obj, long j7, double d7);

    public abstract void zze(Object obj, long j7, float f7);

    public abstract boolean zzf(Object obj, long j7);

    public final int zzg(Class cls) {
        return this.zza.arrayBaseOffset(cls);
    }

    public final int zzh(Class cls) {
        return this.zza.arrayIndexScale(cls);
    }

    public final int zzi(Object obj, long j7) {
        return this.zza.getInt(obj, j7);
    }

    public final long zzj(Object obj, long j7) {
        return this.zza.getLong(obj, j7);
    }

    public final long zzk(Field field) {
        return this.zza.objectFieldOffset(field);
    }

    public final Object zzl(Object obj, long j7) {
        return this.zza.getObject(obj, j7);
    }

    public final void zzm(Object obj, long j7, int i7) {
        this.zza.putInt(obj, j7, i7);
    }

    public final void zzn(Object obj, long j7, long j8) {
        this.zza.putLong(obj, j7, j8);
    }

    public final void zzo(Object obj, long j7, Object obj2) {
        this.zza.putObject(obj, j7, obj2);
    }
}
