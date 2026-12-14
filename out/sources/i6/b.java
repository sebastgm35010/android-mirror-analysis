package i6;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.helpers.f;
import org.slf4j.helpers.g;
import org.slf4j.helpers.h;
import org.slf4j.impl.StaticLoggerBinder;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile int f47964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static g f47965b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static org.slf4j.helpers.c f47966c = new org.slf4j.helpers.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f47967d = h.f("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f47968e = {"1.6", "1.7"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f47969f = "org/slf4j/impl/StaticLoggerBinder.class";

    private static final void a() {
        Set setF;
        try {
            if (l()) {
                setF = null;
            } else {
                setF = f();
                s(setF);
            }
            StaticLoggerBinder.getSingleton();
            f47964a = 3;
            r(setF);
            g();
            p();
            f47965b.b();
        } catch (Exception e7) {
            e(e7);
            throw new IllegalStateException("Unexpected initialization failure", e7);
        } catch (NoClassDefFoundError e8) {
            if (!m(e8.getMessage())) {
                e(e8);
                throw e8;
            }
            f47964a = 4;
            h.c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            h.c("Defaulting to no-operation (NOP) logger implementation");
            h.c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e9) {
            String message = e9.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f47964a = 2;
                h.c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                h.c("Your binding is version 1.5.5 or earlier.");
                h.c("Upgrade your binding to version 1.6.x.");
            }
            throw e9;
        }
    }

    private static void b(j6.d dVar, int i7) {
        if (dVar.a().z()) {
            c(i7);
        } else {
            if (dVar.a().A()) {
                return;
            }
            d();
        }
    }

    private static void c(int i7) {
        h.c("A number (" + i7 + ") of logging calls during the initialization phase have been intercepted and are");
        h.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        h.c("See also http://www.slf4j.org/codes.html#replay");
    }

    private static void d() {
        h.c("The following set of substitute loggers may have been accessed");
        h.c("during the initialization phase. Logging calls during this");
        h.c("phase were not honored. However, subsequent logging calls to these");
        h.c("loggers will work as normally expected.");
        h.c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    static void e(Throwable th) {
        f47964a = 2;
        h.d("Failed to instantiate SLF4J LoggerFactory", th);
    }

    static Set f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = b.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f47969f) : classLoader.getResources(f47969f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e7) {
            h.d("Error getting resources from path", e7);
        }
        return linkedHashSet;
    }

    private static void g() {
        synchronized (f47965b) {
            try {
                f47965b.e();
                for (f fVar : f47965b.d()) {
                    fVar.D(j(fVar.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ILoggerFactory h() {
        if (f47964a == 0) {
            synchronized (b.class) {
                try {
                    if (f47964a == 0) {
                        f47964a = 1;
                        o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i7 = f47964a;
        if (i7 == 1) {
            return f47965b;
        }
        if (i7 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i7 == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i7 == 4) {
            return f47966c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static a i(Class cls) {
        Class clsA;
        a aVarJ = j(cls.getName());
        if (f47967d && (clsA = h.a()) != null && n(cls, clsA)) {
            h.c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", aVarJ.getName(), clsA.getName()));
            h.c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return aVarJ;
    }

    public static a j(String str) {
        return h().a(str);
    }

    private static boolean k(Set set) {
        return set.size() > 1;
    }

    private static boolean l() {
        String strG = h.g("java.vendor.url");
        if (strG == null) {
            return false;
        }
        return strG.toLowerCase().contains("android");
    }

    private static boolean m(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    private static boolean n(Class cls, Class cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    private static final void o() {
        a();
        if (f47964a == 3) {
            t();
        }
    }

    private static void p() {
        LinkedBlockingQueue linkedBlockingQueueC = f47965b.c();
        int size = linkedBlockingQueueC.size();
        ArrayList<j6.d> arrayList = new ArrayList(128);
        int i7 = 0;
        while (linkedBlockingQueueC.drainTo(arrayList, 128) != 0) {
            for (j6.d dVar : arrayList) {
                q(dVar);
                int i8 = i7 + 1;
                if (i7 == 0) {
                    b(dVar, size);
                }
                i7 = i8;
            }
            arrayList.clear();
        }
    }

    private static void q(j6.d dVar) {
        if (dVar == null) {
            return;
        }
        f fVarA = dVar.a();
        String name = fVarA.getName();
        if (fVarA.B()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (fVarA.A()) {
            return;
        }
        if (fVarA.z()) {
            fVarA.C(dVar);
        } else {
            h.c(name);
        }
    }

    private static void r(Set set) {
        if (set == null || !k(set)) {
            return;
        }
        h.c("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    private static void s(Set set) {
        if (k(set)) {
            h.c("Class path contains multiple SLF4J bindings.");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                h.c("Found binding in [" + ((URL) it.next()) + "]");
            }
            h.c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    private static final void t() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z6 = false;
            for (String str2 : f47968e) {
                if (str.startsWith(str2)) {
                    z6 = true;
                }
            }
            if (z6) {
                return;
            }
            h.c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f47968e).toString());
            h.c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            h.d("Unexpected problem occured during version sanity check", th);
        }
    }
}
