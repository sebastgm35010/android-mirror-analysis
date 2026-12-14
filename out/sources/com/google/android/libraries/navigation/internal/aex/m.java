package com.google.android.libraries.navigation.internal.aex;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class m extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f18950a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, int i7) {
        super(i7);
        this.f18950a = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al, com.google.android.libraries.navigation.internal.aex.b, com.google.android.libraries.navigation.internal.aex.ak
    /* JADX INFO: renamed from: b */
    public final void forEachRemaining(ah ahVar) {
        o oVar = this.f18950a;
        int i7 = oVar.f18940c - oVar.f18939b;
        while (true) {
            int i8 = this.f18895b;
            if (i8 >= i7) {
                return;
            }
            o oVar2 = this.f18950a;
            byte[] bArr = oVar2.f18952d.f18953a;
            this.f18895b = i8 + 1;
            this.f18896c = i8;
            ahVar.c(bArr[oVar2.f18939b + i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al, com.google.android.libraries.navigation.internal.aex.ak
    public final byte c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        o oVar = this.f18950a;
        byte[] bArr = oVar.f18952d.f18953a;
        int i7 = this.f18895b;
        this.f18895b = i7 + 1;
        this.f18896c = i7;
        return bArr[oVar.f18939b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.am, com.google.android.libraries.navigation.internal.aex.s
    public final byte d() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        o oVar = this.f18950a;
        byte[] bArr = oVar.f18952d.f18953a;
        int i7 = this.f18895b - 1;
        this.f18895b = i7;
        this.f18896c = i7;
        return bArr[oVar.f18939b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al, com.google.android.libraries.navigation.internal.aex.b, java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((ah) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al
    protected final byte j(int i7) {
        o oVar = this.f18950a;
        return oVar.f18952d.f18953a[oVar.f18939b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al
    protected final int k() {
        o oVar = this.f18950a;
        return oVar.f18940c - oVar.f18939b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.am
    protected final void l(int i7, byte b7) {
        this.f18950a.p(i7, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al
    protected final void m(int i7) {
        this.f18950a.m(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.am
    protected final void n(int i7, byte b7) {
        this.f18950a.n(i7, b7);
    }
}
