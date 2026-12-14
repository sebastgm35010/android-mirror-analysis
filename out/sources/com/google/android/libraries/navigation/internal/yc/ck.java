package com.google.android.libraries.navigation.internal.yc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ck extends ap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cm f39800b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(cm cmVar) {
        super(cmVar);
        this.f39800b = cmVar;
    }

    private final List b() {
        ArrayList arrayListF = ht.f(size());
        gx.f(arrayListF, iterator());
        return arrayListF;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ap, com.google.android.libraries.navigation.internal.yc.kt
    public final /* synthetic */ kq a() {
        return this.f39800b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return b().toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return b().toArray(objArr);
    }
}
