package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f42242a;

    public f() {
        this.f42242a = new d();
    }

    public final Type a(Type type) {
        ar.q(type);
        if (type instanceof TypeVariable) {
            d dVar = this.f42242a;
            TypeVariable typeVariable = (TypeVariable) type;
            return dVar.a(typeVariable, new c(typeVariable, dVar));
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return ad.c(a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new ac(b(wildcardType.getLowerBounds()), b(wildcardType.getUpperBounds()));
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type ownerType = parameterizedType.getOwnerType();
        Type typeA = ownerType == null ? null : a(ownerType);
        Type typeA2 = a(parameterizedType.getRawType());
        Type[] typeArrB = b(parameterizedType.getActualTypeArguments());
        Class cls = (Class) typeA2;
        ah ahVar = ad.f42236a;
        if (typeA == null) {
            return new z(s.f42258c.a(cls), cls, typeArrB);
        }
        ar.f(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new z(typeA, cls, typeArrB);
    }

    public final Type[] b(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i7 = 0; i7 < typeArr.length; i7++) {
            typeArr2[i7] = a(typeArr[i7]);
        }
        return typeArr2;
    }

    public f(d dVar) {
        this.f42242a = dVar;
    }
}
