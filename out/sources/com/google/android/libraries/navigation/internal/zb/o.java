package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class o extends a implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f42253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient f f42254b;

    public o() {
        Type typeA = a();
        this.f42253a = typeA;
        ar.o(!(typeA instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeA);
    }

    public static final o e(Type type) {
        h hVar = new h(type);
        if (hVar.d().isInterface()) {
            return null;
        }
        return hVar;
    }

    public static final er f(Type[] typeArr) {
        em emVar = new em();
        for (Type type : typeArr) {
            h hVar = new h(type);
            if (hVar.d().isInterface()) {
                emVar.h(hVar);
            }
        }
        return emVar.g();
    }

    public final fu b() {
        fs fsVar = new fs();
        new g(fsVar).f(this.f42253a);
        return fsVar.i();
    }

    public final o c(Type type) {
        f fVar = this.f42254b;
        if (fVar == null) {
            Type type2 = this.f42253a;
            f fVar2 = new f();
            ar.q(type2);
            b bVar = new b();
            bVar.f(type2);
            Map map = bVar.f42237a;
            d dVar = fVar2.f42242a;
            ez ezVarJ = ez.j(map);
            ev evVar = new ev();
            evVar.b(dVar.f42240c);
            Iterator it = ezVarJ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                e eVar = (e) entry.getKey();
                Type type3 = (Type) entry.getValue();
                ar.f(!eVar.b(type3), "Type variable %s bound to itself", eVar);
                evVar.e(eVar, type3);
            }
            f fVar3 = new f(new d(evVar.d()));
            this.f42254b = fVar3;
            fVar = fVar3;
        }
        h hVar = new h(fVar.a(type));
        hVar.f42254b = this.f42254b;
        return hVar;
    }

    public final Class d() {
        return (Class) b().listIterator().next();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f42253a.equals(((o) obj).f42253a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f42253a.hashCode();
    }

    public final String toString() {
        return ad.b(this.f42253a);
    }

    protected Object writeReplace() {
        return new h(new f().a(this.f42253a));
    }

    public o(Type type) {
        ar.q(type);
        this.f42253a = type;
    }
}
