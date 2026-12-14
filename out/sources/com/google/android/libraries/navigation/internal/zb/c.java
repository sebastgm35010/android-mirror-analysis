package com.google.android.libraries.navigation.internal.zb;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TypeVariable f42238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f42239b;

    public c(TypeVariable typeVariable, d dVar) {
        this.f42238a = typeVariable;
        this.f42239b = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.zb.d
    public final Type a(TypeVariable typeVariable, d dVar) {
        return typeVariable.getGenericDeclaration().equals(this.f42238a.getGenericDeclaration()) ? typeVariable : this.f42239b.a(typeVariable, dVar);
    }
}
