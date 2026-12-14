package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzlw extends zzlv {
    private final char zza;

    zzlw(char c7) {
        this.zza = c7;
    }

    public final String toString() {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        int i7 = this.zza;
        for (int i8 = 0; i8 < 4; i8++) {
            cArr[5 - i8] = "0123456789ABCDEF".charAt(i7 & 15);
            i7 >>= 4;
        }
        return "CharMatcher.is('" + String.copyValueOf(cArr) + "')";
    }

    @Override // com.google.android.libraries.places.internal.zzma
    public final boolean zza(char c7) {
        return c7 == this.zza;
    }
}
