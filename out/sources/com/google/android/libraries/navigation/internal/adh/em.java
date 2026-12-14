package com.google.android.libraries.navigation.internal.adh;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class em {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f15272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f15273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f15274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f15275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Unsafe f15276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f15277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f15278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f15279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final el f15280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f15281j;

    static {
        Unsafe unsafeL = l();
        f15276e = unsafeL;
        int i7 = g.f15319a;
        f15277f = Memory.class;
        boolean zX = x(Long.TYPE);
        f15278g = zX;
        boolean zX2 = x(Integer.TYPE);
        f15279h = zX2;
        el ejVar = null;
        if (unsafeL != null) {
            if (zX) {
                ejVar = new ek(unsafeL);
            } else if (zX2) {
                ejVar = new ej(unsafeL);
            }
        }
        f15280i = ejVar;
        f15272a = ejVar == null ? false : ejVar.p();
        f15273b = ejVar == null ? false : ejVar.o();
        f15274c = B(byte[].class);
        B(boolean[].class);
        D(boolean[].class);
        B(int[].class);
        D(int[].class);
        B(long[].class);
        D(long[].class);
        B(float[].class);
        D(float[].class);
        B(double[].class);
        D(double[].class);
        B(Object[].class);
        D(Object[].class);
        Field fieldK = k();
        long jL = -1;
        if (fieldK != null && ejVar != null) {
            jL = ejVar.l(fieldK);
        }
        f15281j = jL;
        f15275d = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private em() {
    }

    public static boolean A(Object obj, long j7) {
        return c(obj, j7) != 0;
    }

    private static int B(Class cls) {
        if (f15273b) {
            return f15280i.f15271a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static Field C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void D(Class cls) {
        if (f15273b) {
            f15280i.f15271a.arrayIndexScale(cls);
        }
    }

    static byte a(long j7) {
        return f15280i.a(j7);
    }

    public static byte b(Object obj, long j7) {
        return (byte) ((f(obj, j7 & (-4)) >>> ((int) (((~j7) & 3) << 3))) & 255);
    }

    public static byte c(Object obj, long j7) {
        return (byte) ((f(obj, j7 & (-4)) >>> ((int) ((3 & j7) << 3))) & 255);
    }

    static double d(Object obj, long j7) {
        return f15280i.b(obj, j7);
    }

    static float e(Object obj, long j7) {
        return f15280i.c(obj, j7);
    }

    static int f(Object obj, long j7) {
        return f15280i.j(obj, j7);
    }

    static long g(ByteBuffer byteBuffer) {
        return f15280i.k(byteBuffer, f15281j);
    }

    static long h(Object obj, long j7) {
        return f15280i.k(obj, j7);
    }

    static Object i(Class cls) {
        try {
            return f15276e.allocateInstance(cls);
        } catch (InstantiationException e7) {
            throw new IllegalStateException(e7);
        }
    }

    static Object j(Object obj, long j7) {
        return f15280i.f15271a.getObject(obj, j7);
    }

    public static Field k() {
        int i7 = g.f15319a;
        Field fieldC = C(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = C(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new ei());
        } catch (Throwable unused) {
            return null;
        }
    }

    static void m(long j7, byte[] bArr, long j8, long j9) {
        f15280i.d(j7, bArr, j8, j9);
    }

    public static void n(Throwable th) {
        Logger.getLogger(em.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void o(Object obj, long j7, boolean z6) {
        f15280i.e(obj, j7, z6);
    }

    static void p(byte[] bArr, long j7, byte b7) {
        f15280i.f(bArr, f15274c + j7, b7);
    }

    public static void q(Object obj, long j7, byte b7) {
        int i7 = ((~((int) j7)) & 3) << 3;
        long j8 = j7 & (-4);
        int i8 = (b7 & 255) << i7;
        u(obj, j8, i8 | ((~(255 << i7)) & f(obj, j8)));
    }

    public static void r(Object obj, long j7, byte b7) {
        int i7 = (((int) j7) & 3) << 3;
        long j8 = j7 & (-4);
        int i8 = (b7 & 255) << i7;
        u(obj, j8, i8 | ((~(255 << i7)) & f(obj, j8)));
    }

    static void s(Object obj, long j7, double d7) {
        f15280i.g(obj, j7, d7);
    }

    static void t(Object obj, long j7, float f7) {
        f15280i.h(obj, j7, f7);
    }

    static void u(Object obj, long j7, int i7) {
        f15280i.m(obj, j7, i7);
    }

    static void v(Object obj, long j7, long j8) {
        f15280i.n(obj, j7, j8);
    }

    static void w(Object obj, long j7, Object obj2) {
        f15280i.f15271a.putObject(obj, j7, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean x(Class cls) {
        int i7 = g.f15319a;
        try {
            Class cls2 = f15277f;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean y(Object obj, long j7) {
        return f15280i.i(obj, j7);
    }

    public static boolean z(Object obj, long j7) {
        return b(obj, j7) != 0;
    }
}
