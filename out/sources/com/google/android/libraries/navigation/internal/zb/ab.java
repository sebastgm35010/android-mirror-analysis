package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements InvocationHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f42231b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ez f42232c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f42233a;

    static {
        ev evVar = new ev();
        for (Method method : aa.class.getMethods()) {
            if (method.getDeclaringClass().equals(aa.class)) {
                try {
                    method.setAccessible(true);
                } catch (AccessControlException unused) {
                }
                evVar.e(method.getName(), method);
            }
        }
        f42232c = evVar.c();
    }

    public ab(aa aaVar) {
        this.f42233a = aaVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        Method method2 = (Method) f42232c.get(name);
        if (method2 == null) {
            throw new UnsupportedOperationException(name);
        }
        try {
            return method2.invoke(this.f42233a, objArr);
        } catch (InvocationTargetException e7) {
            throw e7.getCause();
        }
    }
}
