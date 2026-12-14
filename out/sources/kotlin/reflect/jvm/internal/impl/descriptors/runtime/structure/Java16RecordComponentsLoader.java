package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class Java16RecordComponentsLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Java16RecordComponentsLoader f50071a = new Java16RecordComponentsLoader();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Cache f50072b;

    public static final class Cache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f50073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f50074b;

        public Cache(Method method, Method method2) {
            this.f50073a = method;
            this.f50074b = method2;
        }

        public final Method a() {
            return this.f50074b;
        }

        public final Method b() {
            return this.f50073a;
        }
    }

    private Java16RecordComponentsLoader() {
    }

    private final Cache a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new Cache(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null);
        }
    }

    private final Cache b(Object obj) {
        Cache cache = f50072b;
        if (cache != null) {
            return cache;
        }
        Cache cacheA = a(obj);
        f50072b = cacheA;
        return cacheA;
    }

    public final Method c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.j(recordComponent, "recordComponent");
        Method methodA = b(recordComponent).a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(recordComponent, new Object[0]);
        Intrinsics.h(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    public final Class d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.j(recordComponent, "recordComponent");
        Method methodB = b(recordComponent).b();
        if (methodB == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(recordComponent, new Object[0]);
        Intrinsics.h(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
