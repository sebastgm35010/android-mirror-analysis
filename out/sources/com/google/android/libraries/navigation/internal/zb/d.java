package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ez f42240c;

    public d() {
        this.f42240c = lw.f40155b;
    }

    public Type a(TypeVariable typeVariable, d dVar) {
        Type type = (Type) this.f42240c.get(new e(typeVariable));
        if (type != null) {
            return new f(dVar).a(type);
        }
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length != 0) {
            Type[] typeArrB = new f(dVar).b(bounds);
            if (!x.f42267a || !Arrays.equals(bounds, typeArrB)) {
                return ad.d(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrB);
            }
        }
        return typeVariable;
    }

    public d(ez ezVar) {
        this.f42240c = ezVar;
    }
}
