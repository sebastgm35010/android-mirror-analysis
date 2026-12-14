package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class jl extends nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ya.aa f40084a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl(Iterator it, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        super(it);
        this.f40084a = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.nc
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return new eh(obj, this.f40084a.a(obj));
    }
}
