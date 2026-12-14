package com.google.android.libraries.navigation.internal.yo;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
enum s implements q {
    UNSAFE_LITTLE_ENDIAN,
    UNSAFE_BIG_ENDIAN;


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Unsafe f40559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f40560d;

    static {
        Unsafe unsafeB = b();
        f40559c = unsafeB;
        f40560d = unsafeB.arrayBaseOffset(byte[].class);
        if (unsafeB.arrayIndexScale(byte[].class) != 1) {
            throw new AssertionError();
        }
    }

    private static Unsafe b() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e7) {
                throw new RuntimeException("Could not initialize intrinsics", e7.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.libraries.navigation.internal.yo.r
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() throws IllegalAccessException {
                    s sVar = s.UNSAFE_LITTLE_ENDIAN;
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yo.q
    public final /* synthetic */ long a(byte[] bArr, int i7) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return f40559c.getLong(bArr, ((long) i7) + ((long) f40560d));
        }
        if (iOrdinal != 1) {
            throw null;
        }
        return Long.reverseBytes(f40559c.getLong(bArr, ((long) i7) + ((long) f40560d)));
    }
}
