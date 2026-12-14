package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class dv extends dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dz f39825a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(dz dzVar) {
        super(dzVar);
        this.f39825a = dzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dy
    public final Object a(int i7) {
        return this.f39825a.f39833a[i7];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f39825a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        dz dzVar = this.f39825a;
        int iB = ed.b(obj);
        int iC = dzVar.c(obj, iB);
        if (iC == -1) {
            return false;
        }
        this.f39825a.i(iC, iB);
        return true;
    }
}
