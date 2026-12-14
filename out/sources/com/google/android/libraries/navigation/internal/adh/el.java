package com.google.android.libraries.navigation.internal.adh;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
abstract class el {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f15271a;

    public el(Unsafe unsafe) {
        this.f15271a = unsafe;
    }

    public abstract byte a(long j7);

    public abstract double b(Object obj, long j7);

    public abstract float c(Object obj, long j7);

    public abstract void d(long j7, byte[] bArr, long j8, long j9);

    public abstract void e(Object obj, long j7, boolean z6);

    public abstract void f(Object obj, long j7, byte b7);

    public abstract void g(Object obj, long j7, double d7);

    public abstract void h(Object obj, long j7, float f7);

    public abstract boolean i(Object obj, long j7);

    public final int j(Object obj, long j7) {
        return this.f15271a.getInt(obj, j7);
    }

    public final long k(Object obj, long j7) {
        return this.f15271a.getLong(obj, j7);
    }

    public final long l(Field field) {
        return this.f15271a.objectFieldOffset(field);
    }

    public final void m(Object obj, long j7, int i7) {
        this.f15271a.putInt(obj, j7, i7);
    }

    public final void n(Object obj, long j7, long j8) {
        this.f15271a.putLong(obj, j7, j8);
    }

    public final boolean o() {
        Unsafe unsafe = this.f15271a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                em.n(th);
            }
        }
        return false;
    }

    public final boolean p() {
        Unsafe unsafe = this.f15271a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return em.k() != null;
            } catch (Throwable th) {
                em.n(th);
            }
        }
        return false;
    }
}
