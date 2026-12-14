package com.google.android.libraries.places.internal;

import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzse extends zzsh {
    final char[] zza;

    private zzse(zzsd zzsdVar) {
        super(zzsdVar, null);
        this.zza = new char[512];
        zzmt.zze(zzsdVar.zzf.length == 16);
        for (int i7 = 0; i7 < 256; i7++) {
            this.zza[i7] = zzsdVar.zza(i7 >>> 4);
            this.zza[i7 | 256] = zzsdVar.zza(i7 & 15);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzsh, com.google.android.libraries.places.internal.zzsi
    final int zza(byte[] bArr, CharSequence charSequence) throws zzsg {
        if (charSequence.length() % 2 == 1) {
            throw new zzsg("Invalid input length " + charSequence.length());
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < charSequence.length()) {
            bArr[i8] = (byte) ((this.zzb.zzb(charSequence.charAt(i7)) << 4) | this.zzb.zzb(charSequence.charAt(i7 + 1)));
            i7 += 2;
            i8++;
        }
        return i8;
    }

    @Override // com.google.android.libraries.places.internal.zzsh
    final zzsi zzb(zzsd zzsdVar, @CheckForNull Character ch) {
        return new zzse(zzsdVar);
    }

    @Override // com.google.android.libraries.places.internal.zzsh, com.google.android.libraries.places.internal.zzsi
    final void zzc(Appendable appendable, byte[] bArr, int i7, int i8) throws IOException {
        zzmt.zzn(0, i8, bArr.length);
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = bArr[i9] & 255;
            appendable.append(this.zza[i10]);
            appendable.append(this.zza[i10 | 256]);
        }
    }

    zzse(String str, String str2) {
        this(new zzsd("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
