package com.carbit.carbox.CBCore.a0;

import android.os.Build;
import android.util.Log;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.mapbox.search.result.SearchAddress;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import k6.b;
import net.easyconn.carman.utils.FileUtils;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes.dex */
public class ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Class<?> f29O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Object f30Ooo = null;

    public static class I1I<T> extends iILLL1<Method> {

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public ILil f31Ooo;

        public I1I(Method method, ILil iLil) {
            super(method);
            this.f31Ooo = iLil;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        private T m113O8oO888(Object obj, Object... objArr) {
            try {
                return (T) ((Method) this.f34O8oO888).invoke(obj, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public T m114O8oO888(Object... objArr) {
            try {
                return m113O8oO888(this.f31Ooo.m111Ooo(), objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    public static class IL1Iii<T> extends iILLL1<Constructor<T>> {
        public IL1Iii(Constructor<T> constructor) {
            super(constructor);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public T m115O8oO888(Object... objArr) {
            try {
                return (T) ((Constructor) this.f34O8oO888).newInstance(objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$ILil, reason: collision with other inner class name */
    public static class C0029ILil<T> extends iILLL1<Field> {

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public ILil f32Ooo;

        public C0029ILil(Field field, ILil iLil) {
            super(field);
            this.f32Ooo = iLil;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        private T m116O8oO888(Object obj) {
            try {
                return (T) ((Field) this.f34O8oO888).get(obj);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public T m118Ooo() {
            return m116O8oO888(this.f32Ooo.m111Ooo());
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        private void m117O8oO888(Object obj, Object obj2) {
            try {
                ((Field) this.f34O8oO888).set(obj, obj2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m119Ooo(Object obj) {
            try {
                LlLLL.m695O8("Reflector", "FAN:VS:[getInstance][mObj=" + this.f32Ooo + "][004]");
                m117O8oO888(this.f32Ooo.m111Ooo(), obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$I丨L, reason: invalid class name */
    public class IL {
        public IL() {
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public Object m120O8oO888() throws CloneNotSupportedException {
            return clone();
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$I丨iL, reason: invalid class name */
    public static class IiL<T> extends iILLL1<Method> {
        public IiL(Method method) {
            super(method);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public T m121O8oO888(Object obj, Object... objArr) {
            try {
                return (T) ((Method) this.f34O8oO888).invoke(obj, objArr);
            } catch (Throwable th) {
                LlLLL.m693O8oO888("Reflector", "MethodWrapper.call() " + th + " ,getCause=" + th.getCause());
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$L丨1丨1丨I, reason: invalid class name */
    public static class L11I<T> extends iILLL1<Field> {
        public L11I(Field field) {
            super(field);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        private T m122O8oO888(Object obj) {
            try {
                return (T) ((Field) this.f34O8oO888).get(obj);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public T m123Ooo() {
            return m122O8oO888(null);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$iI丨LLL1, reason: invalid class name */
    public static class iILLL1<M extends AccessibleObject & Member> {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public M f34O8oO888;

        public iILLL1(M m6) {
            if (m6 == null) {
                return;
            }
            m6.setAccessible(true);
            this.f34O8oO888 = m6;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public boolean m124O8oO888() {
            return this.f34O8oO888 != null;
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL<T> extends iILLL1<Field> {
        public lLi1LL(Field field) {
            super(field);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public T m125O8oO888(Object obj) {
            return m126O8oO888(obj, null);
        }

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public void m127O8(Object obj) {
            m130Ooo(null, obj);
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public T m128Ooo() {
            return m125O8oO888(null);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public T m126O8oO888(Object obj, T t6) {
            try {
                return (T) ((Field) this.f34O8oO888).get(obj);
            } catch (Throwable th) {
                th.printStackTrace();
                return t6;
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public T m129Ooo(T t6) {
            return m126O8oO888(null, t6);
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m130Ooo(Object obj, Object obj2) {
            try {
                ((Field) this.f34O8oO888).set(obj, obj2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a0.ILil$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C0433il<T> extends iILLL1<Method> {
        public C0433il(Method method) {
            super(method);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public T m131O8oO888(Object... objArr) {
            try {
                return (T) ((Method) this.f34O8oO888).invoke(null, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public <R> R m132Ooo(Object... objArr) {
            try {
                return (R) ((Method) this.f34O8oO888).invoke(null, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    public ILil(Class<?> cls) {
        this.f29O8oO888 = cls;
    }

    public static Field Oo0(Class<?> cls, String str) {
        return m93Ooo(cls, str);
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static <T> L11I<T> m85O(Class<?> cls, String str) {
        return m77O8oO888(Oo0(cls, str));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m95Ooo(Class<?>... clsArr) {
        if (clsArr != null) {
            for (int i7 = 0; i7 < clsArr.length; i7++) {
                if (clsArr[i7] == null) {
                    throw new NullPointerException("parameterTypes[" + i7 + "] == null");
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static Class<?> m97o0o0(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static Field m101oO(Class<?> cls, String str) throws NoSuchFieldException {
        return b.a(cls, str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public <T> C0029ILil<T> m103O8oO888(String str) {
        return m74O8oO888(this.f29O8oO888, str, this);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public <T> IL1Iii<T> m106O8(Class<?>... clsArr) {
        return m73O8oO888(m87O8(this.f29O8oO888, clsArr));
    }

    public static ILil Oo0(String str) {
        Class<?> clsM97o0o0;
        if (str == null || str.length() <= 0 || (clsM97o0o0 = m97o0o0(str)) == null) {
            return null;
        }
        return new ILil(clsM97o0o0);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static Class<?> m86O8(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static Field m98o0o0(Class<?> cls, String str) throws NoSuchFieldException {
        return b.a(cls, str);
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static ILil m100oO(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return new ILil(m86O8(str));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public <T> I1I<T> m102O8oO888(String str, Class<?>... clsArr) {
        return m71O8oO888(this.f29O8oO888, str, this, clsArr);
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public <T> L11I<T> m105O(String str) {
        return m85O(this.f29O8oO888, str);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public <T> lLi1LL<T> m110Ooo(String str) {
        return m78O8oO888(this.f29O8oO888, str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m84O8oO888(Class<?>... clsArr) {
        if (clsArr != null) {
            for (int i7 = 0; i7 < clsArr.length; i7++) {
                if (clsArr[i7] == null) {
                    throw new NullPointerException("parameterTypes[" + i7 + "] == null");
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static Field m88O8(Class<?> cls, String str) {
        while (cls != null) {
            try {
                try {
                    try {
                        Field declaredField = cls.getDeclaredField(str);
                        declaredField.setAccessible(true);
                        return declaredField;
                    } catch (NoSuchFieldException unused) {
                        return m98o0o0(cls, str);
                    }
                } catch (NoSuchFieldException unused2) {
                    return m101oO(cls, str);
                }
            } catch (NoSuchFieldException unused3) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static <T> Constructor<T> m92Ooo(Class<?> cls, Class<?>... clsArr) {
        try {
            Constructor<T> constructor = (Constructor<T>) cls.getDeclaredConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor;
        } catch (NoSuchMethodException unused) {
            if (Build.VERSION.SDK_INT < 28) {
                return null;
            }
            try {
                Constructor<T> constructorD = b.d(cls, clsArr);
                constructorD.setAccessible(true);
                return constructorD;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static <T> IiL<T> m96o0o0(Class<?> cls, String str, Class<?>... clsArr) {
        Method methodM89O8 = m89O8(cls, str, clsArr);
        if ((clsArr == null || clsArr.length == 0) && methodM89O8 == null) {
            methodM89O8 = m94Ooo(cls, str, new Class[0]);
        }
        return m76O8oO888(methodM89O8);
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static <T> C0433il<T> m99oO(Class<?> cls, String str, Class<?>... clsArr) {
        Method methodM89O8 = m89O8(cls, str, clsArr);
        if ((clsArr == null || clsArr.length == 0) && methodM89O8 == null) {
            methodM89O8 = m94Ooo(cls, str, new Class[0]);
        }
        return m91Ooo(methodM89O8);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m82O8oO888(String str, Object obj, Object obj2, Method method, Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj.getClass().getName());
        sb.append(" ***hook*** ");
        sb.append(obj2.getClass().getName());
        sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        sb.append(method.getName());
        sb.append("(");
        if (objArr != null && objArr.length > 0) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                sb.append(objArr[i7]);
                if (i7 != objArr.length - 1) {
                    sb.append(SearchAddress.SEPARATOR);
                }
            }
        }
        sb.append(")");
        Log.println(3, str, sb.toString());
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static <T> Constructor<T> m87O8(Class<?> cls, Class<?>... clsArr) {
        return m80O8oO888(cls, clsArr);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Field m93Ooo(Class<?> cls, String str) {
        return m88O8(cls, str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m83O8oO888(String str, Method method, Object[] objArr) {
        if (objArr != null) {
            StringBuilder sb = new StringBuilder(method.toGenericString());
            sb.append(HttpProxyConstants.CRLF);
            int i7 = 0;
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(" [");
                    sb.append(i7);
                    sb.append("]=");
                    sb.append(obj);
                    sb.append(HttpProxyConstants.CRLF);
                }
                i7++;
            }
            Log.println(3, str, sb.toString());
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static Method m89O8(Class<?> cls, String str, Class<?>... clsArr) {
        return m81O8oO888(cls, str, clsArr);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Method m94Ooo(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
                if (Build.VERSION.SDK_INT >= 28) {
                    try {
                        Method methodB = b.b(cls, str, clsArr);
                        methodB.setAccessible(true);
                        return methodB;
                    } catch (Exception unused2) {
                        continue;
                        cls = cls.getSuperclass();
                    }
                }
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> C0029ILil<T> m74O8oO888(Class<?> cls, String str, ILil iLil) {
        return m75O8oO888(Oo0(cls, str), iLil);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m108O8(Object obj) throws CloneNotSupportedException {
        LlLLL.m695O8("Reflector", "FAN:VS:[setInstance_test][mObj=" + this.f30Ooo + "][003]");
        LlLLL.m695O8("Reflector", "FAN:VS:[setInstance_test][mObj=" + this.f30Ooo + "][004]");
        this.f30Ooo = ((IL) obj).m120O8oO888();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Object m111Ooo() {
        return this.f30Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> lLi1LL<T> m78O8oO888(Class<?> cls, String str) {
        return m90Ooo(Oo0(cls, str));
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public <T> C0433il<T> m107O8(String str, Class<?>... clsArr) {
        return m99oO(this.f29O8oO888, str, clsArr);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public <T> IiL<T> m109Ooo(String str, Class<?>... clsArr) {
        return m96o0o0(this.f29O8oO888, str, clsArr);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> Constructor<T> m80O8oO888(Class<?> cls, Class<?>... clsArr) {
        m84O8oO888(clsArr);
        return m92Ooo(cls, clsArr);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m112Ooo(Object obj) {
        this.f30Ooo = obj;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Method m81O8oO888(Class<?> cls, String str, Class<?>... clsArr) {
        m95Ooo(clsArr);
        return m94Ooo(cls, str, clsArr);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static <T> lLi1LL<T> m90Ooo(Field field) {
        return new lLi1LL<>(field);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static <T> C0433il<T> m91Ooo(Method method) {
        return new C0433il<>(method);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Class<?> m104O8oO888() {
        return this.f29O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> I1I<T> m71O8oO888(Class<?> cls, String str, ILil iLil, Class<?>... clsArr) {
        Method methodM89O8 = m89O8(cls, str, clsArr);
        if ((clsArr == null || clsArr.length == 0) && methodM89O8 == null) {
            methodM89O8 = m94Ooo(cls, str, new Class[0]);
        }
        return m72O8oO888(methodM89O8, iLil);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m79O8oO888(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!Proxy.isProxyClass(obj.getClass())) {
            if (!(obj instanceof com.carbit.carbox.CBCore.a0.IL1Iii)) {
                return obj.toString();
            }
            return "\n" + obj + "(" + ((com.carbit.carbox.CBCore.a0.IL1Iii) obj).getObj() + ") \n";
        }
        return "\n" + obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj)) + "(" + Proxy.getInvocationHandler(obj) + ") : " + obj + "\n";
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> L11I<T> m77O8oO888(Field field) {
        return new L11I<>(field);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> IL1Iii<T> m73O8oO888(Constructor<T> constructor) {
        return new IL1Iii<>(constructor);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> C0029ILil<T> m75O8oO888(Field field, ILil iLil) {
        return new C0029ILil<>(field, iLil);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> I1I<T> m72O8oO888(Method method, ILil iLil) {
        return new I1I<>(method, iLil);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> IiL<T> m76O8oO888(Method method) {
        return new IiL<>(method);
    }
}
