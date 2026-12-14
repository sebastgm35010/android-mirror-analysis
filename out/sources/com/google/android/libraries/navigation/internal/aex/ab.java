package com.google.android.libraries.navigation.internal.aex;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements Serializable, y {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y f18888a;

    protected ab(y yVar) {
        this.f18888a = yVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final int a(byte b7, byte b8) {
        return this.f18888a.a(b8, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final /* synthetic */ int b(Byte b7, Byte b8) {
        return x.a(this, b7, b8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final y c() {
        return this.f18888a;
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
    public final /* synthetic */ Comparator reversed() {
        return this.f18888a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return x.d(this, comparator);
    }
}
