package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class z implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f42269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f42270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f42271c;

    public z(Type type, Class cls, Type[] typeArr) {
        ar.q(cls);
        ar.a(typeArr.length == cls.getTypeParameters().length);
        ad.e(typeArr, "type parameter");
        this.f42269a = type;
        this.f42271c = cls;
        this.f42270b = w.f42265e.a(typeArr);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return this.f42271c.equals(parameterizedType.getRawType()) && am.a(this.f42269a, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return ad.f(this.f42270b);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f42269a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f42271c;
    }

    public final int hashCode() {
        Type type = this.f42269a;
        return ((type == null ? 0 : type.hashCode()) ^ this.f42270b.hashCode()) ^ this.f42271c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f42269a != null) {
            w wVar = w.f42265e;
            if (wVar.ordinal() != 3) {
                sb.append(wVar.b(this.f42269a));
                sb.append('.');
            }
        }
        sb.append(this.f42271c.getName());
        sb.append('<');
        er erVar = this.f42270b;
        ah ahVar = ad.f42236a;
        final w wVar2 = w.f42265e;
        Objects.requireNonNull(wVar2);
        sb.append(ahVar.f(go.b(erVar, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.zb.y
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return wVar2.b((Type) obj);
            }
        })));
        sb.append('>');
        return sb.toString();
    }
}
