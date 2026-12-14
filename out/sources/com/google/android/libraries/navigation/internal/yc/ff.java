package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ff extends er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ er f39889a;

    public ff(er erVar) {
        this.f39889a = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return ((Map.Entry) this.f39889a.get(i7)).getValue();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f39889a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.er, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
