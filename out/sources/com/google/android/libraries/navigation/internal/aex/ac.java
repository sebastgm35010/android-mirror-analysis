package com.google.android.libraries.navigation.internal.aex;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements Serializable, y {
    private static final long serialVersionUID = 1;

    protected ac() {
    }

    private Object readResolve() {
        return ad.f18890b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final int a(byte b7, byte b8) {
        return -Byte.compare(b7, b8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final /* synthetic */ int b(Byte b7, Byte b8) {
        return x.a(this, b7, b8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.y
    public final y c() {
        return ad.f18889a;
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
        return ad.f18889a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return x.d(this, comparator);
    }
}
