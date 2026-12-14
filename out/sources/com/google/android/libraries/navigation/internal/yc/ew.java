package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class ew extends fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ex f39875a;

    public ew(ex exVar) {
        this.f39875a = exVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return this.f39875a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fb
    public final ez h() {
        return this.f39875a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fb, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
