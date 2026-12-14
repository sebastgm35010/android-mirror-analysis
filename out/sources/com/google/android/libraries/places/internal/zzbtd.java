package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbtd {
    private final String[] zza;

    /* synthetic */ zzbtd(zzbtb zzbtbVar, zzbtc zzbtcVar) {
        this.zza = (String[]) zzbtbVar.zza.toArray(new String[zzbtbVar.zza.size()]);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iZza = zza();
        for (int i7 = 0; i7 < iZza; i7++) {
            sb.append(zzb(i7));
            sb.append(": ");
            sb.append(zzc(i7));
            sb.append("\n");
        }
        return sb.toString();
    }

    public final int zza() {
        return this.zza.length >> 1;
    }

    public final String zzb(int i7) {
        int i8 = i7 + i7;
        if (i8 < 0) {
            return null;
        }
        String[] strArr = this.zza;
        if (i8 >= strArr.length) {
            return null;
        }
        return strArr[i8];
    }

    public final String zzc(int i7) {
        int i8 = i7 + i7 + 1;
        if (i8 < 0) {
            return null;
        }
        String[] strArr = this.zza;
        if (i8 >= strArr.length) {
            return null;
        }
        return strArr[i8];
    }
}
