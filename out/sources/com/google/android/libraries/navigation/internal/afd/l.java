package com.google.android.libraries.navigation.internal.afd;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class l extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f20150a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, int i7) {
        super(i7);
        this.f20150a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak, com.google.android.libraries.navigation.internal.afd.b, com.google.android.libraries.navigation.internal.afd.aj
    /* JADX INFO: renamed from: b */
    public final void forEachRemaining(ag agVar) {
        n nVar = this.f20150a;
        int i7 = nVar.f20141c - nVar.f20140b;
        while (true) {
            int i8 = this.f20115b;
            if (i8 >= i7) {
                return;
            }
            n nVar2 = this.f20150a;
            short[] sArr = nVar2.f20152d.f20153a;
            this.f20115b = i8 + 1;
            this.f20116c = i8;
            agVar.d(sArr[nVar2.f20140b + i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak, com.google.android.libraries.navigation.internal.afd.aj
    public final short d() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        n nVar = this.f20150a;
        short[] sArr = nVar.f20152d.f20153a;
        int i7 = this.f20115b;
        this.f20115b = i7 + 1;
        this.f20116c = i7;
        return sArr[nVar.f20140b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.al, com.google.android.libraries.navigation.internal.afd.r
    public final short e() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        n nVar = this.f20150a;
        short[] sArr = nVar.f20152d.f20153a;
        int i7 = this.f20115b - 1;
        this.f20115b = i7;
        this.f20116c = i7;
        return sArr[nVar.f20140b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak, com.google.android.libraries.navigation.internal.afd.b, java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((ag) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak
    protected final int j() {
        n nVar = this.f20150a;
        return nVar.f20141c - nVar.f20140b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak
    protected final short k(int i7) {
        n nVar = this.f20150a;
        return nVar.f20152d.f20153a[nVar.f20140b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.al
    protected final void l(int i7, short s6) {
        this.f20150a.o(i7, s6);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak
    protected final void m(int i7) {
        this.f20150a.m(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.al
    protected final void n(int i7, short s6) {
        this.f20150a.n(i7, s6);
    }
}
