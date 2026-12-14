package j0;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f48408a;

    static {
        ClassNotFoundException classNotFoundException;
        Class<?> cls;
        Level level = Level.WARNING;
        a aVar = null;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            classNotFoundException = null;
        } catch (ClassNotFoundException e7) {
            classNotFoundException = e7;
            level = Level.FINE;
            cls = null;
        } catch (Throwable th) {
            classNotFoundException = th;
            cls = null;
        }
        if (cls != null) {
            try {
                aVar = (a) cls.asSubclass(a.class).getConstructor(d.class).newInstance(a.f48405a);
            } catch (Throwable th2) {
                classNotFoundException = th2;
            }
        }
        if (aVar != null) {
            f48408a = aVar;
        } else {
            f48408a = new a(a.f48405a);
        }
        if (classNotFoundException != null) {
            Logger.getLogger(c.class.getName()).log(level, "Error during PerfMark.<clinit>", (Throwable) classNotFoundException);
        }
    }

    public static d a(String str) {
        return f48408a.a(str, Long.MIN_VALUE);
    }

    public static d b(String str, long j7) {
        return f48408a.a(str, j7);
    }

    public static void c(String str) {
        f48408a.b(str);
    }

    public static void d(String str, d dVar) {
        f48408a.c(str, dVar);
    }

    public static void e(b bVar) {
        f48408a.d(bVar);
    }

    public static b f() {
        return f48408a.e();
    }

    public static void g(String str) {
        f48408a.f(str);
    }

    public static void h(String str, d dVar) {
        f48408a.g(str, dVar);
    }

    public static void i(String str) {
        f48408a.h(str);
    }

    public static void j(String str, d dVar) {
        f48408a.i(str, dVar);
    }
}
