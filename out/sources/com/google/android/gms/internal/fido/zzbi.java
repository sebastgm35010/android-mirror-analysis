package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbi extends zzbk {
    final char[] zza;

    zzbi(String str, String str2) {
        zzbh zzbhVar = new zzbh("base16()", "0123456789ABCDEF".toCharArray());
        super(zzbhVar, null);
        this.zza = new char[512];
        zzas.zzc(zzbhVar.zzf.length == 16);
        for (int i7 = 0; i7 < 256; i7++) {
            this.zza[i7] = zzbhVar.zza(i7 >>> 4);
            this.zza[i7 | 256] = zzbhVar.zza(i7 & 15);
        }
    }

    @Override // com.google.android.gms.internal.fido.zzbk, com.google.android.gms.internal.fido.zzbl
    final void zza(Appendable appendable, byte[] bArr, int i7, int i8) throws IOException {
        zzas.zze(0, i8, bArr.length);
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = bArr[i9] & 255;
            appendable.append(this.zza[i10]);
            appendable.append(this.zza[i10 | 256]);
        }
    }
}
