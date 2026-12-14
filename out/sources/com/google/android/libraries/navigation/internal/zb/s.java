package com.google.android.libraries.navigation.internal.zb;

import java.lang.reflect.ParameterizedType;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
enum s {
    OWNED_BY_ENCLOSING_CLASS,
    LOCAL_CLASS_HAS_NO_OWNER;


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final s f42258c;

    static {
        new q() { // from class: com.google.android.libraries.navigation.internal.zb.r
        };
        ParameterizedType parameterizedType = (ParameterizedType) r.class.getGenericSuperclass();
        Objects.requireNonNull(parameterizedType);
        ParameterizedType parameterizedType2 = parameterizedType;
        for (s sVar : values()) {
            if (sVar.a(q.class) == parameterizedType2.getOwnerType()) {
                f42258c = sVar;
                return;
            }
        }
        throw new AssertionError();
    }

    final Class a(Class cls) {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw null;
            }
            if (cls.isLocalClass()) {
                return null;
            }
        }
        return cls.getEnclosingClass();
    }
}
