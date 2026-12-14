package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeVariable f42241a;

    public e(TypeVariable typeVariable) {
        ar.q(typeVariable);
        this.f42241a = typeVariable;
    }

    static e a(Type type) {
        if (type instanceof TypeVariable) {
            return new e((TypeVariable) type);
        }
        return null;
    }

    private final boolean c(TypeVariable typeVariable) {
        return this.f42241a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f42241a.getName().equals(typeVariable.getName());
    }

    final boolean b(Type type) {
        if (type instanceof TypeVariable) {
            return c((TypeVariable) type);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return c(((e) obj).f42241a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f42241a.getGenericDeclaration(), this.f42241a.getName()});
    }

    public final String toString() {
        return this.f42241a.toString();
    }
}
