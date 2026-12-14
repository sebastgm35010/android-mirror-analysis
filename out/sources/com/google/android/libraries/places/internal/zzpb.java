package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzpb extends zzpd {
    protected zzpb() {
    }

    private static char[] zzd(char[] cArr, int i7, int i8) {
        if (i8 < 0) {
            throw new AssertionError("Cannot increase internal buffer any further");
        }
        char[] cArr2 = new char[i8];
        if (i7 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i7);
        }
        return cArr2;
    }

    @Override // com.google.android.libraries.places.internal.zzpd
    public String zza(String str) {
        throw null;
    }

    @CheckForNull
    protected abstract char[] zzb(char c7);

    protected final String zzc(String str, int i7) {
        int length;
        char[] cArrZza = zzpk.zza();
        int length2 = cArrZza.length;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            length = str.length();
            if (i7 >= length) {
                break;
            }
            int i10 = i7 + 1;
            char[] cArrZzb = zzb(str.charAt(i7));
            if (cArrZzb != null) {
                int i11 = i7 - i8;
                int i12 = i9 + i11;
                int length3 = cArrZzb.length;
                int i13 = i12 + length3;
                if (length2 < i13) {
                    int i14 = length - i7;
                    length2 = i13 + i14 + i14;
                    cArrZza = zzd(cArrZza, i9, length2);
                }
                if (i11 > 0) {
                    str.getChars(i8, i7, cArrZza, i9);
                    i9 = i12;
                }
                if (length3 > 0) {
                    System.arraycopy(cArrZzb, 0, cArrZza, i9, length3);
                    i9 += length3;
                }
                i8 = i10;
            }
            i7 = i10;
        }
        int i15 = length - i8;
        if (i15 > 0) {
            int i16 = i15 + i9;
            if (length2 < i16) {
                cArrZza = zzd(cArrZza, i9, i16);
            }
            str.getChars(i8, length, cArrZza, i9);
            i9 = i16;
        }
        return new String(cArrZza, 0, i9);
    }
}
