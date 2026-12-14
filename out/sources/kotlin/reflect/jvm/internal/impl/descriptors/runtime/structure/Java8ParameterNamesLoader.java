package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class Java8ParameterNamesLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Java8ParameterNamesLoader f50081a = new Java8ParameterNamesLoader();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Cache f50082b;

    public static final class Cache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f50083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f50084b;

        public Cache(Method method, Method method2) {
            this.f50083a = method;
            this.f50084b = method2;
        }

        public final Method a() {
            return this.f50084b;
        }

        public final Method b() {
            return this.f50083a;
        }
    }

    private Java8ParameterNamesLoader() {
    }

    public final Cache a(Member member) {
        Intrinsics.j(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new Cache(cls.getMethod("getParameters", new Class[0]), ReflectClassUtilKt.j(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null);
        }
    }

    public final List b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodA;
        Intrinsics.j(member, "member");
        Cache cacheA = f50082b;
        if (cacheA == null) {
            synchronized (this) {
                cacheA = f50082b;
                if (cacheA == null) {
                    cacheA = f50081a.a(member);
                    f50082b = cacheA;
                }
            }
        }
        Method methodB = cacheA.b();
        if (methodB == null || (methodA = cacheA.a()) == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(member, new Object[0]);
        Intrinsics.h(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodA.invoke(obj, new Object[0]);
            Intrinsics.h(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
