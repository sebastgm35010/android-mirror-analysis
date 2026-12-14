package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f42237a = new HashMap();

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void a(Class cls) {
        f(cls.getGenericSuperclass());
        f(cls.getGenericInterfaces());
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void b(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        ar.k(typeParameters.length == actualTypeArguments.length);
        for (int i7 = 0; i7 < typeParameters.length; i7++) {
            e eVar = new e(typeParameters[i7]);
            Type type = actualTypeArguments[i7];
            if (!this.f42237a.containsKey(eVar)) {
                Type type2 = type;
                while (true) {
                    if (type2 == null) {
                        this.f42237a.put(eVar, type);
                        break;
                    } else {
                        if (eVar.b(type2)) {
                            while (type != null) {
                                type = (Type) this.f42237a.remove(e.a(type));
                            }
                            break;
                        }
                        type2 = (Type) this.f42237a.get(e.a(type2));
                    }
                }
            }
        }
        f(cls);
        f(parameterizedType.getOwnerType());
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void c(TypeVariable typeVariable) {
        f(typeVariable.getBounds());
    }

    @Override // com.google.android.libraries.navigation.internal.zb.p
    public final void d(WildcardType wildcardType) {
        f(wildcardType.getUpperBounds());
    }
}
