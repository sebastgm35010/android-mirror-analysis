package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class c extends f {
    private c(a aVar, Character ch) {
        super(aVar, ch);
        ar.a(aVar.f40584a.length == 64);
    }

    @Override // com.google.android.libraries.navigation.internal.yq.f, com.google.android.libraries.navigation.internal.yq.g
    public final int a(byte[] bArr, CharSequence charSequence) throws d {
        CharSequence charSequenceG = g(charSequence);
        if (!this.f40599b.c(charSequenceG.length())) {
            throw new d("Invalid input length " + charSequenceG.length());
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < charSequenceG.length()) {
            int i9 = i8 + 1;
            int iB = (this.f40599b.b(charSequenceG.charAt(i7)) << 18) | (this.f40599b.b(charSequenceG.charAt(i7 + 1)) << 12);
            bArr[i8] = (byte) (iB >>> 16);
            int i10 = i7 + 2;
            if (i10 < charSequenceG.length()) {
                int i11 = i7 + 3;
                int iB2 = iB | (this.f40599b.b(charSequenceG.charAt(i10)) << 6);
                int i12 = i8 + 2;
                bArr[i9] = (byte) ((iB2 >>> 8) & 255);
                if (i11 < charSequenceG.length()) {
                    i7 += 4;
                    i8 += 3;
                    bArr[i12] = (byte) ((iB2 | this.f40599b.b(charSequenceG.charAt(i11))) & 255);
                } else {
                    i8 = i12;
                    i7 = i11;
                }
            } else {
                i7 = i10;
                i8 = i9;
            }
        }
        return i8;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.f, com.google.android.libraries.navigation.internal.yq.g
    public final void b(Appendable appendable, byte[] bArr, int i7) throws IOException {
        int i8 = 0;
        ar.j(0, i7, bArr.length);
        for (int i9 = i7; i9 >= 3; i9 -= 3) {
            int i10 = bArr[i8] & 255;
            int i11 = ((bArr[i8 + 1] & 255) << 8) | (i10 << 16) | (bArr[i8 + 2] & 255);
            appendable.append(this.f40599b.a(i11 >>> 18));
            appendable.append(this.f40599b.a((i11 >>> 12) & 63));
            appendable.append(this.f40599b.a((i11 >>> 6) & 63));
            appendable.append(this.f40599b.a(i11 & 63));
            i8 += 3;
        }
        if (i8 < i7) {
            h(appendable, bArr, i8, i7 - i8);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yq.f
    public final g c(a aVar) {
        return new c(aVar, null);
    }

    public c(String str, String str2, Character ch) {
        this(new a(str, str2.toCharArray()), ch);
    }
}
