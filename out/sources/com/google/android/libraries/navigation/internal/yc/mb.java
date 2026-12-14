package com.google.android.libraries.navigation.internal.yc;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
final class mb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f40171a;

    public mb(Field field) {
        this.f40171a = field;
        field.setAccessible(true);
    }

    final void a(Object obj, int i7) {
        try {
            this.f40171a.set(obj, Integer.valueOf(i7));
        } catch (IllegalAccessException e7) {
            throw new AssertionError(e7);
        }
    }

    final void b(Object obj, Object obj2) {
        try {
            this.f40171a.set(obj, obj2);
        } catch (IllegalAccessException e7) {
            throw new AssertionError(e7);
        }
    }
}
