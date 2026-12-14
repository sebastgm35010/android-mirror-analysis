package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Verify {
    private Verify() {
    }

    public static void verify(boolean z6) {
        if (!z6) {
            throw new VerifyException();
        }
    }

    @CanIgnoreReturnValue
    public static <T> T verifyNotNull(@CheckForNull T t6) {
        return (T) verifyNotNull(t6, "expected a non-null reference", new Object[0]);
    }

    public static void verify(boolean z6, String str, @CheckForNull Object... objArr) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, objArr));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T verifyNotNull(@CheckForNull T t6, String str, @CheckForNull Object... objArr) {
        if (t6 != null) {
            return t6;
        }
        throw new VerifyException(Strings.lenientFormat(str, objArr));
    }

    public static void verify(boolean z6, String str, char c7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Character.valueOf(c7)));
        }
    }

    public static void verify(boolean z6, String str, int i7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Integer.valueOf(i7)));
        }
    }

    public static void verify(boolean z6, String str, long j7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Long.valueOf(j7)));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj));
        }
    }

    public static void verify(boolean z6, String str, char c7, char c8) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Character.valueOf(c7), Character.valueOf(c8)));
        }
    }

    public static void verify(boolean z6, String str, int i7, char c7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Integer.valueOf(i7), Character.valueOf(c7)));
        }
    }

    public static void verify(boolean z6, String str, long j7, char c7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Long.valueOf(j7), Character.valueOf(c7)));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj, char c7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj, Character.valueOf(c7)));
        }
    }

    public static void verify(boolean z6, String str, char c7, int i7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Character.valueOf(c7), Integer.valueOf(i7)));
        }
    }

    public static void verify(boolean z6, String str, int i7, int i8) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Integer.valueOf(i7), Integer.valueOf(i8)));
        }
    }

    public static void verify(boolean z6, String str, long j7, int i7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Long.valueOf(j7), Integer.valueOf(i7)));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj, int i7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj, Integer.valueOf(i7)));
        }
    }

    public static void verify(boolean z6, String str, char c7, long j7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Character.valueOf(c7), Long.valueOf(j7)));
        }
    }

    public static void verify(boolean z6, String str, int i7, long j7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Integer.valueOf(i7), Long.valueOf(j7)));
        }
    }

    public static void verify(boolean z6, String str, long j7, long j8) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Long.valueOf(j7), Long.valueOf(j8)));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj, long j7) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj, Long.valueOf(j7)));
        }
    }

    public static void verify(boolean z6, String str, char c7, @CheckForNull Object obj) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Character.valueOf(c7), obj));
        }
    }

    public static void verify(boolean z6, String str, int i7, @CheckForNull Object obj) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Integer.valueOf(i7), obj));
        }
    }

    public static void verify(boolean z6, String str, long j7, @CheckForNull Object obj) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, Long.valueOf(j7), obj));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj, @CheckForNull Object obj2) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj, obj2));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj, obj2, obj3));
        }
    }

    public static void verify(boolean z6, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3, @CheckForNull Object obj4) {
        if (!z6) {
            throw new VerifyException(Strings.lenientFormat(str, obj, obj2, obj3, obj4));
        }
    }
}
