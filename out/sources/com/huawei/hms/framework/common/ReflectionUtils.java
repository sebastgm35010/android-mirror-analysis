package com.huawei.hms.framework.common;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes5.dex */
public class ReflectionUtils {
    private static final String TAG = "ReflectionUtils";

    public static boolean checkCompatible(String str) {
        try {
            tryLoadClass(str);
            return true;
        } catch (Exception unused) {
            Logger.w(TAG, str + "ClassNotFoundException");
            return false;
        }
    }

    private static Class<?> getClass(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Field getField(Object obj, String str) {
        if (obj != null && !TextUtils.isEmpty(str)) {
            try {
                final Field declaredField = obj.getClass().getDeclaredField(str);
                AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.ReflectionUtils.2
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        declaredField.setAccessible(true);
                        return null;
                    }
                });
                return declaredField;
            } catch (IllegalArgumentException e7) {
                Logger.e(TAG, "Exception in getField :: IllegalArgumentException:", e7);
            } catch (NoSuchFieldException e8) {
                Logger.e(TAG, "Exception in getField :: NoSuchFieldException:", e8);
            } catch (SecurityException e9) {
                Logger.e(TAG, "not security int method getField,SecurityException:", e9);
            }
        }
        return null;
    }

    public static Object getFieldObj(Object obj, String str) {
        if (obj == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            final Field declaredField = obj.getClass().getDeclaredField(str);
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.ReflectionUtils.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    declaredField.setAccessible(true);
                    return null;
                }
            });
            return declaredField.get(obj);
        } catch (IllegalAccessException e7) {
            Logger.e(TAG, "Exception in getFieldObj :: IllegalAccessException:", e7);
            return null;
        } catch (IllegalArgumentException e8) {
            Logger.e(TAG, "Exception in getFieldObj :: IllegalArgumentException:", e8);
            return null;
        } catch (NoSuchFieldException e9) {
            Logger.e(TAG, "Exception in getFieldObj :: NoSuchFieldException:", e9);
            return null;
        } catch (SecurityException e10) {
            Logger.e(TAG, "not security int method getFieldObj,SecurityException:", e10);
            return null;
        }
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null || str == null) {
            Logger.w(TAG, "targetClass is  null pr name is null:");
            return null;
        }
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e7) {
            Logger.e(TAG, "NoSuchMethodException:", e7);
            return null;
        } catch (SecurityException e8) {
            Logger.e(TAG, "SecurityException:", e8);
            return null;
        }
    }

    public static Object getStaticFieldObj(String str, String str2) {
        Class<?> cls;
        if (str == null || (cls = getClass(str)) == null || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            final Field declaredField = cls.getDeclaredField(str2);
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.ReflectionUtils.3
                @Override // java.security.PrivilegedAction
                public Object run() {
                    declaredField.setAccessible(true);
                    return null;
                }
            });
            return declaredField.get(cls);
        } catch (IllegalAccessException e7) {
            Logger.e(TAG, "Exception in getFieldObj :: IllegalAccessException:", e7);
            return null;
        } catch (IllegalArgumentException e8) {
            Logger.e(TAG, "Exception in getFieldObj :: IllegalArgumentException:", e8);
            return null;
        } catch (NoSuchFieldException e9) {
            Logger.e(TAG, "Exception in getFieldObj :: NoSuchFieldException:", e9);
            return null;
        } catch (SecurityException e10) {
            Logger.e(TAG, "not security int method getStaticFieldObj,SecurityException:", e10);
            return null;
        }
    }

    private static Object invoke(Object obj, Method method, Object... objArr) throws UnsupportedOperationException {
        if (method == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (RuntimeException e7) {
            Logger.e(TAG, "RuntimeException in invoke:", e7);
            return null;
        } catch (Exception e8) {
            Logger.e(TAG, "Exception in invoke:", e8);
            return null;
        }
    }

    public static Object invokeStaticMethod(String str, String str2, Object... objArr) {
        Class[] clsArr;
        if (str == null) {
            return null;
        }
        if (objArr != null) {
            int length = objArr.length;
            clsArr = new Class[length];
            for (int i7 = 0; i7 < length; i7++) {
                setClassType(clsArr, objArr[i7], i7);
            }
        } else {
            clsArr = null;
        }
        Method method = getMethod(getClass(str), str2, clsArr);
        if (method == null) {
            return null;
        }
        return invoke(null, method, objArr);
    }

    private static void setClassType(Class<?>[] clsArr, Object obj, int i7) {
        if (obj instanceof Integer) {
            clsArr[i7] = Integer.TYPE;
            return;
        }
        if (obj instanceof Long) {
            clsArr[i7] = Long.TYPE;
            return;
        }
        if (obj instanceof Double) {
            clsArr[i7] = Double.TYPE;
            return;
        }
        if (obj instanceof Float) {
            clsArr[i7] = Float.TYPE;
            return;
        }
        if (obj instanceof Boolean) {
            clsArr[i7] = Boolean.TYPE;
            return;
        }
        if (obj instanceof Character) {
            clsArr[i7] = Character.TYPE;
            return;
        }
        if (obj instanceof Byte) {
            clsArr[i7] = Byte.TYPE;
            return;
        }
        if (obj instanceof Void) {
            clsArr[i7] = Void.TYPE;
        } else if (obj instanceof Short) {
            clsArr[i7] = Short.TYPE;
        } else {
            clsArr[i7] = obj.getClass();
        }
    }

    private static void tryLoadClass(String str) throws ClassNotFoundException {
        ClassLoader classLoader = ReflectionUtils.class.getClassLoader();
        if (classLoader == null) {
            throw new ClassNotFoundException("not found classloader");
        }
        classLoader.loadClass(str);
    }

    public static boolean checkCompatible(String str, String str2, Class<?>... clsArr) {
        try {
            if (str == null || str2 == null) {
                Logger.w(TAG, "targetClass is  null or name is null:");
                return false;
            }
            Class.forName(str).getDeclaredMethod(str2, clsArr);
            Logger.v(TAG, "has method : " + str2);
            return true;
        } catch (RuntimeException unused) {
            Logger.w(TAG, str + " RuntimeException");
            return false;
        } catch (Exception unused2) {
            Logger.w(TAG, str2 + " NoSuchMethodException");
            return false;
        }
    }

    public static Object invokeStaticMethod(String str, String str2, Class<?>[] clsArr, Object... objArr) {
        Method method = getMethod(getClass(str), str2, clsArr);
        if (method == null) {
            return null;
        }
        return invoke(null, method, objArr);
    }
}
