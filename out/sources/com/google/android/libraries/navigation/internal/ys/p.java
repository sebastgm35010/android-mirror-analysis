package com.google.android.libraries.navigation.internal.ys;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Serializable, q, r, ce {
    private static final HashMap aX = new HashMap();
    private static final HashMap aY = new HashMap();
    private static boolean aZ = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f40852b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40853a;
    private final int ba = 0;

    public p(int i7) {
        this.f40853a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ys.cg
    public final int a() {
        return this.f40853a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p) && this.f40853a == ((p) obj).f40853a;
    }

    public final int hashCode() {
        return this.f40853a * 31;
    }

    public final String toString() {
        synchronized (aX) {
            try {
                if (!aZ) {
                    for (Field field : p.class.getFields()) {
                        int modifiers = field.getModifiers();
                        if (p.class.equals(field.getType()) && Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                            try {
                                p pVar = (p) field.get(null);
                                aX.put(new o(pVar.f40853a), pVar);
                                aY.put(pVar, field);
                            } catch (IllegalAccessException e7) {
                                throw new RuntimeException(e7);
                            }
                        }
                    }
                    aZ = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Field field2 = (Field) aY.get(this);
        Objects.requireNonNull(field2);
        return field2.getName();
    }
}
