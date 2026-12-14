package com.google.android.libraries.navigation.internal.ys;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Serializable, m, n, cg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f40842b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f40843e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f40844f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f40845g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40846a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f40847h = 0;

    public l(int i7) {
        this.f40846a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ys.cg
    public final int a() {
        return this.f40846a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l) && this.f40846a == ((l) obj).f40846a;
    }

    public final int hashCode() {
        return this.f40846a * 31;
    }

    public final String toString() {
        synchronized (f40843e) {
            try {
                if (!f40845g) {
                    for (Field field : l.class.getFields()) {
                        int modifiers = field.getModifiers();
                        if (l.class.equals(field.getType()) && Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                            try {
                                l lVar = (l) field.get(null);
                                f40843e.put(new k(lVar.f40846a), lVar);
                                f40844f.put(lVar, field);
                            } catch (IllegalAccessException e7) {
                                throw new RuntimeException(e7);
                            }
                        }
                    }
                    f40845g = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Field field2 = (Field) f40844f.get(this);
        Objects.requireNonNull(field2);
        return field2.getName();
    }
}
