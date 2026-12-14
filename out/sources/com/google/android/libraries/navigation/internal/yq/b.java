package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final char[] f40593a;

    public b(a aVar) {
        super(aVar, null);
        this.f40593a = new char[512];
        ar.a(aVar.f40584a.length == 16);
        for (int i7 = 0; i7 < 256; i7++) {
            this.f40593a[i7] = aVar.a(i7 >>> 4);
            this.f40593a[i7 | 256] = aVar.a(i7 & 15);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yq.f, com.google.android.libraries.navigation.internal.yq.g
    public final int a(byte[] bArr, CharSequence charSequence) throws d {
        if (charSequence.length() % 2 == 1) {
            throw new d("Invalid input length " + charSequence.length());
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < charSequence.length()) {
            bArr[i8] = (byte) ((this.f40599b.b(charSequence.charAt(i7)) << 4) | this.f40599b.b(charSequence.charAt(i7 + 1)));
            i7 += 2;
            i8++;
        }
        return i8;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.f, com.google.android.libraries.navigation.internal.yq.g
    public final void b(Appendable appendable, byte[] bArr, int i7) throws IOException {
        ar.j(0, i7, bArr.length);
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = bArr[i8] & 255;
            appendable.append(this.f40593a[i9]);
            appendable.append(this.f40593a[i9 | 256]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yq.f
    public final g c(a aVar) {
        return new b(aVar);
    }
}
