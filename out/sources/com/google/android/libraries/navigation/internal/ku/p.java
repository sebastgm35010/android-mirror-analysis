package com.google.android.libraries.navigation.internal.ku;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class p extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f27879a;

    public p(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f27879a = bArr;
    }

    @Override // com.google.android.libraries.navigation.internal.ku.o
    public final byte[] e() {
        return this.f27879a;
    }
}
