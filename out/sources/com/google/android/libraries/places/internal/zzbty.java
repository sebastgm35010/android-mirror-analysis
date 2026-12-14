package com.google.android.libraries.places.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzbty {
    private static final String[] zza = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static final String[] zzb = new String[64];
    private static final String[] zzc = new String[256];

    static {
        for (int i7 = 0; i7 < 256; i7++) {
            zzc[i7] = String.format("%8s", Integer.toBinaryString(i7)).replace(' ', '0');
        }
        String[] strArr = zzb;
        strArr[0] = "";
        strArr[1] = "END_STREAM";
        int[] iArr = {1};
        strArr[8] = "PADDED";
        for (int i8 = 0; i8 <= 0; i8++) {
            int i9 = iArr[i8];
            String[] strArr2 = zzb;
            strArr2[i9 | 8] = String.valueOf(strArr2[i9]).concat("|PADDED");
        }
        String[] strArr3 = zzb;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            for (int i12 = 0; i12 <= 0; i12++) {
                int i13 = iArr[i12];
                int i14 = i13 | i11;
                String[] strArr4 = zzb;
                strArr4[i14] = strArr4[i13] + "|" + strArr4[i11];
                strArr4[i14 | 8] = strArr4[i13] + "|" + strArr4[i11] + "|PADDED";
            }
        }
        for (int i15 = 0; i15 < 64; i15++) {
            String[] strArr5 = zzb;
            if (strArr5[i15] == null) {
                strArr5[i15] = zzc[i15];
            }
        }
    }

    zzbty() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    static String zza(boolean z6, int i7, int i8, byte b7, byte b8) {
        String strReplace;
        String str = b7 < 10 ? zza[b7] : String.format("0x%02x", Byte.valueOf(b7));
        if (b8 == 0) {
            strReplace = "";
        } else if (b7 == 2 || b7 == 3) {
            strReplace = zzc[b8];
        } else if (b7 == 4 || b7 == 6) {
            strReplace = b8 == 1 ? "ACK" : zzc[b8];
        } else if (b7 == 7 || b7 == 8) {
            strReplace = zzc[b8];
        } else {
            String str2 = b8 < 64 ? zzb[b8] : zzc[b8];
            if (b7 == 5) {
                if ((b8 & 4) != 0) {
                    strReplace = str2.replace("HEADERS", "PUSH_PROMISE");
                } else {
                    strReplace = str2;
                }
            } else if (b7 != 0 || (b8 & 32) == 0) {
                strReplace = str2;
            } else {
                strReplace = str2.replace("PRIORITY", "COMPRESSED");
            }
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[5];
        objArr[0] = true != z6 ? ">>" : "<<";
        objArr[1] = Integer.valueOf(i7);
        objArr[2] = Integer.valueOf(i8);
        objArr[3] = str;
        objArr[4] = strReplace;
        return String.format(locale, "%s 0x%08x %5d %-13s %s", objArr);
    }
}
