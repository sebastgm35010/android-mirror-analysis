package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class dw extends dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dz f39826a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(dz dzVar) {
        super(dzVar);
        this.f39826a = dzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dy
    public final Object a(int i7) {
        return this.f39826a.f39834b[i7];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f39826a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        dz dzVar = this.f39826a;
        int iB = ed.b(obj);
        int iF = dzVar.f(obj, iB);
        if (iF == -1) {
            return false;
        }
        this.f39826a.j(iF, iB);
        return true;
    }
}
