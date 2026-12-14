package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.em;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes4.dex */
final class i extends l {
    @Override // com.google.android.libraries.navigation.internal.zb.l
    public final /* synthetic */ Class a(Object obj) {
        return ((o) obj).d();
    }

    @Override // com.google.android.libraries.navigation.internal.zb.l
    public final /* synthetic */ Iterable b(Object obj) {
        o oVar = (o) obj;
        Type type = oVar.f42253a;
        if (type instanceof TypeVariable) {
            return o.f(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return o.f(((WildcardType) type).getUpperBounds());
        }
        em emVar = new em();
        for (Type type2 : oVar.d().getGenericInterfaces()) {
            emVar.h(oVar.c(type2));
        }
        return emVar.g();
    }

    @Override // com.google.android.libraries.navigation.internal.zb.l
    public final /* synthetic */ Object c(Object obj) {
        o oVar = (o) obj;
        Type type = oVar.f42253a;
        if (type instanceof TypeVariable) {
            return o.e(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return o.e(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = oVar.d().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return oVar.c(genericSuperclass);
    }
}
