package com.google.android.libraries.navigation.internal.aex;

import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class l implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f18946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ p f18949d;

    private l(p pVar, int i7, int i8, boolean z6) {
        this.f18949d = pVar;
        this.f18947b = i7;
        this.f18948c = i8;
        this.f18946a = z6;
    }

    private final int b() {
        return this.f18946a ? this.f18948c : this.f18949d.f18954b;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aK */
    public final bd trySplit() {
        int iB = b();
        int i7 = this.f18947b;
        int i8 = (iB - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f18948c = iB;
        int i9 = i8 + i7;
        this.f18947b = i9;
        this.f18946a = true;
        return new l(this.f18949d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bd
    public final /* synthetic */ y d() {
        return bc.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return b() - this.f18947b;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        bc.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return bc.c(this, consumer);
    }

    public l(p pVar) {
        this(pVar, 0, pVar.f18954b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        ah ahVar = (ah) obj;
        int iB = b();
        while (true) {
            int i7 = this.f18947b;
            if (i7 >= iB) {
                return;
            }
            ahVar.c(this.f18949d.f18953a[i7]);
            this.f18947b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ah ahVar = (ah) obj;
        int i7 = this.f18947b;
        if (i7 >= b()) {
            return false;
        }
        byte[] bArr = this.f18949d.f18953a;
        this.f18947b = i7 + 1;
        ahVar.c(bArr[i7]);
        return true;
    }
}
