package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.at;
import com.google.android.libraries.navigation.internal.ya.au;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class ac implements WildcardType, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f42234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f42235b;

    public ac(Type[] typeArr, Type[] typeArr2) {
        ad.e(typeArr, "lower bound for wildcard");
        ad.e(typeArr2, "upper bound for wildcard");
        w wVar = w.f42265e;
        this.f42234a = wVar.a(typeArr);
        this.f42235b = wVar.a(typeArr2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (ht.i(this.f42234a, Arrays.asList(wildcardType.getLowerBounds())) && ht.i(this.f42235b, Arrays.asList(wildcardType.getUpperBounds()))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        return ad.f(this.f42234a);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return ad.f(this.f42235b);
    }

    public final int hashCode() {
        er erVar = this.f42235b;
        return erVar.hashCode() ^ this.f42234a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("?");
        int i7 = 0;
        while (true) {
            er erVar = this.f42234a;
            if (i7 >= ((lr) erVar).f40144c) {
                break;
            }
            Type type = (Type) erVar.get(i7);
            sb.append(" super ");
            sb.append(w.f42265e.b(type));
            i7++;
        }
        for (Type type2 : go.a(this.f42235b, new au(new at(Object.class)))) {
            sb.append(" extends ");
            sb.append(w.f42265e.b(type2));
        }
        return sb.toString();
    }
}
