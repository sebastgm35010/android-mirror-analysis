package com.google.android.libraries.navigation.internal.aex;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements Serializable, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f18958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f18959b;

    public /* synthetic */ w(y yVar, y yVar2) {
        this.f18958a = yVar;
        this.f18959b = yVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final int a(byte b7, byte b8) {
        int iA = this.f18958a.a(b7, b8);
        return iA == 0 ? this.f18959b.a(b7, b8) : iA;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final /* synthetic */ int b(Byte b7, Byte b8) {
        return x.a(this, b7, b8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final /* synthetic */ y c() {
        return ad.a(this);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return b((Byte) obj, (Byte) obj2);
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
