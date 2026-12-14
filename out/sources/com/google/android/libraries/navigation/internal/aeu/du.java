package com.google.android.libraries.navigation.internal.aeu;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RuntimeException f18785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f18786b = Logger.getLogger(du.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Constructor f18787c;

    static {
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            int i7 = 0;
            cls.getMethod(EasyDriveProp.APP_ADD, Long.TYPE);
            cls.getMethod("sum", new Class[0]);
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            while (true) {
                if (i7 >= length) {
                    constructor = null;
                    break;
                }
                constructor = constructors[i7];
                if (constructor.getParameterTypes().length == 0) {
                    break;
                } else {
                    i7++;
                }
            }
            th = null;
        } catch (Throwable th) {
            th = th;
            f18786b.logp(Level.FINE, "io.grpc.internal.ReflectionLongAdderCounter", "<clinit>", "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
            constructor = null;
        }
        if (th != null || constructor == null) {
            f18787c = null;
            f18785a = new RuntimeException(th);
        } else {
            f18787c = constructor;
            f18785a = null;
        }
    }

    public du() {
        RuntimeException runtimeException = f18785a;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            f18787c.newInstance(new Object[0]);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException(e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException(e8);
        } catch (InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }
}
