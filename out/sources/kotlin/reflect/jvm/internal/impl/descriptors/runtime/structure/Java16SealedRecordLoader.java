package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class Java16SealedRecordLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Java16SealedRecordLoader f50075a = new Java16SealedRecordLoader();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Cache f50076b;

    public static final class Cache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f50077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f50078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f50079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f50080d;

        public Cache(Method method, Method method2, Method method3, Method method4) {
            this.f50077a = method;
            this.f50078b = method2;
            this.f50079c = method3;
            this.f50080d = method4;
        }

        public final Method a() {
            return this.f50078b;
        }

        public final Method b() {
            return this.f50080d;
        }

        public final Method c() {
            return this.f50079c;
        }

        public final Method d() {
            return this.f50077a;
        }
    }

    private Java16SealedRecordLoader() {
    }

    private final Cache a() {
        try {
            return new Cache(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null, null, null);
        }
    }

    private final Cache b() {
        Cache cache = f50076b;
        if (cache != null) {
            return cache;
        }
        Cache cacheA = a();
        f50076b = cacheA;
        return cacheA;
    }

    public final Class[] c(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.j(clazz, "clazz");
        Method methodA = b().a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(clazz, new Object[0]);
        Intrinsics.h(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    public final Object[] d(Class clazz) {
        Intrinsics.j(clazz, "clazz");
        Method methodB = b().b();
        if (methodB == null) {
            return null;
        }
        return (Object[]) methodB.invoke(clazz, new Object[0]);
    }

    public final Boolean e(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.j(clazz, "clazz");
        Method methodC = b().c();
        if (methodC == null) {
            return null;
        }
        Object objInvoke = methodC.invoke(clazz, new Object[0]);
        Intrinsics.h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    public final Boolean f(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.j(clazz, "clazz");
        Method methodD = b().d();
        if (methodD == null) {
            return null;
        }
        Object objInvoke = methodD.invoke(clazz, new Object[0]);
        Intrinsics.h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
