package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements m {
    public final l a(byte[] bArr) {
        return d(bArr, bArr.length);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.m
    public final l b(CharSequence charSequence, Charset charset) {
        return e().f(charSequence, charset).n();
    }

    @Override // com.google.android.libraries.navigation.internal.yo.m
    public n c(int i7) {
        ar.d(true, "expectedInputSize must be >= 0 but was %s", i7);
        return e();
    }

    public l d(byte[] bArr, int i7) {
        ar.j(0, i7, bArr.length);
        return c(i7).d(bArr, i7).n();
    }
}
