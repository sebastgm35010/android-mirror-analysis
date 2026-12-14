package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48983a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0231a f48984b = new C0231a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0231a f48985c;

    /* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.a$a, reason: collision with other inner class name */
    private static final class C0231a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f48986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f48987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f48988c;

        public C0231a(Method method, Method method2, Method method3) {
            this.f48986a = method;
            this.f48987b = method2;
            this.f48988c = method3;
        }
    }

    private a() {
    }

    private final C0231a a(BaseContinuationImpl baseContinuationImpl) {
        try {
            C0231a c0231a = new C0231a(Class.class.getDeclaredMethod("getModule", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f48985c = c0231a;
            return c0231a;
        } catch (Exception unused) {
            C0231a c0231a2 = f48984b;
            f48985c = c0231a2;
            return c0231a2;
        }
    }

    public final String b(BaseContinuationImpl continuation) {
        Intrinsics.j(continuation, "continuation");
        C0231a c0231aA = f48985c;
        if (c0231aA == null) {
            c0231aA = a(continuation);
        }
        if (c0231aA == f48984b) {
            return null;
        }
        Method method = c0231aA.f48986a;
        Object objInvoke = method != null ? method.invoke(continuation.getClass(), new Object[0]) : null;
        if (objInvoke == null) {
            return null;
        }
        Method method2 = c0231aA.f48987b;
        Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = c0231aA.f48988c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
