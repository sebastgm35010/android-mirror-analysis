package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.SinceKotlin;
import kotlin.UninitializedPropertyAccessException;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class Intrinsics {

    @SinceKotlin(version = "1.4")
    public static class Kotlin {
        private Kotlin() {
        }
    }

    private Intrinsics() {
    }

    public static void A(String str) {
        throw ((UninitializedPropertyAccessException) q(new UninitializedPropertyAccessException(str)));
    }

    public static void B(String str) {
        A("lateinit property " + str + " has not been initialized");
    }

    public static boolean a(double d7, Double d8) {
        return d8 != null && d7 == d8.doubleValue();
    }

    public static boolean b(Double d7, double d8) {
        return d7 != null && d7.doubleValue() == d8;
    }

    public static boolean c(Double d7, Double d8) {
        if (d7 == null) {
            if (d8 != null) {
                return false;
            }
        } else if (d8 == null || d7.doubleValue() != d8.doubleValue()) {
            return false;
        }
        return true;
    }

    public static boolean d(Float f7, Float f8) {
        if (f7 == null) {
            if (f8 != null) {
                return false;
            }
        } else if (f8 == null || f7.floatValue() != f8.floatValue()) {
            return false;
        }
        return true;
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) q(new IllegalStateException(str + " must not be null")));
    }

    public static void g(Object obj) {
        if (obj == null) {
            t();
        }
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            u(str);
        }
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) q(new NullPointerException(str + " must not be null")));
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            x(str);
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            w(str);
        }
    }

    public static int l(int i7, int i8) {
        if (i7 < i8) {
            return -1;
        }
        return i7 == i8 ? 0 : 1;
    }

    public static int m(long j7, long j8) {
        if (j7 < j8) {
            return -1;
        }
        return j7 == j8 ? 0 : 1;
    }

    private static String n(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i7 = 0;
        while (!stackTrace[i7].getClassName().equals(name)) {
            i7++;
        }
        while (stackTrace[i7].getClassName().equals(name)) {
            i7++;
        }
        StackTraceElement stackTraceElement = stackTrace[i7];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + FileUtils.FILE_EXTENSION_SEPARATOR + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static void o() {
        y();
    }

    public static void p(int i7, String str) {
        y();
    }

    private static Throwable q(Throwable th) {
        return r(th, Intrinsics.class.getName());
    }

    static Throwable r(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i7 = -1;
        for (int i8 = 0; i8 < length; i8++) {
            if (str.equals(stackTrace[i8].getClassName())) {
                i7 = i8;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i7 + 1, length));
        return th;
    }

    public static String s(String str, Object obj) {
        return str + obj;
    }

    public static void t() {
        throw ((NullPointerException) q(new NullPointerException()));
    }

    public static void u(String str) {
        throw ((NullPointerException) q(new NullPointerException(str)));
    }

    public static void v() {
        throw ((KotlinNullPointerException) q(new KotlinNullPointerException()));
    }

    private static void w(String str) {
        throw ((IllegalArgumentException) q(new IllegalArgumentException(n(str))));
    }

    private static void x(String str) {
        throw ((NullPointerException) q(new NullPointerException(n(str))));
    }

    public static void y() {
        z("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void z(String str) {
        throw new UnsupportedOperationException(str);
    }
}
