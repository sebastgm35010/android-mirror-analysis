package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GenericDeclaration f42228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final er f42230c;

    public aa(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        ad.e(typeArr, "bound for type variable");
        ar.q(genericDeclaration);
        this.f42228a = genericDeclaration;
        ar.q(str);
        this.f42229b = str;
        this.f42230c = er.p(typeArr);
    }

    public final boolean equals(Object obj) {
        if (!x.f42267a) {
            if (obj instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) obj;
                if (this.f42229b.equals(typeVariable.getName()) && this.f42228a.equals(typeVariable.getGenericDeclaration())) {
                    return true;
                }
            }
            return false;
        }
        if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof ab)) {
            ab abVar = (ab) Proxy.getInvocationHandler(obj);
            int i7 = ab.f42231b;
            aa aaVar = abVar.f42233a;
            if (this.f42229b.equals(aaVar.f42229b) && this.f42228a.equals(aaVar.f42228a) && ht.i(this.f42230c, aaVar.f42230c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f42229b;
        return str.hashCode() ^ this.f42228a.hashCode();
    }

    public final String toString() {
        return this.f42229b;
    }
}
