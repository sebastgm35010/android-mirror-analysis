package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public class zzoz extends zzpb {
    private final char[][] zza;
    private final int zzb;
    private final char zzc;

    protected zzoz(zzpa zzpaVar, char c7, char c8) {
        char[][] cArrZzb = zzpaVar.zzb();
        this.zza = cArrZzb;
        this.zzb = cArrZzb.length;
        this.zzc = (char) 65535;
    }

    @Override // com.google.android.libraries.places.internal.zzpb, com.google.android.libraries.places.internal.zzpd
    public final String zza(String str) {
        str.getClass();
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if ((cCharAt < this.zzb && this.zza[cCharAt] != null) || cCharAt > this.zzc) {
                return zzc(str, i7);
            }
        }
        return str;
    }

    @Override // com.google.android.libraries.places.internal.zzpb
    @CheckForNull
    protected final char[] zzb(char c7) {
        char[] cArr;
        if (c7 >= this.zzb || (cArr = this.zza[c7]) == null) {
            return null;
        }
        return cArr;
    }
}
