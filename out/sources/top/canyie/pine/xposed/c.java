package top.canyie.pine.xposed;

import com.google.maps.android.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap f60302a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f60303b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f60304c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WeakHashMap f60305d = new WeakHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f60306e = new HashMap();

    public static final class a extends Error {
        private static final long serialVersionUID = -1070936889459514628L;

        public a(Throwable th) {
            super(th);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    public static final class b extends Error {
        private static final long serialVersionUID = -1070936889459514628L;

        public b(Throwable th) {
            super(th);
        }
    }

    public static Object a(Object obj, String str, Object... objArr) {
        try {
            return k(obj.getClass(), str, objArr).invoke(obj, objArr);
        } catch (IllegalAccessException e7) {
            top.canyie.pine.xposed.b.b(e7);
            throw new IllegalAccessError(e7.getMessage());
        } catch (IllegalArgumentException e8) {
            throw e8;
        } catch (InvocationTargetException e9) {
            throw new b(e9.getCause());
        }
    }

    public static top.canyie.pine.xposed.a.b b(Class cls, Object... objArr) {
        if (objArr.length == 0 || !(objArr[objArr.length - 1] instanceof top.canyie.pine.xposed.a)) {
            throw new IllegalArgumentException("no callback defined");
        }
        return top.canyie.pine.xposed.b.a(g(cls, m(cls.getClassLoader(), objArr)), (top.canyie.pine.xposed.a) objArr[objArr.length - 1]);
    }

    public static top.canyie.pine.xposed.a.b c(String str, ClassLoader classLoader, Object... objArr) {
        return b(f(str, classLoader), objArr);
    }

    public static top.canyie.pine.xposed.a.b d(Class cls, String str, Object... objArr) {
        if (objArr.length == 0 || !(objArr[objArr.length - 1] instanceof top.canyie.pine.xposed.a)) {
            throw new IllegalArgumentException("no callback defined");
        }
        return top.canyie.pine.xposed.b.a(l(cls, str, m(cls.getClassLoader(), objArr)), (top.canyie.pine.xposed.a) objArr[objArr.length - 1]);
    }

    public static top.canyie.pine.xposed.a.b e(String str, ClassLoader classLoader, String str2, Object... objArr) {
        return d(f(str, classLoader), str2, objArr);
    }

    public static Class f(String str, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = top.canyie.pine.xposed.b.f60290b;
        }
        try {
            return g0.b.b(classLoader, str, false);
        } catch (ClassNotFoundException e7) {
            throw new a(e7);
        }
    }

    public static Constructor g(Class cls, Class... clsArr) {
        String str = cls.getName() + o(clsArr) + "#exact";
        HashMap map = f60304c;
        if (map.containsKey(str)) {
            Constructor constructor = (Constructor) map.get(str);
            if (constructor != null) {
                return constructor;
            }
            throw new NoSuchMethodError(str);
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            map.put(str, declaredConstructor);
            return declaredConstructor;
        } catch (NoSuchMethodException unused) {
            f60304c.put(str, null);
            throw new NoSuchMethodError(str);
        }
    }

    public static Field h(Class cls, String str) {
        String str2 = cls.getName() + '#' + str;
        HashMap map = f60302a;
        if (map.containsKey(str2)) {
            Field field = (Field) map.get(str2);
            if (field != null) {
                return field;
            }
            throw new NoSuchFieldError(str2);
        }
        try {
            Field fieldI = i(cls, str);
            fieldI.setAccessible(true);
            map.put(str2, fieldI);
            return fieldI;
        } catch (NoSuchFieldException unused) {
            f60302a.put(str2, null);
            throw new NoSuchFieldError(str2);
        }
    }

    private static Field i(Class cls, String str) throws NoSuchFieldException {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e7) {
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls.equals(Object.class)) {
                    break;
                }
                try {
                    return cls.getDeclaredField(str);
                } catch (NoSuchFieldException unused) {
                }
            }
            throw e7;
        }
    }

    public static Method j(Class cls, String str, Class... clsArr) {
        String str2 = cls.getName() + '#' + str + o(clsArr) + "#bestmatch";
        HashMap map = f60303b;
        if (map.containsKey(str2)) {
            Method method = (Method) map.get(str2);
            if (method != null) {
                return method;
            }
            throw new NoSuchMethodError(str2);
        }
        try {
            Method methodL = l(cls, str, clsArr);
            map.put(str2, methodL);
            return methodL;
        } catch (NoSuchMethodError unused) {
            Method method2 = null;
            boolean z6 = true;
            while (true) {
                for (Method method3 : cls.getDeclaredMethods()) {
                    if ((z6 || !Modifier.isPrivate(method3.getModifiers())) && method3.getName().equals(str) && g0.b.e(clsArr, method3.getParameterTypes(), true) && (method2 == null || h0.a.a(method3.getParameterTypes(), method2.getParameterTypes(), clsArr) < 0)) {
                        method2 = method3;
                    }
                }
                cls = cls.getSuperclass();
                if (cls == null) {
                    break;
                }
                z6 = false;
            }
            if (method2 != null) {
                method2.setAccessible(true);
                f60303b.put(str2, method2);
                return method2;
            }
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError(str2);
            f60303b.put(str2, null);
            throw noSuchMethodError;
        }
    }

    public static Method k(Class cls, String str, Object... objArr) {
        return j(cls, str, n(objArr));
    }

    public static Method l(Class cls, String str, Class... clsArr) {
        String str2 = cls.getName() + '#' + str + o(clsArr) + "#exact";
        HashMap map = f60303b;
        if (map.containsKey(str2)) {
            Method method = (Method) map.get(str2);
            if (method != null) {
                return method;
            }
            throw new NoSuchMethodError(str2);
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            map.put(str2, declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            f60303b.put(str2, null);
            throw new NoSuchMethodError(str2);
        }
    }

    private static Class[] m(ClassLoader classLoader, Object[] objArr) {
        Class[] clsArr = null;
        for (int length = objArr.length - 1; length >= 0; length--) {
            Object obj = objArr[length];
            if (obj == null) {
                throw new a("parameter type must not be null", null);
            }
            if (!(obj instanceof top.canyie.pine.xposed.a)) {
                if (clsArr == null) {
                    clsArr = new Class[length + 1];
                }
                if (obj instanceof Class) {
                    clsArr[length] = (Class) obj;
                } else {
                    if (!(obj instanceof String)) {
                        throw new a("parameter type must either be specified as Class or String", null);
                    }
                    clsArr[length] = f((String) obj, classLoader);
                }
            }
        }
        return clsArr == null ? new Class[0] : clsArr;
    }

    public static Class[] n(Object... objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            clsArr[i7] = obj != null ? obj.getClass() : null;
        }
        return clsArr;
    }

    private static String o(Class... clsArr) {
        StringBuilder sb = new StringBuilder("(");
        boolean z6 = true;
        for (Class cls : clsArr) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(",");
            }
            if (cls != null) {
                sb.append(cls.getCanonicalName());
            } else {
                sb.append(BuildConfig.TRAVIS);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
