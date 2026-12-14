package k6;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Field f48721a;

    public static Field a(Class cls, String str) {
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Method b(Class cls, String str, Class... clsArr) {
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static void c(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
            if (accessibleObject.isAccessible()) {
                return;
            }
        } catch (SecurityException unused) {
        }
        if (f48721a == null) {
            f48721a = e(AccessibleObject.class, top.canyie.cloudpine.b.f60264a >= 24 ? "override" : "flag");
        }
        try {
            f48721a.setBoolean(accessibleObject, true);
        } catch (IllegalAccessException e7) {
            throw new SecurityException("Cannot set AccessibleObject.override", e7);
        }
    }

    public static Constructor d(Class cls, Class... clsArr) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
            c(declaredConstructor);
            return declaredConstructor;
        } catch (NoSuchMethodException e7) {
            throw new IllegalArgumentException("No constructor found with params " + Arrays.toString(clsArr), e7);
        }
    }

    public static Field e(Class cls, String str) {
        Field fieldA = a(cls, str);
        if (fieldA != null) {
            return fieldA;
        }
        throw new IllegalArgumentException("No field " + str + " found in " + cls);
    }
}
