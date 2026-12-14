package com.google.android.libraries.navigation.internal.aex;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class z implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f18960a;

    public z(Comparator comparator) {
        this.f18960a = comparator;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final int a(byte b7, byte b8) {
        return this.f18960a.compare(Byte.valueOf(b7), Byte.valueOf(b8));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compare(Byte b7, Byte b8) {
        return this.f18960a.compare(b7, b8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final /* synthetic */ y c() {
        return ad.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final /* synthetic */ y d(y yVar) {
        return new w(this, yVar);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ Comparator reversed() {
        return c();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return x.d(this, comparator);
    }
}
