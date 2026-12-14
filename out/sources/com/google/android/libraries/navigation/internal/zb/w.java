package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
enum w {
    JAVA6,
    JAVA7,
    JAVA8,
    JAVA9;


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final w f42265e;

    static {
        w wVar = JAVA6;
        w wVar2 = JAVA7;
        w wVar3 = JAVA8;
        w wVar4 = JAVA9;
        if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if (new a() { // from class: com.google.android.libraries.navigation.internal.zb.u
            }.a().toString().contains("java.util.Map.java.util.Map")) {
                f42265e = wVar3;
                return;
            } else {
                f42265e = wVar4;
                return;
            }
        }
        if (new a() { // from class: com.google.android.libraries.navigation.internal.zb.v
        }.a() instanceof Class) {
            f42265e = wVar2;
        } else {
            f42265e = wVar;
        }
    }

    final er a(Type[] typeArr) {
        em emVar = new em();
        for (Type type : typeArr) {
            emVar.h(d(type));
        }
        return emVar.g();
    }

    final String b(Type type) {
        int iOrdinal = ordinal();
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? ad.b(type) : JAVA8.b(type);
        }
        try {
            return (String) Type.class.getMethod("getTypeName", new Class[0]).invoke(type, new Object[0]);
        } catch (IllegalAccessException e7) {
            e = e7;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException unused) {
            throw new AssertionError("Type.getTypeName should be available in Java 8");
        } catch (InvocationTargetException e8) {
            e = e8;
            throw new RuntimeException(e);
        }
    }

    final Type c(Type type) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return new t(type);
        }
        if (iOrdinal == 1) {
            return type instanceof Class ? ad.a((Class) type) : new t(type);
        }
        if (iOrdinal == 2) {
            return JAVA7.c(type);
        }
        if (iOrdinal == 3) {
            return JAVA8.c(type);
        }
        throw null;
    }

    final Type d(Type type) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            ar.q(type);
            if (!(type instanceof Class)) {
                return type;
            }
            Class cls = (Class) type;
            return cls.isArray() ? new t(cls.getComponentType()) : type;
        }
        if (iOrdinal == 1) {
            ar.q(type);
            return type;
        }
        if (iOrdinal == 2) {
            return JAVA7.d(type);
        }
        if (iOrdinal == 3) {
            return JAVA8.d(type);
        }
        throw null;
    }
}
