package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.fs;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes4.dex */
final class g extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fs f42243a;

    public g(fs fsVar) {
        this.f42243a = fsVar;
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void a(Class cls) {
        this.f42243a.c(cls);
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void b(ParameterizedType parameterizedType) {
        this.f42243a.c((Class) parameterizedType.getRawType());
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void c(TypeVariable typeVariable) {
        f(typeVariable.getBounds());
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void d(WildcardType wildcardType) {
        f(wildcardType.getUpperBounds());
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void e(GenericArrayType genericArrayType) {
        this.f42243a.c(ad.a(new h(genericArrayType.getGenericComponentType()).d()));
    }
}
